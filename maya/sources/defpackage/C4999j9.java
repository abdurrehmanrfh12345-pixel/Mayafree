package defpackage;

/* renamed from: j9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4999j9 extends AbstractC8122vd2 implements InterfaceC1167Lf0 {
    public int R;
    public /* synthetic */ C7749u9 S;
    public /* synthetic */ C8064vP0 T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C6027nF2 V;
    public final /* synthetic */ float W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4999j9(C6027nF2 c6027nF2, float f, CS cs) {
        super(4, cs);
        this.V = c6027nF2;
        this.W = f;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        C4999j9 c4999j9 = new C4999j9(this.V, this.W, (CS) obj4);
        c4999j9.S = (C7749u9) obj;
        c4999j9.T = (C8064vP0) obj2;
        c4999j9.U = obj3;
        return c4999j9.u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, RG1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C7749u9 c7749u9 = this.S;
            float d = this.T.d(this.U);
            if (!Float.isNaN(d)) {
                ?? obj2 = new Object();
                C6027nF2 c6027nF2 = this.V;
                float h = Float.isNaN(((C2559Yp1) c6027nF2.j).h()) ? 0.0f : ((C2559Yp1) c6027nF2.j).h();
                obj2.N = h;
                C4750i9 c4750i9 = new C4750i9(c7749u9, obj2, 0);
                this.S = null;
                this.T = null;
                this.R = 1;
                if (AbstractC1416Np2.a(h, d, this.W, (InterfaceC6370od) c6027nF2.c, c4750i9, this) == enumC7579tT) {
                    return enumC7579tT;
                }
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
