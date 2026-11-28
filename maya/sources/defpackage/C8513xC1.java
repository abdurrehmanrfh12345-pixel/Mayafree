package defpackage;

/* renamed from: xC1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8513xC1 {
    public final int a = 32;
    public final long b = 32000000;
    public final long[] c = new long[32];
    public final float[] d = new float[32];
    public int e;
    public int f;

    public final float a(long j) {
        int i = this.e;
        int i2 = -1;
        long j2 = Long.MIN_VALUE;
        for (int i3 = 0; i3 < i; i3++) {
            long j3 = this.c[i3];
            if (j3 <= j && j3 > j2) {
                i2 = i3;
                j2 = j3;
            }
        }
        if (i2 < 0 || j - j2 > 2 * this.b) {
            return -1.0f;
        }
        return this.d[i2];
    }
}
