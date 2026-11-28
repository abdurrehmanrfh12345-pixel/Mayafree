package defpackage;

/* loaded from: classes.dex */
public final class WS extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C7032rH0 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ C1292Mk2 R;
    public final /* synthetic */ C0669Gk2 S;
    public final /* synthetic */ C2478Xv0 T;
    public final /* synthetic */ InterfaceC8641xi1 U;
    public final /* synthetic */ C8900yk2 V;
    public final /* synthetic */ InterfaceC7329sT W;
    public final /* synthetic */ C2461Xr X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WS(C7032rH0 c7032rH0, boolean z, boolean z2, C1292Mk2 c1292Mk2, C0669Gk2 c0669Gk2, C2478Xv0 c2478Xv0, InterfaceC8641xi1 interfaceC8641xi1, C8900yk2 c8900yk2, InterfaceC7329sT interfaceC7329sT, C2461Xr c2461Xr) {
        super(1);
        this.O = c7032rH0;
        this.P = z;
        this.Q = z2;
        this.R = c1292Mk2;
        this.S = c0669Gk2;
        this.T = c2478Xv0;
        this.U = interfaceC8641xi1;
        this.V = c8900yk2;
        this.W = interfaceC7329sT;
        this.X = c2461Xr;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C2436Xk2 d;
        EnumC1778Rc0 enumC1778Rc0 = (EnumC1778Rc0) obj;
        C7032rH0 c7032rH0 = this.O;
        if (c7032rH0.b() != enumC1778Rc0.a()) {
            c7032rH0.f.setValue(Boolean.valueOf(enumC1778Rc0.a()));
            if (c7032rH0.b() && this.P && !this.Q) {
                AbstractC1417Nq.f(this.R, c7032rH0, this.S, this.T, this.U);
            } else {
                AbstractC1417Nq.e(c7032rH0);
            }
            if (enumC1778Rc0.a() && (d = c7032rH0.d()) != null) {
                KX2.d(this.W, null, 0, new VS(this.X, this.S, this.O, d, this.U, null), 3);
            }
            if (!enumC1778Rc0.a()) {
                this.V.g(null);
            }
        }
        return C0589Fq2.a;
    }
}
