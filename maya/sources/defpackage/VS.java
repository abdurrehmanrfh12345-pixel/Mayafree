package defpackage;

/* loaded from: classes.dex */
public final class VS extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2461Xr S;
    public final /* synthetic */ C0669Gk2 T;
    public final /* synthetic */ C7032rH0 U;
    public final /* synthetic */ C2436Xk2 V;
    public final /* synthetic */ InterfaceC8641xi1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VS(C2461Xr c2461Xr, C0669Gk2 c0669Gk2, C7032rH0 c7032rH0, C2436Xk2 c2436Xk2, InterfaceC8641xi1 interfaceC8641xi1, CS cs) {
        super(2, cs);
        this.S = c2461Xr;
        this.T = c0669Gk2;
        this.U = c7032rH0;
        this.V = c2436Xk2;
        this.W = interfaceC8641xi1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((VS) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new VS(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        long a;
        WF1 wf1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            C2432Xj2 c2432Xj2 = this.U.a;
            C2332Wk2 c2332Wk2 = this.V.a;
            this.R = 1;
            int g = this.W.g(C4904il2.d(this.T.b));
            if (g < c2332Wk2.a.a.N.length()) {
                wf1 = c2332Wk2.b(g);
            } else if (g != 0) {
                wf1 = c2332Wk2.b(g - 1);
            } else {
                a = AbstractC3897ek2.a(c2432Xj2.b, c2432Xj2.g, c2432Xj2.h, AbstractC3897ek2.a, 1);
                wf1 = new WF1(0.0f, 0.0f, 1.0f, (int) (a & 4294967295L));
            }
            Object a2 = this.S.a(wf1, this);
            if (a2 != enumC7579tT) {
                a2 = c0589Fq2;
            }
            if (a2 == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
