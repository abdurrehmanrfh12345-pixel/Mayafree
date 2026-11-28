package defpackage;

/* renamed from: gz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4458gz1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ C0204By1 T;
    public final /* synthetic */ C3299cM1 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4458gz1(C0204By1 c0204By1, C3299cM1 c3299cM1, String str, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = c0204By1;
        this.U = c3299cM1;
        this.V = str;
        this.W = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4458gz1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4458gz1(this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            String str = this.U.a;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            C0204By1 c0204By1 = this.T;
            c0204By1.getClass();
            obj = C0204By1.i(c0204By1, 0L, new C5621ld0(str, 2, this.V), this, 3);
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
        if (!(!(((AbstractC4701hx1) obj) instanceof C4199fx1))) {
            obj = null;
        }
        interfaceC1367Nd1.setValue((AbstractC4701hx1) obj);
        return C0589Fq2.a;
    }
}
