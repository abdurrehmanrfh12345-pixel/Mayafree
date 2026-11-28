package defpackage;

/* renamed from: wQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8318wQ0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ IQ0 P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ QP0 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ J92 T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8318wQ0(IQ0 iq0, AS as, QP0 qp0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, int i) {
        super(1);
        this.O = i;
        this.P = iq0;
        this.Q = as;
        this.R = qp0;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
        this.W = interfaceC1367Nd15;
        this.X = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                String str = (String) obj;
                IQ0 iq0 = this.P;
                iq0.l(str);
                iq0.j(str);
                KX2.d(this.Q, null, 0, new C8068vQ0(this.R, this.S, (InterfaceC1367Nd1) this.T, (InterfaceC1367Nd1) this.U, this.V, this.W, this.X, null), 3);
                return C0589Fq2.a;
            default:
                this.P.k((String) obj);
                KX2.d(this.Q, null, 0, new C8818yQ0(this.R, this.S, (InterfaceC1367Nd1) this.T, (InterfaceC1367Nd1) this.U, this.V, this.W, this.X, null), 3);
                return C0589Fq2.a;
        }
    }
}
