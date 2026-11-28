package defpackage;

/* loaded from: classes.dex */
public final class CO extends IllegalStateException {
    public final String N;

    public CO(String str) {
        this.N = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.N;
    }
}
