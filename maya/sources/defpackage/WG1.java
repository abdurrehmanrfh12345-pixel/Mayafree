package defpackage;

/* loaded from: classes.dex */
public final class WG1 {
    public int h;
    public int i;
    public final long a = 200;
    public final long b = 500;
    public final float c = 0.5f;
    public final float d = 0.25f;
    public long e = Long.MIN_VALUE;
    public final long[] f = new long[64];
    public final boolean[] g = new boolean[64];
    public long j = -2305843009213693952L;

    public final int a(long j, boolean z, boolean z2, boolean z3) {
        int i;
        int i2 = 0;
        if (!z2) {
            this.j = -2305843009213693952L;
            this.i = 0;
            return 1;
        }
        if (this.j == -2305843009213693952L) {
            this.j = j;
        }
        int i3 = this.h;
        long[] jArr = this.f;
        jArr[i3] = j;
        boolean[] zArr = this.g;
        zArr[i3] = z;
        this.h = (i3 + 1) % 64;
        int i4 = this.i;
        if (i4 < 64) {
            this.i = i4 + 1;
        }
        int i5 = this.i;
        long j2 = this.a;
        if (1 <= i5) {
            int i6 = 1;
            i = 0;
            while (true) {
                int i7 = ((this.h - i6) + 64) % 64;
                if (jArr[i7] <= j - j2) {
                    break;
                }
                i2++;
                if (zArr[i7]) {
                    i++;
                }
                if (i6 == i5) {
                    break;
                }
                i6++;
            }
        } else {
            i = 0;
        }
        float f = i2 == 0 ? 0.0f : i / i2;
        if (f >= this.c && j >= this.e) {
            return 1;
        }
        long j3 = j - this.j;
        return (j3 < this.b || j3 < j2 || !z3 || f >= this.d) ? 2 : 3;
    }
}
