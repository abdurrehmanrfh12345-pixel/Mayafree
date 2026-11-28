package defpackage;

/* loaded from: classes.dex */
public final class IK0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ C3299cM1 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IK0(C0204By1 c0204By1, C3299cM1 c3299cM1, C0208Bz1 c0208Bz1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = c0204By1;
        this.T = c3299cM1;
        this.U = c0208Bz1;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((IK0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new IK0(this.S, this.T, (C0208Bz1) this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String str = this.T.a;
            this.R = 1;
            obj = this.S.u(str, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) obj;
        this.V.setValue(Boolean.FALSE);
        if (abstractC4701hx1 instanceof C4199fx1) {
            this.U.a();
        } else {
            this.W.setValue(abstractC4701hx1);
        }
        return C0589Fq2.a;
    }
}
