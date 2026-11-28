package defpackage;

/* renamed from: Iq2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0901Iq2 extends AbstractC5830mT {
    public static final C0901Iq2 O = new AbstractC5830mT();

    @Override // defpackage.AbstractC5830mT
    public final void s0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        RV rv = RV.P;
        rv.O.d(runnable, AbstractC7134rg2.h, false);
    }

    @Override // defpackage.AbstractC5830mT
    public final void t0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        RV rv = RV.P;
        rv.O.d(runnable, AbstractC7134rg2.h, true);
    }

    public final AbstractC5830mT v0(int i) {
        AbstractC8106vZ2.a(i);
        if (i >= AbstractC7134rg2.d) {
            return this;
        }
        AbstractC8106vZ2.a(i);
        return new HI0(this, i);
    }
}
