package defpackage;

/* renamed from: Eb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0423Eb0 implements InterfaceC0215Cb0 {
    public final float a;
    public final C8248w82 b;

    /* JADX WARN: Type inference failed for: r7v1, types: [w82, java.lang.Object] */
    public C0423Eb0(float f, float f2, float f3) {
        this.a = f3;
        ?? obj = new Object();
        obj.a = 1.0f;
        double sqrt = Math.sqrt(50.0d);
        obj.b = sqrt;
        obj.g = 1.0f;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        obj.g = f;
        obj.c = false;
        if (((float) (sqrt * sqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        obj.b = Math.sqrt(f2);
        obj.c = false;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC0215Cb0
    public final long b(float f, float f2, float f3) {
        double d;
        UL ul;
        UL ul2;
        UL ul3;
        boolean z;
        boolean z2;
        double d2;
        double d3;
        long j;
        double d4;
        double d5;
        double d6;
        long j2;
        C8248w82 c8248w82 = this.b;
        double d7 = c8248w82.b;
        float f4 = (float) (d7 * d7);
        float f5 = c8248w82.g;
        float f6 = this.a;
        float f7 = (f - f2) / f6;
        float f8 = f3 / f6;
        if (f5 == 0.0f) {
            j2 = 9223372036854L;
        } else {
            double d8 = f4;
            double d9 = f5;
            double d10 = f8;
            double d11 = f7;
            double d12 = 1.0f;
            double sqrt = d9 * 2.0d * Math.sqrt(d8);
            double d13 = (sqrt * sqrt) - (d8 * 4.0d);
            double d14 = -sqrt;
            if (d13 < 0.0d) {
                d = d12;
                ul = new UL(0.0d, Math.sqrt(Math.abs(d13)));
            } else {
                d = d12;
                ul = new UL(Math.sqrt(d13), 0.0d);
            }
            ul.a = (ul.a + d14) * 0.5d;
            ul.b *= 0.5d;
            if (d13 < 0.0d) {
                ul2 = ul;
                ul3 = new UL(0.0d, Math.sqrt(Math.abs(d13)));
            } else {
                ul2 = ul;
                ul3 = new UL(Math.sqrt(d13), 0.0d);
            }
            double d15 = -1;
            double d16 = ul3.a * d15;
            double d17 = ul3.b * d15;
            ul3.a = (d16 + d14) * 0.5d;
            ul3.b = d17 * 0.5d;
            if (d11 == 0.0d && d10 == 0.0d) {
                j = 0;
            } else {
                if (d11 < 0.0d) {
                    d10 = -d10;
                }
                double abs = Math.abs(d11);
                int i = 0;
                if (d9 > 1.0d) {
                    double d18 = ul2.a;
                    double d19 = ul3.a;
                    double d20 = (d18 * abs) - d10;
                    double d21 = d18 - d19;
                    double d22 = d20 / d21;
                    double d23 = abs - d22;
                    d3 = Math.log(Math.abs(d / d23)) / d18;
                    double log = Math.log(Math.abs(d / d22)) / d19;
                    if (!((Double.isInfinite(d3) || Double.isNaN(d3)) ? false : true)) {
                        d3 = log;
                    } else if (!(!((Double.isInfinite(log) || Double.isNaN(log)) ? false : true))) {
                        d3 = Math.max(d3, log);
                    }
                    double d24 = d23 * d18;
                    double log2 = Math.log(d24 / ((-d22) * d19)) / (d19 - d18);
                    if (Double.isNaN(log2) || log2 <= 0.0d) {
                        d4 = -d;
                    } else {
                        if (log2 > 0.0d) {
                            if ((-((Math.exp(log2 * d19) * d22) + (Math.exp(d18 * log2) * d23))) < d) {
                                if (d22 <= 0.0d || d23 >= 0.0d) {
                                    d5 = d3;
                                    d6 = d;
                                } else {
                                    d6 = d;
                                    d5 = 0.0d;
                                }
                                d4 = -d6;
                                d3 = d5;
                            }
                        }
                        d4 = d;
                        d3 = Math.log((-((d22 * d19) * d19)) / (d24 * d18)) / d21;
                    }
                    double d25 = d22 * d19;
                    if (Math.abs((Math.exp(d19 * d3) * d25) + (Math.exp(d18 * d3) * d24)) >= 1.0E-4d) {
                        double d26 = Double.MAX_VALUE;
                        for (double d27 = 0.001d; d26 > d27 && i < 100; d27 = 0.001d) {
                            i++;
                            double d28 = d18 * d3;
                            double d29 = d19 * d3;
                            double exp = d3 - ((((Math.exp(d29) * d22) + (Math.exp(d28) * d23)) + d4) / ((Math.exp(d29) * d25) + (Math.exp(d28) * d24)));
                            d26 = Math.abs(d3 - exp);
                            d3 = exp;
                        }
                    }
                } else {
                    UL ul4 = ul2;
                    double d30 = d;
                    if (d9 < 1.0d) {
                        double d31 = ul4.a;
                        double d32 = (d10 - (d31 * abs)) / ul4.b;
                        d3 = Math.log(d30 / Math.sqrt((d32 * d32) + (abs * abs))) / d31;
                    } else {
                        double d33 = ul4.a;
                        double d34 = d33 * abs;
                        double d35 = d10 - d34;
                        double log3 = Math.log(Math.abs(d30 / abs)) / d33;
                        double log4 = Math.log(Math.abs(d30 / d35));
                        double d36 = log4;
                        for (int i2 = 0; i2 < 6; i2++) {
                            d36 = log4 - Math.log(Math.abs(d36 / d33));
                        }
                        double d37 = d36 / d33;
                        if (Double.isInfinite(log3) || Double.isNaN(log3)) {
                            z = false;
                            z2 = true;
                        } else {
                            z2 = true;
                            z = true;
                        }
                        if (!z) {
                            log3 = d37;
                        } else if (!(!((Double.isInfinite(d37) || Double.isNaN(d37)) ? false : z2))) {
                            log3 = Math.max(log3, d37);
                        }
                        double d38 = (-(d34 + d35)) / (d33 * d35);
                        double d39 = d33 * d38;
                        double d40 = log3;
                        double exp2 = (Math.exp(d39) * d35 * d38) + (Math.exp(d39) * abs);
                        if (Double.isNaN(d38) || d38 <= 0.0d) {
                            d30 = -d30;
                            d2 = d40;
                        } else if (d38 <= 0.0d || (-exp2) >= d30) {
                            d2 = (-(2.0d / d33)) - (abs / d35);
                        } else {
                            d2 = (d35 >= 0.0d || abs <= 0.0d) ? d40 : 0.0d;
                            d30 = -d30;
                        }
                        double d41 = Double.MAX_VALUE;
                        for (double d42 = 0.001d; d41 > d42 && i < 100; d42 = 0.001d) {
                            i++;
                            double d43 = d33 * d2;
                            double exp3 = d2 - (((Math.exp(d43) * ((d35 * d2) + abs)) + d30) / (Math.exp(d43) * (((d43 + 1) * d35) + d34)));
                            d41 = Math.abs(d2 - exp3);
                            d2 = exp3;
                        }
                        d3 = d2;
                    }
                }
                j = (long) (d3 * 1000.0d);
            }
            j2 = j;
        }
        return j2 * 1000000;
    }

    @Override // defpackage.InterfaceC0215Cb0
    public final float c(float f, float f2, float f3, long j) {
        C8248w82 c8248w82 = this.b;
        c8248w82.a = f2;
        return Float.intBitsToFloat((int) (c8248w82.a(f, f3, j / 1000000) >> 32));
    }

    @Override // defpackage.InterfaceC0215Cb0
    public final float d(float f, float f2, float f3, long j) {
        C8248w82 c8248w82 = this.b;
        c8248w82.a = f2;
        return Float.intBitsToFloat((int) (c8248w82.a(f, f3, j / 1000000) & 4294967295L));
    }

    @Override // defpackage.InterfaceC0215Cb0
    public final float e(float f, float f2, float f3) {
        return 0.0f;
    }
}
