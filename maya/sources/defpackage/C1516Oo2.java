package defpackage;

/* renamed from: Oo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1516Oo2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public float R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C1620Po2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1516Oo2(C1620Po2 c1620Po2, CS cs) {
        super(2, cs);
        this.U = c1620Po2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1516Oo2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1516Oo2 c1516Oo2 = new C1516Oo2(this.U, cs);
        c1516Oo2.T = obj;
        return c1516Oo2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        float m;
        InterfaceC7329sT interfaceC7329sT;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.T;
            m = AbstractC1416Np2.m(interfaceC7329sT2.i());
            interfaceC7329sT = interfaceC7329sT2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.T;
            LX2.c(obj);
        }
        while (AbstractC5815mP0.d(interfaceC7329sT)) {
            C1810Rk0 c1810Rk0 = new C1810Rk0(this.U, m, 3);
            this.T = interfaceC7329sT;
            this.R = m;
            this.S = 1;
            if (AbstractC7542tJ2.f(h()).z(c1810Rk0, this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        return C0589Fq2.a;
    }
}
