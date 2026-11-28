package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class RK1 implements Serializable {
    public final Throwable N;

    public RK1(Throwable th) {
        this.N = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof RK1) {
            if (TX2.b(this.N, ((RK1) obj).N)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.N.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.N + ')';
    }
}
