package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* renamed from: Hi1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0764Hi1 {
    public int A;
    public long B;
    public C2258Vs0 C;
    public C8861yb a = new C8861yb();
    public C4804iM1 b = new C4804iM1(19);
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public C0805Hs2 e = new C0805Hs2();
    public boolean f = true;
    public C0767Hj0 g;
    public boolean h;
    public boolean i;
    public C1779Rc1 j;
    public C3841eW2 k;
    public Proxy l;
    public ProxySelector m;
    public C0767Hj0 n;
    public SocketFactory o;
    public SSLSocketFactory p;
    public X509TrustManager q;
    public List r;
    public List s;
    public HostnameVerifier t;
    public C2756aC u;
    public AbstractC4606hZ2 v;
    public int w;
    public int x;
    public int y;
    public int z;

    public C0764Hi1() {
        C0767Hj0 c0767Hj0 = C0767Hj0.Q;
        this.g = c0767Hj0;
        this.h = true;
        this.i = true;
        this.j = C1779Rc1.Q;
        this.k = C3841eW2.Q;
        this.n = c0767Hj0;
        this.o = SocketFactory.getDefault();
        this.r = C0868Ii1.r0;
        this.s = C0868Ii1.q0;
        this.t = C0660Gi1.a;
        this.u = C2756aC.c;
        this.x = ModuleDescriptor.MODULE_VERSION;
        this.y = ModuleDescriptor.MODULE_VERSION;
        this.z = ModuleDescriptor.MODULE_VERSION;
        this.B = 1024L;
    }

    public final void a(long j, TimeUnit timeUnit) {
        this.w = AbstractC1013Js2.b("timeout", j, timeUnit);
    }

    public final void b(long j, TimeUnit timeUnit) {
        this.x = AbstractC1013Js2.b("timeout", j, timeUnit);
    }

    public final void c(List list) {
        ArrayList arrayList = new ArrayList(list);
        OD1 od1 = OD1.H2_PRIOR_KNOWLEDGE;
        if (!arrayList.contains(od1) && !arrayList.contains(OD1.HTTP_1_1)) {
            throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList).toString());
        }
        if (arrayList.contains(od1) && arrayList.size() > 1) {
            throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList).toString());
        }
        if (!(!arrayList.contains(OD1.HTTP_1_0))) {
            throw new IllegalArgumentException(("protocols must not contain http/1.0: " + arrayList).toString());
        }
        if (!(true ^ arrayList.contains(null))) {
            throw new IllegalArgumentException("protocols must not contain null".toString());
        }
        arrayList.remove(OD1.SPDY_3);
        if (!arrayList.equals(this.s)) {
            this.C = null;
        }
        this.s = Collections.unmodifiableList(arrayList);
    }

    public final void d(long j, TimeUnit timeUnit) {
        this.y = AbstractC1013Js2.b("timeout", j, timeUnit);
    }

    public final void e(long j, TimeUnit timeUnit) {
        this.z = AbstractC1013Js2.b("timeout", j, timeUnit);
    }
}
