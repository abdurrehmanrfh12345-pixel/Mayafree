package defpackage;

/* renamed from: y60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8738y60 extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public /* synthetic */ Object Q;
    public final /* synthetic */ String R = "PrimaryNotEditable";
    public final /* synthetic */ InterfaceC0439Ef0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8738y60(C2824aT c2824aT, CS cs) {
        super(cs);
        this.S = c2824aT;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8738y60) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8738y60 c8738y60 = new C8738y60((C2824aT) this.S, cs);
        c8738y60.Q = obj;
        return c8738y60;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0054  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C0017Ad2 c0017Ad2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.P;
        IA1 ia1 = IA1.N;
        if (i == 0) {
            LX2.c(obj);
            c0017Ad2 = (C0017Ad2) this.Q;
            this.Q = c0017Ad2;
            this.P = 1;
            obj = AbstractC3380cg2.c(c0017Ad2, ia1, this, 1);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                if (((OA1) obj) != null) {
                    this.S.a();
                }
                return C0589Fq2.a;
            }
            c0017Ad2 = (C0017Ad2) this.Q;
            LX2.c(obj);
        }
        OA1 oa1 = (OA1) obj;
        if (TX2.b(this.R, "SecondaryEditable")) {
            oa1.a();
        }
        this.Q = null;
        this.P = 2;
        obj = AbstractC3380cg2.e(c0017Ad2, ia1, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        if (((OA1) obj) != null) {
        }
        return C0589Fq2.a;
    }
}
