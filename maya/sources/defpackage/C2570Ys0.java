package defpackage;

import java.util.concurrent.Executor;

/* renamed from: Ys0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2570Ys0 extends AbstractC1946Ss0 {
    public final Executor g0;
    public final Object h0 = new Object();
    public InterfaceC7188ru0 i0;
    public C2466Xs0 j0;

    public C2570Ys0(Executor executor) {
        this.g0 = executor;
    }

    @Override // defpackage.AbstractC1946Ss0
    public final InterfaceC7188ru0 a(InterfaceC7688tu0 interfaceC7688tu0) {
        return interfaceC7688tu0.k();
    }

    @Override // defpackage.AbstractC1946Ss0
    public final void d() {
        synchronized (this.h0) {
            try {
                InterfaceC7188ru0 interfaceC7188ru0 = this.i0;
                if (interfaceC7188ru0 != null) {
                    interfaceC7188ru0.close();
                    this.i0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.AbstractC1946Ss0
    public final void f(InterfaceC7188ru0 interfaceC7188ru0) {
        synchronized (this.h0) {
            try {
                if (!this.f0) {
                    interfaceC7188ru0.close();
                    return;
                }
                if (this.j0 == null) {
                    C2466Xs0 c2466Xs0 = new C2466Xs0(interfaceC7188ru0, this);
                    this.j0 = c2466Xs0;
                    OJ2.a(b(c2466Xs0), new C2258Vs0(c2466Xs0, 0), AbstractC7102rY2.k());
                } else {
                    if (interfaceC7188ru0.p().e() <= this.j0.O.p().e()) {
                        interfaceC7188ru0.close();
                    } else {
                        InterfaceC7188ru0 interfaceC7188ru02 = this.i0;
                        if (interfaceC7188ru02 != null) {
                            interfaceC7188ru02.close();
                        }
                        this.i0 = interfaceC7188ru0;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
