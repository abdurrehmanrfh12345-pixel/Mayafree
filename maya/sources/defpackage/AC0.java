package defpackage;

/* loaded from: classes.dex */
public final class AC0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1761Qy P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AC0(C1865Ry c1865Ry, int i) {
        super(1);
        this.O = i;
        this.P = c1865Ry;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                InterfaceC1761Qy interfaceC1761Qy = this.P;
                if (interfaceC1761Qy.c()) {
                    interfaceC1761Qy.k(bool);
                }
                return C0589Fq2.a;
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                InterfaceC1761Qy interfaceC1761Qy2 = this.P;
                if (interfaceC1761Qy2.c()) {
                    interfaceC1761Qy2.k(bool2);
                }
                return C0589Fq2.a;
            default:
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                this.P.k(c0589Fq2);
                return c0589Fq2;
        }
    }
}
