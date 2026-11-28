package defpackage;

/* renamed from: Xq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2457Xq extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2457Xq(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0);
        this.Q = interfaceC0543Ff0;
        this.P = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.Q;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
        switch (this.O) {
            case 0:
                C6013nC0 c6013nC0 = AbstractC4925ir.a;
                interfaceC1367Nd1.setValue((String) interfaceC1367Nd12.getValue());
                interfaceC0543Ff0.l((String) interfaceC1367Nd12.getValue());
                return c0589Fq2;
            default:
                Double j = AbstractC2188Va2.j((String) interfaceC1367Nd12.getValue());
                if (j != null) {
                    interfaceC0543Ff0.l(Double.valueOf(j.doubleValue()));
                }
                interfaceC1367Nd12.setValue("");
                interfaceC1367Nd1.setValue("");
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2457Xq(InterfaceC1367Nd1 interfaceC1367Nd1, C8036vI0 c8036vI0, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0);
        this.P = interfaceC1367Nd1;
        this.Q = c8036vI0;
        this.R = interfaceC1367Nd12;
    }
}
