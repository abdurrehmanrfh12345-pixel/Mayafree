package defpackage;

/* renamed from: nR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6074nR1 {
    public final int a;
    public final int b;
    public final String c;

    public C6074nR1(int i, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6074nR1)) {
            return false;
        }
        C6074nR1 c6074nR1 = (C6074nR1) obj;
        return this.a == c6074nR1.a && this.b == c6074nR1.b && TX2.b(this.c, c6074nR1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + IB0.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Edit(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", replacement=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
