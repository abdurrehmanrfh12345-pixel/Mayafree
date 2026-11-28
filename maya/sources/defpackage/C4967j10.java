package defpackage;

/* renamed from: j10, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4967j10 extends AbstractC8122vd2 implements InterfaceC1167Lf0 {
    public int R;
    public /* synthetic */ C7749u9 S;
    public /* synthetic */ C8064vP0 T;
    public /* synthetic */ EnumC5469l10 U;
    public final /* synthetic */ C5218k10 V;
    public final /* synthetic */ float W;
    public final /* synthetic */ InterfaceC6370od X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4967j10(C5218k10 c5218k10, float f, InterfaceC6370od interfaceC6370od, CS cs) {
        super(4, cs);
        this.V = c5218k10;
        this.W = f;
        this.X = interfaceC6370od;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        C4967j10 c4967j10 = new C4967j10(this.V, this.W, this.X, (CS) obj4);
        c4967j10.S = (C7749u9) obj;
        c4967j10.T = (C8064vP0) obj2;
        c4967j10.U = (EnumC5469l10) obj3;
        return c4967j10.u(C0589Fq2.a);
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
                C5218k10 c5218k10 = this.V;
                float h = Float.isNaN(((C2559Yp1) c5218k10.a.j).h()) ? 0.0f : ((C2559Yp1) c5218k10.a.j).h();
                obj2.N = h;
                C4750i9 c4750i9 = new C4750i9(c7749u9, obj2, 1);
                this.S = null;
                this.T = null;
                this.R = 1;
                if (AbstractC1416Np2.a(h, d, this.W, this.X, c4750i9, this) == enumC7579tT) {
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
