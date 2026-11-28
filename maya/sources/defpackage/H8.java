package defpackage;

/* loaded from: classes.dex */
public final class H8 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0959Jf0 O;
    public final /* synthetic */ InterfaceC0959Jf0 P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;
    public final /* synthetic */ InterfaceC5352kY1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ float T;
    public final /* synthetic */ long U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ InterfaceC0959Jf0 X;
    public final /* synthetic */ InterfaceC0959Jf0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H8(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, InterfaceC5352kY1 interfaceC5352kY1, long j, float f, long j2, long j3, long j4, InterfaceC0959Jf0 interfaceC0959Jf04, C5802mM c5802mM) {
        super(2);
        this.O = interfaceC0959Jf0;
        this.P = interfaceC0959Jf02;
        this.Q = interfaceC0959Jf03;
        this.R = interfaceC5352kY1;
        this.S = j;
        this.T = f;
        this.U = j2;
        this.V = j3;
        this.W = j4;
        this.X = interfaceC0959Jf04;
        this.Y = c5802mM;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = 2;
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            C5802mM o = AbstractC1416Np2.o(1163543932, to, new B8(this.X, (C5802mM) this.Y, i));
            int i2 = AbstractC4348gY.a;
            M8.a(o, null, this.O, this.P, this.Q, this.R, this.S, this.T, AbstractC4798iL.d(26, to), this.U, this.V, this.W, to, 6, 0);
        }
        return C0589Fq2.a;
    }
}
