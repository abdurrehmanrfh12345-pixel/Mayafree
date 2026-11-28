package defpackage;

/* loaded from: classes.dex */
public final class Y62 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ IW1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC7329sT V;
    public final /* synthetic */ C6986r52 W;
    public final /* synthetic */ C3354ca0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y62(IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, AS as, C6986r52 c6986r52, C3354ca0 c3354ca0, CS cs) {
        super(2, cs);
        this.T = iw1;
        this.U = interfaceC1367Nd1;
        this.V = as;
        this.W = c6986r52;
        this.X = c3354ca0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Y62) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new Y62(this.T, this.U, (AS) this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            Object i2 = AbstractC7070rQ2.i(new C4987j6(((FU) UU1.a(IW1.g, this.T.a).O).c(), 10), this);
            if (i2 == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
            obj = i2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((String) obj);
        AbstractC7966v03.g(this.V, this.W, this.X);
        return C0589Fq2.a;
    }
}
