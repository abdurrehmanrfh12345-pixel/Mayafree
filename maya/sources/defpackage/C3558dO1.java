package defpackage;

/* renamed from: dO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3558dO1 {
    public final long a;
    public final long b;
    public final double c;

    public C3558dO1(double d, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3558dO1)) {
            return false;
        }
        C3558dO1 c3558dO1 = (C3558dO1) obj;
        return this.a == c3558dO1.a && this.b == c3558dO1.b && Double.compare(this.c, c3558dO1.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + YK1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "LoopInfo(firstUs=" + this.a + ", loopUs=" + this.b + ", frameUs=" + this.c + ")";
    }
}
