package defpackage;

/* renamed from: Ec1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0428Ec1 {
    public final long a;
    public final int b;
    public final int c;

    public C0428Ec1(long j, int i, int i2) {
        this.a = j;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0428Ec1)) {
            return false;
        }
        C0428Ec1 c0428Ec1 = (C0428Ec1) obj;
        return this.a == c0428Ec1.a && this.b == c0428Ec1.b && this.c == c0428Ec1.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveAnim(key=");
        sb.append(this.a);
        sb.append(", move=");
        sb.append(this.b);
        sb.append(", captured=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
