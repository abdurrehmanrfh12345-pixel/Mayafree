package defpackage;

/* loaded from: classes.dex */
public final class KD1 {
    public static final KD1 k = new KD1(-60.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final float j;

    public KD1(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i, float f9) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = i;
        this.j = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KD1)) {
            return false;
        }
        KD1 kd1 = (KD1) obj;
        return Float.compare(this.a, kd1.a) == 0 && Float.compare(this.b, kd1.b) == 0 && Float.compare(this.c, kd1.c) == 0 && Float.compare(this.d, kd1.d) == 0 && Float.compare(this.e, kd1.e) == 0 && Float.compare(this.f, kd1.f) == 0 && Float.compare(this.g, kd1.g) == 0 && Float.compare(this.h, kd1.h) == 0 && this.i == kd1.i && Float.compare(this.j, kd1.j) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.j) + IB0.d(this.i, AbstractC3830eU.g(this.h, AbstractC3830eU.g(this.g, AbstractC3830eU.g(this.f, AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ProsodyFeatures(rmsDb=" + this.a + ", snrDb=" + this.b + ", spectralTilt=" + this.c + ", f0MeanHz=" + this.d + ", f0RangeHz=" + this.e + ", f0StdHz=" + this.f + ", f0EndSlope=" + this.g + ", syllableRate=" + this.h + ", durationMs=" + this.i + ", voicedFraction=" + this.j + ")";
    }
}
