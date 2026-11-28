package defpackage;

import java.io.IOException;

/* renamed from: tp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7668tp0 implements InterfaceC0439Ef0 {
    public final C0375Dp0 N;
    public final /* synthetic */ C0063Ap0 O;

    public C7668tp0(C0063Ap0 c0063Ap0, C0375Dp0 c0375Dp0) {
        this.O = c0063Ap0;
        this.N = c0375Dp0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0063Ap0 c0063Ap0 = this.O;
        C0375Dp0 c0375Dp0 = this.N;
        try {
            c0375Dp0.d(this);
            do {
            } while (c0375Dp0.c(false, this));
            c0063Ap0.c(1, 9, null);
        } catch (IOException e) {
            c0063Ap0.c(2, 2, e);
        } catch (Throwable th) {
            c0063Ap0.c(3, 3, null);
            AbstractC1013Js2.d(c0375Dp0);
            throw th;
        }
        AbstractC1013Js2.d(c0375Dp0);
        return C0589Fq2.a;
    }
}
