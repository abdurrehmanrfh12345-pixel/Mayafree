package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class GE2 {
    public static final long k = AbstractC4084fU2.c("<s>");
    public static final /* synthetic */ int l = 0;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long[] e;
    public final byte[] f;
    public final long[] g;
    public final byte[] h;
    public final long[] i;
    public final byte[] j;

    public GE2(float f, float f2, float f3, float f4, long[] jArr, byte[] bArr, long[] jArr2, byte[] bArr2, long[] jArr3, byte[] bArr3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = jArr;
        this.f = bArr;
        this.g = jArr2;
        this.h = bArr2;
        this.i = jArr3;
        this.j = bArr3;
    }

    public static int a(long[] jArr, byte[] bArr, long j) {
        int binarySearch = Arrays.binarySearch(jArr, j);
        if (binarySearch < 0) {
            return -1;
        }
        return bArr[binarySearch] & 255;
    }

    public final double b(long j, long j2, long j3) {
        double d;
        if (a(this.i, this.j, ((((j * (-7046029254386353131L)) ^ j2) * (-752820567940820613L)) ^ j3) * (-4417276706812531889L)) >= 0) {
            return (-r7) / 32.0d;
        }
        int a = a(this.g, this.h, ((j2 * (-7046029254386353131L)) ^ j3) * (-4417276706812531889L));
        float f = this.c;
        if (a >= 0) {
            d = f;
        } else {
            a = a(this.e, this.f, j3);
            if (a < 0) {
                return this.d;
            }
            d = 2 * f;
        }
        return d - (a / 32.0d);
    }

    public final Double c(long j) {
        if (a(this.e, this.f, j) >= 0) {
            return Double.valueOf((-r3) / 32.0d);
        }
        return null;
    }
}
