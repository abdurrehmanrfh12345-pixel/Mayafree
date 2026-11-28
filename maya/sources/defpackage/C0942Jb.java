package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* renamed from: Jb, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0942Jb extends C6948qw1 {
    public static final boolean e;
    public final ArrayList c;
    public final VG d;

    static {
        boolean z = false;
        if (C2566Yr0.u() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        e = z;
    }

    public C0942Jb() {
        C5616lc c5616lc;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            c5616lc = new C5616lc(cls);
        } catch (Exception e2) {
            C6948qw1.a.getClass();
            C6948qw1.i(5, "unable to load android socket classes", e2);
            c5616lc = null;
        }
        ArrayList v = AbstractC6140ni.v(new F62[]{c5616lc, new C6342oW(C5616lc.f), new C6342oW(C7317sQ.a), new C6342oW(C1729Qq.a)});
        ArrayList arrayList = new ArrayList();
        Iterator it = v.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((F62) next).c()) {
                arrayList.add(next);
            }
        }
        this.c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new VG(method3, method2, method);
    }

    @Override // defpackage.C6948qw1
    public final AbstractC4606hZ2 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        J9 j9 = x509TrustManagerExtensions != null ? new J9(x509TrustManager, x509TrustManagerExtensions) : null;
        return j9 != null ? j9 : super.b(x509TrustManager);
    }

    @Override // defpackage.C6948qw1
    public final InterfaceC7670tp2 c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new C0838Ib(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // defpackage.C6948qw1
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((F62) obj).a(sSLSocket)) {
                    break;
                }
            }
        }
        F62 f62 = (F62) obj;
        if (f62 != null) {
            f62.d(sSLSocket, str, list);
        }
    }

    @Override // defpackage.C6948qw1
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
        }
    }

    @Override // defpackage.C6948qw1
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((F62) obj).a(sSLSocket)) {
                break;
            }
        }
        F62 f62 = (F62) obj;
        if (f62 != null) {
            return f62.b(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.C6948qw1
    public final Object g() {
        VG vg = this.d;
        Method method = vg.a;
        if (method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(null, null);
            vg.b.invoke(invoke, "response.body().close()");
            return invoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // defpackage.C6948qw1
    public final boolean h(String str) {
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // defpackage.C6948qw1
    public final void j(Object obj, String str) {
        VG vg = this.d;
        vg.getClass();
        if (obj != null) {
            try {
                vg.c.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        C6948qw1.i(5, str, null);
    }
}
