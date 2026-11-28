package defpackage;

/* loaded from: classes.dex */
public final class VU1 {
    public final int a;
    public final int b;
    public final int c;
    public final String d;
    public final int e;

    public VU1(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VU1)) {
            return false;
        }
        VU1 vu1 = (VU1) obj;
        return this.a == vu1.a && this.b == vu1.b && this.c == vu1.c && TX2.b(this.d, vu1.d) && this.e == vu1.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC2628Zg2.i(IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Quad(android=");
        sb.append(this.a);
        sb.append(", monthly=");
        sb.append(this.b);
        sb.append(", quarterly=");
        sb.append(this.c);
        sb.append(", buyUrl=");
        sb.append(this.d);
        sb.append(", lifetime=");
        return AbstractC5894mj.m(sb, this.e, ")");
    }
}
