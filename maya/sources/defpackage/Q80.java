package defpackage;

/* loaded from: classes.dex */
public final class Q80 implements U80 {
    public final long a;
    public final long b;

    public Q80(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q80)) {
            return false;
        }
        Q80 q80 = (Q80) obj;
        return this.a == q80.a && this.b == q80.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Downloading(done=");
        sb.append(this.a);
        sb.append(", total=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
