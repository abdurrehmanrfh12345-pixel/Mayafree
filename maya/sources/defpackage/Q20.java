package defpackage;

/* loaded from: classes.dex */
public final class Q20 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ N20 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q20(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, N20 n20, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = n20;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
        this.X = interfaceC1367Nd18;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.setValue(AbstractC1564Pa2.s0((String) obj).toString());
                this.Q.setValue(null);
                AbstractC6563pO2.c(this.R, this.S, this.P, this.T, this.U, this.V, this.W, this.X);
                return C0589Fq2.a;
            case 1:
                this.P.setValue((String) obj);
                this.Q.setValue(null);
                AbstractC6563pO2.c(this.R, this.S, this.T, this.P, this.U, this.V, this.W, this.X);
                return C0589Fq2.a;
            case 2:
                this.P.setValue(AbstractC1564Pa2.s0((String) obj).toString());
                this.Q.setValue(null);
                AbstractC6563pO2.c(this.R, this.S, this.T, this.U, this.V, this.P, this.W, this.X);
                return C0589Fq2.a;
            default:
                String str = (String) obj;
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (Character.isDigit(charAt)) {
                        sb.append(charAt);
                    }
                }
                this.P.setValue(AbstractC1564Pa2.p0(5, sb.toString()));
                this.Q.setValue(null);
                AbstractC6563pO2.c(this.R, this.S, this.T, this.U, this.V, this.W, this.P, this.X);
                return C0589Fq2.a;
        }
    }
}
