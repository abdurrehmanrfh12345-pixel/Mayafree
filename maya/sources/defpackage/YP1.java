package defpackage;

/* loaded from: classes.dex */
public final class YP1 {
    public final int a;
    public final C1937Sq b;
    public final int c;
    public final boolean d;
    public final boolean e;

    public YP1(int i, C1937Sq c1937Sq, int i2, boolean z, boolean z2) {
        this.a = i;
        this.b = c1937Sq;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YP1)) {
            return false;
        }
        YP1 yp1 = (YP1) obj;
        return this.a == yp1.a && TX2.b(this.b, yp1.b) && this.c == yp1.c && this.d == yp1.d && this.e == yp1.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC2628Zg2.h(AbstractC3637di0.i(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Target(order=");
        sb.append(this.a);
        sb.append(", box=");
        sb.append(this.b);
        sb.append(", axis=");
        int i = this.c;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "UNKNOWN" : "HORIZONTAL" : "VERTICAL");
        sb.append(", canForward=");
        sb.append(this.d);
        sb.append(", canBackward=");
        return YK1.c(sb, this.e, ")");
    }
}
