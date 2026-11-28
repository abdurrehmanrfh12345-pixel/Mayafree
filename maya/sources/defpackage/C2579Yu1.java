package defpackage;

/* renamed from: Yu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2579Yu1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2579Yu1(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                AbstractC3940ev1.h(this.P, this.Q, this.R, this.S);
                return C0589Fq2.a;
            case 1:
                this.P.setValue(null);
                this.Q.setValue(null);
                this.R.setValue(null);
                this.S.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            default:
                this.P.setValue(null);
                this.Q.setValue(null);
                this.R.setValue(null);
                this.S.setValue(Boolean.TRUE);
                return C0589Fq2.a;
        }
    }
}
