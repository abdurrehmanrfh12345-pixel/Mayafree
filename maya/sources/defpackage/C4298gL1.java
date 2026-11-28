package defpackage;

import java.util.Arrays;

/* renamed from: gL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4298gL1 extends AbstractC5047jL {
    public static final C3229c5 r = new C3229c5(8);
    public final C5519lD2 d;
    public final float e;
    public final float f;
    public final C0165Bo2 g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final CZ k;
    public final C4047fL1 l;
    public final C3295cL1 m;
    public final CZ n;
    public final C4047fL1 o;
    public final C3295cL1 p;
    public final boolean q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0226, code lost:
    
        if (defpackage.NX2.c(r3[4] - r3[0], r3[5] - r3[1], r9[4], r9[5]) >= 0.0f) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4298gL1(String str, float[] fArr, C5519lD2 c5519lD2, float[] fArr2, CZ cz, CZ cz2, float f, float f2, C0165Bo2 c0165Bo2, int i) {
        super(AbstractC4045fL.a, i, str);
        int i2;
        boolean z;
        int i3 = 0;
        int i4 = 1;
        this.d = c5519lD2;
        this.e = f;
        this.f = f2;
        this.g = c0165Bo2;
        this.k = cz;
        this.l = new C4047fL1(this, i4);
        this.m = new C3295cL1(this, i3);
        this.n = cz2;
        this.o = new C4047fL1(this, i3);
        this.p = new C3295cL1(this, i4);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f < f2) {
            float[] fArr3 = new float[6];
            if (fArr.length == 9) {
                float f3 = fArr[0];
                float f4 = fArr[1];
                float f5 = f3 + f4 + fArr[2];
                fArr3[0] = f3 / f5;
                fArr3[1] = f4 / f5;
                float f6 = fArr[3];
                float f7 = fArr[4];
                float f8 = f6 + f7 + fArr[5];
                fArr3[2] = f6 / f8;
                fArr3[3] = f7 / f8;
                float f9 = fArr[6];
                float f10 = fArr[7];
                float f11 = f9 + f10 + fArr[8];
                fArr3[4] = f9 / f11;
                fArr3[5] = f10 / f11;
            } else {
                System.arraycopy(fArr, 0, fArr3, 0, 6);
            }
            this.h = fArr3;
            if (fArr2 == null) {
                float f12 = fArr3[0];
                float f13 = fArr3[1];
                float f14 = fArr3[2];
                float f15 = fArr3[3];
                float f16 = fArr3[4];
                float f17 = fArr3[5];
                float f18 = 1;
                float f19 = (f18 - f12) / f13;
                float f20 = (f18 - f14) / f15;
                float f21 = (f18 - f16) / f17;
                float f22 = c5519lD2.a;
                float f23 = c5519lD2.b;
                float f24 = (f18 - f22) / f23;
                float f25 = f12 / f13;
                float f26 = (f14 / f15) - f25;
                float f27 = (f22 / f23) - f25;
                float f28 = f20 - f19;
                float f29 = (f16 / f17) - f25;
                float f30 = (((f24 - f19) * f26) - (f27 * f28)) / (((f21 - f19) * f26) - (f28 * f29));
                float f31 = (f27 - (f29 * f30)) / f26;
                float f32 = (1.0f - f31) - f30;
                float f33 = f32 / f13;
                float f34 = f31 / f15;
                float f35 = f30 / f17;
                this.i = new float[]{f33 * f12, f32, ((1.0f - f12) - f13) * f33, f34 * f14, f31, ((1.0f - f14) - f15) * f34, f35 * f16, f30, ((1.0f - f16) - f17) * f35};
            } else if (fArr2.length == 9) {
                this.i = fArr2;
            } else {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.j = AbstractC5717m03.e(this.i);
            float b = NX2.b(fArr3);
            float[] fArr4 = C6048nL.a;
            if (b / NX2.b(C6048nL.b) > 0.9f) {
                float[] fArr5 = C6048nL.a;
                float f36 = fArr3[0];
                float f37 = fArr5[0];
                float f38 = fArr3[1];
                float f39 = fArr5[1];
                float f40 = fArr3[2] - fArr5[2];
                float f41 = fArr3[3] - fArr5[3];
                float f42 = fArr3[4];
                float f43 = fArr5[4];
                float f44 = fArr3[5];
                float f45 = fArr5[5];
                float[] fArr6 = {f36 - f37, f38 - f39, f40, f41, f42 - f43, f44 - f45};
                if (NX2.c(fArr6[0], fArr6[1], f37 - f43, f39 - f45) >= 0.0f) {
                    if (NX2.c(fArr5[0] - fArr5[2], fArr5[1] - fArr5[3], fArr6[0], fArr6[1]) >= 0.0f && NX2.c(fArr6[2], fArr6[3], fArr5[2] - fArr5[0], fArr5[3] - fArr5[1]) >= 0.0f && NX2.c(fArr5[2] - fArr5[4], fArr5[3] - fArr5[5], fArr6[2], fArr6[3]) >= 0.0f && NX2.c(fArr6[4], fArr6[5], fArr5[4] - fArr5[2], fArr5[5] - fArr5[3]) >= 0.0f) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                    }
                    int i5 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                    if (i != 0) {
                        z = 1;
                    } else {
                        float[] fArr7 = C6048nL.a;
                        if (fArr3 != fArr7) {
                            for (int i6 = i2; i6 < 6; i6++) {
                                if (Float.compare(fArr3[i6], fArr7[i6]) != 0 && Math.abs(fArr3[i6] - fArr7[i6]) > 0.001f) {
                                    break;
                                }
                            }
                        }
                        if (AbstractC5717m03.c(c5519lD2, UJ2.d) && f == 0.0f && f2 == 1.0f) {
                            float[] fArr8 = C6048nL.a;
                            C4298gL1 c4298gL1 = C6048nL.c;
                            for (double d = 0.0d; d <= 1.0d; d += 0.00392156862745098d) {
                                if (Math.abs(cz.d(d) - c4298gL1.k.d(d)) <= 0.001d && Math.abs(cz2.d(d) - c4298gL1.n.d(d)) <= 0.001d) {
                                }
                            }
                            z = 1;
                        }
                        z = i2;
                    }
                    this.q = z;
                    return;
                }
            }
            i2 = 0;
            int i52 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0) {
            }
            this.q = z;
            return;
        }
        throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
    }

    @Override // defpackage.AbstractC5047jL
    public final float a(int i) {
        return this.f;
    }

    @Override // defpackage.AbstractC5047jL
    public final float b(int i) {
        return this.e;
    }

    @Override // defpackage.AbstractC5047jL
    public final boolean c() {
        return this.q;
    }

    @Override // defpackage.AbstractC5047jL
    public final long d(float f, float f2, float f3) {
        double d = f;
        C3295cL1 c3295cL1 = this.p;
        float d2 = (float) c3295cL1.d(d);
        float d3 = (float) c3295cL1.d(f2);
        float d4 = (float) c3295cL1.d(f3);
        float[] fArr = this.i;
        float f4 = (fArr[6] * d4) + (fArr[3] * d3) + (fArr[0] * d2);
        float f5 = (fArr[7] * d4) + (fArr[4] * d3) + (fArr[1] * d2);
        return (Float.floatToRawIntBits(f5) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
    }

    @Override // defpackage.AbstractC5047jL
    public final float e(float f, float f2, float f3) {
        double d = f;
        C3295cL1 c3295cL1 = this.p;
        float d2 = (float) c3295cL1.d(d);
        float d3 = (float) c3295cL1.d(f2);
        float d4 = (float) c3295cL1.d(f3);
        float[] fArr = this.i;
        return (fArr[8] * d4) + (fArr[5] * d3) + (fArr[2] * d2);
    }

    @Override // defpackage.AbstractC5047jL
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4298gL1.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C4298gL1 c4298gL1 = (C4298gL1) obj;
        if (Float.compare(c4298gL1.e, this.e) != 0 || Float.compare(c4298gL1.f, this.f) != 0 || !TX2.b(this.d, c4298gL1.d) || !Arrays.equals(this.h, c4298gL1.h)) {
            return false;
        }
        C0165Bo2 c0165Bo2 = c4298gL1.g;
        C0165Bo2 c0165Bo22 = this.g;
        if (c0165Bo22 != null) {
            return TX2.b(c0165Bo22, c0165Bo2);
        }
        if (c0165Bo2 == null) {
            return true;
        }
        if (TX2.b(this.k, c4298gL1.k)) {
            return TX2.b(this.n, c4298gL1.n);
        }
        return false;
    }

    @Override // defpackage.AbstractC5047jL
    public final long f(float f, float f2, float f3, float f4, AbstractC5047jL abstractC5047jL) {
        float[] fArr = this.j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        C3295cL1 c3295cL1 = this.m;
        return AbstractC5216k03.a((float) c3295cL1.d(f5), (float) c3295cL1.d(f6), (float) c3295cL1.d(f7), f4, abstractC5047jL);
    }

    @Override // defpackage.AbstractC5047jL
    public final int hashCode() {
        int hashCode = (Arrays.hashCode(this.h) + ((this.d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.e;
        int floatToIntBits = (hashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int floatToIntBits2 = (floatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        C0165Bo2 c0165Bo2 = this.g;
        int hashCode2 = floatToIntBits2 + (c0165Bo2 != null ? c0165Bo2.hashCode() : 0);
        if (c0165Bo2 == null) {
            return this.n.hashCode() + ((this.k.hashCode() + (hashCode2 * 31)) * 31);
        }
        return hashCode2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4298gL1(String str, float[] fArr, C5519lD2 c5519lD2, final C0165Bo2 c0165Bo2, int i) {
        this(str, fArr, c5519lD2, null, r6, r0, 0.0f, 1.0f, c0165Bo2, i);
        CZ cz;
        CZ cz2;
        double d = c0165Bo2.f;
        double d2 = c0165Bo2.g;
        if (d == 0.0d && d2 == 0.0d) {
            final int i2 = 0;
            cz = new CZ() { // from class: eL1
                @Override // defpackage.CZ
                public final double d(double d3) {
                    switch (i2) {
                        case 0:
                            C0165Bo2 c0165Bo22 = c0165Bo2;
                            double d4 = c0165Bo22.b;
                            double d5 = c0165Bo22.e;
                            double d6 = c0165Bo22.d;
                            return d3 >= d5 * d6 ? (Math.pow(d3, 1.0d / c0165Bo22.a) - c0165Bo22.c) / d4 : d3 / d6;
                        case 1:
                            C0165Bo2 c0165Bo23 = c0165Bo2;
                            double d7 = c0165Bo23.b;
                            double d8 = c0165Bo23.e;
                            double d9 = c0165Bo23.d;
                            return d3 >= d8 * d9 ? (Math.pow(d3 - c0165Bo23.f, 1.0d / c0165Bo23.a) - c0165Bo23.c) / d7 : (d3 - c0165Bo23.g) / d9;
                        case 2:
                            C0165Bo2 c0165Bo24 = c0165Bo2;
                            return d3 >= c0165Bo24.e ? Math.pow((c0165Bo24.b * d3) + c0165Bo24.c, c0165Bo24.a) : d3 * c0165Bo24.d;
                        default:
                            C0165Bo2 c0165Bo25 = c0165Bo2;
                            double d10 = c0165Bo25.b;
                            if (d3 >= c0165Bo25.e) {
                                return Math.pow((d10 * d3) + c0165Bo25.c, c0165Bo25.a) + c0165Bo25.f;
                            }
                            return c0165Bo25.g + (c0165Bo25.d * d3);
                    }
                }
            };
        } else {
            final int i3 = 1;
            cz = new CZ() { // from class: eL1
                @Override // defpackage.CZ
                public final double d(double d3) {
                    switch (i3) {
                        case 0:
                            C0165Bo2 c0165Bo22 = c0165Bo2;
                            double d4 = c0165Bo22.b;
                            double d5 = c0165Bo22.e;
                            double d6 = c0165Bo22.d;
                            return d3 >= d5 * d6 ? (Math.pow(d3, 1.0d / c0165Bo22.a) - c0165Bo22.c) / d4 : d3 / d6;
                        case 1:
                            C0165Bo2 c0165Bo23 = c0165Bo2;
                            double d7 = c0165Bo23.b;
                            double d8 = c0165Bo23.e;
                            double d9 = c0165Bo23.d;
                            return d3 >= d8 * d9 ? (Math.pow(d3 - c0165Bo23.f, 1.0d / c0165Bo23.a) - c0165Bo23.c) / d7 : (d3 - c0165Bo23.g) / d9;
                        case 2:
                            C0165Bo2 c0165Bo24 = c0165Bo2;
                            return d3 >= c0165Bo24.e ? Math.pow((c0165Bo24.b * d3) + c0165Bo24.c, c0165Bo24.a) : d3 * c0165Bo24.d;
                        default:
                            C0165Bo2 c0165Bo25 = c0165Bo2;
                            double d10 = c0165Bo25.b;
                            if (d3 >= c0165Bo25.e) {
                                return Math.pow((d10 * d3) + c0165Bo25.c, c0165Bo25.a) + c0165Bo25.f;
                            }
                            return c0165Bo25.g + (c0165Bo25.d * d3);
                    }
                }
            };
        }
        CZ cz3 = cz;
        if (d == 0.0d && d2 == 0.0d) {
            final int i4 = 2;
            cz2 = new CZ() { // from class: eL1
                @Override // defpackage.CZ
                public final double d(double d3) {
                    switch (i4) {
                        case 0:
                            C0165Bo2 c0165Bo22 = c0165Bo2;
                            double d4 = c0165Bo22.b;
                            double d5 = c0165Bo22.e;
                            double d6 = c0165Bo22.d;
                            return d3 >= d5 * d6 ? (Math.pow(d3, 1.0d / c0165Bo22.a) - c0165Bo22.c) / d4 : d3 / d6;
                        case 1:
                            C0165Bo2 c0165Bo23 = c0165Bo2;
                            double d7 = c0165Bo23.b;
                            double d8 = c0165Bo23.e;
                            double d9 = c0165Bo23.d;
                            return d3 >= d8 * d9 ? (Math.pow(d3 - c0165Bo23.f, 1.0d / c0165Bo23.a) - c0165Bo23.c) / d7 : (d3 - c0165Bo23.g) / d9;
                        case 2:
                            C0165Bo2 c0165Bo24 = c0165Bo2;
                            return d3 >= c0165Bo24.e ? Math.pow((c0165Bo24.b * d3) + c0165Bo24.c, c0165Bo24.a) : d3 * c0165Bo24.d;
                        default:
                            C0165Bo2 c0165Bo25 = c0165Bo2;
                            double d10 = c0165Bo25.b;
                            if (d3 >= c0165Bo25.e) {
                                return Math.pow((d10 * d3) + c0165Bo25.c, c0165Bo25.a) + c0165Bo25.f;
                            }
                            return c0165Bo25.g + (c0165Bo25.d * d3);
                    }
                }
            };
        } else {
            final int i5 = 3;
            cz2 = new CZ() { // from class: eL1
                @Override // defpackage.CZ
                public final double d(double d3) {
                    switch (i5) {
                        case 0:
                            C0165Bo2 c0165Bo22 = c0165Bo2;
                            double d4 = c0165Bo22.b;
                            double d5 = c0165Bo22.e;
                            double d6 = c0165Bo22.d;
                            return d3 >= d5 * d6 ? (Math.pow(d3, 1.0d / c0165Bo22.a) - c0165Bo22.c) / d4 : d3 / d6;
                        case 1:
                            C0165Bo2 c0165Bo23 = c0165Bo2;
                            double d7 = c0165Bo23.b;
                            double d8 = c0165Bo23.e;
                            double d9 = c0165Bo23.d;
                            return d3 >= d8 * d9 ? (Math.pow(d3 - c0165Bo23.f, 1.0d / c0165Bo23.a) - c0165Bo23.c) / d7 : (d3 - c0165Bo23.g) / d9;
                        case 2:
                            C0165Bo2 c0165Bo24 = c0165Bo2;
                            return d3 >= c0165Bo24.e ? Math.pow((c0165Bo24.b * d3) + c0165Bo24.c, c0165Bo24.a) : d3 * c0165Bo24.d;
                        default:
                            C0165Bo2 c0165Bo25 = c0165Bo2;
                            double d10 = c0165Bo25.b;
                            if (d3 >= c0165Bo25.e) {
                                return Math.pow((d10 * d3) + c0165Bo25.c, c0165Bo25.a) + c0165Bo25.f;
                            }
                            return c0165Bo25.g + (c0165Bo25.d * d3);
                    }
                }
            };
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4298gL1(String str, float[] fArr, C5519lD2 c5519lD2, final double d, float f, float f2, int i) {
        this(str, fArr, c5519lD2, null, r11, r3, f, f2, new C0165Bo2(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
        CZ cz;
        CZ cz2 = r;
        if (d == 1.0d) {
            cz = cz2;
        } else {
            final int i2 = 0;
            cz = new CZ() { // from class: dL1
                @Override // defpackage.CZ
                public final double d(double d2) {
                    switch (i2) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        if (d != 1.0d) {
            final int i3 = 1;
            cz2 = new CZ() { // from class: dL1
                @Override // defpackage.CZ
                public final double d(double d2) {
                    switch (i3) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
    }
}
