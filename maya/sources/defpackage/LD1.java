package defpackage;

/* loaded from: classes.dex */
public final class LD1 {
    public static final LD1 g = new LD1(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public LD1(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LD1)) {
            return false;
        }
        LD1 ld1 = (LD1) obj;
        return Float.compare(this.a, ld1.a) == 0 && Float.compare(this.b, ld1.b) == 0 && Float.compare(this.c, ld1.c) == 0 && Float.compare(this.d, ld1.d) == 0 && Float.compare(this.e, ld1.e) == 0 && Float.compare(this.f, ld1.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "ProsodyZ(rmsDb=" + this.a + ", snrDb=" + this.b + ", spectralTilt=" + this.c + ", f0MeanHz=" + this.d + ", f0RangeHz=" + this.e + ", syllableRate=" + this.f + ")";
    }
}
