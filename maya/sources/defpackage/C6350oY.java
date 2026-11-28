package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: oY, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6350oY extends AbstractC6850qY implements InterfaceC7829uT, CS {
    public static final /* synthetic */ AtomicReferenceFieldUpdater U = AtomicReferenceFieldUpdater.newUpdater(C6350oY.class, Object.class, "_reusableCancellableContinuation$volatile");
    public final AbstractC5830mT Q;
    public final CS R;
    public Object S;
    public final Object T;
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    public C6350oY(AbstractC5830mT abstractC5830mT, DS ds) {
        super(-1);
        this.Q = abstractC5830mT;
        this.R = ds;
        this.S = AbstractC5042jJ2.a;
        this.T = ds.h().D(0, C8807yN1.p0);
    }

    @Override // defpackage.AbstractC6850qY
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof SL) {
            ((SL) obj).b.l(cancellationException);
        }
    }

    @Override // defpackage.AbstractC6850qY
    public final CS d() {
        return this;
    }

    @Override // defpackage.InterfaceC7829uT
    public final InterfaceC7829uT e() {
        CS cs = this.R;
        if (cs instanceof InterfaceC7829uT) {
            return (InterfaceC7829uT) cs;
        }
        return null;
    }

    @Override // defpackage.CS
    public final InterfaceC5580lT h() {
        return this.R.h();
    }

    @Override // defpackage.CS
    public final void k(Object obj) {
        CS cs = this.R;
        InterfaceC5580lT h = cs.h();
        Throwable a = SK1.a(obj);
        Object rl = a == null ? obj : new RL(a, false);
        AbstractC5830mT abstractC5830mT = this.Q;
        if (abstractC5830mT.u0()) {
            this.S = rl;
            this.P = 0;
            abstractC5830mT.s0(h, this);
            return;
        }
        AbstractC8234w50 a2 = AbstractC0465El2.a();
        if (a2.z0()) {
            this.S = rl;
            this.P = 0;
            a2.w0(this);
            return;
        }
        a2.y0(true);
        try {
            InterfaceC5580lT h2 = cs.h();
            Object i = PP2.i(h2, this.T);
            try {
                cs.k(obj);
                do {
                } while (a2.B0());
            } finally {
                PP2.g(h2, i);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // defpackage.AbstractC6850qY
    public final Object l() {
        Object obj = this.S;
        this.S = AbstractC5042jJ2.a;
        return obj;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.Q + ", " + AbstractC6588pV.d(this.R) + ']';
    }
}
