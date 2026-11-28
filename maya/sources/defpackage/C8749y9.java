package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* renamed from: y9, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8749y9 extends C6948qw1 {
    public static final boolean d;
    public final ArrayList c;

    static {
        d = C2566Yr0.u() && Build.VERSION.SDK_INT >= 29;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8749y9() {
        ArrayList v = AbstractC6140ni.v(new F62[]{(!C2566Yr0.u() || Build.VERSION.SDK_INT < 29) ? null : new Object(), new C6342oW(C5616lc.f), new C6342oW(C7317sQ.a), new C6342oW(C1729Qq.a)});
        ArrayList arrayList = new ArrayList();
        Iterator it = v.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((F62) next).c()) {
                arrayList.add(next);
            }
        }
        this.c = arrayList;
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
    public final boolean h(String str) {
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
