package defpackage;

/* renamed from: eu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3935eu0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ AbstractC1519Op1 O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ P8 R;
    public final /* synthetic */ KR S;
    public final /* synthetic */ float T;
    public final /* synthetic */ AbstractC3043bL U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3935eu0(AbstractC1519Op1 abstractC1519Op1, String str, InterfaceC0216Cb1 interfaceC0216Cb1, P8 p8, KR kr, float f, AbstractC3043bL abstractC3043bL, int i, int i2) {
        super(2);
        this.O = abstractC1519Op1;
        this.P = str;
        this.Q = interfaceC0216Cb1;
        this.R = p8;
        this.S = kr;
        this.T = f;
        this.U = abstractC3043bL;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        float f = this.T;
        AbstractC3043bL abstractC3043bL = this.U;
        AbstractC4088fV2.a(this.O, this.P, this.Q, this.R, this.S, f, abstractC3043bL, (TO) obj, h, this.W);
        return C0589Fq2.a;
    }
}
