package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: xK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8544xK0 {
    public static final C8544xK0 a = new Object();
    public static final C5744m71 b;
    public static final C0021Ae2 c;
    public static final C0021Ae2 d;
    public static final Set e;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, xK0] */
    static {
        Pattern pattern = C5744m71.d;
        b = AbstractC7583tU.c("application/json");
        c = new C0021Ae2(C7294sK0.Q);
        d = new C0021Ae2(C7294sK0.P);
        e = Collections.synchronizedSet(new HashSet());
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0098, code lost:
    
        if (r2 != null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC6545pK0 b(PJ1 pj1, InterfaceC1974Sz0 interfaceC1974Sz0, C7044rK0 c7044rK0, InterfaceC0543Ff0 interfaceC0543Ff0) {
        AbstractC6545pK0 c6045nK0;
        TE1 b2 = ((C0868Ii1) c.getValue()).b(pj1);
        BY V = interfaceC1974Sz0 != null ? interfaceC1974Sz0.V(new M7(b2, 1)) : null;
        if (c7044rK0 != null) {
            c7044rK0.a(new C8294wK0(b2, 0));
        }
        try {
            try {
                JK1 f = b2.f();
                try {
                    Object l = interfaceC0543Ff0.l(f);
                    PZ2.s(f, null);
                    c6045nK0 = (AbstractC6545pK0) l;
                } finally {
                }
            } finally {
                if (c7044rK0 != null) {
                    c7044rK0.b();
                }
                if (V != null) {
                    V.a();
                }
            }
        } catch (Exception e2) {
            if (interfaceC1974Sz0 == null || interfaceC1974Sz0.c()) {
                String message = e2.getMessage();
                if (message == null) {
                    message = e2.getClass().getSimpleName();
                }
                c6045nK0 = new C6045nK0("exception: ".concat(message), true, false, false, c7044rK0 != null ? new C3633dh0(e2.getClass().getSimpleName()) : null, null, 44);
            } else {
                c6045nK0 = new C6045nK0("cancelled", false, false, false, null, null, 60);
            }
            if (c7044rK0 != null) {
                c7044rK0.b();
            }
        }
    }

    public static AbstractC6545pK0 c(String str, String str2, boolean z, boolean z2, boolean z3) {
        if (AbstractC2396Xa2.p(str2)) {
            return new C6045nK0(AbstractC5894mj.j(str, ": empty content"), true, false, false, null, null, 60);
        }
        if (z2 || z3) {
            return new C5795mK0(str2, 0, z || !z2);
        }
        return new C6045nK0(AbstractC5894mj.j(str, ": stream cut mid-answer"), true, false, false, null, null, 60);
    }

    public static AbstractC6545pK0 d(int i, String str, String str2, String str3) {
        C6295oK0 c6295oK0;
        List list = AbstractC5387kh0.b;
        AbstractC5387kh0 c2 = AbstractC5078jS2.c(i, str3);
        if (c2 == null) {
            c2 = new C3883eh0(i, "");
        }
        AbstractC5387kh0 abstractC5387kh0 = c2;
        String e2 = e(str3);
        if (abstractC5387kh0 instanceof C3382ch0) {
            return new C6045nK0(AbstractC3637di0.l(str, i, " unavailable (", ((C3382ch0) abstractC5387kh0).g ? ", not on this key's tier" : "", ")"), false, true, false, abstractC5387kh0, null, 40);
        }
        if (abstractC5387kh0 instanceof C2626Zg0) {
            return new C6295oK0(new EE1((Long) null, true, 4), AbstractC3830eU.j(str, " 429 (day): ", AbstractC1564Pa2.p0(160, e2)), abstractC5387kh0, null, null, 24);
        }
        if (abstractC5387kh0 instanceof C3132bh0) {
            Long l = ((C3132bh0) abstractC5387kh0).f;
            if (l == null) {
                l = FE1.a(str2, str3).a;
            }
            c6295oK0 = new C6295oK0(new EE1(l, false, 6), AbstractC3830eU.j(str, " 429: ", AbstractC1564Pa2.p0(160, e2)), abstractC5387kh0, null, null, 24);
        } else if (abstractC5387kh0 instanceof C4886ih0) {
            Long l2 = ((C4886ih0) abstractC5387kh0).f;
            if (l2 == null) {
                l2 = FE1.a(str2, str3).a;
            }
            c6295oK0 = new C6295oK0(new EE1(l2, false, 6), AbstractC3830eU.j(str, " 429 (tokens): ", AbstractC1564Pa2.p0(160, e2)), abstractC5387kh0, null, null, 24);
        } else {
            if (!(abstractC5387kh0 instanceof C5136jh0)) {
                if (abstractC5387kh0 instanceof C2881ah0) {
                    return new C6045nK0(AbstractC3637di0.l(str, i, " HTTP ", ": ", AbstractC1564Pa2.p0(120, e2)), false, false, true, abstractC5387kh0, null, 36);
                }
                return abstractC5387kh0 instanceof C4134fh0 ? true : abstractC5387kh0 instanceof C4636hh0 ? true : abstractC5387kh0 instanceof C3633dh0 ? new C6045nK0(AbstractC4244g8.k(str, i, " HTTP "), true, false, false, abstractC5387kh0, null, 44) : new C6045nK0(AbstractC3637di0.l(str, i, " HTTP ", ": ", AbstractC1564Pa2.p0(160, e2)), false, false, false, abstractC5387kh0, null, 44);
            }
            c6295oK0 = new C6295oK0(FE1.a(str2, str3), AbstractC3830eU.j(str, " 429: ", AbstractC1564Pa2.p0(160, e2)), abstractC5387kh0, null, null, 24);
        }
        return c6295oK0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Type inference failed for: r1v0, types: [RK1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String e(String str) {
        String str2;
        JSONObject jSONObject;
        JSONObject optJSONObject;
        String str3;
        boolean p;
        try {
            jSONObject = new JSONObject(str);
            optJSONObject = jSONObject.optJSONObject("error");
        } catch (Throwable th) {
            str2 = new RK1(th);
        }
        if (optJSONObject != null) {
            String optString = optJSONObject.optString("message");
            str3 = optString;
            if (optString == null) {
            }
            p = AbstractC2396Xa2.p(str3);
            str2 = str3;
            if (p) {
                str2 = str;
            }
            if (!(str2 instanceof RK1)) {
                str = str2;
            }
            return str.replace('\n', ' ');
        }
        str3 = jSONObject.optString("message");
        p = AbstractC2396Xa2.p(str3);
        str2 = str3;
        if (p) {
        }
        if (!(str2 instanceof RK1)) {
        }
        return str.replace('\n', ' ');
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0034, code lost:
    
        if (r0.length() <= 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0036, code lost:
    
        r10.j(r3, r0.toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean f(InterfaceC5434kt interfaceC5434kt, InterfaceC1974Sz0 interfaceC1974Sz0, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0959Jf0 interfaceC0959Jf0) {
        String str;
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        while (true) {
            String str2 = "";
            while (true) {
                if (interfaceC1974Sz0 != null && !interfaceC1974Sz0.c()) {
                    return false;
                }
                try {
                    str = interfaceC5434kt.S();
                } catch (Exception unused) {
                    str = null;
                    z = false;
                }
                if (str == null) {
                    if (sb.length() > 0) {
                        interfaceC0959Jf0.j(str2, sb.toString());
                    }
                    return z;
                }
                if (str.length() == 0) {
                    break;
                }
                if (AbstractC2396Xa2.u(str, "event:", false)) {
                    str2 = AbstractC1564Pa2.s0(str.substring(6)).toString();
                } else if (AbstractC2396Xa2.u(str, "data:", false)) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(AbstractC1564Pa2.w0(str.substring(5)).toString());
                } else if (AbstractC2396Xa2.u(str, ":", false) && interfaceC0543Ff0 != null) {
                    interfaceC0543Ff0.l(str);
                }
            }
            sb.setLength(0);
        }
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, UG1] */
    public final AbstractC6545pK0 a(String str, InterfaceC5434kt interfaceC5434kt, C7562tO2 c7562tO2, InterfaceC1974Sz0 interfaceC1974Sz0, C7044rK0 c7044rK0) {
        int i;
        StringBuilder sb = new StringBuilder();
        ?? obj = new Object();
        obj.N = "";
        ?? obj2 = new Object();
        ?? obj3 = new Object();
        ?? obj4 = new Object();
        obj4.N = "";
        ?? obj5 = new Object();
        ?? obj6 = new Object();
        boolean f = f(interfaceC5434kt, interfaceC1974Sz0, null, new C8044vK0(c7044rK0, c7562tO2, sb, obj2, str, obj3, obj4, obj5, obj6, obj));
        String str2 = (String) obj5.N;
        if (str2 != null) {
            return new C6045nK0("blocked: ".concat(str2), false, false, false, new C4385gh0(str2), null, 44);
        }
        String str3 = (String) obj2.N;
        if (str3 != null) {
            int i2 = obj3.N;
            return i2 >= 400 ? d(i2, str, null, (String) obj4.N) : new C6045nK0(str3, false, false, false, null, null, 60);
        }
        if (AbstractC2396Xa2.p(sb)) {
            List list = AbstractC5387kh0.b;
            if (AbstractC5387kh0.d.contains(((String) obj.N).toUpperCase(Locale.ROOT))) {
                return new C6045nK0("blocked: " + obj.N, false, false, false, new C4385gh0((String) obj.N), null, 44);
            }
        }
        AbstractC6545pK0 c2 = c(str, sb.toString(), TX2.b(obj.N, "MAX_TOKENS"), !AbstractC2396Xa2.p((CharSequence) obj.N), f);
        if (!(c2 instanceof C5795mK0) || (i = obj6.N) <= 0) {
            return c2;
        }
        C5795mK0 c5795mK0 = (C5795mK0) c2;
        return new C5795mK0(c5795mK0.a, i, c5795mK0.b);
    }
}
