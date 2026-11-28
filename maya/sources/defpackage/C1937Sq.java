package defpackage;

/* renamed from: Sq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1937Sq {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public C1937Sq(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final C1937Sq a(C1937Sq c1937Sq) {
        return new C1937Sq(Math.max(this.a, c1937Sq.a), Math.max(this.b, c1937Sq.b), Math.min(this.c, c1937Sq.c), Math.min(this.d, c1937Sq.d));
    }

    public final boolean b(int i, int i2) {
        return i <= this.c && this.a <= i && i2 <= this.d && this.b <= i2;
    }

    public final long c() {
        return g() * f();
    }

    public final int d() {
        return (this.a + this.c) / 2;
    }

    public final int e() {
        return (this.b + this.d) / 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1937Sq)) {
            return false;
        }
        C1937Sq c1937Sq = (C1937Sq) obj;
        return this.a == c1937Sq.a && this.b == c1937Sq.b && this.c == c1937Sq.c && this.d == c1937Sq.d;
    }

    public final int f() {
        int i = this.d - this.b;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final int g() {
        int i = this.c - this.a;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final boolean h(C1937Sq c1937Sq) {
        return this.a < c1937Sq.c && this.c > c1937Sq.a && this.b < c1937Sq.d && this.d > c1937Sq.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final boolean i() {
        return g() <= 0 || f() <= 0;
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
