package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public class ET1 implements BT1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(ET1.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(ET1.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(ET1.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(ET1.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(ET1.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final int a;
    public final C6428or1 b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public ET1(int i, int i2) {
        this.a = i;
        if (i <= 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("Semaphore should have at least 1 permit, but had ", i).toString());
        }
        if (i2 < 0 || i2 > i) {
            throw new IllegalArgumentException(AbstractC4244g8.j("The number of acquired permits should be in 0..", i).toString());
        }
        GT1 gt1 = new GT1(0L, null, 2);
        this.head$volatile = gt1;
        this.tail$volatile = gt1;
        this._availablePermits$volatile = i - i2;
        this.b = new C6428or1(this, 20);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0025, code lost:
    
        r5.v(r3, r4.b);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(CS cs) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i;
        do {
            atomicIntegerFieldUpdater = g;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i = this.a;
        } while (andDecrement > i);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (andDecrement > 0) {
            return c0589Fq2;
        }
        C1865Ry a = AbstractC7602tY2.a(UX2.b(cs));
        try {
            if (!b(a)) {
                while (true) {
                    int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                    if (andDecrement2 <= i) {
                        if (andDecrement2 > 0) {
                            break;
                        }
                        if (b(a)) {
                            break;
                        }
                    }
                }
            }
            Object u = a.u();
            EnumC7579tT enumC7579tT = EnumC7579tT.N;
            if (u != enumC7579tT) {
                u = c0589Fq2;
            }
            return u == enumC7579tT ? u : c0589Fq2;
        } catch (Throwable th) {
            a.E();
            throw th;
        }
    }

    public final boolean b(InterfaceC2388Wy2 interfaceC2388Wy2) {
        Object h;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        GT1 gt1 = (GT1) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f.getAndIncrement(this);
        CT1 ct1 = CT1.V;
        long j = andIncrement / FT1.f;
        loop0: while (true) {
            h = AbstractC5285kH2.h(gt1, j, ct1);
            if (!SY2.e(h)) {
                GR1 d2 = SY2.d(h);
                while (true) {
                    GR1 gr1 = (GR1) atomicReferenceFieldUpdater.get(this);
                    if (gr1.P >= d2.P) {
                        break loop0;
                    }
                    if (!d2.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, gr1, d2)) {
                        if (atomicReferenceFieldUpdater.get(this) != gr1) {
                            if (d2.f()) {
                                d2.e();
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
        GT1 gt12 = (GT1) SY2.d(h);
        int i = (int) (andIncrement % FT1.f);
        AtomicReferenceArray atomicReferenceArray = gt12.R;
        while (!atomicReferenceArray.compareAndSet(i, null, interfaceC2388Wy2)) {
            if (atomicReferenceArray.get(i) != null) {
                R50 r50 = FT1.b;
                R50 r502 = FT1.c;
                while (!atomicReferenceArray.compareAndSet(i, r50, r502)) {
                    if (atomicReferenceArray.get(i) != r50) {
                        return false;
                    }
                }
                ((InterfaceC1761Qy) interfaceC2388Wy2).v(C0589Fq2.a, this.b);
                return true;
            }
        }
        interfaceC2388Wy2.a(gt12, i);
        return true;
    }

    public final void c() {
        int i;
        Object h;
        boolean z;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i2 = this.a;
            if (andIncrement >= i2) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i2) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i2).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            GT1 gt1 = (GT1) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = d.getAndIncrement(this);
            long j = andIncrement2 / FT1.f;
            DT1 dt1 = DT1.V;
            while (true) {
                h = AbstractC5285kH2.h(gt1, j, dt1);
                if (SY2.e(h)) {
                    break;
                }
                GR1 d2 = SY2.d(h);
                while (true) {
                    GR1 gr1 = (GR1) atomicReferenceFieldUpdater.get(this);
                    if (gr1.P >= d2.P) {
                        break;
                    }
                    if (!d2.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, gr1, d2)) {
                        if (atomicReferenceFieldUpdater.get(this) != gr1) {
                            if (d2.f()) {
                                d2.e();
                            }
                        }
                    }
                    if (gr1.f()) {
                        gr1.e();
                    }
                }
            }
            GT1 gt12 = (GT1) SY2.d(h);
            gt12.a();
            z = false;
            if (gt12.P <= j) {
                int i3 = (int) (andIncrement2 % FT1.f);
                R50 r50 = FT1.b;
                AtomicReferenceArray atomicReferenceArray = gt12.R;
                Object andSet = atomicReferenceArray.getAndSet(i3, r50);
                if (andSet == null) {
                    int i4 = FT1.a;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (atomicReferenceArray.get(i3) == FT1.c) {
                            z = true;
                            break;
                        }
                    }
                    R50 r502 = FT1.b;
                    R50 r503 = FT1.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i3, r502, r503)) {
                            if (atomicReferenceArray.get(i3) != r502) {
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                    z = !z;
                } else if (andSet != FT1.e) {
                    boolean z2 = andSet instanceof InterfaceC1761Qy;
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    if (!z2) {
                        if (!(andSet instanceof NR1)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        if (((MR1) ((NR1) andSet)).h(this, c0589Fq2) != 0) {
                        }
                        z = true;
                        break;
                        break;
                    }
                    InterfaceC1761Qy interfaceC1761Qy = (InterfaceC1761Qy) andSet;
                    R50 t = interfaceC1761Qy.t(c0589Fq2, this.b);
                    if (t != null) {
                        interfaceC1761Qy.K(t);
                        z = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z);
    }
}
