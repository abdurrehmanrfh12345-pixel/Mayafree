package defpackage;

/* loaded from: classes.dex */
public final class VO1 {
    public byte[] c;
    public long d;
    public int f;
    public int g;
    public int h;
    public long i;
    public long j;
    public final long a = 1000;
    public final long b = 16000;
    public long e = -2305843009213693952L;

    public final synchronized byte[] a(byte[] bArr, long j, long j2) {
        try {
            if (this.c != null) {
                this.g++;
            }
            this.c = bArr;
            this.d = j;
        } catch (Throwable th) {
            throw th;
        }
        return b(j, j2);
    }

    public final byte[] b(long j, long j2) {
        byte[] bArr = this.c;
        if (bArr == null || j - this.e < this.a) {
            return null;
        }
        if (j2 > this.b) {
            this.h++;
            return null;
        }
        this.c = null;
        this.e = j;
        this.f++;
        this.i += bArr.length;
        this.j = Math.max(this.j, j - this.d);
        return bArr;
    }
}
