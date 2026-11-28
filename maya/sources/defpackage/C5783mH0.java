package defpackage;

/* renamed from: mH0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5783mH0 extends AbstractC0112Bb1 implements ZO, InterfaceC7144rj0, InterfaceC8341wW {
    public C7111rb a0;
    public C7032rH0 b0;
    public C8900yk2 c0;
    public final C3419cq1 d0 = AbstractC6217o03.g(null, C7562tO2.d0);

    public C5783mH0(C7111rb c7111rb, C7032rH0 c7032rH0, C8900yk2 c8900yk2) {
        this.a0 = c7111rb;
        this.b0 = c7032rH0;
        this.c0 = c8900yk2;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void I0() {
        C7111rb c7111rb = this.a0;
        if (c7111rb.a != null) {
            throw new IllegalStateException("Expected textInputModifierNode to be null".toString());
        }
        c7111rb.a = this;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        this.a0.k(this);
    }

    @Override // defpackage.InterfaceC7144rj0
    public final void v(AbstractC8883yg1 abstractC8883yg1) {
        this.d0.setValue(abstractC8883yg1);
    }
}
