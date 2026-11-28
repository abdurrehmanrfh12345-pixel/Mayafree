package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: jN0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5056jN0 {
    public static final C5056jN0 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public static final C4625he1 c = SN2.a();
    public static final M92 d;
    public static final ME1 e;
    public static final M92 f;
    public static volatile int g;
    public static C8560xO0 h;
    public static QM0 i;
    public static C8060vO0 j;
    public static int k;
    public static int l;
    public static long m;
    public static C5807mN0 n;
    public static long o;
    public static boolean p;
    public static long q;
    public static F82 r;
    public static MF2 s;
    public static final MF2 t;
    public static final MV u;
    public static F82 v;
    public static volatile long w;
    public static volatile C1727Qp1 x;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, jN0] */
    static {
        M92 b2 = AbstractC8066vP2.b(new TM0(false, null, false, 0, 0, -1, 0L, false, H30.N, null, 0L, false, new C8310wO0(0, 0), 0L));
        d = b2;
        e = new ME1(b2);
        f = AbstractC8066vP2.b(0);
        i = new QM0();
        l = -1;
        s = AbstractC9086zU2.a(1);
        t = AbstractC9086zU2.b(System.nanoTime());
        u = new MV();
    }

    public static long a(C5807mN0 c5807mN0) {
        if (c5807mN0.b.c) {
            return 300L;
        }
        return ((c5807mN0.c == -1 ? 1 : c5807mN0.d - r2) * 150) + (c5807mN0.e.isEmpty() ^ true ? 520L : 0L);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [vd2, Jf0] */
    public static void d() {
        F82 f82 = r;
        if (f82 == null || !f82.c()) {
            r = KX2.d(b, null, 0, new AbstractC8122vd2(2, null), 3);
        }
    }

    public static Object h(DS ds) {
        C8560xO0 c8560xO0 = h;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (c8560xO0 == null) {
            return c0589Fq2;
        }
        Object h2 = KX2.h(AbstractC7349sY.b, new C3052bN0(c8560xO0, i, null), ds);
        return h2 == EnumC7579tT.N ? h2 : c0589Fq2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x012e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r15v6, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(C5307kN0 c5307kN0, CS cs) {
        UM0 um0;
        int i2;
        C1727Qp1 a2;
        C5807mN0 c5807mN0;
        C5056jN0 c5056jN0;
        if (cs instanceof UM0) {
            um0 = (UM0) cs;
            int i3 = um0.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                um0.U = i3 - Integer.MIN_VALUE;
                Object obj = um0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = um0.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    C3557dO0 c3557dO0 = i.b;
                    if (c3557dO0 == null || (a2 = c3557dO0.a.a(c5307kN0)) == null) {
                        return null;
                    }
                    C8060vO0 c8060vO0 = (C8060vO0) a2.N;
                    C5807mN0 c5807mN02 = (C5807mN0) a2.O;
                    n = c5807mN02;
                    o++;
                    int i4 = c5807mN02.a == c3557dO0.b ? c5307kN0.c ? c3557dO0.e + 1 : 0 : c3557dO0.e;
                    if (c8060vO0.e()) {
                        j = c8060vO0;
                        int i5 = c8060vO0.e == c3557dO0.b ? 1 : 0;
                        C8310wO0 c8310wO0 = i.a;
                        i = new QM0(new C8310wO0(c8310wO0.a + 1, c8310wO0.b + i5), null);
                    } else {
                        i = QM0.a(i, C3557dO0.a(c3557dO0, c8060vO0, 0, i4, 42));
                    }
                    int i6 = c8060vO0.a;
                    int i7 = c3557dO0.b;
                    ArrayList arrayList = new ArrayList(i6);
                    int i8 = 0;
                    while (i8 < i6) {
                        arrayList.add(i8 == i7 ? new NO0(1) : new NO0(2));
                        i8++;
                    }
                    OO0 oo0 = new OO0(arrayList);
                    String f2 = AbstractC6717q03.f(c5807mN02, c8060vO0, oo0, c3557dO0.b, i4);
                    if (f2 != null) {
                        u.a(f2, c8060vO0.e());
                        x = new C1727Qp1(c8060vO0, oo0);
                        w = System.nanoTime();
                        F82 f82 = v;
                        if (f82 == null || !f82.c()) {
                            v = KX2.d(b, null, 0, new AbstractC8122vd2(2, null), 3);
                        }
                    }
                    um0.Q = this;
                    um0.R = c5807mN02;
                    um0.U = 1;
                    if (h(um0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5807mN0 = c5807mN02;
                    c5056jN0 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C5807mN0 c5807mN03 = (C5807mN0) um0.Q;
                        LX2.c(obj);
                        return c5807mN03;
                    }
                    c5807mN0 = um0.R;
                    c5056jN0 = (C5056jN0) um0.Q;
                    LX2.c(obj);
                }
                c5056jN0.j();
                long a3 = a(c5807mN0) + 350;
                um0.Q = c5807mN0;
                um0.R = null;
                um0.U = 2;
                return AbstractC4040fJ2.d(a3, um0) != enumC7579tT ? enumC7579tT : c5807mN0;
            }
        }
        um0 = new UM0(this, cs);
        Object obj2 = um0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = um0.U;
        if (i2 != 0) {
        }
        c5056jN0.j();
        long a32 = a(c5807mN0) + 350;
        um0.Q = c5807mN0;
        um0.R = null;
        um0.U = 2;
        if (AbstractC4040fJ2.d(a32, um0) != enumC7579tT2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b7 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:12:0x0033, B:13:0x00ad, B:15:0x00b7, B:16:0x00bf), top: B:11:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f A[Catch: all -> 0x00d0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:28:0x0075, B:32:0x007f), top: B:27:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r10v16, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, CS cs) {
        VM0 vm0;
        int i2;
        C4625he1 c4625he1;
        C5056jN0 c5056jN0;
        InterfaceC3872ee1 interfaceC3872ee1;
        C5056jN0 c5056jN02;
        C8560xO0 c8560xO0;
        C3557dO0 c3557dO0;
        try {
            if (cs instanceof VM0) {
                vm0 = (VM0) cs;
                int i3 = vm0.V;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    vm0.V = i3 - Integer.MIN_VALUE;
                    Object obj = vm0.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = vm0.V;
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    if (i2 != 0) {
                        LX2.c(obj);
                        if (((TM0) d.getValue()).a) {
                            return c0589Fq2;
                        }
                        vm0.Q = this;
                        vm0.R = context;
                        c4625he1 = c;
                        vm0.S = c4625he1;
                        vm0.V = 1;
                        if (c4625he1.d(vm0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5056jN0 = this;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c8560xO0 = (C8560xO0) vm0.S;
                            interfaceC3872ee1 = (InterfaceC3872ee1) vm0.R;
                            c5056jN02 = vm0.Q;
                            try {
                                LX2.c(obj);
                                QM0 qm0 = (QM0) obj;
                                i = qm0;
                                h = c8560xO0;
                                c3557dO0 = qm0.b;
                                if (c3557dO0 != null) {
                                    s = AbstractC9086zU2.b(c3557dO0.d);
                                }
                                a.j();
                                ((C4625he1) interfaceC3872ee1).f(null);
                                c5056jN02.getClass();
                                d();
                                return c0589Fq2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        ?? r10 = (InterfaceC3872ee1) vm0.S;
                        Context context2 = (Context) vm0.R;
                        c5056jN0 = vm0.Q;
                        LX2.c(obj);
                        c4625he1 = r10;
                        context = context2;
                    }
                    if (h == null) {
                        c4625he1.f(null);
                        return c0589Fq2;
                    }
                    C8560xO0 c8560xO02 = new C8560xO0(new File(context.getApplicationContext().getFilesDir(), "ludo.json"));
                    LV lv = AbstractC7349sY.b;
                    WM0 wm0 = new WM0(c8560xO02, null);
                    vm0.Q = c5056jN0;
                    vm0.R = c4625he1;
                    vm0.S = c8560xO02;
                    vm0.V = 2;
                    Object h2 = KX2.h(lv, wm0, vm0);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee1 = c4625he1;
                    c5056jN02 = c5056jN0;
                    obj = h2;
                    c8560xO0 = c8560xO02;
                    QM0 qm02 = (QM0) obj;
                    i = qm02;
                    h = c8560xO0;
                    c3557dO0 = qm02.b;
                    if (c3557dO0 != null) {
                    }
                    a.j();
                    ((C4625he1) interfaceC3872ee1).f(null);
                    c5056jN02.getClass();
                    d();
                    return c0589Fq2;
                }
            }
            if (h == null) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee1 = c4625he1;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        vm0 = new VM0(this, cs);
        Object obj2 = vm0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = vm0.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v3, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(int i2, CS cs, boolean z) {
        YM0 ym0;
        EnumC7579tT enumC7579tT;
        int i3;
        C5056jN0 c5056jN0;
        C4625he1 c4625he1;
        boolean z2;
        Object f2;
        C5056jN0 c5056jN02;
        boolean z3;
        SM0 sm0;
        try {
            if (cs instanceof YM0) {
                ym0 = (YM0) cs;
                int i4 = ym0.W;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    ym0.W = i4 - Integer.MIN_VALUE;
                    Object obj = ym0.U;
                    enumC7579tT = EnumC7579tT.N;
                    i3 = ym0.W;
                    if (i3 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he12 = c;
                        ym0.Q = this;
                        ym0.R = c4625he12;
                        ym0.S = i2;
                        ym0.T = z;
                        ym0.W = 1;
                        if (c4625he12.d(ym0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5056jN0 = this;
                        c4625he1 = c4625he12;
                        z2 = z;
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z3 = ym0.T;
                            InterfaceC3872ee1 interfaceC3872ee1 = ym0.R;
                            c5056jN02 = ym0.Q;
                            LX2.c(obj);
                            z = interfaceC3872ee1;
                            sm0 = (SM0) obj;
                            ((C4625he1) z).f(null);
                            if (sm0.a == 0) {
                                if (z3) {
                                    try {
                                        C5520lE c5520lE = C5520lE.a;
                                        InterfaceC0439Ef0 interfaceC0439Ef0 = C5520lE.y;
                                        if (interfaceC0439Ef0 != null) {
                                            interfaceC0439Ef0.a();
                                        }
                                    } catch (Throwable unused) {
                                    }
                                }
                                c5056jN02.getClass();
                                d();
                            }
                            return sm0;
                        }
                        boolean z4 = ym0.T;
                        i2 = ym0.S;
                        ?? r2 = ym0.R;
                        c5056jN0 = ym0.Q;
                        LX2.c(obj);
                        z2 = z4;
                        c4625he1 = r2;
                    }
                    C5056jN0 c5056jN03 = a;
                    ym0.Q = c5056jN0;
                    ym0.R = c4625he1;
                    ym0.T = z2;
                    ym0.W = 2;
                    f2 = c5056jN03.f(i2, ym0);
                    if (f2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5056jN02 = c5056jN0;
                    boolean z5 = z2;
                    obj = f2;
                    z3 = z5;
                    z = c4625he1;
                    sm0 = (SM0) obj;
                    ((C4625he1) z).f(null);
                    if (sm0.a == 0) {
                    }
                    return sm0;
                }
            }
            if (i3 != 0) {
            }
            C5056jN0 c5056jN032 = a;
            ym0.Q = c5056jN0;
            ym0.R = c4625he1;
            ym0.T = z2;
            ym0.W = 2;
            f2 = c5056jN032.f(i2, ym0);
            if (f2 != enumC7579tT) {
            }
        } catch (Throwable th) {
            ((C4625he1) z).f(null);
            throw th;
        }
        ym0 = new YM0(this, cs);
        Object obj2 = ym0.U;
        enumC7579tT = EnumC7579tT.N;
        i3 = ym0.W;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(int i2, CS cs) {
        ZM0 zm0;
        int i3;
        C3557dO0 c3557dO0;
        C8060vO0 c8060vO0;
        int i4;
        List list;
        C5807mN0 c5807mN0;
        C8060vO0 c8060vO02;
        if (cs instanceof ZM0) {
            zm0 = (ZM0) cs;
            int i5 = zm0.W;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                zm0.W = i5 - Integer.MIN_VALUE;
                Object obj = zm0.U;
                Object obj2 = EnumC7579tT.N;
                i3 = zm0.W;
                if (i3 != 0) {
                    LX2.c(obj);
                    C3557dO0 c3557dO02 = i.b;
                    if (c3557dO02 == null) {
                        return new SM0(1, 0, null, null, null, 0, null, 126);
                    }
                    C8060vO0 c8060vO03 = c3557dO02.a;
                    if (c8060vO03.e()) {
                        return new SM0(2, 0, null, null, c8060vO03, c3557dO02.b, null, 78);
                    }
                    int i6 = c8060vO03.c;
                    int i7 = c3557dO02.b;
                    if (i6 != i7 || p) {
                        return new SM0(3, 0, null, null, c8060vO03, i7, null, 78);
                    }
                    int i8 = c3557dO02.c;
                    if (i8 == 0) {
                        return new SM0(4, 0, null, null, c8060vO03, i7, null, 78);
                    }
                    List h2 = c8060vO03.h(i8);
                    if (!h2.contains(new Integer(i2))) {
                        return new SM0(6, c3557dO02.c, h2, null, c8060vO03, c3557dO02.b, null, 72);
                    }
                    C5307kN0 c5307kN0 = new C5307kN0(i8, i2, false);
                    zm0.Q = c3557dO02;
                    zm0.R = c8060vO03;
                    zm0.S = h2;
                    zm0.T = i8;
                    zm0.W = 1;
                    Object b2 = b(c5307kN0, zm0);
                    if (b2 == obj2) {
                        return obj2;
                    }
                    c3557dO0 = c3557dO02;
                    c8060vO0 = c8060vO03;
                    i4 = i8;
                    list = h2;
                    obj = b2;
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i9 = zm0.T;
                    List list2 = (List) zm0.S;
                    C8060vO0 c8060vO04 = zm0.R;
                    c3557dO0 = zm0.Q;
                    LX2.c(obj);
                    i4 = i9;
                    list = list2;
                    c8060vO0 = c8060vO04;
                }
                c5807mN0 = (C5807mN0) obj;
                if (c5807mN0 != null) {
                    return new SM0(6, 0, null, null, c8060vO0, c3557dO0.b, null, 78);
                }
                List singletonList = Collections.singletonList(c5807mN0);
                C3557dO0 c3557dO03 = i.b;
                if (c3557dO03 == null || (c8060vO02 = c3557dO03.a) == null) {
                    c8060vO02 = j;
                }
                return new SM0(0, i4, list, singletonList, c8060vO02, c3557dO0.b, null, 65);
            }
        }
        zm0 = new ZM0(this, cs);
        Object obj3 = zm0.U;
        Object obj22 = EnumC7579tT.N;
        i3 = zm0.W;
        if (i3 != 0) {
        }
        c5807mN0 = (C5807mN0) obj3;
        if (c5807mN0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0082 A[Catch: all -> 0x009a, TryCatch #1 {all -> 0x009a, blocks: (B:27:0x0075, B:29:0x0082, B:33:0x0095, B:34:0x009f, B:36:0x00a3, B:37:0x00a6), top: B:26:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3 A[Catch: all -> 0x009a, TryCatch #1 {all -> 0x009a, blocks: (B:27:0x0075, B:29:0x0082, B:33:0x0095, B:34:0x009f, B:36:0x00a3, B:37:0x00a6), top: B:26:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(int i2, PM0 pm0, CS cs) {
        C2801aN0 c2801aN0;
        EnumC7579tT enumC7579tT;
        int i3;
        PM0 pm02;
        InterfaceC3872ee1 interfaceC3872ee1;
        int i4;
        InterfaceC3872ee1 interfaceC3872ee12;
        int i5;
        F82 f82;
        int i6;
        C8060vO0 c8060vO0;
        try {
            if (cs instanceof C2801aN0) {
                c2801aN0 = (C2801aN0) cs;
                int i7 = c2801aN0.V;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    c2801aN0.V = i7 - Integer.MIN_VALUE;
                    Object obj = c2801aN0.T;
                    enumC7579tT = EnumC7579tT.N;
                    i3 = c2801aN0.V;
                    C5056jN0 c5056jN0 = a;
                    if (i3 != 0) {
                        LX2.c(obj);
                        pm02 = pm0;
                        c2801aN0.R = pm02;
                        C4625he1 c4625he1 = c;
                        c2801aN0.S = c4625he1;
                        c2801aN0.Q = i2;
                        c2801aN0.V = 1;
                        if (c4625he1.d(c2801aN0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee1 = c4625he1;
                        i4 = i2;
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i8 = c2801aN0.Q;
                            C8060vO0 c8060vO02 = (C8060vO0) c2801aN0.S;
                            interfaceC3872ee12 = (InterfaceC3872ee1) c2801aN0.R;
                            try {
                                LX2.c(obj);
                                i6 = i8;
                                c8060vO0 = c8060vO02;
                                c5056jN0.j();
                                SM0 sm0 = new SM0(0, 0, null, null, c8060vO0, i6, null, 79);
                                ((C4625he1) interfaceC3872ee12).f(null);
                                d();
                                return sm0;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                throw th;
                            }
                        }
                        i4 = c2801aN0.Q;
                        interfaceC3872ee1 = (InterfaceC3872ee1) c2801aN0.S;
                        PM0 pm03 = (PM0) c2801aN0.R;
                        LX2.c(obj);
                        pm02 = pm03;
                    }
                    int l2 = BU2.l(i4, 2, 4);
                    Set set = C8060vO0.g;
                    List g2 = C0555Fi0.g(l2);
                    if (pm02 != null) {
                        Integer num = new Integer(g2.indexOf(pm02));
                        if (num.intValue() < 0) {
                            num = null;
                        }
                        if (num != null) {
                            i5 = num.intValue();
                            f82 = r;
                            if (f82 != null) {
                                f82.g(null);
                            }
                            long nanoTime = System.nanoTime();
                            s = AbstractC9086zU2.b(nanoTime);
                            C8060vO0 t2 = C0555Fi0.t(l2);
                            i = QM0.a(i, new C3557dO0(t2, i5, 0, nanoTime, 0, System.currentTimeMillis()));
                            j = null;
                            k = 0;
                            l = -1;
                            n = null;
                            p = false;
                            u.b();
                            c2801aN0.R = interfaceC3872ee1;
                            c2801aN0.S = t2;
                            c2801aN0.Q = i5;
                            c2801aN0.V = 2;
                            if (h(c2801aN0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            i6 = i5;
                            c8060vO0 = t2;
                            interfaceC3872ee12 = interfaceC3872ee1;
                            c5056jN0.j();
                            SM0 sm02 = new SM0(0, 0, null, null, c8060vO0, i6, null, 79);
                            ((C4625he1) interfaceC3872ee12).f(null);
                            d();
                            return sm02;
                        }
                    }
                    i5 = 0;
                    f82 = r;
                    if (f82 != null) {
                    }
                    long nanoTime2 = System.nanoTime();
                    s = AbstractC9086zU2.b(nanoTime2);
                    C8060vO0 t22 = C0555Fi0.t(l2);
                    i = QM0.a(i, new C3557dO0(t22, i5, 0, nanoTime2, 0, System.currentTimeMillis()));
                    j = null;
                    k = 0;
                    l = -1;
                    n = null;
                    p = false;
                    u.b();
                    c2801aN0.R = interfaceC3872ee1;
                    c2801aN0.S = t22;
                    c2801aN0.Q = i5;
                    c2801aN0.V = 2;
                    if (h(c2801aN0) == enumC7579tT) {
                    }
                }
            }
            int l22 = BU2.l(i4, 2, 4);
            Set set2 = C8060vO0.g;
            List g22 = C0555Fi0.g(l22);
            if (pm02 != null) {
            }
            i5 = 0;
            f82 = r;
            if (f82 != null) {
            }
            long nanoTime22 = System.nanoTime();
            s = AbstractC9086zU2.b(nanoTime22);
            C8060vO0 t222 = C0555Fi0.t(l22);
            i = QM0.a(i, new C3557dO0(t222, i5, 0, nanoTime22, 0, System.currentTimeMillis()));
            j = null;
            k = 0;
            l = -1;
            n = null;
            p = false;
            u.b();
            c2801aN0.R = interfaceC3872ee1;
            c2801aN0.S = t222;
            c2801aN0.Q = i5;
            c2801aN0.V = 2;
            if (h(c2801aN0) == enumC7579tT) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee12 = interfaceC3872ee1;
            ((C4625he1) interfaceC3872ee12).f(null);
            throw th;
        }
        c2801aN0 = new C2801aN0(this, cs);
        Object obj2 = c2801aN0.T;
        enumC7579tT = EnumC7579tT.N;
        i3 = c2801aN0.V;
        C5056jN0 c5056jN02 = a;
        if (i3 != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:1|(7:(2:3|(10:5|6|7|(1:(1:(1:(1:(16:13|14|15|16|17|18|(1:20)|21|(8:23|(1:25)|26|27|28|29|(1:31)|32)|35|26|27|28|29|(0)|32)(2:42|43))(5:44|45|46|47|(1:49)(13:50|17|18|(0)|21|(0)|35|26|27|28|29|(0)|32)))(8:52|53|54|(4:60|61|62|(4:64|29|(0)|32)(2:65|(1:67)(3:68|47|(0)(0))))|57|29|(0)|32))(1:69))(2:91|(1:93)(1:94))|70|71|(1:73)(2:74|(1:76)(3:77|(4:82|(2:84|(1:86)(4:87|54|(1:56)(3:58|60|61)|57))|62|(0)(0))|88))|29|(0)|32))|70|71|(0)(0)|29|(0)|32)|97|6|7|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0068, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0069, code lost:
    
        r7 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x017f A[Catch: all -> 0x0183, TryCatch #0 {all -> 0x0183, blocks: (B:18:0x017b, B:20:0x017f, B:21:0x0186, B:23:0x0194, B:27:0x019e, B:35:0x019b), top: B:17:0x017b }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0194 A[Catch: all -> 0x0183, TryCatch #0 {all -> 0x0183, blocks: (B:18:0x017b, B:20:0x017f, B:21:0x0186, B:23:0x0194, B:27:0x019e, B:35:0x019b), top: B:17:0x017b }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0171 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0122 A[Catch: all -> 0x00ac, TryCatch #3 {all -> 0x00ac, blocks: (B:62:0x011c, B:64:0x0122, B:65:0x0132, B:71:0x0096, B:73:0x009c, B:74:0x00b0, B:76:0x00b8, B:77:0x00d3, B:79:0x00d9, B:82:0x00df, B:84:0x00e8, B:88:0x01b4), top: B:70:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0132 A[Catch: all -> 0x00ac, TRY_LEAVE, TryCatch #3 {all -> 0x00ac, blocks: (B:62:0x011c, B:64:0x0122, B:65:0x0132, B:71:0x0096, B:73:0x009c, B:74:0x00b0, B:76:0x00b8, B:77:0x00d3, B:79:0x00d9, B:82:0x00df, B:84:0x00e8, B:88:0x01b4), top: B:70:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x009c A[Catch: all -> 0x00ac, TryCatch #3 {all -> 0x00ac, blocks: (B:62:0x011c, B:64:0x0122, B:65:0x0132, B:71:0x0096, B:73:0x009c, B:74:0x00b0, B:76:0x00b8, B:77:0x00d3, B:79:0x00d9, B:82:0x00df, B:84:0x00e8, B:88:0x01b4), top: B:70:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b0 A[Catch: all -> 0x00ac, TryCatch #3 {all -> 0x00ac, blocks: (B:62:0x011c, B:64:0x0122, B:65:0x0132, B:71:0x0096, B:73:0x009c, B:74:0x00b0, B:76:0x00b8, B:77:0x00d3, B:79:0x00d9, B:82:0x00df, B:84:0x00e8, B:88:0x01b4), top: B:70:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(CS cs) {
        C3302cN0 c3302cN0;
        int i2;
        InterfaceC3872ee1 interfaceC3872ee1;
        InterfaceC3872ee1 interfaceC3872ee12;
        C5056jN0 c5056jN0;
        C3557dO0 c3557dO0;
        SM0 sm0;
        ArrayList arrayList;
        int i3;
        C5056jN0 c5056jN02;
        C3557dO0 c3557dO02;
        InterfaceC3872ee1 interfaceC3872ee13;
        ArrayList arrayList2;
        C3557dO0 c3557dO03;
        C5307kN0 c5307kN0;
        C3557dO0 c3557dO04;
        C3557dO0 c3557dO05;
        ArrayList arrayList3;
        InterfaceC3872ee1 interfaceC3872ee14;
        int i4;
        SM0 sm02;
        Object b2;
        int i5;
        C3557dO0 c3557dO06;
        ArrayList arrayList4;
        InterfaceC3872ee1 interfaceC3872ee15;
        C5056jN0 c5056jN03;
        C5807mN0 c5807mN0;
        C3557dO0 c3557dO07;
        C8060vO0 c8060vO0;
        try {
            if (cs instanceof C3302cN0) {
                c3302cN0 = (C3302cN0) cs;
                int i6 = c3302cN0.Z;
                if ((i6 & Integer.MIN_VALUE) != 0) {
                    c3302cN0.Z = i6 - Integer.MIN_VALUE;
                    Object obj = c3302cN0.X;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = c3302cN0.Z;
                    C5056jN0 c5056jN04 = a;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c3302cN0.Q = this;
                        C4625he1 c4625he1 = c;
                        c3302cN0.R = c4625he1;
                        c3302cN0.Z = 1;
                        if (c4625he1.d(c3302cN0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee12 = c4625he1;
                        c5056jN0 = this;
                    } else {
                        if (i2 != 1) {
                            if (i2 == 2) {
                                arrayList2 = c3302cN0.T;
                                c3557dO02 = c3302cN0.S;
                                interfaceC3872ee13 = c3302cN0.R;
                                c5056jN02 = c3302cN0.Q;
                                LX2.c(obj);
                                sm02 = (SM0) obj;
                                if (sm02.a == 0 && !(true ^ sm02.d.isEmpty())) {
                                    i3 = sm02.b;
                                    c5056jN0 = c5056jN02;
                                    arrayList = arrayList2;
                                    interfaceC3872ee12 = interfaceC3872ee13;
                                    c3557dO0 = c3557dO02;
                                    c3557dO03 = i.b;
                                    if (c3557dO03 != null) {
                                        sm0 = new SM0(1, 0, null, null, null, 0, null, 126);
                                        ((C4625he1) interfaceC3872ee12).f(null);
                                        if (sm0.a == 0) {
                                        }
                                        return sm0;
                                    }
                                    C5307kN0 a2 = AbstractC4214g03.a(c3557dO03.a, i3, s);
                                    c3302cN0.Q = c5056jN0;
                                    c3302cN0.R = interfaceC3872ee12;
                                    c3302cN0.S = c3557dO0;
                                    c3302cN0.T = arrayList;
                                    c3302cN0.U = c3557dO03;
                                    c3302cN0.V = a2;
                                    c3302cN0.W = i3;
                                    c3302cN0.Z = 3;
                                    if (AbstractC4040fJ2.d(500L, c3302cN0) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c5307kN0 = a2;
                                    c3557dO04 = c3557dO03;
                                    c3557dO05 = c3557dO0;
                                    arrayList3 = arrayList;
                                    interfaceC3872ee14 = interfaceC3872ee12;
                                    i4 = i3;
                                    c3302cN0.Q = c5056jN0;
                                    c3302cN0.R = interfaceC3872ee14;
                                    c3302cN0.S = c3557dO05;
                                    c3302cN0.T = arrayList3;
                                    c3302cN0.U = c3557dO04;
                                    c3302cN0.V = null;
                                    c3302cN0.W = i4;
                                    c3302cN0.Z = 4;
                                    b2 = c5056jN04.b(c5307kN0, c3302cN0);
                                    if (b2 != enumC7579tT) {
                                    }
                                }
                                sm0 = sm02;
                                interfaceC3872ee12 = interfaceC3872ee13;
                                c5056jN0 = c5056jN02;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                if (sm0.a == 0) {
                                }
                                return sm0;
                            }
                            if (i2 == 3) {
                                i4 = c3302cN0.W;
                                c5307kN0 = c3302cN0.V;
                                c3557dO04 = c3302cN0.U;
                                arrayList3 = c3302cN0.T;
                                C3557dO0 c3557dO08 = c3302cN0.S;
                                interfaceC3872ee14 = c3302cN0.R;
                                C5056jN0 c5056jN05 = c3302cN0.Q;
                                LX2.c(obj);
                                c3557dO05 = c3557dO08;
                                c5056jN0 = c5056jN05;
                                c3302cN0.Q = c5056jN0;
                                c3302cN0.R = interfaceC3872ee14;
                                c3302cN0.S = c3557dO05;
                                c3302cN0.T = arrayList3;
                                c3302cN0.U = c3557dO04;
                                c3302cN0.V = null;
                                c3302cN0.W = i4;
                                c3302cN0.Z = 4;
                                b2 = c5056jN04.b(c5307kN0, c3302cN0);
                                if (b2 != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                i5 = i4;
                                c3557dO06 = c3557dO04;
                                arrayList4 = arrayList3;
                                interfaceC3872ee15 = interfaceC3872ee14;
                                c5056jN03 = c5056jN0;
                                obj = b2;
                                c5807mN0 = (C5807mN0) obj;
                                if (c5807mN0 != null) {
                                }
                                List h2 = c3557dO06.a.h(i5);
                                c3557dO07 = i.b;
                                if (c3557dO07 != null) {
                                }
                                c8060vO0 = j;
                                interfaceC3872ee12 = interfaceC3872ee15;
                                C5056jN0 c5056jN06 = c5056jN03;
                                sm0 = new SM0(0, i5, h2, arrayList4, c8060vO0, c3557dO05.b, null, 65);
                                c5056jN0 = c5056jN06;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                if (sm0.a == 0) {
                                }
                                return sm0;
                            }
                            if (i2 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i7 = c3302cN0.W;
                            c3557dO06 = c3302cN0.U;
                            ArrayList arrayList5 = c3302cN0.T;
                            c3557dO05 = c3302cN0.S;
                            interfaceC3872ee1 = c3302cN0.R;
                            c5056jN03 = c3302cN0.Q;
                            try {
                                LX2.c(obj);
                                interfaceC3872ee15 = interfaceC3872ee1;
                                arrayList4 = arrayList5;
                                i5 = i7;
                                try {
                                    c5807mN0 = (C5807mN0) obj;
                                    if (c5807mN0 != null) {
                                        arrayList4.add(c5807mN0);
                                    }
                                    List h22 = c3557dO06.a.h(i5);
                                    c3557dO07 = i.b;
                                    if (c3557dO07 != null) {
                                        c8060vO0 = c3557dO07.a;
                                        if (c8060vO0 != null) {
                                        }
                                        interfaceC3872ee12 = interfaceC3872ee15;
                                        C5056jN0 c5056jN062 = c5056jN03;
                                        sm0 = new SM0(0, i5, h22, arrayList4, c8060vO0, c3557dO05.b, null, 65);
                                        c5056jN0 = c5056jN062;
                                        ((C4625he1) interfaceC3872ee12).f(null);
                                        if (sm0.a == 0) {
                                            c5056jN0.getClass();
                                            d();
                                        }
                                        return sm0;
                                    }
                                    c8060vO0 = j;
                                    interfaceC3872ee12 = interfaceC3872ee15;
                                    C5056jN0 c5056jN0622 = c5056jN03;
                                    sm0 = new SM0(0, i5, h22, arrayList4, c8060vO0, c3557dO05.b, null, 65);
                                    c5056jN0 = c5056jN0622;
                                    ((C4625he1) interfaceC3872ee12).f(null);
                                    if (sm0.a == 0) {
                                    }
                                    return sm0;
                                } catch (Throwable th) {
                                    th = th;
                                    interfaceC3872ee1 = interfaceC3872ee15;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        interfaceC3872ee12 = c3302cN0.R;
                        C5056jN0 c5056jN07 = c3302cN0.Q;
                        LX2.c(obj);
                        c5056jN0 = c5056jN07;
                    }
                    c3557dO0 = i.b;
                    if (c3557dO0 != null) {
                        sm0 = new SM0(1, 0, null, null, null, 0, null, 126);
                    } else {
                        C8060vO0 c8060vO02 = c3557dO0.a;
                        if (c8060vO02.e()) {
                            sm0 = new SM0(2, 0, null, null, c8060vO02, c3557dO0.b, null, 78);
                        } else {
                            int i8 = c8060vO02.c;
                            int i9 = c3557dO0.b;
                            if (i8 == i9 && !p) {
                                arrayList = new ArrayList();
                                i3 = c3557dO0.c;
                                if (i3 == 0) {
                                    c3302cN0.Q = c5056jN0;
                                    c3302cN0.R = interfaceC3872ee12;
                                    c3302cN0.S = c3557dO0;
                                    c3302cN0.T = arrayList;
                                    c3302cN0.Z = 2;
                                    Object m2 = c5056jN04.m(c3302cN0);
                                    if (m2 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c5056jN02 = c5056jN0;
                                    obj = m2;
                                    c3557dO02 = c3557dO0;
                                    interfaceC3872ee13 = interfaceC3872ee12;
                                    arrayList2 = arrayList;
                                    sm02 = (SM0) obj;
                                    if (sm02.a == 0) {
                                        i3 = sm02.b;
                                        c5056jN0 = c5056jN02;
                                        arrayList = arrayList2;
                                        interfaceC3872ee12 = interfaceC3872ee13;
                                        c3557dO0 = c3557dO02;
                                    }
                                    sm0 = sm02;
                                    interfaceC3872ee12 = interfaceC3872ee13;
                                    c5056jN0 = c5056jN02;
                                }
                                c3557dO03 = i.b;
                                if (c3557dO03 != null) {
                                }
                            }
                            sm0 = new SM0(3, 0, null, null, c8060vO02, i9, null, 78);
                        }
                    }
                    ((C4625he1) interfaceC3872ee12).f(null);
                    if (sm0.a == 0) {
                    }
                    return sm0;
                }
            }
            c3557dO0 = i.b;
            if (c3557dO0 != null) {
            }
            ((C4625he1) interfaceC3872ee12).f(null);
            if (sm0.a == 0) {
            }
            return sm0;
        } catch (Throwable th3) {
            th = th3;
            interfaceC3872ee1 = interfaceC3872ee12;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        c3302cN0 = new C3302cN0(this, cs);
        Object obj2 = c3302cN0.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c3302cN0.Z;
        C5056jN0 c5056jN042 = a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:3:0x0001, B:5:0x0007, B:11:0x0015, B:13:0x001d, B:15:0x0025, B:17:0x0029, B:20:0x0033, B:24:0x0045, B:27:0x0054, B:31:0x005f, B:33:0x0063, B:35:0x006a, B:37:0x006e, B:39:0x007b, B:44:0x0078, B:45:0x0067, B:46:0x005a, B:47:0x0049, B:50:0x000e), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:3:0x0001, B:5:0x0007, B:11:0x0015, B:13:0x001d, B:15:0x0025, B:17:0x0029, B:20:0x0033, B:24:0x0045, B:27:0x0054, B:31:0x005f, B:33:0x0063, B:35:0x006a, B:37:0x006e, B:39:0x007b, B:44:0x0078, B:45:0x0067, B:46:0x005a, B:47:0x0049, B:50:0x000e), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:3:0x0001, B:5:0x0007, B:11:0x0015, B:13:0x001d, B:15:0x0025, B:17:0x0029, B:20:0x0033, B:24:0x0045, B:27:0x0054, B:31:0x005f, B:33:0x0063, B:35:0x006a, B:37:0x006e, B:39:0x007b, B:44:0x0078, B:45:0x0067, B:46:0x005a, B:47:0x0049, B:50:0x000e), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0049 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:3:0x0001, B:5:0x0007, B:11:0x0015, B:13:0x001d, B:15:0x0025, B:17:0x0029, B:20:0x0033, B:24:0x0045, B:27:0x0054, B:31:0x005f, B:33:0x0063, B:35:0x006a, B:37:0x006e, B:39:0x007b, B:44:0x0078, B:45:0x0067, B:46:0x005a, B:47:0x0049, B:50:0x000e), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void j() {
        C8060vO0 c8060vO0;
        try {
            C3557dO0 c3557dO0 = i.b;
            if (c3557dO0 != null) {
                c8060vO0 = c3557dO0.a;
                if (c8060vO0 == null) {
                }
                C8060vO0 c8060vO02 = c8060vO0;
                boolean z = (c3557dO0 != null || c3557dO0.a.e() || c3557dO0.a.c != c3557dO0.b || c3557dO0.c == 0 || p) ? false : true;
                q++;
                M92 m92 = d;
                boolean z2 = c3557dO0 == null;
                int i2 = c3557dO0 == null ? c3557dO0.b : ((TM0) m92.getValue()).d;
                if (c3557dO0 != null || (r1 = c3557dO0.c) == 0) {
                    int i3 = k;
                }
                TM0 tm0 = new TM0(true, c8060vO02, z2, i2, i3, (c3557dO0 != null || c3557dO0.c == 0) ? l : c3557dO0.b, m, z, !z ? c3557dO0.a.h(c3557dO0.c) : H30.N, n, o, p, i.a, q);
                m92.getClass();
                m92.j(null, tm0);
            }
            c8060vO0 = j;
            C8060vO0 c8060vO022 = c8060vO0;
            if (c3557dO0 != null) {
            }
            q++;
            M92 m922 = d;
            if (c3557dO0 == null) {
            }
            int i22 = c3557dO0 == null ? c3557dO0.b : ((TM0) m922.getValue()).d;
            if (c3557dO0 != null) {
            }
            int i32 = k;
            TM0 tm02 = new TM0(true, c8060vO022, z2, i22, i32, (c3557dO0 != null || c3557dO0.c == 0) ? l : c3557dO0.b, m, z, !z ? c3557dO0.a.h(c3557dO0.c) : H30.N, n, o, p, i.a, q);
            m922.getClass();
            m922.j(null, tm02);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0060 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:26:0x005a, B:28:0x0060, B:29:0x0074, B:31:0x0078, B:32:0x007b), top: B:25:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:26:0x005a, B:28:0x0060, B:29:0x0074, B:31:0x0078, B:32:0x007b), top: B:25:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(CS cs) {
        C3553dN0 c3553dN0;
        int i2;
        InterfaceC3872ee1 interfaceC3872ee1;
        InterfaceC3872ee1 interfaceC3872ee12;
        C3557dO0 c3557dO0;
        C3557dO0 c3557dO02;
        SM0 sm0;
        try {
            if (cs instanceof C3553dN0) {
                c3553dN0 = (C3553dN0) cs;
                int i3 = c3553dN0.U;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c3553dN0.U = i3 - Integer.MIN_VALUE;
                    Object obj = c3553dN0.S;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = c3553dN0.U;
                    C5056jN0 c5056jN0 = a;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he1 = c;
                        c3553dN0.Q = c4625he1;
                        c3553dN0.U = 1;
                        if (c4625he1.d(c3553dN0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee1 = c4625he1;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c3557dO02 = c3553dN0.R;
                            interfaceC3872ee12 = c3553dN0.Q;
                            try {
                                LX2.c(obj);
                                c5056jN0.j();
                                sm0 = new SM0(0, 0, null, null, c3557dO02.a, c3557dO02.b, null, 79);
                                interfaceC3872ee1 = interfaceC3872ee12;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return sm0;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                throw th;
                            }
                        }
                        interfaceC3872ee1 = c3553dN0.Q;
                        LX2.c(obj);
                    }
                    c3557dO0 = i.b;
                    if (c3557dO0 != null) {
                        sm0 = new SM0(1, 0, null, null, null, 0, null, 126);
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return sm0;
                    }
                    F82 f82 = r;
                    if (f82 != null) {
                        f82.g(null);
                    }
                    p = false;
                    j = c3557dO0.a;
                    C8310wO0 c8310wO0 = i.a;
                    i = new QM0(new C8310wO0(c8310wO0.a + 1, c8310wO0.b), null);
                    u.b();
                    c3553dN0.Q = interfaceC3872ee1;
                    c3553dN0.R = c3557dO0;
                    c3553dN0.U = 2;
                    if (h(c3553dN0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3557dO02 = c3557dO0;
                    interfaceC3872ee12 = interfaceC3872ee1;
                    c5056jN0.j();
                    sm0 = new SM0(0, 0, null, null, c3557dO02.a, c3557dO02.b, null, 79);
                    interfaceC3872ee1 = interfaceC3872ee12;
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return sm0;
                }
            }
            c3557dO0 = i.b;
            if (c3557dO0 != null) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee12 = interfaceC3872ee1;
            ((C4625he1) interfaceC3872ee12).f(null);
            throw th;
        }
        c3553dN0 = new C3553dN0(this, cs);
        Object obj2 = c3553dN0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c3553dN0.U;
        C5056jN0 c5056jN02 = a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r2v3, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(CS cs) {
        C3803eN0 c3803eN0;
        EnumC7579tT enumC7579tT;
        int i2;
        C4625he1 c4625he1;
        C5056jN0 c5056jN0;
        InterfaceC3872ee1 interfaceC3872ee1;
        Throwable th;
        Object m2;
        C5056jN0 c5056jN02;
        SM0 sm0;
        try {
            if (cs instanceof C3803eN0) {
                c3803eN0 = (C3803eN0) cs;
                int i3 = c3803eN0.U;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c3803eN0.U = i3 - Integer.MIN_VALUE;
                    Object obj = c3803eN0.S;
                    enumC7579tT = EnumC7579tT.N;
                    i2 = c3803eN0.U;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c3803eN0.Q = this;
                        c4625he1 = c;
                        c3803eN0.R = c4625he1;
                        c3803eN0.U = 1;
                        if (c4625he1.d(c3803eN0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5056jN0 = this;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = c3803eN0.R;
                            c5056jN02 = c3803eN0.Q;
                            try {
                                LX2.c(obj);
                                sm0 = (SM0) obj;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                if (sm0.a == 0) {
                                    c5056jN02.getClass();
                                    d();
                                }
                                return sm0;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        ?? r2 = c3803eN0.R;
                        c5056jN0 = c3803eN0.Q;
                        LX2.c(obj);
                        c4625he1 = r2;
                    }
                    C5056jN0 c5056jN03 = a;
                    c3803eN0.Q = c5056jN0;
                    c3803eN0.R = c4625he1;
                    c3803eN0.U = 2;
                    m2 = c5056jN03.m(c3803eN0);
                    if (m2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee1 = c4625he1;
                    obj = m2;
                    c5056jN02 = c5056jN0;
                    sm0 = (SM0) obj;
                    ((C4625he1) interfaceC3872ee1).f(null);
                    if (sm0.a == 0) {
                    }
                    return sm0;
                }
            }
            C5056jN0 c5056jN032 = a;
            c3803eN0.Q = c5056jN0;
            c3803eN0.R = c4625he1;
            c3803eN0.U = 2;
            m2 = c5056jN032.m(c3803eN0);
            if (m2 != enumC7579tT) {
            }
        } catch (Throwable th3) {
            interfaceC3872ee1 = c4625he1;
            th = th3;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        c3803eN0 = new C3803eN0(this, cs);
        Object obj2 = c3803eN0.S;
        enumC7579tT = EnumC7579tT.N;
        i2 = c3803eN0.U;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0132 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(CS cs) {
        C4054fN0 c4054fN0;
        EnumC7579tT enumC7579tT;
        int i2;
        C3557dO0 c3557dO0;
        C8060vO0 c8060vO0;
        int g2;
        C5056jN0 c5056jN0;
        C8060vO0 c8060vO02;
        C5056jN0 c5056jN02;
        C3557dO0 c3557dO02;
        List h2;
        Object b2;
        List list;
        int i3;
        C3557dO0 c3557dO03;
        C8060vO0 c8060vO03;
        C5807mN0 c5807mN0;
        C8060vO0 c8060vO04;
        if (cs instanceof C4054fN0) {
            c4054fN0 = (C4054fN0) cs;
            int i4 = c4054fN0.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c4054fN0.X = i4 - Integer.MIN_VALUE;
                Object obj = c4054fN0.V;
                enumC7579tT = EnumC7579tT.N;
                i2 = c4054fN0.X;
                if (i2 != 0) {
                    LX2.c(obj);
                    c3557dO0 = i.b;
                    if (c3557dO0 == null) {
                        return new SM0(1, 0, null, null, null, 0, null, 126);
                    }
                    c8060vO0 = c3557dO0.a;
                    if (c8060vO0.e()) {
                        return new SM0(2, 0, null, null, c8060vO0, c3557dO0.b, null, 78);
                    }
                    int i5 = c8060vO0.c;
                    int i6 = c3557dO0.b;
                    if (i5 != i6 || p) {
                        return new SM0(3, 0, null, null, c8060vO0, i6, null, 78);
                    }
                    int i7 = c3557dO0.c;
                    if (i7 != 0) {
                        return new SM0(5, i7, c8060vO0.h(i7), null, c8060vO0, c3557dO0.b, null, 72);
                    }
                    g2 = t.g(1, 7);
                    k = g2;
                    l = c3557dO0.b;
                    m++;
                    i = QM0.a(i, C3557dO0.a(c3557dO0, null, g2, 0, 59));
                    c4054fN0.Q = this;
                    c4054fN0.R = c3557dO0;
                    c4054fN0.S = c8060vO0;
                    c4054fN0.U = g2;
                    c4054fN0.X = 1;
                    if (h(c4054fN0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5056jN0 = this;
                } else if (i2 == 1) {
                    g2 = c4054fN0.U;
                    c8060vO0 = (C8060vO0) c4054fN0.S;
                    C3557dO0 c3557dO04 = (C3557dO0) c4054fN0.R;
                    c5056jN0 = (C5056jN0) c4054fN0.Q;
                    LX2.c(obj);
                    c3557dO0 = c3557dO04;
                } else if (i2 == 2) {
                    g2 = c4054fN0.U;
                    c8060vO02 = (C8060vO0) c4054fN0.S;
                    c3557dO02 = (C3557dO0) c4054fN0.R;
                    c5056jN02 = (C5056jN0) c4054fN0.Q;
                    LX2.c(obj);
                    h2 = c8060vO02.h(g2);
                    if (h2.size() <= 1) {
                        p = false;
                        c5056jN02.j();
                        return new SM0(0, g2, h2, null, c8060vO02, c3557dO02.b, null, 73);
                    }
                    c4054fN0.Q = c5056jN02;
                    c4054fN0.R = c3557dO02;
                    c4054fN0.S = c8060vO02;
                    c4054fN0.T = h2;
                    c4054fN0.U = g2;
                    c4054fN0.X = 3;
                    if (AbstractC4040fJ2.d(500L, c4054fN0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    p = false;
                    if (!h2.isEmpty()) {
                    }
                    c4054fN0.Q = c3557dO02;
                    c4054fN0.R = c8060vO02;
                    c4054fN0.S = h2;
                    c4054fN0.T = null;
                    c4054fN0.U = g2;
                    c4054fN0.X = 4;
                    b2 = c5056jN02.b(r6, c4054fN0);
                    if (b2 != enumC7579tT) {
                    }
                } else {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i8 = c4054fN0.U;
                        List list2 = (List) c4054fN0.S;
                        C8060vO0 c8060vO05 = (C8060vO0) c4054fN0.R;
                        c3557dO03 = (C3557dO0) c4054fN0.Q;
                        LX2.c(obj);
                        list = list2;
                        c8060vO03 = c8060vO05;
                        i3 = i8;
                        c5807mN0 = (C5807mN0) obj;
                        if (c5807mN0 != null) {
                            return new SM0(6, 0, null, null, c8060vO03, c3557dO03.b, null, 78);
                        }
                        List singletonList = Collections.singletonList(c5807mN0);
                        C3557dO0 c3557dO05 = i.b;
                        if (c3557dO05 == null || (c8060vO04 = c3557dO05.a) == null) {
                            c8060vO04 = j;
                        }
                        return new SM0(0, i3, list, singletonList, c8060vO04, c3557dO03.b, null, 65);
                    }
                    g2 = c4054fN0.U;
                    List list3 = (List) c4054fN0.T;
                    c8060vO02 = (C8060vO0) c4054fN0.S;
                    c3557dO02 = (C3557dO0) c4054fN0.R;
                    c5056jN02 = (C5056jN0) c4054fN0.Q;
                    LX2.c(obj);
                    h2 = list3;
                    p = false;
                    C5307kN0 c5307kN0 = !h2.isEmpty() ? new C5307kN0(g2, -1, true) : new C5307kN0(g2, ((Number) h2.get(0)).intValue(), false);
                    c4054fN0.Q = c3557dO02;
                    c4054fN0.R = c8060vO02;
                    c4054fN0.S = h2;
                    c4054fN0.T = null;
                    c4054fN0.U = g2;
                    c4054fN0.X = 4;
                    b2 = c5056jN02.b(c5307kN0, c4054fN0);
                    if (b2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    list = h2;
                    obj = b2;
                    i3 = g2;
                    c3557dO03 = c3557dO02;
                    c8060vO03 = c8060vO02;
                    c5807mN0 = (C5807mN0) obj;
                    if (c5807mN0 != null) {
                    }
                }
                p = true;
                c5056jN0.j();
                c4054fN0.Q = c5056jN0;
                c4054fN0.R = c3557dO0;
                c4054fN0.S = c8060vO0;
                c4054fN0.U = g2;
                c4054fN0.X = 2;
                if (AbstractC4040fJ2.d(850L, c4054fN0) != enumC7579tT) {
                    return enumC7579tT;
                }
                c8060vO02 = c8060vO0;
                c5056jN02 = c5056jN0;
                c3557dO02 = c3557dO0;
                h2 = c8060vO02.h(g2);
                if (h2.size() <= 1) {
                }
            }
        }
        c4054fN0 = new C4054fN0(this, cs);
        Object obj2 = c4054fN0.V;
        enumC7579tT = EnumC7579tT.N;
        i2 = c4054fN0.X;
        if (i2 != 0) {
        }
        p = true;
        c5056jN0.j();
        c4054fN0.Q = c5056jN0;
        c4054fN0.R = c3557dO0;
        c4054fN0.S = c8060vO0;
        c4054fN0.U = g2;
        c4054fN0.X = 2;
        if (AbstractC4040fJ2.d(850L, c4054fN0) != enumC7579tT) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076 A[Catch: all -> 0x008a, TryCatch #1 {all -> 0x008a, blocks: (B:28:0x0070, B:30:0x0076, B:31:0x008e, B:33:0x0098, B:34:0x00b1, B:36:0x00b7, B:39:0x00c1, B:40:0x00da, B:42:0x00ea, B:45:0x00f0, B:47:0x0100, B:49:0x0110, B:50:0x011b, B:51:0x0125, B:53:0x0129, B:57:0x0147, B:59:0x0162), top: B:27:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e A[Catch: all -> 0x008a, TryCatch #1 {all -> 0x008a, blocks: (B:28:0x0070, B:30:0x0076, B:31:0x008e, B:33:0x0098, B:34:0x00b1, B:36:0x00b7, B:39:0x00c1, B:40:0x00da, B:42:0x00ea, B:45:0x00f0, B:47:0x0100, B:49:0x0110, B:50:0x011b, B:51:0x0125, B:53:0x0129, B:57:0x0147, B:59:0x0162), top: B:27:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r11v3, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13, types: [ee1] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(CS cs, Integer num, String str) {
        C4305gN0 c4305gN0;
        int i2;
        String str2;
        Integer num2;
        C4625he1 c4625he1;
        C5056jN0 c5056jN0;
        ?? r3;
        C3557dO0 c3557dO0;
        SM0 sm0;
        C5056jN0 c5056jN02;
        try {
            if (cs instanceof C4305gN0) {
                c4305gN0 = (C4305gN0) cs;
                int i3 = c4305gN0.W;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c4305gN0.W = i3 - Integer.MIN_VALUE;
                    Object obj = c4305gN0.U;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = c4305gN0.W;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c4305gN0.Q = this;
                        str2 = str;
                        c4305gN0.R = str2;
                        num2 = num;
                        c4305gN0.S = num2;
                        c4625he1 = c;
                        c4305gN0.T = c4625he1;
                        c4305gN0.W = 1;
                        if (c4625he1.d(c4305gN0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5056jN0 = this;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r3 = (InterfaceC3872ee1) c4305gN0.R;
                            c5056jN02 = c4305gN0.Q;
                            try {
                                LX2.c(obj);
                                r3 = r3;
                                sm0 = (SM0) obj;
                                c5056jN0 = c5056jN02;
                                c4625he1 = r3;
                                c4625he1.f(null);
                                if (sm0.a == 0) {
                                    u.b();
                                    c5056jN0.getClass();
                                    d();
                                }
                                return sm0;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) r3).f(null);
                                throw th;
                            }
                        }
                        C4625he1 c4625he12 = c4305gN0.T;
                        Integer num3 = c4305gN0.S;
                        String str3 = (String) c4305gN0.R;
                        c5056jN0 = c4305gN0.Q;
                        LX2.c(obj);
                        str2 = str3;
                        c4625he1 = c4625he12;
                        num2 = num3;
                    }
                    c3557dO0 = i.b;
                    if (c3557dO0 != null) {
                        sm0 = new SM0(1, 0, null, null, null, 0, null, 126);
                    } else {
                        int i4 = c3557dO0.c;
                        C8060vO0 c8060vO0 = c3557dO0.a;
                        if (c8060vO0.e()) {
                            sm0 = new SM0(2, 0, null, null, c8060vO0, c3557dO0.b, null, 78);
                        } else {
                            int i5 = c8060vO0.c;
                            int i6 = c3557dO0.b;
                            if (i5 != i6 || p) {
                                sm0 = new SM0(3, 0, null, null, c8060vO0, i6, null, 78);
                            } else if (i4 == 0) {
                                sm0 = new SM0(4, 0, null, null, c8060vO0, i6, null, 78);
                            } else {
                                List h2 = c8060vO0.h(i4);
                                List list = AbstractC7810uO0.a;
                                AbstractC6217o03 a2 = AbstractC7810uO0.a(str2, c8060vO0, c3557dO0.b, i4, h2);
                                if (!(a2 instanceof C7560tO0) && !(a2 instanceof C7060rO0) && num2 != null && new C8704xy0(1, 4, 1).e(num2.intValue())) {
                                    a2 = h2.contains(new Integer(num2.intValue() - 1)) ? new C7560tO0(num2.intValue() - 1) : new C7060rO0(num2.intValue() - 1);
                                }
                                if (a2 instanceof C7560tO0) {
                                    C5056jN0 c5056jN03 = a;
                                    int i7 = ((C7560tO0) a2).a;
                                    c4305gN0.Q = c5056jN0;
                                    c4305gN0.R = c4625he1;
                                    c4305gN0.S = null;
                                    c4305gN0.T = null;
                                    c4305gN0.W = 2;
                                    obj = c5056jN03.f(i7, c4305gN0);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    r3 = c4625he1;
                                    c5056jN02 = c5056jN0;
                                    sm0 = (SM0) obj;
                                    c5056jN0 = c5056jN02;
                                    c4625he1 = r3;
                                } else {
                                    sm0 = new SM0(6, c3557dO0.c, h2, null, c8060vO0, c3557dO0.b, a2, 8);
                                }
                            }
                        }
                    }
                    c4625he1.f(null);
                    if (sm0.a == 0) {
                    }
                    return sm0;
                }
            }
            c3557dO0 = i.b;
            if (c3557dO0 != null) {
            }
            c4625he1.f(null);
            if (sm0.a == 0) {
            }
            return sm0;
        } catch (Throwable th2) {
            th = th2;
            r3 = c4625he1;
            ((C4625he1) r3).f(null);
            throw th;
        }
        c4305gN0 = new C4305gN0(this, cs);
        Object obj2 = c4305gN0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c4305gN0.W;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(CS cs) {
        C4556hN0 c4556hN0;
        int i2;
        C4625he1 c4625he1;
        try {
            if (cs instanceof C4556hN0) {
                c4556hN0 = (C4556hN0) cs;
                int i3 = c4556hN0.T;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c4556hN0.T = i3 - Integer.MIN_VALUE;
                    Object obj = c4556hN0.R;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = c4556hN0.T;
                    if (i2 != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he12 = c;
                        c4556hN0.Q = c4625he12;
                        c4556hN0.T = 1;
                        if (c4625he12.d(c4556hN0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4625he1 = c4625he12;
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4625he1 = c4556hN0.Q;
                        LX2.c(obj);
                    }
                    return (TM0) d.getValue();
                }
            }
            return (TM0) d.getValue();
        } finally {
            c4625he1.f(null);
        }
        c4556hN0 = new C4556hN0(this, cs);
        Object obj2 = c4556hN0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c4556hN0.T;
        if (i2 != 0) {
        }
    }
}
