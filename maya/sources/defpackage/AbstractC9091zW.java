package defpackage;

/* renamed from: zW, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9091zW extends AbstractC0112Bb1 {
    public final int a0 = AbstractC9133zg1.f(this);
    public AbstractC0112Bb1 b0;

    @Override // defpackage.AbstractC0112Bb1
    public final void G0() {
        super.G0();
        for (AbstractC0112Bb1 abstractC0112Bb1 = this.b0; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.S) {
            abstractC0112Bb1.P0(this.U);
            if (!abstractC0112Bb1.Z) {
                abstractC0112Bb1.G0();
            }
        }
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void H0() {
        for (AbstractC0112Bb1 abstractC0112Bb1 = this.b0; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.S) {
            abstractC0112Bb1.H0();
        }
        super.H0();
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void L0() {
        super.L0();
        for (AbstractC0112Bb1 abstractC0112Bb1 = this.b0; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.S) {
            abstractC0112Bb1.L0();
        }
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void M0() {
        for (AbstractC0112Bb1 abstractC0112Bb1 = this.b0; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.S) {
            abstractC0112Bb1.M0();
        }
        super.M0();
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void N0() {
        super.N0();
        for (AbstractC0112Bb1 abstractC0112Bb1 = this.b0; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.S) {
            abstractC0112Bb1.N0();
        }
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void O0(AbstractC0112Bb1 abstractC0112Bb1) {
        this.N = abstractC0112Bb1;
        for (AbstractC0112Bb1 abstractC0112Bb12 = this.b0; abstractC0112Bb12 != null; abstractC0112Bb12 = abstractC0112Bb12.S) {
            abstractC0112Bb12.O0(abstractC0112Bb1);
        }
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void P0(AbstractC8883yg1 abstractC8883yg1) {
        this.U = abstractC8883yg1;
        for (AbstractC0112Bb1 abstractC0112Bb1 = this.b0; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.S) {
            abstractC0112Bb1.P0(abstractC8883yg1);
        }
    }

    public final void Q0(InterfaceC8341wW interfaceC8341wW) {
        AbstractC0112Bb1 abstractC0112Bb1 = ((AbstractC0112Bb1) interfaceC8341wW).N;
        if (abstractC0112Bb1 != interfaceC8341wW) {
            AbstractC0112Bb1 abstractC0112Bb12 = interfaceC8341wW instanceof AbstractC0112Bb1 ? (AbstractC0112Bb1) interfaceC8341wW : null;
            AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12 != null ? abstractC0112Bb12.R : null;
            if (abstractC0112Bb1 != this.N || !TX2.b(abstractC0112Bb13, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node".toString());
            }
            return;
        }
        if (!(!abstractC0112Bb1.Z)) {
            EX2.e("Cannot delegate to an already attached node");
            throw null;
        }
        abstractC0112Bb1.O0(this.N);
        int i = this.P;
        int g = AbstractC9133zg1.g(abstractC0112Bb1);
        abstractC0112Bb1.P = g;
        int i2 = this.P;
        int i3 = g & 2;
        if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof OD0)) {
            EX2.e("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + abstractC0112Bb1);
            throw null;
        }
        abstractC0112Bb1.S = this.b0;
        this.b0 = abstractC0112Bb1;
        abstractC0112Bb1.R = this;
        S0(g | i2, false);
        if (this.Z) {
            if (i3 == 0 || (i & 2) != 0) {
                P0(this.U);
            } else {
                XO xo = AbstractC4793iJ2.g(this).j0;
                this.N.P0(null);
                xo.o();
            }
            abstractC0112Bb1.G0();
            abstractC0112Bb1.M0();
            AbstractC9133zg1.a(abstractC0112Bb1);
        }
    }

    public final void R0(InterfaceC8341wW interfaceC8341wW) {
        AbstractC0112Bb1 abstractC0112Bb1 = null;
        for (AbstractC0112Bb1 abstractC0112Bb12 = this.b0; abstractC0112Bb12 != null; abstractC0112Bb12 = abstractC0112Bb12.S) {
            if (abstractC0112Bb12 == interfaceC8341wW) {
                boolean z = abstractC0112Bb12.Z;
                if (z) {
                    C8871yd1 c8871yd1 = AbstractC9133zg1.a;
                    if (!z) {
                        EX2.e("autoInvalidateRemovedNode called on unattached node");
                        throw null;
                    }
                    AbstractC9133zg1.b(abstractC0112Bb12, -1, 2);
                    abstractC0112Bb12.N0();
                    abstractC0112Bb12.H0();
                }
                abstractC0112Bb12.O0(abstractC0112Bb12);
                abstractC0112Bb12.Q = 0;
                if (abstractC0112Bb1 == null) {
                    this.b0 = abstractC0112Bb12.S;
                } else {
                    abstractC0112Bb1.S = abstractC0112Bb12.S;
                }
                abstractC0112Bb12.S = null;
                abstractC0112Bb12.R = null;
                int i = this.P;
                int g = AbstractC9133zg1.g(this);
                S0(g, true);
                if (this.Z && (i & 2) != 0 && (g & 2) == 0) {
                    XO xo = AbstractC4793iJ2.g(this).j0;
                    this.N.P0(null);
                    xo.o();
                    return;
                }
                return;
            }
            abstractC0112Bb1 = abstractC0112Bb12;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC8341wW).toString());
    }

    public final void S0(int i, boolean z) {
        AbstractC0112Bb1 abstractC0112Bb1;
        int i2 = this.P;
        this.P = i;
        if (i2 != i) {
            AbstractC0112Bb1 abstractC0112Bb12 = this.N;
            if (abstractC0112Bb12 == this) {
                this.Q = i;
            }
            if (this.Z) {
                AbstractC0112Bb1 abstractC0112Bb13 = this;
                while (abstractC0112Bb13 != null) {
                    i |= abstractC0112Bb13.P;
                    abstractC0112Bb13.P = i;
                    if (abstractC0112Bb13 == abstractC0112Bb12) {
                        break;
                    } else {
                        abstractC0112Bb13 = abstractC0112Bb13.R;
                    }
                }
                if (z && abstractC0112Bb13 == abstractC0112Bb12) {
                    i = AbstractC9133zg1.g(abstractC0112Bb12);
                    abstractC0112Bb12.P = i;
                }
                int i3 = i | ((abstractC0112Bb13 == null || (abstractC0112Bb1 = abstractC0112Bb13.S) == null) ? 0 : abstractC0112Bb1.Q);
                while (abstractC0112Bb13 != null) {
                    i3 |= abstractC0112Bb13.P;
                    abstractC0112Bb13.Q = i3;
                    abstractC0112Bb13 = abstractC0112Bb13.R;
                }
            }
        }
    }
}
