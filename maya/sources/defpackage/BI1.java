package defpackage;

/* loaded from: classes.dex */
public final class BI1 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public BI1(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BI1)) {
            return false;
        }
        BI1 bi1 = (BI1) obj;
        return this.a == bi1.a && this.b == bi1.b && this.c == bi1.c && this.d == bi1.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Quota(dayUsed=");
        sb.append(this.a);
        sb.append(", dayLimit=");
        sb.append(this.b);
        sb.append(", weekUsed=");
        sb.append(this.c);
        sb.append(", weekLimit=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
