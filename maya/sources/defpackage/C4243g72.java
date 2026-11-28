package defpackage;

/* renamed from: g72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4243g72 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3354ca0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ int V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC7329sT c0;
    public final /* synthetic */ C6986r52 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4243g72(C3354ca0 c3354ca0, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC7329sT interfaceC7329sT, C6986r52 c6986r52, CS cs) {
        super(2, cs);
        this.S = c3354ca0;
        this.T = str;
        this.U = str2;
        this.V = i;
        this.W = z;
        this.X = z2;
        this.Y = z3;
        this.Z = z4;
        this.a0 = interfaceC1367Nd1;
        this.b0 = interfaceC1367Nd12;
        this.c0 = interfaceC7329sT;
        this.d0 = c6986r52;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4243g72) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4243g72(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C3992f72 c3992f72 = new C3992f72(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, null);
            this.R = 1;
            if (KX2.h(lv, c3992f72, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        this.a0.setValue(Boolean.FALSE);
        this.b0.setValue(null);
        AbstractC7966v03.g(this.c0, this.d0, this.S);
        return C0589Fq2.a;
    }
}
