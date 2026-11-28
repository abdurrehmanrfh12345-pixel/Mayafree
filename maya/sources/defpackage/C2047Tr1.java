package defpackage;

/* renamed from: Tr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2047Tr1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3534dI1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2047Tr1(C3534dI1 c3534dI1, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = c3534dI1;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.P.l("hangup");
                this.Q.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 1:
                this.P.l("hangup");
                this.Q.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 2:
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.P.T;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                }
                this.Q.setValue(Boolean.valueOf(this.P.S));
                return C0589Fq2.a;
            default:
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                if (!((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                    C3534dI1 c3534dI1 = this.P;
                    KX2.d(c3534dI1.A, null, 0, new C2782aI1(c3534dI1, "call", "pc", null), 3);
                    interfaceC1367Nd1.setValue(Boolean.TRUE);
                }
                return C0589Fq2.a;
        }
    }
}
