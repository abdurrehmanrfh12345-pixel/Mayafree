package defpackage;

import android.content.Context;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class KE {
    public static volatile boolean e;
    public static volatile Context f;
    public static final M92 j;
    public static final ME1 k;
    public static final M92 l;
    public static final ME1 m;
    public static final C4051fM1 n;
    public static F82 o;
    public static volatile long p;
    public static final Set q;
    public static PE r;
    public static long s;
    public static final Set t;
    public static final HashMap u;
    public static final List v;
    public static final KE a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public static final C4625he1 c = SN2.a();
    public static final C4625he1 d = SN2.a();
    public static final C0021Ae2 g = new C0021Ae2(C8429ws.Y);
    public static final C0021Ae2 h = new C0021Ae2(C8429ws.Z);
    public static final MF2 i = AbstractC9086zU2.b(System.nanoTime());

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, KE] */
    static {
        M92 b2 = AbstractC8066vP2.b(null);
        j = b2;
        k = new ME1(b2);
        M92 b3 = AbstractC8066vP2.b(new C8019vE(false, false, 0, -1, null, 0L));
        l = b3;
        m = new ME1(b3);
        n = new C4051fM1();
        q = Collections.synchronizedSet(new HashSet());
        t = Collections.synchronizedSet(new HashSet());
        u = new HashMap();
        v = TK.m("chess_move", "chess_status", "play_move_for_me", "play_suggest");
    }

    public static final void a(List list) {
        String str;
        KE ke = a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0623Fz0 c0623Fz0 = (C0623Fz0) it.next();
            if (c0623Fz0.c) {
                String str2 = c0623Fz0.b;
                if (str2 == null) {
                    str2 = c0623Fz0.a;
                }
                if (((EnumC0831Hz0) u.put(str2, c0623Fz0.f)) != c0623Fz0.f) {
                    Set set = t;
                    if (set.contains(c0623Fz0.a) || ((str = c0623Fz0.b) != null && set.contains(str))) {
                        if (c0623Fz0.f.O) {
                            set.remove(c0623Fz0.a);
                            String str3 = c0623Fz0.b;
                            if (str3 != null) {
                                set.remove(str3);
                            }
                            int ordinal = c0623Fz0.f.ordinal();
                            if (ordinal == 3) {
                                n.a(XX2.c(c0623Fz0.e, c0623Fz0.d.b, true), false);
                                ke.n();
                                Context context = f;
                                if (context != null) {
                                    KX2.d(b, null, 0, new DE(context, null), 3);
                                }
                            } else if (ordinal == 4 || ordinal == 5) {
                                n.a(XX2.c(c0623Fz0.e, c0623Fz0.d.b, false), false);
                                ke.n();
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(C4950ix1 c4950ix1) {
        C5756mA1 c5756mA1;
        String str;
        Object[] objArr;
        String str2;
        Object obj;
        String e2;
        C4007fB1 c4007fB1;
        int i2;
        KE ke = a;
        C0204By1 f2 = f();
        if (f2 == null || (c5756mA1 = ((C0308Cy1) f2.e.N.getValue()).a) == null || (str = c5756mA1.a) == null) {
            return;
        }
        C3299cM1 c3299cM1 = c4950ix1.b;
        r3 = null;
        r3 = null;
        r3 = null;
        C3778eH c3778eH = null;
        if (c3299cM1 == null || !TX2.b(c3299cM1.b, "chess")) {
            r = null;
            return;
        }
        PE b2 = EZ2.b(c3299cM1, str);
        PE pe = r;
        if (pe == null || !TX2.b(pe.a, b2.a)) {
            pe = null;
        }
        if (pe == null) {
            n.b();
            if (b2.a()) {
                e(true);
            }
        }
        RL1 rl1 = b2.f;
        String str3 = rl1 != null ? rl1.b : null;
        if (str3 == null) {
            str3 = "";
        }
        PX2 px2 = c4950ix1.a;
        if (px2 instanceof SL1) {
            OL1 ol1 = ((SL1) px2).a;
            boolean remove = q.remove(AbstractC4244g8.k(c3299cM1.a, ol1.a, "#"));
            boolean b3 = TX2.b(ol1.b, b2.c);
            if (!b3) {
                try {
                    C5520lE c5520lE = C5520lE.a;
                    InterfaceC0439Ef0 interfaceC0439Ef0 = C5520lE.y;
                    if (interfaceC0439Ef0 != null) {
                        interfaceC0439Ef0.a();
                    }
                } catch (Throwable unused) {
                }
            }
            if (!remove) {
                int C = AbstractC8195vw.C(b3 ? ol1.e ? 2 : 1 : 3);
                if (C == 0) {
                    str2 = "Boss ne";
                } else if (C == 1) {
                    str2 = "Tumne Boss ki jagah (engine ki chuni chaal)";
                } else {
                    if (C != 2) {
                        throw new RuntimeException();
                    }
                    str2 = FZ2.d(str3).concat(" ne");
                }
                int i3 = ol1.a;
                List list = c3299cM1.g;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((OL1) obj2).a < i3) {
                        arrayList.add(obj2);
                    }
                }
                NE f3 = DZ2.f(arrayList);
                if (f3.b) {
                    Iterator it = c3299cM1.g.iterator();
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
                    if (ol12 != null && (e2 = HZ2.e(ol12.c)) != null && (i2 = (c4007fB1 = f3.a.b).i(e2)) != 0) {
                        List list2 = C6782qH.a;
                        c3778eH = C6782qH.c(c4007fB1, i2);
                    }
                }
                if (c3778eH != null) {
                    C4051fM1 c4051fM1 = n;
                    String g2 = IZ2.g(c3778eH);
                    String e3 = FZ2.e(b2.m, b2.l, b2.i, str3, b2.o);
                    Object[] objArr2 = b2.o != null;
                    synchronized (c4051fM1) {
                        try {
                            c4051fM1.b.h(new C1727Qp1(str2, g2));
                            while (true) {
                                C3886ei c3886ei = c4051fM1.b;
                                if (c3886ei.P <= c4051fM1.a) {
                                    break;
                                } else {
                                    c3886ei.o();
                                }
                            }
                            c4051fM1.c++;
                            c4051fM1.d = e3;
                            if (objArr2 != false) {
                                c4051fM1.e = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ke.n();
                }
            }
            if (b2.a()) {
                e(false);
            }
        } else if ((px2 instanceof XL1 ? true : px2 instanceof TL1) && pe != null) {
            if (pe.a() && !b2.a() && b2.o != null) {
                ZL1 zl1 = c3299cM1.o;
                if ((zl1 != null ? zl1.c : null) != null) {
                    OL1 ol13 = (OL1) SK.T(c3299cM1.g);
                    if ((ol13 != null ? ol13.f : null) != null) {
                        objArr = true;
                        if (objArr == false) {
                            n.a("[SYSTEM EVENT - dost ke saath chess] " + FZ2.b(b2.o, str3) + " Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Ek-do chhoti lines me Boss se baat karo. Koi tool mat chalao.", true);
                            ke.n();
                        }
                    }
                }
                objArr = false;
                if (objArr == false) {
                }
            }
            if (pe.r != 3 && b2.r == 3) {
                n.a("[SYSTEM EVENT - dost ke saath chess] " + FZ2.d(str3) + " ne draw offer kiya hai. Screen pe Accept / Decline hai; faisla Boss ka hai, tum khud kuch mat chuno. Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Koi tool mat chalao.", false);
                ke.n();
            }
        }
        r = b2;
    }

    public static boolean c() {
        PE pe = (PE) j.getValue();
        return pe != null && pe.a();
    }

    public static Object d(boolean z, CS cs) {
        C0204By1 f2 = f();
        if (f2 == null) {
            return C3948ex1.a;
        }
        C3299cM1 c3299cM1 = (C3299cM1) f2.i.N.getValue();
        return c3299cM1 == null ? new C3697dx1("room_closed") : C0204By1.i(f2, 0L, new C8729y4(c3299cM1.a, 1, z), cs, 3);
    }

    public static void e(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (z || currentTimeMillis - s >= 60000) {
            s = currentTimeMillis;
            try {
                C0261Cm2 c0261Cm2 = C0261Cm2.a;
                C0261Cm2.a(v);
            } catch (Throwable unused) {
            }
        }
    }

    public static C0204By1 f() {
        Context context = f;
        if (context != null) {
            return C0204By1.Y.n(context);
        }
        return null;
    }

    public static C6770qE g(AbstractC9106zZ2 abstractC9106zZ2, LE le, C3778eH c3778eH) {
        M92 m92 = l;
        C8019vE a2 = C8019vE.a((C8019vE) m92.getValue(), false, false, 0, 0, abstractC9106zZ2, System.currentTimeMillis(), 15);
        m92.getClass();
        m92.j(null, a2);
        return new C6770qE(abstractC9106zZ2, le, c3778eH);
    }

    public static Object l(String str, CS cs) {
        C0204By1 f2 = f();
        if (f2 == null) {
            return C3948ex1.a;
        }
        C3299cM1 c3299cM1 = (C3299cM1) f2.i.N.getValue();
        return c3299cM1 == null ? new C3697dx1("room_closed") : f2.K(str, c3299cM1.a, cs);
    }

    public static void p(String str) {
        try {
            File file = W5.a;
            W5.c("PLAY chess " + str);
        } catch (Throwable unused) {
        }
    }

    public final void h(Context context) {
        if (e) {
            return;
        }
        synchronized (this) {
            if (e) {
                return;
            }
            e = true;
            f = context.getApplicationContext();
            C3204bz1.a.a("chess", C3249cA.c);
            C0204By1 n2 = C0204By1.Y.n(context.getApplicationContext());
            AS as = b;
            KX2.d(as, null, 0, new C8769yE(n2, null), 3);
            KX2.d(as, null, 0, new C9019zE(n2, null), 3);
            KX2.d(as, null, 0, new AE(n2, null), 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0132 A[Catch: all -> 0x013c, TryCatch #3 {all -> 0x013c, blocks: (B:30:0x0114, B:32:0x0132, B:33:0x013e), top: B:29:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013e A[Catch: all -> 0x013c, TRY_LEAVE, TryCatch #3 {all -> 0x013c, blocks: (B:30:0x0114, B:32:0x0132, B:33:0x013e), top: B:29:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0078 A[Catch: all -> 0x0083, TryCatch #2 {all -> 0x0083, blocks: (B:48:0x0072, B:50:0x0078, B:51:0x0085, B:53:0x0093, B:56:0x009b, B:60:0x00b7, B:61:0x00c2, B:63:0x00cc, B:64:0x00d8, B:73:0x00ac), top: B:47:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085 A[Catch: all -> 0x0083, TryCatch #2 {all -> 0x0083, blocks: (B:48:0x0072, B:50:0x0078, B:51:0x0085, B:53:0x0093, B:56:0x009b, B:60:0x00b7, B:61:0x00c2, B:63:0x00cc, B:64:0x00d8, B:73:0x00ac), top: B:47:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Type inference failed for: r0v4, types: [ee1, he1] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [CS, BE] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [KE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(boolean z, CS cs) {
        ?? r1;
        int i2;
        boolean z2;
        InterfaceC3872ee1 interfaceC3872ee1;
        C0204By1 f2;
        InterfaceC3872ee1 interfaceC3872ee12;
        C6770qE g2;
        C3157bn1 c3157bn1;
        boolean z3;
        InterfaceC3872ee1 interfaceC3872ee13;
        try {
            try {
                if (cs instanceof BE) {
                    BE be = (BE) cs;
                    int i3 = be.U;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        be.U = i3 - Integer.MIN_VALUE;
                        r1 = be;
                        Object obj = r1.S;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i2 = r1.U;
                        ?? r5 = a;
                        M92 m92 = l;
                        if (i2 != 0) {
                            LX2.c(obj);
                            ?? r0 = c;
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
                                if (i2 != 2) {
                                    if (i2 != 3) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    z3 = r1.Q;
                                    interfaceC3872ee13 = r1.R;
                                    LX2.c(obj);
                                    g2 = (C6770qE) obj;
                                    if (g2.a == null && z3) {
                                        n.c();
                                    }
                                    interfaceC3872ee1 = interfaceC3872ee13;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return g2;
                                }
                                z2 = r1.Q;
                                interfaceC3872ee12 = r1.R;
                                try {
                                    LX2.c(obj);
                                    c3157bn1 = (C3157bn1) obj;
                                    try {
                                        C8019vE a2 = C8019vE.a((C8019vE) m92.getValue(), false, false, 0, 0, null, 0L, 61);
                                        m92.getClass();
                                        m92.j(null, a2);
                                        if (c3157bn1 != null) {
                                            g2 = g(C6020nE.a, null, null);
                                            interfaceC3872ee1 = interfaceC3872ee12;
                                            ((C4625he1) interfaceC3872ee1).f(null);
                                            return g2;
                                        }
                                        int i4 = c3157bn1.a;
                                        r1.R = interfaceC3872ee12;
                                        r1.Q = z2;
                                        r1.U = 3;
                                        obj = r5.k(i4, true, z2, r1);
                                        if (obj == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        z3 = z2;
                                        interfaceC3872ee13 = interfaceC3872ee12;
                                        g2 = (C6770qE) obj;
                                        if (g2.a == null) {
                                            n.c();
                                        }
                                        interfaceC3872ee1 = interfaceC3872ee13;
                                        ((C4625he1) interfaceC3872ee1).f(null);
                                        return g2;
                                    } catch (Throwable th) {
                                        th = th;
                                        r1 = interfaceC3872ee12;
                                        ((C4625he1) r1).f(null);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    C8019vE a3 = C8019vE.a((C8019vE) m92.getValue(), false, false, 0, 0, null, 0L, 61);
                                    m92.getClass();
                                    m92.j(null, a3);
                                    throw th;
                                }
                            }
                            z2 = r1.Q;
                            interfaceC3872ee1 = r1.R;
                            LX2.c(obj);
                        }
                        f2 = f();
                        if (f2 != null) {
                            g2 = g(C6020nE.b, null, null);
                        } else {
                            C5756mA1 c5756mA1 = ((C0308Cy1) f2.e.N.getValue()).a;
                            String str = c5756mA1 != null ? c5756mA1.a : null;
                            if (str == null) {
                                str = "";
                            }
                            C3299cM1 c3299cM1 = (C3299cM1) f2.i.N.getValue();
                            int e2 = DZ2.e(c3299cM1, str);
                            if (e2 == 0) {
                                e2 = c3299cM1.d() ? 7 : 0;
                            }
                            if (e2 != 0) {
                                g2 = g(new C6270oE(e2), null, null);
                            } else {
                                NE f3 = DZ2.f(c3299cM1.g);
                                if (f3.b) {
                                    C4007fB1 b2 = f3.a.b.b();
                                    C8019vE a4 = C8019vE.a((C8019vE) m92.getValue(), false, true, 0, 0, null, 0L, 61);
                                    m92.getClass();
                                    m92.j(null, a4);
                                    try {
                                        RV rv = AbstractC7349sY.a;
                                        CE ce = new CE(b2, null);
                                        r1.R = interfaceC3872ee1;
                                        r1.Q = z2;
                                        r1.U = 2;
                                        obj = KX2.h(rv, ce, r1);
                                        if (obj == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        interfaceC3872ee12 = interfaceC3872ee1;
                                        c3157bn1 = (C3157bn1) obj;
                                        C8019vE a22 = C8019vE.a((C8019vE) m92.getValue(), false, false, 0, 0, null, 0L, 61);
                                        m92.getClass();
                                        m92.j(null, a22);
                                        if (c3157bn1 != null) {
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        C8019vE a32 = C8019vE.a((C8019vE) m92.getValue(), false, false, 0, 0, null, 0L, 61);
                                        m92.getClass();
                                        m92.j(null, a32);
                                        throw th;
                                    }
                                } else {
                                    g2 = g(new C6270oE(6), null, null);
                                }
                            }
                        }
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return g2;
                    }
                }
                f2 = f();
                if (f2 != null) {
                }
                ((C4625he1) interfaceC3872ee1).f(null);
                return g2;
            } catch (Throwable th4) {
                th = th4;
                r1 = interfaceC3872ee1;
                ((C4625he1) r1).f(null);
                throw th;
            }
            if (i2 != 0) {
            }
        } catch (Throwable th5) {
            th = th5;
        }
        r1 = new BE(this, cs);
        Object obj2 = r1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = r1.U;
        ?? r52 = a;
        M92 m922 = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r4v3, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(int i2, CS cs, boolean z) {
        EE ee;
        EnumC7579tT enumC7579tT;
        int i3;
        C4625he1 c4625he1;
        boolean z2;
        Throwable th;
        InterfaceC3872ee1 interfaceC3872ee1;
        Object k2;
        try {
            if (cs instanceof EE) {
                ee = (EE) cs;
                int i4 = ee.W;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    ee.W = i4 - Integer.MIN_VALUE;
                    Object obj = ee.U;
                    enumC7579tT = EnumC7579tT.N;
                    i3 = ee.W;
                    if (i3 != 0) {
                        LX2.c(obj);
                        c4625he1 = c;
                        ee.T = c4625he1;
                        ee.Q = i2;
                        z2 = false;
                        ee.R = false;
                        ee.S = z;
                        ee.W = 1;
                        if (c4625he1.d(ee, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = ee.T;
                            try {
                                LX2.c(obj);
                                C6770qE c6770qE = (C6770qE) obj;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return c6770qE;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        z = ee.S;
                        boolean z3 = ee.R;
                        int i5 = ee.Q;
                        ?? r4 = ee.T;
                        LX2.c(obj);
                        c4625he1 = r4;
                        z2 = z3;
                        i2 = i5;
                    }
                    KE ke = a;
                    ee.T = c4625he1;
                    ee.W = 2;
                    k2 = ke.k(i2, z2, z, ee);
                    if (k2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    C4625he1 c4625he12 = c4625he1;
                    obj = k2;
                    interfaceC3872ee1 = c4625he12;
                    C6770qE c6770qE2 = (C6770qE) obj;
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return c6770qE2;
                }
            }
            KE ke2 = a;
            ee.T = c4625he1;
            ee.W = 2;
            k2 = ke2.k(i2, z2, z, ee);
            if (k2 != enumC7579tT) {
            }
        } catch (Throwable th3) {
            C4625he1 c4625he13 = c4625he1;
            th = th3;
            interfaceC3872ee1 = c4625he13;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        ee = new EE(this, cs);
        Object obj2 = ee.U;
        enumC7579tT = EnumC7579tT.N;
        i3 = ee.W;
        if (i3 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(int i2, boolean z, boolean z2, CS cs) {
        FE fe;
        int i3;
        M92 m92;
        M92 m922;
        int e2;
        Object obj;
        C6020nE c6020nE;
        AZ2 me;
        LE le;
        Object rk1;
        C3778eH c3778eH;
        Set set;
        String str;
        Object J;
        KE ke;
        boolean z3;
        AbstractC9106zZ2 c6520pE;
        String str2;
        String str3;
        String str4;
        try {
            if (cs instanceof FE) {
                fe = (FE) cs;
                int i4 = fe.V;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    fe.V = i4 - Integer.MIN_VALUE;
                    FE fe2 = fe;
                    Object obj2 = fe2.T;
                    Object obj3 = EnumC7579tT.N;
                    i3 = fe2.V;
                    C6020nE c6020nE2 = C6020nE.b;
                    Set set2 = q;
                    m92 = l;
                    if (i3 != 0) {
                        LX2.c(obj2);
                        C0204By1 f2 = f();
                        if (f2 == null) {
                            return g(c6020nE2, null, null);
                        }
                        C5756mA1 c5756mA1 = ((C0308Cy1) f2.e.N.getValue()).a;
                        String str5 = c5756mA1 != null ? c5756mA1.a : null;
                        if (str5 == null) {
                            str5 = "";
                        }
                        C3299cM1 c3299cM1 = (C3299cM1) f2.i.N.getValue();
                        List list = c3299cM1 != null ? c3299cM1.g : null;
                        if (list == null) {
                            list = H30.N;
                        }
                        C4007fB1 b2 = DZ2.f(list).a.b.b();
                        if (z) {
                            e2 = DZ2.e(c3299cM1, str5);
                            if (e2 == 0) {
                                e2 = c3299cM1.d() ? 7 : 0;
                            }
                        } else {
                            e2 = DZ2.e(c3299cM1, str5);
                        }
                        if (e2 != 0) {
                            me = new ME(e2);
                        } else {
                            String j2 = c3299cM1.j(str5);
                            NE f3 = DZ2.f(c3299cM1.g);
                            if (f3.b) {
                                Integer c2 = HZ2.c(j2);
                                if (c2 != null) {
                                    int intValue = c2.intValue();
                                    C6633pg0 c6633pg0 = f3.a;
                                    if (c6633pg0.b.b != intValue || AbstractC3830eU.b(c6633pg0.f())) {
                                        obj = obj3;
                                        c6020nE = c6020nE2;
                                        me = new ME(AbstractC3830eU.b(c6633pg0.f()) ? 3 : 4);
                                    } else if (i2 == 0 || !c6633pg0.a().contains(Integer.valueOf(i2))) {
                                        obj = obj3;
                                        c6020nE = c6020nE2;
                                        me = new ME(5);
                                    } else {
                                        C5256kA1 b3 = c6633pg0.b(i2);
                                        if (b3 == null) {
                                            me = new ME(5);
                                        } else {
                                            c6020nE = c6020nE2;
                                            obj = obj3;
                                            me = new LE(c3299cM1.a, c3299cM1.f + 1, new JSONObject().put("uci", b3.c).toString(), HZ2.d(c6633pg0.b), DZ2.d(c6633pg0, j2), b3, z, c6633pg0);
                                        }
                                    }
                                } else {
                                    obj = obj3;
                                    c6020nE = c6020nE2;
                                    me = new ME(2);
                                }
                                if (!(me instanceof ME)) {
                                    return g(new C6270oE(((ME) me).b), null, null);
                                }
                                le = (LE) me;
                                try {
                                    List list2 = C6782qH.a;
                                    rk1 = C6782qH.c(b2, i2);
                                } catch (Throwable th) {
                                    rk1 = new RK1(th);
                                }
                                if (rk1 instanceof RK1) {
                                    rk1 = null;
                                }
                                c3778eH = (C3778eH) rk1;
                                C8019vE a2 = C8019vE.a((C8019vE) m92.getValue(), true, false, 0, 0, null, 0L, 62);
                                m92.getClass();
                                m92.j(null, a2);
                                if (z2) {
                                    set2.add(le.b + "#" + le.c);
                                }
                                String str6 = le.b;
                                int i5 = le.c;
                                String str7 = le.d;
                                String str8 = le.e;
                                boolean z4 = le.h;
                                C0740Hc1 c0740Hc1 = le.f;
                                fe2.Q = this;
                                fe2.R = le;
                                fe2.S = c3778eH;
                                fe2.V = 1;
                                m922 = m92;
                                boolean z5 = z4;
                                set = set2;
                                str = "#";
                                try {
                                    J = f2.J(str6, i5, str7, str8, z5, c0740Hc1, null, fe2);
                                    Object obj4 = obj;
                                    if (J == obj4) {
                                        return obj4;
                                    }
                                    ke = this;
                                    m92 = z5;
                                } catch (Throwable th2) {
                                    th = th2;
                                    C8019vE a3 = C8019vE.a((C8019vE) m922.getValue(), false, false, 0, 0, null, 0L, 62);
                                    m922.getClass();
                                    m922.j(null, a3);
                                    throw th;
                                }
                            } else {
                                me = new ME(6);
                            }
                        }
                        obj = obj3;
                        c6020nE = c6020nE2;
                        if (!(me instanceof ME)) {
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c3778eH = fe2.S;
                        le = fe2.R;
                        KE ke2 = fe2.Q;
                        LX2.c(obj2);
                        ke = ke2;
                        m922 = m92;
                        str = "#";
                        c6020nE = c6020nE2;
                        J = obj2;
                        set = set2;
                        m92 = m92;
                    }
                    AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) J;
                    C8019vE a4 = C8019vE.a((C8019vE) m922.getValue(), false, false, 0, 0, null, 0L, 62);
                    m922.getClass();
                    m922.j(null, a4);
                    z3 = abstractC4701hx1 instanceof C4199fx1;
                    C6020nE c6020nE3 = C6020nE.c;
                    if (!z3) {
                        c6520pE = null;
                    } else if (abstractC4701hx1 instanceof C3697dx1) {
                        c6520pE = new C6520pE(((C3697dx1) abstractC4701hx1).a);
                    } else if (TX2.b(abstractC4701hx1, C3948ex1.a)) {
                        c6520pE = c6020nE;
                    } else if (TX2.b(abstractC4701hx1, C3948ex1.b)) {
                        c6520pE = c6020nE3;
                    } else {
                        if (!(abstractC4701hx1 instanceof C4450gx1)) {
                            throw new RuntimeException();
                        }
                        c6520pE = new C6520pE(((C4450gx1) abstractC4701hx1).a);
                    }
                    if (c6520pE != null) {
                        C8019vE a5 = C8019vE.a((C8019vE) m922.getValue(), false, false, 0, -1, null, 0L, 35);
                        m922.getClass();
                        m922.j(null, a5);
                        ke.getClass();
                        e(false);
                        int i6 = le.c;
                        C0740Hc1 c0740Hc12 = le.f;
                        if (c0740Hc12 == null || (str2 = c0740Hc12.b) == null) {
                            str2 = "-";
                        }
                        StringBuilder h2 = AbstractC1815Rl1.h("move sent seq=", i6, " by_maya=");
                        h2.append(le.h);
                        h2.append(" end=");
                        h2.append(str2);
                        p(h2.toString());
                        return new C6770qE(null, le, c3778eH);
                    }
                    StringBuilder i7 = AbstractC1815Rl1.i(le.b, str);
                    int i8 = le.c;
                    i7.append(i8);
                    set.remove(i7.toString());
                    ke.getClass();
                    if (c6520pE instanceof C6270oE) {
                        switch (((C6270oE) c6520pE).a) {
                            case 1:
                                str4 = "NO_ROOM";
                                break;
                            case 2:
                                str4 = "NOT_IN_ROOM";
                                break;
                            case 3:
                                str4 = "NOT_PLAYING";
                                break;
                            case 4:
                                str4 = "NOT_YOUR_TURN";
                                break;
                            case 5:
                                str4 = "ILLEGAL";
                                break;
                            case 6:
                                str4 = "BAD_HISTORY";
                                break;
                            case 7:
                                str4 = "RATED";
                                break;
                            default:
                                throw null;
                        }
                        str3 = str4.toLowerCase(Locale.ROOT);
                    } else if (c6520pE instanceof C6520pE) {
                        str3 = ((C6520pE) c6520pE).a;
                    } else if (c6520pE.equals(c6020nE)) {
                        str3 = "offline";
                    } else if (c6520pE.equals(c6020nE3)) {
                        str3 = "timeout";
                    } else {
                        if (!c6520pE.equals(C6020nE.a)) {
                            throw new RuntimeException();
                        }
                        str3 = "engine";
                    }
                    StringBuilder q2 = AbstractC5894mj.q("move refused ", i8, str3, " seq=", " by_maya=");
                    q2.append(le.h);
                    p(q2.toString());
                    return g(c6520pE, le, c3778eH);
                }
            }
            if (i3 != 0) {
            }
            AbstractC4701hx1 abstractC4701hx12 = (AbstractC4701hx1) J;
            C8019vE a42 = C8019vE.a((C8019vE) m922.getValue(), false, false, 0, 0, null, 0L, 62);
            m922.getClass();
            m922.j(null, a42);
            z3 = abstractC4701hx12 instanceof C4199fx1;
            C6020nE c6020nE32 = C6020nE.c;
            if (!z3) {
            }
            if (c6520pE != null) {
            }
        } catch (Throwable th3) {
            th = th3;
            m922 = m92;
        }
        fe = new FE(this, cs);
        FE fe22 = fe;
        Object obj22 = fe22.T;
        Object obj32 = EnumC7579tT.N;
        i3 = fe22.V;
        C6020nE c6020nE22 = C6020nE.b;
        Set set22 = q;
        m92 = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00dc A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:12:0x002b, B:13:0x00d6, B:15:0x00dc, B:16:0x00e1), top: B:11:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061 A[Catch: all -> 0x0068, TryCatch #1 {all -> 0x0068, blocks: (B:30:0x0059, B:32:0x0061, B:33:0x006e, B:35:0x007c, B:38:0x0084, B:40:0x0094, B:41:0x009a, B:43:0x00a4, B:44:0x00ab, B:46:0x00c1, B:50:0x00e9), top: B:29:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e A[Catch: all -> 0x0068, TryCatch #1 {all -> 0x0068, blocks: (B:30:0x0059, B:32:0x0061, B:33:0x006e, B:35:0x007c, B:38:0x0084, B:40:0x0094, B:41:0x009a, B:43:0x00a4, B:44:0x00ab, B:46:0x00c1, B:50:0x00e9), top: B:29:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v22, types: [ee1] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(String str, CS cs) {
        GE ge;
        int i2;
        C4625he1 c4625he1;
        Throwable th;
        ?? r10;
        C0204By1 f2;
        AbstractC7769uE c7019rE;
        AbstractC7769uE c7519tE;
        C6770qE c6770qE;
        try {
            if (cs instanceof GE) {
                ge = (GE) cs;
                int i3 = ge.U;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    ge.U = i3 - Integer.MIN_VALUE;
                    Object obj = ge.S;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = ge.U;
                    if (i2 != 0) {
                        LX2.c(obj);
                        ge.Q = str;
                        c4625he1 = c;
                        ge.R = c4625he1;
                        ge.U = 1;
                        if (c4625he1.d(ge, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r10 = (InterfaceC3872ee1) ge.Q;
                            try {
                                LX2.c(obj);
                                r10 = r10;
                                c6770qE = (C6770qE) obj;
                                if (c6770qE.a == null) {
                                    n.c();
                                }
                                c7019rE = new C7269sE(c6770qE);
                                c4625he1 = r10;
                                c7519tE = c7019rE;
                                c4625he1.f(null);
                                return c7519tE;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) r10).f(null);
                                throw th;
                            }
                        }
                        C4625he1 c4625he12 = ge.R;
                        String str2 = (String) ge.Q;
                        LX2.c(obj);
                        c4625he1 = c4625he12;
                        str = str2;
                    }
                    KE ke = a;
                    f2 = f();
                    if (f2 != null) {
                        c7519tE = new C7519tE(1);
                    } else {
                        C5756mA1 c5756mA1 = ((C0308Cy1) f2.e.N.getValue()).a;
                        String str3 = c5756mA1 != null ? c5756mA1.a : null;
                        if (str3 == null) {
                            str3 = "";
                        }
                        C3299cM1 c3299cM1 = (C3299cM1) f2.i.N.getValue();
                        int e2 = DZ2.e(c3299cM1, str3);
                        if (e2 != 0) {
                            c7519tE = new C7519tE(e2);
                        } else {
                            NE f3 = DZ2.f(c3299cM1.g);
                            if (f3.b) {
                                C7314sP0 c7314sP0 = C7498t82.a;
                                C6633pg0 c6633pg0 = f3.a;
                                AbstractC6998r82 f4 = C7498t82.f(c6633pg0.b, str, AbstractC3830eU.b(c6633pg0.f()));
                                if (f4 instanceof C6749q82) {
                                    int i4 = ((C6749q82) f4).a;
                                    ge.Q = c4625he1;
                                    ge.R = null;
                                    ge.U = 2;
                                    Object k2 = ke.k(i4, false, true, ge);
                                    if (k2 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    C4625he1 c4625he13 = c4625he1;
                                    obj = k2;
                                    r10 = c4625he13;
                                    c6770qE = (C6770qE) obj;
                                    if (c6770qE.a == null) {
                                    }
                                    c7019rE = new C7269sE(c6770qE);
                                    c4625he1 = r10;
                                    c7519tE = c7019rE;
                                } else {
                                    c7019rE = new C7019rE(f4);
                                    c7519tE = c7019rE;
                                }
                            } else {
                                c7519tE = new C7519tE(6);
                            }
                        }
                    }
                    c4625he1.f(null);
                    return c7519tE;
                }
            }
            KE ke2 = a;
            f2 = f();
            if (f2 != null) {
            }
            c4625he1.f(null);
            return c7519tE;
        } catch (Throwable th3) {
            C4625he1 c4625he14 = c4625he1;
            th = th3;
            r10 = c4625he14;
            ((C4625he1) r10).f(null);
            throw th;
        }
        ge = new GE(this, cs);
        Object obj2 = ge.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = ge.U;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [vd2, Jf0] */
    public final synchronized void n() {
        p = System.nanoTime();
        F82 f82 = o;
        if (f82 == null || !f82.c()) {
            o = KX2.d(b, null, 0, new AbstractC8122vd2(2, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable o(CS cs) {
        IE ie;
        int i2;
        NE ne;
        int intValue;
        if (cs instanceof IE) {
            ie = (IE) cs;
            int i3 = ie.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ie.T = i3 - Integer.MIN_VALUE;
                Object obj = ie.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = ie.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    C0204By1 f2 = f();
                    if (f2 == null) {
                        return null;
                    }
                    C5756mA1 c5756mA1 = ((C0308Cy1) f2.e.N.getValue()).a;
                    String str = c5756mA1 != null ? c5756mA1.a : null;
                    if (str == null) {
                        str = "";
                    }
                    C3299cM1 c3299cM1 = (C3299cM1) f2.i.N.getValue();
                    if (DZ2.e(c3299cM1, str) != 0) {
                        return null;
                    }
                    NE f3 = DZ2.f(c3299cM1.g);
                    if (!f3.b) {
                        return null;
                    }
                    C4007fB1 b2 = f3.a.b.b();
                    RV rv = AbstractC7349sY.a;
                    JE je = new JE(b2, null);
                    ie.Q = f3;
                    ie.T = 1;
                    Object h2 = KX2.h(rv, je, ie);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ne = f3;
                    obj = h2;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ne = ie.Q;
                    LX2.c(obj);
                }
                intValue = ((Number) obj).intValue();
                if (intValue != 0) {
                    return null;
                }
                M92 m92 = l;
                C8019vE a2 = C8019vE.a((C8019vE) m92.getValue(), false, false, intValue, ne.c.size(), null, 0L, 51);
                m92.getClass();
                m92.j(null, a2);
                Integer num = new Integer(intValue);
                List list = C6782qH.a;
                return new C1727Qp1(num, C6782qH.c(ne.a.b, intValue));
            }
        }
        ie = new IE(this, cs);
        Object obj2 = ie.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = ie.T;
        if (i2 != 0) {
        }
        intValue = ((Number) obj2).intValue();
        if (intValue != 0) {
        }
    }
}
