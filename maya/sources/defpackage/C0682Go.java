package defpackage;

/* renamed from: Go, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0682Go extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3150bl2 P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0682Go(C3150bl2 c3150bl2, InterfaceC0543Ff0 interfaceC0543Ff0, int i) {
        super(1);
        this.O = i;
        this.P = c3150bl2;
        this.Q = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                C2332Wk2 c2332Wk2 = (C2332Wk2) obj;
                C3150bl2 c3150bl2 = this.P;
                if (c3150bl2 != null) {
                    c3150bl2.b.setValue(c2332Wk2);
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.Q;
                if (interfaceC0543Ff0 != null) {
                    interfaceC0543Ff0.l(c2332Wk2);
                }
                return C0589Fq2.a;
            default:
                C3150bl2 c3150bl22 = this.P;
                C6986r52 c6986r52 = c3150bl22.d;
                InterfaceC0543Ff0 interfaceC0543Ff02 = this.Q;
                c6986r52.add(interfaceC0543Ff02);
                return new C0002Aa(8, c3150bl22, interfaceC0543Ff02);
        }
    }
}
