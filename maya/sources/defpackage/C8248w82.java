package defpackage;

/* renamed from: w82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8248w82 {
    public float a;
    public double b;
    public boolean c;
    public double d;
    public double e;
    public double f;
    public float g;

    public final long a(float f, float f2, long j) {
        double cos;
        double d;
        if (!this.c) {
            if (this.a == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f3 = this.g;
            double d2 = f3;
            double d3 = d2 * d2;
            if (f3 > 1.0f) {
                double d4 = this.b;
                double d5 = d3 - 1;
                this.d = (Math.sqrt(d5) * d4) + ((-f3) * d4);
                double d6 = -this.g;
                double d7 = this.b;
                this.e = (d6 * d7) - (Math.sqrt(d5) * d7);
            } else if (f3 >= 0.0f && f3 < 1.0f) {
                this.f = Math.sqrt(1 - d3) * this.b;
            }
            this.c = true;
        }
        float f4 = f - this.a;
        double d8 = j / 1000.0d;
        float f5 = this.g;
        if (f5 > 1.0f) {
            double d9 = f4;
            double d10 = this.e;
            double d11 = f2;
            double d12 = this.d;
            double d13 = d9 - (((d10 * d9) - d11) / (d10 - d12));
            double d14 = ((d9 * d10) - d11) / (d10 - d12);
            d = (Math.exp(this.d * d8) * d14) + (Math.exp(d10 * d8) * d13);
            double d15 = this.e;
            double exp = Math.exp(d15 * d8) * d13 * d15;
            double d16 = this.d;
            cos = (Math.exp(d16 * d8) * d14 * d16) + exp;
        } else if (f5 == 1.0f) {
            double d17 = this.b;
            double d18 = f4;
            double d19 = (d17 * d18) + f2;
            double d20 = (d19 * d8) + d18;
            d = Math.exp((-d17) * d8) * d20;
            double exp2 = Math.exp((-this.b) * d8) * d20;
            double d21 = this.b;
            cos = (Math.exp((-d21) * d8) * d19) + (exp2 * (-d21));
        } else {
            double d22 = 1 / this.f;
            double d23 = this.b;
            double d24 = f4;
            double d25 = ((f5 * d23 * d24) + f2) * d22;
            double exp3 = Math.exp((-f5) * d23 * d8) * ((Math.sin(this.f * d8) * d25) + (Math.cos(this.f * d8) * d24));
            double d26 = this.b;
            double d27 = (-d26) * exp3 * this.g;
            double exp4 = Math.exp((-r7) * d26 * d8);
            double d28 = this.f;
            double sin = Math.sin(d28 * d8) * (-d28) * d24;
            double d29 = this.f;
            cos = (((Math.cos(d29 * d8) * d25 * d29) + sin) * exp4) + d27;
            d = exp3;
        }
        return (Float.floatToRawIntBits((float) cos) & 4294967295L) | (Float.floatToRawIntBits((float) (d + this.a)) << 32);
    }
}
