package defpackage;

/* renamed from: r60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6988r60 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C8238w60 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ C3816eQ1 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC5352kY1 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ float W;
    public final /* synthetic */ float X;
    public final /* synthetic */ C0794Hq Y;
    public final /* synthetic */ InterfaceC1063Kf0 Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6988r60(C8238w60 c8238w60, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, C3816eQ1 c3816eQ1, boolean z2, InterfaceC5352kY1 interfaceC5352kY1, long j, float f, float f2, C0794Hq c0794Hq, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.O = c8238w60;
        this.P = z;
        this.Q = interfaceC0439Ef0;
        this.R = interfaceC0216Cb1;
        this.S = c3816eQ1;
        this.T = z2;
        this.U = interfaceC5352kY1;
        this.V = j;
        this.W = f;
        this.X = f2;
        this.Y = c0794Hq;
        this.Z = c5802mM;
        this.a0 = i;
        this.b0 = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.a0 | 1);
        int h2 = LU2.h(this.b0);
        float f = this.X;
        C5802mM c5802mM = (C5802mM) this.Z;
        this.O.a(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, f, this.Y, c5802mM, (TO) obj, h, h2);
        return C0589Fq2.a;
    }
}
