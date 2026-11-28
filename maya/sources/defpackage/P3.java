package defpackage;

/* loaded from: classes.dex */
public final class P3 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ IW1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P3(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, IW1 iw1, int i) {
        super(0);
        this.O = i;
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = iw1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.Q.setValue(Boolean.TRUE);
                this.R.setValue(Boolean.FALSE);
                KX2.d(this.P, null, 0, new D3(this.S, null), 3);
                synchronized (C1994Te0.c) {
                    F82 f82 = C1994Te0.d;
                    if (f82 != null) {
                        if (f82.c()) {
                            C1994Te0.e = "orb_chosen";
                            f82.g(null);
                        }
                    }
                }
                return C0589Fq2.a;
            default:
                KY2.c(this.Q, false);
                KY2.b(this.R, false);
                KX2.d(this.P, null, 0, new C7573tR1(this.S, null), 3);
                return C0589Fq2.a;
        }
    }
}
