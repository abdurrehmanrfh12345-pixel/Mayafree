package defpackage;

/* renamed from: Lf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1169Lf2 extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC7329sT R;
    public final /* synthetic */ InterfaceC1063Kf0 S;
    public final /* synthetic */ InterfaceC0543Ff0 T;
    public final /* synthetic */ QB1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1169Lf2(InterfaceC7329sT interfaceC7329sT, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0543Ff0 interfaceC0543Ff0, QB1 qb1, CS cs) {
        super(cs);
        this.R = interfaceC7329sT;
        this.S = interfaceC1063Kf0;
        this.T = interfaceC0543Ff0;
        this.U = qb1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1169Lf2) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1169Lf2 c1169Lf2 = new C1169Lf2(this.R, this.S, this.T, this.U, cs);
        c1169Lf2.Q = obj;
        return c1169Lf2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0066  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C0017Ad2 c0017Ad2;
        OA1 oa1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.P;
        InterfaceC7329sT interfaceC7329sT = this.R;
        QB1 qb1 = this.U;
        if (i == 0) {
            LX2.c(obj);
            c0017Ad2 = (C0017Ad2) this.Q;
            KX2.d(interfaceC7329sT, null, 0, new C0753Hf2(qb1, null), 3);
            this.Q = c0017Ad2;
            this.P = 1;
            obj = AbstractC3380cg2.c(c0017Ad2, null, this, 3);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                oa1 = (OA1) obj;
                if (oa1 != null) {
                    KX2.d(interfaceC7329sT, null, 0, new C0961Jf2(qb1, null), 3);
                } else {
                    oa1.a();
                    KX2.d(interfaceC7329sT, null, 0, new C1065Kf2(qb1, null), 3);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = this.T;
                    if (interfaceC0543Ff0 != null) {
                        interfaceC0543Ff0.l(new C7891ui1(oa1.c));
                    }
                }
                return C0589Fq2.a;
            }
            c0017Ad2 = (C0017Ad2) this.Q;
            LX2.c(obj);
        }
        OA1 oa12 = (OA1) obj;
        oa12.a();
        M00 m00 = AbstractC3380cg2.a;
        InterfaceC1063Kf0 interfaceC1063Kf0 = this.S;
        if (interfaceC1063Kf0 != m00) {
            KX2.d(interfaceC7329sT, null, 0, new C0857If2(interfaceC1063Kf0, qb1, oa12, null), 3);
        }
        this.Q = null;
        this.P = 2;
        obj = AbstractC3380cg2.e(c0017Ad2, IA1.O, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        oa1 = (OA1) obj;
        if (oa1 != null) {
        }
        return C0589Fq2.a;
    }
}
