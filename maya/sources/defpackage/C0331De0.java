package defpackage;

/* renamed from: De0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0331De0 extends RuntimeException {
    public final int N;
    public final Throwable O;

    public C0331De0(int i, Throwable th) {
        super(th);
        this.N = i;
        this.O = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.O;
    }
}
