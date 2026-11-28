package defpackage;

/* renamed from: Tm, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2025Tm implements InterfaceC1138Ky {
    public final C1921Sm[] N;

    public C2025Tm(C1921Sm[] c1921SmArr) {
        this.N = c1921SmArr;
    }

    public final void a() {
        for (C1921Sm c1921Sm : this.N) {
            BY by = c1921Sm.S;
            if (by == null) {
                by = null;
            }
            by.a();
        }
    }

    @Override // defpackage.InterfaceC1138Ky
    public final void b(Throwable th) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.N + ']';
    }
}
