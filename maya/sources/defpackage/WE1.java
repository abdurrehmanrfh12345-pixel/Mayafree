package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes2.dex */
public final class WE1 extends AbstractC6669pp0 {
    public final C6554pM1 b;
    public Socket c;
    public Socket d;
    public C8656xm0 e;
    public OD1 f;
    public C0063Ap0 g;
    public PE1 h;
    public OE1 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o = 1;
    public final ArrayList p = new ArrayList();
    public long q = Long.MAX_VALUE;

    public WE1(C6554pM1 c6554pM1) {
        this.b = c6554pM1;
    }

    public static void d(C0868Ii1 c0868Ii1, C6554pM1 c6554pM1, IOException iOException) {
        if (c6554pM1.b.type() != Proxy.Type.DIRECT) {
            W2 w2 = c6554pM1.a;
            w2.h.connectFailed(w2.i.g(), c6554pM1.b.address(), iOException);
        }
        C2258Vs0 c2258Vs0 = c0868Ii1.p0;
        synchronized (c2258Vs0) {
            ((LinkedHashSet) c2258Vs0.O).add(c6554pM1);
        }
    }

    @Override // defpackage.AbstractC6669pp0
    public final synchronized void a(C8585xU1 c8585xU1) {
        this.o = (c8585xU1.a & 16) != 0 ? c8585xU1.b[4] : Reader.READ_DONE;
    }

    @Override // defpackage.AbstractC6669pp0
    public final void b(C0791Hp0 c0791Hp0) {
        c0791Hp0.c(8, null);
    }

    public final void c(int i, int i2, int i3, int i4, boolean z, TE1 te1, C3841eW2 c3841eW2) {
        C6554pM1 c6554pM1;
        if (this.f != null) {
            throw new IllegalStateException("already connected".toString());
        }
        W2 w2 = this.b.a;
        List list = w2.k;
        AP ap = new AP(list);
        if (w2.c == null) {
            if (!list.contains(C9063zP.f)) {
                throw new C7303sM1(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.b.a.i.d;
            C6948qw1 c6948qw1 = C6948qw1.a;
            if (!C6948qw1.a.h(str)) {
                throw new C7303sM1(new UnknownServiceException(AbstractC1815Rl1.g("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (w2.j.contains(OD1.H2_PRIOR_KNOWLEDGE)) {
            throw new C7303sM1(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        C7303sM1 c7303sM1 = null;
        do {
            try {
                C6554pM1 c6554pM12 = this.b;
                if (c6554pM12.a.c != null && c6554pM12.b.type() == Proxy.Type.HTTP) {
                    f(i, i2, i3, c3841eW2);
                    if (this.c == null) {
                        c6554pM1 = this.b;
                        if (c6554pM1.a.c == null && c6554pM1.b.type() == Proxy.Type.HTTP && this.c == null) {
                            throw new C7303sM1(new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        this.q = System.nanoTime();
                        return;
                    }
                } else {
                    e(i, i2, c3841eW2);
                }
                g(ap, i4, c3841eW2);
                InetSocketAddress inetSocketAddress = this.b.c;
                c6554pM1 = this.b;
                if (c6554pM1.a.c == null) {
                }
                this.q = System.nanoTime();
                return;
            } catch (IOException e) {
                Socket socket = this.d;
                if (socket != null) {
                    AbstractC1013Js2.e(socket);
                }
                Socket socket2 = this.c;
                if (socket2 != null) {
                    AbstractC1013Js2.e(socket2);
                }
                this.d = null;
                this.c = null;
                this.h = null;
                this.i = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.o = 1;
                InetSocketAddress inetSocketAddress2 = this.b.c;
                if (c7303sM1 == null) {
                    c7303sM1 = new C7303sM1(e);
                } else {
                    AbstractC4817iP2.c(c7303sM1.N, e);
                    c7303sM1.O = e;
                }
                if (!z) {
                    throw c7303sM1;
                }
                ap.d = true;
                if (!ap.c) {
                    throw c7303sM1;
                }
                if (e instanceof ProtocolException) {
                    throw c7303sM1;
                }
                if (e instanceof InterruptedIOException) {
                    throw c7303sM1;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw c7303sM1;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw c7303sM1;
                }
            }
        } while (e instanceof SSLException);
        throw c7303sM1;
    }

    public final void e(int i, int i2, C3841eW2 c3841eW2) {
        int i3 = 0;
        int i4 = 1;
        C6554pM1 c6554pM1 = this.b;
        Proxy proxy = c6554pM1.b;
        W2 w2 = c6554pM1.a;
        Proxy.Type type = proxy.type();
        int i5 = type == null ? -1 : UE1.a[type.ordinal()];
        Socket createSocket = (i5 == 1 || i5 == 2) ? w2.b.createSocket() : new Socket(proxy);
        this.c = createSocket;
        InetSocketAddress inetSocketAddress = this.b.c;
        c3841eW2.getClass();
        createSocket.setSoTimeout(i2);
        try {
            C6948qw1 c6948qw1 = C6948qw1.a;
            C6948qw1.a.e(createSocket, this.b.c, i);
            try {
                Logger logger = AbstractC1907Si1.a;
                G62 g62 = new G62(createSocket);
                this.h = new PE1(new C0450Ei(i3, g62, new C0450Ei(i4, createSocket.getInputStream(), g62)));
                G62 g622 = new G62(createSocket);
                this.i = new OE1(new C0346Di(i3, g622, new C0346Di(i4, createSocket.getOutputStream(), g622)));
            } catch (NullPointerException e) {
                if (TX2.b(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(int i, int i2, int i3, C3841eW2 c3841eW2) {
        OJ1 oj1 = new OJ1();
        C6554pM1 c6554pM1 = this.b;
        oj1.a = c6554pM1.a.i;
        oj1.d("CONNECT", null);
        W2 w2 = c6554pM1.a;
        oj1.c.p("Host", AbstractC1013Js2.w(w2.i, true));
        oj1.c.p("Proxy-Connection", "Keep-Alive");
        oj1.c.p("User-Agent", "okhttp/4.12.0");
        PJ1 a = oj1.a();
        IK1 ik1 = new IK1();
        ik1.a = a;
        ik1.b = OD1.HTTP_1_1;
        ik1.c = 407;
        ik1.d = "Preemptive Authenticate";
        ik1.g = AbstractC1013Js2.c;
        ik1.k = -1L;
        ik1.l = -1L;
        ik1.f.p("Proxy-Authenticate", "OkHttp-Preemptive");
        ik1.a();
        w2.f.getClass();
        e(i, i2, c3841eW2);
        String str = "CONNECT " + AbstractC1013Js2.w(a.a, true) + " HTTP/1.1";
        PE1 pe1 = this.h;
        OE1 oe1 = this.i;
        C2872af c2872af = new C2872af(null, this, pe1, oe1);
        C3655dm2 f = pe1.N.f();
        long j = i2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        f.g(j, timeUnit);
        oe1.N.f().g(i3, timeUnit);
        c2872af.q(a.c, str);
        c2872af.c();
        IK1 g = c2872af.g(false);
        g.a = a;
        JK1 a2 = g.a();
        long k = AbstractC1013Js2.k(a2);
        if (k != -1) {
            C5419kp0 l = c2872af.l(k);
            AbstractC1013Js2.u(l, Reader.READ_DONE, timeUnit);
            l.close();
        }
        int i4 = a2.Q;
        if (i4 != 200) {
            if (i4 != 407) {
                throw new IOException(AbstractC4244g8.j("Unexpected response code for CONNECT: ", i4));
            }
            w2.f.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!pe1.O.K() || !oe1.O.K()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    public final void g(AP ap, int i, C3841eW2 c3841eW2) {
        SSLSocket sSLSocket;
        SSLSocket sSLSocket2;
        String str;
        int i2 = 0;
        int i3 = 1;
        W2 w2 = this.b.a;
        SSLSocketFactory sSLSocketFactory = w2.c;
        OD1 od1 = OD1.HTTP_1_1;
        if (sSLSocketFactory == null) {
            List list = w2.j;
            OD1 od12 = OD1.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(od12)) {
                this.d = this.c;
                this.f = od1;
                return;
            } else {
                this.d = this.c;
                this.f = od12;
                l(i);
                return;
            }
        }
        c3841eW2.getClass();
        W2 w22 = this.b.a;
        SSLSocketFactory sSLSocketFactory2 = w22.c;
        try {
            Socket socket = this.c;
            C1414Np0 c1414Np0 = w22.i;
            sSLSocket2 = (SSLSocket) sSLSocketFactory2.createSocket(socket, c1414Np0.d, c1414Np0.e, true);
        } catch (Throwable th) {
            th = th;
            sSLSocket = null;
        }
        try {
            C9063zP a = ap.a(sSLSocket2);
            if (a.b) {
                C6948qw1 c6948qw1 = C6948qw1.a;
                C6948qw1.a.d(sSLSocket2, w22.i.d, w22.j);
            }
            sSLSocket2.startHandshake();
            SSLSession session = sSLSocket2.getSession();
            C8656xm0 c = HT2.c(session);
            if (!w22.d.verify(w22.i.d, session)) {
                List a2 = c.a();
                if (!(true ^ a2.isEmpty())) {
                    throw new SSLPeerUnverifiedException("Hostname " + w22.i.d + " not verified (no certificates)");
                }
                X509Certificate x509Certificate = (X509Certificate) a2.get(0);
                StringBuilder sb = new StringBuilder("\n              |Hostname ");
                sb.append(w22.i.d);
                sb.append(" not verified:\n              |    certificate: ");
                C2756aC c2756aC = C2756aC.c;
                sb.append(AbstractC4857iZ2.b(x509Certificate));
                sb.append("\n              |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(SK.d0(C0660Gi1.a(x509Certificate, 2), C0660Gi1.a(x509Certificate, 7)));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(AbstractC1668Qa2.i(sb.toString()));
            }
            C2756aC c2756aC2 = w22.e;
            this.e = new C8656xm0(c.a, c.b, c.c, new GR0(c2756aC2, c, w22, 17));
            c2756aC2.a(w22.i.d, new C7450sx0(this, 29));
            if (a.b) {
                C6948qw1 c6948qw12 = C6948qw1.a;
                str = C6948qw1.a.f(sSLSocket2);
            } else {
                str = null;
            }
            this.d = sSLSocket2;
            Logger logger = AbstractC1907Si1.a;
            G62 g62 = new G62(sSLSocket2);
            this.h = new PE1(new C0450Ei(i2, g62, new C0450Ei(i3, sSLSocket2.getInputStream(), g62)));
            G62 g622 = new G62(sSLSocket2);
            this.i = new OE1(new C0346Di(i2, g622, new C0346Di(i3, sSLSocket2.getOutputStream(), g622)));
            if (str != null) {
                od1 = XT2.a(str);
            }
            this.f = od1;
            C6948qw1 c6948qw13 = C6948qw1.a;
            C6948qw1.a.a(sSLSocket2);
            if (this.f == OD1.HTTP_2) {
                l(i);
            }
        } catch (Throwable th2) {
            th = th2;
            sSLSocket = sSLSocket2;
            if (sSLSocket != null) {
                C6948qw1 c6948qw14 = C6948qw1.a;
                C6948qw1.a.a(sSLSocket);
            }
            if (sSLSocket != null) {
                AbstractC1013Js2.e(sSLSocket);
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a5, code lost:
    
        if (defpackage.C0660Gi1.c(r0, (java.security.cert.X509Certificate) r10.get(0)) != false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(W2 w2, ArrayList arrayList) {
        C8656xm0 c8656xm0;
        byte[] bArr = AbstractC1013Js2.a;
        if (this.p.size() < this.o && !this.j) {
            C6554pM1 c6554pM1 = this.b;
            if (!c6554pM1.a.a(w2)) {
                return false;
            }
            C1414Np0 c1414Np0 = w2.i;
            String str = c1414Np0.d;
            W2 w22 = c6554pM1.a;
            if (TX2.b(str, w22.i.d)) {
                return true;
            }
            if (this.g != null && arrayList != null && !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C6554pM1 c6554pM12 = (C6554pM1) it.next();
                    Proxy.Type type = c6554pM12.b.type();
                    Proxy.Type type2 = Proxy.Type.DIRECT;
                    if (type == type2 && c6554pM1.b.type() == type2) {
                        if (TX2.b(c6554pM1.c, c6554pM12.c)) {
                            if (w2.d != C0660Gi1.a) {
                                return false;
                            }
                            byte[] bArr2 = AbstractC1013Js2.a;
                            C1414Np0 c1414Np02 = w22.i;
                            if (c1414Np0.e == c1414Np02.e) {
                                String str2 = c1414Np02.d;
                                String str3 = c1414Np0.d;
                                if (!TX2.b(str3, str2)) {
                                    if (!this.k && (c8656xm0 = this.e) != null) {
                                        List a = c8656xm0.a();
                                        if (!a.isEmpty()) {
                                        }
                                    }
                                }
                                try {
                                    C2756aC c2756aC = w2.e;
                                    c2756aC.a(str3, new C4224g3(c2756aC, this.e.a(), str3, 9));
                                    return true;
                                } catch (SSLPeerUnverifiedException unused) {
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z) {
        long j;
        byte[] bArr = AbstractC1013Js2.a;
        long nanoTime = System.nanoTime();
        Socket socket = this.c;
        Socket socket2 = this.d;
        PE1 pe1 = this.h;
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        C0063Ap0 c0063Ap0 = this.g;
        if (c0063Ap0 != null) {
            synchronized (c0063Ap0) {
                if (c0063Ap0.T) {
                    return false;
                }
                if (c0063Ap0.c0 < c0063Ap0.b0) {
                    if (nanoTime >= c0063Ap0.d0) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j = nanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                boolean z2 = !pe1.K();
                socket2.setSoTimeout(soTimeout);
                return z2;
            } catch (Throwable th) {
                socket2.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final N50 j(C0868Ii1 c0868Ii1, ME0 me0) {
        Socket socket = this.d;
        PE1 pe1 = this.h;
        OE1 oe1 = this.i;
        C0063Ap0 c0063Ap0 = this.g;
        if (c0063Ap0 != null) {
            return new C0167Bp0(c0868Ii1, this, me0, c0063Ap0);
        }
        int i = me0.d;
        socket.setSoTimeout(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        pe1.N.f().g(i, timeUnit);
        oe1.N.f().g(me0.e, timeUnit);
        return new C2872af(c0868Ii1, this, pe1, oe1);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l(int i) {
        Socket socket = this.d;
        PE1 pe1 = this.h;
        OE1 oe1 = this.i;
        socket.setSoTimeout(0);
        C6885qg2 c6885qg2 = C6885qg2.h;
        C6169np0 c6169np0 = new C6169np0(c6885qg2);
        String str = this.b.a.i.d;
        c6169np0.P = socket;
        c6169np0.Q = AbstractC1013Js2.g + ' ' + str;
        c6169np0.R = pe1;
        c6169np0.S = oe1;
        c6169np0.T = this;
        c6169np0.N = i;
        C0063Ap0 c0063Ap0 = new C0063Ap0(c6169np0);
        this.g = c0063Ap0;
        C8585xU1 c8585xU1 = C0063Ap0.o0;
        this.o = (c8585xU1.a & 16) != 0 ? c8585xU1.b[4] : Reader.READ_DONE;
        C0895Ip0 c0895Ip0 = c0063Ap0.l0;
        synchronized (c0895Ip0) {
            try {
                if (c0895Ip0.R) {
                    throw new IOException("closed");
                }
                if (c0895Ip0.O) {
                    Logger logger = C0895Ip0.T;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(AbstractC1013Js2.i(">> CONNECTION " + AbstractC5919mp0.a.e(), new Object[0]));
                    }
                    c0895Ip0.N.l(AbstractC5919mp0.a);
                    c0895Ip0.N.flush();
                }
            } finally {
            }
        }
        C0895Ip0 c0895Ip02 = c0063Ap0.l0;
        C8585xU1 c8585xU12 = c0063Ap0.e0;
        synchronized (c0895Ip02) {
            try {
                if (c0895Ip02.R) {
                    throw new IOException("closed");
                }
                c0895Ip02.g(0, Integer.bitCount(c8585xU12.a) * 6, 4, 0);
                int i2 = 0;
                while (i2 < 10) {
                    boolean z = true;
                    if (((1 << i2) & c8585xU12.a) == 0) {
                        z = false;
                    }
                    if (z) {
                        c0895Ip02.N.u(i2 != 4 ? i2 != 7 ? i2 : 4 : 3);
                        c0895Ip02.N.x(c8585xU12.b[i2]);
                    }
                    i2++;
                }
                c0895Ip02.N.flush();
            } finally {
            }
        }
        if (c0063Ap0.e0.a() != 65535) {
            c0063Ap0.l0.z(0, r0 - 65535);
        }
        c6885qg2.f().c(new C8668xp0(c0063Ap0.Q, 2, c0063Ap0.m0), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        C6554pM1 c6554pM1 = this.b;
        sb.append(c6554pM1.a.i.d);
        sb.append(':');
        sb.append(c6554pM1.a.i.e);
        sb.append(", proxy=");
        sb.append(c6554pM1.b);
        sb.append(" hostAddress=");
        sb.append(c6554pM1.c);
        sb.append(" cipherSuite=");
        C8656xm0 c8656xm0 = this.e;
        if (c8656xm0 == null || (obj = c8656xm0.b) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f);
        sb.append('}');
        return sb.toString();
    }
}
