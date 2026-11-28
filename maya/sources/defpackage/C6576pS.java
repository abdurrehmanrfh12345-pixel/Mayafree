package defpackage;

/* renamed from: pS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6576pS extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6576pS(I i, CS cs) {
        super(cs);
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6576pS) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6576pS c6576pS = new C6576pS((I) this.R, cs);
        c6576pS.Q = obj;
        return c6576pS;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C0017Ad2 c0017Ad2;
        OA1 oa1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.P;
        if (i == 0) {
            LX2.c(obj);
            c0017Ad2 = (C0017Ad2) this.Q;
            this.Q = c0017Ad2;
            this.P = 1;
            obj = V03.a(c0017Ad2, this);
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
                    oa1.a();
                }
                return C0589Fq2.a;
            }
            c0017Ad2 = (C0017Ad2) this.Q;
            LX2.c(obj);
        }
        OA1 oa12 = (OA1) obj;
        oa12.a();
        this.R.l(new C7891ui1(oa12.c));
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
