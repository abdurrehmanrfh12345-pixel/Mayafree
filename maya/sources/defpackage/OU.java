package defpackage;

/* loaded from: classes.dex */
public final class OU extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4838iV S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OU(C4838iV c4838iV, CS cs) {
        super(2, cs);
        this.S = c4838iV;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((OU) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new OU(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            KE1 ke1 = this.S.Q;
            NU nu = NU.O;
            this.R = 1;
            if (ke1.N.a(nu, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        throw new RuntimeException();
    }
}
