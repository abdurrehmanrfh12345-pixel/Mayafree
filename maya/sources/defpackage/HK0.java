package defpackage;

/* loaded from: classes.dex */
public final class HK0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HK0(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(0);
        this.Q = interfaceC0439Ef0;
        this.P = interfaceC0543Ff0;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.R.setValue(Boolean.FALSE);
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.Q;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                } else {
                    InterfaceC0543Ff0 interfaceC0543Ff0 = this.P;
                    if (interfaceC0543Ff0 != null) {
                        interfaceC0543Ff0.l("play_friends");
                    }
                }
                return C0589Fq2.a;
            default:
                String obj = AbstractC1564Pa2.s0((String) this.R.getValue()).toString();
                if (obj.length() > 0) {
                    this.P.l(obj);
                } else {
                    this.Q.a();
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HK0(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(0);
        this.P = interfaceC0543Ff0;
        this.Q = interfaceC0439Ef0;
        this.R = interfaceC1367Nd1;
    }
}
