package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class N32 {
    public static final N32 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public static final C4625he1 c = SN2.a();
    public static final M92 d;
    public static final ME1 e;
    public static C42 f;
    public static C7728u32 g;
    public static C8482x42 h;
    public static HashSet i;
    public static long j;
    public static F82 k;
    public static boolean l;
    public static long m;
    public static final MF2 n;
    public static final M92 o;
    public static final C7866uc0 p;
    public static F82 q;
    public static volatile long r;
    public static final List s;
    public static long t;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, N32] */
    static {
        M92 b2 = AbstractC8066vP2.b(new C8728y32(false, false, null, H30.N, M30.N, 0L, false, new B42(0, 0), 0L));
        d = b2;
        e = new ME1(b2);
        g = new C7728u32();
        i = new HashSet();
        n = AbstractC9086zU2.b(System.nanoTime());
        o = AbstractC8066vP2.b(0);
        p = new C7866uc0(3);
        s = TK.m("snakes_roll", "snakes_status");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004b A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #0 {all -> 0x0053, blocks: (B:11:0x0047, B:13:0x004b, B:15:0x004f, B:16:0x0055), top: B:10:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(boolean z, CS cs) {
        K32 k32;
        int i2;
        C4625he1 c4625he1;
        try {
            if (cs instanceof K32) {
                K32 k322 = (K32) cs;
                int i3 = k322.T;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    k322.T = i3 - Integer.MIN_VALUE;
                    k32 = k322;
                    Object obj = k32.S;
                    Object obj2 = EnumC7579tT.N;
                    i2 = k32.T;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he12 = c;
                        k32.R = c4625he12;
                        k32.Q = z;
                        k32.T = 1;
                        if (c4625he12.d(k32, null) != obj2) {
                            c4625he1 = c4625he12;
                        }
                        return obj2;
                    }
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = k32.Q;
                    c4625he1 = k32.R;
                    LX2.c(obj);
                    if (l != z) {
                        l = z;
                        a.i();
                    }
                    obj2 = C0589Fq2.a;
                    c4625he1.f(null);
                    return obj2;
                }
            }
            if (l != z) {
            }
            obj2 = C0589Fq2.a;
            c4625he1.f(null);
            return obj2;
        } catch (Throwable th) {
            c4625he1.f(null);
            throw th;
        }
        k32 = new DS(cs);
        Object obj3 = k32.S;
        Object obj22 = EnumC7579tT.N;
        i2 = k32.T;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [vd2, Jf0] */
    public static void b() {
        F82 f82 = k;
        if (f82 == null || !f82.c()) {
            k = KX2.d(b, null, 0, new AbstractC8122vd2(2, null), 3);
        }
    }

    public static void e(InterfaceC0543Ff0 interfaceC0543Ff0) {
        KX2.d(b, null, 0, new E32(interfaceC0543Ff0, null), 3);
    }

    public static Object g(DS ds) {
        C42 c42 = f;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (c42 == null) {
            return c0589Fq2;
        }
        Object h2 = KX2.h(AbstractC7349sY.b, new G32(c42, g, null), ds);
        return h2 == EnumC7579tT.N ? h2 : c0589Fq2;
    }

    public static ArrayList l(int i2) {
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        while (i3 < i2) {
            arrayList.add(i3 == 0 ? new C5824mR1(1) : new C5824mR1(2));
            i3++;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b7 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:12:0x0033, B:13:0x00ad, B:15:0x00b7, B:16:0x00c5), top: B:11:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f A[Catch: all -> 0x00d6, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d6, blocks: (B:28:0x0075, B:32:0x007f), top: B:27:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r10v15, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, CS cs) {
        B32 b32;
        int i2;
        C4625he1 c4625he1;
        N32 n32;
        InterfaceC3872ee1 interfaceC3872ee1;
        N32 n322;
        C42 c42;
        C5057jN1 c5057jN1;
        try {
            if (cs instanceof B32) {
                b32 = (B32) cs;
                int i3 = b32.V;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    b32.V = i3 - Integer.MIN_VALUE;
                    Object obj = b32.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = b32.V;
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    if (i2 != 0) {
                        LX2.c(obj);
                        if (((C8728y32) d.getValue()).a) {
                            return c0589Fq2;
                        }
                        b32.Q = this;
                        b32.R = context;
                        c4625he1 = c;
                        b32.S = c4625he1;
                        b32.V = 1;
                        if (c4625he1.d(b32, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        n32 = this;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c42 = (C42) b32.S;
                            interfaceC3872ee1 = (InterfaceC3872ee1) b32.R;
                            n322 = b32.Q;
                            try {
                                LX2.c(obj);
                                C7728u32 c7728u32 = (C7728u32) obj;
                                f = c42;
                                g = c7728u32;
                                c5057jN1 = c7728u32.a;
                                if (c5057jN1 != null) {
                                    h = C7363sb1.s(c5057jN1.a, c5057jN1.b);
                                    j = c5057jN1.c;
                                }
                                a.i();
                                ((C4625he1) interfaceC3872ee1).f(null);
                                n322.getClass();
                                b();
                                return c0589Fq2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        ?? r10 = (InterfaceC3872ee1) b32.S;
                        Context context2 = (Context) b32.R;
                        n32 = b32.Q;
                        LX2.c(obj);
                        c4625he1 = r10;
                        context = context2;
                    }
                    if (f == null) {
                        c4625he1.f(null);
                        return c0589Fq2;
                    }
                    C42 c422 = new C42(new File(context.getApplicationContext().getFilesDir(), "snakes.json"));
                    LV lv = AbstractC7349sY.b;
                    C32 c32 = new C32(c422, null);
                    b32.Q = n32;
                    b32.R = c4625he1;
                    b32.S = c422;
                    b32.V = 2;
                    Object h2 = KX2.h(lv, c32, b32);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee1 = c4625he1;
                    n322 = n32;
                    obj = h2;
                    c42 = c422;
                    C7728u32 c7728u322 = (C7728u32) obj;
                    f = c42;
                    g = c7728u322;
                    c5057jN1 = c7728u322.a;
                    if (c5057jN1 != null) {
                    }
                    a.i();
                    ((C4625he1) interfaceC3872ee1).f(null);
                    n322.getClass();
                    b();
                    return c0589Fq2;
                }
            }
            if (f == null) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee1 = c4625he1;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        b32 = new B32(this, cs);
        Object obj2 = b32.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = b32.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:11:0x0043, B:13:0x0049, B:14:0x0053), top: B:10:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs) {
        D32 d32;
        int i2;
        C4625he1 c4625he1;
        try {
            if (cs instanceof D32) {
                d32 = (D32) cs;
                int i3 = d32.T;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    d32.T = i3 - Integer.MIN_VALUE;
                    Object obj = d32.R;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = d32.T;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he12 = c;
                        d32.Q = c4625he12;
                        d32.T = 1;
                        if (c4625he12.d(d32, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4625he1 = c4625he12;
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4625he1 = d32.Q;
                        LX2.c(obj);
                    }
                    if (g.a == null) {
                        h = null;
                        a.i();
                    }
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    c4625he1.f(null);
                    return c0589Fq2;
                }
            }
            if (g.a == null) {
            }
            C0589Fq2 c0589Fq22 = C0589Fq2.a;
            c4625he1.f(null);
            return c0589Fq22;
        } catch (Throwable th) {
            c4625he1.f(null);
            throw th;
        }
        d32 = new D32(this, cs);
        Object obj2 = d32.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = d32.T;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f A[Catch: all -> 0x00aa, TryCatch #1 {all -> 0x00aa, blocks: (B:26:0x0057, B:28:0x005f, B:29:0x0067), top: B:25:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r2v8, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(int i2, CS cs) {
        F32 f32;
        EnumC7579tT enumC7579tT;
        int i3;
        C4625he1 c4625he1;
        Throwable th;
        InterfaceC3872ee1 interfaceC3872ee1;
        F82 f82;
        try {
            if (cs instanceof F32) {
                f32 = (F32) cs;
                int i4 = f32.U;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    f32.U = i4 - Integer.MIN_VALUE;
                    Object obj = f32.S;
                    enumC7579tT = EnumC7579tT.N;
                    i3 = f32.U;
                    N32 n32 = a;
                    if (i3 != 0) {
                        LX2.c(obj);
                        c4625he1 = c;
                        f32.R = c4625he1;
                        f32.Q = i2;
                        f32.U = 1;
                        if (c4625he1.d(f32, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = f32.R;
                            try {
                                LX2.c(obj);
                                n32.i();
                                A42 a42 = h.a;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return a42;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        i2 = f32.Q;
                        ?? r2 = f32.R;
                        LX2.c(obj);
                        c4625he1 = r2;
                    }
                    int l2 = BU2.l(i2, 2, 4);
                    f82 = k;
                    if (f82 != null) {
                        f82.g(null);
                    }
                    l = false;
                    p.c();
                    long currentTimeMillis = System.currentTimeMillis();
                    C7728u32 c7728u32 = g;
                    H30 h30 = H30.N;
                    g = C7728u32.a(c7728u32, new C5057jN1(l2, currentTimeMillis, h30));
                    h = C7363sb1.s(l2, h30);
                    i = new HashSet();
                    j = currentTimeMillis;
                    f32.R = c4625he1;
                    f32.U = 2;
                    if (g(f32) != enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee1 = c4625he1;
                    n32.i();
                    A42 a422 = h.a;
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return a422;
                }
            }
            int l22 = BU2.l(i2, 2, 4);
            f82 = k;
            if (f82 != null) {
            }
            l = false;
            p.c();
            long currentTimeMillis2 = System.currentTimeMillis();
            C7728u32 c7728u322 = g;
            H30 h302 = H30.N;
            g = C7728u32.a(c7728u322, new C5057jN1(l22, currentTimeMillis2, h302));
            h = C7363sb1.s(l22, h302);
            i = new HashSet();
            j = currentTimeMillis2;
            f32.R = c4625he1;
            f32.U = 2;
            if (g(f32) != enumC7579tT) {
            }
        } catch (Throwable th3) {
            C4625he1 c4625he12 = c4625he1;
            th = th3;
            interfaceC3872ee1 = c4625he12;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        f32 = new F32(this, cs);
        Object obj2 = f32.S;
        enumC7579tT = EnumC7579tT.N;
        i3 = f32.U;
        N32 n322 = a;
        if (i3 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(C5057jN1 c5057jN1, C8482x42 c8482x42, int i2, boolean z, CS cs) {
        H32 h32;
        int i3;
        C7728u32 a2;
        N32 n32;
        A42 a42;
        C3857ea2 c3857ea2;
        if (cs instanceof H32) {
            h32 = (H32) cs;
            int i4 = h32.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                h32.W = i4 - Integer.MIN_VALUE;
                Object obj = h32.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i3 = h32.W;
                if (i3 != 0) {
                    LX2.c(obj);
                    A42 a422 = c8482x42.a;
                    AbstractC4465h03 f2 = C7363sb1.f(a422, i2, null);
                    C7732u42 c7732u42 = f2 instanceof C7732u42 ? (C7732u42) f2 : null;
                    if (c7732u42 == null) {
                        return new C8228w32(3);
                    }
                    ArrayList e0 = SK.e0(new Integer(i2), c5057jN1.b);
                    List list = c8482x42.b;
                    if (z) {
                        i.add(new Integer(list.size()));
                    }
                    C3857ea2 c3857ea22 = c7732u42.a;
                    h = new C8482x42(c3857ea22.j, SK.e0(c3857ea22, list), true);
                    if (c3857ea22.i) {
                        C7728u32 c7728u32 = g;
                        B42 b42 = c7728u32.b;
                        B42 b422 = new B42(b42.a + 1, b42.b + (c3857ea22.a == 0 ? 1 : 0));
                        c7728u32.getClass();
                        a2 = new C7728u32(null, b422);
                    } else {
                        a2 = C7728u32.a(g, new C5057jN1(c5057jN1.a, c5057jN1.c, e0));
                    }
                    g = a2;
                    h32.Q = this;
                    h32.R = a422;
                    h32.S = c3857ea22;
                    h32.T = z;
                    h32.W = 1;
                    if (g(h32) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    n32 = this;
                    a42 = a422;
                    c3857ea2 = c3857ea22;
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = h32.T;
                    c3857ea2 = h32.S;
                    a42 = h32.R;
                    n32 = h32.Q;
                    LX2.c(obj);
                }
                n32.i();
                return new C7978v32(c3857ea2, a42, l(a42.a), z);
            }
        }
        h32 = new H32(this, cs);
        Object obj2 = h32.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = h32.W;
        if (i3 != 0) {
        }
        n32.i();
        return new C7978v32(c3857ea2, a42, l(a42.a), z);
    }

    public final synchronized void i() {
        m++;
        C8482x42 c8482x42 = h;
        M92 m92 = d;
        boolean z = g.a != null;
        A42 a42 = c8482x42 != null ? c8482x42.a : null;
        List list = c8482x42 != null ? c8482x42.b : null;
        if (list == null) {
            list = H30.N;
        }
        C8728y32 c8728y32 = new C8728y32(true, z, a42, list, SK.t0(i), j, l, g.b, m);
        m92.getClass();
        m92.j(null, c8728y32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005b A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:26:0x0051, B:29:0x005b, B:31:0x005f, B:32:0x0067), top: B:25:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r2v8, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(CS cs) {
        I32 i32;
        int i2;
        C4625he1 c4625he1;
        InterfaceC3872ee1 interfaceC3872ee1;
        Throwable th;
        try {
            if (cs instanceof I32) {
                i32 = (I32) cs;
                int i3 = i32.T;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    i32.T = i3 - Integer.MIN_VALUE;
                    Object obj = i32.R;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = i32.T;
                    N32 n32 = a;
                    boolean z = true;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c4625he1 = c;
                        i32.Q = c4625he1;
                        i32.T = 1;
                        if (c4625he1.d(i32, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = i32.Q;
                            try {
                                LX2.c(obj);
                                n32.i();
                                Boolean valueOf = Boolean.valueOf(z);
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return valueOf;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        ?? r2 = i32.Q;
                        LX2.c(obj);
                        c4625he1 = r2;
                    }
                    if (g.a != null) {
                        interfaceC3872ee1 = c4625he1;
                        z = false;
                        Boolean valueOf2 = Boolean.valueOf(z);
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return valueOf2;
                    }
                    F82 f82 = k;
                    if (f82 != null) {
                        f82.g(null);
                    }
                    l = false;
                    p.c();
                    g = C7728u32.a(g, null);
                    h = null;
                    i32.Q = c4625he1;
                    i32.T = 2;
                    if (g(i32) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee1 = c4625he1;
                    n32.i();
                    Boolean valueOf22 = Boolean.valueOf(z);
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return valueOf22;
                }
            }
            if (g.a != null) {
            }
        } catch (Throwable th3) {
            interfaceC3872ee1 = c4625he1;
            th = th3;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        i32 = new I32(this, cs);
        Object obj2 = i32.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = i32.T;
        N32 n322 = a;
        boolean z2 = true;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006d A[Catch: all -> 0x0073, TryCatch #1 {all -> 0x0073, blocks: (B:46:0x0067, B:48:0x006d, B:49:0x0077, B:51:0x007b, B:52:0x0081, B:54:0x0089, B:55:0x0090, B:57:0x0096, B:58:0x009c), top: B:45:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0077 A[Catch: all -> 0x0073, TryCatch #1 {all -> 0x0073, blocks: (B:46:0x0067, B:48:0x006d, B:49:0x0077, B:51:0x007b, B:52:0x0081, B:54:0x0089, B:55:0x0090, B:57:0x0096, B:58:0x009c), top: B:45:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v18, types: [ee1] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v21, types: [ee1] */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(EnumC8978z32 enumC8978z32, boolean z, CS cs) {
        J32 j32;
        int i2;
        C4625he1 c4625he1;
        boolean z2;
        N32 n32;
        ?? r13;
        C5057jN1 c5057jN1;
        N32 n322;
        EnumC8978z32 enumC8978z322;
        AbstractC8478x32 c8228w32;
        try {
            if (cs instanceof J32) {
                j32 = (J32) cs;
                int i3 = j32.W;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    j32.W = i3 - Integer.MIN_VALUE;
                    J32 j322 = j32;
                    Object obj = j322.U;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = j322.W;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c4625he1 = c;
                        j322.Q = this;
                        j322.R = enumC8978z32;
                        j322.S = c4625he1;
                        j322.T = z;
                        j322.W = 1;
                        if (c4625he1.d(j322, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z2 = z;
                        n32 = this;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r13 = j322.S;
                            enumC8978z322 = j322.R;
                            n322 = j322.Q;
                            try {
                                LX2.c(obj);
                                r13 = r13;
                                AbstractC8478x32 abstractC8478x32 = (AbstractC8478x32) obj;
                                c4625he1 = r13;
                                enumC8978z32 = enumC8978z322;
                                n32 = n322;
                                c8228w32 = abstractC8478x32;
                                c4625he1.f(null);
                                if (c8228w32 instanceof C7978v32) {
                                    if (enumC8978z32 == EnumC8978z32.N) {
                                        try {
                                            C5520lE c5520lE = C5520lE.a;
                                            InterfaceC0439Ef0 interfaceC0439Ef0 = C5520lE.y;
                                            if (interfaceC0439Ef0 != null) {
                                                interfaceC0439Ef0.a();
                                            }
                                        } catch (Throwable unused) {
                                        }
                                        n32.n((C7978v32) c8228w32);
                                    } else {
                                        p.c();
                                    }
                                    n32.getClass();
                                    long currentTimeMillis = System.currentTimeMillis();
                                    if (currentTimeMillis - t >= 60000) {
                                        t = currentTimeMillis;
                                        try {
                                            C0261Cm2 c0261Cm2 = C0261Cm2.a;
                                            C0261Cm2.a(s);
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    b();
                                }
                                return c8228w32;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) r13).f(null);
                                throw th;
                            }
                        }
                        boolean z3 = j322.T;
                        ?? r132 = j322.S;
                        EnumC8978z32 enumC8978z323 = j322.R;
                        N32 n323 = j322.Q;
                        LX2.c(obj);
                        c4625he1 = r132;
                        z2 = z3;
                        enumC8978z32 = enumC8978z323;
                        n32 = n323;
                    }
                    c5057jN1 = g.a;
                    if (c5057jN1 != null) {
                        c8228w32 = new C8228w32(1);
                    } else {
                        C8482x42 c8482x42 = h;
                        if (c8482x42 == null) {
                            c8228w32 = new C8228w32(1);
                        } else if (c8482x42.a.b()) {
                            c8228w32 = new C8228w32(3);
                        } else if (c8482x42.a.c != 0) {
                            c8228w32 = new C8228w32(2);
                        } else {
                            N32 n324 = a;
                            int g2 = n.g(1, 7);
                            j322.Q = n32;
                            j322.R = enumC8978z32;
                            j322.S = c4625he1;
                            j322.W = 2;
                            Object h2 = n324.h(c5057jN1, c8482x42, g2, z2, j322);
                            if (h2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            n322 = n32;
                            enumC8978z322 = enumC8978z32;
                            r13 = c4625he1;
                            obj = h2;
                            AbstractC8478x32 abstractC8478x322 = (AbstractC8478x32) obj;
                            c4625he1 = r13;
                            enumC8978z32 = enumC8978z322;
                            n32 = n322;
                            c8228w32 = abstractC8478x322;
                        }
                    }
                    c4625he1.f(null);
                    if (c8228w32 instanceof C7978v32) {
                    }
                    return c8228w32;
                }
            }
            c5057jN1 = g.a;
            if (c5057jN1 != null) {
            }
            c4625he1.f(null);
            if (c8228w32 instanceof C7978v32) {
            }
            return c8228w32;
        } catch (Throwable th2) {
            th = th2;
            r13 = c4625he1;
            ((C4625he1) r13).f(null);
            throw th;
        }
        j32 = new J32(this, cs);
        J32 j3222 = j32;
        Object obj2 = j3222.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = j3222.W;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(CS cs) {
        M32 m32;
        int i2;
        C4625he1 c4625he1;
        try {
            if (cs instanceof M32) {
                m32 = (M32) cs;
                int i3 = m32.T;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    m32.T = i3 - Integer.MIN_VALUE;
                    Object obj = m32.R;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = m32.T;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he12 = c;
                        m32.Q = c4625he12;
                        m32.T = 1;
                        if (c4625he12.d(m32, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4625he1 = c4625he12;
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4625he1 = m32.Q;
                        LX2.c(obj);
                    }
                    return (C8728y32) d.getValue();
                }
            }
            return (C8728y32) d.getValue();
        } finally {
            c4625he1.f(null);
        }
        m32 = new M32(this, cs);
        Object obj2 = m32.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = m32.T;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [vd2, Jf0] */
    public final void n(C7978v32 c7978v32) {
        p.a(c7978v32.a, c7978v32.b, c7978v32.c, c7978v32.d);
        synchronized (this) {
            r = System.nanoTime();
            F82 f82 = q;
            if (f82 == null || !f82.c()) {
                q = KX2.d(b, null, 0, new AbstractC8122vd2(2, null), 3);
            }
        }
    }
}
