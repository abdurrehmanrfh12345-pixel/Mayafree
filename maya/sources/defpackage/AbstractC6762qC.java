package defpackage;

/* renamed from: qC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC6762qC extends AbstractC6012nC {
    public final InterfaceC1047Kb0 Q;

    public AbstractC6762qC(int i, int i2, InterfaceC5580lT interfaceC5580lT, InterfaceC1047Kb0 interfaceC1047Kb0) {
        super(interfaceC5580lT, i, i2);
        this.Q = interfaceC1047Kb0;
    }

    @Override // defpackage.AbstractC6012nC, defpackage.InterfaceC1047Kb0
    public final Object a(InterfaceC1151Lb0 interfaceC1151Lb0, CS cs) {
        Object a;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        if (this.O == -3) {
            InterfaceC5580lT h = cs.h();
            Boolean bool = Boolean.FALSE;
            C6060nO c6060nO = C6060nO.k0;
            InterfaceC5580lT interfaceC5580lT = this.N;
            InterfaceC5580lT I = !((Boolean) interfaceC5580lT.D(bool, c6060nO)).booleanValue() ? h.I(interfaceC5580lT) : AbstractC6209nz0.b(h, interfaceC5580lT, false);
            if (TX2.b(I, h)) {
                a = f(interfaceC1151Lb0, cs);
                if (a != enumC7579tT) {
                    return c0589Fq2;
                }
            } else {
                C7363sb1 c7363sb1 = C7363sb1.f0;
                if (TX2.b(I.P(c7363sb1), h.P(c7363sb1))) {
                    InterfaceC5580lT h2 = cs.h();
                    if (!(interfaceC1151Lb0 instanceof QT1 ? true : interfaceC1151Lb0 instanceof C0964Jg1)) {
                        interfaceC1151Lb0 = new C6000n9(interfaceC1151Lb0, h2);
                    }
                    a = AbstractC5357kZ2.b(I, interfaceC1151Lb0, I.D(0, C8807yN1.p0), new C6512pC(this, null), cs);
                    if (a != enumC7579tT) {
                        return c0589Fq2;
                    }
                }
            }
            return a;
        }
        a = super.a(interfaceC1151Lb0, cs);
        if (a != enumC7579tT) {
            return c0589Fq2;
        }
        return a;
    }

    @Override // defpackage.AbstractC6012nC
    public final Object c(TC1 tc1, CS cs) {
        Object f = f(new QT1(tc1), cs);
        return f == EnumC7579tT.N ? f : C0589Fq2.a;
    }

    public abstract Object f(InterfaceC1151Lb0 interfaceC1151Lb0, CS cs);

    @Override // defpackage.AbstractC6012nC
    public final String toString() {
        return this.Q + " -> " + super.toString();
    }
}
