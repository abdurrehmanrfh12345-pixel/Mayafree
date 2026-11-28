package defpackage;

/* renamed from: Xv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2480Xv2 {
    public final int a;
    public final float b;
    public final int c;
    public final float d;
    public final float e;

    public C2480Xv2(float f, float f2, float f3, int i, int i2) {
        this.a = i;
        this.b = f;
        this.c = i2;
        this.d = f2;
        this.e = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2480Xv2)) {
            return false;
        }
        C2480Xv2 c2480Xv2 = (C2480Xv2) obj;
        return this.a == c2480Xv2.a && Float.compare(this.b, c2480Xv2.b) == 0 && this.c == c2480Xv2.c && Float.compare(this.d, c2480Xv2.d) == 0 && Float.compare(this.e, c2480Xv2.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + AbstractC3830eU.g(this.d, IB0.d(this.c, AbstractC3830eU.g(this.b, AbstractC8195vw.C(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Result(verdict=" + AbstractC2628Zg2.x(this.a) + ", medianF0=" + this.b + ", voicedFrames=" + this.c + ", voicedSeconds=" + this.d + ", highFraction=" + this.e + ")";
    }
}
