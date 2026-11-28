package defpackage;

/* renamed from: eH2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3781eH2 {
    public static long a = -7046029254386353131L;
    public static final long[][] b;
    public static final long c;
    public static final long[] d;
    public static final long[] e;

    static {
        long[][] jArr = new long[16];
        for (int i = 0; i < 16; i++) {
            long[] jArr2 = new long[64];
            for (int i2 = 0; i2 < 64; i2++) {
                jArr2[i2] = a();
            }
            jArr[i] = jArr2;
        }
        b = jArr;
        c = a();
        long[] jArr3 = new long[16];
        for (int i3 = 0; i3 < 16; i3++) {
            jArr3[i3] = a();
        }
        d = jArr3;
        long[] jArr4 = new long[8];
        for (int i4 = 0; i4 < 8; i4++) {
            jArr4[i4] = a();
        }
        e = jArr4;
    }

    public static long a() {
        long j = a - 7046029254386353131L;
        a = j;
        long j2 = (j ^ (j >>> 30)) * (-4658895280553007687L);
        long j3 = (j2 ^ (j2 >>> 27)) * (-7723592293110705685L);
        return j3 ^ (j3 >>> 31);
    }
}
