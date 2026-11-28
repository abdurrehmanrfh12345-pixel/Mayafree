package defpackage;

/* loaded from: classes.dex */
public final class NS extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C7032rH0 S;
    public final /* synthetic */ J92 T;
    public final /* synthetic */ C1292Mk2 U;
    public final /* synthetic */ C8900yk2 V;
    public final /* synthetic */ C2478Xv0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NS(C7032rH0 c7032rH0, InterfaceC1367Nd1 interfaceC1367Nd1, C1292Mk2 c1292Mk2, C8900yk2 c8900yk2, C2478Xv0 c2478Xv0, CS cs) {
        super(2, cs);
        this.S = c7032rH0;
        this.T = interfaceC1367Nd1;
        this.U = c1292Mk2;
        this.V = c8900yk2;
        this.W = c2478Xv0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((NS) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1292Mk2 c1292Mk2 = this.U;
        return new NS(this.S, (InterfaceC1367Nd1) this.T, c1292Mk2, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C7032rH0 c7032rH0 = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                C1774Rb0 n = AbstractC6217o03.n(new C8179vs((InterfaceC1367Nd1) this.T, 1));
                C7761uC c7761uC = new C7761uC(c7032rH0, this.U, this.V, this.W, 1);
                this.R = 1;
                if (n.a(c7761uC, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            AbstractC1417Nq.e(c7032rH0);
            return C0589Fq2.a;
        } catch (Throwable th) {
            AbstractC1417Nq.e(c7032rH0);
            throw th;
        }
    }
}
