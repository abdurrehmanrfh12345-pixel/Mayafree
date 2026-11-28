package defpackage;

/* renamed from: Br2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0177Br2 extends UnsupportedOperationException {
    public final C3605da0 N;

    public C0177Br2(C3605da0 c3605da0) {
        this.N = c3605da0;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.N));
    }
}
