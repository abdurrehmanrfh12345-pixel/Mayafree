package defpackage;

/* renamed from: bd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3116bd0 extends AbstractC0112Bb1 implements InterfaceC2915ap2, InterfaceC7144rj0 {
    public static final C1779Rc1 c0 = new C1779Rc1(28);
    public boolean a0;
    public GD0 b0;

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    public final C3366cd0 Q0() {
        if (!this.Z) {
            return null;
        }
        InterfaceC2915ap2 b = RP2.b(this, C3366cd0.b0);
        if (b instanceof C3366cd0) {
            return (C3366cd0) b;
        }
        return null;
    }

    @Override // defpackage.InterfaceC2915ap2
    public final Object q() {
        return c0;
    }

    @Override // defpackage.InterfaceC7144rj0
    public final void v(AbstractC8883yg1 abstractC8883yg1) {
        C3366cd0 Q0;
        this.b0 = abstractC8883yg1;
        if (this.a0) {
            if (!abstractC8883yg1.Z0().Z) {
                C3366cd0 Q02 = Q0();
                if (Q02 != null) {
                    Q02.Q0(null);
                    return;
                }
                return;
            }
            GD0 gd0 = this.b0;
            if (gd0 == null || !gd0.I() || (Q0 = Q0()) == null) {
                return;
            }
            Q0.Q0(this.b0);
        }
    }
}
