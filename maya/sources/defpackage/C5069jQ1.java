package defpackage;

/* renamed from: jQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5069jQ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ FQ1 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ RG1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5069jQ1(FQ1 fq1, long j, RG1 rg1, CS cs) {
        super(2, cs);
        this.T = fq1;
        this.U = j;
        this.V = rg1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5069jQ1) r((CS) obj2, (CQ1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5069jQ1 c5069jQ1 = new C5069jQ1(this.T, this.U, this.V, cs);
        c5069jQ1.S = obj;
        return c5069jQ1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            CQ1 cq1 = (CQ1) this.S;
            FQ1 fq1 = this.T;
            float f = fq1.f(this.U);
            L7 l7 = new L7(this.V, fq1, cq1, 17);
            this.R = 1;
            if (AbstractC1416Np2.c(0.0f, f, null, l7, this, 12) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
