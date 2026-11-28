package defpackage;

/* loaded from: classes.dex */
public final class V02 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ W02 O;
    public final /* synthetic */ C3967f12 P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ R02 S;
    public final /* synthetic */ InterfaceC0959Jf0 T;
    public final /* synthetic */ InterfaceC1063Kf0 U;
    public final /* synthetic */ float V;
    public final /* synthetic */ float W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V02(W02 w02, C3967f12 c3967f12, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, R02 r02, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC1063Kf0 interfaceC1063Kf0, float f, float f2, int i) {
        super(2);
        this.O = w02;
        this.P = c3967f12;
        this.Q = interfaceC0216Cb1;
        this.R = z;
        this.S = r02;
        this.T = interfaceC0959Jf0;
        this.U = interfaceC1063Kf0;
        this.V = f;
        this.W = f2;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.X | 1);
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.T;
        InterfaceC1063Kf0 interfaceC1063Kf0 = this.U;
        this.O.b(this.P, this.Q, this.R, this.S, interfaceC0959Jf0, interfaceC1063Kf0, this.V, this.W, (TO) obj, h);
        return C0589Fq2.a;
    }
}
