package defpackage;

/* renamed from: Az, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0102Az extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ InterfaceC5352kY1 Q;
    public final /* synthetic */ C8957yz R;
    public final /* synthetic */ C9207zz S;
    public final /* synthetic */ C0794Hq T;
    public final /* synthetic */ InterfaceC1063Kf0 U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0102Az(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1, C8957yz c8957yz, C9207zz c9207zz, C0794Hq c0794Hq, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = interfaceC0216Cb1;
        this.Q = interfaceC5352kY1;
        this.R = c8957yz;
        this.S = c9207zz;
        this.T = c0794Hq;
        this.U = c5802mM;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.V | 1);
                C9207zz c9207zz = this.S;
                C5802mM c5802mM = (C5802mM) this.U;
                IY2.a(this.P, this.Q, this.R, c9207zz, this.T, c5802mM, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.V | 1);
                C9207zz c9207zz2 = this.S;
                C5802mM c5802mM2 = (C5802mM) this.U;
                AbstractC6028nG.f(this.P, this.Q, this.R, c9207zz2, this.T, c5802mM2, (TO) obj, h2);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.V | 1);
                C9207zz c9207zz3 = this.S;
                C5802mM c5802mM3 = (C5802mM) this.U;
                AbstractC6028nG.f(this.P, this.Q, this.R, c9207zz3, this.T, c5802mM3, (TO) obj, h3);
                return C0589Fq2.a;
        }
    }
}
