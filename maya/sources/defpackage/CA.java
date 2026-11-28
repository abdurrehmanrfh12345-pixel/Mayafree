package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class CA {
    public static volatile boolean e;
    public static volatile Context f;
    public static final M92 h;
    public static final ME1 i;
    public static final M92 j;
    public static final ME1 k;
    public static final CB l;
    public static F82 m;
    public static volatile long n;
    public static volatile long o;
    public static long p;
    public static final Set q;
    public static final ConcurrentHashMap r;
    public static String s;
    public static boolean t;
    public static final List u;
    public static long v;
    public static final CA a = new Object();
    public static final EnumC2999bA b = EnumC2999bA.V;
    public static final AS c = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public static final C4625he1 d = SN2.a();
    public static final MF2 g = AbstractC9086zU2.b(System.nanoTime());

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, CA] */
    static {
        M92 b2 = AbstractC8066vP2.b(null);
        h = b2;
        i = new ME1(b2);
        M92 b3 = AbstractC8066vP2.b(new C6254oA());
        j = b3;
        k = new ME1(b3);
        l = new CB();
        p = 1L;
        q = Collections.synchronizedSet(new HashSet());
        r = new ConcurrentHashMap();
        u = TK.m("carrom_status", "carrom_play_for_me", "carrom_suggest");
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x027f, code lost:
    
        if (r7.a() != false) goto L117;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0347  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C4950ix1 c4950ix1) {
        C5756mA1 c5756mA1;
        String str;
        C3299cM1 c3299cM1;
        C3299cM1 c3299cM12;
        String str2;
        String str3;
        String str4;
        String str5;
        Object obj;
        CA ca;
        LY1 ly1;
        Object rk1;
        KY1 ky1;
        Integer c2;
        int i2;
        CA ca2 = a;
        C0204By1 d2 = d();
        if (d2 == null || (c5756mA1 = ((C0308Cy1) d2.e.N.getValue()).a) == null || (str = c5756mA1.a) == null) {
            return;
        }
        C3299cM1 c3299cM13 = c4950ix1.b;
        LY1 ly12 = null;
        if (c3299cM13 == null || !TX2.b(c3299cM13.b, "carrom")) {
            s = null;
            return;
        }
        ZA c3 = AbstractC2851aZ2.c(c3299cM13, str);
        RL1 rl1 = c3.e;
        String str6 = rl1 != null ? rl1.b : null;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = "dost";
        if (!TX2.b(s, c3299cM13.a)) {
            CB cb = l;
            cb.c();
            r.clear();
            M92 m92 = j;
            C6254oA c6254oA = new C6254oA();
            m92.getClass();
            m92.j(null, c6254oA);
            if (c3.a()) {
                c(true);
            }
            if (c3.a() && (i2 = c3.q) != 0) {
                boolean z = i2 == 10;
                String obj2 = AbstractC1564Pa2.s0(str6).toString();
                if (obj2.length() == 0 || Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(obj2).find()) {
                    obj2 = "dost";
                }
                cb.a("[SYSTEM EVENT - dost ke saath carrom] " + AbstractC2628Zg2.l(obj2, " ke phone pe Carrom ka ", z ? "naya" : "purana", " version hai: ye game is phone pe nahi khel sakte, dono phone pe shot ka hisaab alag aayega (koi shot nahi gaya). Dono phone update karo, phir dobara khelo.") + " Boss ko seedhe shabdon me batao. Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Koi tool mat chalao.", false);
                ca2.k();
                String str8 = c3299cM13.a;
                String lowerCase = AbstractC6454oy.j(c3.q).toLowerCase(Locale.ROOT);
                String p0 = AbstractC1564Pa2.p0(60, c3299cM13.d);
                StringBuilder o2 = AbstractC8195vw.o("room ", str8, " refused: ", lowerCase, " (");
                o2.append(p0);
                o2.append(")");
                m(o2.toString());
            }
        }
        PX2 px2 = c4950ix1.a;
        if (px2 instanceof SL1) {
            OL1 ol1 = ((SL1) px2).a;
            String k2 = AbstractC4244g8.k(c3299cM13.a, ol1.a, "#");
            boolean remove = q.remove(k2);
            String str9 = ol1.b;
            String obj3 = str9 != null ? AbstractC1564Pa2.s0(str9).toString() : null;
            boolean b2 = TX2.b(TX2.b(obj3, "0") ? 0 : TX2.b(obj3, "1") ? 1 : null, c3.c);
            if (!b2) {
                try {
                    C5520lE c5520lE = C5520lE.a;
                    InterfaceC0439Ef0 interfaceC0439Ef0 = C5520lE.y;
                    if (interfaceC0439Ef0 != null) {
                        interfaceC0439Ef0.a();
                    }
                } catch (Throwable unused) {
                }
            }
            int i3 = ol1.a;
            TA ta = (TA) r.remove(k2);
            Iterator it = c3299cM13.g.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (((OL1) obj).a == i3) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            OL1 ol12 = (OL1) obj;
            if (ol12 == null) {
                ca = ca2;
                c3299cM1 = c3299cM13;
            } else {
                String str10 = ol12.b;
                String obj4 = str10 != null ? AbstractC1564Pa2.s0(str10).toString() : null;
                Integer num = TX2.b(obj4, "0") ? 0 : TX2.b(obj4, "1") ? 1 : null;
                if (num != null) {
                    int intValue = num.intValue();
                    String str11 = ol12.c;
                    if (ta == null || !TX2.b(ta.c, str11)) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj5 : c3299cM13.g) {
                            if (((OL1) obj5).a < i3) {
                                arrayList.add(obj5);
                            }
                        }
                        WA e2 = ZY2.e(c3299cM13.a, arrayList);
                        if (e2.b) {
                            try {
                                rk1 = new JSONObject(str11);
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            if (rk1 instanceof RK1) {
                                rk1 = null;
                            }
                            JSONObject jSONObject = (JSONObject) rk1;
                            if (jSONObject != null && (c2 = EZ2.c("x", jSONObject)) != null) {
                                int intValue2 = c2.intValue();
                                Integer c4 = EZ2.c("angle", jSONObject);
                                if (c4 != null) {
                                    int intValue3 = c4.intValue();
                                    Integer c5 = EZ2.c("power", jSONObject);
                                    if (c5 != null) {
                                        ky1 = new KY1(intValue2, intValue3, c5.intValue());
                                    }
                                }
                            }
                            ky1 = null;
                            if (ky1 != null) {
                                List list = C3504dB.a;
                                AbstractC3253cB a2 = C3504dB.a(e2.a, intValue, ky1, true);
                                C2752aB c2752aB = a2 instanceof C2752aB ? (C2752aB) a2 : null;
                                if (c2752aB != null) {
                                    long j2 = p;
                                    p = 1 + j2;
                                    MY1 my1 = c2752aB.b;
                                    KY1 ky12 = my1.b;
                                    XO xo = c2752aB.c;
                                    c3299cM1 = c3299cM13;
                                    ca = ca2;
                                    ly12 = new LY1(j2, intValue, ky12, (ArrayList) ((List) xo.g), (ArrayList) ((List) xo.h), (ArrayList) ((List) xo.e), (ArrayList) ((List) xo.f), my1, ol12.e, (List) xo.i);
                                }
                            }
                        }
                    } else {
                        long j3 = p;
                        p = j3 + 1;
                        C2752aB c2752aB2 = ta.g;
                        MY1 my12 = c2752aB2.b;
                        KY1 ky13 = my12.b;
                        XO xo2 = c2752aB2.c;
                        ly1 = new LY1(j3, intValue, ky13, (ArrayList) ((List) xo2.g), (ArrayList) ((List) xo2.h), (ArrayList) ((List) xo2.e), (ArrayList) ((List) xo2.f), my12, ol12.e, (List) xo2.i);
                        ca = ca2;
                        c3299cM1 = c3299cM13;
                        if (ly1 != null) {
                            M92 m922 = j;
                            m922.j(null, C6254oA.a((C6254oA) m922.getValue(), false, false, null, 0, null, ly1, 31));
                            o = ly1.a() + System.currentTimeMillis();
                            if (!remove) {
                                l.b(AbstractC3853eZ2.k(AbstractC3853eZ2.n(!b2 ? 4 : ol1.e ? 3 : 1, str6), ly1.h), AbstractC3853eZ2.l(c3.f, c3.b(), str6), c3.f.b(), true);
                                ca.k();
                            }
                        }
                        if (c3.a()) {
                            c(false);
                        }
                    }
                }
                ca = ca2;
                c3299cM1 = c3299cM13;
                ly1 = null;
                if (ly1 != null) {
                }
                if (c3.a()) {
                }
            }
            ly1 = ly12;
            if (ly1 != null) {
            }
            if (c3.a()) {
            }
        } else {
            c3299cM1 = c3299cM13;
            if (px2 instanceof XL1 ? true : px2 instanceof TL1) {
                c3299cM12 = c3299cM1;
                if (TX2.b(s, c3299cM12.a) && t && !c3.a() && c3.j != null) {
                    OL1 ol13 = (OL1) SK.T(c3299cM12.g);
                    boolean z2 = (ol13 != null ? ol13.f : null) != null;
                    if (c3.q != 0) {
                        CB cb2 = l;
                        String obj6 = AbstractC1564Pa2.s0(str6).toString();
                        if (obj6.length() != 0 && !Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(obj6).find()) {
                            str7 = obj6;
                        }
                        cb2.a("[SYSTEM EVENT - dost ke saath carrom] Game ruk gayi, koi nahi jeeta: " + str7 + " ke phone pe Carrom ka alag version hai. Dono phone update karo, phir dobara khelo. Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Koi tool mat chalao.", true);
                        ca2.k();
                    } else if (!z2) {
                        String obj7 = AbstractC1564Pa2.s0(str6).toString();
                        if (obj7.length() != 0 && !Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(obj7).find()) {
                            str7 = obj7;
                        }
                        int C = AbstractC8195vw.C(c3.j.a);
                        if (C == 0) {
                            str2 = c3.j.b;
                            str3 = "[SYSTEM EVENT - dost ke saath carrom] Game khatam: Boss jeet gaye (";
                            str4 = "). Ek line me badhai do. ";
                        } else if (C == 1) {
                            str5 = AT0.i("[SYSTEM EVENT - dost ke saath carrom] Game khatam: ", str7, " jeet gaye (", c3.j.b, "). Boss ko halki tasalli do. ");
                            l.a(AbstractC5894mj.j(str5, "Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Koi tool mat chalao."), true);
                            ca2.k();
                        } else if (C == 2) {
                            str2 = c3.j.b;
                            str3 = "[SYSTEM EVENT - dost ke saath carrom] Game ruk gayi (";
                            str4 = "), koi nahi jeeta. ";
                        } else {
                            if (C != 3) {
                                throw new RuntimeException();
                            }
                            str2 = c3.j.b;
                            str3 = "[SYSTEM EVENT - dost ke saath carrom] Game khatam (";
                            str4 = "). ";
                        }
                        str5 = AbstractC1815Rl1.g(str3, str2, str4);
                        l.a(AbstractC5894mj.j(str5, "Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Koi tool mat chalao."), true);
                        ca2.k();
                    }
                }
                s = c3299cM12.a;
                t = c3.a();
            }
        }
        c3299cM12 = c3299cM1;
        s = c3299cM12.a;
        t = c3.a();
    }

    public static boolean b() {
        ZA za = (ZA) h.getValue();
        return za != null && za.a();
    }

    public static void c(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (z || currentTimeMillis - v >= 60000) {
            v = currentTimeMillis;
            try {
                C0261Cm2 c0261Cm2 = C0261Cm2.a;
                C0261Cm2.a(u);
            } catch (Throwable unused) {
            }
        }
    }

    public static C0204By1 d() {
        Context context = f;
        if (context != null) {
            return C0204By1.Y.n(context);
        }
        return null;
    }

    public static C6004nA e(UY2 uy2, TA ta) {
        M92 m92 = j;
        C6254oA a2 = C6254oA.a((C6254oA) m92.getValue(), false, false, null, 0, uy2, null, 47);
        m92.getClass();
        m92.j(null, a2);
        return new C6004nA(uy2, ta);
    }

    public static Object i(String str, CS cs) {
        C0204By1 d2 = d();
        if (d2 == null) {
            return C3948ex1.a;
        }
        C3299cM1 c3299cM1 = (C3299cM1) d2.i.N.getValue();
        return c3299cM1 == null ? new C3697dx1("room_closed") : d2.K(str, c3299cM1.a, cs);
    }

    public static void m(String str) {
        try {
            File file = W5.a;
            W5.c("PLAY carrom " + str);
        } catch (Throwable unused) {
        }
    }

    public final void f(Context context) {
        if (e) {
            return;
        }
        synchronized (this) {
            if (e) {
                return;
            }
            e = true;
            f = context.getApplicationContext();
            C3204bz1.a.a("carrom", C3249cA.b);
            C0204By1 n2 = C0204By1.Y.n(context.getApplicationContext());
            AS as = c;
            KX2.d(as, null, 0, new C7253sA(n2, null), 3);
            KX2.d(as, null, 0, new C7503tA(n2, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(KY1 ky1, boolean z, CS cs) {
        C7753uA c7753uA;
        EnumC7579tT enumC7579tT;
        int i2;
        C4625he1 c4625he1;
        boolean z2;
        InterfaceC3872ee1 interfaceC3872ee1;
        Object h2;
        try {
            if (cs instanceof C7753uA) {
                c7753uA = (C7753uA) cs;
                int i3 = c7753uA.W;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c7753uA.W = i3 - Integer.MIN_VALUE;
                    Object obj = c7753uA.U;
                    enumC7579tT = EnumC7579tT.N;
                    i2 = c7753uA.W;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c7753uA.Q = ky1;
                        c4625he1 = d;
                        c7753uA.R = c4625he1;
                        z2 = false;
                        c7753uA.S = false;
                        c7753uA.T = z;
                        c7753uA.W = 1;
                        if (c4625he1.d(c7753uA, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = (InterfaceC3872ee1) c7753uA.Q;
                            try {
                                LX2.c(obj);
                                C6004nA c6004nA = (C6004nA) obj;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return c6004nA;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        z = c7753uA.T;
                        boolean z3 = c7753uA.S;
                        C4625he1 c4625he12 = c7753uA.R;
                        KY1 ky12 = (KY1) c7753uA.Q;
                        LX2.c(obj);
                        c4625he1 = c4625he12;
                        z2 = z3;
                        ky1 = ky12;
                    }
                    CA ca = a;
                    c7753uA.Q = c4625he1;
                    c7753uA.R = null;
                    c7753uA.W = 2;
                    h2 = ca.h(ky1, z2, z, c7753uA);
                    if (h2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    C4625he1 c4625he13 = c4625he1;
                    obj = h2;
                    interfaceC3872ee1 = c4625he13;
                    C6004nA c6004nA2 = (C6004nA) obj;
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return c6004nA2;
                }
            }
            CA ca2 = a;
            c7753uA.Q = c4625he1;
            c7753uA.R = null;
            c7753uA.W = 2;
            h2 = ca2.h(ky1, z2, z, c7753uA);
            if (h2 != enumC7579tT) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee1 = c4625he1;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        c7753uA = new C7753uA(this, cs);
        Object obj2 = c7753uA.U;
        enumC7579tT = EnumC7579tT.N;
        i2 = c7753uA.W;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(KY1 ky1, boolean z, boolean z2, CS cs) {
        C8003vA c8003vA;
        int i2;
        M92 m92;
        M92 m922;
        C0204By1 c0204By1;
        CA ca;
        boolean z3;
        VA va;
        TA ta;
        CA ca2;
        boolean z4;
        UY2 c5754mA;
        String str;
        String str2;
        try {
            if (cs instanceof C8003vA) {
                c8003vA = (C8003vA) cs;
                int i3 = c8003vA.V;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c8003vA.V = i3 - Integer.MIN_VALUE;
                    C8003vA c8003vA2 = c8003vA;
                    Object obj = c8003vA2.T;
                    Object obj2 = EnumC7579tT.N;
                    i2 = c8003vA2.V;
                    C5254kA c5254kA = C5254kA.b;
                    Set set = q;
                    m92 = j;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C0204By1 d2 = d();
                        if (d2 == null) {
                            return e(c5254kA, null);
                        }
                        C5756mA1 c5756mA1 = ((C0308Cy1) d2.e.N.getValue()).a;
                        String str3 = c5756mA1 != null ? c5756mA1.a : null;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = str3;
                        C3299cM1 c3299cM1 = (C3299cM1) d2.i.N.getValue();
                        RV rv = AbstractC7349sY.a;
                        C8253wA c8253wA = new C8253wA(c3299cM1, str4, ky1, z, null);
                        c8003vA2.Q = this;
                        c8003vA2.R = d2;
                        c8003vA2.S = z2;
                        c8003vA2.V = 1;
                        Object h2 = KX2.h(rv, c8253wA, c8003vA2);
                        if (h2 == obj2) {
                            return obj2;
                        }
                        c0204By1 = d2;
                        ca = this;
                        obj = h2;
                        z3 = z2;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ta = (TA) c8003vA2.R;
                            ca2 = c8003vA2.Q;
                            LX2.c(obj);
                            m922 = m92;
                            m92 = m92;
                            AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) obj;
                            C6254oA a2 = C6254oA.a((C6254oA) m922.getValue(), false, false, null, 0, null, null, 62);
                            m922.getClass();
                            m922.j(null, a2);
                            z4 = abstractC4701hx1 instanceof C4199fx1;
                            C5254kA c5254kA2 = C5254kA.c;
                            if (!z4) {
                                c5754mA = null;
                            } else if (abstractC4701hx1 instanceof C3697dx1) {
                                c5754mA = new C5754mA(((C3697dx1) abstractC4701hx1).a);
                            } else if (TX2.b(abstractC4701hx1, C3948ex1.a)) {
                                c5754mA = c5254kA;
                            } else if (TX2.b(abstractC4701hx1, C3948ex1.b)) {
                                c5754mA = c5254kA2;
                            } else {
                                if (!(abstractC4701hx1 instanceof C4450gx1)) {
                                    throw new RuntimeException();
                                }
                                c5754mA = new C5754mA(((C4450gx1) abstractC4701hx1).a);
                            }
                            if (c5754mA != null) {
                                C6254oA a3 = C6254oA.a((C6254oA) m922.getValue(), false, false, null, -1, null, null, 35);
                                m922.getClass();
                                m922.j(null, a3);
                                ca2.getClass();
                                c(false);
                                int i4 = ta.b;
                                C0740Hc1 c0740Hc1 = ta.e;
                                if (c0740Hc1 == null || (str = c0740Hc1.b) == null) {
                                    str = "-";
                                }
                                StringBuilder h3 = AbstractC1815Rl1.h("shot sent seq=", i4, " turn=");
                                h3.append(ta.f);
                                h3.append(" by_maya=");
                                h3.append(ta.h);
                                h3.append(" end=");
                                h3.append(str);
                                m(h3.toString());
                                return new C6004nA(null, ta);
                            }
                            StringBuilder i5 = AbstractC1815Rl1.i(ta.a, "#");
                            int i6 = ta.b;
                            i5.append(i6);
                            set.remove(i5.toString());
                            ca2.getClass();
                            if (c5754mA instanceof C5504lA) {
                                str2 = AbstractC6454oy.j(((C5504lA) c5754mA).a).toLowerCase(Locale.ROOT);
                            } else if (c5754mA instanceof C5754mA) {
                                str2 = ((C5754mA) c5754mA).a;
                            } else if (c5754mA.equals(c5254kA)) {
                                str2 = "offline";
                            } else if (c5754mA.equals(c5254kA2)) {
                                str2 = "timeout";
                            } else {
                                if (!c5754mA.equals(C5254kA.a)) {
                                    throw new RuntimeException();
                                }
                                str2 = "bot";
                            }
                            StringBuilder q2 = AbstractC5894mj.q("shot refused ", i6, str2, " seq=", " by_maya=");
                            q2.append(ta.h);
                            m(q2.toString());
                            return e(c5754mA, ta);
                        }
                        z3 = c8003vA2.S;
                        c0204By1 = (C0204By1) c8003vA2.R;
                        CA ca3 = c8003vA2.Q;
                        LX2.c(obj);
                        ca = ca3;
                    }
                    va = (VA) obj;
                    if (!(va instanceof UA)) {
                        C5504lA c5504lA = new C5504lA(((UA) va).a);
                        ca.getClass();
                        return e(c5504lA, null);
                    }
                    TA ta2 = (TA) va;
                    C6254oA a4 = C6254oA.a((C6254oA) m92.getValue(), true, false, null, 0, null, null, 62);
                    m92.getClass();
                    m92.j(null, a4);
                    int i7 = ta2.b;
                    String str5 = ta2.a;
                    if (z3) {
                        set.add(str5 + "#" + i7);
                    }
                    r.put(str5 + "#" + i7, ta2);
                    String str6 = ta2.a;
                    int i8 = ta2.b;
                    String str7 = ta2.c;
                    String str8 = ta2.d;
                    boolean z5 = ta2.h;
                    C0740Hc1 c0740Hc12 = ta2.e;
                    String str9 = ta2.f;
                    c8003vA2.Q = ca;
                    c8003vA2.R = ta2;
                    c8003vA2.V = 2;
                    CA ca4 = ca;
                    m922 = m92;
                    String str10 = str9;
                    try {
                        Object J = c0204By1.J(str6, i8, str7, str8, z5, c0740Hc12, str10, c8003vA2);
                        if (J == obj2) {
                            return obj2;
                        }
                        ta = ta2;
                        ca2 = ca4;
                        obj = J;
                        m92 = str10;
                        AbstractC4701hx1 abstractC4701hx12 = (AbstractC4701hx1) obj;
                        C6254oA a22 = C6254oA.a((C6254oA) m922.getValue(), false, false, null, 0, null, null, 62);
                        m922.getClass();
                        m922.j(null, a22);
                        z4 = abstractC4701hx12 instanceof C4199fx1;
                        C5254kA c5254kA22 = C5254kA.c;
                        if (!z4) {
                        }
                        if (c5754mA != null) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        C6254oA a5 = C6254oA.a((C6254oA) m922.getValue(), false, false, null, 0, null, null, 62);
                        m922.getClass();
                        m922.j(null, a5);
                        throw th;
                    }
                }
            }
            if (i2 != 0) {
            }
            va = (VA) obj;
            if (!(va instanceof UA)) {
            }
        } catch (Throwable th2) {
            th = th2;
            m922 = m92;
        }
        c8003vA = new C8003vA(this, cs);
        C8003vA c8003vA22 = c8003vA;
        Object obj3 = c8003vA22.T;
        Object obj22 = EnumC7579tT.N;
        i2 = c8003vA22.V;
        C5254kA c5254kA3 = C5254kA.b;
        Set set2 = q;
        m92 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0060: MOVE (r1 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:96:0x0060 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0165 A[Catch: all -> 0x016f, TryCatch #4 {all -> 0x016f, blocks: (B:31:0x0146, B:33:0x0165, B:34:0x0171), top: B:30:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0171 A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #4 {all -> 0x016f, blocks: (B:31:0x0146, B:33:0x0165, B:34:0x0171), top: B:30:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f9 A[Catch: all -> 0x005f, TryCatch #3 {all -> 0x005f, blocks: (B:48:0x005a, B:49:0x00ef, B:51:0x00f9, B:52:0x0104, B:54:0x0108, B:63:0x01b0, B:65:0x0080, B:67:0x0086, B:68:0x008e, B:70:0x009c, B:73:0x00a4, B:77:0x00c1, B:78:0x00cc, B:80:0x00e1, B:85:0x00b5), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0104 A[Catch: all -> 0x005f, TryCatch #3 {all -> 0x005f, blocks: (B:48:0x005a, B:49:0x00ef, B:51:0x00f9, B:52:0x0104, B:54:0x0108, B:63:0x01b0, B:65:0x0080, B:67:0x0086, B:68:0x008e, B:70:0x009c, B:73:0x00a4, B:77:0x00c1, B:78:0x00cc, B:80:0x00e1, B:85:0x00b5), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0086 A[Catch: all -> 0x005f, TryCatch #3 {all -> 0x005f, blocks: (B:48:0x005a, B:49:0x00ef, B:51:0x00f9, B:52:0x0104, B:54:0x0108, B:63:0x01b0, B:65:0x0080, B:67:0x0086, B:68:0x008e, B:70:0x009c, B:73:0x00a4, B:77:0x00c1, B:78:0x00cc, B:80:0x00e1, B:85:0x00b5), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x008e A[Catch: all -> 0x005f, TryCatch #3 {all -> 0x005f, blocks: (B:48:0x005a, B:49:0x00ef, B:51:0x00f9, B:52:0x0104, B:54:0x0108, B:63:0x01b0, B:65:0x0080, B:67:0x0086, B:68:0x008e, B:70:0x009c, B:73:0x00a4, B:77:0x00c1, B:78:0x00cc, B:80:0x00e1, B:85:0x00b5), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r0v5, types: [ee1, he1] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [CS, xA] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [CA] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(boolean z, CS cs) {
        ?? r1;
        int i2;
        Object obj;
        boolean z2;
        InterfaceC3872ee1 interfaceC3872ee1;
        C0204By1 d2;
        Object d3;
        C6004nA e2;
        ZA za;
        InterfaceC3872ee1 interfaceC3872ee12;
        C0310Cz c0310Cz;
        boolean z3;
        InterfaceC3872ee1 interfaceC3872ee13;
        try {
            try {
                if (cs instanceof C8503xA) {
                    C8503xA c8503xA = (C8503xA) cs;
                    int i3 = c8503xA.U;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c8503xA.U = i3 - Integer.MIN_VALUE;
                        r1 = c8503xA;
                        Object obj2 = r1.S;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i2 = r1.U;
                        ?? r5 = a;
                        if (i2 != 0) {
                            LX2.c(obj2);
                            ?? r0 = d;
                            r1.R = r0;
                            z2 = z;
                            r1.Q = z2;
                            r1.U = 1;
                            if (r0.d(r1, null) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            interfaceC3872ee1 = r0;
                        } else {
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    z2 = r1.Q;
                                    interfaceC3872ee1 = r1.R;
                                    LX2.c(obj2);
                                    za = (ZA) h.getValue();
                                    if (za != null) {
                                        e2 = e(new C5504lA(1), null);
                                    } else {
                                        Integer num = za.c;
                                        if (num != null) {
                                            int intValue = num.intValue();
                                            M92 m92 = j;
                                            C6254oA a2 = C6254oA.a((C6254oA) m92.getValue(), false, true, null, 0, null, null, 61);
                                            m92.getClass();
                                            m92.j(null, a2);
                                            try {
                                                RV rv = AbstractC7349sY.a;
                                                C8753yA c8753yA = new C8753yA(za, intValue, null);
                                                r1.R = interfaceC3872ee1;
                                                r1.Q = z2;
                                                r1.U = 3;
                                                obj2 = KX2.h(rv, c8753yA, r1);
                                                if (obj2 == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                interfaceC3872ee12 = interfaceC3872ee1;
                                                c0310Cz = (C0310Cz) obj2;
                                                M92 m922 = j;
                                                C6254oA a3 = C6254oA.a((C6254oA) m922.getValue(), false, false, null, 0, null, null, 61);
                                                m922.getClass();
                                                m922.j(null, a3);
                                                if (c0310Cz != null) {
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                M92 m923 = j;
                                                C6254oA a4 = C6254oA.a((C6254oA) m923.getValue(), false, false, null, 0, null, null, 61);
                                                m923.getClass();
                                                m923.j(null, a4);
                                                throw th;
                                            }
                                        } else {
                                            e2 = e(new C5504lA(2), null);
                                        }
                                    }
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return e2;
                                }
                                if (i2 != 3) {
                                    if (i2 != 4) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    z3 = r1.Q;
                                    interfaceC3872ee13 = r1.R;
                                    LX2.c(obj2);
                                    e2 = (C6004nA) obj2;
                                    if (e2.a == null && z3) {
                                        l.d();
                                    }
                                    interfaceC3872ee1 = interfaceC3872ee13;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return e2;
                                }
                                z2 = r1.Q;
                                interfaceC3872ee12 = r1.R;
                                try {
                                    LX2.c(obj2);
                                    c0310Cz = (C0310Cz) obj2;
                                    try {
                                        M92 m9222 = j;
                                        C6254oA a32 = C6254oA.a((C6254oA) m9222.getValue(), false, false, null, 0, null, null, 61);
                                        m9222.getClass();
                                        m9222.j(null, a32);
                                        if (c0310Cz != null) {
                                            e2 = e(C5254kA.a, null);
                                            interfaceC3872ee1 = interfaceC3872ee12;
                                            ((C4625he1) interfaceC3872ee1).f(null);
                                            return e2;
                                        }
                                        KY1 ky1 = c0310Cz.a;
                                        r1.R = interfaceC3872ee12;
                                        r1.Q = z2;
                                        r1.U = 4;
                                        obj2 = r5.h(ky1, true, z2, r1);
                                        if (obj2 == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        z3 = z2;
                                        interfaceC3872ee13 = interfaceC3872ee12;
                                        e2 = (C6004nA) obj2;
                                        if (e2.a == null) {
                                            l.d();
                                        }
                                        interfaceC3872ee1 = interfaceC3872ee13;
                                        ((C4625he1) interfaceC3872ee1).f(null);
                                        return e2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r1 = interfaceC3872ee12;
                                        ((C4625he1) r1).f(null);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    M92 m9232 = j;
                                    C6254oA a42 = C6254oA.a((C6254oA) m9232.getValue(), false, false, null, 0, null, null, 61);
                                    m9232.getClass();
                                    m9232.j(null, a42);
                                    throw th;
                                }
                            }
                            z2 = r1.Q;
                            interfaceC3872ee1 = r1.R;
                            LX2.c(obj2);
                        }
                        d2 = d();
                        if (d2 != null) {
                            e2 = e(C5254kA.b, null);
                        } else {
                            C5756mA1 c5756mA1 = ((C0308Cy1) d2.e.N.getValue()).a;
                            String str = c5756mA1 != null ? c5756mA1.a : null;
                            if (str == null) {
                                str = "";
                            }
                            C3299cM1 c3299cM1 = (C3299cM1) d2.i.N.getValue();
                            int b2 = ZY2.b(c3299cM1, str);
                            if (b2 == 0) {
                                b2 = c3299cM1.d() ? 8 : 0;
                            }
                            if (b2 != 0) {
                                e2 = e(new C5504lA(b2), null);
                            } else {
                                r1.R = interfaceC3872ee1;
                                r1.Q = z2;
                                r1.U = 2;
                                long currentTimeMillis = o - System.currentTimeMillis();
                                Object obj3 = C0589Fq2.a;
                                if (currentTimeMillis > 0 && (d3 = AbstractC4040fJ2.d(currentTimeMillis + 200, r1)) == enumC7579tT) {
                                    obj3 = d3;
                                }
                                if (obj3 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                za = (ZA) h.getValue();
                                if (za != null) {
                                }
                            }
                        }
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return e2;
                    }
                }
                if (i2 != 0) {
                }
                d2 = d();
                if (d2 != null) {
                }
                ((C4625he1) interfaceC3872ee1).f(null);
                return e2;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            r1 = obj;
        }
        r1 = new C8503xA(this, cs);
        Object obj22 = r1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = r1.U;
        ?? r52 = a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [vd2, Jf0] */
    public final synchronized void k() {
        n = System.nanoTime();
        F82 f82 = m;
        if (f82 == null || !f82.c()) {
            m = KX2.d(c, null, 0, new AbstractC8122vd2(2, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(CS cs) {
        AA aa;
        int i2;
        M92 m92;
        ZA za;
        Integer num;
        ZA za2;
        C0310Cz c0310Cz;
        try {
            if (cs instanceof AA) {
                aa = (AA) cs;
                int i3 = aa.T;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    aa.T = i3 - Integer.MIN_VALUE;
                    Object obj = aa.R;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = aa.T;
                    m92 = j;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C0204By1 d2 = d();
                        if (d2 == null) {
                            return null;
                        }
                        C5756mA1 c5756mA1 = ((C0308Cy1) d2.e.N.getValue()).a;
                        String str = c5756mA1 != null ? c5756mA1.a : null;
                        if (str == null) {
                            str = "";
                        }
                        if (ZY2.b((C3299cM1) d2.i.N.getValue(), str) != 0 || (za = (ZA) h.getValue()) == null || (num = za.c) == null) {
                            return null;
                        }
                        int intValue = num.intValue();
                        if (!za.h) {
                            return null;
                        }
                        C6254oA a2 = C6254oA.a((C6254oA) m92.getValue(), false, true, null, 0, null, null, 61);
                        m92.getClass();
                        m92.j(null, a2);
                        RV rv = AbstractC7349sY.a;
                        BA ba = new BA(za, intValue, null);
                        aa.Q = za;
                        aa.T = 1;
                        Object h2 = KX2.h(rv, ba, aa);
                        if (h2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        za2 = za;
                        obj = h2;
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        za2 = aa.Q;
                        LX2.c(obj);
                    }
                    c0310Cz = (C0310Cz) obj;
                    if (c0310Cz != null) {
                        C6254oA a3 = C6254oA.a((C6254oA) m92.getValue(), false, false, c0310Cz.b, za2.g.size(), null, null, 51);
                        m92.getClass();
                        m92.j(null, a3);
                    }
                    return c0310Cz;
                }
            }
            if (i2 != 0) {
            }
            c0310Cz = (C0310Cz) obj;
            if (c0310Cz != null) {
            }
            return c0310Cz;
        } finally {
            C6254oA a4 = C6254oA.a((C6254oA) m92.getValue(), false, false, null, 0, null, null, 61);
            m92.getClass();
            m92.j(null, a4);
        }
        aa = new AA(this, cs);
        Object obj2 = aa.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = aa.T;
        m92 = j;
    }
}
