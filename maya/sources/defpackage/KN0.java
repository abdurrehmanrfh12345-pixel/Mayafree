package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class KN0 {
    public static volatile boolean d;
    public static volatile Context e;
    public static final M92 g;
    public static final ME1 h;
    public static final M92 i;
    public static final ME1 j;
    public static final MV k;
    public static F82 l;
    public static volatile long m;
    public static final Set n;
    public static C3306cO0 o;
    public static long p;
    public static int q;
    public static final List r;
    public static final KN0 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public static final C4625he1 c = SN2.a();
    public static final MF2 f = AbstractC9086zU2.b(System.nanoTime());

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, KN0] */
    static {
        M92 b2 = AbstractC8066vP2.b(null);
        g = b2;
        h = new ME1(b2);
        M92 b3 = AbstractC8066vP2.b(new C8056vN0(false, false, 0, -1, "", 0L, null, 0L));
        i = b3;
        j = new ME1(b3);
        k = new MV();
        n = Collections.synchronizedSet(new HashSet());
        r = TK.m("ludo_roll", "ludo_move", "ludo_status", "ludo_play_for_me");
    }

    public static final void a(C4950ix1 c4950ix1) {
        C5756mA1 c5756mA1;
        String str;
        String str2;
        String str3;
        String g2;
        Integer num;
        KN0 kn0 = a;
        C0204By1 d2 = d();
        if (d2 == null || (c5756mA1 = ((C0308Cy1) d2.e.N.getValue()).a) == null || (str = c5756mA1.a) == null) {
            return;
        }
        C3299cM1 c3299cM1 = c4950ix1.b;
        C5807mN0 c5807mN0 = null;
        if (c3299cM1 == null || !TX2.b(c3299cM1.b, "ludo")) {
            o = null;
            return;
        }
        C3306cO0 j2 = AbstractC5717m03.j(c3299cM1, str);
        C3306cO0 c3306cO0 = o;
        if (c3306cO0 == null || !TX2.b(c3306cO0.a, j2.a)) {
            c3306cO0 = null;
        }
        if (c3306cO0 == null) {
            k.b();
            q = 0;
            if (j2.c()) {
                c(true);
            }
        } else if (!c3306cO0.c() && j2.c()) {
            c(true);
        }
        if (c3306cO0 != null && (num = j2.s) != null && !num.equals(c3306cO0.s) && j2.c() && j2.h.c != j2.d) {
            M92 m92 = i;
            m92.j(null, C8056vN0.a((C8056vN0) m92.getValue(), false, false, 0, 0, null, ((C8056vN0) m92.getValue()).f + 1, null, 0L, 223));
        }
        PX2 px2 = c4950ix1.a;
        String str4 = "";
        if (px2 instanceof SL1) {
            SL1 sl1 = (SL1) px2;
            boolean remove = n.remove(AbstractC4244g8.k(c3299cM1.a, sl1.a.a, "#"));
            XN0 xn0 = (XN0) SK.T(j2.i);
            if (xn0 != null) {
                if (xn0.b != sl1.a.a) {
                    xn0 = null;
                }
                if (xn0 != null) {
                    c5807mN0 = xn0.a;
                }
            }
            if (c5807mN0 != null) {
                if (c5807mN0.a != j2.d) {
                    try {
                        C5520lE c5520lE = C5520lE.a;
                        InterfaceC0439Ef0 interfaceC0439Ef0 = C5520lE.y;
                        if (interfaceC0439Ef0 != null) {
                            interfaceC0439Ef0.a();
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (c5807mN0.a == j2.d) {
                    q = c5807mN0.b.c ? q + 1 : 0;
                }
                if (!remove) {
                    String f2 = AbstractC6717q03.f(c5807mN0, j2.h, j2.d(), j2.d, q);
                    if (f2 != null) {
                        if (sl1.a.e && c5807mN0.a == j2.d) {
                            str4 = "(Ye chaal tumne Boss ki jagah chali.) ";
                        }
                        kn0.o(str4.concat(f2), j2.h.e());
                    }
                }
            }
            if (j2.c()) {
                c(false);
            }
        } else {
            if (px2 instanceof XL1 ? true : px2 instanceof TL1) {
                if (c3306cO0 != null && c3306cO0.c() && !j2.c() && j2.l != null) {
                    OL1 ol1 = (OL1) SK.T(c3299cM1.g);
                    if (!((ol1 != null ? ol1.f : null) != null)) {
                        RL1 rl1 = j2.f;
                        String str5 = rl1 != null ? rl1.b : null;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String e2 = AbstractC6717q03.e(str5);
                        C3056bO0 c3056bO0 = j2.l;
                        int i2 = c3056bO0 != null ? c3056bO0.a : 0;
                        int i3 = i2 == 0 ? -1 : AbstractC8306wN0.a[AbstractC8195vw.C(i2)];
                        if (i3 == 1) {
                            str2 = "Game khatam: Boss jeet gaye (";
                            str3 = " ne chhod di ya resign kiya). Badhai do.";
                        } else if (i3 == 2) {
                            str2 = "Game khatam: Boss ne chhod di, ";
                            str3 = " jeete. Halke se hausla do.";
                        } else if (i3 != 3) {
                            g2 = "Game khatam.";
                            kn0.o(g2, true);
                        } else {
                            e2 = c3056bO0 != null ? c3056bO0.b : null;
                            if (e2 == null) {
                                e2 = "";
                            }
                            str2 = "Game beech me ruk gayi (";
                            str3 = "), koi jeeta nahi.";
                        }
                        g2 = AbstractC1815Rl1.g(str2, e2, str3);
                        kn0.o(g2, true);
                    }
                }
                if ((c4950ix1.a instanceof TL1) && c3306cO0 != null && j2.c() && !j2.b()) {
                    Iterator it = SK.j0(AbstractC7835uU1.d(AbstractC7835uU1.e(j2.u, c3306cO0.u), Integer.valueOf(j2.d))).iterator();
                    while (it.hasNext()) {
                        RL1 rl12 = (RL1) SK.N(((Number) it.next()).intValue(), j2.g);
                        String str6 = rl12 != null ? rl12.b : null;
                        if (str6 == null) {
                            str6 = "";
                        }
                        kn0.o(FZ2.d(str6).concat(" game chhod ke chala gaya: ab uski baari nahi aayegi, uski gotiyan board pe waise hi rahengi, baaki khiladi khelte rahenge."), false);
                    }
                }
            }
        }
        o = j2;
    }

    public static boolean b() {
        C3306cO0 c3306cO0 = (C3306cO0) g.getValue();
        return (c3306cO0 == null || !c3306cO0.c() || c3306cO0.b()) ? false : true;
    }

    public static void c(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (z || currentTimeMillis - p >= 60000) {
            p = currentTimeMillis;
            try {
                C0261Cm2 c0261Cm2 = C0261Cm2.a;
                C0261Cm2.a(r);
            } catch (Throwable unused) {
            }
        }
    }

    public static C0204By1 d() {
        Context context = e;
        if (context != null) {
            return C0204By1.Y.n(context);
        }
        return null;
    }

    public static C6807qN0 e(AbstractC4716i03 abstractC4716i03) {
        M92 m92 = i;
        C8056vN0 a2 = C8056vN0.a((C8056vN0) m92.getValue(), false, false, 0, 0, null, 0L, abstractC4716i03, System.currentTimeMillis(), 63);
        m92.getClass();
        m92.j(null, a2);
        return new C6807qN0(abstractC4716i03, 0, (List) null, 14);
    }

    public static int i() {
        C8056vN0 c8056vN0 = (C8056vN0) i.getValue();
        C3306cO0 c3306cO0 = (C3306cO0) g.getValue();
        if (c3306cO0 == null) {
            return 0;
        }
        if (c8056vN0.c != 0 && TX2.b(c8056vN0.e, c3306cO0.a)) {
            if (c8056vN0.d == c3306cO0.t + 1) {
                return c8056vN0.c;
            }
        }
        return c3306cO0.x;
    }

    public static Object l(String str, CS cs) {
        C0204By1 d2 = d();
        if (d2 == null) {
            return C3948ex1.a;
        }
        C3299cM1 c3299cM1 = (C3299cM1) d2.i.N.getValue();
        return c3299cM1 == null ? new C3697dx1("room_closed") : d2.K(str, c3299cM1.a, cs);
    }

    public static void p(String str) {
        try {
            File file = W5.a;
            W5.c("PLAY ludo " + str);
        } catch (Throwable unused) {
        }
    }

    public final void f(Context context) {
        if (d) {
            return;
        }
        synchronized (this) {
            if (d) {
                return;
            }
            d = true;
            e = context.getApplicationContext();
            C3204bz1.a.a("ludo", C3249cA.d);
            C0204By1 n2 = C0204By1.Y.n(context.getApplicationContext());
            AS as = b;
            KX2.d(as, null, 0, new C9056zN0(n2, null), 3);
            KX2.d(as, null, 0, new AN0(n2, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0065 A[Catch: all -> 0x0072, TryCatch #1 {all -> 0x0072, blocks: (B:26:0x005d, B:28:0x0065, B:29:0x0074), top: B:25:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #1 {all -> 0x0072, blocks: (B:26:0x005d, B:28:0x0065, B:29:0x0074), top: B:25:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(int i2, CS cs) {
        BN0 bn0;
        int i3;
        InterfaceC3872ee1 interfaceC3872ee1;
        boolean z;
        InterfaceC3872ee1 interfaceC3872ee12;
        int i4;
        int i5;
        C6807qN0 e2;
        try {
            if (cs instanceof BN0) {
                bn0 = (BN0) cs;
                int i6 = bn0.V;
                if ((i6 & Integer.MIN_VALUE) != 0) {
                    bn0.V = i6 - Integer.MIN_VALUE;
                    Object obj = bn0.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i3 = bn0.V;
                    if (i3 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he1 = c;
                        bn0.S = c4625he1;
                        bn0.Q = i2;
                        bn0.R = false;
                        bn0.V = 1;
                        if (c4625he1.d(bn0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee1 = c4625he1;
                        z = false;
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i5 = bn0.Q;
                            interfaceC3872ee12 = bn0.S;
                            try {
                                LX2.c(obj);
                                e2 = C6807qN0.a((C6807qN0) obj, i5, null, 13);
                                interfaceC3872ee1 = interfaceC3872ee12;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return e2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                throw th;
                            }
                        }
                        boolean z2 = bn0.R;
                        int i7 = bn0.Q;
                        interfaceC3872ee1 = bn0.S;
                        LX2.c(obj);
                        z = z2;
                        i2 = i7;
                    }
                    KN0 kn0 = a;
                    i4 = i();
                    if (i4 != 0) {
                        e2 = e(new C6307oN0(5));
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return e2;
                    }
                    C5307kN0 c5307kN0 = new C5307kN0(i4, i2, false);
                    bn0.S = interfaceC3872ee1;
                    bn0.Q = i4;
                    bn0.V = 2;
                    obj = kn0.m(c5307kN0, false, z, bn0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee12 = interfaceC3872ee1;
                    i5 = i4;
                    e2 = C6807qN0.a((C6807qN0) obj, i5, null, 13);
                    interfaceC3872ee1 = interfaceC3872ee12;
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return e2;
                }
            }
            KN0 kn02 = a;
            i4 = i();
            if (i4 != 0) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee12 = interfaceC3872ee1;
            ((C4625he1) interfaceC3872ee12).f(null);
            throw th;
        }
        bn0 = new BN0(this, cs);
        Object obj2 = bn0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = bn0.V;
        if (i3 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0101 A[Catch: all -> 0x0051, TryCatch #1 {all -> 0x0051, blocks: (B:27:0x004c, B:28:0x00d9, B:30:0x00df, B:33:0x00e9, B:34:0x00f5, B:36:0x0101, B:38:0x010b, B:40:0x0113, B:41:0x011e), top: B:26:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010b A[Catch: all -> 0x0051, TryCatch #1 {all -> 0x0051, blocks: (B:27:0x004c, B:28:0x00d9, B:30:0x00df, B:33:0x00e9, B:34:0x00f5, B:36:0x0101, B:38:0x010b, B:40:0x0113, B:41:0x011e), top: B:26:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0076 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:50:0x0070, B:52:0x0076, B:53:0x0083, B:55:0x0091, B:58:0x0099, B:62:0x00b6, B:63:0x00c1, B:65:0x00c7, B:70:0x00aa), top: B:49:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0083 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:50:0x0070, B:52:0x0076, B:53:0x0083, B:55:0x0091, B:58:0x0099, B:62:0x00b6, B:63:0x00c1, B:65:0x00c7, B:70:0x00aa), top: B:49:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r0v10, types: [ee1] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v11, types: [ee1] */
    /* JADX WARN: Type inference failed for: r6v7, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boolean z, CS cs) {
        CN0 cn0;
        int i2;
        C4625he1 c4625he1;
        ?? r0;
        C0204By1 d2;
        C4625he1 c4625he12;
        boolean z2;
        int i3;
        C4625he1 c4625he13;
        C6807qN0 e2;
        C4625he1 c4625he14;
        C3299cM1 c3299cM1;
        C2805aO0 c2805aO0;
        C6807qN0 c6807qN0;
        try {
            if (cs instanceof CN0) {
                cn0 = (CN0) cs;
                int i4 = cn0.W;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    cn0.W = i4 - Integer.MIN_VALUE;
                    Object obj = cn0.U;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = cn0.W;
                    KN0 kn0 = a;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c4625he1 = c;
                        cn0.R = c4625he1;
                        cn0.Q = z;
                        cn0.W = 1;
                        if (c4625he1.d(cn0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                i3 = cn0.T;
                                c2805aO0 = (C2805aO0) cn0.S;
                                r0 = cn0.R;
                                try {
                                    LX2.c(obj);
                                    r0 = r0;
                                    e2 = C6807qN0.a((C6807qN0) obj, i3, c2805aO0.a.h(i3), 9);
                                    c4625he1 = r0;
                                    c4625he1.f(null);
                                    return e2;
                                } catch (Throwable th) {
                                    th = th;
                                    ((C4625he1) r0).f(null);
                                    throw th;
                                }
                            }
                            z = cn0.Q;
                            d2 = (C0204By1) cn0.S;
                            ?? r6 = cn0.R;
                            try {
                                LX2.c(obj);
                                c4625he13 = r6;
                                c6807qN0 = (C6807qN0) obj;
                                if (c6807qN0.a == null && !(!c6807qN0.d.isEmpty())) {
                                    int i5 = c6807qN0.b;
                                    z2 = z;
                                    i3 = i5;
                                    c4625he12 = c4625he13;
                                    c3299cM1 = (C3299cM1) d2.i.N.getValue();
                                    if (c3299cM1 == null) {
                                        e2 = e(new C6307oN0(1));
                                        c4625he14 = c4625he12;
                                    } else {
                                        C2805aO0 f2 = AbstractC5467l03.f(c3299cM1);
                                        if (f2.b) {
                                            C5307kN0 a2 = AbstractC4214g03.a(f2.a, i3, f);
                                            cn0.R = c4625he12;
                                            cn0.S = f2;
                                            cn0.T = i3;
                                            cn0.W = 3;
                                            obj = kn0.m(a2, true, z2, cn0);
                                            if (obj == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            c2805aO0 = f2;
                                            r0 = c4625he12;
                                            e2 = C6807qN0.a((C6807qN0) obj, i3, c2805aO0.a.h(i3), 9);
                                            c4625he1 = r0;
                                            c4625he1.f(null);
                                            return e2;
                                        }
                                        e2 = e(new C6307oN0(7));
                                        c4625he14 = c4625he12;
                                    }
                                    c4625he1 = c4625he14;
                                    c4625he1.f(null);
                                    return e2;
                                }
                                e2 = c6807qN0;
                                c4625he14 = c4625he13;
                                c4625he1 = c4625he14;
                                c4625he1.f(null);
                                return e2;
                            } catch (Throwable th2) {
                                th = th2;
                                r0 = r6;
                                ((C4625he1) r0).f(null);
                                throw th;
                            }
                        }
                        z = cn0.Q;
                        ?? r2 = cn0.R;
                        LX2.c(obj);
                        c4625he1 = r2;
                    }
                    d2 = d();
                    if (d2 != null) {
                        e2 = e(C6057nN0.b);
                    } else {
                        C5756mA1 c5756mA1 = ((C0308Cy1) d2.e.N.getValue()).a;
                        String str = c5756mA1 != null ? c5756mA1.a : null;
                        if (str == null) {
                            str = "";
                        }
                        C3299cM1 c3299cM12 = (C3299cM1) d2.i.N.getValue();
                        int d3 = AbstractC5467l03.d(c3299cM12, str);
                        if (d3 == 0) {
                            d3 = c3299cM12.d() ? 8 : 0;
                        }
                        if (d3 != 0) {
                            e2 = e(new C6307oN0(d3));
                        } else {
                            int i6 = i();
                            if (i6 == 0) {
                                cn0.R = c4625he1;
                                cn0.S = d2;
                                cn0.Q = z;
                                cn0.W = 2;
                                Object k2 = kn0.k(z, true, cn0);
                                if (k2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c4625he13 = c4625he1;
                                obj = k2;
                                c6807qN0 = (C6807qN0) obj;
                                if (c6807qN0.a == null) {
                                    int i52 = c6807qN0.b;
                                    z2 = z;
                                    i3 = i52;
                                    c4625he12 = c4625he13;
                                    c3299cM1 = (C3299cM1) d2.i.N.getValue();
                                    if (c3299cM1 == null) {
                                    }
                                    c4625he1 = c4625he14;
                                }
                                e2 = c6807qN0;
                                c4625he14 = c4625he13;
                                c4625he1 = c4625he14;
                            } else {
                                c4625he12 = c4625he1;
                                z2 = z;
                                i3 = i6;
                                c3299cM1 = (C3299cM1) d2.i.N.getValue();
                                if (c3299cM1 == null) {
                                }
                                c4625he1 = c4625he14;
                            }
                        }
                    }
                    c4625he1.f(null);
                    return e2;
                }
            }
            d2 = d();
            if (d2 != null) {
            }
            c4625he1.f(null);
            return e2;
        } catch (Throwable th3) {
            th = th3;
            r0 = c4625he1;
            ((C4625he1) r0).f(null);
            throw th;
        }
        cn0 = new CN0(this, cs);
        Object obj2 = cn0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = cn0.W;
        KN0 kn02 = a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r2v3, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(boolean z, CS cs) {
        DN0 dn0;
        EnumC7579tT enumC7579tT;
        int i2;
        C4625he1 c4625he1;
        Throwable th;
        InterfaceC3872ee1 interfaceC3872ee1;
        Object k2;
        try {
            if (cs instanceof DN0) {
                dn0 = (DN0) cs;
                int i3 = dn0.U;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    dn0.U = i3 - Integer.MIN_VALUE;
                    Object obj = dn0.S;
                    enumC7579tT = EnumC7579tT.N;
                    i2 = dn0.U;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c4625he1 = c;
                        dn0.R = c4625he1;
                        dn0.Q = z;
                        dn0.U = 1;
                        if (c4625he1.d(dn0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = dn0.R;
                            try {
                                LX2.c(obj);
                                C6807qN0 c6807qN0 = (C6807qN0) obj;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return c6807qN0;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        z = dn0.Q;
                        ?? r2 = dn0.R;
                        LX2.c(obj);
                        c4625he1 = r2;
                    }
                    KN0 kn0 = a;
                    dn0.R = c4625he1;
                    dn0.U = 2;
                    k2 = kn0.k(z, false, dn0);
                    if (k2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    C4625he1 c4625he12 = c4625he1;
                    obj = k2;
                    interfaceC3872ee1 = c4625he12;
                    C6807qN0 c6807qN02 = (C6807qN0) obj;
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return c6807qN02;
                }
            }
            KN0 kn02 = a;
            dn0.R = c4625he1;
            dn0.U = 2;
            k2 = kn02.k(z, false, dn0);
            if (k2 != enumC7579tT) {
            }
        } catch (Throwable th3) {
            C4625he1 c4625he13 = c4625he1;
            th = th3;
            interfaceC3872ee1 = c4625he13;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        dn0 = new DN0(this, cs);
        Object obj2 = dn0.S;
        enumC7579tT = EnumC7579tT.N;
        i2 = dn0.U;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x01fd, code lost:
    
        if (r3 != null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0200, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x025b, code lost:
    
        if (r3 != null) goto L107;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0333 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(boolean z, boolean z2, CS cs) {
        EN0 en0;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i2;
        M92 m92;
        C0204By1 d2;
        String str;
        C2805aO0 f2;
        C3299cM1 c3299cM1;
        KN0 kn0;
        List list;
        int i3;
        AbstractC4701hx1 abstractC4701hx1;
        int intValue;
        C2805aO0 c2805aO0;
        KN0 kn02;
        boolean z3;
        int i4;
        Integer num;
        List h2;
        boolean z4;
        List list2;
        boolean z5 = z;
        boolean z6 = z2;
        try {
            if (cs instanceof EN0) {
                en0 = (EN0) cs;
                int i5 = en0.a0;
                if ((i5 & Integer.MIN_VALUE) != 0) {
                    en0.a0 = i5 - Integer.MIN_VALUE;
                    obj = en0.Y;
                    enumC7579tT = EnumC7579tT.N;
                    i2 = en0.a0;
                    C6057nN0 c6057nN0 = C6057nN0.b;
                    m92 = i;
                    if (i2 != 0) {
                        LX2.c(obj);
                        d2 = d();
                        if (d2 == null) {
                            return e(c6057nN0);
                        }
                        C5756mA1 c5756mA1 = ((C0308Cy1) d2.e.N.getValue()).a;
                        String str2 = c5756mA1 != null ? c5756mA1.a : null;
                        if (str2 == null) {
                            str2 = "";
                        }
                        str = str2;
                        C3299cM1 c3299cM12 = (C3299cM1) d2.i.N.getValue();
                        int d3 = AbstractC5467l03.d(c3299cM12, str);
                        if (d3 != 0) {
                            return e(new C6307oN0(d3));
                        }
                        f2 = AbstractC5467l03.f(c3299cM12);
                        if (!f2.b) {
                            return e(new C6307oN0(7));
                        }
                        int i6 = i();
                        if (i6 != 0) {
                            List h3 = f2.a.h(i6);
                            if (h3.size() > 1) {
                                return new C6807qN0((AbstractC4716i03) null, i6, h3, 8);
                            }
                            C5307kN0 c5307kN0 = h3.isEmpty() ? new C5307kN0(i6, -1, true) : new C5307kN0(i6, ((Number) h3.get(0)).intValue(), false);
                            en0.R = h3;
                            en0.Q = i6;
                            en0.a0 = 1;
                            Object m2 = m(c5307kN0, z6, z5, en0);
                            if (m2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            list = h3;
                            obj = m2;
                            i3 = i6;
                            return C6807qN0.a((C6807qN0) obj, i3, list, 9);
                        }
                        C8056vN0 a2 = C8056vN0.a((C8056vN0) m92.getValue(), true, false, 0, 0, null, 0L, null, 0L, 254);
                        m92.getClass();
                        m92.j(null, a2);
                        String str3 = c3299cM12.a;
                        en0.R = this;
                        en0.S = d2;
                        en0.T = str;
                        en0.U = c3299cM12;
                        en0.V = f2;
                        en0.W = z5;
                        en0.X = z6;
                        en0.a0 = 2;
                        Object E = d2.E(str3, en0);
                        if (E == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3299cM1 = c3299cM12;
                        obj = E;
                        kn0 = this;
                        abstractC4701hx1 = (AbstractC4701hx1) obj;
                        C8056vN0 a3 = C8056vN0.a((C8056vN0) m92.getValue(), false, false, 0, 0, null, 0L, null, 0L, 254);
                        m92.getClass();
                        m92.j(null, a3);
                        String j2 = c3299cM1.j(str);
                        if (abstractC4701hx1 instanceof C4199fx1) {
                        }
                        return C6807qN0.a((C6807qN0) obj, i4, list2, 9);
                    }
                    if (i2 == 1) {
                        i3 = en0.Q;
                        list = (List) en0.R;
                        LX2.c(obj);
                        return C6807qN0.a((C6807qN0) obj, i3, list, 9);
                    }
                    if (i2 == 2) {
                        boolean z7 = en0.X;
                        boolean z8 = en0.W;
                        f2 = en0.V;
                        c3299cM1 = en0.U;
                        str = en0.T;
                        d2 = (C0204By1) en0.S;
                        kn0 = (KN0) en0.R;
                        LX2.c(obj);
                        z6 = z7;
                        z5 = z8;
                        abstractC4701hx1 = (AbstractC4701hx1) obj;
                        C8056vN0 a32 = C8056vN0.a((C8056vN0) m92.getValue(), false, false, 0, 0, null, 0L, null, 0L, 254);
                        m92.getClass();
                        m92.j(null, a32);
                        String j22 = c3299cM1.j(str);
                        if (abstractC4701hx1 instanceof C4199fx1) {
                            if (!(abstractC4701hx1 instanceof C3697dx1)) {
                                if (TX2.b(abstractC4701hx1, C3948ex1.a)) {
                                    kn0.getClass();
                                    return e(c6057nN0);
                                }
                                if (TX2.b(abstractC4701hx1, C3948ex1.b)) {
                                    C6057nN0 c6057nN02 = C6057nN0.c;
                                    kn0.getClass();
                                    return e(c6057nN02);
                                }
                                if (!(abstractC4701hx1 instanceof C4450gx1)) {
                                    throw new RuntimeException();
                                }
                                C6557pN0 c6557pN0 = new C6557pN0(((C4450gx1) abstractC4701hx1).a);
                                kn0.getClass();
                                return e(c6557pN0);
                            }
                            C3697dx1 c3697dx1 = (C3697dx1) abstractC4701hx1;
                            if (!TX2.b(c3697dx1.a, "already")) {
                                C6557pN0 c6557pN02 = new C6557pN0(c3697dx1.a);
                                kn0.getClass();
                                return e(c6557pN02);
                            }
                            JSONObject jSONObject = c3697dx1.d;
                            if (jSONObject != null) {
                                Integer num2 = new Integer(jSONObject.optInt("value", 0));
                                int intValue2 = num2.intValue();
                                if (1 > intValue2 || intValue2 >= 7) {
                                    num2 = null;
                                }
                                if (num2 != null) {
                                    intValue = num2.intValue();
                                    if (1 <= intValue) {
                                    }
                                    C6057nN0 c6057nN03 = C6057nN0.a;
                                    kn0.getClass();
                                    return e(c6057nN03);
                                }
                            }
                            C3299cM1 c3299cM13 = (C3299cM1) d2.i.N.getValue();
                            Integer i7 = c3299cM13 != null ? c3299cM13.i(j22) : null;
                            if (i7 == null) {
                                C3299cM1 c3299cM14 = (C3299cM1) d2.i.N.getValue();
                                i7 = c3299cM14 != null ? c3299cM14.m : null;
                            }
                            intValue = i7.intValue();
                            if (1 <= intValue) {
                            }
                            C6057nN0 c6057nN032 = C6057nN0.a;
                            kn0.getClass();
                            return e(c6057nN032);
                        }
                        Integer num3 = new Integer(((C4199fx1) abstractC4701hx1).a.optInt("value", 0));
                        int intValue3 = num3.intValue();
                        if (1 > intValue3 || intValue3 >= 7) {
                            num3 = null;
                        }
                        if (num3 != null) {
                            intValue = num3.intValue();
                        } else {
                            C3299cM1 c3299cM15 = (C3299cM1) d2.i.N.getValue();
                            if (c3299cM15 == null || (num = c3299cM15.i(j22)) == null) {
                                C3299cM1 c3299cM16 = (C3299cM1) d2.i.N.getValue();
                                num = c3299cM16 != null ? c3299cM16.m : null;
                            }
                            intValue = num.intValue();
                        }
                        if (1 <= intValue || intValue >= 7) {
                            C6057nN0 c6057nN0322 = C6057nN0.a;
                            kn0.getClass();
                            return e(c6057nN0322);
                        }
                        C8056vN0 c8056vN0 = (C8056vN0) m92.getValue();
                        int i8 = c3299cM1.f + 1;
                        C8056vN0 a4 = C8056vN0.a(c8056vN0, false, false, intValue, i8, c3299cM1.a, ((C8056vN0) m92.getValue()).f + 1, null, 0L, 131);
                        m92.getClass();
                        m92.j(null, a4);
                        kn0.getClass();
                        p("rolled " + intValue + " seq=" + i8);
                        en0.R = kn0;
                        en0.S = f2;
                        en0.T = null;
                        en0.U = null;
                        en0.V = null;
                        en0.W = z5;
                        en0.X = z6;
                        en0.Q = intValue;
                        en0.a0 = 3;
                        if (AbstractC4040fJ2.d(850L, en0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c2805aO0 = f2;
                        kn02 = kn0;
                        z3 = z5;
                        i4 = intValue;
                        h2 = c2805aO0.a.h(i4);
                        if (h2.size() <= 1) {
                        }
                        return C6807qN0.a((C6807qN0) obj, i4, list2, 9);
                    }
                    if (i2 == 3) {
                        i4 = en0.Q;
                        z6 = en0.X;
                        z3 = en0.W;
                        c2805aO0 = (C2805aO0) en0.S;
                        KN0 kn03 = (KN0) en0.R;
                        LX2.c(obj);
                        kn02 = kn03;
                        h2 = c2805aO0.a.h(i4);
                        if (h2.size() <= 1) {
                            return new C6807qN0((AbstractC4716i03) null, i4, h2, 8);
                        }
                        en0.R = kn02;
                        en0.S = h2;
                        en0.W = z3;
                        en0.X = z6;
                        en0.Q = i4;
                        en0.a0 = 4;
                        if (AbstractC4040fJ2.d(500L, en0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z4 = z6;
                        list2 = h2;
                    } else {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i4 = en0.Q;
                            list2 = (List) en0.R;
                            LX2.c(obj);
                            return C6807qN0.a((C6807qN0) obj, i4, list2, 9);
                        }
                        i4 = en0.Q;
                        boolean z9 = en0.X;
                        z3 = en0.W;
                        List list3 = (List) en0.S;
                        kn02 = (KN0) en0.R;
                        LX2.c(obj);
                        z4 = z9;
                        list2 = list3;
                    }
                    C5307kN0 c5307kN02 = !list2.isEmpty() ? new C5307kN0(i4, -1, true) : new C5307kN0(i4, ((Number) list2.get(0)).intValue(), false);
                    en0.R = list2;
                    en0.S = null;
                    en0.Q = i4;
                    en0.a0 = 5;
                    obj = kn02.m(c5307kN02, z4, z3, en0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return C6807qN0.a((C6807qN0) obj, i4, list2, 9);
                }
            }
            if (i2 != 0) {
            }
            if (!list2.isEmpty()) {
            }
            en0.R = list2;
            en0.S = null;
            en0.Q = i4;
            en0.a0 = 5;
            obj = kn02.m(c5307kN02, z4, z3, en0);
            if (obj == enumC7579tT) {
            }
            return C6807qN0.a((C6807qN0) obj, i4, list2, 9);
        } catch (Throwable th) {
            C8056vN0 a5 = C8056vN0.a((C8056vN0) m92.getValue(), false, false, 0, 0, null, 0L, null, 0L, 254);
            m92.getClass();
            m92.j(null, a5);
            throw th;
        }
        en0 = new EN0(this, cs);
        obj = en0.Y;
        enumC7579tT = EnumC7579tT.N;
        i2 = en0.a0;
        C6057nN0 c6057nN04 = C6057nN0.b;
        m92 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01c9 A[Catch: all -> 0x0269, TryCatch #0 {all -> 0x0269, blocks: (B:17:0x02c8, B:89:0x0217, B:91:0x0229, B:93:0x0232, B:95:0x0251, B:96:0x026e, B:104:0x01c0, B:106:0x01c9, B:108:0x01d6, B:110:0x01e0, B:113:0x01f1, B:137:0x01ab), top: B:136:0x01ab }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0229 A[Catch: all -> 0x0269, TryCatch #0 {all -> 0x0269, blocks: (B:17:0x02c8, B:89:0x0217, B:91:0x0229, B:93:0x0232, B:95:0x0251, B:96:0x026e, B:104:0x01c0, B:106:0x01c9, B:108:0x01d6, B:110:0x01e0, B:113:0x01f1, B:137:0x01ab), top: B:136:0x01ab }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(C5307kN0 c5307kN0, boolean z, boolean z2, CS cs) {
        FN0 fn0;
        int i2;
        M92 m92;
        M92 m922;
        String str;
        String str2;
        CS cs2;
        M92 m923;
        String str3;
        Set set;
        C6057nN0 c6057nN0;
        EnumC7579tT enumC7579tT;
        C0204By1 c0204By1;
        Object obj;
        YN0 yn0;
        String str4;
        C3299cM1 c3299cM1;
        KN0 kn0;
        boolean z3;
        boolean z4;
        C5307kN0 c5307kN02;
        AbstractC4701hx1 abstractC4701hx1;
        String str5;
        String str6;
        Set set2;
        C5307kN0 c5307kN03;
        KN0 kn02;
        C0204By1 c0204By12;
        String str7;
        YN0 yn02;
        AbstractC5216k03 e2;
        String str8;
        KN0 kn03;
        Object J;
        C5307kN0 c5307kN04;
        boolean z5;
        YN0 yn03;
        boolean z6;
        AbstractC4716i03 c6557pN0;
        String str9;
        String str10;
        String str11;
        try {
            if (cs instanceof FN0) {
                fn0 = (FN0) cs;
                int i3 = fn0.a0;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    fn0.a0 = i3 - Integer.MIN_VALUE;
                    Object obj2 = fn0.Y;
                    EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                    i2 = fn0.a0;
                    C6057nN0 c6057nN02 = C6057nN0.b;
                    Set set3 = n;
                    m92 = i;
                    if (i2 != 0) {
                        LX2.c(obj2);
                        C0204By1 d2 = d();
                        if (d2 == null) {
                            return e(c6057nN02);
                        }
                        C5756mA1 c5756mA1 = ((C0308Cy1) d2.e.N.getValue()).a;
                        String str12 = c5756mA1 != null ? c5756mA1.a : null;
                        if (str12 == null) {
                            str12 = "";
                        }
                        C3299cM1 c3299cM12 = (C3299cM1) d2.i.N.getValue();
                        AbstractC5216k03 e3 = AbstractC5467l03.e(c3299cM12, str12, c5307kN0, z);
                        if (e3 instanceof ZN0) {
                            return e(new C6307oN0(((ZN0) e3).a));
                        }
                        YN0 yn04 = (YN0) e3;
                        C8056vN0 a2 = C8056vN0.a((C8056vN0) m92.getValue(), false, true, 0, 0, null, 0L, null, 0L, 253);
                        m92.getClass();
                        m92.j(null, a2);
                        if (z2) {
                            set3.add(yn04.a + "#" + yn04.b);
                        }
                        String str13 = yn04.a;
                        int i4 = yn04.b;
                        String str14 = yn04.c;
                        String str15 = yn04.d;
                        str = "resend after turn_left seq=";
                        boolean z7 = yn04.h;
                        C0740Hc1 c0740Hc1 = yn04.e;
                        String str16 = yn04.f;
                        fn0.Q = this;
                        fn0.R = c5307kN0;
                        fn0.S = d2;
                        fn0.T = str12;
                        fn0.U = c3299cM12;
                        fn0.V = yn04;
                        fn0.W = z;
                        fn0.X = z2;
                        fn0.a0 = 1;
                        String str17 = str12;
                        str2 = "#";
                        cs2 = null;
                        m923 = m92;
                        str3 = " turn=";
                        set = set3;
                        c6057nN0 = c6057nN02;
                        enumC7579tT = enumC7579tT2;
                        try {
                            Object J2 = d2.J(str13, i4, str14, str15, z7, c0740Hc1, str16, fn0);
                            if (J2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c0204By1 = d2;
                            obj = J2;
                            yn0 = yn04;
                            str4 = str17;
                            c3299cM1 = c3299cM12;
                            kn0 = this;
                            z3 = z2;
                            z4 = z;
                            c5307kN02 = c5307kN0;
                        } catch (Throwable th) {
                            th = th;
                            m922 = m923;
                            C8056vN0 a3 = C8056vN0.a((C8056vN0) m922.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
                            m922.getClass();
                            m922.j(null, a3);
                            throw th;
                        }
                    } else if (i2 == 1) {
                        boolean z8 = fn0.X;
                        z4 = fn0.W;
                        YN0 yn05 = (YN0) fn0.V;
                        c3299cM1 = (C3299cM1) fn0.U;
                        str4 = fn0.T;
                        C0204By1 c0204By13 = (C0204By1) fn0.S;
                        C5307kN0 c5307kN05 = fn0.R;
                        KN0 kn04 = fn0.Q;
                        LX2.c(obj2);
                        str = "resend after turn_left seq=";
                        m923 = m92;
                        set = set3;
                        str3 = " turn=";
                        c6057nN0 = c6057nN02;
                        enumC7579tT = enumC7579tT2;
                        cs2 = null;
                        obj = obj2;
                        yn0 = yn05;
                        kn0 = kn04;
                        z3 = z8;
                        str2 = "#";
                        c0204By1 = c0204By13;
                        c5307kN02 = c5307kN05;
                    } else {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z5 = fn0.X;
                            boolean z9 = fn0.W;
                            YN0 yn06 = (YN0) fn0.S;
                            c5307kN04 = fn0.R;
                            KN0 kn05 = fn0.Q;
                            LX2.c(obj2);
                            kn03 = kn05;
                            str5 = "#";
                            m923 = m92;
                            set2 = set3;
                            c6057nN0 = c6057nN02;
                            J = obj2;
                            yn03 = yn06;
                            z4 = z9;
                            str8 = " turn=";
                            abstractC4701hx1 = (AbstractC4701hx1) J;
                            yn0 = yn03;
                            kn0 = kn03;
                            z3 = z5;
                            str6 = str8;
                            c5307kN02 = c5307kN04;
                            C8056vN0 a4 = C8056vN0.a((C8056vN0) m923.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
                            m923.getClass();
                            M92 m924 = m923;
                            m924.j(null, a4);
                            z6 = abstractC4701hx1 instanceof C4199fx1;
                            C6057nN0 c6057nN03 = C6057nN0.c;
                            if (!z6) {
                                c6557pN0 = null;
                            } else if (abstractC4701hx1 instanceof C3697dx1) {
                                c6557pN0 = new C6557pN0(((C3697dx1) abstractC4701hx1).a);
                            } else if (TX2.b(abstractC4701hx1, C3948ex1.a)) {
                                c6557pN0 = c6057nN0;
                            } else if (TX2.b(abstractC4701hx1, C3948ex1.b)) {
                                c6557pN0 = c6057nN03;
                            } else {
                                if (!(abstractC4701hx1 instanceof C4450gx1)) {
                                    throw new RuntimeException();
                                }
                                c6557pN0 = new C6557pN0(((C4450gx1) abstractC4701hx1).a);
                            }
                            if (c6557pN0 != null) {
                                C8056vN0 a5 = C8056vN0.a((C8056vN0) m924.getValue(), false, false, 0, -1, null, 0L, null, 0L, 179);
                                m924.getClass();
                                m924.j(null, a5);
                                if (z3) {
                                    k.b();
                                }
                                kn0.getClass();
                                c(false);
                                int i5 = yn0.b;
                                C0740Hc1 c0740Hc12 = yn0.e;
                                if (c0740Hc12 == null || (str9 = c0740Hc12.b) == null) {
                                    str9 = "-";
                                }
                                StringBuilder h2 = AbstractC1815Rl1.h("move sent seq=", i5, str6);
                                h2.append(yn0.f);
                                h2.append(" by_maya=");
                                h2.append(z4);
                                h2.append(" end=");
                                h2.append(str9);
                                p(h2.toString());
                                return new C6807qN0((AbstractC4716i03) null, c5307kN02.a, H30.N, Collections.singletonList(yn0.g));
                            }
                            StringBuilder i6 = AbstractC1815Rl1.i(yn0.a, str5);
                            int i7 = yn0.b;
                            i6.append(i7);
                            set2.remove(i6.toString());
                            kn0.getClass();
                            if (c6557pN0 instanceof C6307oN0) {
                                switch (((C6307oN0) c6557pN0).a) {
                                    case 1:
                                        str11 = "NO_ROOM";
                                        break;
                                    case 2:
                                        str11 = "NOT_IN_ROOM";
                                        break;
                                    case 3:
                                        str11 = "NOT_PLAYING";
                                        break;
                                    case 4:
                                        str11 = "NOT_YOUR_TURN";
                                        break;
                                    case 5:
                                        str11 = "ROLL_FIRST";
                                        break;
                                    case 6:
                                        str11 = "ILLEGAL";
                                        break;
                                    case 7:
                                        str11 = "BAD_HISTORY";
                                        break;
                                    case 8:
                                        str11 = "RATED";
                                        break;
                                    default:
                                        throw null;
                                }
                                str10 = str11.toLowerCase(Locale.ROOT);
                            } else if (c6557pN0 instanceof C6557pN0) {
                                str10 = ((C6557pN0) c6557pN0).a;
                            } else if (c6557pN0.equals(c6057nN0)) {
                                str10 = "offline";
                            } else if (c6557pN0.equals(c6057nN03)) {
                                str10 = "timeout";
                            } else {
                                if (!c6557pN0.equals(C6057nN0.a)) {
                                    throw new RuntimeException();
                                }
                                str10 = "no_dice";
                            }
                            p("move refused " + str10 + " seq=" + i7);
                            return e(c6557pN0);
                        }
                        boolean z10 = fn0.X;
                        z4 = fn0.W;
                        AbstractC4701hx1 abstractC4701hx12 = (AbstractC4701hx1) fn0.V;
                        yn02 = (YN0) fn0.U;
                        str7 = fn0.T;
                        C0204By1 c0204By14 = (C0204By1) fn0.S;
                        C5307kN0 c5307kN06 = fn0.R;
                        KN0 kn06 = fn0.Q;
                        LX2.c(obj2);
                        z3 = z10;
                        str = "resend after turn_left seq=";
                        m923 = m92;
                        set = set3;
                        str3 = " turn=";
                        c6057nN0 = c6057nN02;
                        enumC7579tT = enumC7579tT2;
                        c5307kN03 = c5307kN06;
                        kn02 = kn06;
                        abstractC4701hx1 = abstractC4701hx12;
                        str2 = "#";
                        c0204By12 = c0204By14;
                        e2 = AbstractC5467l03.e((C3299cM1) c0204By12.i.N.getValue(), str7, c5307kN03, z4);
                        if (e2 instanceof YN0) {
                            int i8 = ((YN0) e2).b;
                            int i9 = yn02.b;
                            if (i8 == i9) {
                                Set set4 = set;
                                set4.remove(yn02.a + str2 + i9);
                                YN0 yn07 = (YN0) e2;
                                int i10 = yn07.b;
                                if (z3) {
                                    set4.add(yn07.a + str2 + i10);
                                }
                                String str18 = yn07.f;
                                StringBuilder sb = new StringBuilder(str);
                                sb.append(i10);
                                String str19 = str3;
                                sb.append(str19);
                                sb.append(str18);
                                String sb2 = sb.toString();
                                kn02.getClass();
                                p(sb2);
                                String str20 = yn07.a;
                                int i11 = yn07.b;
                                String str21 = yn07.c;
                                String str22 = yn07.d;
                                boolean z11 = yn07.h;
                                C0740Hc1 c0740Hc13 = yn07.e;
                                str5 = str2;
                                String str23 = yn07.f;
                                fn0.Q = kn02;
                                fn0.R = c5307kN03;
                                fn0.S = yn07;
                                fn0.T = null;
                                fn0.U = null;
                                fn0.V = null;
                                fn0.W = z4;
                                fn0.X = z3;
                                fn0.a0 = 3;
                                str8 = str19;
                                set2 = set4;
                                kn03 = kn02;
                                C5307kN0 c5307kN07 = c5307kN03;
                                J = c0204By12.J(str20, i11, str21, str22, z11, c0740Hc13, str23, fn0);
                                if (J == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c5307kN04 = c5307kN07;
                                z5 = z3;
                                yn03 = yn07;
                                abstractC4701hx1 = (AbstractC4701hx1) J;
                                yn0 = yn03;
                                kn0 = kn03;
                                z3 = z5;
                                str6 = str8;
                                c5307kN02 = c5307kN04;
                                C8056vN0 a42 = C8056vN0.a((C8056vN0) m923.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
                                m923.getClass();
                                M92 m9242 = m923;
                                m9242.j(null, a42);
                                z6 = abstractC4701hx1 instanceof C4199fx1;
                                C6057nN0 c6057nN032 = C6057nN0.c;
                                if (!z6) {
                                }
                                if (c6557pN0 != null) {
                                }
                            }
                        }
                        str5 = str2;
                        set2 = set;
                        yn0 = yn02;
                        kn0 = kn02;
                        c5307kN02 = c5307kN03;
                        str6 = str3;
                        C8056vN0 a422 = C8056vN0.a((C8056vN0) m923.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
                        m923.getClass();
                        M92 m92422 = m923;
                        m92422.j(null, a422);
                        z6 = abstractC4701hx1 instanceof C4199fx1;
                        C6057nN0 c6057nN0322 = C6057nN0.c;
                        if (!z6) {
                        }
                        if (c6557pN0 != null) {
                        }
                    }
                    abstractC4701hx1 = (AbstractC4701hx1) obj;
                    kn0.getClass();
                    if (abstractC4701hx1 instanceof C3697dx1) {
                        C3697dx1 c3697dx1 = (C3697dx1) abstractC4701hx1;
                        if (TX2.b(c3697dx1.a, "bad_request")) {
                            if (!TX2.b(c3697dx1.c, "turn_left")) {
                                if (TX2.b(c3697dx1.b, "turn_left")) {
                                }
                            }
                            HN0 hn0 = new HN0(c0204By1, c3299cM1, cs2);
                            fn0.Q = kn0;
                            fn0.R = c5307kN02;
                            fn0.S = c0204By1;
                            fn0.T = str4;
                            fn0.U = yn0;
                            fn0.V = abstractC4701hx1;
                            fn0.W = z4;
                            fn0.X = z3;
                            fn0.a0 = 2;
                            if (AbstractC6067nP2.e(2000L, hn0, fn0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c5307kN03 = c5307kN02;
                            kn02 = kn0;
                            c0204By12 = c0204By1;
                            str7 = str4;
                            yn02 = yn0;
                            e2 = AbstractC5467l03.e((C3299cM1) c0204By12.i.N.getValue(), str7, c5307kN03, z4);
                            if (e2 instanceof YN0) {
                            }
                            str5 = str2;
                            set2 = set;
                            yn0 = yn02;
                            kn0 = kn02;
                            c5307kN02 = c5307kN03;
                            str6 = str3;
                            C8056vN0 a4222 = C8056vN0.a((C8056vN0) m923.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
                            m923.getClass();
                            M92 m924222 = m923;
                            m924222.j(null, a4222);
                            z6 = abstractC4701hx1 instanceof C4199fx1;
                            C6057nN0 c6057nN03222 = C6057nN0.c;
                            if (!z6) {
                            }
                            if (c6557pN0 != null) {
                            }
                        }
                    }
                    str5 = str2;
                    str6 = str3;
                    set2 = set;
                    C8056vN0 a42222 = C8056vN0.a((C8056vN0) m923.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
                    m923.getClass();
                    M92 m9242222 = m923;
                    m9242222.j(null, a42222);
                    z6 = abstractC4701hx1 instanceof C4199fx1;
                    C6057nN0 c6057nN032222 = C6057nN0.c;
                    if (!z6) {
                    }
                    if (c6557pN0 != null) {
                    }
                }
            }
            if (i2 != 0) {
            }
            abstractC4701hx1 = (AbstractC4701hx1) obj;
            kn0.getClass();
            if (abstractC4701hx1 instanceof C3697dx1) {
            }
            str5 = str2;
            str6 = str3;
            set2 = set;
            C8056vN0 a422222 = C8056vN0.a((C8056vN0) m923.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
            m923.getClass();
            M92 m92422222 = m923;
            m92422222.j(null, a422222);
            z6 = abstractC4701hx1 instanceof C4199fx1;
            C6057nN0 c6057nN0322222 = C6057nN0.c;
            if (!z6) {
            }
            if (c6557pN0 != null) {
            }
        } catch (Throwable th2) {
            th = th2;
            m922 = m92;
        }
        fn0 = new FN0(this, cs);
        Object obj22 = fn0.Y;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i2 = fn0.a0;
        C6057nN0 c6057nN022 = C6057nN0.b;
        Set set32 = n;
        m92 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068 A[Catch: all -> 0x006f, TryCatch #1 {all -> 0x006f, blocks: (B:26:0x0060, B:28:0x0068, B:29:0x0074, B:31:0x0082, B:34:0x008a, B:36:0x009a, B:37:0x00a1, B:39:0x00a7, B:41:0x00ab, B:42:0x00b3, B:44:0x00b9, B:45:0x00c1, B:47:0x00cb, B:49:0x00db, B:52:0x00e1, B:54:0x00f1, B:56:0x0101, B:57:0x010c, B:58:0x0116, B:60:0x011a, B:61:0x0120, B:65:0x014d), top: B:25:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: all -> 0x006f, TryCatch #1 {all -> 0x006f, blocks: (B:26:0x0060, B:28:0x0068, B:29:0x0074, B:31:0x0082, B:34:0x008a, B:36:0x009a, B:37:0x00a1, B:39:0x00a7, B:41:0x00ab, B:42:0x00b3, B:44:0x00b9, B:45:0x00c1, B:47:0x00cb, B:49:0x00db, B:52:0x00e1, B:54:0x00f1, B:56:0x0101, B:57:0x010c, B:58:0x0116, B:60:0x011a, B:61:0x0120, B:65:0x014d), top: B:25:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v22, types: [ee1] */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r7v13, types: [zy0, xy0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(CS cs, Integer num, String str) {
        IN0 in0;
        int i2;
        C4625he1 c4625he1;
        ?? r14;
        Throwable th;
        C0204By1 d2;
        Object c7556tN0;
        int i3;
        try {
            if (cs instanceof IN0) {
                in0 = (IN0) cs;
                int i4 = in0.W;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    in0.W = i4 - Integer.MIN_VALUE;
                    Object obj = in0.U;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = in0.W;
                    if (i2 != 0) {
                        LX2.c(obj);
                        in0.Q = str;
                        in0.R = num;
                        c4625he1 = c;
                        in0.S = c4625he1;
                        in0.W = 1;
                        if (c4625he1.d(in0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i3 = in0.T;
                            r14 = (InterfaceC3872ee1) in0.Q;
                            try {
                                LX2.c(obj);
                                r14 = r14;
                                c7556tN0 = new C7056rN0(C6807qN0.a((C6807qN0) obj, i3, null, 13));
                                c4625he1 = r14;
                                c4625he1.f(null);
                                return c7556tN0;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) r14).f(null);
                                throw th;
                            }
                        }
                        C4625he1 c4625he12 = in0.S;
                        Integer num2 = in0.R;
                        String str2 = (String) in0.Q;
                        LX2.c(obj);
                        c4625he1 = c4625he12;
                        num = num2;
                        str = str2;
                    }
                    KN0 kn0 = a;
                    d2 = d();
                    if (d2 != null) {
                        c7556tN0 = new C7556tN0(1);
                    } else {
                        C5756mA1 c5756mA1 = ((C0308Cy1) d2.e.N.getValue()).a;
                        String str3 = c5756mA1 != null ? c5756mA1.a : null;
                        if (str3 == null) {
                            str3 = "";
                        }
                        C3299cM1 c3299cM1 = (C3299cM1) d2.i.N.getValue();
                        int d3 = AbstractC5467l03.d(c3299cM1, str3);
                        if (d3 != 0) {
                            c7556tN0 = new C7556tN0(d3);
                        } else {
                            C2805aO0 f2 = AbstractC5467l03.f(c3299cM1);
                            C8060vO0 c8060vO0 = f2.a;
                            if (f2.b) {
                                int i5 = i();
                                if (i5 == 0) {
                                    c7556tN0 = new C7556tN0(5);
                                } else {
                                    C3306cO0 c3306cO0 = (C3306cO0) g.getValue();
                                    if (c3306cO0 != null) {
                                        int i6 = c3306cO0.d;
                                        List h2 = c8060vO0.h(i5);
                                        List list = AbstractC7810uO0.a;
                                        AbstractC6217o03 a2 = AbstractC7810uO0.a(str, c8060vO0, i6, i5, h2);
                                        if (!(a2 instanceof C7560tO0) && !(a2 instanceof C7060rO0) && num != null && new C8704xy0(1, 4, 1).e(num.intValue())) {
                                            a2 = h2.contains(new Integer(num.intValue() - 1)) ? new C7560tO0(num.intValue() - 1) : new C7060rO0(num.intValue() - 1);
                                        }
                                        if (a2 instanceof C7560tO0) {
                                            C5307kN0 c5307kN0 = new C5307kN0(i5, ((C7560tO0) a2).a, false);
                                            in0.Q = c4625he1;
                                            in0.R = null;
                                            in0.S = null;
                                            in0.T = i5;
                                            in0.W = 2;
                                            Object m2 = kn0.m(c5307kN0, false, true, in0);
                                            if (m2 == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            r14 = c4625he1;
                                            obj = m2;
                                            i3 = i5;
                                            c7556tN0 = new C7056rN0(C6807qN0.a((C6807qN0) obj, i3, null, 13));
                                            c4625he1 = r14;
                                        } else {
                                            c7556tN0 = new C7306sN0(a2, i5, h2);
                                        }
                                    } else {
                                        c7556tN0 = new C7556tN0(2);
                                    }
                                }
                            } else {
                                c7556tN0 = new C7556tN0(7);
                            }
                        }
                    }
                    c4625he1.f(null);
                    return c7556tN0;
                }
            }
            KN0 kn02 = a;
            d2 = d();
            if (d2 != null) {
            }
            c4625he1.f(null);
            return c7556tN0;
        } catch (Throwable th3) {
            r14 = c4625he1;
            th = th3;
            ((C4625he1) r14).f(null);
            throw th;
        }
        in0 = new IN0(this, cs);
        Object obj2 = in0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = in0.W;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [vd2, Jf0] */
    public final synchronized void o(String str, boolean z) {
        k.a(str, z);
        m = System.nanoTime();
        F82 f82 = l;
        if (f82 == null || !f82.c()) {
            l = KX2.d(b, null, 0, new AbstractC8122vd2(2, null), 3);
        }
    }
}
