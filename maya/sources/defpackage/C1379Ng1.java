package defpackage;

/* renamed from: Ng1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1379Ng1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ String P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1379Ng1(boolean z, String str, boolean z2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(0);
        this.O = z;
        this.P = str;
        this.Q = z2;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        if (!this.O) {
            this.R.setValue(Boolean.TRUE);
        } else if (!TX2.b(this.P, "soul") && this.Q) {
            if (((Boolean) this.S.getValue()).booleanValue()) {
                this.U.setValue(Boolean.TRUE);
            } else {
                this.T.setValue(Boolean.TRUE);
            }
        }
        return C0589Fq2.a;
    }
}
