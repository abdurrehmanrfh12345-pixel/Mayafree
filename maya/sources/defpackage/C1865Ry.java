package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: Ry, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C1865Ry extends AbstractC6850qY implements InterfaceC1761Qy, InterfaceC7829uT, InterfaceC2388Wy2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater S = AtomicIntegerFieldUpdater.newUpdater(C1865Ry.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater T = AtomicReferenceFieldUpdater.newUpdater(C1865Ry.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater U = AtomicReferenceFieldUpdater.newUpdater(C1865Ry.class, Object.class, "_parentHandle$volatile");
    public final CS Q;
    public final InterfaceC5580lT R;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public C1865Ry(int i, CS cs) {
        super(i);
        this.Q = cs;
        this.R = cs.h();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C8971z2.N;
    }

    public static void B(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public static Object G(InterfaceC2003Tg1 interfaceC2003Tg1, Object obj, int i, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if ((obj instanceof RL) || !IJ2.b(i)) {
            return obj;
        }
        if (interfaceC0543Ff0 != null || (interfaceC2003Tg1 instanceof InterfaceC1138Ky)) {
            return new PL(obj, interfaceC2003Tg1 instanceof InterfaceC1138Ky ? (InterfaceC1138Ky) interfaceC2003Tg1 : null, interfaceC0543Ff0, (CancellationException) null, 16);
        }
        return obj;
    }

    public final boolean A() {
        if (this.P == 2) {
            if (C6350oY.U.get((C6350oY) this.Q) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC1761Qy
    public final R50 C(Throwable th) {
        return H(new RL(th, false), null);
    }

    public String D() {
        return "CancellableContinuation";
    }

    public final void E() {
        CS cs = this.Q;
        Throwable th = null;
        C6350oY c6350oY = cs instanceof C6350oY ? (C6350oY) cs : null;
        if (c6350oY == null) {
            return;
        }
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C6350oY.U;
            Object obj = atomicReferenceFieldUpdater.get(c6350oY);
            R50 r50 = AbstractC5042jJ2.b;
            if (obj != r50) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(c6350oY, obj, null)) {
                    if (atomicReferenceFieldUpdater.get(c6350oY) != obj) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                th = (Throwable) obj;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(c6350oY, r50, this)) {
                if (atomicReferenceFieldUpdater.get(c6350oY) != r50) {
                    break;
                }
            }
        }
        if (th == null) {
            return;
        }
        q();
        p(th);
    }

    public final void F(Object obj, int i, InterfaceC0543Ff0 interfaceC0543Ff0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC2003Tg1) {
                Object G = G((InterfaceC2003Tg1) obj2, obj, i, interfaceC0543Ff0);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, G)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!A()) {
                    q();
                }
                r(i);
                return;
            }
            if (obj2 instanceof C1969Sy) {
                C1969Sy c1969Sy = (C1969Sy) obj2;
                c1969Sy.getClass();
                if (C1969Sy.c.compareAndSet(c1969Sy, 0, 1)) {
                    if (interfaceC0543Ff0 != null) {
                        n(interfaceC0543Ff0, c1969Sy.a);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    public final R50 H(Object obj, InterfaceC0543Ff0 interfaceC0543Ff0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z = obj2 instanceof InterfaceC2003Tg1;
            R50 r50 = AbstractC1675Qc1.a;
            if (!z) {
                boolean z2 = obj2 instanceof PL;
                return null;
            }
            Object G = G((InterfaceC2003Tg1) obj2, obj, this.P, interfaceC0543Ff0);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, G)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (!A()) {
                q();
            }
            return r50;
        }
    }

    @Override // defpackage.InterfaceC1761Qy
    public final void K(Object obj) {
        r(this.P);
    }

    @Override // defpackage.InterfaceC2388Wy2
    public final void a(GR1 gr1, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = S;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        z(gr1);
    }

    @Override // defpackage.AbstractC6850qY
    public final void b(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC2003Tg1) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof RL) {
                return;
            }
            if (!(obj2 instanceof PL)) {
                PL pl = new PL(obj2, (InterfaceC1138Ky) null, (InterfaceC0543Ff0) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, pl)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            PL pl2 = (PL) obj2;
            if (!(!(pl2.e != null))) {
                throw new IllegalStateException("Must be called at most once".toString());
            }
            PL a = PL.a(pl2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            InterfaceC1138Ky interfaceC1138Ky = pl2.b;
            if (interfaceC1138Ky != null) {
                m(interfaceC1138Ky, cancellationException);
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = pl2.c;
            if (interfaceC0543Ff0 != null) {
                n(interfaceC0543Ff0, cancellationException);
                return;
            }
            return;
        }
    }

    @Override // defpackage.InterfaceC1761Qy
    public final boolean c() {
        return T.get(this) instanceof InterfaceC2003Tg1;
    }

    @Override // defpackage.AbstractC6850qY
    public final CS d() {
        return this.Q;
    }

    @Override // defpackage.InterfaceC7829uT
    public final InterfaceC7829uT e() {
        CS cs = this.Q;
        if (cs instanceof InterfaceC7829uT) {
            return (InterfaceC7829uT) cs;
        }
        return null;
    }

    @Override // defpackage.InterfaceC1761Qy
    public final void f(AbstractC5830mT abstractC5830mT) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        CS cs = this.Q;
        C6350oY c6350oY = cs instanceof C6350oY ? (C6350oY) cs : null;
        F(c0589Fq2, (c6350oY != null ? c6350oY.Q : null) == abstractC5830mT ? 4 : this.P, null);
    }

    @Override // defpackage.AbstractC6850qY
    public final Throwable g(Object obj) {
        Throwable g = super.g(obj);
        if (g != null) {
            return g;
        }
        return null;
    }

    @Override // defpackage.CS
    public final InterfaceC5580lT h() {
        return this.R;
    }

    @Override // defpackage.AbstractC6850qY
    public final Object i(Object obj) {
        return obj instanceof PL ? ((PL) obj).a : obj;
    }

    @Override // defpackage.CS
    public final void k(Object obj) {
        Throwable a = SK1.a(obj);
        if (a != null) {
            obj = new RL(a, false);
        }
        F(obj, this.P, null);
    }

    @Override // defpackage.AbstractC6850qY
    public final Object l() {
        return T.get(this);
    }

    public final void m(InterfaceC1138Ky interfaceC1138Ky, Throwable th) {
        try {
            interfaceC1138Ky.b(th);
        } catch (Throwable th2) {
            AbstractC5565lP0.c(this.R, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void n(InterfaceC0543Ff0 interfaceC0543Ff0, Throwable th) {
        try {
            interfaceC0543Ff0.l(th);
        } catch (Throwable th2) {
            AbstractC5565lP0.c(this.R, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void o(GR1 gr1, Throwable th) {
        InterfaceC5580lT interfaceC5580lT = this.R;
        int i = S.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            gr1.h(i, interfaceC5580lT);
        } catch (Throwable th2) {
            AbstractC5565lP0.c(interfaceC5580lT, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.InterfaceC1761Qy
    public final boolean p(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC2003Tg1)) {
                return false;
            }
            C1969Sy c1969Sy = new C1969Sy(this, th, (obj instanceof InterfaceC1138Ky) || (obj instanceof GR1));
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c1969Sy)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            InterfaceC2003Tg1 interfaceC2003Tg1 = (InterfaceC2003Tg1) obj;
            if (interfaceC2003Tg1 instanceof InterfaceC1138Ky) {
                m((InterfaceC1138Ky) obj, th);
            } else if (interfaceC2003Tg1 instanceof GR1) {
                o((GR1) obj, th);
            }
            if (!A()) {
                q();
            }
            r(this.P);
            return true;
        }
    }

    public final void q() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
        BY by = (BY) atomicReferenceFieldUpdater.get(this);
        if (by == null) {
            return;
        }
        by.a();
        atomicReferenceFieldUpdater.set(this, C0756Hg1.N);
    }

    public final void r(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = S;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                boolean z = i == 4;
                CS cs = this.Q;
                if (z || !(cs instanceof C6350oY) || IJ2.b(i) != IJ2.b(this.P)) {
                    IJ2.c(this, cs, z);
                    return;
                }
                AbstractC5830mT abstractC5830mT = ((C6350oY) cs).Q;
                InterfaceC5580lT h = ((C6350oY) cs).R.h();
                if (abstractC5830mT.u0()) {
                    abstractC5830mT.s0(h, this);
                    return;
                }
                AbstractC8234w50 a = AbstractC0465El2.a();
                if (a.z0()) {
                    a.w0(this);
                    return;
                }
                a.y0(true);
                try {
                    IJ2.c(this, cs, true);
                    do {
                    } while (a.B0());
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    public Throwable s(C5004jA0 c5004jA0) {
        return c5004jA0.W();
    }

    @Override // defpackage.InterfaceC1761Qy
    public final R50 t(Object obj, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return H(obj, interfaceC0543Ff0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(D());
        sb.append('(');
        sb.append(AbstractC6588pV.d(this.Q));
        sb.append("){");
        Object obj = T.get(this);
        sb.append(obj instanceof InterfaceC2003Tg1 ? "Active" : obj instanceof C1969Sy ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(AbstractC6588pV.b(this));
        return sb.toString();
    }

    public final Object u() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        boolean A = A();
        do {
            atomicIntegerFieldUpdater = S;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                if (A) {
                    E();
                }
                Object obj = T.get(this);
                if (obj instanceof RL) {
                    throw ((RL) obj).a;
                }
                if (IJ2.b(this.P)) {
                    InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) this.R.P(C1779Rc1.S);
                    if (interfaceC1974Sz0 != null && !interfaceC1974Sz0.c()) {
                        CancellationException W = interfaceC1974Sz0.W();
                        b(obj, W);
                        throw W;
                    }
                }
                return i(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (((BY) U.get(this)) == null) {
            x();
        }
        if (A) {
            E();
        }
        return EnumC7579tT.N;
    }

    @Override // defpackage.InterfaceC1761Qy
    public final void v(Object obj, InterfaceC0543Ff0 interfaceC0543Ff0) {
        F(obj, this.P, interfaceC0543Ff0);
    }

    public final void w() {
        BY x = x();
        if (x != null && (!(T.get(this) instanceof InterfaceC2003Tg1))) {
            x.a();
            U.set(this, C0756Hg1.N);
        }
    }

    public final BY x() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) this.R.P(C1779Rc1.S);
        if (interfaceC1974Sz0 == null) {
            return null;
        }
        BY f = AbstractC3599dY2.f(interfaceC1974Sz0, true, new IF(this), 2);
        do {
            atomicReferenceFieldUpdater = U;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, f)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return f;
    }

    public final void y(InterfaceC0543Ff0 interfaceC0543Ff0) {
        AbstractC7602tY2.b(this, new C1034Jy(interfaceC0543Ff0, 1));
    }

    public final void z(Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C8971z2) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            if (obj2 instanceof InterfaceC1138Ky ? true : obj2 instanceof GR1) {
                B(obj, obj2);
                throw null;
            }
            if (obj2 instanceof RL) {
                RL rl = (RL) obj2;
                rl.getClass();
                if (!RL.b.compareAndSet(rl, 0, 1)) {
                    B(obj, obj2);
                    throw null;
                }
                if (obj2 instanceof C1969Sy) {
                    if (!(obj2 instanceof RL)) {
                        rl = null;
                    }
                    Throwable th = rl != null ? rl.a : null;
                    if (obj instanceof InterfaceC1138Ky) {
                        m((InterfaceC1138Ky) obj, th);
                        return;
                    } else {
                        o((GR1) obj, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj2 instanceof PL)) {
                if (obj instanceof GR1) {
                    return;
                }
                PL pl = new PL(obj2, (InterfaceC1138Ky) obj, (InterfaceC0543Ff0) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, pl)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            PL pl2 = (PL) obj2;
            if (pl2.b != null) {
                B(obj, obj2);
                throw null;
            }
            if (obj instanceof GR1) {
                return;
            }
            InterfaceC1138Ky interfaceC1138Ky = (InterfaceC1138Ky) obj;
            Throwable th2 = pl2.e;
            if (th2 != null) {
                m(interfaceC1138Ky, th2);
                return;
            }
            PL a = PL.a(pl2, interfaceC1138Ky, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            return;
        }
    }
}
