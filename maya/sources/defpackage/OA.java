package defpackage;

/* loaded from: classes.dex */
public final class OA extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OA(InterfaceC7329sT interfaceC7329sT, String str, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC7329sT;
        this.Q = str;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                KX2.d(this.P, null, 0, new NA(this.Q, this.R, null), 3);
                return C0589Fq2.a;
            case 1:
                KX2.d(this.P, null, 0, new SN0(this.Q, this.R, null), 3);
                return C0589Fq2.a;
            case 2:
                KX2.d(this.P, null, 0, new C6960qz1(this.Q, this.R, null), 3);
                return C0589Fq2.a;
            default:
                KX2.d(this.P, null, 0, new C5483l42(this.Q, this.R, null), 3);
                return C0589Fq2.a;
        }
    }
}
