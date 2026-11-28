package defpackage;

/* renamed from: Pw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1651Pw1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ C0204By1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C4628hf0 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1651Pw1(C0204By1 c0204By1, String str, C4628hf0 c4628hf0, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = c0204By1;
        this.U = str;
        this.V = c4628hf0;
        this.W = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1651Pw1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1651Pw1(this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            C4628hf0 c4628hf0 = this.V;
            String str = c4628hf0 != null ? c4628hf0.b : null;
            if (str == null) {
                str = "";
            }
            C5756mA1 c5756mA1 = new C5756mA1(this.U, str);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = this.T.g(c5756mA1, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((AbstractC4701hx1) ((((AbstractC4701hx1) obj) instanceof C4199fx1) ^ true ? obj : null));
        return C0589Fq2.a;
    }
}
