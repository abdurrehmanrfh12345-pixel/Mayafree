package defpackage;

/* loaded from: classes.dex */
public final class ZK {
    public static final long b = AbstractC5216k03.d(4278190080L);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;
    public static final /* synthetic */ int i = 0;
    public final long a;

    static {
        AbstractC5216k03.d(4282664004L);
        c = AbstractC5216k03.d(4287137928L);
        AbstractC5216k03.d(4291611852L);
        d = AbstractC5216k03.d(4294967295L);
        e = AbstractC5216k03.d(4294901760L);
        AbstractC5216k03.d(4278255360L);
        f = AbstractC5216k03.d(4278190335L);
        AbstractC5216k03.d(4294967040L);
        AbstractC5216k03.d(4278255615L);
        AbstractC5216k03.d(4294902015L);
        g = AbstractC5216k03.b(0);
        h = AbstractC5216k03.a(0.0f, 0.0f, 0.0f, 0.0f, C6048nL.s);
    }

    public /* synthetic */ ZK(long j) {
        this.a = j;
    }

    public static final long a(long j, AbstractC5047jL abstractC5047jL) {
        FP fp;
        AbstractC5047jL f2 = f(j);
        int i2 = f2.c;
        int i3 = abstractC5047jL.c;
        if ((i2 | i3) < 0) {
            fp = AbstractC5717m03.d(f2, abstractC5047jL, 0);
        } else {
            C6622pd1 c6622pd1 = IP.a;
            int i4 = i2 | (i3 << 6);
            Object f3 = c6622pd1.f(i4);
            if (f3 == null) {
                f3 = AbstractC5717m03.d(f2, abstractC5047jL, 0);
                c6622pd1.i(i4, f3);
            }
            fp = (FP) f3;
        }
        return fp.a(j);
    }

    public static long b(float f2, long j) {
        return AbstractC5216k03.a(h(j), g(j), e(j), f2, f(j));
    }

    public static final boolean c(long j, long j2) {
        return j == j2;
    }

    public static final float d(long j) {
        float f2;
        float f3;
        if ((63 & j) == 0) {
            f2 = (float) RQ2.f((j >>> 56) & 255);
            f3 = 255.0f;
        } else {
            f2 = (float) RQ2.f((j >>> 6) & 1023);
            f3 = 1023.0f;
        }
        return f2 / f3;
    }

    public static final float e(long j) {
        int i2;
        int i3;
        int i4;
        if ((63 & j) == 0) {
            return ((float) RQ2.f((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i5 = 32768 & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - AbstractC0111Bb0.a;
                return i5 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final AbstractC5047jL f(long j) {
        float[] fArr = C6048nL.a;
        return C6048nL.u[(int) (j & 63)];
    }

    public static final float g(long j) {
        int i2;
        int i3;
        int i4;
        if ((63 & j) == 0) {
            return ((float) RQ2.f((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i5 = 32768 & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - AbstractC0111Bb0.a;
                return i5 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final float h(long j) {
        int i2;
        int i3;
        int i4;
        if ((63 & j) == 0) {
            return ((float) RQ2.f((j >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 48) & 65535);
        int i5 = 32768 & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - AbstractC0111Bb0.a;
                return i5 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static String i(long j) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(h(j));
        sb.append(", ");
        sb.append(g(j));
        sb.append(", ");
        sb.append(e(j));
        sb.append(", ");
        sb.append(d(j));
        sb.append(", ");
        return AT0.j(sb, f(j).a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ZK) {
            return this.a == ((ZK) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return i(this.a);
    }
}
