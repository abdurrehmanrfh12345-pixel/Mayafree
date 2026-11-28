package defpackage;

/* renamed from: ch, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3381ch extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3381ch(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.P.setValue(Boolean.FALSE);
                Boolean bool = Boolean.TRUE;
                this.Q.setValue(bool);
                this.R.setValue(bool);
                return C0589Fq2.a;
            case 1:
                if (AbstractC3940ev1.c(this.P)) {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                    interfaceC1367Nd1.setValue(AbstractC1564Pa2.B(1, (String) interfaceC1367Nd1.getValue()));
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                    interfaceC1367Nd12.setValue(AbstractC1564Pa2.B(1, (String) interfaceC1367Nd12.getValue()));
                }
                return C0589Fq2.a;
            default:
                Boolean bool2 = Boolean.FALSE;
                this.P.setValue(bool2);
                this.Q.setValue(bool2);
                this.R.setValue("");
                return C0589Fq2.a;
        }
    }
}
