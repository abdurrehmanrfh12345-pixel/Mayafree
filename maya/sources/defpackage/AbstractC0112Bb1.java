package defpackage;

/* renamed from: Bb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0112Bb1 implements InterfaceC8341wW {
    public AS O;
    public int P;
    public AbstractC0112Bb1 R;
    public AbstractC0112Bb1 S;
    public C4641hi1 T;
    public AbstractC8883yg1 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public AbstractC0112Bb1 N = this;
    public int Q = -1;

    public final InterfaceC7329sT E0() {
        AS as = this.O;
        if (as != null) {
            return as;
        }
        AS a = AbstractC5815mP0.a(((C4105fa) AbstractC4793iJ2.h(this)).getCoroutineContext().I(new C2494Xz0((InterfaceC1974Sz0) ((C4105fa) AbstractC4793iJ2.h(this)).getCoroutineContext().P(C1779Rc1.S))));
        this.O = a;
        return a;
    }

    public boolean F0() {
        return !(this instanceof C2194Vc0);
    }

    public void G0() {
        if (!(!this.Z)) {
            EX2.e("node attached multiple times");
            throw null;
        }
        if (!(this.U != null)) {
            EX2.e("attach invoked on a node without a coordinator");
            throw null;
        }
        this.Z = true;
        this.X = true;
    }

    public void H0() {
        if (!this.Z) {
            EX2.e("Cannot detach a node that is not attached");
            throw null;
        }
        if (!(!this.X)) {
            EX2.e("Must run runAttachLifecycle() before markAsDetached()");
            throw null;
        }
        if (!(!this.Y)) {
            EX2.e("Must run runDetachLifecycle() before markAsDetached()");
            throw null;
        }
        this.Z = false;
        AS as = this.O;
        if (as != null) {
            AbstractC5815mP0.b(as, new C5283kH0("The Modifier.Node was detached", 1));
            this.O = null;
        }
    }

    public void I0() {
    }

    public void J0() {
    }

    public void K0() {
    }

    public void L0() {
        if (this.Z) {
            K0();
        } else {
            EX2.e("reset() called on an unattached node");
            throw null;
        }
    }

    public void M0() {
        if (!this.Z) {
            EX2.e("Must run markAsAttached() prior to runAttachLifecycle");
            throw null;
        }
        if (!this.X) {
            EX2.e("Must run runAttachLifecycle() only once after markAsAttached()");
            throw null;
        }
        this.X = false;
        I0();
        this.Y = true;
    }

    public void N0() {
        if (!this.Z) {
            EX2.e("node detached multiple times");
            throw null;
        }
        if (!(this.U != null)) {
            EX2.e("detach invoked on a node without a coordinator");
            throw null;
        }
        if (!this.Y) {
            EX2.e("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            throw null;
        }
        this.Y = false;
        J0();
    }

    public void O0(AbstractC0112Bb1 abstractC0112Bb1) {
        this.N = abstractC0112Bb1;
    }

    public void P0(AbstractC8883yg1 abstractC8883yg1) {
        this.U = abstractC8883yg1;
    }
}
