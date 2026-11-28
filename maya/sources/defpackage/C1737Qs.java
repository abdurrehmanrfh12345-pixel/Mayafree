package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* renamed from: Qs, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1737Qs implements Closeable {
    public C1945Ss N;
    public boolean O;
    public FR1 P;
    public byte[] R;
    public long Q = -1;
    public int S = -1;
    public int T = -1;

    public final void c(long j) {
        C1945Ss c1945Ss = this.N;
        if (c1945Ss == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (!this.O) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
        }
        long j2 = c1945Ss.O;
        if (j <= j2) {
            if (j < 0) {
                throw new IllegalArgumentException(AT0.e(j, "newSize < 0: ").toString());
            }
            long j3 = j2 - j;
            while (true) {
                if (j3 <= 0) {
                    break;
                }
                FR1 fr1 = c1945Ss.N.g;
                int i = fr1.c;
                long j4 = i - fr1.b;
                if (j4 > j3) {
                    fr1.c = i - ((int) j3);
                    break;
                } else {
                    c1945Ss.N = fr1.a();
                    IR1.a(fr1);
                    j3 -= j4;
                }
            }
            this.P = null;
            this.Q = j;
            this.R = null;
            this.S = -1;
            this.T = -1;
        } else if (j > j2) {
            long j5 = j - j2;
            int i2 = 1;
            boolean z = true;
            for (long j6 = 0; j5 > j6; j6 = 0) {
                FR1 V = c1945Ss.V(i2);
                int min = (int) Math.min(j5, 8192 - V.c);
                int i3 = V.c + min;
                V.c = i3;
                j5 -= min;
                if (z) {
                    this.P = V;
                    this.Q = j2;
                    this.R = V.a;
                    this.S = i3 - min;
                    this.T = i3;
                    z = false;
                }
                i2 = 1;
            }
        }
        c1945Ss.O = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.N == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        this.N = null;
        this.P = null;
        this.Q = -1L;
        this.R = null;
        this.S = -1;
        this.T = -1;
    }

    public final int d(long j) {
        C1945Ss c1945Ss = this.N;
        if (c1945Ss == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (j >= -1) {
            long j2 = c1945Ss.O;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.P = null;
                    this.Q = j;
                    this.R = null;
                    this.S = -1;
                    this.T = -1;
                    return -1;
                }
                FR1 fr1 = c1945Ss.N;
                FR1 fr12 = this.P;
                long j3 = 0;
                if (fr12 != null) {
                    long j4 = this.Q - (this.S - fr12.b);
                    if (j4 > j) {
                        j2 = j4;
                        fr12 = fr1;
                        fr1 = fr12;
                    } else {
                        j3 = j4;
                    }
                } else {
                    fr12 = fr1;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        long j5 = (fr12.c - fr12.b) + j3;
                        if (j < j5) {
                            break;
                        }
                        fr12 = fr12.f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        fr1 = fr1.g;
                        j2 -= fr1.c - fr1.b;
                    }
                    fr12 = fr1;
                    j3 = j2;
                }
                if (this.O && fr12.d) {
                    byte[] bArr = fr12.a;
                    FR1 fr13 = new FR1(Arrays.copyOf(bArr, bArr.length), fr12.b, fr12.c, false, true);
                    if (c1945Ss.N == fr12) {
                        c1945Ss.N = fr13;
                    }
                    fr12.b(fr13);
                    fr13.g.a();
                    fr12 = fr13;
                }
                this.P = fr12;
                this.Q = j;
                this.R = fr12.a;
                int i = fr12.b + ((int) (j - j3));
                this.S = i;
                int i2 = fr12.c;
                this.T = i2;
                return i2 - i;
            }
        }
        StringBuilder f = AbstractC8232w42.f(j, "offset=", " > size=");
        f.append(c1945Ss.O);
        throw new ArrayIndexOutOfBoundsException(f.toString());
    }
}
