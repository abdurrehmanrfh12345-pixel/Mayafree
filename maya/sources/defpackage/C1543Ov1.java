package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: Ov1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1543Ov1 implements InterfaceC1024Jv1 {
    public static final C1543Ov1 a = new Object();
    public static final M92 b;
    public static final ME1 c;
    public static volatile Context d;
    public static volatile C4946iw1 e;
    public static volatile long f;
    public static final ReentrantLock g;
    public static final C5744m71 h;
    public static final C0021Ae2 i;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Ov1] */
    static {
        M92 b2 = AbstractC8066vP2.b(new C5197jw1(C1855Rv1.e, null, false, 0L));
        b = b2;
        c = new ME1(b2);
        g = new ReentrantLock();
        Pattern pattern = C5744m71.d;
        h = AbstractC7583tU.c("application/json");
        i = new C0021Ae2(C6864qb1.j0);
    }

    public static final void a() {
        AbstractC8078vS2 c5698lw1;
        C1543Ov1 c1543Ov1 = a;
        C4946iw1 c4946iw1 = e;
        if (c4946iw1 != null) {
            if (!c4946iw1.a(System.currentTimeMillis())) {
                c4946iw1 = null;
            }
            if (c4946iw1 != null) {
                String g2 = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
                if (g2.length() == 0) {
                    k(new C5698lw1(C1855Rv1.f), "usage");
                    return;
                }
                String j = AbstractC5894mj.j(AbstractC1564Pa2.v0(g2, '/'), "/v1/agentic/plan/usage");
                int[] iArr = C1099Ko0.a;
                if (!C1099Ko0.b(j)) {
                    k(new C5698lw1(new C2479Xv1("host")), "usage");
                    return;
                }
                c(true);
                try {
                    try {
                        C0868Ii1 c0868Ii1 = (C0868Ii1) i.getValue();
                        OJ1 oj1 = new OJ1();
                        oj1.f(j);
                        oj1.c.p("Authorization", "Bearer " + c4946iw1.a);
                        oj1.b();
                        JK1 f2 = c0868Ii1.b(oj1.a()).f();
                        try {
                            int i2 = f2.Q;
                            String d2 = f2.S.d("X-Maya-Relay");
                            if (d2 == null) {
                                d2 = null;
                            }
                            boolean b2 = TX2.b(d2, "1");
                            YE1 ye1 = f2.T;
                            String y = ye1 != null ? ye1.y() : null;
                            if (y == null) {
                                y = "";
                            }
                            c5698lw1 = AS2.o(y, i2, b2);
                            PZ2.s(f2, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                PZ2.s(f2, th);
                                throw th2;
                            }
                        }
                    } finally {
                        c(false);
                    }
                } catch (Exception e2) {
                    c5698lw1 = new C5698lw1(new C2687Zv1(1, e2.getClass().getSimpleName()));
                }
                C5698lw1 c5698lw12 = c5698lw1 instanceof C5698lw1 ? (C5698lw1) c5698lw1 : null;
                AbstractC6829qS2 abstractC6829qS2 = c5698lw12 != null ? c5698lw12.a : null;
                C2479Xv1 c2479Xv1 = abstractC6829qS2 instanceof C2479Xv1 ? (C2479Xv1) abstractC6829qS2 : null;
                String str = c2479Xv1 != null ? c2479Xv1.a : null;
                if (!TX2.b(str, "token_expired") && !TX2.b(str, "unauthenticated")) {
                    k(c5698lw1, "usage");
                    return;
                } else {
                    c1543Ov1.g(c4946iw1.a);
                    j();
                    return;
                }
            }
        }
        j();
    }

    public static AbstractC8078vS2 b(String str, String str2) {
        JSONObject r = AbstractC8195vw.r("device_id", str2, "nonce", AbstractC5036jI0.a());
        r.put("app_version", "5.2.67");
        String jSONObject = r.toString();
        OJ1 g2 = AbstractC4244g8.g(str);
        C5744m71 c5744m71 = C2586Yw0.a;
        for (Map.Entry entry : C2586Yw0.j(System.currentTimeMillis() + f, str2, jSONObject).entrySet()) {
            g2.c((String) entry.getKey(), (String) entry.getValue());
        }
        C5744m71 c5744m712 = h;
        Charset charset = GC.a;
        if (c5744m712 != null) {
            Charset a2 = c5744m712.a(null);
            if (a2 == null) {
                Pattern pattern = C5744m71.d;
                c5744m712 = AbstractC8195vw.c(c5744m712, "; charset=utf-8");
            } else {
                charset = a2;
            }
        }
        byte[] bytes = jSONObject.getBytes(charset);
        int length = bytes.length;
        AbstractC1013Js2.c(bytes.length, 0, length);
        g2.d("POST", new RJ1(c5744m712, length, bytes, 0));
        try {
            JK1 f2 = ((C0868Ii1) i.getValue()).b(g2.a()).f();
            try {
                int i2 = f2.Q;
                String d2 = f2.S.d("X-Maya-Relay");
                if (d2 == null) {
                    d2 = null;
                }
                boolean b2 = TX2.b(d2, "1");
                YE1 ye1 = f2.T;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                AbstractC8078vS2 n = AS2.n(y, i2, b2);
                PZ2.s(f2, null);
                return n;
            } finally {
            }
        } catch (Exception e2) {
            return new C5698lw1(new C2687Zv1(1, e2.getClass().getSimpleName()));
        }
    }

    public static void c(boolean z) {
        M92 m92;
        Object value;
        do {
            m92 = b;
            value = m92.getValue();
        } while (!m92.h(value, C5197jw1.a((C5197jw1) value, null, null, z, 0L, 11)));
    }

    public static String f() {
        String g2 = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        return AbstractC2396Xa2.p(g2) ? "" : AbstractC5894mj.j(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(g2).toString(), '/'), "/v1/agentic/plan");
    }

    public static AbstractC6829qS2 h() {
        return ((C5197jw1) b.getValue()).a;
    }

    public static AbstractC8078vS2 i() {
        Context context = d;
        if (context == null) {
            C5698lw1 c5698lw1 = new C5698lw1(new C2479Xv1("no_context"));
            k(c5698lw1, "token");
            return c5698lw1;
        }
        String g2 = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        if (g2.length() == 0) {
            C5698lw1 c5698lw12 = new C5698lw1(C1855Rv1.f);
            k(c5698lw12, "token");
            return c5698lw12;
        }
        String j = AbstractC5894mj.j(AbstractC1564Pa2.v0(g2, '/'), "/v1/agentic/plan/token");
        int[] iArr = C1099Ko0.a;
        if (!C1099Ko0.b(j)) {
            C5698lw1 c5698lw13 = new C5698lw1(new C2479Xv1("host"));
            k(c5698lw13, "token");
            return c5698lw13;
        }
        C5744m71 c5744m71 = C2586Yw0.a;
        String b2 = C2586Yw0.b(context);
        if (b2.length() == 0 || b2.equals("unknown")) {
            C5698lw1 c5698lw14 = new C5698lw1(new C2479Xv1("bad_device"));
            k(c5698lw14, "token");
            return c5698lw14;
        }
        c(true);
        try {
            AbstractC8078vS2 b3 = b(j, b2);
            if ((b3 instanceof C5698lw1) && TX2.b(((C5698lw1) b3).a, C1855Rv1.c) && ((C5698lw1) b3).b > 0) {
                f = ((C5698lw1) b3).b - System.currentTimeMillis();
                b3 = b(j, b2);
            }
            k(b3, "token");
            c(false);
            return b3;
        } catch (Throwable th) {
            c(false);
            throw th;
        }
    }

    public static AbstractC8078vS2 j() {
        ReentrantLock reentrantLock = g;
        if (!reentrantLock.tryLock(30000L, TimeUnit.MILLISECONDS)) {
            return new C5698lw1(new C1959Sv1(1));
        }
        try {
            C4946iw1 c4946iw1 = e;
            if (c4946iw1 != null) {
                if (!c4946iw1.a(System.currentTimeMillis())) {
                    c4946iw1 = null;
                }
                if (c4946iw1 != null) {
                    C5448kw1 c5448kw1 = new C5448kw1(c4946iw1.a, 0L, ((C5197jw1) b.getValue()).b);
                    reentrantLock.unlock();
                    return c5448kw1;
                }
            }
            AbstractC8078vS2 i2 = i();
            reentrantLock.unlock();
            return i2;
        } catch (Throwable th) {
            g.unlock();
            throw th;
        }
    }

    public static void k(AbstractC8078vS2 abstractC8078vS2, String str) {
        C4195fw1 c4195fw1;
        AbstractC6829qS2 abstractC6829qS2;
        Object value;
        String concat;
        Object value2;
        C5948mw1 c5948mw1;
        Context context;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = abstractC8078vS2 instanceof C5448kw1;
        C5448kw1 c5448kw1 = z ? (C5448kw1) abstractC8078vS2 : null;
        if (c5448kw1 == null || (c4195fw1 = c5448kw1.c) == null) {
            C5948mw1 c5948mw12 = abstractC8078vS2 instanceof C5948mw1 ? (C5948mw1) abstractC8078vS2 : null;
            c4195fw1 = c5948mw12 != null ? c5948mw12.a : null;
        }
        if (c4195fw1 != null && (context = d) != null) {
            boolean z2 = c4195fw1.i;
            SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
            edit.putBoolean("ultra_granted", z2);
            edit.apply();
            B7.d.a();
        }
        C1855Rv1 c1855Rv1 = C1855Rv1.b;
        if (z) {
            C4195fw1 c4195fw12 = ((C5448kw1) abstractC8078vS2).c;
            abstractC6829qS2 = c4195fw12 != null ? AS2.k(c4195fw12, currentTimeMillis) : c1855Rv1;
        } else if (abstractC8078vS2 instanceof C5948mw1) {
            abstractC6829qS2 = AS2.k(((C5948mw1) abstractC8078vS2).a, currentTimeMillis);
        } else {
            if (!(abstractC8078vS2 instanceof C5698lw1)) {
                throw new RuntimeException();
            }
            abstractC6829qS2 = ((C5698lw1) abstractC8078vS2).a;
        }
        n(abstractC6829qS2, c4195fw1);
        if (z) {
            C5448kw1 c5448kw12 = (C5448kw1) abstractC8078vS2;
            long m = BU2.m(c5448kw12.b, 120L, 3600L);
            e = new C4946iw1((1000 * m) + currentTimeMillis, c5448kw12.a);
            M92 m92 = b;
            while (true) {
                Object value3 = m92.getValue();
                C5197jw1 c5197jw1 = (C5197jw1) value3;
                C4195fw1 c4195fw13 = c5448kw12.c;
                if (c4195fw13 == null) {
                    c4195fw13 = c5197jw1.b;
                }
                C4195fw1 c4195fw14 = c4195fw13;
                C1855Rv1 c1855Rv12 = c1855Rv1;
                if (m92.h(value3, C5197jw1.a(c5197jw1, c4195fw14 != null ? AS2.k(c4195fw14, currentTimeMillis) : c1855Rv1, c4195fw14, false, currentTimeMillis, 4))) {
                    break;
                } else {
                    c1855Rv1 = c1855Rv12;
                }
            }
            File file = W5.a;
            C4195fw1 c4195fw15 = c5448kw12.c;
            String valueOf = c4195fw15 != null ? Double.valueOf(c4195fw15.b) : "-";
            C4195fw1 c4195fw16 = c5448kw12.c;
            Object valueOf2 = c4195fw16 != null ? Double.valueOf(c4195fw16.c) : "-";
            W5.c("AGENTIC plan token ok ttl_s=" + m + " daily=" + valueOf + " weekly=" + valueOf2 + " state=" + h().d());
            return;
        }
        if (abstractC8078vS2 instanceof C5948mw1) {
            M92 m922 = b;
            do {
                value2 = m922.getValue();
                c5948mw1 = (C5948mw1) abstractC8078vS2;
            } while (!m922.h(value2, C5197jw1.a((C5197jw1) value2, AS2.k(c5948mw1.a, currentTimeMillis), c5948mw1.a, false, currentTimeMillis, 4)));
            File file2 = W5.a;
            C4195fw1 c4195fw17 = c5948mw1.a;
            W5.c("AGENTIC plan usage daily=" + c4195fw17.b + " weekly=" + c4195fw17.c + " state=" + h().d());
            return;
        }
        if (abstractC8078vS2 instanceof C5698lw1) {
            C5698lw1 c5698lw1 = (C5698lw1) abstractC8078vS2;
            if (c5698lw1.a.c()) {
                e = null;
            }
            M92 m923 = b;
            do {
                value = m923.getValue();
            } while (!m923.h(value, C5197jw1.a((C5197jw1) value, c5698lw1.a, null, false, currentTimeMillis, 6)));
            File file3 = W5.a;
            String d2 = c5698lw1.a.d();
            AbstractC6829qS2 abstractC6829qS22 = c5698lw1.a;
            if (abstractC6829qS22 instanceof C2687Zv1) {
                C2687Zv1 c2687Zv1 = (C2687Zv1) abstractC6829qS22;
                int i2 = c2687Zv1.a;
                concat = " cause=" + AbstractC2628Zg2.u(i2) + " detail=" + AbstractC1564Pa2.p0(60, c2687Zv1.b);
            } else {
                concat = abstractC6829qS22 instanceof C2375Wv1 ? " reason=".concat(AbstractC1564Pa2.p0(40, ((C2375Wv1) abstractC6829qS22).a)) : abstractC6829qS22 instanceof C2583Yv1 ? " reason=".concat(AbstractC1564Pa2.p0(40, ((C2583Yv1) abstractC6829qS22).a)) : abstractC6829qS22 instanceof C2063Tv1 ? AT0.e(((C2063Tv1) abstractC6829qS22).a, " until=") : abstractC6829qS22 instanceof C1959Sv1 ? AbstractC4244g8.j(" retry_after_s=", ((C1959Sv1) abstractC6829qS22).a) : "";
            }
            W5.c("AGENTIC plan " + str + " refused state=" + d2 + concat);
        }
    }

    public static Object l(Context context, CS cs) {
        return KX2.h(AbstractC7349sY.b, new C1439Nv1(context, null), cs);
    }

    public static void n(AbstractC6829qS2 abstractC6829qS2, C4195fw1 c4195fw1) {
        int i2;
        int i3;
        Context context = d;
        if (context == null) {
            return;
        }
        try {
            C3443cw1 g2 = OR2.g(context);
            C3443cw1 b2 = AbstractC7578tS2.b(g2, abstractC6829qS2, c4195fw1);
            if (TX2.b(b2, g2)) {
                return;
            }
            OR2.i(context, b2);
            int i4 = 0;
            if ((b2 != null ? b2.a : 0) != (g2 != null ? g2.a : 0)) {
                File file = W5.a;
                String str = "-";
                String d2 = (g2 == null || (i3 = g2.a) == 0) ? "-" : AbstractC1815Rl1.d(i3);
                if (b2 != null && (i2 = b2.a) != 0) {
                    str = AbstractC1815Rl1.d(i2);
                }
                long j = b2 != null ? b2.b : 0L;
                if (b2 != null && b2.c) {
                    i4 = 1;
                }
                W5.c("AGENTIC plan held " + d2 + " -> " + str + " until=" + j + " gift=" + i4);
            }
        } catch (Throwable unused) {
        }
    }

    public final void d(Double d2, Double d3) {
        M92 m92;
        Object value;
        C5197jw1 c5197jw1;
        C4195fw1 c4195fw1;
        if (d2 == null && d3 == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        do {
            m92 = b;
            value = m92.getValue();
            c5197jw1 = (C5197jw1) value;
            AbstractC6829qS2 abstractC6829qS2 = c5197jw1.a;
            boolean z = abstractC6829qS2 instanceof C2167Uv1;
            if (((!z && !(abstractC6829qS2 instanceof C2271Vv1)) || !abstractC6829qS2.f(currentTimeMillis)) && (c4195fw1 = c5197jw1.b) != null) {
                C4195fw1 a2 = C4195fw1.a(c4195fw1, d2 != null ? d2.doubleValue() : c4195fw1.b, d3 != null ? d3.doubleValue() : c4195fw1.c, 0L, 0L, 1017);
                if (TX2.b(abstractC6829qS2, C1855Rv1.b) || TX2.b(abstractC6829qS2, C1855Rv1.e) || z || (abstractC6829qS2 instanceof C2271Vv1)) {
                    abstractC6829qS2 = AS2.k(a2, currentTimeMillis);
                }
                c5197jw1 = C5197jw1.a(c5197jw1, abstractC6829qS2, a2, false, currentTimeMillis, 4);
            }
        } while (!m92.h(value, c5197jw1));
    }

    public final AbstractC6329oS2 e() {
        AbstractC6329oS2 c1128Kv1;
        C4946iw1 c4946iw1 = e;
        if (c4946iw1 != null) {
            if (!c4946iw1.a(System.currentTimeMillis())) {
                c4946iw1 = null;
            }
            if (c4946iw1 != null) {
                return new C1231Lv1(c4946iw1.a);
            }
        }
        ReentrantLock reentrantLock = g;
        if (!reentrantLock.tryLock(30000L, TimeUnit.MILLISECONDS)) {
            return new C1128Kv1(new C1959Sv1(1));
        }
        try {
            C4946iw1 c4946iw12 = e;
            if (c4946iw12 != null) {
                C4946iw1 c4946iw13 = c4946iw12.a(System.currentTimeMillis()) ? c4946iw12 : null;
                if (c4946iw13 != null) {
                    C1231Lv1 c1231Lv1 = new C1231Lv1(c4946iw13.a);
                    reentrantLock.unlock();
                    return c1231Lv1;
                }
            }
            AbstractC8078vS2 i2 = i();
            if (i2 instanceof C5448kw1) {
                c1128Kv1 = new C1231Lv1(((C5448kw1) i2).a);
            } else if (i2 instanceof C5698lw1) {
                c1128Kv1 = new C1128Kv1(((C5698lw1) i2).a);
            } else {
                if (!(i2 instanceof C5948mw1)) {
                    throw new RuntimeException();
                }
                c1128Kv1 = new C1128Kv1(new C2479Xv1("usage"));
            }
            reentrantLock.unlock();
            return c1128Kv1;
        } catch (Throwable th) {
            g.unlock();
            throw th;
        }
    }

    public final void g(String str) {
        C4946iw1 c4946iw1 = e;
        if (TX2.b(c4946iw1 != null ? c4946iw1.a : null, str)) {
            e = null;
        }
    }

    public final void m(AbstractC6829qS2 abstractC6829qS2) {
        Object value;
        C5197jw1 c5197jw1;
        C4195fw1 c4195fw1;
        if (abstractC6829qS2.c()) {
            e = null;
        }
        n(abstractC6829qS2, null);
        M92 m92 = b;
        do {
            value = m92.getValue();
            c5197jw1 = (C5197jw1) value;
            C4195fw1 c4195fw12 = c5197jw1.b;
            if (c4195fw12 != null) {
                if (abstractC6829qS2 instanceof C2167Uv1) {
                    long j = ((C2167Uv1) abstractC6829qS2).a;
                    Long valueOf = Long.valueOf(j);
                    if (j <= 0) {
                        valueOf = null;
                    }
                    c4195fw12 = C4195fw1.a(c4195fw12, 100.0d, 0.0d, valueOf != null ? valueOf.longValue() : c4195fw12.d, 0L, 1013);
                } else if (abstractC6829qS2 instanceof C2271Vv1) {
                    long j2 = ((C2271Vv1) abstractC6829qS2).a;
                    Long valueOf2 = Long.valueOf(j2);
                    if (j2 <= 0) {
                        valueOf2 = null;
                    }
                    c4195fw12 = C4195fw1.a(c4195fw12, 0.0d, 100.0d, 0L, valueOf2 != null ? valueOf2.longValue() : c4195fw12.e, 1003);
                }
                c4195fw1 = c4195fw12;
            } else {
                c4195fw1 = null;
            }
        } while (!m92.h(value, C5197jw1.a(c5197jw1, abstractC6829qS2, c4195fw1, false, System.currentTimeMillis(), 4)));
    }
}
