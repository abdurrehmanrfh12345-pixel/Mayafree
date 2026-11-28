package defpackage;

/* renamed from: sI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7286sI0 implements InterfaceC8286wI0, InterfaceC7329sT {
    public final BI0 N;
    public final InterfaceC5580lT O;

    public C7286sI0(BI0 bi0, InterfaceC5580lT interfaceC5580lT) {
        this.N = bi0;
        this.O = interfaceC5580lT;
        if (bi0.d == EnumC6037nI0.N) {
            AbstractC3599dY2.b(interfaceC5580lT, null);
        }
    }

    @Override // defpackage.InterfaceC7329sT
    public final InterfaceC5580lT i() {
        return this.O;
    }

    @Override // defpackage.InterfaceC8286wI0
    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        BI0 bi0 = this.N;
        if (bi0.d.compareTo(EnumC6037nI0.N) <= 0) {
            bi0.f(this);
            AbstractC3599dY2.b(this.O, null);
        }
    }
}
