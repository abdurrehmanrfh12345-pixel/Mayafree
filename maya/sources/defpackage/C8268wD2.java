package defpackage;

/* renamed from: wD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8268wD2 extends LT2 {
    public final String a;
    public final int b;
    public final int c;

    public C8268wD2(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8268wD2)) {
            return false;
        }
        C8268wD2 c8268wD2 = (C8268wD2) obj;
        return TX2.b(this.a, c8268wD2.a) && this.b == c8268wD2.b && this.c == c8268wD2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Joined(why=");
        sb.append(this.a);
        sb.append(", frags=");
        sb.append(this.b);
        sb.append(", unsure=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
