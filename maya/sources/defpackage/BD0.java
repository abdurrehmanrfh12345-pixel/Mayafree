package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class BD0 implements II1 {
    public final InterfaceC0959Jf0 N;
    public final AS O;
    public F82 P;

    public BD0(InterfaceC5580lT interfaceC5580lT, InterfaceC0959Jf0 interfaceC0959Jf0) {
        this.N = interfaceC0959Jf0;
        this.O = AbstractC5815mP0.a(interfaceC5580lT);
    }

    @Override // defpackage.II1
    public final void b() {
        F82 f82 = this.P;
        if (f82 != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            f82.g(cancellationException);
        }
        this.P = KX2.d(this.O, null, 0, this.N, 3);
    }

    @Override // defpackage.II1
    public final void c() {
        F82 f82 = this.P;
        if (f82 != null) {
            f82.B(new C5283kH0());
        }
        this.P = null;
    }

    @Override // defpackage.II1
    public final void d() {
        F82 f82 = this.P;
        if (f82 != null) {
            f82.B(new C5283kH0());
        }
        this.P = null;
    }
}
