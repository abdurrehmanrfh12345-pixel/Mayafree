package defpackage;

/* renamed from: nn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6160nn extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ IW1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ C2663Zp1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6160nn(int i, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, C2663Zp1 c2663Zp1, IW1 iw1) {
        super(1);
        this.O = i;
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = iw1;
        this.S = interfaceC1367Nd12;
        this.T = c2663Zp1;
        this.U = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
        this.W = interfaceC1367Nd15;
        this.X = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                this.Q.setValue(bool);
                KX2.d(this.P, null, 0, new C5910mn(this.R, booleanValue, null), 3);
                NU2.b(this.S, this.T, this.Q, this.U, this.V, this.W, this.X);
                return C0589Fq2.a;
            case 1:
                Boolean bool2 = (Boolean) obj;
                boolean booleanValue2 = bool2.booleanValue();
                this.Q.setValue(bool2);
                KX2.d(this.P, null, 0, new C6410on(this.R, booleanValue2, null), 3);
                NU2.b(this.S, this.T, this.U, this.Q, this.V, this.W, this.X);
                return C0589Fq2.a;
            case 2:
                Boolean bool3 = (Boolean) obj;
                boolean booleanValue3 = bool3.booleanValue();
                this.Q.setValue(bool3);
                KX2.d(this.P, null, 0, new C6660pn(this.R, booleanValue3, null), 3);
                NU2.b(this.S, this.T, this.U, this.V, this.Q, this.W, this.X);
                return C0589Fq2.a;
            case 3:
                Boolean bool4 = (Boolean) obj;
                boolean booleanValue4 = bool4.booleanValue();
                this.Q.setValue(bool4);
                KX2.d(this.P, null, 0, new C6910qn(this.R, booleanValue4, null), 3);
                NU2.b(this.S, this.T, this.U, this.V, this.W, this.Q, this.X);
                return C0589Fq2.a;
            default:
                Boolean bool5 = (Boolean) obj;
                boolean booleanValue5 = bool5.booleanValue();
                this.Q.setValue(bool5);
                KX2.d(this.P, null, 0, new C7159rn(this.R, booleanValue5, null), 3);
                NU2.b(this.S, this.T, this.U, this.V, this.W, this.X, this.Q);
                return C0589Fq2.a;
        }
    }
}
