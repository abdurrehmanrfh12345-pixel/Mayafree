package defpackage;

/* renamed from: vS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8077vS1 extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8077vS1(C7741u7 c7741u7, CS cs) {
        super(cs);
        this.R = c7741u7;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8077vS1) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8077vS1 c8077vS1 = new C8077vS1((C7741u7) this.R, cs);
        c8077vS1.Q = obj;
        return c8077vS1;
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
        if (oa1 != null) {
            this.R.l(new C7891ui1(oa1.c));
        }
        return C0589Fq2.a;
    }
}
