package defpackage;

/* loaded from: classes.dex */
public final class H02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ B02 T;
    public final /* synthetic */ TB U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H02(B02 b02, TB tb, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.T = b02;
        this.U = tb;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((H02) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new H02(this.T, this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        B02 b02 = this.T;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            b02.getClass();
            Object h = KX2.h(AbstractC7349sY.b, new C7965v02(b02, this.U, null), this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
            obj = h;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((String) obj);
        this.W.setValue(b02.a());
        this.X.setValue(null);
        return C0589Fq2.a;
    }
}
