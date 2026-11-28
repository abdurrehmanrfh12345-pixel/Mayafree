package defpackage;

/* loaded from: classes.dex */
public final class N51 implements T51 {
    public final U51 a;
    public final boolean b;

    public N51(U51 u51, boolean z) {
        this.a = u51;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N51)) {
            return false;
        }
        N51 n51 = (N51) obj;
        return TX2.b(this.a, n51.a) && this.b == n51.b;
    }

    public final int hashCode() {
        U51 u51 = this.a;
        return Boolean.hashCode(this.b) + ((u51 == null ? 0 : u51.hashCode()) * 31);
    }

    public final String toString() {
        return "PlanNeeded(plan=" + this.a + ", expired=" + this.b + ")";
    }
}
