package defpackage;

/* renamed from: lp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5669lp0 extends AbstractC4668hp0 {
    public boolean Q;

    @Override // defpackage.AbstractC4668hp0, defpackage.InterfaceC6994r72
    public final long X(C1945Ss c1945Ss, long j) {
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount < 0: ").toString());
        }
        if (!(!this.O)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.Q) {
            return -1L;
        }
        long X = super.X(c1945Ss, j);
        if (X != -1) {
            return X;
        }
        this.Q = true;
        c();
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.O) {
            return;
        }
        if (!this.Q) {
            c();
        }
        this.O = true;
    }
}
