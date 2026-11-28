package defpackage;

/* renamed from: lf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5631lf2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1063Kf0 P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ float T;
    public final /* synthetic */ InterfaceC0959Jf0 U;
    public final /* synthetic */ InterfaceC0959Jf0 V;
    public final /* synthetic */ C3816eQ1 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5631lf2(int i, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, float f, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, C3816eQ1 c3816eQ1, int i2) {
        super(2);
        this.O = i;
        this.P = interfaceC1063Kf0;
        this.Q = interfaceC0216Cb1;
        this.R = j;
        this.S = j2;
        this.T = f;
        this.U = interfaceC0959Jf0;
        this.V = c5802mM;
        this.W = c3816eQ1;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.X | 1);
        C5802mM c5802mM = (C5802mM) this.V;
        AbstractC6381of2.b(this.O, this.P, this.Q, this.R, this.S, this.T, this.U, c5802mM, this.W, (TO) obj, h);
        return C0589Fq2.a;
    }
}
