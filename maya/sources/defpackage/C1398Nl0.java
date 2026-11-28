package defpackage;

/* renamed from: Nl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1398Nl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ InterfaceC8669xp1 S;
    public final /* synthetic */ InterfaceC1063Kf0 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1398Nl0(InterfaceC0216Cb1 interfaceC0216Cb1, float f, long j, C0794Hq c0794Hq, InterfaceC8669xp1 interfaceC8669xp1, InterfaceC2629Zh interfaceC2629Zh, O8 o8, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.P = interfaceC0216Cb1;
        this.R = f;
        this.Q = j;
        this.W = c0794Hq;
        this.S = interfaceC8669xp1;
        this.X = interfaceC2629Zh;
        this.Y = o8;
        this.T = c5802mM;
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.U | 1);
                int i = this.V;
                C5802mM c5802mM = (C5802mM) this.T;
                AbstractC8582xT2.d(this.P, this.R, this.Q, (C0794Hq) this.W, this.S, (InterfaceC2629Zh) this.X, (O8) this.Y, c5802mM, (TO) obj, h, i);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.U | 1);
                int i2 = this.V;
                C5802mM c5802mM2 = (C5802mM) this.T;
                HR2.b(this.P, (InterfaceC0439Ef0) this.W, (InterfaceC5352kY1) this.X, this.Q, (ZK) this.Y, this.R, this.S, c5802mM2, (TO) obj, h2, i2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1398Nl0(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC5352kY1 interfaceC5352kY1, long j, ZK zk, float f, InterfaceC8669xp1 interfaceC8669xp1, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.P = interfaceC0216Cb1;
        this.W = interfaceC0439Ef0;
        this.X = interfaceC5352kY1;
        this.Q = j;
        this.Y = zk;
        this.R = f;
        this.S = interfaceC8669xp1;
        this.T = c5802mM;
        this.U = i;
        this.V = i2;
    }
}
