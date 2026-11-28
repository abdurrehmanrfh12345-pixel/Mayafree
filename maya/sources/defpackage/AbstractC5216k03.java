package defpackage;

/* renamed from: k03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5216k03 {
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long a(float f, float f2, float f3, float f4, AbstractC5047jL abstractC5047jL) {
        int i;
        int i2;
        int i3;
        float b;
        float a;
        int i4;
        int i5;
        int i6;
        int i7;
        float b2;
        float a2;
        int i8;
        int i9;
        int i10;
        int i11 = 31;
        if (abstractC5047jL.c()) {
            float f5 = f4 < 0.0f ? 0.0f : f4;
            if (f5 > 1.0f) {
                f5 = 1.0f;
            }
            int i12 = ((int) ((f5 * 255.0f) + 0.5f)) << 24;
            float f6 = f < 0.0f ? 0.0f : f;
            if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            int i13 = i12 | (((int) ((f6 * 255.0f) + 0.5f)) << 16);
            float f7 = f2 < 0.0f ? 0.0f : f2;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i14 = i13 | (((int) ((f7 * 255.0f) + 0.5f)) << 8);
            long j = (i14 | ((int) ((((f3 >= 0.0f ? f3 : 0.0f) <= 1.0f ? r8 : 1.0f) * 255.0f) + 0.5f))) << 32;
            int i15 = ZK.i;
            return j;
        }
        int i16 = AbstractC4045fL.e;
        if (((int) (abstractC5047jL.b >> 32)) != 3) {
            throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
        }
        int i17 = abstractC5047jL.c;
        if (i17 == -1) {
            throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
        }
        float b3 = abstractC5047jL.b(0);
        float a3 = abstractC5047jL.a(0);
        if (f >= b3) {
            b3 = f;
        }
        if (b3 <= a3) {
            a3 = b3;
        }
        int floatToRawIntBits = Float.floatToRawIntBits(a3);
        int i18 = floatToRawIntBits >>> 31;
        int i19 = (floatToRawIntBits >>> 23) & 255;
        int i20 = floatToRawIntBits & 8388607;
        if (i19 == 255) {
            i2 = i20 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i19 - 112;
            if (i >= 31) {
                i = 49;
                i2 = 0;
            } else if (i <= 0) {
                if (i >= -10) {
                    int i21 = (i20 | 8388608) >> (1 - i);
                    if ((i21 & 4096) != 0) {
                        i21 += 8192;
                    }
                    i2 = i21 >> 13;
                } else {
                    i2 = 0;
                }
                i = 0;
            } else {
                int i22 = i20 >> 13;
                if ((floatToRawIntBits & 4096) != 0) {
                    i3 = (((i << 10) | i22) + 1) | (i18 << 15);
                    short s = (short) i3;
                    b = abstractC5047jL.b(1);
                    a = abstractC5047jL.a(1);
                    if (f2 >= b) {
                        b = f2;
                    }
                    if (b <= a) {
                        a = b;
                    }
                    int floatToRawIntBits2 = Float.floatToRawIntBits(a);
                    int i23 = floatToRawIntBits2 >>> 31;
                    i4 = (floatToRawIntBits2 >>> 23) & 255;
                    int i24 = floatToRawIntBits2 & 8388607;
                    if (i4 != 255) {
                        i6 = i24 != 0 ? 512 : 0;
                        i5 = 31;
                    } else {
                        i5 = i4 - 112;
                        if (i5 >= 31) {
                            i5 = 49;
                            i6 = 0;
                        } else if (i5 <= 0) {
                            if (i5 >= -10) {
                                int i25 = (i24 | 8388608) >> (1 - i5);
                                if ((i25 & 4096) != 0) {
                                    i25 += 8192;
                                }
                                i6 = i25 >> 13;
                            } else {
                                i6 = 0;
                            }
                            i5 = 0;
                        } else {
                            int i26 = i24 >> 13;
                            if ((floatToRawIntBits2 & 4096) != 0) {
                                i7 = (((i5 << 10) | i26) + 1) | (i23 << 15);
                                short s2 = (short) i7;
                                b2 = abstractC5047jL.b(2);
                                a2 = abstractC5047jL.a(2);
                                if (f3 >= b2) {
                                    b2 = f3;
                                }
                                if (b2 <= a2) {
                                    a2 = b2;
                                }
                                int floatToRawIntBits3 = Float.floatToRawIntBits(a2);
                                int i27 = floatToRawIntBits3 >>> 31;
                                i8 = (floatToRawIntBits3 >>> 23) & 255;
                                int i28 = 8388607 & floatToRawIntBits3;
                                if (i8 == 255) {
                                    if (i28 != 0) {
                                        i9 = 512;
                                        i10 = (i27 << 15) | (i11 << 10) | i9;
                                        short s3 = (short) i10;
                                        long j2 = ((((int) ((((f4 >= 0.0f ? f4 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((s3 & 65535) << 16) | (i17 & 63);
                                        int i29 = ZK.i;
                                        return j2;
                                    }
                                    i9 = 0;
                                    i10 = (i27 << 15) | (i11 << 10) | i9;
                                    short s32 = (short) i10;
                                    if (f4 >= 0.0f) {
                                    }
                                    long j22 = ((((int) ((((f4 >= 0.0f ? f4 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((s32 & 65535) << 16) | (i17 & 63);
                                    int i292 = ZK.i;
                                    return j22;
                                }
                                int i30 = i8 - 112;
                                if (i30 < 31) {
                                    if (i30 > 0) {
                                        i9 = i28 >> 13;
                                        if ((floatToRawIntBits3 & 4096) != 0) {
                                            i10 = (((i30 << 10) | i9) + 1) | (i27 << 15);
                                            short s322 = (short) i10;
                                            if (f4 >= 0.0f) {
                                            }
                                            long j222 = ((((int) ((((f4 >= 0.0f ? f4 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((s322 & 65535) << 16) | (i17 & 63);
                                            int i2922 = ZK.i;
                                            return j222;
                                        }
                                        i11 = i30;
                                    } else if (i30 >= -10) {
                                        int i31 = (i28 | 8388608) >> (1 - i30);
                                        if ((i31 & 4096) != 0) {
                                            i31 += 8192;
                                        }
                                        i9 = i31 >> 13;
                                        i11 = 0;
                                    } else {
                                        i11 = 0;
                                    }
                                    i10 = (i27 << 15) | (i11 << 10) | i9;
                                    short s3222 = (short) i10;
                                    if (f4 >= 0.0f) {
                                    }
                                    long j2222 = ((((int) ((((f4 >= 0.0f ? f4 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((s3222 & 65535) << 16) | (i17 & 63);
                                    int i29222 = ZK.i;
                                    return j2222;
                                }
                                i11 = 49;
                                i9 = 0;
                                i10 = (i27 << 15) | (i11 << 10) | i9;
                                short s32222 = (short) i10;
                                if (f4 >= 0.0f) {
                                }
                                long j22222 = ((((int) ((((f4 >= 0.0f ? f4 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((s32222 & 65535) << 16) | (i17 & 63);
                                int i292222 = ZK.i;
                                return j22222;
                            }
                            i6 = i26;
                        }
                    }
                    i7 = i6 | (i23 << 15) | (i5 << 10);
                    short s22 = (short) i7;
                    b2 = abstractC5047jL.b(2);
                    a2 = abstractC5047jL.a(2);
                    if (f3 >= b2) {
                    }
                    if (b2 <= a2) {
                    }
                    int floatToRawIntBits32 = Float.floatToRawIntBits(a2);
                    int i272 = floatToRawIntBits32 >>> 31;
                    i8 = (floatToRawIntBits32 >>> 23) & 255;
                    int i282 = 8388607 & floatToRawIntBits32;
                    if (i8 == 255) {
                    }
                } else {
                    i2 = i22;
                }
            }
        }
        i3 = i2 | (i18 << 15) | (i << 10);
        short s4 = (short) i3;
        b = abstractC5047jL.b(1);
        a = abstractC5047jL.a(1);
        if (f2 >= b) {
        }
        if (b <= a) {
        }
        int floatToRawIntBits22 = Float.floatToRawIntBits(a);
        int i232 = floatToRawIntBits22 >>> 31;
        i4 = (floatToRawIntBits22 >>> 23) & 255;
        int i242 = floatToRawIntBits22 & 8388607;
        if (i4 != 255) {
        }
        i7 = i6 | (i232 << 15) | (i5 << 10);
        short s222 = (short) i7;
        b2 = abstractC5047jL.b(2);
        a2 = abstractC5047jL.a(2);
        if (f3 >= b2) {
        }
        if (b2 <= a2) {
        }
        int floatToRawIntBits322 = Float.floatToRawIntBits(a2);
        int i2722 = floatToRawIntBits322 >>> 31;
        i8 = (floatToRawIntBits322 >>> 23) & 255;
        int i2822 = 8388607 & floatToRawIntBits322;
        if (i8 == 255) {
        }
    }

    public static final long b(int i) {
        long j = i << 32;
        int i2 = ZK.i;
        return j;
    }

    public static final long c(int i, int i2, int i3, int i4) {
        return b(((i & 255) << 16) | ((i4 & 255) << 24) | ((i2 & 255) << 8) | (i3 & 255));
    }

    public static final long d(long j) {
        long j2 = j << 32;
        int i = ZK.i;
        return j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long f(float f, float f2, float f3, float f4, AbstractC5047jL abstractC5047jL) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 31;
        if (abstractC5047jL.c()) {
            long j = ((((((int) ((f4 * 255.0f) + 0.5f)) << 24) | (((int) ((f * 255.0f) + 0.5f)) << 16)) | (((int) ((f2 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f3) + 0.5f))) << 32;
            int i11 = ZK.i;
            return j;
        }
        int floatToRawIntBits = Float.floatToRawIntBits(f);
        int i12 = floatToRawIntBits >>> 31;
        int i13 = (floatToRawIntBits >>> 23) & 255;
        int i14 = floatToRawIntBits & 8388607;
        int i15 = 0;
        if (i13 == 255) {
            i2 = i14 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i13 - 112;
            if (i >= 31) {
                i2 = 0;
                i = 49;
            } else if (i > 0) {
                int i16 = i14 >> 13;
                if ((floatToRawIntBits & 4096) != 0) {
                    i3 = (((i << 10) | i16) + 1) | (i12 << 15);
                    short s = (short) i3;
                    int floatToRawIntBits2 = Float.floatToRawIntBits(f2);
                    int i17 = floatToRawIntBits2 >>> 31;
                    i4 = (floatToRawIntBits2 >>> 23) & 255;
                    int i18 = floatToRawIntBits2 & 8388607;
                    if (i4 != 255) {
                        i6 = i18 != 0 ? 512 : 0;
                        i5 = 31;
                    } else {
                        i5 = i4 - 112;
                        if (i5 >= 31) {
                            i6 = 0;
                            i5 = 49;
                        } else if (i5 > 0) {
                            int i19 = i18 >> 13;
                            if ((floatToRawIntBits2 & 4096) != 0) {
                                i7 = (((i5 << 10) | i19) + 1) | (i17 << 15);
                                short s2 = (short) i7;
                                int floatToRawIntBits3 = Float.floatToRawIntBits(f3);
                                int i20 = floatToRawIntBits3 >>> 31;
                                i8 = (floatToRawIntBits3 >>> 23) & 255;
                                int i21 = 8388607 & floatToRawIntBits3;
                                if (i8 == 255) {
                                    i15 = i21 == 0 ? 0 : 512;
                                } else {
                                    int i22 = i8 - 112;
                                    if (i22 >= 31) {
                                        i10 = 49;
                                    } else if (i22 > 0) {
                                        i15 = i21 >> 13;
                                        if ((floatToRawIntBits3 & 4096) != 0) {
                                            i9 = (((i22 << 10) | i15) + 1) | (i20 << 15);
                                            long max = ((s2 & 65535) << 32) | ((s & 65535) << 48) | ((((short) i9) & 65535) << 16) | ((((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (abstractC5047jL.c & 63);
                                            int i23 = ZK.i;
                                            return max;
                                        }
                                        i10 = i22;
                                    } else if (i22 >= -10) {
                                        int i24 = (i21 | 8388608) >> (1 - i22);
                                        if ((i24 & 4096) != 0) {
                                            i24 += 8192;
                                        }
                                        i15 = i24 >> 13;
                                        i10 = 0;
                                    } else {
                                        i10 = 0;
                                    }
                                }
                                i9 = (i10 << 10) | (i20 << 15) | i15;
                                long max2 = ((s2 & 65535) << 32) | ((s & 65535) << 48) | ((((short) i9) & 65535) << 16) | ((((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (abstractC5047jL.c & 63);
                                int i232 = ZK.i;
                                return max2;
                            }
                            i6 = i19;
                        } else if (i5 >= -10) {
                            int i25 = (i18 | 8388608) >> (1 - i5);
                            if ((i25 & 4096) != 0) {
                                i25 += 8192;
                            }
                            i6 = i25 >> 13;
                            i5 = 0;
                        } else {
                            i6 = 0;
                            i5 = 0;
                        }
                    }
                    i7 = i6 | (i17 << 15) | (i5 << 10);
                    short s22 = (short) i7;
                    int floatToRawIntBits32 = Float.floatToRawIntBits(f3);
                    int i202 = floatToRawIntBits32 >>> 31;
                    i8 = (floatToRawIntBits32 >>> 23) & 255;
                    int i212 = 8388607 & floatToRawIntBits32;
                    if (i8 == 255) {
                    }
                    i9 = (i10 << 10) | (i202 << 15) | i15;
                    long max22 = ((s22 & 65535) << 32) | ((s & 65535) << 48) | ((((short) i9) & 65535) << 16) | ((((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (abstractC5047jL.c & 63);
                    int i2322 = ZK.i;
                    return max22;
                }
                i2 = i16;
            } else if (i >= -10) {
                int i26 = (i14 | 8388608) >> (1 - i);
                if ((i26 & 4096) != 0) {
                    i26 += 8192;
                }
                i2 = i26 >> 13;
                i = 0;
            } else {
                i2 = 0;
                i = 0;
            }
        }
        i3 = i2 | (i12 << 15) | (i << 10);
        short s3 = (short) i3;
        int floatToRawIntBits22 = Float.floatToRawIntBits(f2);
        int i172 = floatToRawIntBits22 >>> 31;
        i4 = (floatToRawIntBits22 >>> 23) & 255;
        int i182 = floatToRawIntBits22 & 8388607;
        if (i4 != 255) {
        }
        i7 = i6 | (i172 << 15) | (i5 << 10);
        short s222 = (short) i7;
        int floatToRawIntBits322 = Float.floatToRawIntBits(f3);
        int i2022 = floatToRawIntBits322 >>> 31;
        i8 = (floatToRawIntBits322 >>> 23) & 255;
        int i2122 = 8388607 & floatToRawIntBits322;
        if (i8 == 255) {
        }
        i9 = (i10 << 10) | (i2022 << 15) | i15;
        long max222 = ((s222 & 65535) << 32) | ((s3 & 65535) << 48) | ((((short) i9) & 65535) << 16) | ((((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (abstractC5047jL.c & 63);
        int i23222 = ZK.i;
        return max222;
    }

    public static final long g(long j, long j2) {
        float f;
        float f2;
        long a = ZK.a(j, ZK.f(j2));
        float d = ZK.d(j2);
        float d2 = ZK.d(a);
        float f3 = 1.0f - d2;
        float f4 = (d * f3) + d2;
        float h = ZK.h(a);
        float h2 = ZK.h(j2);
        float f5 = 0.0f;
        if (f4 == 0.0f) {
            f = 0.0f;
        } else {
            f = (((h2 * d) * f3) + (h * d2)) / f4;
        }
        float g = ZK.g(a);
        float g2 = ZK.g(j2);
        if (f4 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((g2 * d) * f3) + (g * d2)) / f4;
        }
        float e = ZK.e(a);
        float e2 = ZK.e(j2);
        if (f4 != 0.0f) {
            f5 = (((e2 * d) * f3) + (e * d2)) / f4;
        }
        return f(f, f2, f5, f4, ZK.f(j2));
    }

    public static final long h(float f, long j, long j2) {
        C2011Ti1 c2011Ti1 = C6048nL.t;
        long a = ZK.a(j, c2011Ti1);
        long a2 = ZK.a(j2, c2011Ti1);
        float d = ZK.d(a);
        float h = ZK.h(a);
        float g = ZK.g(a);
        float e = ZK.e(a);
        float d2 = ZK.d(a2);
        float h2 = ZK.h(a2);
        float g2 = ZK.g(a2);
        float e2 = ZK.e(a2);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        return ZK.a(f(G03.k(h, h2, f), G03.k(g, g2, f), G03.k(e, e2, f), G03.k(d, d2, f), c2011Ti1), ZK.f(j2));
    }

    public static final float i(long j) {
        AbstractC5047jL f = ZK.f(j);
        if (!AbstractC4045fL.a(f.b, AbstractC4045fL.a)) {
            throw new IllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) AbstractC4045fL.b(f.b)));
        }
        double h = ZK.h(j);
        C3295cL1 c3295cL1 = ((C4298gL1) f).p;
        double d = c3295cL1.d(h);
        float d2 = (float) ((c3295cL1.d(ZK.e(j)) * 0.0722d) + (c3295cL1.d(ZK.g(j)) * 0.7152d) + (d * 0.2126d));
        if (d2 < 0.0f) {
            d2 = 0.0f;
        }
        if (d2 > 1.0f) {
            return 1.0f;
        }
        return d2;
    }

    public static final int j(long j) {
        float[] fArr = C6048nL.a;
        return (int) (ZK.a(j, C6048nL.c) >>> 32);
    }
}
