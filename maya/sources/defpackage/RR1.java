package defpackage;

/* loaded from: classes.dex */
public final class RR1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public RR1(float f, float f2, float f3, float f4, float f5, float f6) {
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
        if (obj == null || !(obj instanceof RR1)) {
            return false;
        }
        RR1 rr1 = (RR1) obj;
        return LZ.a(this.a, rr1.a) && LZ.a(this.b, rr1.b) && LZ.a(this.c, rr1.c) && LZ.a(this.d, rr1.d) && LZ.a(this.f, rr1.f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }
}
