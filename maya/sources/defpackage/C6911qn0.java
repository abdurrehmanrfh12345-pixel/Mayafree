package defpackage;

/* renamed from: qn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6911qn0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public C6911qn0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6911qn0)) {
            return false;
        }
        C6911qn0 c6911qn0 = (C6911qn0) obj;
        return this.a == c6911qn0.a && this.b == c6911qn0.b && this.c == c6911qn0.c && this.d == c6911qn0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DateSpan(dayEnd=");
        sb.append(this.a);
        sb.append(", monthStart=");
        sb.append(this.b);
        sb.append(", monthEnd=");
        sb.append(this.c);
        sb.append(", yearEnd=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
