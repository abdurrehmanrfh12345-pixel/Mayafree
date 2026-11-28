package defpackage;

/* loaded from: classes.dex */
public final class C90 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C90(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC0439Ef0;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                I90.d((KU0) this.P, this.Q, this.R, new C2737a70(1, "", "boss", false));
                return C0589Fq2.a;
            case 1:
                I90.d((KU0) this.P, this.Q, this.R, new C2737a70(2, "", "", false));
                return C0589Fq2.a;
            case 2:
                this.Q.setValue(null);
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
                GA2 ga2 = (GA2) interfaceC1367Nd1.getValue();
                GA2 ga22 = GA2.N;
                if (ga2 == ga22) {
                    this.P.a();
                } else {
                    interfaceC1367Nd1.setValue(ga22);
                }
                return C0589Fq2.a;
            default:
                if (!((Boolean) this.Q.getValue()).booleanValue() && !((Boolean) this.R.getValue()).booleanValue()) {
                    this.P.a();
                }
                return C0589Fq2.a;
        }
    }
}
