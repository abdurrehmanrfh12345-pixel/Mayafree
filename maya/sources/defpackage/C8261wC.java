package defpackage;

/* renamed from: wC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8261wC extends AbstractC6762qC {
    public final InterfaceC1063Kf0 R;

    public C8261wC(InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC1047Kb0 interfaceC1047Kb0, InterfaceC5580lT interfaceC5580lT, int i, int i2) {
        super(i, i2, interfaceC5580lT, interfaceC1047Kb0);
        this.R = interfaceC1063Kf0;
    }

    @Override // defpackage.AbstractC6012nC
    public final AbstractC6012nC d(InterfaceC5580lT interfaceC5580lT, int i, int i2) {
        return new C8261wC(this.R, this.Q, interfaceC5580lT, i, i2);
    }

    @Override // defpackage.AbstractC6762qC
    public final Object f(InterfaceC1151Lb0 interfaceC1151Lb0, CS cs) {
        Object c = AbstractC5815mP0.c(new C8011vC(this, interfaceC1151Lb0, null), cs);
        return c == EnumC7579tT.N ? c : C0589Fq2.a;
    }
}
