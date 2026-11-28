package defpackage;

/* loaded from: classes.dex */
public final class R20 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ N20 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ R20(InterfaceC1367Nd1 interfaceC1367Nd1, N20 n20, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = n20;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.setValue((String) obj);
                AbstractC6563pO2.c(this.Q, this.R, this.S, this.T, this.P, this.U, this.V, this.W);
                return C0589Fq2.a;
            default:
                this.P.setValue((String) obj);
                AbstractC6563pO2.c(this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.P);
                return C0589Fq2.a;
        }
    }
}
