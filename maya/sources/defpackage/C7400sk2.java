package defpackage;

/* renamed from: sk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7400sk2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC7329sT T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ C7121rd1 V;
    public final /* synthetic */ J92 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7400sk2(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, C7121rd1 c7121rd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.T = as;
        this.U = interfaceC1367Nd1;
        this.V = c7121rd1;
        this.W = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7400sk2) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7400sk2 c7400sk2 = new C7400sk2((AS) this.T, this.U, this.V, (InterfaceC1367Nd1) this.W, cs);
        c7400sk2.S = obj;
        return c7400sk2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            C7150rk2 c7150rk2 = new C7150rk2((AS) this.T, this.U, this.V, null);
            DX dx = new DX((InterfaceC1367Nd1) this.W, 10);
            this.R = 1;
            M00 m00 = AbstractC3380cg2.a;
            Object c = AbstractC5815mP0.c(new C1272Mf2(c0329Dd2, c7150rk2, dx, new QB1(c0329Dd2), null), this);
            if (c != enumC7579tT) {
                c = c0589Fq2;
            }
            if (c == enumC7579tT) {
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
