package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: Gg1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0652Gg1 extends N implements InterfaceC1974Sz0 {
    public static final C0652Gg1 O = new N(C1779Rc1.S);

    @Override // defpackage.InterfaceC1974Sz0
    public final JF G(C5004jA0 c5004jA0) {
        return C0756Hg1.N;
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final BY V(InterfaceC0543Ff0 interfaceC0543Ff0) {
        return C0756Hg1.N;
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final CancellationException W() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final boolean c() {
        return true;
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final boolean d() {
        return false;
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final void g(CancellationException cancellationException) {
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final InterfaceC1974Sz0 getParent() {
        return null;
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final Object r0(CS cs) {
        throw new UnsupportedOperationException("This job is always active");
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final BY y(boolean z, boolean z2, U9 u9) {
        return C0756Hg1.N;
    }
}
