package defpackage;

/* renamed from: vR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8073vR1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ IW1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8073vR1(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(0);
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.R = iw1;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                KY2.b(this.Q, false);
                if (((Boolean) this.S.getValue()).booleanValue()) {
                    KY2.c(this.T, true);
                    KX2.d(this.P, null, 0, new C7823uR1(this.R, null), 3);
                } else {
                    this.U.setValue(EnumC7975v3.N);
                    this.V.setValue(EnumC7725u3.N);
                }
                return C0589Fq2.a;
            default:
                this.Q.setValue(Boolean.TRUE);
                IW1 iw1 = this.R;
                C9073zR1 c9073zR1 = new C9073zR1(iw1, null);
                InterfaceC7329sT interfaceC7329sT = this.P;
                KX2.d(interfaceC7329sT, null, 0, c9073zR1, 3);
                if (((EnumC7975v3) this.S.getValue()) == EnumC7975v3.N) {
                    KY2.c(this.T, true);
                    KY2.b(this.U, false);
                    KX2.d(interfaceC7329sT, null, 0, new AR1(iw1, null), 3);
                    this.V.setValue(null);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8073vR1(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(0);
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = iw1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
    }
}
