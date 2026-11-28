package defpackage;

/* renamed from: k81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5248k81 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ G81 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5248k81(G81 g81, int i) {
        super(0);
        this.O = i;
        this.P = g81;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                if (this.P.g == null) {
                    G81 g81 = this.P;
                    synchronized (g81.e) {
                        g81.h();
                    }
                }
                return this.P.i;
            case 1:
                this.P.k();
                return C0589Fq2.a;
            case 2:
                return Boolean.valueOf(C4536hI0.w.r(this.P.a).s());
            case 3:
                return G81.b(this.P);
            default:
                return G81.b(this.P);
        }
    }
}
