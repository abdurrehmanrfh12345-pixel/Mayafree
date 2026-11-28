package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.SystemClock;
import java.io.File;
import java.io.Serializable;
import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.SocketFactory;

/* renamed from: a32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2723a32 {
    public static final C3160bo0 I = new C3160bo0(14);
    public static final C6534pH1 J = new C6534pH1("[^\\p{L}\\p{M}\\p{N}]+");
    public static volatile C2723a32 K;
    public final ME1 A;
    public final C4625he1 B;
    public volatile long C;
    public volatile Map D;
    public volatile F82 E;
    public volatile InterfaceC1974Sz0 F;
    public volatile String G;
    public volatile InterfaceC0543Ff0 H;
    public final Context a;
    public final C3455cz1 b;
    public final C2909ao0 c;
    public final AS d;
    public final M92 e;
    public final ME1 f;
    public final M92 g;
    public final ME1 h;
    public final M92 i;
    public final ME1 j;
    public C1279Mh1 k;
    public volatile ConcurrentHashMap.KeySetView l;
    public final Object m;
    public final ConcurrentHashMap n;
    public final ConcurrentHashMap o;
    public final ConcurrentHashMap p;
    public final ConcurrentHashMap.KeySetView q;
    public final ConcurrentHashMap r;
    public final ConcurrentHashMap s;
    public final ConcurrentHashMap t;
    public final ConcurrentHashMap u;
    public final ConcurrentHashMap v;
    public final ConcurrentHashMap w;
    public volatile long x;
    public final ConcurrentHashMap y;
    public final M92 z;

    public C2723a32(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        C1310Mp0 c1310Mp0 = C3455cz1.j;
        C3455cz1 c3455cz1 = C3455cz1.k;
        if (c3455cz1 == null) {
            synchronized (c1310Mp0) {
                c3455cz1 = C3455cz1.k;
                if (c3455cz1 == null) {
                    c3455cz1 = new C3455cz1(applicationContext.getApplicationContext(), 2);
                    C3455cz1.k = c3455cz1;
                }
            }
        }
        this.b = c3455cz1;
        this.c = new C2909ao0();
        this.d = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        M92 b = AbstractC8066vP2.b(Boolean.FALSE);
        this.e = b;
        this.f = new ME1(b);
        H30 h30 = H30.N;
        M92 b2 = AbstractC8066vP2.b(h30);
        this.g = b2;
        this.h = new ME1(b2);
        M92 b3 = AbstractC8066vP2.b(h30);
        this.i = b3;
        this.j = new ME1(b3);
        this.m = new Object();
        this.n = new ConcurrentHashMap();
        this.o = new ConcurrentHashMap();
        this.p = new ConcurrentHashMap();
        this.q = ConcurrentHashMap.newKeySet();
        this.r = new ConcurrentHashMap();
        this.s = new ConcurrentHashMap();
        this.t = new ConcurrentHashMap();
        this.u = new ConcurrentHashMap();
        this.v = new ConcurrentHashMap();
        this.w = new ConcurrentHashMap();
        this.y = new ConcurrentHashMap();
        I30 i30 = I30.N;
        M92 b4 = AbstractC8066vP2.b(i30);
        this.z = b4;
        this.A = new ME1(b4);
        this.B = SN2.a();
        this.D = i30;
        this.G = "";
        I();
        try {
            Object systemService = applicationContext.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), new FX(this, 6));
            }
        } catch (Exception e) {
            e.getMessage();
        }
        this.c.b = new A31(this, 1);
        t().b = new A12(this, 0);
        t().c = new B12(this, 0);
        u().r = new A31(this, 2);
        u().s = new A12(this, 1);
        u().t = new A12(this, 2);
        u().u = new B12(this, 1);
    }

    public static void N(C2723a32 c2723a32) {
        if (((Boolean) c2723a32.e.getValue()).booleanValue()) {
            return;
        }
        M92 m92 = c2723a32.e;
        Boolean bool = Boolean.TRUE;
        m92.getClass();
        m92.j(null, bool);
        ConcurrentHashMap.KeySetView newKeySet = ConcurrentHashMap.newKeySet();
        c2723a32.l = newKeySet;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C1279Mh1 c1279Mh1 = new C1279Mh1(c2723a32.a);
        c2723a32.k = c1279Mh1;
        c1279Mh1.d(new B12(c2723a32, 2), new YD0(c2723a32, newKeySet, elapsedRealtime, 1));
        KX2.d(c2723a32.d, null, 0, new R22(c2723a32, newKeySet, null), 3);
        KX2.d(c2723a32.d, null, 0, new S22(7000L, null, c2723a32), 3);
    }

    public static Set Q(String str) {
        List h = J.h(0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : h) {
            if (((String) obj).length() > 1) {
                arrayList.add(obj);
            }
        }
        return SK.t0(arrayList);
    }

    public static C1727Qp1 R(String str) {
        Integer k;
        int P = AbstractC1564Pa2.P(str, '#', 0, 6);
        if (P > 0 && (k = AbstractC2292Wa2.k(10, str.substring(P + 1))) != null) {
            return new C1727Qp1(str.substring(0, P), k);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C2723a32 c2723a32, C8970z12 c8970z12, int i, String str, CS cs) {
        C4474h22 c4474h22;
        int i2;
        R12 r12;
        Object x;
        C8970z12 c8970z122;
        C2723a32 c2723a322;
        int i3;
        String str2;
        InterfaceC7417sp interfaceC7417sp;
        T12 r122;
        c2723a32.getClass();
        if (cs instanceof C4474h22) {
            c4474h22 = (C4474h22) cs;
            int i4 = c4474h22.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c4474h22.W = i4 - Integer.MIN_VALUE;
                C4474h22 c4474h222 = c4474h22;
                Object obj = c4474h222.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c4474h222.W;
                if (i2 != 0) {
                    LX2.c(obj);
                    c2723a32.z(c8970z12.a, c8970z12.h, true);
                    c2723a32.G();
                    r12 = new R12(c8970z12.b(), EnumC2970b22.W, null);
                    C8970z12 e = c2723a32.b.e(c8970z12.a);
                    if (e != null) {
                        c4474h222.Q = c2723a32;
                        c4474h222.R = str;
                        c4474h222.S = r12;
                        c4474h222.T = i;
                        c4474h222.W = 1;
                        x = c2723a32.x(e, c4474h222);
                        if (x == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    return r12;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c4474h222.T;
                    c8970z122 = (C8970z12) c4474h222.S;
                    str2 = c4474h222.R;
                    c2723a322 = c4474h222.Q;
                    LX2.c(obj);
                    interfaceC7417sp = (InterfaceC7417sp) obj;
                    if (!(interfaceC7417sp instanceof C7167rp)) {
                        r122 = c2723a322.l(c8970z122, i3, str2, ((C7167rp) interfaceC7417sp).a);
                    } else {
                        if (!(interfaceC7417sp instanceof C6918qp)) {
                            throw new RuntimeException();
                        }
                        r122 = new R12(c8970z122.b(), EnumC2970b22.P, null);
                    }
                    return r122;
                }
                i = c4474h222.T;
                R12 r123 = (R12) c4474h222.S;
                str = c4474h222.R;
                C2723a32 c2723a323 = c4474h222.Q;
                LX2.c(obj);
                r12 = r123;
                c2723a32 = c2723a323;
                x = obj;
                c8970z122 = (C8970z12) x;
                if (c8970z122 != null) {
                    c2723a32.getClass();
                    String o = o(c8970z122);
                    if (o != null) {
                        C1621Pp t = c2723a32.t();
                        c4474h222.Q = c2723a32;
                        c4474h222.R = str;
                        c4474h222.S = c8970z122;
                        c4474h222.T = i;
                        c4474h222.W = 2;
                        obj = t.g(o, c8970z122.h, i, str, c4474h222);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        String str3 = str;
                        c2723a322 = c2723a32;
                        i3 = i;
                        str2 = str3;
                        interfaceC7417sp = (InterfaceC7417sp) obj;
                        if (!(interfaceC7417sp instanceof C7167rp)) {
                        }
                        return r122;
                    }
                }
                return r12;
            }
        }
        c4474h22 = new C4474h22(c2723a32, cs);
        C4474h22 c4474h2222 = c4474h22;
        Object obj2 = c4474h2222.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c4474h2222.W;
        if (i2 != 0) {
        }
        c8970z122 = (C8970z12) x;
        if (c8970z122 != null) {
        }
        return r12;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(C2723a32 c2723a32, C8970z12 c8970z12, CS cs) {
        C5475l22 c5475l22;
        int i;
        boolean z;
        long currentTimeMillis;
        InterfaceC4421gq0 interfaceC4421gq0;
        C2723a32 c2723a322 = c2723a32;
        C8970z12 c8970z122 = c8970z12;
        c2723a32.getClass();
        if (cs instanceof C5475l22) {
            c5475l22 = (C5475l22) cs;
            int i2 = c5475l22.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5475l22.V = i2 - Integer.MIN_VALUE;
                Object obj = c5475l22.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5475l22.V;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                z = true;
                if (i != 0) {
                    LX2.c(obj);
                    currentTimeMillis = System.currentTimeMillis();
                    if (c8970z12.d() != 4) {
                        Boolean bool = c8970z122.n;
                        if (bool != null) {
                            boolean booleanValue = bool.booleanValue();
                            long j = c8970z122.o;
                            if (!booleanValue) {
                            }
                        }
                        Locale locale = Locale.ROOT;
                        String str = c8970z122.a;
                        String lowerCase = str.toLowerCase(locale);
                        ConcurrentHashMap concurrentHashMap = c2723a322.w;
                        Long l = (Long) concurrentHashMap.get(lowerCase);
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if ((l == null || elapsedRealtime - l.longValue() >= 600000) && c2723a32.w()) {
                            concurrentHashMap.put(lowerCase, new Long(elapsedRealtime));
                            C6915qo0 u = c2723a32.u();
                            c5475l22.Q = c2723a322;
                            c5475l22.R = c8970z122;
                            c5475l22.S = currentTimeMillis;
                            c5475l22.V = 1;
                            obj = KX2.h(AbstractC7349sY.b, new C4914io0(str, u, null), c5475l22);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                    }
                    return c0589Fq2;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j2 = c5475l22.S;
                C8970z12 c8970z123 = c5475l22.R;
                C2723a32 c2723a323 = c5475l22.Q;
                LX2.c(obj);
                currentTimeMillis = j2;
                c2723a322 = c2723a323;
                c8970z122 = c8970z123;
                interfaceC4421gq0 = (InterfaceC4421gq0) obj;
                if (!TX2.b(interfaceC4421gq0, C4170fq0.a)) {
                    if (!TX2.b(interfaceC4421gq0, C3668dq0.a)) {
                        if (!TX2.b(interfaceC4421gq0, C3919eq0.a)) {
                            throw new RuntimeException();
                        }
                        return c0589Fq2;
                    }
                    z = false;
                }
                c2723a322.b.g(new C5725m22(currentTimeMillis, z), c8970z122.a);
                if (!Boolean.valueOf(z).equals(c8970z122.n)) {
                    c2723a322.I();
                }
                return c0589Fq2;
            }
        }
        c5475l22 = new C5475l22(c2723a322, cs);
        Object obj2 = c5475l22.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5475l22.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        z = true;
        if (i != 0) {
        }
        interfaceC4421gq0 = (InterfaceC4421gq0) obj2;
        if (!TX2.b(interfaceC4421gq0, C4170fq0.a)) {
        }
        c2723a322.b.g(new C5725m22(currentTimeMillis, z), c8970z122.a);
        if (!Boolean.valueOf(z).equals(c8970z122.n)) {
        }
        return c0589Fq22;
    }

    public static final O12 d(C2723a32 c2723a32, InterfaceC8172vq0 interfaceC8172vq0) {
        c2723a32.getClass();
        boolean z = interfaceC8172vq0 instanceof C7172rq0;
        H12 h12 = H12.a;
        if (z) {
            return h12;
        }
        if (TX2.b(interfaceC8172vq0, C7672tq0.a)) {
            return L12.a;
        }
        if (TX2.b(interfaceC8172vq0, C6923qq0.a)) {
            return E12.a;
        }
        if (TX2.b(interfaceC8172vq0, C7922uq0.a)) {
            return N12.a;
        }
        if (TX2.b(interfaceC8172vq0, C6173nq0.a)) {
            return F12.a;
        }
        if (interfaceC8172vq0 instanceof C6423oq0) {
            return new G12(((C6423oq0) interfaceC8172vq0).a);
        }
        if (TX2.b(interfaceC8172vq0, C6673pq0.a)) {
            return h12;
        }
        if (TX2.b(interfaceC8172vq0, C5923mq0.a)) {
            return C12.a;
        }
        if (TX2.b(interfaceC8172vq0, C7422sq0.a)) {
            return K12.a;
        }
        throw new RuntimeException();
    }

    public static final R12 e(C2723a32 c2723a32, C8970z12 c8970z12) {
        R12 r12;
        c2723a32.getClass();
        int C = AbstractC8195vw.C(c8970z12.d());
        if (C == 0) {
            return null;
        }
        if (C == 1) {
            r12 = new R12(c8970z12.b(), c8970z12.k ? EnumC2970b22.W : EnumC2970b22.V, null);
        } else {
            if (C != 2) {
                if (C == 3) {
                    return null;
                }
                throw new RuntimeException();
            }
            r12 = new R12(c8970z12.b(), EnumC2970b22.X, null);
        }
        return r12;
    }

    public static final R12 f(C2723a32 c2723a32, C8970z12 c8970z12) {
        c2723a32.getClass();
        c2723a32.z(c8970z12.a, c8970z12.h, false);
        c2723a32.G();
        return new R12(c8970z12.b(), EnumC2970b22.V, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00ec, code lost:
    
        if (r2 == null) goto L41;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x002c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object g(C2723a32 c2723a32, C8970z12 c8970z12, boolean z, CS cs) {
        D22 d22;
        int i;
        long elapsedRealtime;
        C2723a32 c2723a322;
        Long l;
        String str;
        C7164ro0 c7164ro0;
        C0894Ip c0894Ip;
        C8970z12 c8970z122 = c8970z12;
        c2723a32.getClass();
        if (cs instanceof D22) {
            d22 = (D22) cs;
            int i2 = d22.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d22.W = i2 - Integer.MIN_VALUE;
                D22 d222 = d22;
                Object obj = d222.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = d222.W;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                switch (i) {
                    case 0:
                        LX2.c(obj);
                        String lowerCase = c8970z122.a.toLowerCase(Locale.ROOT);
                        elapsedRealtime = SystemClock.elapsedRealtime();
                        if (z && (!AbstractC2396Xa2.p(c8970z122.e)) && ((l = (Long) c2723a32.o.get(lowerCase)) == null || elapsedRealtime - l.longValue() > 60000)) {
                            d222.Q = c2723a32;
                            d222.R = c8970z122;
                            d222.S = lowerCase;
                            d222.T = elapsedRealtime;
                            d222.W = 1;
                            Object q = c2723a32.q(c8970z122, d222);
                            if (q == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c2723a322 = c2723a32;
                            str = lowerCase;
                            obj = q;
                            c7164ro0 = (C7164ro0) obj;
                            if (c7164ro0 == null) {
                                c2723a322.a(c8970z122.a, c8970z122.e, c7164ro0);
                                d222.Q = null;
                                d222.R = null;
                                d222.S = null;
                                d222.W = 2;
                                if (c2723a322.v(c8970z122.a, c8970z122.e, c7164ro0, c8970z122.h, d222) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                return c0589Fq2;
                            }
                            c2723a322.E(c8970z122.a, false);
                            if (c2723a322.K(str)) {
                                d222.Q = c2723a322;
                                d222.R = c8970z122;
                                d222.S = str;
                                d222.T = elapsedRealtime;
                                d222.W = 3;
                                obj = c2723a322.J(c8970z122, d222);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                            lowerCase = str;
                            if (!c8970z122.i) {
                            }
                            if (c8970z122.c()) {
                            }
                            return c0589Fq2;
                        }
                        c2723a322 = c2723a32;
                        if (!c8970z122.i && c8970z122.k) {
                            Long l2 = (Long) c2723a322.v.get(lowerCase);
                            if (l2 == null || elapsedRealtime - l2.longValue() >= 15000) {
                                c2723a322.v.put(lowerCase, new Long(elapsedRealtime));
                                d222.Q = null;
                                d222.R = null;
                                d222.S = null;
                                d222.W = 4;
                                if (c2723a322.x(c8970z122, d222) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                        } else if (c8970z122.c()) {
                            c2723a322.getClass();
                            String o = o(c8970z122);
                            if (o != null && c2723a322.t().d(o)) {
                                C1621Pp t = c2723a322.t();
                                C6089nV0 c6089nV0 = C6089nV0.a;
                                String a = C6089nV0.a(o);
                                if (a != null && (c0894Ip = (C0894Ip) t.e.get(a)) != null) {
                                    c0894Ip.g = SystemClock.elapsedRealtime();
                                }
                            } else if (TX2.b(c2723a322.p.get(lowerCase), Boolean.TRUE)) {
                                Long l3 = (Long) c2723a322.r.get(lowerCase);
                                if (l3 == null || elapsedRealtime - l3.longValue() > 120000) {
                                    d222.Q = null;
                                    d222.R = null;
                                    d222.S = null;
                                    d222.W = 5;
                                    if (c2723a322.H(c8970z122, d222) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                }
                            } else if (o != null) {
                                d222.Q = null;
                                d222.R = null;
                                d222.S = null;
                                d222.W = 6;
                                if (c2723a322.m(c8970z122, o, d222) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                        }
                        return c0589Fq2;
                    case 1:
                        long j = d222.T;
                        String str2 = d222.S;
                        C8970z12 c8970z123 = d222.R;
                        C2723a32 c2723a323 = d222.Q;
                        LX2.c(obj);
                        str = str2;
                        c8970z122 = c8970z123;
                        c2723a322 = c2723a323;
                        elapsedRealtime = j;
                        c7164ro0 = (C7164ro0) obj;
                        if (c7164ro0 == null) {
                        }
                        break;
                    case 2:
                    case 4:
                    case 5:
                    case 6:
                        LX2.c(obj);
                        return c0589Fq2;
                    case 3:
                        long j2 = d222.T;
                        String str3 = d222.S;
                        C8970z12 c8970z124 = d222.R;
                        C2723a32 c2723a324 = d222.Q;
                        LX2.c(obj);
                        str = str3;
                        c8970z122 = c8970z124;
                        c2723a322 = c2723a324;
                        elapsedRealtime = j2;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        d22 = new D22(c2723a32, cs);
        D22 d2222 = d22;
        Object obj2 = d2222.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = d2222.W;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object h(C2723a32 c2723a32, String str, int i, CS cs) {
        Q22 q22;
        int i2;
        C7164ro0 c7164ro0;
        if (cs instanceof Q22) {
            q22 = (Q22) cs;
            int i3 = q22.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                q22.V = i3 - Integer.MIN_VALUE;
                Object obj = q22.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = q22.V;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i2 != 0) {
                    LX2.c(obj);
                    q22.Q = c2723a32;
                    q22.R = str;
                    q22.S = i;
                    q22.V = 1;
                    C5744m71 c5744m71 = C2909ao0.d;
                    C2909ao0 c2909ao0 = c2723a32.c;
                    c2909ao0.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new C2342Wn0(c2909ao0, str, "", null), q22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return c0589Fq2;
                    }
                    i = q22.S;
                    str = q22.R;
                    c2723a32 = q22.Q;
                    LX2.c(obj);
                }
                c7164ro0 = (C7164ro0) obj;
                if (c7164ro0 != null) {
                    q22.Q = null;
                    q22.R = null;
                    q22.V = 2;
                    if (c2723a32.s(str, i, c7164ro0, q22) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return c0589Fq2;
            }
        }
        q22 = new Q22(c2723a32, cs);
        Object obj2 = q22.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = q22.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i2 != 0) {
        }
        c7164ro0 = (C7164ro0) obj2;
        if (c7164ro0 != null) {
        }
        return c0589Fq22;
    }

    public static final I12 i(C2723a32 c2723a32, C6100nY c6100nY, String str, boolean z) {
        String str2;
        String str3;
        M92 m92;
        Object value;
        ArrayList arrayList;
        String str4;
        String str5;
        String str6;
        String str7;
        List list;
        c2723a32.getClass();
        C7164ro0 c7164ro0 = c6100nY.a;
        String str8 = c7164ro0.a;
        C3455cz1 c3455cz1 = c2723a32.b;
        C8970z12 e = c3455cz1.e(str8);
        List list2 = c7164ro0.e;
        ArrayList arrayList2 = new ArrayList(UK.t(list2, 10));
        Iterator it = list2.iterator();
        while (true) {
            Object obj = null;
            r7 = null;
            C8720y12 c8720y12 = null;
            if (!it.hasNext()) {
                break;
            }
            C8910yn0 c8910yn0 = (C8910yn0) it.next();
            if (e != null && (list = e.m) != null) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (((C8720y12) next).b == c8910yn0.a) {
                        obj = next;
                        break;
                    }
                }
                c8720y12 = (C8720y12) obj;
            }
            int i = c8910yn0.a;
            String str9 = (c8720y12 == null || (str7 = c8720y12.d) == null) ? "" : str7;
            String str10 = (c8720y12 == null || (str6 = c8720y12.e) == null) ? "" : str6;
            String str11 = c8910yn0.e;
            if (AbstractC2396Xa2.p(str11) && (c8720y12 == null || (str11 = c8720y12.f) == null)) {
                str11 = "off";
            }
            arrayList2.add(new C8720y12(i, c7164ro0.a, c8910yn0.b, str9, str10, str11, c8720y12 != null ? c8720y12.g : false));
        }
        String str12 = (e == null || (str5 = e.c) == null) ? "" : str5;
        String str13 = (e == null || (str4 = e.d) == null) ? "" : str4;
        if (AbstractC2396Xa2.p(str)) {
            str2 = e != null ? e.h : null;
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = str;
        }
        boolean z2 = ((AbstractC2396Xa2.p(str) ^ true) || e == null) ? false : e.i;
        C6089nV0 c6089nV0 = C6089nV0.a;
        String a = C6089nV0.a(c7164ro0.j);
        if (a == null) {
            String str14 = e != null ? e.l : null;
            str3 = str14 == null ? "" : str14;
        } else {
            str3 = a;
        }
        C8970z12 c8970z12 = new C8970z12(c7164ro0.a, c7164ro0.b, str12, str13, c6100nY.b, c7164ro0.c, c7164ro0.d, str2, z2, c7164ro0.g, z, str3, arrayList2, 24576);
        c3455cz1.k(c8970z12);
        String str15 = c7164ro0.a;
        c2723a32.E(str15, true);
        c2723a32.I();
        c2723a32.u().i();
        do {
            m92 = c2723a32.g;
            value = m92.getValue();
            List<C6100nY> list3 = (List) value;
            arrayList = new ArrayList(UK.t(list3, 10));
            for (C6100nY c6100nY2 : list3) {
                if (AbstractC2396Xa2.o(c6100nY2.a.a, str15)) {
                    c6100nY2 = C6100nY.a(c6100nY2, true);
                }
                arrayList.add(c6100nY2);
            }
        } while (!m92.h(value, arrayList));
        return new I12(c8970z12, e == null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x011f, code lost:
    
        if (r9 != 168) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0191 A[Catch: all -> 0x003e, LOOP:0: B:18:0x018b->B:20:0x0191, LOOP_END, TryCatch #2 {all -> 0x003e, blocks: (B:13:0x0039, B:14:0x0174, B:17:0x0182, B:18:0x018b, B:20:0x0191, B:22:0x01b0, B:23:0x01b8, B:25:0x01be, B:28:0x01d8, B:33:0x01e4, B:44:0x004d, B:45:0x015d), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01be A[Catch: all -> 0x003e, TryCatch #2 {all -> 0x003e, blocks: (B:13:0x0039, B:14:0x0174, B:17:0x0182, B:18:0x018b, B:20:0x0191, B:22:0x01b0, B:23:0x01b8, B:25:0x01be, B:28:0x01d8, B:33:0x01e4, B:44:0x004d, B:45:0x015d), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0 A[Catch: all -> 0x0091, TRY_ENTER, TryCatch #0 {all -> 0x0091, blocks: (B:51:0x0079, B:53:0x0085, B:55:0x008c, B:56:0x0095, B:60:0x00a0, B:62:0x00ac, B:77:0x00e6, B:80:0x00eb, B:83:0x00f0, B:86:0x00fb, B:88:0x0101, B:100:0x0121, B:102:0x0130, B:103:0x0139, B:114:0x00e1, B:65:0x00b3, B:67:0x00b9, B:69:0x00bf, B:70:0x00c3, B:72:0x00c9, B:76:0x00dc), top: B:50:0x0079, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r1v0, types: [a32] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [ee1] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable j(long j, CS cs, C2723a32 c2723a32) {
        V22 v22;
        int i;
        long j2;
        C4625he1 c4625he1;
        C2723a32 c2723a322;
        Network T;
        Object rk1;
        String hostAddress;
        Integer d;
        C2723a32 c2723a323;
        C4625he1 c4625he12;
        List<LinkAddress> linkAddresses;
        Object obj;
        Map map;
        C2723a32 c2723a324;
        Object obj2;
        int e;
        ?? r1 = c2723a32;
        c2723a32.getClass();
        try {
            try {
                if (cs instanceof V22) {
                    v22 = (V22) cs;
                    int i2 = v22.V;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        v22.V = i2 - Integer.MIN_VALUE;
                        Object obj3 = v22.T;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i = v22.V;
                        int i3 = 16;
                        if (i != 0) {
                            LX2.c(obj3);
                            C4625he1 c4625he13 = r1.B;
                            v22.Q = r1;
                            v22.R = c4625he13;
                            j2 = j;
                            v22.S = j2;
                            v22.V = 1;
                            obj2 = enumC7579tT;
                            if (c4625he13.d(v22, null) != enumC7579tT) {
                                c4625he1 = c4625he13;
                                c2723a322 = r1;
                            }
                            return (Serializable) obj2;
                        }
                        if (i != 1) {
                            if (i == 2) {
                                ?? r12 = v22.R;
                                c2723a323 = v22.Q;
                                LX2.c(obj3);
                                c4625he12 = r12;
                                X22 x22 = new X22((List) obj3, c2723a323, null);
                                v22.Q = c2723a323;
                                v22.R = c4625he12;
                                v22.V = 3;
                                obj3 = AbstractC5815mP0.c(x22, v22);
                                if (obj3 != enumC7579tT) {
                                    obj2 = enumC7579tT;
                                    return (Serializable) obj2;
                                }
                                c2723a324 = c2723a323;
                                r1 = c4625he12;
                                List<C1727Qp1> list = (List) obj3;
                                e = CP0.e(UK.t(list, 10));
                                if (e < 16) {
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap(i3);
                                while (r0.hasNext()) {
                                }
                                while (r0.hasNext()) {
                                }
                                c2723a324.D = linkedHashMap;
                                c2723a324.C = SystemClock.elapsedRealtime();
                                c4625he1 = r1;
                                map = linkedHashMap;
                                c4625he1.f(null);
                                obj2 = map;
                                return (Serializable) obj2;
                            }
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            InterfaceC3872ee1 interfaceC3872ee1 = v22.R;
                            c2723a324 = v22.Q;
                            LX2.c(obj3);
                            r1 = interfaceC3872ee1;
                            List<C1727Qp1> list2 = (List) obj3;
                            e = CP0.e(UK.t(list2, 10));
                            if (e < 16) {
                                i3 = e;
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i3);
                            for (C1727Qp1 c1727Qp1 : list2) {
                                String str = (String) c1727Qp1.N;
                                C7164ro0 c7164ro0 = (C7164ro0) c1727Qp1.O;
                                linkedHashMap2.put(c7164ro0.a.toLowerCase(Locale.ROOT), new C1727Qp1(str, c7164ro0));
                            }
                            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                                String str2 = (String) entry.getKey();
                                C1727Qp1 c1727Qp12 = (C1727Qp1) entry.getValue();
                                if (c2723a324.b.e(str2) != null) {
                                    c2723a324.a(str2, (String) c1727Qp12.N, (C7164ro0) c1727Qp12.O);
                                }
                            }
                            c2723a324.D = linkedHashMap2;
                            c2723a324.C = SystemClock.elapsedRealtime();
                            c4625he1 = r1;
                            map = linkedHashMap2;
                            c4625he1.f(null);
                            obj2 = map;
                            return (Serializable) obj2;
                        }
                        j2 = v22.S;
                        ?? r13 = v22.R;
                        C2723a32 c2723a325 = v22.Q;
                        LX2.c(obj3);
                        c4625he1 = r13;
                        c2723a322 = c2723a325;
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (c2723a322.C != 0 || elapsedRealtime - c2723a322.C >= j2) {
                            T = c2723a322.T(true);
                            I30 i30 = I30.N;
                            if (T != null) {
                                Object systemService = c2723a322.a.getSystemService("connectivity");
                                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                                if (connectivityManager != null) {
                                    try {
                                        LinkProperties linkProperties = connectivityManager.getLinkProperties(T);
                                        if (linkProperties == null || (linkAddresses = linkProperties.getLinkAddresses()) == null) {
                                            rk1 = null;
                                        } else {
                                            Iterator it = linkAddresses.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    obj = null;
                                                    break;
                                                }
                                                obj = it.next();
                                                if (((LinkAddress) obj).getAddress() instanceof Inet4Address) {
                                                    break;
                                                }
                                            }
                                            rk1 = (LinkAddress) obj;
                                        }
                                    } catch (Throwable th) {
                                        rk1 = new RK1(th);
                                    }
                                    if (rk1 instanceof RK1) {
                                        rk1 = null;
                                    }
                                    LinkAddress linkAddress = (LinkAddress) rk1;
                                    if (linkAddress != null && (hostAddress = linkAddress.getAddress().getHostAddress()) != null && (d = AbstractC7852uY2.d(hostAddress)) != null) {
                                        int intValue = d.intValue();
                                        int i4 = (intValue >>> 24) & 255;
                                        int i5 = (intValue >>> 16) & 255;
                                        if (i4 != 10) {
                                            if (i4 == 172) {
                                                if (16 <= i5 && i5 < 32) {
                                                }
                                            }
                                            if (i4 == 192) {
                                            }
                                        }
                                        List b = AbstractC7852uY2.b(linkAddress.getPrefixLength(), hostAddress);
                                        Network T2 = c2723a322.T(false);
                                        SocketFactory socketFactory = T2 != null ? T2.getSocketFactory() : null;
                                        v22.Q = c2723a322;
                                        v22.R = c4625he1;
                                        v22.V = 2;
                                        obj3 = KX2.h(AbstractC7349sY.b, new C5767mD0(48, b, 80, 400, socketFactory, null), v22);
                                        obj2 = enumC7579tT;
                                        if (obj3 != enumC7579tT) {
                                            C4625he1 c4625he14 = c4625he1;
                                            c2723a323 = c2723a322;
                                            c4625he12 = c4625he14;
                                            X22 x222 = new X22((List) obj3, c2723a323, null);
                                            v22.Q = c2723a323;
                                            v22.R = c4625he12;
                                            v22.V = 3;
                                            obj3 = AbstractC5815mP0.c(x222, v22);
                                            if (obj3 != enumC7579tT) {
                                            }
                                        }
                                        return (Serializable) obj2;
                                    }
                                }
                            }
                            map = i30;
                        } else {
                            map = c2723a322.D;
                        }
                        c4625he1.f(null);
                        obj2 = map;
                        return (Serializable) obj2;
                    }
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (c2723a322.C != 0) {
                }
                T = c2723a322.T(true);
                I30 i302 = I30.N;
                if (T != null) {
                }
                map = i302;
                c4625he1.f(null);
                obj2 = map;
                return (Serializable) obj2;
            } catch (Throwable th2) {
                th = th2;
                r1 = c4625he1;
                ((C4625he1) r1).f(null);
                throw th;
            }
            if (i != 0) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        v22 = new V22(r1, cs);
        Object obj32 = v22.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = v22.V;
        int i32 = 16;
    }

    public static String n(C8970z12 c8970z12) {
        String upperCase;
        C6089nV0 c6089nV0 = C6089nV0.a;
        String a = C6089nV0.a(c8970z12.l);
        if (a != null) {
            return a;
        }
        String obj = AbstractC1564Pa2.s0(c8970z12.a).toString();
        if (C6089nV0.n.e(obj)) {
            List d0 = AbstractC1564Pa2.d0(obj, new char[]{':'}, 0, 6);
            String str = (String) d0.get(5);
            AbstractC5857mZ2.a(16);
            int parseInt = (Integer.parseInt(str, 16) + 2) & 255;
            List l0 = SK.l0(d0, 5);
            Locale locale = Locale.ROOT;
            upperCase = SK.R(SK.e0(String.format(locale, "%02X", Arrays.copyOf(new Object[]{Integer.valueOf(parseInt)}, 1)), l0), ":", null, null, null, 62).toUpperCase(locale);
        } else {
            upperCase = null;
        }
        return upperCase;
    }

    public static String o(C8970z12 c8970z12) {
        if (c8970z12.c()) {
            return n(c8970z12);
        }
        return null;
    }

    public final String A(String str) {
        List list;
        Object obj;
        String str2;
        C1727Qp1 R = R(str);
        if (R == null) {
            return str;
        }
        String str3 = (String) R.N;
        int intValue = ((Number) R.O).intValue();
        C8970z12 e = this.b.e(str3);
        if (e == null || (list = e.m) == null) {
            return str;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C8720y12) obj).b == intValue) {
                break;
            }
        }
        C8720y12 c8720y12 = (C8720y12) obj;
        if (c8720y12 == null || (str2 = c8720y12.d) == null) {
            return str;
        }
        String str4 = AbstractC2396Xa2.p(str2) ? null : str2;
        return str4 == null ? str : str4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object B(String str, CS cs) {
        C8474x22 c8474x22;
        int i;
        C2723a32 c2723a32;
        String str2;
        C8970z12 c8970z12;
        String str3;
        String str4;
        C2723a32 c2723a322;
        InterfaceC1614Pn0 interfaceC1614Pn0;
        if (cs instanceof C8474x22) {
            c8474x22 = (C8474x22) cs;
            int i2 = c8474x22.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8474x22.V = i2 - Integer.MIN_VALUE;
                Object obj = c8474x22.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8474x22.V;
                C1406Nn0 c1406Nn0 = C1406Nn0.a;
                if (i != 0) {
                    LX2.c(obj);
                    C8970z12 e = this.b.e(str);
                    if (e == null || !F()) {
                        return null;
                    }
                    int d = e.d();
                    if (d != 1 && d != 4) {
                        return null;
                    }
                    c8474x22.Q = this;
                    c8474x22.R = str;
                    c8474x22.S = e;
                    c8474x22.V = 1;
                    Object M = M(e, c8474x22);
                    if (M == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2723a32 = this;
                    str2 = str;
                    c8970z12 = e;
                    obj = M;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c8970z12 = c8474x22.S;
                        str4 = c8474x22.R;
                        c2723a322 = c8474x22.Q;
                        LX2.c(obj);
                        interfaceC1614Pn0 = (InterfaceC1614Pn0) obj;
                        if (interfaceC1614Pn0 == null) {
                            c2723a32 = c2723a322;
                            str2 = str4;
                            str4 = str2;
                            interfaceC1614Pn0 = c1406Nn0;
                            c2723a322 = c2723a32;
                        }
                        if (!(interfaceC1614Pn0 instanceof C1510On0)) {
                            c2723a322.E(str4, true);
                            Map map = ((C1510On0) interfaceC1614Pn0).a;
                            c2723a322.k(str4, map);
                            return map;
                        }
                        if (interfaceC1614Pn0.equals(C1302Mn0.a)) {
                            c2723a322.z(str4, c8970z12.h, false);
                            return null;
                        }
                        if (!interfaceC1614Pn0.equals(c1406Nn0)) {
                            throw new RuntimeException();
                        }
                        if (!(!AbstractC2396Xa2.p(c8970z12.e))) {
                            return null;
                        }
                        c2723a322.E(str4, false);
                        c2723a322.G();
                        return null;
                    }
                    c8970z12 = c8474x22.S;
                    str2 = c8474x22.R;
                    c2723a32 = c8474x22.Q;
                    LX2.c(obj);
                }
                str3 = (String) obj;
                if (str3 != null) {
                    C2909ao0 c2909ao0 = c2723a32.c;
                    String str5 = c8970z12.h;
                    c8474x22.Q = c2723a32;
                    c8474x22.R = str2;
                    c8474x22.S = c8970z12;
                    c8474x22.V = 2;
                    c2909ao0.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new C2654Zn0(c2909ao0, str3, str5, null), c8474x22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str4 = str2;
                    c2723a322 = c2723a32;
                    interfaceC1614Pn0 = (InterfaceC1614Pn0) obj;
                    if (interfaceC1614Pn0 == null) {
                    }
                    if (!(interfaceC1614Pn0 instanceof C1510On0)) {
                    }
                }
                str4 = str2;
                interfaceC1614Pn0 = c1406Nn0;
                c2723a322 = c2723a32;
                if (!(interfaceC1614Pn0 instanceof C1510On0)) {
                }
            }
        }
        c8474x22 = new C8474x22(this, cs);
        Object obj2 = c8474x22.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8474x22.V;
        C1406Nn0 c1406Nn02 = C1406Nn0.a;
        if (i != 0) {
        }
        str3 = (String) obj2;
        if (str3 != null) {
        }
        str4 = str2;
        interfaceC1614Pn0 = c1406Nn02;
        c2723a322 = c2723a32;
        if (!(interfaceC1614Pn0 instanceof C1510On0)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(ArrayList arrayList, long j, CS cs) {
        C8724y22 c8724y22;
        int i;
        if (cs instanceof C8724y22) {
            c8724y22 = (C8724y22) cs;
            int i2 = c8724y22.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8724y22.S = i2 - Integer.MIN_VALUE;
                Object obj = c8724y22.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8724y22.S;
                if (i != 0) {
                    LX2.c(obj);
                    if (arrayList.isEmpty() || !F()) {
                        return I30.N;
                    }
                    B22 b22 = new B22(arrayList, j, this, null);
                    c8724y22.S = 1;
                    obj = AbstractC5815mP0.c(b22, c8724y22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                ArrayList arrayList2 = new ArrayList();
                for (C1727Qp1 c1727Qp1 : (List) obj) {
                    String str = (String) c1727Qp1.N;
                    Map map = (Map) c1727Qp1.O;
                    C1727Qp1 c1727Qp12 = map != null ? new C1727Qp1(str, map) : null;
                    if (c1727Qp12 != null) {
                        arrayList2.add(c1727Qp12);
                    }
                }
                return CP0.l(arrayList2);
            }
        }
        c8724y22 = new C8724y22(this, cs);
        Object obj2 = c8724y22.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8724y22.S;
        if (i != 0) {
        }
        ArrayList arrayList22 = new ArrayList();
        while (r12.hasNext()) {
        }
        return CP0.l(arrayList22);
    }

    public final void D(C8970z12 c8970z12, EnumC6418op enumC6418op, boolean z) {
        String lowerCase = c8970z12.a.toLowerCase(Locale.ROOT);
        int ordinal = enumC6418op.ordinal();
        String str = c8970z12.h;
        String str2 = c8970z12.a;
        switch (ordinal) {
            case 3:
            case 4:
            case 5:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.s.put(lowerCase, Long.valueOf(elapsedRealtime));
                if (z) {
                    this.t.put(lowerCase, Long.valueOf(elapsedRealtime));
                    return;
                }
                return;
            case 6:
                z(str2, str, false);
                return;
            case 7:
                z(str2, str, true);
                return;
            default:
                return;
        }
    }

    public final void E(String str, boolean z) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ConcurrentHashMap concurrentHashMap = this.o;
        ConcurrentHashMap concurrentHashMap2 = this.n;
        if (z) {
            concurrentHashMap2.put(lowerCase, Long.valueOf(elapsedRealtime));
            concurrentHashMap.remove(lowerCase);
        } else {
            concurrentHashMap2.remove(lowerCase);
            concurrentHashMap.put(lowerCase, Long.valueOf(elapsedRealtime));
        }
    }

    public final boolean F() {
        return T(true) != null;
    }

    public final void G() {
        EnumC2719a22 enumC2719a22;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Network T = T(true);
        boolean z = T != null;
        long networkHandle = T != null ? T.getNetworkHandle() : 0L;
        if (networkHandle != this.x) {
            this.x = networkHandle;
            this.n.clear();
            this.o.clear();
            this.C = 0L;
        }
        M92 m92 = this.z;
        List b = this.b.b();
        int e = CP0.e(UK.t(b, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        Iterator it = b.iterator();
        while (true) {
            if (!it.hasNext()) {
                m92.getClass();
                m92.j(null, linkedHashMap);
                return;
            }
            C8970z12 c8970z12 = (C8970z12) it.next();
            String lowerCase = c8970z12.a.toLowerCase(Locale.ROOT);
            Long l = (Long) this.n.get(lowerCase);
            boolean z2 = z && l != null && elapsedRealtime - l.longValue() < 180000;
            String o = o(c8970z12);
            boolean z3 = o != null && t().d(o);
            Boolean bool = c8970z12.c() ? (Boolean) this.p.get(lowerCase) : null;
            if (z2) {
                enumC2719a22 = EnumC2719a22.N;
            } else if (z3) {
                enumC2719a22 = EnumC2719a22.O;
            } else if (TX2.b(bool, Boolean.TRUE)) {
                enumC2719a22 = EnumC2719a22.P;
            } else {
                enumC2719a22 = (TX2.b(bool, Boolean.FALSE) || (z && this.o.containsKey(lowerCase))) ? EnumC2719a22.Q : EnumC2719a22.R;
            }
            linkedHashMap.put(lowerCase, enumC2719a22);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(C8970z12 c8970z12, CS cs) {
        E22 e22;
        int i;
        C2723a32 c2723a32;
        InterfaceC0275Cq0 interfaceC0275Cq0;
        if (cs instanceof E22) {
            e22 = (E22) cs;
            int i2 = e22.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e22.U = i2 - Integer.MIN_VALUE;
                Object obj = e22.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = e22.U;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (!c8970z12.c()) {
                        return c0589Fq2;
                    }
                    ConcurrentHashMap concurrentHashMap = this.r;
                    Locale locale = Locale.ROOT;
                    String str = c8970z12.a;
                    concurrentHashMap.put(str.toLowerCase(locale), new Long(SystemClock.elapsedRealtime()));
                    C6915qo0 u = u();
                    e22.Q = this;
                    e22.R = c8970z12;
                    e22.U = 1;
                    obj = u.h(str, c8970z12.h, e22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2723a32 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c8970z12 = e22.R;
                    c2723a32 = e22.Q;
                    LX2.c(obj);
                }
                interfaceC0275Cq0 = (InterfaceC0275Cq0) obj;
                if (!(interfaceC0275Cq0 instanceof C0171Bq0)) {
                    c2723a32.k(c8970z12.a, ((C0171Bq0) interfaceC0275Cq0).a);
                } else if (TX2.b(interfaceC0275Cq0, C9172zq0.a)) {
                    c2723a32.z(c8970z12.a, c8970z12.h, false);
                } else {
                    TX2.b(interfaceC0275Cq0, C0067Aq0.a);
                }
                return c0589Fq2;
            }
        }
        e22 = new E22(this, cs);
        Object obj2 = e22.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = e22.U;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        interfaceC0275Cq0 = (InterfaceC0275Cq0) obj2;
        if (!(interfaceC0275Cq0 instanceof C0171Bq0)) {
        }
        return c0589Fq22;
    }

    public final void I() {
        synchronized (this.m) {
            M92 m92 = this.i;
            List b = this.b.b();
            m92.getClass();
            m92.j(null, b);
        }
        G();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object J(C8970z12 c8970z12, CS cs) {
        J22 j22;
        int i;
        C2723a32 c2723a32;
        String str;
        if (cs instanceof J22) {
            j22 = (J22) cs;
            int i2 = j22.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j22.U = i2 - Integer.MIN_VALUE;
                Object obj = j22.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = j22.U;
                if (i != 0) {
                    LX2.c(obj);
                    String str2 = c8970z12.a;
                    j22.Q = this;
                    j22.R = c8970z12;
                    j22.U = 1;
                    obj = L(str2, 6500L, j22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2723a32 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c8970z12 = j22.R;
                    c2723a32 = j22.Q;
                    LX2.c(obj);
                }
                str = (String) obj;
                if (str != null) {
                    return null;
                }
                c2723a32.b.g(new C3334cV0(str, 29), c8970z12.a);
                c2723a32.E(c8970z12.a, true);
                c2723a32.G();
                return str;
            }
        }
        j22 = new J22(this, cs);
        Object obj2 = j22.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = j22.U;
        if (i != 0) {
        }
        str = (String) obj2;
        if (str != null) {
        }
    }

    public final boolean K(String str) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ConcurrentHashMap concurrentHashMap = this.y;
        Long l = (Long) concurrentHashMap.get(str);
        if (l != null && elapsedRealtime - l.longValue() < 60000) {
            return false;
        }
        concurrentHashMap.put(str, Long.valueOf(elapsedRealtime));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object L(String str, long j, CS cs) {
        L22 l22;
        int i;
        F82 d;
        C1279Mh1 c1279Mh1;
        if (cs instanceof L22) {
            l22 = (L22) cs;
            int i2 = l22.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l22.U = i2 - Integer.MIN_VALUE;
                Object obj = l22.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = l22.U;
                if (i != 0) {
                    LX2.c(obj);
                    NL a = AbstractC6717q03.a();
                    C1279Mh1 c1279Mh12 = new C1279Mh1(this.a);
                    c1279Mh12.d(new C3721e22((Object) this, str, (Object) a, 1), new C5776mF1(a, 13));
                    d = KX2.d(this.d, null, 0, new O22(str, a, this, null), 3);
                    try {
                        N22 n22 = new N22(a, null);
                        l22.Q = c1279Mh12;
                        l22.R = d;
                        l22.U = 1;
                        obj = AbstractC6067nP2.e(j, n22, l22);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1279Mh1 = c1279Mh12;
                    } catch (Throwable th) {
                        th = th;
                        c1279Mh1 = c1279Mh12;
                        c1279Mh1.e();
                        d.g(null);
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d = l22.R;
                    c1279Mh1 = l22.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        c1279Mh1.e();
                        d.g(null);
                        throw th;
                    }
                }
                String str2 = (String) obj;
                c1279Mh1.e();
                d.g(null);
                return str2;
            }
        }
        l22 = new L22(this, cs);
        Object obj2 = l22.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = l22.U;
        if (i != 0) {
        }
        String str22 = (String) obj2;
        c1279Mh1.e();
        d.g(null);
        return str22;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object M(C8970z12 c8970z12, CS cs) {
        P22 p22;
        Object obj;
        int i;
        C2723a32 c2723a32;
        if (cs instanceof P22) {
            p22 = (P22) cs;
            int i2 = p22.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                p22.U = i2 - Integer.MIN_VALUE;
                obj = p22.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = p22.U;
                if (i != 0) {
                    LX2.c(obj);
                    p22.Q = this;
                    p22.R = c8970z12;
                    p22.U = 1;
                    obj = r(c8970z12, p22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2723a32 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return obj;
                    }
                    c8970z12 = p22.R;
                    c2723a32 = p22.Q;
                    LX2.c(obj);
                }
                obj = (String) obj;
                if (obj == null) {
                    p22.Q = null;
                    p22.R = null;
                    p22.U = 2;
                    obj = c2723a32.J(c8970z12, p22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return obj;
            }
        }
        p22 = new P22(this, cs);
        obj = p22.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = p22.U;
        if (i != 0) {
        }
        obj = (String) obj;
        if (obj == null) {
        }
        return obj;
    }

    public final void O(String str, List list, boolean z) {
        F82 f82 = this.E;
        if (f82 != null) {
            this.E = null;
            f82.c();
            this.G = "";
            this.F = f82;
            f82.g(null);
        }
        this.G = str;
        this.E = KX2.d(this.d, null, 0, new U22(list, this, str, z, null), 3);
        File file = W5.a;
        W5.c("HOME pattern start steps=" + list.size());
    }

    public final void P(Boolean bool, String str, String str2) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        this.b.g(new C6916qo1(19, str2, bool), str);
        this.s.remove(lowerCase);
        this.t.remove(lowerCase);
        I();
        u().i();
    }

    public final C5040jJ0 S() {
        C5040jJ0 c5040jJ0 = new C5040jJ0();
        for (C8970z12 c8970z12 : this.b.b()) {
            for (C8720y12 c8720y12 : c8970z12.m) {
                if (c8720y12.g) {
                    String str = c8720y12.d;
                    if (!AbstractC2396Xa2.p(str)) {
                        List m = TK.m(str, c8720y12.e, c8970z12.d, c8970z12.b());
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : m) {
                            if (!AbstractC2396Xa2.p((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        c5040jJ0.add(new C9160zn0(c8970z12.a + "#" + c8720y12.b, str, SK.R(arrayList, " ", null, null, null, 62)));
                    }
                }
            }
        }
        return AbstractC4716i03.e(c5040jJ0);
    }

    public final Network T(boolean z) {
        try {
            Object systemService = this.a.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null) {
                return null;
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                    if (z) {
                        return activeNetwork;
                    }
                    return null;
                }
            }
            for (Network network : connectivityManager.getAllNetworks()) {
                NetworkCapabilities networkCapabilities2 = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities2 != null && networkCapabilities2.hasTransport(1)) {
                    return network;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void a(String str, String str2, C7164ro0 c7164ro0) {
        this.b.g(new C6916qo1(18, c7164ro0, str2), str);
        E(str, true);
        I();
    }

    public final void k(String str, Map map) {
        if (map.isEmpty()) {
            return;
        }
        this.b.g(new C5238k6(map, 3), str);
        I();
    }

    public final T12 l(C8970z12 c8970z12, int i, String str, C5839mV0 c5839mV0) {
        String lowerCase = c8970z12.a.toLowerCase(Locale.ROOT);
        this.s.remove(lowerCase);
        this.t.remove(lowerCase);
        k(c8970z12.a, c5839mV0.a(8));
        String str2 = c5839mV0.b(i) ? "on" : "off";
        if ((!TX2.b(str, "on") && !TX2.b(str, "off")) || str2.equals(str)) {
            return p(c8970z12, i, str2);
        }
        G();
        return new R12(c8970z12.b(), EnumC2970b22.S, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(C8970z12 c8970z12, String str, CS cs) {
        C4223g22 c4223g22;
        int i;
        C2723a32 c2723a32;
        C8970z12 c8970z122;
        String str2;
        InterfaceC7417sp interfaceC7417sp;
        if (cs instanceof C4223g22) {
            c4223g22 = (C4223g22) cs;
            int i2 = c4223g22.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4223g22.V = i2 - Integer.MIN_VALUE;
                Object obj = c4223g22.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4223g22.V;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    String lowerCase = c8970z12.a.toLowerCase(Locale.ROOT);
                    Long l = (Long) this.s.get(lowerCase);
                    if ((l != null && SystemClock.elapsedRealtime() - l.longValue() < 45000) || t().e(false) != null) {
                        return c0589Fq2;
                    }
                    C1621Pp t = t();
                    C4165fp c4165fp = new C4165fp(c8970z12.h);
                    c4223g22.Q = this;
                    c4223g22.R = c8970z12;
                    c4223g22.S = lowerCase;
                    c4223g22.V = 1;
                    Object c = t.c(str, c4165fp, c4223g22);
                    if (c == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2723a32 = this;
                    c8970z122 = c8970z12;
                    str2 = lowerCase;
                    obj = c;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = c4223g22.S;
                    c8970z122 = c4223g22.R;
                    c2723a32 = c4223g22.Q;
                    LX2.c(obj);
                }
                interfaceC7417sp = (InterfaceC7417sp) obj;
                if (!(interfaceC7417sp instanceof C7167rp)) {
                    c2723a32.s.remove(str2);
                    c2723a32.k(c8970z122.a, ((C7167rp) interfaceC7417sp).a.a(8));
                } else if (interfaceC7417sp instanceof C6918qp) {
                    c2723a32.D(c8970z122, ((C6918qp) interfaceC7417sp).a, false);
                }
                return c0589Fq2;
            }
        }
        c4223g22 = new C4223g22(this, cs);
        Object obj2 = c4223g22.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4223g22.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        interfaceC7417sp = (InterfaceC7417sp) obj2;
        if (!(interfaceC7417sp instanceof C7167rp)) {
        }
        return c0589Fq22;
    }

    public final S12 p(C8970z12 c8970z12, int i, String str) {
        String str2 = c8970z12.a;
        this.b.g(new C1447Nx1(i, str, 4), str2);
        I();
        return new S12(c8970z12, i, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(C8970z12 c8970z12, CS cs) {
        C4725i22 c4725i22;
        int i;
        C7164ro0 c7164ro0;
        if (cs instanceof C4725i22) {
            c4725i22 = (C4725i22) cs;
            int i2 = c4725i22.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4725i22.T = i2 - Integer.MIN_VALUE;
                Object obj = c4725i22.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4725i22.T;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(c8970z12.e)) {
                        return null;
                    }
                    c4725i22.Q = c8970z12;
                    c4725i22.T = 1;
                    C2909ao0 c2909ao0 = this.c;
                    c2909ao0.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new C2342Wn0(c2909ao0, c8970z12.e, c8970z12.h, null), c4725i22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c8970z12 = c4725i22.Q;
                    LX2.c(obj);
                }
                c7164ro0 = (C7164ro0) obj;
                if (c7164ro0 != null) {
                    return null;
                }
                if (AbstractC2396Xa2.o(c7164ro0.a, c8970z12.a)) {
                    return c7164ro0;
                }
                return null;
            }
        }
        c4725i22 = new C4725i22(this, cs);
        Object obj2 = c4725i22.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4725i22.T;
        if (i != 0) {
        }
        c7164ro0 = (C7164ro0) obj2;
        if (c7164ro0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(C8970z12 c8970z12, CS cs) {
        C4974j22 c4974j22;
        Object obj;
        int i;
        if (cs instanceof C4974j22) {
            c4974j22 = (C4974j22) cs;
            int i2 = c4974j22.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4974j22.T = i2 - Integer.MIN_VALUE;
                obj = c4974j22.R;
                Object obj2 = EnumC7579tT.N;
                i = c4974j22.T;
                if (i != 0) {
                    LX2.c(obj);
                    c4974j22.Q = c8970z12;
                    c4974j22.T = 1;
                    obj = q(c8970z12, c4974j22);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c8970z12 = c4974j22.Q;
                    LX2.c(obj);
                }
                if (((C7164ro0) obj) == null) {
                    return c8970z12.e;
                }
                return null;
            }
        }
        c4974j22 = new C4974j22(this, cs);
        obj = c4974j22.R;
        Object obj22 = EnumC7579tT.N;
        i = c4974j22.T;
        if (i != 0) {
        }
        if (((C7164ro0) obj) == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(String str, int i, C7164ro0 c7164ro0, CS cs) {
        C7224s22 c7224s22;
        int i2;
        C8970z12 e;
        C2723a32 c2723a32;
        C2723a32 c2723a322;
        Object h;
        String str2;
        C7164ro0 c7164ro02;
        C8970z12 c8970z12;
        C7164ro0 c7164ro03;
        String str3;
        C2723a32 c2723a323;
        C6100nY c6100nY;
        M92 m92;
        Object value;
        ArrayList arrayList;
        if (cs instanceof C7224s22) {
            c7224s22 = (C7224s22) cs;
            int i3 = c7224s22.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c7224s22.Y = i3 - Integer.MIN_VALUE;
                C7224s22 c7224s222 = c7224s22;
                Object obj = c7224s222.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7224s222.Y;
                if (i2 != 0) {
                    LX2.c(obj);
                    ConcurrentHashMap.KeySetView keySetView = this.l;
                    if (keySetView != null) {
                        keySetView.add(c7164ro0.a.toLowerCase(Locale.ROOT));
                    }
                    e = this.b.e(c7164ro0.a);
                    if (e == null) {
                        c2723a32 = this;
                        c6100nY = new C6100nY(c7164ro0, str, i, e != null);
                        m92 = c2723a32.g;
                        do {
                            value = m92.getValue();
                            arrayList = new ArrayList();
                            while (r15.hasNext()) {
                            }
                        } while (!m92.h(value, SK.e0(c6100nY, arrayList)));
                        return C0589Fq2.a;
                    }
                    a(c7164ro0.a, str, c7164ro0);
                    String str4 = e.h;
                    if (AbstractC2396Xa2.p(str4) || c7164ro0.g < 3) {
                        String str5 = c7164ro0.a;
                        c7224s222.Q = this;
                        c7224s222.R = str;
                        c7224s222.S = c7164ro0;
                        c7224s222.T = e;
                        c7224s222.V = i;
                        c7224s222.Y = 1;
                        if (v(str5, str, c7164ro0, "", c7224s222) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c2723a322 = this;
                        c2723a32 = c2723a322;
                        c6100nY = new C6100nY(c7164ro0, str, i, e != null);
                        m92 = c2723a32.g;
                        do {
                            value = m92.getValue();
                            arrayList = new ArrayList();
                            while (r15.hasNext()) {
                            }
                        } while (!m92.h(value, SK.e0(c6100nY, arrayList)));
                        return C0589Fq2.a;
                    }
                    C2909ao0 c2909ao0 = this.c;
                    c7224s222.Q = this;
                    c7224s222.R = str;
                    c7224s222.S = c7164ro0;
                    c7224s222.T = e;
                    c7224s222.U = str4;
                    c7224s222.V = i;
                    c7224s222.Y = 2;
                    c2909ao0.getClass();
                    h = KX2.h(AbstractC7349sY.b, new C2342Wn0(c2909ao0, str, str4, null), c7224s222);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2723a32 = this;
                    str2 = str4;
                    c7164ro02 = c7164ro0;
                    c8970z12 = e;
                    c7164ro03 = (C7164ro0) h;
                    if (c7164ro03 != null) {
                        c2723a32.a(c7164ro02.a, str, c7164ro03);
                        str3 = c7164ro02.a;
                        c7224s222.Q = c2723a32;
                        c7224s222.R = str;
                        c7224s222.S = c7164ro02;
                        c7224s222.T = c8970z12;
                        c7224s222.U = null;
                        c7224s222.V = i;
                        c7224s222.Y = 3;
                        if (c2723a32.v(str3, str, c7164ro03, str2, c7224s222) != enumC7579tT) {
                        }
                    }
                    C7164ro0 c7164ro04 = c7164ro02;
                    e = c8970z12;
                    c7164ro0 = c7164ro04;
                    c6100nY = new C6100nY(c7164ro0, str, i, e != null);
                    m92 = c2723a32.g;
                    do {
                        value = m92.getValue();
                        arrayList = new ArrayList();
                        while (r15.hasNext()) {
                        }
                    } while (!m92.h(value, SK.e0(c6100nY, arrayList)));
                    return C0589Fq2.a;
                }
                if (i2 == 1) {
                    i = c7224s222.V;
                    C8970z12 c8970z122 = c7224s222.T;
                    c7164ro0 = c7224s222.S;
                    String str6 = c7224s222.R;
                    c2723a322 = c7224s222.Q;
                    LX2.c(obj);
                    e = c8970z122;
                    str = str6;
                    c2723a32 = c2723a322;
                    c6100nY = new C6100nY(c7164ro0, str, i, e != null);
                    m92 = c2723a32.g;
                    do {
                        value = m92.getValue();
                        arrayList = new ArrayList();
                        while (r15.hasNext()) {
                        }
                    } while (!m92.h(value, SK.e0(c6100nY, arrayList)));
                    return C0589Fq2.a;
                }
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = c7224s222.V;
                    C8970z12 c8970z123 = c7224s222.T;
                    C7164ro0 c7164ro05 = c7224s222.S;
                    String str7 = c7224s222.R;
                    c2723a323 = c7224s222.Q;
                    LX2.c(obj);
                    c7164ro02 = c7164ro05;
                    c8970z12 = c8970z123;
                    i = i4;
                    str = str7;
                    c2723a32 = c2723a323;
                    C7164ro0 c7164ro042 = c7164ro02;
                    e = c8970z12;
                    c7164ro0 = c7164ro042;
                    c6100nY = new C6100nY(c7164ro0, str, i, e != null);
                    m92 = c2723a32.g;
                    do {
                        value = m92.getValue();
                        arrayList = new ArrayList();
                        for (Object obj2 : (List) value) {
                            if (!AbstractC2396Xa2.o(((C6100nY) obj2).a.a, c7164ro0.a)) {
                                arrayList.add(obj2);
                            }
                        }
                    } while (!m92.h(value, SK.e0(c6100nY, arrayList)));
                    return C0589Fq2.a;
                }
                i = c7224s222.V;
                String str8 = c7224s222.U;
                c8970z12 = c7224s222.T;
                C7164ro0 c7164ro06 = c7224s222.S;
                String str9 = c7224s222.R;
                C2723a32 c2723a324 = c7224s222.Q;
                LX2.c(obj);
                c2723a32 = c2723a324;
                str2 = str8;
                str = str9;
                h = obj;
                c7164ro02 = c7164ro06;
                c7164ro03 = (C7164ro0) h;
                if (c7164ro03 != null && AbstractC2396Xa2.o(c7164ro03.a, c7164ro02.a)) {
                    c2723a32.a(c7164ro02.a, str, c7164ro03);
                    str3 = c7164ro02.a;
                    c7224s222.Q = c2723a32;
                    c7224s222.R = str;
                    c7224s222.S = c7164ro02;
                    c7224s222.T = c8970z12;
                    c7224s222.U = null;
                    c7224s222.V = i;
                    c7224s222.Y = 3;
                    if (c2723a32.v(str3, str, c7164ro03, str2, c7224s222) != enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2723a323 = c2723a32;
                    c2723a32 = c2723a323;
                }
                C7164ro0 c7164ro0422 = c7164ro02;
                e = c8970z12;
                c7164ro0 = c7164ro0422;
                c6100nY = new C6100nY(c7164ro0, str, i, e != null);
                m92 = c2723a32.g;
                do {
                    value = m92.getValue();
                    arrayList = new ArrayList();
                    while (r15.hasNext()) {
                    }
                } while (!m92.h(value, SK.e0(c6100nY, arrayList)));
                return C0589Fq2.a;
            }
        }
        c7224s22 = new C7224s22(this, cs);
        C7224s22 c7224s2222 = c7224s22;
        Object obj3 = c7224s2222.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7224s2222.Y;
        if (i2 != 0) {
        }
    }

    public final C1621Pp t() {
        return C1621Pp.g.u(this.a);
    }

    public final C6915qo0 u() {
        C3160bo0 c3160bo0 = C6915qo0.v;
        Context context = this.a;
        C6915qo0 c6915qo0 = C6915qo0.x;
        if (c6915qo0 == null) {
            synchronized (c3160bo0) {
                c6915qo0 = C6915qo0.x;
                if (c6915qo0 == null) {
                    c6915qo0 = new C6915qo0(context.getApplicationContext());
                    C6915qo0.x = c6915qo0;
                }
            }
        }
        return c6915qo0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(String str, String str2, C7164ro0 c7164ro0, String str3, CS cs) {
        C7474t22 c7474t22;
        int i;
        C8970z12 e;
        C2723a32 c2723a32;
        Object h;
        InterfaceC1199Ln0 interfaceC1199Ln0;
        String str4 = str;
        C7164ro0 c7164ro02 = c7164ro0;
        String str5 = str3;
        if (cs instanceof C7474t22) {
            c7474t22 = (C7474t22) cs;
            int i2 = c7474t22.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7474t22.X = i2 - Integer.MIN_VALUE;
                Object obj = c7474t22.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7474t22.X;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (c7164ro02.g < 3 || (e = this.b.e(str4)) == null) {
                        return c0589Fq2;
                    }
                    String str6 = e.h;
                    if (!TX2.b(str5, str6)) {
                        return c0589Fq2;
                    }
                    boolean z = !AbstractC2396Xa2.p(str6);
                    boolean z2 = c7164ro02.h;
                    if (z && c7164ro02.i) {
                        if (e.i) {
                            P(Boolean.valueOf(z2), str4, str6);
                        }
                        return c0589Fq2;
                    }
                    if (z2) {
                        String lowerCase = str4.toLowerCase(Locale.ROOT);
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        ConcurrentHashMap concurrentHashMap = this.u;
                        Long l = (Long) concurrentHashMap.get(lowerCase);
                        if (l == null || elapsedRealtime - l.longValue() >= 60000) {
                            concurrentHashMap.put(lowerCase, new Long(elapsedRealtime));
                            c7474t22.Q = this;
                            c7474t22.R = str4;
                            c7474t22.S = c7164ro02;
                            c7474t22.T = str5;
                            c7474t22.U = e;
                            c7474t22.X = 1;
                            C2909ao0 c2909ao0 = this.c;
                            c2909ao0.getClass();
                            h = KX2.h(AbstractC7349sY.b, new C2446Xn0(c2909ao0, str2, "admin", null), c7474t22);
                            if (h == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c2723a32 = this;
                        }
                    }
                    c2723a32 = this;
                    if (!AbstractC2396Xa2.p(e.h)) {
                        c2723a32.z(str4, str5, c7164ro02.h);
                    }
                    return c0589Fq2;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8970z12 c8970z12 = c7474t22.U;
                String str7 = c7474t22.T;
                C7164ro0 c7164ro03 = c7474t22.S;
                String str8 = c7474t22.R;
                C2723a32 c2723a322 = c7474t22.Q;
                LX2.c(obj);
                e = c8970z12;
                str4 = str8;
                c2723a32 = c2723a322;
                h = obj;
                str5 = str7;
                c7164ro02 = c7164ro03;
                interfaceC1199Ln0 = (InterfaceC1199Ln0) h;
                if (interfaceC1199Ln0 instanceof C0991Jn0) {
                    C0991Jn0 c0991Jn0 = (C0991Jn0) interfaceC1199Ln0;
                    c2723a32.P(Boolean.valueOf(c0991Jn0.b), str4, c0991Jn0.a);
                    return c0589Fq2;
                }
                if (!AbstractC2396Xa2.p(e.h)) {
                }
                return c0589Fq2;
            }
        }
        c7474t22 = new C7474t22(this, cs);
        Object obj2 = c7474t22.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7474t22.X;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        interfaceC1199Ln0 = (InterfaceC1199Ln0) h;
        if (interfaceC1199Ln0 instanceof C0991Jn0) {
        }
        if (!AbstractC2396Xa2.p(e.h)) {
        }
        return c0589Fq22;
    }

    public final boolean w() {
        Network activeNetwork;
        try {
            Object systemService = this.a.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = null;
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null) {
                networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            }
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(12)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(C8970z12 c8970z12, CS cs) {
        C7974v22 c7974v22;
        int i;
        String n;
        C2723a32 c2723a32;
        InterfaceC7417sp interfaceC7417sp;
        if (cs instanceof C7974v22) {
            c7974v22 = (C7974v22) cs;
            int i2 = c7974v22.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7974v22.U = i2 - Integer.MIN_VALUE;
                Object obj = c7974v22.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7974v22.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (!c8970z12.i || !c8970z12.k || (n = n(c8970z12)) == null || t().e(false) != null) {
                        return null;
                    }
                    C4416gp c4416gp = new C4416gp("admin", true);
                    C1621Pp t = t();
                    c7974v22.Q = this;
                    c7974v22.R = c8970z12;
                    c7974v22.U = 1;
                    obj = t.c(n, c4416gp, c7974v22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2723a32 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c8970z12 = c7974v22.R;
                    c2723a32 = c7974v22.Q;
                    LX2.c(obj);
                }
                interfaceC7417sp = (InterfaceC7417sp) obj;
                if (interfaceC7417sp instanceof C7167rp) {
                    if (!(interfaceC7417sp instanceof C6918qp)) {
                        throw new RuntimeException();
                    }
                    if (((C6918qp) interfaceC7417sp).a != EnumC6418op.X) {
                        return null;
                    }
                    c2723a32.b.g(RU1.W, c8970z12.a);
                    c2723a32.I();
                    return null;
                }
                C7167rp c7167rp = (C7167rp) interfaceC7417sp;
                C5589lV0 c5589lV0 = c7167rp.b;
                if (c5589lV0 != null) {
                    if (!AbstractC2396Xa2.o(c5589lV0.a, c8970z12.a)) {
                        return null;
                    }
                }
                String str = c8970z12.a;
                C5839mV0 c5839mV0 = c7167rp.a;
                c2723a32.P(Boolean.valueOf(c5839mV0.c), str, c7167rp.c);
                LinkedHashMap a = c5839mV0.a(8);
                String str2 = c8970z12.a;
                c2723a32.k(str2, a);
                return c2723a32.b.e(str2);
            }
        }
        c7974v22 = new C7974v22(this, cs);
        Object obj2 = c7974v22.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7974v22.U;
        if (i != 0) {
        }
        interfaceC7417sp = (InterfaceC7417sp) obj2;
        if (interfaceC7417sp instanceof C7167rp) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(String str, CS cs) {
        C8224w22 c8224w22;
        int i;
        C8970z12 e;
        C2723a32 c2723a32;
        String str2;
        if (cs instanceof C8224w22) {
            c8224w22 = (C8224w22) cs;
            int i2 = c8224w22.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8224w22.U = i2 - Integer.MIN_VALUE;
                Object obj = c8224w22.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8224w22.U;
                if (i != 0) {
                    LX2.c(obj);
                    e = this.b.e(str);
                    if (e == null) {
                        return Boolean.FALSE;
                    }
                    int d = e.d();
                    if (d != 1 && d != 4) {
                        return Boolean.FALSE;
                    }
                    c8224w22.Q = this;
                    c8224w22.R = e;
                    c8224w22.U = 1;
                    obj = M(e, c8224w22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2723a32 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    e = c8224w22.R;
                    c2723a32 = c8224w22.Q;
                    LX2.c(obj);
                }
                str2 = (String) obj;
                if (str2 != null) {
                    return Boolean.FALSE;
                }
                C2909ao0 c2909ao0 = c2723a32.c;
                String str3 = e.h;
                c8224w22.Q = null;
                c8224w22.R = null;
                c8224w22.U = 2;
                c2909ao0.getClass();
                obj = KX2.h(AbstractC7349sY.b, new C2238Vn0(c2909ao0, str2, str3, null), c8224w22);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c8224w22 = new C8224w22(this, cs);
        Object obj2 = c8224w22.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8224w22.U;
        if (i != 0) {
        }
        str2 = (String) obj2;
        if (str2 != null) {
        }
    }

    public final void z(String str, String str2, boolean z) {
        C0894Ip c0894Ip;
        C3455cz1 c3455cz1 = this.b;
        C8970z12 e = c3455cz1.e(str);
        if (e == null) {
            return;
        }
        String str3 = e.h;
        if (AbstractC2396Xa2.p(str3)) {
            return;
        }
        if (str2 == null || str2.equals(str3)) {
            if (e.i) {
                if (e.k != z) {
                    c3455cz1.g(new C9027zG(z, 2), str);
                    I();
                    return;
                }
                return;
            }
            String o = o(e);
            if (o != null) {
                C1621Pp t = t();
                String a = C6089nV0.a(o);
                if (a != null && (c0894Ip = (C0894Ip) t.e.get(a)) != null) {
                    c0894Ip.c();
                }
            }
            c3455cz1.g(new C9027zG(z, 3), str);
            this.p.remove(str.toLowerCase(Locale.ROOT));
            I();
            u().i();
        }
    }
}
