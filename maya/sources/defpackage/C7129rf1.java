package defpackage;

/* renamed from: rf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7129rf1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ InterfaceC5352kY1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ float T;
    public final /* synthetic */ OD2 U;
    public final /* synthetic */ InterfaceC1063Kf0 V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7129rf1(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1, long j, long j2, float f, OD2 od2, C5802mM c5802mM, int i) {
        super(2);
        this.P = interfaceC0216Cb1;
        this.Q = interfaceC5352kY1;
        this.R = j;
        this.S = j2;
        this.T = f;
        this.U = od2;
        this.V = c5802mM;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.W | 1);
                long j = this.S;
                C5802mM c5802mM = (C5802mM) this.V;
                OD2 od2 = this.U;
                InterfaceC0216Cb1 interfaceC0216Cb1 = this.P;
                InterfaceC5352kY1 interfaceC5352kY1 = this.Q;
                long j2 = this.R;
                AbstractC8629xf1.a(this.T, h, j2, j, c5802mM, (TO) obj, interfaceC0216Cb1, interfaceC5352kY1, od2);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.W | 1);
                float f = this.T;
                C5802mM c5802mM2 = (C5802mM) this.V;
                AbstractC8629xf1.b(f, h2, this.R, this.S, c5802mM2, (TO) obj, this.P, this.Q, this.U);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7129rf1(OD2 od2, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1, long j, long j2, float f, C5802mM c5802mM, int i) {
        super(2);
        this.U = od2;
        this.P = interfaceC0216Cb1;
        this.Q = interfaceC5352kY1;
        this.R = j;
        this.S = j2;
        this.T = f;
        this.V = c5802mM;
        this.W = i;
    }
}
