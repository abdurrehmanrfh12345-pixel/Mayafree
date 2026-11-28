package defpackage;

/* loaded from: classes.dex */
public final class LT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ J92 T;
    public final /* synthetic */ C5129jf1 U;
    public final /* synthetic */ InterfaceC7329sT V;
    public final /* synthetic */ C5218k10 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LT0(CS cs, InterfaceC7329sT interfaceC7329sT, C5218k10 c5218k10, InterfaceC1367Nd1 interfaceC1367Nd1, C5129jf1 c5129jf1, String str) {
        super(2, cs);
        this.S = str;
        this.T = interfaceC1367Nd1;
        this.U = c5129jf1;
        this.V = interfaceC7329sT;
        this.W = c5218k10;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((LT0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5129jf1 c5129jf1 = this.U;
        return new LT0(cs, this.V, this.W, (InterfaceC1367Nd1) this.T, c5129jf1, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        String str = this.S;
        if (i == 0) {
            LX2.c(obj);
            if (JT2.l(str, ((Boolean) ((InterfaceC1367Nd1) this.T).getValue()).booleanValue(), false) != 3) {
                return c0589Fq2;
            }
            this.R = 1;
            if (AbstractC4040fJ2.d(400L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        L7.h(this.V, this.W, this.U, str);
        return c0589Fq2;
    }
}
