package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: ft, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C4181ft implements InterfaceC5262kC {
    public static final /* synthetic */ AtomicLongFieldUpdater Q = AtomicLongFieldUpdater.newUpdater(C4181ft.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater R = AtomicLongFieldUpdater.newUpdater(C4181ft.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater S = AtomicLongFieldUpdater.newUpdater(C4181ft.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater T = AtomicLongFieldUpdater.newUpdater(C4181ft.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater U = AtomicReferenceFieldUpdater.newUpdater(C4181ft.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater V = AtomicReferenceFieldUpdater.newUpdater(C4181ft.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater W = AtomicReferenceFieldUpdater.newUpdater(C4181ft.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater X = AtomicReferenceFieldUpdater.newUpdater(C4181ft.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y = AtomicReferenceFieldUpdater.newUpdater(C4181ft.class, Object.class, "closeHandler$volatile");
    public final int N;
    public final InterfaceC0543Ff0 O;
    public final I4 P;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public C4181ft(int i, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.N = i;
        this.O = interfaceC0543Ff0;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Invalid channel capacity: ", i, ", should be >=0").toString());
        }
        AC ac = AbstractC4683ht.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = S.get(this);
        AC ac2 = new AC(0L, null, this, 3);
        this.sendSegment$volatile = ac2;
        this.receiveSegment$volatile = ac2;
        this.bufferEndSegment$volatile = B() ? AbstractC4683ht.a : ac2;
        this.P = interfaceC0543Ff0 != null ? new I4(this, 2) : null;
        this._closeCause$volatile = AbstractC4683ht.s;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object E(C4181ft c4181ft, CS cs) {
        C3679dt c3679dt;
        int i;
        Object F;
        if (cs instanceof C3679dt) {
            c3679dt = (C3679dt) cs;
            int i2 = c3679dt.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3679dt.S = i2 - Integer.MIN_VALUE;
                C3679dt c3679dt2 = c3679dt;
                Object obj = c3679dt2.Q;
                Object obj2 = EnumC7579tT.N;
                i = c3679dt2.S;
                if (i != 0) {
                    LX2.c(obj);
                    AC ac = (AC) V.get(c4181ft);
                    while (!c4181ft.z()) {
                        long andIncrement = R.getAndIncrement(c4181ft);
                        int i3 = AbstractC4683ht.b;
                        long j = andIncrement / i3;
                        int i4 = (int) (andIncrement % i3);
                        if (ac.P != j) {
                            AC p = c4181ft.p(j, ac);
                            if (p == null) {
                                continue;
                            } else {
                                ac = p;
                            }
                        }
                        Object J = c4181ft.J(ac, i4, andIncrement, null);
                        if (J == AbstractC4683ht.m) {
                            throw new IllegalStateException("unexpected".toString());
                        }
                        if (J == AbstractC4683ht.o) {
                            if (andIncrement < c4181ft.w()) {
                                ac.a();
                            }
                        } else {
                            if (J != AbstractC4683ht.n) {
                                ac.a();
                                return J;
                            }
                            c3679dt2.S = 1;
                            F = c4181ft.F(ac, i4, andIncrement, c3679dt2);
                            if (F == obj2) {
                                return obj2;
                            }
                        }
                    }
                    return new C8511xC(c4181ft.s());
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                F = ((C9011zC) obj).a;
                return F;
            }
        }
        c3679dt = new C3679dt(c4181ft, cs);
        C3679dt c3679dt22 = c3679dt;
        Object obj3 = c3679dt22.Q;
        Object obj22 = EnumC7579tT.N;
        i = c3679dt22.S;
        if (i != 0) {
        }
        return F;
    }

    public static final AC c(C4181ft c4181ft, long j, AC ac) {
        Object h;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        long j3;
        c4181ft.getClass();
        AC ac2 = AbstractC4683ht.a;
        C4432gt c4432gt = C4432gt.V;
        loop0: while (true) {
            h = AbstractC5285kH2.h(ac, j, c4432gt);
            if (!SY2.e(h)) {
                GR1 d = SY2.d(h);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
                    GR1 gr1 = (GR1) atomicReferenceFieldUpdater.get(c4181ft);
                    if (gr1.P >= d.P) {
                        break loop0;
                    }
                    if (!d.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c4181ft, gr1, d)) {
                        if (atomicReferenceFieldUpdater.get(c4181ft) != gr1) {
                            if (d.f()) {
                                d.e();
                            }
                        }
                    }
                    if (gr1.f()) {
                        gr1.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean e = SY2.e(h);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = R;
        if (e) {
            c4181ft.q();
            if (ac.P * AbstractC4683ht.b >= atomicLongFieldUpdater2.get(c4181ft)) {
                return null;
            }
            ac.a();
            return null;
        }
        AC ac3 = (AC) SY2.d(h);
        long j4 = ac3.P;
        if (j4 <= j) {
            return ac3;
        }
        long j5 = AbstractC4683ht.b * j4;
        do {
            atomicLongFieldUpdater = Q;
            j2 = atomicLongFieldUpdater.get(c4181ft);
            j3 = 1152921504606846975L & j2;
            if (j3 >= j5) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(c4181ft, j2, j3 + (((int) (j2 >> 60)) << 60)));
        if (j4 * AbstractC4683ht.b >= atomicLongFieldUpdater2.get(c4181ft)) {
            return null;
        }
        ac3.a();
        return null;
    }

    public static final void d(C4181ft c4181ft, Object obj, C1865Ry c1865Ry) {
        TL a;
        InterfaceC0543Ff0 interfaceC0543Ff0 = c4181ft.O;
        if (interfaceC0543Ff0 != null && (a = UO2.a(interfaceC0543Ff0, obj, null)) != null) {
            AbstractC5565lP0.c(c1865Ry.R, a);
        }
        c1865Ry.k(new RK1(c4181ft.v()));
    }

    public static final int e(C4181ft c4181ft, AC ac, int i, Object obj, long j, Object obj2, boolean z) {
        c4181ft.getClass();
        ac.n(i, obj);
        if (z) {
            return c4181ft.K(ac, i, obj, j, obj2, z);
        }
        Object l = ac.l(i);
        if (l == null) {
            if (c4181ft.f(j)) {
                if (ac.k(i, null, AbstractC4683ht.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (ac.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof InterfaceC2388Wy2) {
            ac.n(i, null);
            if (c4181ft.H(l, obj)) {
                ac.o(i, AbstractC4683ht.i);
                return 0;
            }
            R50 r50 = AbstractC4683ht.k;
            if (ac.S.getAndSet((i * 2) + 1, r50) != r50) {
                ac.m(i, true);
            }
            return 5;
        }
        return c4181ft.K(ac, i, obj, j, obj2, z);
    }

    public static void x(C4181ft c4181ft) {
        c4181ft.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = T;
        if ((atomicLongFieldUpdater.addAndGet(c4181ft, 1L) & 4611686018427387904L) == 0) {
            return;
        }
        do {
        } while ((atomicLongFieldUpdater.get(c4181ft) & 4611686018427387904L) != 0);
    }

    public boolean A() {
        return false;
    }

    public final boolean B() {
        long j = S.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(long j, AC ac) {
        AC ac2;
        AC ac3;
        while (ac.P < j && (ac3 = (AC) ac.c()) != null) {
            ac = ac3;
        }
        while (true) {
            if (!ac.d() || (ac2 = (AC) ac.c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = W;
                    GR1 gr1 = (GR1) atomicReferenceFieldUpdater.get(this);
                    if (gr1.P >= ac.P) {
                        return;
                    }
                    if (!ac.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, gr1, ac)) {
                        if (atomicReferenceFieldUpdater.get(this) != gr1) {
                            if (ac.f()) {
                                ac.e();
                            }
                        }
                    }
                    if (gr1.f()) {
                        gr1.e();
                        return;
                    }
                    return;
                }
            }
            ac = ac2;
        }
    }

    public final Object D(CS cs, Object obj) {
        TL a;
        C1865Ry c1865Ry = new C1865Ry(1, UX2.b(cs));
        c1865Ry.w();
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.O;
        if (interfaceC0543Ff0 == null || (a = UO2.a(interfaceC0543Ff0, obj, null)) == null) {
            c1865Ry.k(new RK1(v()));
        } else {
            AbstractC4817iP2.c(a, v());
            c1865Ry.k(new RK1(a));
        }
        Object u = c1865Ry.u();
        return u == EnumC7579tT.N ? u : C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(AC ac, int i, long j, CS cs) {
        C3930et c3930et;
        int i2;
        C9011zC c9011zC;
        C8036vI0 c8036vI0;
        AC ac2;
        if (cs instanceof C3930et) {
            c3930et = (C3930et) cs;
            int i3 = c3930et.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3930et.S = i3 - Integer.MIN_VALUE;
                Object obj = c3930et.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c3930et.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    c3930et.getClass();
                    c3930et.getClass();
                    c3930et.S = 1;
                    C1865Ry a = AbstractC7602tY2.a(UX2.b(c3930et));
                    try {
                        C4776iF1 c4776iF1 = new C4776iF1(a);
                        Object J = J(ac, i, j, c4776iF1);
                        if (J == AbstractC4683ht.m) {
                            c4776iF1.a(ac, i);
                        } else {
                            Object obj2 = AbstractC4683ht.o;
                            InterfaceC0543Ff0 interfaceC0543Ff0 = this.O;
                            InterfaceC5580lT interfaceC5580lT = a.R;
                            if (J == obj2) {
                                if (j < w()) {
                                    ac.a();
                                }
                                AC ac3 = (AC) V.get(this);
                                while (true) {
                                    if (z()) {
                                        a.k(new C9011zC(new C8511xC(s())));
                                        break;
                                    }
                                    long andIncrement = R.getAndIncrement(this);
                                    long j2 = AbstractC4683ht.b;
                                    long j3 = andIncrement / j2;
                                    int i4 = (int) (andIncrement % j2);
                                    if (ac3.P != j3) {
                                        AC p = p(j3, ac3);
                                        if (p != null) {
                                            ac2 = p;
                                        }
                                    } else {
                                        ac2 = ac3;
                                    }
                                    AC ac4 = ac2;
                                    Object J2 = J(ac2, i4, andIncrement, c4776iF1);
                                    if (J2 == AbstractC4683ht.m) {
                                        c4776iF1.a(ac4, i4);
                                        break;
                                    }
                                    if (J2 == AbstractC4683ht.o) {
                                        if (andIncrement < w()) {
                                            ac4.a();
                                        }
                                        ac3 = ac4;
                                    } else {
                                        if (J2 == AbstractC4683ht.n) {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                        ac4.a();
                                        c9011zC = new C9011zC(J2);
                                        c8036vI0 = interfaceC0543Ff0 != null ? new C8036vI0(interfaceC0543Ff0, J2, interfaceC5580lT, 13) : null;
                                    }
                                }
                            } else {
                                ac.a();
                                c9011zC = new C9011zC(J);
                                c8036vI0 = interfaceC0543Ff0 != null ? new C8036vI0(interfaceC0543Ff0, J, interfaceC5580lT, 13) : null;
                            }
                            a.v(c9011zC, c8036vI0);
                        }
                        obj = a.u();
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } catch (Throwable th) {
                        a.E();
                        throw th;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((C9011zC) obj).a;
            }
        }
        c3930et = new C3930et(this, cs);
        Object obj3 = c3930et.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c3930et.S;
        if (i2 != 0) {
        }
        return ((C9011zC) obj3).a;
    }

    public final void G(InterfaceC2388Wy2 interfaceC2388Wy2, boolean z) {
        if (interfaceC2388Wy2 instanceof InterfaceC1761Qy) {
            ((CS) interfaceC2388Wy2).k(new RK1(z ? u() : v()));
            return;
        }
        if (interfaceC2388Wy2 instanceof C4776iF1) {
            ((C4776iF1) interfaceC2388Wy2).N.k(new C9011zC(new C8511xC(s())));
            return;
        }
        if (!(interfaceC2388Wy2 instanceof C2928at)) {
            if (interfaceC2388Wy2 instanceof NR1) {
                ((MR1) ((NR1) interfaceC2388Wy2)).h(this, AbstractC4683ht.l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + interfaceC2388Wy2).toString());
            }
        }
        C2928at c2928at = (C2928at) interfaceC2388Wy2;
        C1865Ry c1865Ry = c2928at.O;
        c2928at.O = null;
        c2928at.N = AbstractC4683ht.l;
        Throwable s = c2928at.P.s();
        if (s == null) {
            c1865Ry.k(Boolean.FALSE);
        } else {
            c1865Ry.k(new RK1(s));
        }
    }

    public final boolean H(Object obj, Object obj2) {
        if (obj instanceof NR1) {
            return ((MR1) ((NR1) obj)).h(this, obj2) == 0;
        }
        boolean z = obj instanceof C4776iF1;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.O;
        if (z) {
            C1865Ry c1865Ry = ((C4776iF1) obj).N;
            return AbstractC4683ht.a(c1865Ry, new C9011zC(obj2), interfaceC0543Ff0 != null ? new C8036vI0(interfaceC0543Ff0, obj2, c1865Ry.R, 13) : null);
        }
        if (!(obj instanceof C2928at)) {
            if (obj instanceof InterfaceC1761Qy) {
                InterfaceC1761Qy interfaceC1761Qy = (InterfaceC1761Qy) obj;
                return AbstractC4683ht.a(interfaceC1761Qy, obj2, interfaceC0543Ff0 != null ? new C8036vI0(interfaceC0543Ff0, obj2, interfaceC1761Qy.h(), 13) : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        C2928at c2928at = (C2928at) obj;
        C1865Ry c1865Ry2 = c2928at.O;
        c2928at.O = null;
        c2928at.N = obj2;
        Boolean bool = Boolean.TRUE;
        InterfaceC0543Ff0 interfaceC0543Ff02 = c2928at.P.O;
        return AbstractC4683ht.a(c1865Ry2, bool, interfaceC0543Ff02 != null ? new C8036vI0(interfaceC0543Ff02, obj2, c1865Ry2.R, 13) : null);
    }

    public final boolean I(Object obj, AC ac, int i) {
        char c;
        boolean z = obj instanceof InterfaceC1761Qy;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (z) {
            return AbstractC4683ht.a((InterfaceC1761Qy) obj, c0589Fq2, null);
        }
        if (!(obj instanceof NR1)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        int h = ((MR1) obj).h(this, c0589Fq2);
        if (h == 0) {
            c = 1;
        } else if (h != 1) {
            c = 3;
            if (h != 2) {
                if (h != 3) {
                    throw new IllegalStateException(("Unexpected internal result: " + h).toString());
                }
                c = 4;
            }
        } else {
            c = 2;
        }
        if (c == 2) {
            ac.n(i, null);
        }
        return c == 1;
    }

    public final Object J(AC ac, int i, long j, Object obj) {
        Object l = ac.l(i);
        AtomicReferenceArray atomicReferenceArray = ac.S;
        AtomicLongFieldUpdater atomicLongFieldUpdater = Q;
        if (l == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC4683ht.n;
                }
                if (ac.k(i, l, obj)) {
                    m();
                    return AbstractC4683ht.m;
                }
            }
        } else if (l == AbstractC4683ht.d && ac.k(i, l, AbstractC4683ht.i)) {
            m();
            Object obj2 = atomicReferenceArray.get(i * 2);
            ac.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = ac.l(i);
            if (l2 == null || l2 == AbstractC4683ht.e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (ac.k(i, l2, AbstractC4683ht.h)) {
                        m();
                        return AbstractC4683ht.o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC4683ht.n;
                    }
                    if (ac.k(i, l2, obj)) {
                        m();
                        return AbstractC4683ht.m;
                    }
                }
            } else {
                if (l2 != AbstractC4683ht.d) {
                    R50 r50 = AbstractC4683ht.j;
                    if (l2 != r50 && l2 != AbstractC4683ht.h) {
                        if (l2 == AbstractC4683ht.l) {
                            m();
                            return AbstractC4683ht.o;
                        }
                        if (l2 != AbstractC4683ht.g && ac.k(i, l2, AbstractC4683ht.f)) {
                            boolean z = l2 instanceof C2492Xy2;
                            if (z) {
                                l2 = ((C2492Xy2) l2).a;
                            }
                            if (I(l2, ac, i)) {
                                ac.o(i, AbstractC4683ht.i);
                                m();
                                Object obj3 = atomicReferenceArray.get(i * 2);
                                ac.n(i, null);
                                return obj3;
                            }
                            ac.o(i, r50);
                            ac.i();
                            if (z) {
                                m();
                            }
                            return AbstractC4683ht.o;
                        }
                    }
                    return AbstractC4683ht.o;
                }
                if (ac.k(i, l2, AbstractC4683ht.i)) {
                    m();
                    Object obj4 = atomicReferenceArray.get(i * 2);
                    ac.n(i, null);
                    return obj4;
                }
            }
        }
    }

    public final int K(AC ac, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = ac.l(i);
            if (l == null) {
                if (!f(j) || z) {
                    if (z) {
                        if (ac.k(i, null, AbstractC4683ht.j)) {
                            ac.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (ac.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (ac.k(i, null, AbstractC4683ht.d)) {
                    return 1;
                }
            } else {
                if (l != AbstractC4683ht.e) {
                    R50 r50 = AbstractC4683ht.k;
                    if (l == r50) {
                        ac.n(i, null);
                        return 5;
                    }
                    if (l == AbstractC4683ht.h) {
                        ac.n(i, null);
                        return 5;
                    }
                    if (l == AbstractC4683ht.l) {
                        ac.n(i, null);
                        q();
                        return 4;
                    }
                    ac.n(i, null);
                    if (l instanceof C2492Xy2) {
                        l = ((C2492Xy2) l).a;
                    }
                    if (H(l, obj)) {
                        ac.o(i, AbstractC4683ht.i);
                        return 0;
                    }
                    if (ac.S.getAndSet((i * 2) + 1, r50) == r50) {
                        return 5;
                    }
                    ac.m(i, true);
                    return 5;
                }
                if (ac.k(i, l, AbstractC4683ht.d)) {
                    return 1;
                }
            }
        }
    }

    public final void L(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        long j3;
        if (B()) {
            return;
        }
        do {
            atomicLongFieldUpdater = S;
        } while (atomicLongFieldUpdater.get(this) <= j);
        int i = AbstractC4683ht.c;
        int i2 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = T;
            if (i2 >= i) {
                do {
                    j2 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j2, 4611686018427387904L + (j2 & 4611686018427387903L)));
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(this);
                    long j5 = atomicLongFieldUpdater2.get(this);
                    long j6 = j5 & 4611686018427387903L;
                    boolean z = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z) {
                        atomicLongFieldUpdater2.compareAndSet(this, j5, j6 + 4611686018427387904L);
                    }
                }
                do {
                    j3 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, j3 & 4611686018427387903L));
                return;
            }
            long j7 = atomicLongFieldUpdater.get(this);
            if (j7 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j7 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ee, code lost:
    
        r5 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f2, code lost:
    
        d(r26, r28, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f5, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00fb, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01d1, code lost:
    
        r2.E();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01d4, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x014c, code lost:
    
        if (r24 >= r5.get(r26)) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x014e, code lost:
    
        r19.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0151, code lost:
    
        r2 = r27;
        r1 = r28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [Ry] */
    @Override // defpackage.HT1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(CS cs, Object obj) {
        AC ac;
        Object obj2;
        ?? r2;
        C1865Ry c1865Ry;
        C0589Fq2 c0589Fq2;
        C1865Ry c1865Ry2;
        AC ac2;
        Object obj3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
        AC ac3 = (AC) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = Q;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean y = y(andIncrement, false);
            int i = AbstractC4683ht.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            long j4 = ac3.P;
            C0589Fq2 c0589Fq22 = C0589Fq2.a;
            EnumC7579tT enumC7579tT = EnumC7579tT.N;
            if (j4 != j3) {
                AC c = c(this, j3, ac3);
                if (c != null) {
                    ac = c;
                } else if (y) {
                    obj2 = D(cs, obj);
                    if (obj2 != enumC7579tT) {
                        return c0589Fq22;
                    }
                }
            } else {
                ac = ac3;
            }
            int e = e(this, ac, i2, obj, j, null, y);
            if (e == 0) {
                ac.a();
                return c0589Fq22;
            }
            if (e == 1) {
                break;
            }
            if (e != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = R;
                if (e == 3) {
                    C1865Ry a = AbstractC7602tY2.a(UX2.b(cs));
                    AC ac4 = ac;
                    try {
                        int e2 = e(this, ac4, i2, obj, j, a, false);
                        try {
                            if (e2 != 0) {
                                if (e2 != 1) {
                                    if (e2 == 2) {
                                        c1865Ry = a;
                                        c0589Fq2 = c0589Fq22;
                                        c1865Ry.a(ac, i2 + i);
                                    } else if (e2 == 4) {
                                        c1865Ry = a;
                                        c0589Fq2 = c0589Fq22;
                                        if (j < atomicLongFieldUpdater2.get(this)) {
                                            ac.a();
                                        }
                                        d(this, obj, c1865Ry);
                                    } else {
                                        if (e2 != 5) {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                        ac.a();
                                        AC ac5 = (AC) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j5 = andIncrement2 & 1152921504606846975L;
                                            boolean y2 = y(andIncrement2, false);
                                            int i3 = AbstractC4683ht.b;
                                            long j6 = i3;
                                            long j7 = j5 / j6;
                                            int i4 = (int) (j5 % j6);
                                            if (ac5.P != j7) {
                                                try {
                                                    AC c2 = c(this, j7, ac5);
                                                    if (c2 != null) {
                                                        c1865Ry2 = a;
                                                        ac2 = c2;
                                                    } else if (y2) {
                                                        break;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    C1865Ry c1865Ry3 = a;
                                                }
                                            } else {
                                                c1865Ry2 = a;
                                                ac2 = ac5;
                                            }
                                            a = c1865Ry2;
                                            AC ac6 = ac2;
                                            int e3 = e(this, ac2, i4, obj, j5, a, y2);
                                            if (e3 == 0) {
                                                c1865Ry = a;
                                                c0589Fq2 = c0589Fq22;
                                                ac6.a();
                                                break;
                                            }
                                            if (e3 == 1) {
                                                break;
                                            }
                                            if (e3 == 2) {
                                                c1865Ry = a;
                                                obj3 = obj;
                                                if (y2) {
                                                    ac6.i();
                                                } else {
                                                    c1865Ry.a(ac6, i4 + i3);
                                                }
                                            } else {
                                                if (e3 == 3) {
                                                    throw new IllegalStateException("unexpected".toString());
                                                }
                                                if (e3 == 4) {
                                                    break;
                                                }
                                                if (e3 == 5) {
                                                    ac6.a();
                                                }
                                                ac5 = ac6;
                                            }
                                        }
                                        d(this, obj3, c1865Ry);
                                        c0589Fq2 = c0589Fq22;
                                    }
                                    obj2 = c1865Ry.u();
                                    if (obj2 != enumC7579tT) {
                                        obj2 = c0589Fq2;
                                    }
                                    if (obj2 != enumC7579tT) {
                                        return c0589Fq2;
                                    }
                                }
                                c1865Ry = a;
                                c0589Fq2 = c0589Fq22;
                                c1865Ry.k(c0589Fq2);
                                obj2 = c1865Ry.u();
                                if (obj2 != enumC7579tT) {
                                }
                                if (obj2 != enumC7579tT) {
                                }
                            } else {
                                c1865Ry = a;
                                c0589Fq2 = c0589Fq22;
                                ac.a();
                            }
                            c1865Ry.k(c0589Fq2);
                            obj2 = c1865Ry.u();
                            if (obj2 != enumC7579tT) {
                            }
                            if (obj2 != enumC7579tT) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r2 = ac4;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r2 = a;
                    }
                } else if (e != 4) {
                    if (e == 5) {
                        ac.a();
                    }
                    ac3 = ac;
                } else {
                    if (j < atomicLongFieldUpdater2.get(this)) {
                        ac.a();
                    }
                    Object D = D(cs, obj);
                    if (D == enumC7579tT) {
                        return D;
                    }
                }
            } else {
                if (!y) {
                    return c0589Fq22;
                }
                ac.i();
                obj2 = D(cs, obj);
                if (obj2 != enumC7579tT) {
                    return c0589Fq22;
                }
            }
        }
        return obj2;
    }

    @Override // defpackage.HT1
    public final boolean b(Throwable th) {
        return h(th, false);
    }

    public final boolean f(long j) {
        return j < S.get(this) || j < R.get(this) + ((long) this.N);
    }

    @Override // defpackage.InterfaceC5025jF1
    public final void g(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        h(cancellationException, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        r3 = defpackage.AbstractC4683ht.s;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        r4 = defpackage.C4181ft.X;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r4.compareAndSet(r13, r3, r14) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r4.get(r13) == r3) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r15 == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        r5 = r9.get(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        if (r9.compareAndSet(r13, r5, (3 << 60) + (r5 & 1152921504606846975L)) == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
    
        q();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if (r11 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
    
        r14 = defpackage.C4181ft.Y;
        r15 = r14.get(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if (r15 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        r0 = defpackage.AbstractC4683ht.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
    
        if (r14.compareAndSet(r13, r15, r0) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x000a, code lost:
    
        if (r15 != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009a, code lost:
    
        if (r14.get(r13) == r15) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
    
        if (r15 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        defpackage.AbstractC1416Np2.h(1, r15);
        ((defpackage.InterfaceC0543Ff0) r15).l(s());
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007e, code lost:
    
        r0 = defpackage.AbstractC4683ht.r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009d, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000c, code lost:
    
        r5 = r9.get(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x004e, code lost:
    
        r5 = r9.get(r13);
        r14 = (int) (r5 >> 60);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0055, code lost:
    
        if (r14 == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0057, code lost:
    
        if (r14 == 1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x005a, code lost:
    
        r14 = r5 & 1152921504606846975L;
        r3 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x006c, code lost:
    
        if (r9.compareAndSet(r13, r5, (r3 << 60) + r14) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (((int) (r5 >> 60)) != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0061, code lost:
    
        r14 = r5 & 1152921504606846975L;
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x002e, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        r7 = defpackage.AbstractC4683ht.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0022, code lost:
    
        if (r9.compareAndSet(r13, r5, (1 << 60) + (r5 & 1152921504606846975L)) == false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(Throwable th, boolean z) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = Q;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x008f, code lost:
    
        r1 = (defpackage.AC) ((defpackage.AbstractC5314kP) defpackage.AbstractC5314kP.O.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AC i(long j) {
        Object obj;
        long j2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2 = W.get(this);
        AC ac = (AC) U.get(this);
        if (ac.P > ((AC) obj2).P) {
            obj2 = ac;
        }
        AC ac2 = (AC) V.get(this);
        if (ac2.P > ((AC) obj2).P) {
            obj2 = ac2;
        }
        AbstractC5314kP abstractC5314kP = (AbstractC5314kP) obj2;
        loop0: while (true) {
            abstractC5314kP.getClass();
            Object obj3 = AbstractC5314kP.N.get(abstractC5314kP);
            R50 r50 = AbstractC5285kH2.a;
            obj = null;
            if (obj3 == r50) {
                break;
            }
            AbstractC5314kP abstractC5314kP2 = (AbstractC5314kP) obj3;
            if (abstractC5314kP2 == null) {
                do {
                    atomicReferenceFieldUpdater = AbstractC5314kP.N;
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC5314kP, null, r50)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC5314kP) == null);
            } else {
                abstractC5314kP = abstractC5314kP2;
            }
        }
        AC ac3 = (AC) abstractC5314kP;
        if (A()) {
            AC ac4 = ac3;
            loop2: do {
                int i = AbstractC4683ht.b - 1;
                while (true) {
                    if (-1 >= i) {
                        break;
                    }
                    j2 = (ac4.P * AbstractC4683ht.b) + i;
                    if (j2 < R.get(this)) {
                        break loop2;
                    }
                    while (true) {
                        Object l = ac4.l(i);
                        if (l != null && l != AbstractC4683ht.e) {
                            if (l == AbstractC4683ht.d) {
                                break loop2;
                            }
                        } else {
                            if (ac4.k(i, l, AbstractC4683ht.l)) {
                                ac4.i();
                                break;
                            }
                        }
                    }
                    i--;
                }
            } while (ac4 != null);
            j2 = -1;
            if (j2 != -1) {
                k(j2);
            }
        }
        loop5: for (AC ac5 = ac3; ac5 != null; ac5 = (AC) ((AbstractC5314kP) AbstractC5314kP.O.get(ac5))) {
            for (int i2 = AbstractC4683ht.b - 1; -1 < i2; i2--) {
                if ((ac5.P * AbstractC4683ht.b) + i2 < j) {
                    break loop5;
                }
                while (true) {
                    Object l2 = ac5.l(i2);
                    if (l2 != null && l2 != AbstractC4683ht.e) {
                        if (!(l2 instanceof C2492Xy2)) {
                            if (!(l2 instanceof InterfaceC2388Wy2)) {
                                break;
                            }
                            if (ac5.k(i2, l2, AbstractC4683ht.l)) {
                                obj = FX2.b(obj, l2);
                                ac5.m(i2, true);
                                break;
                            }
                        } else {
                            if (ac5.k(i2, l2, AbstractC4683ht.l)) {
                                obj = FX2.b(obj, ((C2492Xy2) l2).a);
                                ac5.m(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (ac5.k(i2, l2, AbstractC4683ht.l)) {
                            ac5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    G((InterfaceC2388Wy2) arrayList.get(size), true);
                }
            } else {
                G((InterfaceC2388Wy2) obj, true);
            }
        }
        return ac3;
    }

    @Override // defpackage.InterfaceC5025jF1
    public final C2928at iterator() {
        return new C2928at(this);
    }

    @Override // defpackage.InterfaceC5025jF1
    public final Object j(CS cs) {
        return E(this, cs);
    }

    public final void k(long j) {
        TL a;
        AC ac = (AC) V.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = R;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(this.N + j2, S.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j2, j2 + 1)) {
                long j3 = AbstractC4683ht.b;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (ac.P != j4) {
                    AC p = p(j4, ac);
                    if (p == null) {
                        continue;
                    } else {
                        ac = p;
                    }
                }
                Object J = J(ac, i, j2, null);
                if (J != AbstractC4683ht.o) {
                    ac.a();
                    InterfaceC0543Ff0 interfaceC0543Ff0 = this.O;
                    if (interfaceC0543Ff0 != null && (a = UO2.a(interfaceC0543Ff0, J, null)) != null) {
                        throw a;
                    }
                } else if (j2 < w()) {
                    ac.a();
                }
            }
        }
    }

    @Override // defpackage.HT1
    public final void l(AC0 ac0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = Y;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, ac0)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            R50 r50 = AbstractC4683ht.q;
            if (obj != r50) {
                if (obj == AbstractC4683ht.r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            R50 r502 = AbstractC4683ht.r;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, r50, r502)) {
                if (atomicReferenceFieldUpdater.get(this) != r50) {
                    break;
                }
            }
            ac0.l(s());
            return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x00c4, code lost:
    
        if ((r0.addAndGet(r16, r14 - r9) & 4611686018427387904L) != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00cd, code lost:
    
        if ((r0.get(r16) & 4611686018427387904L) == 0) goto L144;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m() {
        Object h;
        if (B()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = W;
        AC ac = (AC) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = S.getAndIncrement(this);
            long j = andIncrement / AbstractC4683ht.b;
            if (w() <= andIncrement) {
                if (ac.P < j && ac.c() != null) {
                    C(j, ac);
                }
                x(this);
                return;
            }
            if (ac.P != j) {
                C4432gt c4432gt = C4432gt.V;
                while (true) {
                    h = AbstractC5285kH2.h(ac, j, c4432gt);
                    if (!SY2.e(h)) {
                        GR1 d = SY2.d(h);
                        while (true) {
                            GR1 gr1 = (GR1) atomicReferenceFieldUpdater.get(this);
                            if (gr1.P >= d.P) {
                                break;
                            }
                            if (!d.j()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, gr1, d)) {
                                if (atomicReferenceFieldUpdater.get(this) != gr1) {
                                    if (d.f()) {
                                        d.e();
                                    }
                                }
                            }
                            if (gr1.f()) {
                                gr1.e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                AC ac2 = null;
                if (SY2.e(h)) {
                    q();
                    C(j, ac);
                    x(this);
                } else {
                    AC ac3 = (AC) SY2.d(h);
                    long j2 = ac3.P;
                    if (j2 > j) {
                        long j3 = j2 * AbstractC4683ht.b;
                        if (S.compareAndSet(this, andIncrement + 1, j3)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = T;
                        } else {
                            x(this);
                        }
                    } else {
                        ac2 = ac3;
                    }
                }
                if (ac2 == null) {
                    continue;
                } else {
                    ac = ac2;
                }
            }
            int i = (int) (andIncrement % AbstractC4683ht.b);
            Object l = ac.l(i);
            boolean z = l instanceof InterfaceC2388Wy2;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = R;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !ac.k(i, l, AbstractC4683ht.g)) {
                while (true) {
                    Object l2 = ac.l(i);
                    if (!(l2 instanceof InterfaceC2388Wy2)) {
                        if (l2 != AbstractC4683ht.j) {
                            if (l2 != null) {
                                if (l2 == AbstractC4683ht.d || l2 == AbstractC4683ht.h || l2 == AbstractC4683ht.i || l2 == AbstractC4683ht.k || l2 == AbstractC4683ht.l) {
                                    break loop0;
                                }
                                if (l2 != AbstractC4683ht.f) {
                                    throw new IllegalStateException(("Unexpected cell state: " + l2).toString());
                                }
                            } else if (ac.k(i, l2, AbstractC4683ht.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                        if (ac.k(i, l2, new C2492Xy2((InterfaceC2388Wy2) l2))) {
                            break loop0;
                        }
                    } else if (ac.k(i, l2, AbstractC4683ht.g)) {
                        if (I(l2, ac, i)) {
                            ac.o(i, AbstractC4683ht.d);
                            break;
                        } else {
                            ac.o(i, AbstractC4683ht.j);
                            ac.i();
                        }
                    }
                }
            } else if (I(l, ac, i)) {
                ac.o(i, AbstractC4683ht.d);
                break;
            } else {
                ac.o(i, AbstractC4683ht.j);
                ac.i();
                x(this);
            }
        }
        x(this);
    }

    @Override // defpackage.InterfaceC5025jF1
    public final Object n() {
        AC ac;
        AtomicLongFieldUpdater atomicLongFieldUpdater = R;
        long j = atomicLongFieldUpdater.get(this);
        long j2 = Q.get(this);
        if (y(j2, true)) {
            return new C8511xC(s());
        }
        long j3 = j2 & 1152921504606846975L;
        Object obj = C9011zC.b;
        if (j >= j3) {
            return obj;
        }
        Object obj2 = AbstractC4683ht.k;
        AC ac2 = (AC) V.get(this);
        while (!z()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = AbstractC4683ht.b;
            long j5 = andIncrement / j4;
            int i = (int) (andIncrement % j4);
            if (ac2.P != j5) {
                AC p = p(j5, ac2);
                if (p == null) {
                    continue;
                } else {
                    ac = p;
                }
            } else {
                ac = ac2;
            }
            Object J = J(ac, i, andIncrement, obj2);
            if (J == AbstractC4683ht.m) {
                InterfaceC2388Wy2 interfaceC2388Wy2 = obj2 instanceof InterfaceC2388Wy2 ? (InterfaceC2388Wy2) obj2 : null;
                if (interfaceC2388Wy2 != null) {
                    interfaceC2388Wy2.a(ac, i);
                }
                L(andIncrement);
                ac.i();
            } else if (J == AbstractC4683ht.o) {
                if (andIncrement < w()) {
                    ac.a();
                }
                ac2 = ac;
            } else {
                if (J == AbstractC4683ht.n) {
                    throw new IllegalStateException("unexpected".toString());
                }
                ac.a();
                obj = J;
            }
            return obj;
        }
        return new C8511xC(s());
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return r1;
     */
    @Override // defpackage.HT1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o(Object obj) {
        AC ac;
        AC ac2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = Q;
        boolean z = y(atomicLongFieldUpdater.get(this), false) ? false : !f(r0 & 1152921504606846975L);
        C8761yC c8761yC = C9011zC.b;
        if (!z) {
            InterfaceC8118vc2 interfaceC8118vc2 = AbstractC4683ht.j;
            AC ac3 = (AC) U.get(this);
            while (true) {
                long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
                long j = andIncrement & 1152921504606846975L;
                boolean y = y(andIncrement, false);
                int i = AbstractC4683ht.b;
                long j2 = i;
                long j3 = j / j2;
                int i2 = (int) (j % j2);
                if (ac3.P != j3) {
                    AC c = c(this, j3, ac3);
                    if (c != null) {
                        ac = c;
                    } else if (y) {
                        return new C8511xC(v());
                    }
                } else {
                    ac = ac3;
                }
                AC ac4 = ac;
                int e = e(this, ac, i2, obj, j, interfaceC8118vc2, y);
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (e == 0) {
                    ac4.a();
                    break;
                }
                if (e == 1) {
                    break;
                }
                if (e == 2) {
                    if (y) {
                        ac4.i();
                        return new C8511xC(v());
                    }
                    InterfaceC2388Wy2 interfaceC2388Wy2 = interfaceC8118vc2 instanceof InterfaceC2388Wy2 ? (InterfaceC2388Wy2) interfaceC8118vc2 : null;
                    if (interfaceC2388Wy2 != null) {
                        ac2 = ac4;
                        interfaceC2388Wy2.a(ac2, i2 + i);
                    } else {
                        ac2 = ac4;
                    }
                    ac2.i();
                    return c8761yC;
                }
                if (e == 3) {
                    throw new IllegalStateException("unexpected".toString());
                }
                if (e == 4) {
                    if (j < R.get(this)) {
                        ac4.a();
                    }
                    return new C8511xC(v());
                }
                if (e == 5) {
                    ac4.a();
                }
                ac3 = ac4;
            }
        } else {
            return c8761yC;
        }
    }

    public final AC p(long j, AC ac) {
        Object h;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        AC ac2 = AbstractC4683ht.a;
        C4432gt c4432gt = C4432gt.V;
        loop0: while (true) {
            h = AbstractC5285kH2.h(ac, j, c4432gt);
            if (!SY2.e(h)) {
                GR1 d = SY2.d(h);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
                    GR1 gr1 = (GR1) atomicReferenceFieldUpdater.get(this);
                    if (gr1.P >= d.P) {
                        break loop0;
                    }
                    if (!d.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, gr1, d)) {
                        if (atomicReferenceFieldUpdater.get(this) != gr1) {
                            if (d.f()) {
                                d.e();
                            }
                        }
                    }
                    if (gr1.f()) {
                        gr1.e();
                    }
                }
            } else {
                break;
            }
        }
        if (SY2.e(h)) {
            q();
            if (ac.P * AbstractC4683ht.b >= w()) {
                return null;
            }
            ac.a();
            return null;
        }
        AC ac3 = (AC) SY2.d(h);
        boolean B = B();
        long j3 = ac3.P;
        if (!B && j <= S.get(this) / AbstractC4683ht.b) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = W;
                GR1 gr12 = (GR1) atomicReferenceFieldUpdater2.get(this);
                if (gr12.P >= j3) {
                    break;
                }
                if (!ac3.j()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, gr12, ac3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != gr12) {
                        if (ac3.f()) {
                            ac3.e();
                        }
                    }
                }
                if (gr12.f()) {
                    gr12.e();
                }
            }
        }
        if (j3 <= j) {
            return ac3;
        }
        long j4 = AbstractC4683ht.b * j3;
        do {
            atomicLongFieldUpdater = R;
            j2 = atomicLongFieldUpdater.get(this);
            if (j2 >= j4) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, j4));
        if (j3 * AbstractC4683ht.b >= w()) {
            return null;
        }
        ac3.a();
        return null;
    }

    @Override // defpackage.HT1
    public final boolean q() {
        return y(Q.get(this), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [Ry] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Object, ft] */
    @Override // defpackage.InterfaceC5025jF1
    public final Object r(CS cs) {
        AC ac;
        ?? r14;
        C1865Ry c1865Ry;
        C8036vI0 c8036vI0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
        AC ac2 = (AC) atomicReferenceFieldUpdater.get(this);
        while (!z()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = R;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j = AbstractC4683ht.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (ac2.P != j2) {
                AC p = p(j2, ac2);
                if (p == null) {
                    continue;
                } else {
                    ac = p;
                }
            } else {
                ac = ac2;
            }
            Object J = J(ac, i, andIncrement, null);
            R50 r50 = AbstractC4683ht.m;
            if (J == r50) {
                throw new IllegalStateException("unexpected".toString());
            }
            R50 r502 = AbstractC4683ht.o;
            if (J == r502) {
                if (andIncrement < w()) {
                    ac.a();
                }
                ac2 = ac;
            } else {
                if (J != AbstractC4683ht.n) {
                    ac.a();
                    return J;
                }
                C1865Ry a = AbstractC7602tY2.a(UX2.b(cs));
                try {
                    Object J2 = J(ac, i, andIncrement, a);
                    try {
                        if (J2 == r50) {
                            c1865Ry = a;
                            c1865Ry.a(ac, i);
                        } else {
                            c1865Ry = a;
                            InterfaceC0543Ff0 interfaceC0543Ff0 = this.O;
                            InterfaceC5580lT interfaceC5580lT = c1865Ry.R;
                            if (J2 == r502) {
                                if (andIncrement < w()) {
                                    ac.a();
                                }
                                AC ac3 = (AC) atomicReferenceFieldUpdater.get(this);
                                while (true) {
                                    if (z()) {
                                        c1865Ry.k(new RK1(u()));
                                        break;
                                    }
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                    long j3 = AbstractC4683ht.b;
                                    long j4 = andIncrement2 / j3;
                                    int i2 = (int) (andIncrement2 % j3);
                                    if (ac3.P != j4) {
                                        AC p2 = p(j4, ac3);
                                        if (p2 != null) {
                                            ac3 = p2;
                                        }
                                    }
                                    InterfaceC5580lT interfaceC5580lT2 = interfaceC5580lT;
                                    InterfaceC0543Ff0 interfaceC0543Ff02 = interfaceC0543Ff0;
                                    J2 = J(ac3, i2, andIncrement2, c1865Ry);
                                    if (J2 == AbstractC4683ht.m) {
                                        c1865Ry.a(ac3, i2);
                                        break;
                                    }
                                    if (J2 == AbstractC4683ht.o) {
                                        if (andIncrement2 < w()) {
                                            ac3.a();
                                        }
                                        interfaceC5580lT = interfaceC5580lT2;
                                        interfaceC0543Ff0 = interfaceC0543Ff02;
                                    } else {
                                        if (J2 == AbstractC4683ht.n) {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                        ac3.a();
                                        c8036vI0 = interfaceC0543Ff02 != null ? new C8036vI0(interfaceC0543Ff02, J2, interfaceC5580lT2, 13) : null;
                                    }
                                }
                            } else {
                                ac.a();
                                c8036vI0 = interfaceC0543Ff0 != null ? new C8036vI0(interfaceC0543Ff0, J2, interfaceC5580lT, 13) : null;
                            }
                            c1865Ry.v(J2, c8036vI0);
                        }
                        return c1865Ry.u();
                    } catch (Throwable th) {
                        th = th;
                        r14 = r50;
                        r14.E();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r14 = a;
                }
            }
        }
        Throwable u = u();
        int i3 = AbstractC8998z82.a;
        throw u;
    }

    public final Throwable s() {
        return (Throwable) X.get(this);
    }

    public final C1476Oe2 t() {
        C3179bt c3179bt = C3179bt.V;
        AbstractC1416Np2.h(3, c3179bt);
        C3429ct c3429ct = C3429ct.V;
        AbstractC1416Np2.h(3, c3429ct);
        return new C1476Oe2(this, c3179bt, c3429ct, this.P, 14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x01bc, code lost:
    
        r3 = (defpackage.AC) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c3, code lost:
    
        if (r3 != null) goto L95;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String obj;
        StringBuilder sb = new StringBuilder();
        int i = (int) (Q.get(this) >> 60);
        if (i == 2) {
            sb.append("closed,");
        } else if (i == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.N + ',');
        sb.append("data=[");
        int i2 = 0;
        List m = TK.m(V.get(this), U.get(this), W.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : m) {
            if (((AC) obj2) != AbstractC4683ht.a) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((AC) next).P;
            do {
                Object next2 = it.next();
                long j2 = ((AC) next2).P;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        AC ac = (AC) next;
        long j3 = R.get(this);
        long w = w();
        loop2: while (true) {
            int i3 = AbstractC4683ht.b;
            int i4 = i2;
            while (true) {
                if (i4 >= i3) {
                    break;
                }
                long j4 = (ac.P * AbstractC4683ht.b) + i4;
                if (j4 >= w && j4 >= j3) {
                    break loop2;
                }
                Object l = ac.l(i4);
                Object obj3 = ac.S.get(i4 * 2);
                if (l instanceof InterfaceC1761Qy) {
                    obj = (j4 >= j3 || j4 < w) ? (j4 >= w || j4 < j3) ? "cont" : "send" : "receive";
                } else if (l instanceof NR1) {
                    obj = (j4 >= j3 || j4 < w) ? (j4 >= w || j4 < j3) ? "select" : "onSend" : "onReceive";
                } else if (l instanceof C4776iF1) {
                    obj = "receiveCatching";
                } else if (l instanceof C2492Xy2) {
                    obj = "EB(" + l + ')';
                } else if (TX2.b(l, AbstractC4683ht.f) ? true : TX2.b(l, AbstractC4683ht.g)) {
                    obj = "resuming_sender";
                } else if (l == null ? true : l.equals(AbstractC4683ht.e) ? true : TX2.b(l, AbstractC4683ht.i) ? true : TX2.b(l, AbstractC4683ht.h) ? true : TX2.b(l, AbstractC4683ht.k) ? true : TX2.b(l, AbstractC4683ht.j) ? true : TX2.b(l, AbstractC4683ht.l)) {
                    i4++;
                } else {
                    obj = l.toString();
                }
                if (obj3 != null) {
                    sb.append("(" + obj + ',' + obj3 + "),");
                } else {
                    sb.append(obj + ',');
                }
                i4++;
            }
            i2 = 0;
        }
        if (AbstractC1564Pa2.N(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append("]");
        return sb.toString();
    }

    public final Throwable u() {
        Throwable s = s();
        return s == null ? new NoSuchElementException("Channel was closed") : s;
    }

    public final Throwable v() {
        Throwable s = s();
        return s == null ? new IllegalStateException("Channel was closed") : s;
    }

    public final long w() {
        return Q.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x00c6, code lost:
    
        r0 = (defpackage.AC) ((defpackage.AbstractC5314kP) defpackage.AbstractC5314kP.O.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i == 0 || i == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = R;
        if (i == 2) {
            i(j & 1152921504606846975L);
            if (z) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
                    AC ac = (AC) atomicReferenceFieldUpdater.get(this);
                    long j2 = atomicLongFieldUpdater.get(this);
                    if (w() <= j2) {
                        break;
                    }
                    long j3 = AbstractC4683ht.b;
                    long j4 = j2 / j3;
                    if (ac.P != j4 && (ac = p(j4, ac)) == null) {
                        if (((AC) atomicReferenceFieldUpdater.get(this)).P < j4) {
                            break;
                        }
                    } else {
                        ac.a();
                        int i2 = (int) (j2 % j3);
                        while (true) {
                            Object l = ac.l(i2);
                            if (l == null || l == AbstractC4683ht.e) {
                                if (ac.k(i2, l, AbstractC4683ht.h)) {
                                    m();
                                    break;
                                }
                            } else {
                                if (l == AbstractC4683ht.d) {
                                    return false;
                                }
                                if (l != AbstractC4683ht.j && l != AbstractC4683ht.l && l != AbstractC4683ht.i && l != AbstractC4683ht.h) {
                                    if (l == AbstractC4683ht.g) {
                                        return false;
                                    }
                                    if (l != AbstractC4683ht.f && j2 == atomicLongFieldUpdater.get(this)) {
                                        return false;
                                    }
                                }
                            }
                        }
                        R.compareAndSet(this, j2, j2 + 1);
                    }
                }
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException(AbstractC4244g8.j("unexpected close status: ", i).toString());
            }
            AC i3 = i(j & 1152921504606846975L);
            TL tl = null;
            Object obj = null;
            loop0: do {
                int i4 = AbstractC4683ht.b - 1;
                while (true) {
                    if (-1 >= i4) {
                        break;
                    }
                    long j5 = (i3.P * AbstractC4683ht.b) + i4;
                    while (true) {
                        Object l2 = i3.l(i4);
                        if (l2 == AbstractC4683ht.i) {
                            break loop0;
                        }
                        R50 r50 = AbstractC4683ht.d;
                        AtomicReferenceArray atomicReferenceArray = i3.S;
                        InterfaceC0543Ff0 interfaceC0543Ff0 = this.O;
                        if (l2 == r50) {
                            if (j5 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (i3.k(i4, l2, AbstractC4683ht.l)) {
                                if (interfaceC0543Ff0 != null) {
                                    tl = UO2.a(interfaceC0543Ff0, atomicReferenceArray.get(i4 * 2), tl);
                                }
                                i3.n(i4, null);
                                i3.i();
                            }
                        } else if (l2 == AbstractC4683ht.e || l2 == null) {
                            if (i3.k(i4, l2, AbstractC4683ht.l)) {
                                i3.i();
                                break;
                            }
                        } else if (!(l2 instanceof InterfaceC2388Wy2) && !(l2 instanceof C2492Xy2)) {
                            R50 r502 = AbstractC4683ht.g;
                            if (l2 == r502 || l2 == AbstractC4683ht.f) {
                                break loop0;
                            }
                            if (l2 != r502) {
                                break;
                            }
                        } else {
                            if (j5 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            InterfaceC2388Wy2 interfaceC2388Wy2 = l2 instanceof C2492Xy2 ? ((C2492Xy2) l2).a : (InterfaceC2388Wy2) l2;
                            if (i3.k(i4, l2, AbstractC4683ht.l)) {
                                if (interfaceC0543Ff0 != null) {
                                    tl = UO2.a(interfaceC0543Ff0, atomicReferenceArray.get(i4 * 2), tl);
                                }
                                obj = FX2.b(obj, interfaceC2388Wy2);
                                i3.n(i4, null);
                                i3.i();
                            }
                        }
                    }
                    i4--;
                }
            } while (i3 != null);
            if (obj != null) {
                if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        G((InterfaceC2388Wy2) arrayList.get(size), false);
                    }
                } else {
                    G((InterfaceC2388Wy2) obj, false);
                }
            }
            if (tl != null) {
                throw tl;
            }
        }
        return true;
    }

    public final boolean z() {
        return y(Q.get(this), true);
    }
}
