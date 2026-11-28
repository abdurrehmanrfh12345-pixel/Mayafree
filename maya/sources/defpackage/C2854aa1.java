package defpackage;

/* renamed from: aa1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2854aa1 {
    public final int a;
    public final int b;
    public final int c;
    public final long d;

    public C2854aa1(int i, int i2, int i3, long j) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2854aa1)) {
            return false;
        }
        C2854aa1 c2854aa1 = (C2854aa1) obj;
        return this.a == c2854aa1.a && this.b == c2854aa1.b && this.c == c2854aa1.c && this.d == c2854aa1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(move=");
        sb.append(this.a);
        sb.append(", score=");
        sb.append(this.b);
        sb.append(", depth=");
        sb.append(this.c);
        sb.append(", nodes=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
