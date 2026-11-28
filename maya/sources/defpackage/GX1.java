package defpackage;

/* loaded from: classes.dex */
public final class GX1 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public GX1(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final int a() {
        return (this.b + this.d) / 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GX1)) {
            return false;
        }
        GX1 gx1 = (GX1) obj;
        return this.a == gx1.a && this.b == gx1.b && this.c == gx1.c && this.d == gx1.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Box(left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
