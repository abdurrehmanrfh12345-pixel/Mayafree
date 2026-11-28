package defpackage;

/* loaded from: classes.dex */
public final class Z82 {
    public final double a;
    public final long b;

    public Z82(double d, long j) {
        this.a = d;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z82)) {
            return false;
        }
        Z82 z82 = (Z82) obj;
        return Double.compare(this.a, z82.a) == 0 && this.b == z82.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Measured(rtf=");
        sb.append(this.a);
        sb.append(", loadMs=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
