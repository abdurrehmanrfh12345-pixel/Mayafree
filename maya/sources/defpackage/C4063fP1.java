package defpackage;

/* renamed from: fP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4063fP1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ C0692Gq1 U;
    public final /* synthetic */ C6986r52 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC0543Ff0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4063fP1(InterfaceC1367Nd1 interfaceC1367Nd1, C0692Gq1 c0692Gq1, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd12, C0858Ig c0858Ig, CS cs) {
        super(2, cs);
        this.T = interfaceC1367Nd1;
        this.U = c0692Gq1;
        this.V = c6986r52;
        this.W = interfaceC1367Nd12;
        this.X = c0858Ig;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4063fP1) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4063fP1 c4063fP1 = new C4063fP1(this.T, this.U, this.V, this.W, (C0858Ig) this.X, cs);
        c4063fP1.S = obj;
        return c4063fP1;
    }

    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, TG1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            C1727Qp1 c1727Qp1 = new C1727Qp1(new Float((int) (c0329Dd2.j0 >> 32)), new Float((int) (c0329Dd2.j0 & 4294967295L)));
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
            interfaceC1367Nd1.setValue(c1727Qp1);
            C0692Gq1 c0692Gq1 = this.U;
            C6986r52 c6986r52 = this.V;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            C5480l4 c5480l4 = new C5480l4((Object) c0692Gq1, (Object) c6986r52, interfaceC1367Nd1, interfaceC1367Nd12, 25);
            GR0 gr0 = new GR0(c6986r52, (C0858Ig) this.X, interfaceC1367Nd12, 21);
            A71 a71 = new A71(interfaceC1367Nd12, 20);
            Q6 q6 = new Q6(c0692Gq1, c6986r52, interfaceC1367Nd1, interfaceC1367Nd12, 14);
            this.R = 1;
            float f = AbstractC8463x00.a;
            Object b = AbstractC4574hR2.b(c0329Dd2, new C7213s00(C3309cP.g0, new Object(), null, new C6963r00(0, c5480l4), q6, a71, new C7741u7(gr0, 1), null), this);
            if (b != enumC7579tT) {
                b = c0589Fq2;
            }
            if (b != enumC7579tT) {
                b = c0589Fq2;
            }
            if (b == enumC7579tT) {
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
