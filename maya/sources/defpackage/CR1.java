package defpackage;

/* loaded from: classes.dex */
public final class CR1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ IW1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CR1(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, IW1 iw1) {
        super(1);
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = iw1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                KX2.d(this.P, null, 0, new BR1(this.T, ((Number) obj).intValue(), this.Q, this.R, null), 3);
                this.S.setValue(EnumC7725u3.P);
                return C0589Fq2.a;
            default:
                String str = (String) obj;
                this.Q.setValue(str);
                boolean z = !((Boolean) this.R.getValue()).booleanValue() && AbstractC9182zs2.d(str);
                this.S.setValue(Boolean.valueOf(z));
                if (!z) {
                    KX2.d(this.P, null, 0, new C6848qX1(this.T, str, null), 3);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CR1(AS as, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(1);
        this.P = as;
        this.T = iw1;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
    }
}
