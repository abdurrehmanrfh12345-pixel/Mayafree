package defpackage;

/* renamed from: pk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6650pk1 {
    public final int a;
    public final int b;
    public final int c;
    public final String d;

    public C6650pk1(int i, int i2, int i3, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6650pk1)) {
            return false;
        }
        C6650pk1 c6650pk1 = (C6650pk1) obj;
        return this.a == c6650pk1.a && this.b == c6650pk1.b && this.c == c6650pk1.c && TX2.b(this.d, c6650pk1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Premade(made=");
        sb.append(this.a);
        sb.append(", alreadyCached=");
        sb.append(this.b);
        sb.append(", left=");
        sb.append(this.c);
        sb.append(", why=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
