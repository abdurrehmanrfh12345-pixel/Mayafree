package defpackage;

/* renamed from: Yf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2520Yf2 extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC7329sT R;
    public final /* synthetic */ InterfaceC0543Ff0 S;
    public final /* synthetic */ InterfaceC0543Ff0 T;
    public final /* synthetic */ UG1 U;
    public final /* synthetic */ QB1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2520Yf2(InterfaceC7329sT interfaceC7329sT, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, UG1 ug1, QB1 qb1, CS cs) {
        super(cs);
        this.R = interfaceC7329sT;
        this.S = interfaceC0543Ff0;
        this.T = interfaceC0543Ff02;
        this.U = ug1;
        this.V = qb1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2520Yf2) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2520Yf2 c2520Yf2 = new C2520Yf2(this.R, this.S, this.T, this.U, this.V, cs);
        c2520Yf2.Q = obj;
        return c2520Yf2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.P;
        if (i == 0) {
            LX2.c(obj);
            C0017Ad2 c0017Ad2 = (C0017Ad2) this.Q;
            this.P = 1;
            obj = AbstractC3380cg2.e(c0017Ad2, IA1.O, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        OA1 oa1 = (OA1) obj;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC7329sT interfaceC7329sT = this.R;
        QB1 qb1 = this.V;
        if (oa1 != null) {
            oa1.a();
            KX2.d(interfaceC7329sT, null, 0, new C2312Wf2(qb1, null), 3);
            this.S.l(new C7891ui1(oa1.c));
            return c0589Fq2;
        }
        KX2.d(interfaceC7329sT, null, 0, new C2416Xf2(qb1, null), 3);
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.T;
        if (interfaceC0543Ff0 == null) {
            return null;
        }
        interfaceC0543Ff0.l(new C7891ui1(((OA1) this.U.N).c));
        return c0589Fq2;
    }
}
