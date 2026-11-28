package defpackage;

/* loaded from: classes.dex */
public final class O6 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C5738m6 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O6(C5738m6 c5738m6, int i) {
        super(1);
        this.O = i;
        this.P = c5738m6;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.d.g(null);
                return C0589Fq2.a;
            case 1:
                this.P.l = true;
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.P.m;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                }
                return C0589Fq2.a;
            default:
                String str = (String) obj;
                X72 x72 = this.P.f;
                boolean z = false;
                if (x72.a.get() != 2) {
                    synchronized (x72) {
                        if (x72.a.get() != 2 && !x72.d) {
                            InterfaceC0543Ff0 interfaceC0543Ff0 = x72.c;
                            if (interfaceC0543Ff0 == null) {
                                x72.b.add(str);
                                x72.g += str.length();
                            } else {
                                x72.f++;
                                if (!((Boolean) interfaceC0543Ff0.l(str)).booleanValue()) {
                                    x72.d = true;
                                }
                            }
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
