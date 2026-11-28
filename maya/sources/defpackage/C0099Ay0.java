package defpackage;

/* renamed from: Ay0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0099Ay0 {
    public static final C0099Ay0 e = new C0099Ay0(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public C0099Ay0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final long a() {
        int i = this.c;
        int i2 = this.a;
        return MX2.a(((i - i2) / 2) + i2, (b() / 2) + this.b);
    }

    public final int b() {
        return this.d - this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0099Ay0)) {
            return false;
        }
        C0099Ay0 c0099Ay0 = (C0099Ay0) obj;
        return this.a == c0099Ay0.a && this.b == c0099Ay0.b && this.c == c0099Ay0.c && this.d == c0099Ay0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return AbstractC5894mj.l(sb, this.d, ')');
    }
}
