package defpackage;

/* renamed from: Gp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0689Gp2 {
    public final float a;
    public final long b;
    public final long c;
    public final long d;
    public final float e;

    public /* synthetic */ C0689Gp2() {
        this(0.5f, 400L, 1500L, 3000L, 0.5f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0689Gp2)) {
            return false;
        }
        C0689Gp2 c0689Gp2 = (C0689Gp2) obj;
        return Float.compare(this.a, c0689Gp2.a) == 0 && this.b == c0689Gp2.b && this.c == c0689Gp2.c && this.d == c0689Gp2.d && Float.compare(this.e, c0689Gp2.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Config(threshold=" + this.a + ", minDelayMs=" + this.b + ", incompleteDelayMs=" + this.c + ", maxDelayMs=" + this.d + ", lowThreshold=" + this.e + ")";
    }

    public C0689Gp2(float f, long j, long j2, long j3, float f2) {
        this.a = f;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = f2;
    }
}
