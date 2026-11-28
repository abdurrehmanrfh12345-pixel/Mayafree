package defpackage;

/* loaded from: classes.dex */
public final class BQ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public FQ1 R;
    public TG1 S;
    public long T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ FQ1 W;
    public final /* synthetic */ TG1 X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BQ1(FQ1 fq1, TG1 tg1, long j, CS cs) {
        super(2, cs);
        this.W = fq1;
        this.X = tg1;
        this.Y = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((BQ1) r((CS) obj2, (CQ1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        BQ1 bq1 = new BQ1(this.W, this.X, this.Y, cs);
        bq1.V = obj;
        return bq1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        FQ1 fq1;
        TG1 tg1;
        long j;
        FQ1 fq12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.O;
        if (i == 0) {
            LX2.c(obj);
            CQ1 cq1 = (CQ1) this.V;
            fq1 = this.W;
            AQ1 aq1 = new AQ1(fq1, cq1);
            GV gv = fq1.c;
            tg1 = this.X;
            long j2 = tg1.N;
            EnumC2135Un1 enumC2135Un12 = fq1.d;
            long j3 = this.Y;
            float c = fq1.c(enumC2135Un12 == enumC2135Un1 ? C1224Lt2.b(j3) : C1224Lt2.c(j3));
            this.V = fq1;
            this.R = fq1;
            this.S = tg1;
            this.T = j2;
            this.U = 1;
            gv.getClass();
            obj = KX2.h(gv.b, new FV(c, gv, aq1, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            j = j2;
            fq12 = fq1;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.T;
            tg1 = this.S;
            fq1 = this.R;
            fq12 = (FQ1) this.V;
            LX2.c(obj);
        }
        float c2 = fq12.c(((Number) obj).floatValue());
        tg1.N = fq1.d == enumC2135Un1 ? C1224Lt2.a(c2, 0.0f, 2, j) : C1224Lt2.a(0.0f, c2, 1, j);
        return C0589Fq2.a;
    }
}
