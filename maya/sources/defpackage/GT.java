package defpackage;

/* loaded from: classes.dex */
public final class GT {
    public final boolean a;
    public final long b;

    public GT(long j, boolean z) {
        this.a = z;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GT)) {
            return false;
        }
        GT gt = (GT) obj;
        return this.a == gt.a && this.b == gt.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Exit(native=" + this.a + ", atMs=" + this.b + ")";
    }
}
