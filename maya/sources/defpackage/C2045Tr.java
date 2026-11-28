package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: Tr, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2045Tr implements InterfaceC1450Ny0 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ C2045Tr(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public static int d(JK1 jk1, int i) {
        String d = jk1.S.d("Retry-After");
        if (d == null) {
            d = null;
        }
        return d == null ? i : Pattern.compile("\\d+").matcher(d).matches() ? Integer.valueOf(d).intValue() : Reader.READ_DONE;
    }

    @Override // defpackage.InterfaceC1450Ny0
    public final JK1 a(ME0 me0) {
        YE1 ye1;
        List list;
        int i;
        M50 m50;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        C2756aC c2756aC;
        switch (this.a) {
            case 0:
                PJ1 pj1 = (PJ1) me0.i;
                OJ1 a = pj1.a();
                long j = -1;
                SO2 so2 = pj1.d;
                if (so2 != null) {
                    C5744m71 d = so2.d();
                    if (d != null) {
                        a.c.p("Content-Type", d.a);
                    }
                    long c = so2.c();
                    if (c != -1) {
                        a.c.p("Content-Length", String.valueOf(c));
                        a.e("Transfer-Encoding");
                    } else {
                        a.c.p("Transfer-Encoding", "chunked");
                        a.e("Content-Length");
                    }
                }
                C0675Gm0 c0675Gm0 = pj1.c;
                String d2 = c0675Gm0.d("Host");
                boolean z = false;
                C1414Np0 c1414Np0 = pj1.a;
                if (d2 == null) {
                    a.c.p("Host", AbstractC1013Js2.w(c1414Np0, false));
                }
                if (c0675Gm0.d("Connection") == null) {
                    a.c.p("Connection", "Keep-Alive");
                }
                if (c0675Gm0.d("Accept-Encoding") == null && c0675Gm0.d("Range") == null) {
                    a.c.p("Accept-Encoding", "gzip");
                    z = true;
                }
                C1779Rc1 c1779Rc1 = (C1779Rc1) this.b;
                c1779Rc1.getClass();
                if (c0675Gm0.d("User-Agent") == null) {
                    a.c.p("User-Agent", "okhttp/4.12.0");
                }
                JK1 f = me0.f(a.a());
                C0675Gm0 c0675Gm02 = f.S;
                AbstractC0999Jp0.b(c1779Rc1, c1414Np0, c0675Gm02);
                IK1 d3 = f.d();
                d3.a = pj1;
                if (z) {
                    String d4 = c0675Gm02.d("Content-Encoding");
                    if (d4 == null) {
                        d4 = null;
                    }
                    if ("gzip".equalsIgnoreCase(d4) && AbstractC0999Jp0.a(f) && (ye1 = f.T) != null) {
                        C2126Ul0 c2126Ul0 = new C2126Ul0(ye1.w());
                        C0622Fz f2 = c0675Gm02.f();
                        f2.o("Content-Encoding");
                        f2.o("Content-Length");
                        d3.f = f2.d().f();
                        String d5 = c0675Gm02.d("Content-Type");
                        d3.g = new YE1(d5 == null ? null : d5, j, new PE1(c2126Ul0), 0);
                    }
                }
                return d3.a();
            default:
                PJ1 pj12 = (PJ1) me0.i;
                TE1 te1 = (TE1) me0.g;
                boolean z2 = true;
                List list2 = H30.N;
                JK1 jk1 = null;
                int i2 = 0;
                PJ1 pj13 = pj12;
                boolean z3 = true;
                while (te1.Y == null) {
                    synchronized (te1) {
                        try {
                            if (!(te1.a0 ^ z2)) {
                                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                            }
                            if (!(te1.Z ^ z2)) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (z3) {
                        U00 u00 = te1.Q;
                        C1414Np0 c1414Np02 = pj13.a;
                        boolean z4 = c1414Np02.j;
                        C0868Ii1 c0868Ii1 = te1.N;
                        if (z4) {
                            SSLSocketFactory sSLSocketFactory2 = c0868Ii1.c0;
                            if (sSLSocketFactory2 == null) {
                                throw new IllegalStateException("CLEARTEXT-only client");
                            }
                            HostnameVerifier hostnameVerifier2 = c0868Ii1.g0;
                            c2756aC = c0868Ii1.h0;
                            sSLSocketFactory = sSLSocketFactory2;
                            hostnameVerifier = hostnameVerifier2;
                        } else {
                            sSLSocketFactory = null;
                            hostnameVerifier = null;
                            c2756aC = null;
                        }
                        list = list2;
                        i = i2;
                        te1.V = new O50(u00, new W2(c1414Np02.d, c1414Np02.e, c0868Ii1.X, c0868Ii1.b0, sSLSocketFactory, hostnameVerifier, c2756aC, c0868Ii1.a0, c0868Ii1.Y, c0868Ii1.f0, c0868Ii1.e0, c0868Ii1.Z), te1);
                    } else {
                        list = list2;
                        i = i2;
                    }
                    try {
                        if (te1.c0) {
                            throw new IOException("Canceled");
                        }
                        try {
                            try {
                                JK1 f3 = me0.f(pj13);
                                if (jk1 != null) {
                                    IK1 d6 = f3.d();
                                    IK1 d7 = jk1.d();
                                    d7.g = null;
                                    JK1 a2 = d7.a();
                                    if (a2.T != null) {
                                        throw new IllegalArgumentException("priorResponse.body != null".toString());
                                    }
                                    d6.j = a2;
                                    f3 = d6.a();
                                }
                                jk1 = f3;
                                m50 = te1.Y;
                            } catch (Throwable th2) {
                                th = th2;
                                te1.g(true);
                                throw th;
                            }
                            try {
                                pj13 = b(jk1, m50);
                            } catch (Throwable th3) {
                                th = th3;
                                te1.g(true);
                                throw th;
                            }
                        } catch (IOException e) {
                            if (!c(e, te1, pj13, !(e instanceof C8563xP))) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    AbstractC4817iP2.c(e, (Exception) it.next());
                                }
                                throw e;
                            }
                            list2 = SK.e0(e, list);
                            te1.g(true);
                            z2 = true;
                            i2 = i;
                            z3 = false;
                        } catch (C7303sM1 e2) {
                            List list3 = list;
                            if (!c(e2.O, te1, pj13, false)) {
                                IOException iOException = e2.N;
                                Iterator it2 = list3.iterator();
                                while (it2.hasNext()) {
                                    AbstractC4817iP2.c(iOException, (Exception) it2.next());
                                }
                                throw iOException;
                            }
                            list2 = SK.e0(e2.N, list3);
                            te1.g(true);
                            z2 = true;
                            z3 = false;
                            i2 = i;
                        }
                        if (pj13 == null) {
                            if (m50 != null && m50.b) {
                                if (!(!te1.X)) {
                                    throw new IllegalStateException("Check failed.".toString());
                                }
                                te1.X = true;
                                te1.S.j();
                            }
                            te1.g(false);
                            return jk1;
                        }
                        YE1 ye12 = jk1.T;
                        if (ye12 != null) {
                            AbstractC1013Js2.d(ye12);
                        }
                        i2 = i + 1;
                        if (i2 > 20) {
                            throw new ProtocolException("Too many follow-up requests: " + i2);
                        }
                        te1.g(true);
                        list2 = list;
                        z3 = true;
                        z2 = true;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                throw new IllegalStateException("Check failed.".toString());
        }
    }

    public PJ1 b(JK1 jk1, M50 m50) {
        C1207Lp0 c1207Lp0;
        WE1 we1;
        C6554pM1 c6554pM1 = (m50 == null || (we1 = (WE1) m50.h) == null) ? null : we1.b;
        int i = jk1.Q;
        String str = jk1.N.b;
        if (i != 307 && i != 308) {
            if (i == 401) {
                ((C0868Ii1) this.b).T.getClass();
                return null;
            }
            if (i == 421) {
                if (m50 == null || !(!TX2.b(((O50) m50.f).b.i.d, ((WE1) m50.h).b.a.i.d))) {
                    return null;
                }
                WE1 we12 = (WE1) m50.h;
                synchronized (we12) {
                    we12.k = true;
                }
                return jk1.N;
            }
            if (i == 503) {
                JK1 jk12 = jk1.W;
                if ((jk12 == null || jk12.Q != 503) && d(jk1, Reader.READ_DONE) == 0) {
                    return jk1.N;
                }
                return null;
            }
            if (i == 407) {
                if (c6554pM1.b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                ((C0868Ii1) this.b).a0.getClass();
                return null;
            }
            if (i == 408) {
                if (!((C0868Ii1) this.b).S) {
                    return null;
                }
                JK1 jk13 = jk1.W;
                if ((jk13 == null || jk13.Q != 408) && d(jk1, 0) <= 0) {
                    return jk1.N;
                }
                return null;
            }
            switch (i) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        C0868Ii1 c0868Ii1 = (C0868Ii1) this.b;
        if (!c0868Ii1.U) {
            return null;
        }
        String d = jk1.S.d("Location");
        if (d == null) {
            d = null;
        }
        if (d == null) {
            return null;
        }
        PJ1 pj1 = jk1.N;
        C1414Np0 c1414Np0 = pj1.a;
        c1414Np0.getClass();
        try {
            c1207Lp0 = new C1207Lp0();
            c1207Lp0.c(c1414Np0, d);
        } catch (IllegalArgumentException unused) {
            c1207Lp0 = null;
        }
        C1414Np0 a = c1207Lp0 != null ? c1207Lp0.a() : null;
        if (a == null) {
            return null;
        }
        if (!TX2.b(a.a, pj1.a.a) && !c0868Ii1.V) {
            return null;
        }
        OJ1 a2 = pj1.a();
        if (AbstractC5086jU2.a(str)) {
            boolean equals = str.equals("PROPFIND");
            int i2 = jk1.Q;
            boolean z = equals || i2 == 308 || i2 == 307;
            if (!(true ^ str.equals("PROPFIND")) || i2 == 308 || i2 == 307) {
                a2.d(str, z ? pj1.d : null);
            } else {
                a2.d("GET", null);
            }
            if (!z) {
                a2.e("Transfer-Encoding");
                a2.e("Content-Length");
                a2.e("Content-Type");
            }
        }
        if (!AbstractC1013Js2.a(pj1.a, a)) {
            a2.e("Authorization");
        }
        a2.a = a;
        return a2.a();
    }

    public boolean c(IOException iOException, TE1 te1, PJ1 pj1, boolean z) {
        C6169np0 c6169np0;
        boolean a;
        WE1 we1;
        if (!((C0868Ii1) this.b).S) {
            return false;
        }
        if ((z && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z)) {
            return false;
        }
        O50 o50 = te1.V;
        int i = o50.g;
        if (i == 0 && o50.h == 0 && o50.i == 0) {
            a = false;
        } else {
            if (o50.j == null) {
                C6554pM1 c6554pM1 = null;
                if (i <= 1 && o50.h <= 1 && o50.i <= 0 && (we1 = o50.c.W) != null) {
                    synchronized (we1) {
                        if (we1.l == 0) {
                            if (AbstractC1013Js2.a(we1.b.a.i, o50.b.i)) {
                                c6554pM1 = we1.b;
                            }
                        }
                    }
                }
                if (c6554pM1 != null) {
                    o50.j = c6554pM1;
                } else {
                    LE0 le0 = o50.e;
                    if ((le0 == null || !le0.a()) && (c6169np0 = o50.f) != null) {
                        a = c6169np0.a();
                    }
                }
            }
            a = true;
        }
        return a;
    }
}
