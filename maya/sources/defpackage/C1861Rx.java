package defpackage;

/* renamed from: Rx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1861Rx extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public UG1 R;
    public int S;
    public final /* synthetic */ HF1 T;
    public final /* synthetic */ UG1 U;
    public final /* synthetic */ C3699dy V;
    public final /* synthetic */ EC1 W;
    public final /* synthetic */ C1237Lx X;
    public final /* synthetic */ ML Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1861Rx(HF1 hf1, UG1 ug1, C3699dy c3699dy, EC1 ec1, C1237Lx c1237Lx, ML ml, CS cs) {
        super(2, cs);
        this.T = hf1;
        this.U = ug1;
        this.V = c3699dy;
        this.W = ec1;
        this.X = c1237Lx;
        this.Y = ml;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1861Rx) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1861Rx(this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        UG1 ug1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.T.close();
            this.V.getClass();
            C1757Qx c1757Qx = new C1757Qx(this.Y, null);
            UG1 ug12 = this.U;
            this.R = ug12;
            this.S = 1;
            obj = AbstractC6067nP2.e(4000L, c1757Qx, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            ug1 = ug12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ug1 = this.R;
            LX2.c(obj);
        }
        ug1.N = obj;
        this.W.e();
        this.X.c();
        return C0589Fq2.a;
    }
}
