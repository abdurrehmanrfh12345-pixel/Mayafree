package defpackage;

/* loaded from: classes.dex */
public final class E21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C4536hI0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E21(C4536hI0 c4536hI0, CS cs) {
        super(2, cs);
        this.T = c4536hI0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((E21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        E21 e21 = new E21(this.T, cs);
        e21.S = obj;
        return e21;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        RK1 rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C4536hI0 c4536hI0 = this.T;
                this.R = 1;
                obj = c4536hI0.D(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            rk1 = bool;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? Boolean.FALSE : rk1;
    }
}
