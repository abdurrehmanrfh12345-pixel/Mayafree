package defpackage;

/* loaded from: classes.dex */
public final class B42 {
    public final int a;
    public final int b;

    public B42(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B42)) {
            return false;
        }
        B42 b42 = (B42) obj;
        return this.a == b42.a && this.b == b42.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SnakesStats(played=");
        sb.append(this.a);
        sb.append(", won=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
