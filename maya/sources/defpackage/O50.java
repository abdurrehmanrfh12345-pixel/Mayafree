package defpackage;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes2.dex */
public final class O50 {
    public final U00 a;
    public final W2 b;
    public final TE1 c;
    public final C3841eW2 d;
    public LE0 e;
    public C6169np0 f;
    public int g;
    public int h;
    public int i;
    public C6554pM1 j;

    public O50(U00 u00, W2 w2, TE1 te1) {
        C3841eW2 c3841eW2 = C3841eW2.R;
        this.a = u00;
        this.b = w2;
        this.c = te1;
        this.d = c3841eW2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x032d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WE1 a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        ArrayList arrayList;
        String str;
        int i5;
        List list;
        boolean contains;
        C2258Vs0 c2258Vs0;
        boolean z3;
        Socket k;
        while (!this.c.c0) {
            WE1 we1 = this.c.W;
            if (we1 != null) {
                synchronized (we1) {
                    if (!we1.j) {
                        C1414Np0 c1414Np0 = we1.b.a.i;
                        C1414Np0 c1414Np02 = this.b.i;
                        if (c1414Np0.e == c1414Np02.e && TX2.b(c1414Np0.d, c1414Np02.d)) {
                            k = null;
                        }
                    }
                    k = this.c.k();
                }
                if (this.c.W != null) {
                    if (k != null) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    z3 = z2;
                    if (we1.i(z3)) {
                        return we1;
                    }
                    we1.k();
                    if (this.j == null) {
                        LE0 le0 = this.e;
                        if (le0 != null ? le0.a() : true) {
                            continue;
                        } else {
                            C6169np0 c6169np0 = this.f;
                            if (!(c6169np0 != null ? c6169np0.a() : true)) {
                                throw new IOException("exhausted all routes");
                            }
                        }
                    }
                } else {
                    if (k != null) {
                        AbstractC1013Js2.e(k);
                    }
                    this.d.getClass();
                }
            }
            this.g = 0;
            this.h = 0;
            this.i = 0;
            if (this.a.a(this.b, this.c, null, false)) {
                we1 = this.c.W;
                this.d.getClass();
            } else {
                C6554pM1 c6554pM1 = this.j;
                try {
                    if (c6554pM1 != null) {
                        this.j = null;
                    } else {
                        LE0 le02 = this.e;
                        if (le02 == null || !le02.a()) {
                            C6169np0 c6169np02 = this.f;
                            if (c6169np02 == null) {
                                W2 w2 = this.b;
                                TE1 te1 = this.c;
                                c6169np02 = new C6169np0(w2, te1.N.p0, te1, this.d);
                                this.f = c6169np02;
                            }
                            if (!c6169np02.a()) {
                                throw new NoSuchElementException();
                            }
                            arrayList = new ArrayList();
                            while (c6169np02.N < ((List) c6169np02.R).size()) {
                                boolean z4 = c6169np02.N < ((List) c6169np02.R).size();
                                W2 w22 = (W2) c6169np02.O;
                                if (!z4) {
                                    throw new SocketException("No route to " + w22.i.d + "; exhausted proxy configurations: " + ((List) c6169np02.R));
                                }
                                List list2 = (List) c6169np02.R;
                                int i6 = c6169np02.N;
                                c6169np02.N = i6 + 1;
                                Proxy proxy = (Proxy) list2.get(i6);
                                ArrayList arrayList2 = new ArrayList();
                                c6169np02.S = arrayList2;
                                if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                    C1414Np0 c1414Np03 = w22.i;
                                    str = c1414Np03.d;
                                    i5 = c1414Np03.e;
                                } else {
                                    SocketAddress address = proxy.address();
                                    if (!(address instanceof InetSocketAddress)) {
                                        throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + address.getClass()).toString());
                                    }
                                    InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                                    InetAddress address2 = inetSocketAddress.getAddress();
                                    str = address2 == null ? inetSocketAddress.getHostName() : address2.getHostAddress();
                                    i5 = inetSocketAddress.getPort();
                                }
                                if (1 > i5 || i5 >= 65536) {
                                    throw new SocketException("No route to " + str + ':' + i5 + "; port is out of range");
                                }
                                if (proxy.type() == Proxy.Type.SOCKS) {
                                    arrayList2.add(InetSocketAddress.createUnresolved(str, i5));
                                } else {
                                    if (AbstractC1013Js2.f.e(str)) {
                                        list = Collections.singletonList(InetAddress.getByName(str));
                                    } else {
                                        ((C3841eW2) c6169np02.Q).getClass();
                                        w22.a.getClass();
                                        try {
                                            List K = AbstractC6140ni.K(InetAddress.getAllByName(str));
                                            if (K.isEmpty()) {
                                                throw new UnknownHostException(w22.a + " returned no addresses for " + str);
                                            }
                                            list = K;
                                        } catch (NullPointerException e) {
                                            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
                                            unknownHostException.initCause(e);
                                            throw unknownHostException;
                                        }
                                    }
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList2.add(new InetSocketAddress((InetAddress) it.next(), i5));
                                    }
                                }
                                Iterator it2 = ((List) c6169np02.S).iterator();
                                while (it2.hasNext()) {
                                    C6554pM1 c6554pM12 = new C6554pM1((W2) c6169np02.O, proxy, (InetSocketAddress) it2.next());
                                    C2258Vs0 c2258Vs02 = (C2258Vs0) c6169np02.P;
                                    synchronized (c2258Vs02) {
                                        contains = ((LinkedHashSet) c2258Vs02.O).contains(c6554pM12);
                                    }
                                    if (contains) {
                                        ((ArrayList) c6169np02.T).add(c6554pM12);
                                    } else {
                                        arrayList.add(c6554pM12);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    break;
                                }
                            }
                            if (arrayList.isEmpty()) {
                                YK.w((ArrayList) c6169np02.T, arrayList);
                                ((ArrayList) c6169np02.T).clear();
                            }
                            LE0 le03 = new LE0(arrayList);
                            this.e = le03;
                            if (this.c.c0) {
                                throw new IOException("Canceled");
                            }
                            if (this.a.a(this.b, this.c, arrayList, false)) {
                                we1 = this.c.W;
                                this.d.getClass();
                            } else {
                                if (!le03.a()) {
                                    throw new NoSuchElementException();
                                }
                                int i7 = le03.b;
                                le03.b = i7 + 1;
                                c6554pM1 = (C6554pM1) arrayList.get(i7);
                                WE1 we12 = new WE1(c6554pM1);
                                this.c.e0 = we12;
                                we12.c(i, i2, i3, i4, z, this.c, this.d);
                                this.c.e0 = null;
                                c2258Vs0 = this.c.N.p0;
                                synchronized (c2258Vs0) {
                                    ((LinkedHashSet) c2258Vs0.O).remove(c6554pM1);
                                }
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    WE1 we13 = this.c.W;
                                    this.j = c6554pM1;
                                    AbstractC1013Js2.e(we12.d);
                                    this.d.getClass();
                                    we1 = we13;
                                } else {
                                    synchronized (we12) {
                                        U00 u00 = this.a;
                                        u00.getClass();
                                        byte[] bArr = AbstractC1013Js2.a;
                                        ((ConcurrentLinkedQueue) u00.e).add(we12);
                                        ((C6635pg2) u00.c).c((C8668xp0) u00.d, 0L);
                                        this.c.b(we12);
                                    }
                                    this.d.getClass();
                                    z3 = z2;
                                    we1 = we12;
                                    if (we1.i(z3)) {
                                    }
                                }
                            }
                        } else {
                            LE0 le04 = this.e;
                            if (!le04.a()) {
                                throw new NoSuchElementException();
                            }
                            int i8 = le04.b;
                            le04.b = i8 + 1;
                            c6554pM1 = (C6554pM1) le04.a.get(i8);
                        }
                    }
                    we12.c(i, i2, i3, i4, z, this.c, this.d);
                    this.c.e0 = null;
                    c2258Vs0 = this.c.N.p0;
                    synchronized (c2258Vs0) {
                    }
                } catch (Throwable th) {
                    this.c.e0 = null;
                    throw th;
                }
                arrayList = null;
                WE1 we122 = new WE1(c6554pM1);
                this.c.e0 = we122;
            }
            z3 = z2;
            if (we1.i(z3)) {
            }
        }
        throw new IOException("Canceled");
    }

    public final void b(IOException iOException) {
        this.j = null;
        if ((iOException instanceof C0941Ja2) && ((C0941Ja2) iOException).N == 8) {
            this.g++;
        } else if (iOException instanceof C8563xP) {
            this.h++;
        } else {
            this.i++;
        }
    }
}
