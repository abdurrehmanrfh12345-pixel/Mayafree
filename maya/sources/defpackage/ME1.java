package defpackage;

/* loaded from: classes2.dex */
public final class ME1 implements K92, InterfaceC1047Kb0, InterfaceC2206Vf0 {
    public final /* synthetic */ K92 N;

    public ME1(M92 m92) {
        this.N = m92;
    }

    @Override // defpackage.InterfaceC1047Kb0
    public final Object a(InterfaceC1151Lb0 interfaceC1151Lb0, CS cs) {
        return this.N.a(interfaceC1151Lb0, cs);
    }

    @Override // defpackage.InterfaceC2206Vf0
    public final InterfaceC1047Kb0 b(InterfaceC5580lT interfaceC5580lT, int i, int i2) {
        return (((i < 0 || i >= 2) && i != -2) || i2 != 2) ? AbstractC4315gP2.g(this, interfaceC5580lT, i, i2) : this;
    }

    @Override // defpackage.K92
    public final Object getValue() {
        return this.N.getValue();
    }
}
