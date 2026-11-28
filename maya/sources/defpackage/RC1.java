package defpackage;

/* loaded from: classes.dex */
public final class RC1 implements InterfaceC1367Nd1, InterfaceC7329sT {
    public final InterfaceC5580lT N;
    public final /* synthetic */ InterfaceC1367Nd1 O;

    public RC1(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC5580lT interfaceC5580lT) {
        this.N = interfaceC5580lT;
        this.O = interfaceC1367Nd1;
    }

    @Override // defpackage.J92
    public final Object getValue() {
        return this.O.getValue();
    }

    @Override // defpackage.InterfaceC7329sT
    public final InterfaceC5580lT i() {
        return this.N;
    }

    @Override // defpackage.InterfaceC1367Nd1
    public final void setValue(Object obj) {
        this.O.setValue(obj);
    }
}
