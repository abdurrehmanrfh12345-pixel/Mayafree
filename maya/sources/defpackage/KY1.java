package defpackage;

/* loaded from: classes.dex */
public final class KY1 {
    public final int a;
    public final int b;
    public final int c;

    public KY1(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean a() {
        int i;
        int i2;
        int i3 = this.a;
        return i3 >= 0 && i3 < 1001 && (i = this.b) >= 0 && i < 36000 && (i2 = this.c) >= 0 && i2 < 1001;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KY1)) {
            return false;
        }
        KY1 ky1 = (KY1) obj;
        return this.a == ky1.a && this.b == ky1.b && this.c == ky1.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shot(x=");
        sb.append(this.a);
        sb.append(", angle=");
        sb.append(this.b);
        sb.append(", power=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
