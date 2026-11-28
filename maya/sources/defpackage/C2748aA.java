package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: aA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2748aA {
    public static final C2748aA a = new Object();
    public static final EnumC2999bA b = EnumC2999bA.V;
    public static volatile C8429ws c = C8429ws.V;
    public static volatile long d = 900;
    public static final AS e = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public static final C4625he1 f = SN2.a();
    public static final MF2 g = AbstractC9086zU2.b(System.nanoTime());
    public static final M92 h;
    public static final ME1 i;
    public static C7007rB j;
    public static C0414Dz k;
    public static boolean l;
    public static KY1 m;
    public static KY1 n;
    public static int o;
    public static LY1 p;
    public static long q;
    public static long r;
    public static long s;
    public static F82 t;
    public static final M92 u;
    public static final CB v;
    public static F82 w;
    public static volatile long x;

    /* JADX WARN: Type inference failed for: r0v0, types: [aA, java.lang.Object] */
    static {
        M92 b2 = AbstractC8066vP2.b(new C0830Hz(false, null, 0, EnumC2999bA.U, false, null, null, -1, null, 0, 0, 0L));
        h = b2;
        i = new ME1(b2);
        k = new C0414Dz();
        o = -1;
        r = 1L;
        u = AbstractC8066vP2.b(0);
        v = new CB();
    }

    public static Object d(DS ds) {
        C7007rB c7007rB = j;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (c7007rB == null) {
            return c0589Fq2;
        }
        Object h2 = KX2.h(AbstractC7349sY.b, new C1349Mz(c7007rB, k, null), ds);
        return h2 == EnumC7579tT.N ? h2 : c0589Fq2;
    }

    public static void e() {
        KY1 ky1;
        long j2 = s + 1;
        s = j2;
        boolean z = j != null;
        C0414Dz c0414Dz = k;
        C6758qB c6758qB = c0414Dz.c;
        boolean z2 = l;
        KY1 ky12 = m;
        KY1 ky13 = n;
        if (c6758qB != null) {
            if (c6758qB.h == o) {
                ky1 = ky13;
                C0830Hz c0830Hz = new C0830Hz(z, c6758qB, c0414Dz.b, c0414Dz.a, z2, ky12, ky1, o, p, c0414Dz.d, c0414Dz.e, j2);
                M92 m92 = h;
                m92.getClass();
                m92.j(null, c0830Hz);
            }
        }
        ky1 = null;
        C0830Hz c0830Hz2 = new C0830Hz(z, c6758qB, c0414Dz.b, c0414Dz.a, z2, ky12, ky1, o, p, c0414Dz.d, c0414Dz.e, j2);
        M92 m922 = h;
        m922.getClass();
        m922.j(null, c0830Hz2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [vd2, Jf0] */
    public static void k() {
        F82 f82 = t;
        if (f82 == null || !f82.c()) {
            t = KX2.d(e, null, 0, new AbstractC8122vd2(2, null), 3);
        }
    }

    public static Object n(CS cs) {
        Object d2;
        long currentTimeMillis = q - System.currentTimeMillis();
        return (currentTimeMillis <= 0 || (d2 = AbstractC4040fJ2.d(currentTimeMillis + ((long) 250), cs)) != EnumC7579tT.N) ? C0589Fq2.a : d2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C2752aB c2752aB, int i2, boolean z, CS cs) {
        C0934Iz c0934Iz;
        int i3;
        C2748aA c2748aA;
        int i4;
        int i5;
        long j2;
        EnumC2999bA enumC2999bA;
        int i6;
        C6758qB c6758qB;
        int i7;
        if (cs instanceof C0934Iz) {
            c0934Iz = (C0934Iz) cs;
            int i8 = c0934Iz.T;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c0934Iz.T = i8 - Integer.MIN_VALUE;
                Object obj = c0934Iz.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i3 = c0934Iz.T;
                if (i3 != 0) {
                    LX2.c(obj);
                    long j3 = r;
                    r = 1 + j3;
                    MY1 my1 = c2752aB.b;
                    KY1 ky1 = my1.b;
                    XO xo = c2752aB.c;
                    LY1 ly1 = new LY1(j3, i2, ky1, (ArrayList) ((List) xo.g), (ArrayList) ((List) xo.h), (ArrayList) ((List) xo.e), (ArrayList) ((List) xo.f), my1, z, (List) xo.i);
                    p = ly1;
                    q = ly1.a() + System.currentTimeMillis();
                    n = null;
                    o = -1;
                    C0414Dz a2 = C0414Dz.a(k, null, 0, c2752aB.a, 0, 0, 0L, 59);
                    C6758qB c6758qB2 = c2752aB.a;
                    if (c6758qB2.b()) {
                        if (c6758qB2.g == k.b) {
                            i5 = a2.d + 1;
                            i4 = 0;
                            j2 = 0;
                            enumC2999bA = null;
                            i6 = 0;
                            c6758qB = null;
                            i7 = 55;
                        } else {
                            i4 = a2.e + 1;
                            i5 = 0;
                            j2 = 0;
                            enumC2999bA = null;
                            i6 = 0;
                            c6758qB = null;
                            i7 = 47;
                        }
                        a2 = C0414Dz.a(a2, enumC2999bA, i6, c6758qB, i5, i4, j2, i7);
                    }
                    k = a2;
                    c0934Iz.Q = this;
                    c0934Iz.T = 1;
                    if (d(c0934Iz) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2748aA = this;
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c2748aA = c0934Iz.Q;
                    LX2.c(obj);
                }
                c2748aA.getClass();
                e();
                return C0589Fq2.a;
            }
        }
        c0934Iz = new C0934Iz(this, cs);
        Object obj2 = c0934Iz.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = c0934Iz.T;
        if (i3 != 0) {
        }
        c2748aA.getClass();
        e();
        return C0589Fq2.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f A[Catch: all -> 0x00c2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00c2, blocks: (B:25:0x0075, B:29:0x007f), top: B:24:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r10v12, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, CS cs) {
        C1038Jz c1038Jz;
        int i2;
        C4625he1 c4625he1;
        C2748aA c2748aA;
        InterfaceC3872ee1 interfaceC3872ee1;
        C2748aA c2748aA2;
        C7007rB c7007rB;
        try {
            if (cs instanceof C1038Jz) {
                c1038Jz = (C1038Jz) cs;
                int i3 = c1038Jz.V;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c1038Jz.V = i3 - Integer.MIN_VALUE;
                    Object obj = c1038Jz.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = c1038Jz.V;
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    if (i2 != 0) {
                        LX2.c(obj);
                        if (((C0830Hz) h.getValue()).a) {
                            return c0589Fq2;
                        }
                        c1038Jz.Q = this;
                        c1038Jz.R = context;
                        c4625he1 = f;
                        c1038Jz.S = c4625he1;
                        c1038Jz.V = 1;
                        if (c4625he1.d(c1038Jz, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c2748aA = this;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c7007rB = (C7007rB) c1038Jz.S;
                            interfaceC3872ee1 = (InterfaceC3872ee1) c1038Jz.R;
                            c2748aA2 = c1038Jz.Q;
                            try {
                                LX2.c(obj);
                                k = (C0414Dz) obj;
                                j = c7007rB;
                                e();
                                ((C4625he1) interfaceC3872ee1).f(null);
                                c2748aA2.getClass();
                                k();
                                return c0589Fq2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        ?? r10 = (InterfaceC3872ee1) c1038Jz.S;
                        Context context2 = (Context) c1038Jz.R;
                        c2748aA = c1038Jz.Q;
                        LX2.c(obj);
                        c4625he1 = r10;
                        context = context2;
                    }
                    if (j == null) {
                        c4625he1.f(null);
                        return c0589Fq2;
                    }
                    C7007rB c7007rB2 = new C7007rB(new File(context.getApplicationContext().getFilesDir(), "carrom.json"));
                    LV lv = AbstractC7349sY.b;
                    C1142Kz c1142Kz = new C1142Kz(c7007rB2, null);
                    c1038Jz.Q = c2748aA;
                    c1038Jz.R = c4625he1;
                    c1038Jz.S = c7007rB2;
                    c1038Jz.V = 2;
                    Object h2 = KX2.h(lv, c1142Kz, c1038Jz);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee1 = c4625he1;
                    c2748aA2 = c2748aA;
                    obj = h2;
                    c7007rB = c7007rB2;
                    k = (C0414Dz) obj;
                    j = c7007rB;
                    e();
                    ((C4625he1) interfaceC3872ee1).f(null);
                    c2748aA2.getClass();
                    k();
                    return c0589Fq2;
                }
            }
            if (j == null) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee1 = c4625he1;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        c1038Jz = new C1038Jz(this, cs);
        Object obj2 = c1038Jz.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c1038Jz.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[Catch: all -> 0x00d5, TryCatch #0 {all -> 0x00d5, blocks: (B:25:0x006d, B:27:0x0071, B:28:0x0077, B:30:0x0081, B:31:0x0083), top: B:24:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081 A[Catch: all -> 0x00d5, TryCatch #0 {all -> 0x00d5, blocks: (B:25:0x006d, B:27:0x0071, B:28:0x0077, B:30:0x0081, B:31:0x0083), top: B:24:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(EnumC2999bA enumC2999bA, Boolean bool, CS cs) {
        C1245Lz c1245Lz;
        EnumC7579tT enumC7579tT;
        int i2;
        EnumC2999bA enumC2999bA2;
        Boolean bool2;
        C4625he1 c4625he1;
        C2748aA c2748aA;
        InterfaceC3872ee1 interfaceC3872ee1;
        F82 f82;
        C2748aA c2748aA2;
        try {
            if (cs instanceof C1245Lz) {
                c1245Lz = (C1245Lz) cs;
                int i3 = c1245Lz.W;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c1245Lz.W = i3 - Integer.MIN_VALUE;
                    Object obj = c1245Lz.U;
                    enumC7579tT = EnumC7579tT.N;
                    i2 = c1245Lz.W;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c1245Lz.Q = this;
                        enumC2999bA2 = enumC2999bA;
                        c1245Lz.R = enumC2999bA2;
                        bool2 = bool;
                        c1245Lz.S = bool2;
                        c4625he1 = f;
                        c1245Lz.T = c4625he1;
                        c1245Lz.W = 1;
                        if (c4625he1.d(c1245Lz, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c2748aA = this;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = (InterfaceC3872ee1) c1245Lz.R;
                            c2748aA2 = c1245Lz.Q;
                            try {
                                LX2.c(obj);
                                e();
                                ((C4625he1) interfaceC3872ee1).f(null);
                                c2748aA2.getClass();
                                k();
                                return h.getValue();
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        C4625he1 c4625he12 = c1245Lz.T;
                        Boolean bool3 = c1245Lz.S;
                        EnumC2999bA enumC2999bA3 = (EnumC2999bA) c1245Lz.R;
                        c2748aA = c1245Lz.Q;
                        LX2.c(obj);
                        enumC2999bA2 = enumC2999bA3;
                        c4625he1 = c4625he12;
                        bool2 = bool3;
                    }
                    f82 = t;
                    if (f82 != null) {
                        f82.g(null);
                    }
                    boolean b2 = TX2.b(bool2, Boolean.FALSE);
                    C0414Dz c0414Dz = k;
                    if (enumC2999bA2 == null) {
                        enumC2999bA2 = c0414Dz.a;
                    }
                    EnumC2999bA enumC2999bA4 = enumC2999bA2;
                    List list = C3504dB.a;
                    k = C0414Dz.a(c0414Dz, enumC2999bA4, b2 ? 1 : 0, C3504dB.b(), 0, 0, System.currentTimeMillis(), 24);
                    l = false;
                    m = null;
                    n = null;
                    o = -1;
                    p = null;
                    q = 0L;
                    v.c();
                    c1245Lz.Q = c2748aA;
                    c1245Lz.R = c4625he1;
                    c1245Lz.S = null;
                    c1245Lz.T = null;
                    c1245Lz.W = 2;
                    if (d(c1245Lz) != enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee1 = c4625he1;
                    c2748aA2 = c2748aA;
                    e();
                    ((C4625he1) interfaceC3872ee1).f(null);
                    c2748aA2.getClass();
                    k();
                    return h.getValue();
                }
            }
            f82 = t;
            if (f82 != null) {
            }
            boolean b22 = TX2.b(bool2, Boolean.FALSE);
            C0414Dz c0414Dz2 = k;
            if (enumC2999bA2 == null) {
            }
            EnumC2999bA enumC2999bA42 = enumC2999bA2;
            List list2 = C3504dB.a;
            k = C0414Dz.a(c0414Dz2, enumC2999bA42, b22 ? 1 : 0, C3504dB.b(), 0, 0, System.currentTimeMillis(), 24);
            l = false;
            m = null;
            n = null;
            o = -1;
            p = null;
            q = 0L;
            v.c();
            c1245Lz.Q = c2748aA;
            c1245Lz.R = c4625he1;
            c1245Lz.S = null;
            c1245Lz.T = null;
            c1245Lz.W = 2;
            if (d(c1245Lz) != enumC7579tT) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee1 = c4625he1;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        c1245Lz = new C1245Lz(this, cs);
        Object obj2 = c1245Lz.U;
        enumC7579tT = EnumC7579tT.N;
        i2 = c1245Lz.W;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006b A[Catch: all -> 0x00ab, TryCatch #1 {all -> 0x00ab, blocks: (B:26:0x0056, B:29:0x0060, B:32:0x0067, B:34:0x006b, B:35:0x0071), top: B:25:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        C1453Nz c1453Nz;
        EnumC7579tT enumC7579tT;
        int i2;
        InterfaceC3872ee1 interfaceC3872ee1;
        InterfaceC3872ee1 interfaceC3872ee12;
        C6758qB c6758qB;
        F82 f82;
        try {
            if (cs instanceof C1453Nz) {
                c1453Nz = (C1453Nz) cs;
                int i3 = c1453Nz.T;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c1453Nz.T = i3 - Integer.MIN_VALUE;
                    Object obj = c1453Nz.R;
                    enumC7579tT = EnumC7579tT.N;
                    i2 = c1453Nz.T;
                    boolean z = true;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he1 = f;
                        c1453Nz.Q = c4625he1;
                        c1453Nz.T = 1;
                        if (c4625he1.d(c1453Nz, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee1 = c4625he1;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee12 = c1453Nz.Q;
                            try {
                                LX2.c(obj);
                                e();
                                Boolean valueOf = Boolean.valueOf(z);
                                ((C4625he1) interfaceC3872ee12).f(null);
                                return valueOf;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                throw th;
                            }
                        }
                        interfaceC3872ee1 = c1453Nz.Q;
                        LX2.c(obj);
                    }
                    c6758qB = k.c;
                    if (c6758qB != null && !c6758qB.b()) {
                        f82 = t;
                        if (f82 != null) {
                            f82.g(null);
                        }
                        C0414Dz c0414Dz = k;
                        k = C0414Dz.a(c0414Dz, null, 0, null, 0, c0414Dz.e + 1, 0L, 43);
                        l = false;
                        m = null;
                        n = null;
                        p = null;
                        v.c();
                        c1453Nz.Q = interfaceC3872ee1;
                        c1453Nz.T = 2;
                        if (d(c1453Nz) != enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee12 = interfaceC3872ee1;
                        e();
                        Boolean valueOf2 = Boolean.valueOf(z);
                        ((C4625he1) interfaceC3872ee12).f(null);
                        return valueOf2;
                    }
                    interfaceC3872ee12 = interfaceC3872ee1;
                    z = false;
                    Boolean valueOf22 = Boolean.valueOf(z);
                    ((C4625he1) interfaceC3872ee12).f(null);
                    return valueOf22;
                }
            }
            c6758qB = k.c;
            if (c6758qB != null) {
                f82 = t;
                if (f82 != null) {
                }
                C0414Dz c0414Dz2 = k;
                k = C0414Dz.a(c0414Dz2, null, 0, null, 0, c0414Dz2.e + 1, 0L, 43);
                l = false;
                m = null;
                n = null;
                p = null;
                v.c();
                c1453Nz.Q = interfaceC3872ee1;
                c1453Nz.T = 2;
                if (d(c1453Nz) != enumC7579tT) {
                }
            }
            interfaceC3872ee12 = interfaceC3872ee1;
            z = false;
            Boolean valueOf222 = Boolean.valueOf(z);
            ((C4625he1) interfaceC3872ee12).f(null);
            return valueOf222;
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee12 = interfaceC3872ee1;
            ((C4625he1) interfaceC3872ee12).f(null);
            throw th;
        }
        c1453Nz = new C1453Nz(this, cs);
        Object obj2 = c1453Nz.R;
        enumC7579tT = EnumC7579tT.N;
        i2 = c1453Nz.T;
        boolean z2 = true;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(boolean z, CS cs) {
        C1557Oz c1557Oz;
        int i2;
        C4625he1 c4625he1;
        try {
            if (cs instanceof C1557Oz) {
                c1557Oz = (C1557Oz) cs;
                int i3 = c1557Oz.U;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c1557Oz.U = i3 - Integer.MIN_VALUE;
                    Object obj = c1557Oz.S;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = c1557Oz.U;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he12 = f;
                        c1557Oz.R = c4625he12;
                        c1557Oz.Q = z;
                        c1557Oz.U = 1;
                        if (c4625he12.d(c1557Oz, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4625he1 = c4625he12;
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z = c1557Oz.Q;
                        c4625he1 = c1557Oz.R;
                        LX2.c(obj);
                    }
                    l = z;
                    e();
                    return C0589Fq2.a;
                }
            }
            l = z;
            e();
            return C0589Fq2.a;
        } finally {
            c4625he1.f(null);
        }
        c1557Oz = new C1557Oz(this, cs);
        Object obj2 = c1557Oz.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c1557Oz.U;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r11v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(KY1 ky1, boolean z, boolean z2, CS cs) {
        C1661Pz c1661Pz;
        EnumC7579tT enumC7579tT;
        int i2;
        C2748aA c2748aA;
        boolean z3;
        C4625he1 c4625he1;
        Object j2;
        C2748aA c2748aA2;
        boolean z4;
        C0726Gz c0726Gz;
        try {
            if (cs instanceof C1661Pz) {
                c1661Pz = (C1661Pz) cs;
                int i3 = c1661Pz.X;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c1661Pz.X = i3 - Integer.MIN_VALUE;
                    Object obj = c1661Pz.V;
                    enumC7579tT = EnumC7579tT.N;
                    i2 = c1661Pz.X;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he12 = f;
                        c1661Pz.Q = this;
                        c1661Pz.R = ky1;
                        c1661Pz.S = c4625he12;
                        c1661Pz.T = z;
                        c1661Pz.U = z2;
                        c1661Pz.X = 1;
                        if (c4625he12.d(c1661Pz, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c2748aA = this;
                        z3 = z2;
                        c4625he1 = c4625he12;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z4 = c1661Pz.U;
                            z = c1661Pz.T;
                            InterfaceC3872ee1 interfaceC3872ee1 = (InterfaceC3872ee1) c1661Pz.R;
                            c2748aA2 = c1661Pz.Q;
                            LX2.c(obj);
                            z2 = interfaceC3872ee1;
                            c0726Gz = (C0726Gz) obj;
                            ((C4625he1) z2).f(null);
                            if (c0726Gz.a == 0 && c0726Gz.b != null) {
                                if (!z) {
                                    try {
                                        C5520lE c5520lE = C5520lE.a;
                                        InterfaceC0439Ef0 interfaceC0439Ef0 = C5520lE.y;
                                        if (interfaceC0439Ef0 != null) {
                                            interfaceC0439Ef0.a();
                                        }
                                    } catch (Throwable unused) {
                                    }
                                }
                                if (!z4) {
                                    c2748aA2.m(c0726Gz.b, z ? 3 : 1);
                                }
                                c2748aA2.getClass();
                                k();
                            }
                            return c0726Gz;
                        }
                        boolean z5 = c1661Pz.U;
                        z = c1661Pz.T;
                        C4625he1 c4625he13 = c1661Pz.S;
                        KY1 ky12 = (KY1) c1661Pz.R;
                        c2748aA = c1661Pz.Q;
                        LX2.c(obj);
                        z3 = z5;
                        c4625he1 = c4625he13;
                        ky1 = ky12;
                    }
                    C2748aA c2748aA3 = a;
                    c1661Pz.Q = c2748aA;
                    c1661Pz.R = c4625he1;
                    c1661Pz.S = null;
                    c1661Pz.T = z;
                    c1661Pz.U = z3;
                    c1661Pz.X = 2;
                    j2 = c2748aA3.j(ky1, z, c1661Pz);
                    if (j2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2748aA2 = c2748aA;
                    boolean z6 = z3;
                    obj = j2;
                    z4 = z6;
                    z2 = c4625he1;
                    c0726Gz = (C0726Gz) obj;
                    ((C4625he1) z2).f(null);
                    if (c0726Gz.a == 0) {
                        if (!z) {
                        }
                        if (!z4) {
                        }
                        c2748aA2.getClass();
                        k();
                    }
                    return c0726Gz;
                }
            }
            if (i2 != 0) {
            }
            C2748aA c2748aA32 = a;
            c1661Pz.Q = c2748aA;
            c1661Pz.R = c4625he1;
            c1661Pz.S = null;
            c1661Pz.T = z;
            c1661Pz.U = z3;
            c1661Pz.X = 2;
            j2 = c2748aA32.j(ky1, z, c1661Pz);
            if (j2 != enumC7579tT) {
            }
        } catch (Throwable th) {
            ((C4625he1) z2).f(null);
            throw th;
        }
        c1661Pz = new C1661Pz(this, cs);
        Object obj2 = c1661Pz.V;
        enumC7579tT = EnumC7579tT.N;
        i2 = c1661Pz.X;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0025. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(boolean z, CS cs) {
        C1765Qz c1765Qz;
        C2748aA c2748aA;
        C0830Hz c0830Hz;
        C6758qB c6758qB;
        C2748aA c2748aA2;
        C6758qB c6758qB2;
        C2748aA c2748aA3;
        C2748aA c2748aA4;
        C0310Cz c0310Cz;
        if (cs instanceof C1765Qz) {
            c1765Qz = (C1765Qz) cs;
            int i2 = c1765Qz.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1765Qz.W = i2 - Integer.MIN_VALUE;
                Object obj = c1765Qz.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c1765Qz.W) {
                    case 0:
                        LX2.c(obj);
                        c1765Qz.Q = this;
                        c1765Qz.T = z;
                        c1765Qz.W = 1;
                        if (n(c1765Qz) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c2748aA = this;
                        c0830Hz = (C0830Hz) h.getValue();
                        c6758qB = c0830Hz.b;
                        if (c6758qB != null) {
                            return new C0726Gz(1, null, null, 14);
                        }
                        if (c6758qB.b()) {
                            return new C0726Gz(3, null, null, 14);
                        }
                        if (!c0830Hz.a()) {
                            return new C0726Gz(2, null, null, 14);
                        }
                        c1765Qz.Q = c2748aA;
                        c1765Qz.R = c0830Hz;
                        c1765Qz.S = c6758qB;
                        c1765Qz.T = z;
                        c1765Qz.W = 2;
                        if (c2748aA.g(true, c1765Qz) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c2748aA2 = c2748aA;
                        c6758qB2 = c6758qB;
                        try {
                            RV rv = AbstractC7349sY.a;
                            C1869Rz c1869Rz = new C1869Rz(c6758qB2, c0830Hz, null);
                            c1765Qz.Q = c2748aA2;
                            c1765Qz.R = null;
                            c1765Qz.S = null;
                            c1765Qz.T = z;
                            c1765Qz.W = 3;
                            obj = KX2.h(rv, c1869Rz, c1765Qz);
                            if (obj != enumC7579tT) {
                                return enumC7579tT;
                            }
                            c2748aA4 = c2748aA2;
                            try {
                                c0310Cz = (C0310Cz) obj;
                                c1765Qz.Q = c2748aA4;
                                c1765Qz.R = c0310Cz;
                                c1765Qz.T = z;
                                c1765Qz.W = 4;
                                if (c2748aA4.g(false, c1765Qz) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                if (c0310Cz == null) {
                                    return new C0726Gz(2, null, null, 14);
                                }
                                c1765Qz.Q = null;
                                c1765Qz.R = null;
                                c1765Qz.W = 6;
                                obj = c2748aA4.h(c0310Cz.a, true, z, c1765Qz);
                                return obj == enumC7579tT ? enumC7579tT : obj;
                            } catch (Throwable th) {
                                th = th;
                                c2748aA3 = c2748aA4;
                                c1765Qz.Q = th;
                                c1765Qz.R = null;
                                c1765Qz.S = null;
                                c1765Qz.W = 5;
                                if (c2748aA3.g(false, c1765Qz) == enumC7579tT) {
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c2748aA3 = c2748aA2;
                            c1765Qz.Q = th;
                            c1765Qz.R = null;
                            c1765Qz.S = null;
                            c1765Qz.W = 5;
                            if (c2748aA3.g(false, c1765Qz) == enumC7579tT) {
                            }
                        }
                        break;
                    case 1:
                        z = c1765Qz.T;
                        c2748aA = (C2748aA) c1765Qz.Q;
                        LX2.c(obj);
                        c0830Hz = (C0830Hz) h.getValue();
                        c6758qB = c0830Hz.b;
                        if (c6758qB != null) {
                        }
                        break;
                    case 2:
                        z = c1765Qz.T;
                        c6758qB2 = c1765Qz.S;
                        c0830Hz = (C0830Hz) c1765Qz.R;
                        c2748aA2 = (C2748aA) c1765Qz.Q;
                        LX2.c(obj);
                        RV rv2 = AbstractC7349sY.a;
                        C1869Rz c1869Rz2 = new C1869Rz(c6758qB2, c0830Hz, null);
                        c1765Qz.Q = c2748aA2;
                        c1765Qz.R = null;
                        c1765Qz.S = null;
                        c1765Qz.T = z;
                        c1765Qz.W = 3;
                        obj = KX2.h(rv2, c1869Rz2, c1765Qz);
                        if (obj != enumC7579tT) {
                        }
                        break;
                    case 3:
                        z = c1765Qz.T;
                        c2748aA3 = (C2748aA) c1765Qz.Q;
                        try {
                            LX2.c(obj);
                            c2748aA4 = c2748aA3;
                            c0310Cz = (C0310Cz) obj;
                            c1765Qz.Q = c2748aA4;
                            c1765Qz.R = c0310Cz;
                            c1765Qz.T = z;
                            c1765Qz.W = 4;
                            if (c2748aA4.g(false, c1765Qz) == enumC7579tT) {
                            }
                            if (c0310Cz == null) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            c1765Qz.Q = th;
                            c1765Qz.R = null;
                            c1765Qz.S = null;
                            c1765Qz.W = 5;
                            if (c2748aA3.g(false, c1765Qz) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            throw th;
                        }
                        break;
                    case 4:
                        z = c1765Qz.T;
                        c0310Cz = (C0310Cz) c1765Qz.R;
                        c2748aA4 = (C2748aA) c1765Qz.Q;
                        LX2.c(obj);
                        if (c0310Cz == null) {
                        }
                        break;
                    case 5:
                        Throwable th4 = (Throwable) c1765Qz.Q;
                        LX2.c(obj);
                        throw th4;
                    case 6:
                        LX2.c(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1765Qz = new C1765Qz(this, cs);
        Object obj2 = c1765Qz.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c1765Qz.W) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(KY1 ky1, boolean z, CS cs) {
        C1973Sz c1973Sz;
        int i2;
        boolean z2;
        Object h2;
        C2748aA c2748aA;
        AbstractC3253cB abstractC3253cB;
        C2752aB c2752aB;
        if (cs instanceof C1973Sz) {
            c1973Sz = (C1973Sz) cs;
            int i3 = c1973Sz.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1973Sz.U = i3 - Integer.MIN_VALUE;
                Object obj = c1973Sz.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c1973Sz.U;
                int i4 = 3;
                if (i2 != 0) {
                    LX2.c(obj);
                    C6758qB c6758qB = k.c;
                    if (c6758qB == null) {
                        return new C0726Gz(1, null, null, 14);
                    }
                    if (c6758qB.b()) {
                        return new C0726Gz(3, null, null, 14);
                    }
                    if (c6758qB.f != k.b || l || m != null) {
                        return new C0726Gz(2, null, null, 14);
                    }
                    if (System.currentTimeMillis() < q - 50) {
                        return new C0726Gz(6, null, null, 14);
                    }
                    RV rv = AbstractC7349sY.a;
                    C2077Tz c2077Tz = new C2077Tz(c6758qB, ky1, null);
                    c1973Sz.Q = this;
                    z2 = z;
                    c1973Sz.R = z2;
                    c1973Sz.U = 1;
                    h2 = KX2.h(rv, c2077Tz, c1973Sz);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2748aA = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2752aB = (C2752aB) c1973Sz.Q;
                        LX2.c(obj);
                        return new C0726Gz(0, c2752aB.b, c2752aB.a, 8);
                    }
                    boolean z3 = c1973Sz.R;
                    c2748aA = (C2748aA) c1973Sz.Q;
                    LX2.c(obj);
                    h2 = obj;
                    z2 = z3;
                }
                abstractC3253cB = (AbstractC3253cB) h2;
                if (abstractC3253cB instanceof C3003bB) {
                    if (!(abstractC3253cB instanceof C2752aB)) {
                        throw new RuntimeException();
                    }
                    C2752aB c2752aB2 = (C2752aB) abstractC3253cB;
                    int i5 = k.b;
                    c1973Sz.Q = c2752aB2;
                    c1973Sz.U = 2;
                    if (c2748aA.a(c2752aB2, i5, z2, c1973Sz) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2752aB = c2752aB2;
                    return new C0726Gz(0, c2752aB.b, c2752aB.a, 8);
                }
                int i6 = ((C3003bB) abstractC3253cB).a;
                c2748aA.getClass();
                int C = AbstractC8195vw.C(i6);
                if (C != 0) {
                    if (C == 1) {
                        i4 = 2;
                    } else if (C == 2) {
                        i4 = 5;
                    } else {
                        if (C != 3) {
                            throw new RuntimeException();
                        }
                        i4 = 4;
                    }
                }
                return new C0726Gz(i4, null, null, 14);
            }
        }
        c1973Sz = new C1973Sz(this, cs);
        Object obj2 = c1973Sz.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c1973Sz.U;
        int i42 = 3;
        if (i2 != 0) {
        }
        abstractC3253cB = (AbstractC3253cB) h2;
        if (abstractC3253cB instanceof C3003bB) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fe A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(CS cs) {
        C2597Yz c2597Yz;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i2;
        C6758qB c6758qB;
        C2748aA c2748aA;
        C0830Hz c0830Hz;
        C2748aA c2748aA2;
        C0310Cz c0310Cz;
        C6758qB c6758qB2;
        InterfaceC3872ee1 interfaceC3872ee1;
        C0310Cz c0310Cz2;
        try {
            if (cs instanceof C2597Yz) {
                c2597Yz = (C2597Yz) cs;
                int i3 = c2597Yz.V;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c2597Yz.V = i3 - Integer.MIN_VALUE;
                    obj = c2597Yz.T;
                    enumC7579tT = EnumC7579tT.N;
                    i2 = c2597Yz.V;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C0830Hz c0830Hz2 = (C0830Hz) h.getValue();
                        c6758qB = c0830Hz2.b;
                        if (c6758qB == null || !c0830Hz2.a()) {
                            return null;
                        }
                        c2597Yz.Q = this;
                        c2597Yz.R = c0830Hz2;
                        c2597Yz.S = c6758qB;
                        c2597Yz.V = 1;
                        if (g(true, c2597Yz) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c2748aA = this;
                        c0830Hz = c0830Hz2;
                    } else if (i2 == 1) {
                        c6758qB = (C6758qB) c2597Yz.S;
                        c0830Hz = (C0830Hz) c2597Yz.R;
                        c2748aA = (C2748aA) c2597Yz.Q;
                        LX2.c(obj);
                    } else {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 == 4) {
                                    Throwable th = (Throwable) c2597Yz.Q;
                                    LX2.c(obj);
                                    throw th;
                                }
                                if (i2 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC3872ee1 = (InterfaceC3872ee1) c2597Yz.S;
                                c0310Cz2 = (C0310Cz) c2597Yz.R;
                                c6758qB2 = (C6758qB) c2597Yz.Q;
                                LX2.c(obj);
                                try {
                                    n = c0310Cz2.b;
                                    o = c6758qB2.h;
                                    e();
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return c0310Cz2;
                                } catch (Throwable th2) {
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    throw th2;
                                }
                            }
                            C0310Cz c0310Cz3 = (C0310Cz) c2597Yz.R;
                            C6758qB c6758qB3 = (C6758qB) c2597Yz.Q;
                            LX2.c(obj);
                            c0310Cz = c0310Cz3;
                            c6758qB = c6758qB3;
                            if (c0310Cz == null) {
                                return c0310Cz;
                            }
                            c2597Yz.Q = c6758qB;
                            c2597Yz.R = c0310Cz;
                            C4625he1 c4625he1 = f;
                            c2597Yz.S = c4625he1;
                            c2597Yz.V = 5;
                            if (c4625he1.d(c2597Yz, null) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c6758qB2 = c6758qB;
                            interfaceC3872ee1 = c4625he1;
                            c0310Cz2 = c0310Cz;
                            n = c0310Cz2.b;
                            o = c6758qB2.h;
                            e();
                            ((C4625he1) interfaceC3872ee1).f(null);
                            return c0310Cz2;
                        }
                        c6758qB = (C6758qB) c2597Yz.R;
                        c2748aA2 = (C2748aA) c2597Yz.Q;
                        try {
                            LX2.c(obj);
                            c0310Cz = (C0310Cz) obj;
                            c2597Yz.Q = c6758qB;
                            c2597Yz.R = c0310Cz;
                            c2597Yz.V = 3;
                            if (c2748aA2.g(false, c2597Yz) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            if (c0310Cz == null) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            c2597Yz.Q = th;
                            c2597Yz.R = null;
                            c2597Yz.S = null;
                            c2597Yz.V = 4;
                            if (c2748aA2.g(false, c2597Yz) != enumC7579tT) {
                                return enumC7579tT;
                            }
                            throw th;
                        }
                    }
                    RV rv = AbstractC7349sY.a;
                    C2701Zz c2701Zz = new C2701Zz(c6758qB, c0830Hz, null);
                    c2597Yz.Q = c2748aA;
                    c2597Yz.R = c6758qB;
                    c2597Yz.S = null;
                    c2597Yz.V = 2;
                    obj = KX2.h(rv, c2701Zz, c2597Yz);
                    if (obj != enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2748aA2 = c2748aA;
                    c0310Cz = (C0310Cz) obj;
                    c2597Yz.Q = c6758qB;
                    c2597Yz.R = c0310Cz;
                    c2597Yz.V = 3;
                    if (c2748aA2.g(false, c2597Yz) == enumC7579tT) {
                    }
                    if (c0310Cz == null) {
                    }
                }
            }
            RV rv2 = AbstractC7349sY.a;
            C2701Zz c2701Zz2 = new C2701Zz(c6758qB, c0830Hz, null);
            c2597Yz.Q = c2748aA;
            c2597Yz.R = c6758qB;
            c2597Yz.S = null;
            c2597Yz.V = 2;
            obj = KX2.h(rv2, c2701Zz2, c2597Yz);
            if (obj != enumC7579tT) {
            }
        } catch (Throwable th4) {
            th = th4;
            c2748aA2 = c2748aA;
            c2597Yz.Q = th;
            c2597Yz.R = null;
            c2597Yz.S = null;
            c2597Yz.V = 4;
            if (c2748aA2.g(false, c2597Yz) != enumC7579tT) {
            }
        }
        c2597Yz = new C2597Yz(this, cs);
        obj = c2597Yz.T;
        enumC7579tT = EnumC7579tT.N;
        i2 = c2597Yz.V;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [vd2, Jf0] */
    public final void m(MY1 my1, int i2) {
        C6758qB c6758qB = k.c;
        if (c6758qB == null) {
            return;
        }
        v.b(AbstractC3853eZ2.k(AbstractC3853eZ2.n(i2, ""), my1), AbstractC3853eZ2.l(c6758qB, k.b, null), c6758qB.b(), false);
        synchronized (this) {
            x = System.nanoTime();
            F82 f82 = w;
            if (f82 == null || !f82.c()) {
                w = KX2.d(e, null, 0, new AbstractC8122vd2(2, null), 3);
            }
        }
    }
}
