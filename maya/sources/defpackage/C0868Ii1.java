package defpackage;

import java.net.ProtocolException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* renamed from: Ii1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0868Ii1 implements Cloneable {
    public static final List q0 = AbstractC1013Js2.l(OD1.HTTP_2, OD1.HTTP_1_1);
    public static final List r0 = AbstractC1013Js2.l(C9063zP.e, C9063zP.f);
    public final C8861yb N;
    public final C4804iM1 O;
    public final List P;
    public final List Q;
    public final C0805Hs2 R;
    public final boolean S;
    public final C0767Hj0 T;
    public final boolean U;
    public final boolean V;
    public final C1779Rc1 W;
    public final C3841eW2 X;
    public final Proxy Y;
    public final ProxySelector Z;
    public final C0767Hj0 a0;
    public final SocketFactory b0;
    public final SSLSocketFactory c0;
    public final X509TrustManager d0;
    public final List e0;
    public final List f0;
    public final HostnameVerifier g0;
    public final C2756aC h0;
    public final AbstractC4606hZ2 i0;
    public final int j0;
    public final int k0;
    public final int l0;
    public final int m0;
    public final int n0;
    public final long o0;
    public final C2258Vs0 p0;

    /* JADX WARN: Removed duplicated region for block: B:14:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0868Ii1(C0764Hi1 c0764Hi1) {
        ProxySelector proxySelector;
        List list;
        this.N = c0764Hi1.a;
        this.O = c0764Hi1.b;
        this.P = AbstractC1013Js2.x(c0764Hi1.c);
        this.Q = AbstractC1013Js2.x(c0764Hi1.d);
        this.R = c0764Hi1.e;
        this.S = c0764Hi1.f;
        this.T = c0764Hi1.g;
        this.U = c0764Hi1.h;
        this.V = c0764Hi1.i;
        this.W = c0764Hi1.j;
        this.X = c0764Hi1.k;
        Proxy proxy = c0764Hi1.l;
        this.Y = proxy;
        if (proxy != null) {
            proxySelector = C1383Nh1.a;
        } else {
            proxySelector = c0764Hi1.m;
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = C1383Nh1.a;
            }
        }
        this.Z = proxySelector;
        this.a0 = c0764Hi1.n;
        this.b0 = c0764Hi1.o;
        List list2 = c0764Hi1.r;
        this.e0 = list2;
        this.f0 = c0764Hi1.s;
        this.g0 = c0764Hi1.t;
        this.j0 = c0764Hi1.w;
        this.k0 = c0764Hi1.x;
        this.l0 = c0764Hi1.y;
        this.m0 = c0764Hi1.z;
        this.n0 = c0764Hi1.A;
        this.o0 = c0764Hi1.B;
        C2258Vs0 c2258Vs0 = c0764Hi1.C;
        this.p0 = c2258Vs0 == null ? new C2258Vs0(16) : c2258Vs0;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((C9063zP) it.next()).a) {
                    SSLSocketFactory sSLSocketFactory = c0764Hi1.p;
                    if (sSLSocketFactory != null) {
                        this.c0 = sSLSocketFactory;
                        AbstractC4606hZ2 abstractC4606hZ2 = c0764Hi1.v;
                        this.i0 = abstractC4606hZ2;
                        this.d0 = c0764Hi1.q;
                        C2756aC c2756aC = c0764Hi1.u;
                        this.h0 = TX2.b(c2756aC.b, abstractC4606hZ2) ? c2756aC : new C2756aC(c2756aC.a, abstractC4606hZ2);
                    } else {
                        C6948qw1 c6948qw1 = C6948qw1.a;
                        X509TrustManager m = C6948qw1.a.m();
                        this.d0 = m;
                        this.c0 = C6948qw1.a.l(m);
                        AbstractC4606hZ2 b = C6948qw1.a.b(m);
                        this.i0 = b;
                        C2756aC c2756aC2 = c0764Hi1.u;
                        this.h0 = TX2.b(c2756aC2.b, b) ? c2756aC2 : new C2756aC(c2756aC2.a, b);
                    }
                    list = this.P;
                    if (!list.contains(null)) {
                        throw new IllegalStateException(("Null interceptor: " + list).toString());
                    }
                    List list3 = this.Q;
                    if (!(!list3.contains(null))) {
                        throw new IllegalStateException(("Null network interceptor: " + list3).toString());
                    }
                    List list4 = this.e0;
                    boolean z = list4 instanceof Collection;
                    X509TrustManager x509TrustManager = this.d0;
                    AbstractC4606hZ2 abstractC4606hZ22 = this.i0;
                    SSLSocketFactory sSLSocketFactory2 = this.c0;
                    if (!z || !list4.isEmpty()) {
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            if (((C9063zP) it2.next()).a) {
                                if (sSLSocketFactory2 == null) {
                                    throw new IllegalStateException("sslSocketFactory == null".toString());
                                }
                                if (abstractC4606hZ22 == null) {
                                    throw new IllegalStateException("certificateChainCleaner == null".toString());
                                }
                                if (x509TrustManager == null) {
                                    throw new IllegalStateException("x509TrustManager == null".toString());
                                }
                                return;
                            }
                        }
                    }
                    if (sSLSocketFactory2 != null) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    if (abstractC4606hZ22 != null) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    if (x509TrustManager != null) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    if (!TX2.b(this.h0, C2756aC.c)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    return;
                }
            }
        }
        this.c0 = null;
        this.i0 = null;
        this.d0 = null;
        this.h0 = C2756aC.c;
        list = this.P;
        if (!list.contains(null)) {
        }
    }

    public final C0764Hi1 a() {
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        c0764Hi1.a = this.N;
        c0764Hi1.b = this.O;
        YK.w(this.P, c0764Hi1.c);
        YK.w(this.Q, c0764Hi1.d);
        c0764Hi1.e = this.R;
        c0764Hi1.f = this.S;
        c0764Hi1.g = this.T;
        c0764Hi1.h = this.U;
        c0764Hi1.i = this.V;
        c0764Hi1.j = this.W;
        c0764Hi1.k = this.X;
        c0764Hi1.l = this.Y;
        c0764Hi1.m = this.Z;
        c0764Hi1.n = this.a0;
        c0764Hi1.o = this.b0;
        c0764Hi1.p = this.c0;
        c0764Hi1.q = this.d0;
        c0764Hi1.r = this.e0;
        c0764Hi1.s = this.f0;
        c0764Hi1.t = this.g0;
        c0764Hi1.u = this.h0;
        c0764Hi1.v = this.i0;
        c0764Hi1.w = this.j0;
        c0764Hi1.x = this.k0;
        c0764Hi1.y = this.l0;
        c0764Hi1.z = this.m0;
        c0764Hi1.A = this.n0;
        c0764Hi1.B = this.o0;
        c0764Hi1.C = this.p0;
        return c0764Hi1;
    }

    public final TE1 b(PJ1 pj1) {
        return new TE1(this, pj1, false);
    }

    public final C3271cF1 c(PJ1 pj1, AbstractC8582xT2 abstractC8582xT2) {
        C3271cF1 c3271cF1 = new C3271cF1(C6885qg2.h, pj1, abstractC8582xT2, new Random(), this.n0, this.o0);
        if (pj1.c.d("Sec-WebSocket-Extensions") != null) {
            c3271cF1.d(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
        } else {
            C0764Hi1 a = a();
            byte[] bArr = AbstractC1013Js2.a;
            a.e = new C0805Hs2();
            a.c(C3271cF1.w);
            C0868Ii1 c0868Ii1 = new C0868Ii1(a);
            OJ1 a2 = pj1.a();
            a2.c.p("Upgrade", "websocket");
            a2.c.p("Connection", "Upgrade");
            a2.c.p("Sec-WebSocket-Key", c3271cF1.f);
            a2.c.p("Sec-WebSocket-Version", "13");
            a2.c.p("Sec-WebSocket-Extensions", "permessage-deflate");
            PJ1 a3 = a2.a();
            TE1 te1 = new TE1(c0868Ii1, a3, true);
            c3271cF1.g = te1;
            te1.e(new C7700tx0(13, c3271cF1, a3));
        }
        return c3271cF1;
    }

    public final Object clone() {
        return super.clone();
    }
}
