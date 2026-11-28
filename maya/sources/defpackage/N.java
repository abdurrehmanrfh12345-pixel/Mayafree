package defpackage;

/* loaded from: classes2.dex */
public abstract class N implements InterfaceC5079jT {
    public final InterfaceC5330kT N;

    public N(InterfaceC5330kT interfaceC5330kT) {
        this.N = interfaceC5330kT;
    }

    @Override // defpackage.InterfaceC5580lT
    public final Object D(Object obj, InterfaceC0959Jf0 interfaceC0959Jf0) {
        return interfaceC0959Jf0.j(obj, this);
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5580lT I(InterfaceC5580lT interfaceC5580lT) {
        return AbstractC6588pV.c(this, interfaceC5580lT);
    }

    @Override // defpackage.InterfaceC5580lT
    public InterfaceC5079jT P(InterfaceC5330kT interfaceC5330kT) {
        return AbstractC7204ry0.b(this, interfaceC5330kT);
    }

    @Override // defpackage.InterfaceC5580lT
    public InterfaceC5580lT f0(InterfaceC5330kT interfaceC5330kT) {
        return AbstractC7204ry0.d(this, interfaceC5330kT);
    }

    @Override // defpackage.InterfaceC5079jT
    public final InterfaceC5330kT getKey() {
        return this.N;
    }
}
