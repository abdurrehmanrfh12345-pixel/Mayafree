package defpackage;

/* renamed from: Iz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0936Iz1 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public C0936Iz1(int i, int i2, int i3, int i4, String str) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0936Iz1)) {
            return false;
        }
        C0936Iz1 c0936Iz1 = (C0936Iz1) obj;
        return TX2.b(this.a, c0936Iz1.a) && this.b == c0936Iz1.b && this.c == c0936Iz1.c && this.d == c0936Iz1.d && this.e == c0936Iz1.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + IB0.d(this.d, IB0.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Button(label=");
        sb.append(this.a);
        sb.append(", left=");
        sb.append(this.b);
        sb.append(", top=");
        sb.append(this.c);
        sb.append(", right=");
        sb.append(this.d);
        sb.append(", bottom=");
        return AbstractC5894mj.m(sb, this.e, ")");
    }
}
