package defpackage;

/* renamed from: ub, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7861ub extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0216Cb1 O;
    public final /* synthetic */ C1783Rd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ C3816eQ1 R;
    public final /* synthetic */ InterfaceC5352kY1 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ float U;
    public final /* synthetic */ float V;
    public final /* synthetic */ C0794Hq W;
    public final /* synthetic */ InterfaceC1063Kf0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7861ub(InterfaceC0216Cb1 interfaceC0216Cb1, C1783Rd1 c1783Rd1, InterfaceC1367Nd1 interfaceC1367Nd1, C3816eQ1 c3816eQ1, InterfaceC5352kY1 interfaceC5352kY1, long j, float f, float f2, C0794Hq c0794Hq, C5802mM c5802mM) {
        super(2);
        this.O = interfaceC0216Cb1;
        this.P = c1783Rd1;
        this.Q = interfaceC1367Nd1;
        this.R = c3816eQ1;
        this.S = interfaceC5352kY1;
        this.T = j;
        this.U = f;
        this.V = f2;
        this.W = c0794Hq;
        this.X = c5802mM;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            W81.a(this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, (C5802mM) this.X, to, 384);
        }
        return C0589Fq2.a;
    }
}
