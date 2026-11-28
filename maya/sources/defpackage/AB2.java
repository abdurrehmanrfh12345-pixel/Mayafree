package defpackage;

import java.net.URI;

/* loaded from: classes.dex */
public final class AB2 {
    public static final AB2 a = new Object();
    public static final C0021Ae2 b = new C0021Ae2(C7690tu2.T);
    public static final C0021Ae2 c = new C0021Ae2(C7690tu2.U);

    public static final C0868Ii1 a() {
        return (C0868Ii1) b.getValue();
    }

    public static final PJ1 b(String str) {
        OJ1 g = AbstractC4244g8.g(str);
        g.c.p("User-Agent", "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
        g.c.p("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
        g.c.p("Accept-Language", "en-IN,en;q=0.9,hi;q=0.8");
        return g.a();
    }

    public static String c(String str) {
        Object rk1;
        String s = AbstractC2396Xa2.s(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"', '\'', '.', ','), " ", "", false);
        if (s.length() == 0 || !AbstractC1564Pa2.y(s, '.')) {
            return null;
        }
        if (!AbstractC2396Xa2.u(s, "http://", false) && !AbstractC2396Xa2.u(s, "https://", false)) {
            s = "https://".concat(s);
        }
        try {
            rk1 = new URI(s);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        URI uri = (URI) rk1;
        if (uri == null) {
            return null;
        }
        String host = uri.getHost();
        if (!(!(host == null || AbstractC2396Xa2.p(host)))) {
            uri = null;
        }
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, CS cs) {
        C9010zB2 c9010zB2;
        int i;
        C5261kB2 c5261kB2;
        if (cs instanceof C9010zB2) {
            c9010zB2 = (C9010zB2) cs;
            int i2 = c9010zB2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9010zB2.S = i2 - Integer.MIN_VALUE;
                Object obj = c9010zB2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c9010zB2.S;
                if (i != 0) {
                    LX2.c(obj);
                    c9010zB2.S = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C7760uB2(str, null), c9010zB2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                c5261kB2 = !(obj instanceof C5261kB2) ? (C5261kB2) obj : null;
                if (c5261kB2 == null) {
                    return c5261kB2.a;
                }
                return null;
            }
        }
        c9010zB2 = new C9010zB2(this, cs);
        Object obj2 = c9010zB2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c9010zB2.S;
        if (i != 0) {
        }
        if (!(obj2 instanceof C5261kB2)) {
        }
        if (c5261kB2 == null) {
        }
    }
}
