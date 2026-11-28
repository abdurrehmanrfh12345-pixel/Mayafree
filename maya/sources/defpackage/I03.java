package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class I03 {
    public static final long a(int i, int i2, int i3, int i4) {
        boolean z = false;
        if (!(i2 >= i)) {
            DX2.b("maxWidth(" + i2 + ") must be >= than minWidth(" + i + ')');
            throw null;
        }
        if (!(i4 >= i3)) {
            DX2.b("maxHeight(" + i4 + ") must be >= than minHeight(" + i3 + ')');
            throw null;
        }
        if (i >= 0 && i3 >= 0) {
            z = true;
        }
        if (z) {
            return j(i, i2, i3, i4);
        }
        DX2.b("minWidth(" + i + ") and minHeight(" + i3 + ") must be >= 0");
        throw null;
    }

    public static /* synthetic */ long b(int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 8) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return a(0, i, 0, i2);
    }

    public static final float c(float[] fArr, int i, float[] fArr2, int i2) {
        int i3 = i * 4;
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3] * fArr2[i2]);
    }

    public static final int d(int i) {
        if (i < 8191) {
            return 262142;
        }
        if (i < 32767) {
            return 65534;
        }
        if (i < 65535) {
            return 32766;
        }
        if (i < 262143) {
            return 8190;
        }
        throw new IllegalArgumentException(AbstractC5894mj.i("Can't represent a size of ", i, " in Constraints"));
    }

    public static final int e(int i) {
        if (i < 8191) {
            return 13;
        }
        if (i < 32767) {
            return 15;
        }
        if (i < 65535) {
            return 16;
        }
        return i < 262143 ? 18 : 255;
    }

    public static final long f(long j, long j2) {
        return OX2.a(BU2.l((int) (j2 >> 32), JQ.k(j), JQ.i(j)), BU2.l((int) (j2 & 4294967295L), JQ.j(j), JQ.h(j)));
    }

    public static final long g(long j, long j2) {
        return a(BU2.l(JQ.k(j2), JQ.k(j), JQ.i(j)), BU2.l(JQ.i(j2), JQ.k(j), JQ.i(j)), BU2.l(JQ.j(j2), JQ.j(j), JQ.h(j)), BU2.l(JQ.h(j2), JQ.j(j), JQ.h(j)));
    }

    public static final int h(int i, long j) {
        return BU2.l(i, JQ.j(j), JQ.h(j));
    }

    public static final int i(int i, long j) {
        return BU2.l(i, JQ.k(j), JQ.i(j));
    }

    public static final long j(int i, int i2, int i3, int i4) {
        int i5 = i4 == Integer.MAX_VALUE ? i3 : i4;
        int e = e(i5);
        int i6 = i2 == Integer.MAX_VALUE ? i : i2;
        int e2 = e(i6);
        if (e + e2 > 31) {
            throw new IllegalArgumentException(AbstractC6454oy.e(i6, i5, "Can't represent a width of ", " and height of ", " in Constraints"));
        }
        int i7 = i2 + 1;
        int i8 = i7 & (~(i7 >> 31));
        int i9 = i4 + 1;
        int i10 = i9 & (~(i9 >> 31));
        int i11 = 0;
        if (e2 != 13) {
            if (e2 == 18) {
                i11 = 3;
            } else if (e2 == 15) {
                i11 = 1;
            } else if (e2 == 16) {
                i11 = 2;
            }
        }
        int i12 = (((i11 & 2) >> 1) * 3) + ((i11 & 1) << 1);
        return (i8 << 33) | i11 | (i << 2) | (i3 << (i12 + 15)) | (i10 << (i12 + 46));
    }

    public static final boolean k(long j, long j2) {
        int k = JQ.k(j);
        int i = JQ.i(j);
        int i2 = (int) (j2 >> 32);
        if (k <= i2 && i2 <= i) {
            int j3 = JQ.j(j);
            int h = JQ.h(j);
            int i3 = (int) (j2 & 4294967295L);
            if (j3 <= i3 && i3 <= h) {
                return true;
            }
        }
        return false;
    }

    public static String l(A82 a82, String str, float f, double d) {
        Locale locale = Locale.US;
        String format = String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(a82.a)}, 1));
        String str2 = a82.b ? "accept" : "reject";
        String Z = AbstractC1564Pa2.Z(str, "_maya");
        String format2 = String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        String format3 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        StringBuilder o = AbstractC8195vw.o("WAKE stage2 score=", format, " dec=", str2, " model=");
        AbstractC3637di0.o(o, Z, " peak=", format2, " ms=");
        o.append(format3);
        return o.toString();
    }

    public static final long m(long j, int i, int i2) {
        int k = JQ.k(j) + i;
        if (k < 0) {
            k = 0;
        }
        int i3 = JQ.i(j);
        if (i3 != Integer.MAX_VALUE && (i3 = i3 + i) < 0) {
            i3 = 0;
        }
        int j2 = JQ.j(j) + i2;
        if (j2 < 0) {
            j2 = 0;
        }
        int h = JQ.h(j);
        if (h != Integer.MAX_VALUE) {
            int i4 = h + i2;
            h = i4 >= 0 ? i4 : 0;
        }
        return a(k, i3, j2, h);
    }

    public static /* synthetic */ long n(int i, int i2, int i3, long j) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return m(j, i, i2);
    }

    public static float o(float[] fArr) {
        if (fArr.length != 4) {
            return Float.NaN;
        }
        float f = fArr[0];
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            return Float.NaN;
        }
        return BU2.k(1.0f - f, 0.0f, 1.0f);
    }
}
