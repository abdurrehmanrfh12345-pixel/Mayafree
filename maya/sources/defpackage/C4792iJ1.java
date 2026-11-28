package defpackage;

/* renamed from: iJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4792iJ1 implements InterfaceC8286wI0 {
    public final /* synthetic */ EnumC5787mI0 N;
    public final /* synthetic */ UG1 O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ EnumC5787mI0 Q;
    public final /* synthetic */ InterfaceC1761Qy R;
    public final /* synthetic */ InterfaceC3872ee1 S;
    public final /* synthetic */ InterfaceC0959Jf0 T;

    public C4792iJ1(EnumC5787mI0 enumC5787mI0, UG1 ug1, InterfaceC7329sT interfaceC7329sT, EnumC5787mI0 enumC5787mI02, C1865Ry c1865Ry, C4625he1 c4625he1, InterfaceC0959Jf0 interfaceC0959Jf0) {
        this.N = enumC5787mI0;
        this.O = ug1;
        this.P = interfaceC7329sT;
        this.Q = enumC5787mI02;
        this.R = c1865Ry;
        this.S = c4625he1;
        this.T = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC8286wI0
    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        EnumC5787mI0 enumC5787mI02 = this.N;
        UG1 ug1 = this.O;
        if (enumC5787mI0 == enumC5787mI02) {
            ug1.N = KX2.d(this.P, null, 0, new C4541hJ1(this.S, this.T, null), 3);
            return;
        }
        if (enumC5787mI0 == this.Q) {
            InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) ug1.N;
            if (interfaceC1974Sz0 != null) {
                interfaceC1974Sz0.g(null);
            }
            ug1.N = null;
        }
        if (enumC5787mI0 == EnumC5787mI0.ON_DESTROY) {
            this.R.k(C0589Fq2.a);
        }
    }
}
