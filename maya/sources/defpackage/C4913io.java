package defpackage;

import java.util.Arrays;

/* renamed from: io, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4913io {
    public int A;
    public final C5163jo a;
    public String b;
    public long c;
    public final long[] d;
    public final int[] e;
    public final float[] f;
    public final boolean[] g;
    public int h;
    public int i;
    public long j;
    public long k;
    public int l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public int s;
    public int t;
    public int u;
    public long v;
    public int w;
    public long x;
    public long y;
    public long z;

    public /* synthetic */ C4913io() {
        this(new C5163jo(4, 150, 7, 0.4f, 3, 40, 300, 280, 20, 200, 3, 0.5f, false, 30, 280, 100, 60, 40, 220, 6.0f, 0.5f, 1200L, 50L, 400, 1, 2, 600, 300, 30000, 2000, 50, 10));
    }

    public final void a(long j, String str) {
        this.A = 3;
        this.x = j;
        long j2 = this.m;
        if (j2 != -2305843009213693952L && j2 > this.j) {
            this.j = j2;
        }
        this.l = 0;
        this.i = 0;
        this.b = AbstractC5894mj.s("commit ", str);
    }

    public final int b(long j) {
        long j2 = this.m;
        long j3 = this.q;
        C5163jo c5163jo = this.a;
        long j4 = (c5163jo.F + j3) - this.c;
        if (j2 != -2305843009213693952L && j2 - j3 <= c5163jo.p && j3 >= this.p && j4 >= c5163jo.o) {
            a(j, AT0.e(j4, "max_verify speech_ms="));
            return 3;
        }
        if (j2 == -2305843009213693952L) {
            j2 = this.p;
        }
        f(j2, j, "max_verify speech_ms=" + j4 + " clean_ms=" + this.r);
        return 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(C3159bo c3159bo, float f, long j) {
        boolean z;
        int C;
        int i;
        int[] iArr;
        boolean[] zArr;
        long[] jArr;
        int i2;
        C4913io c4913io;
        int i3;
        C5163jo c5163jo;
        int i4;
        C4913io c4913io2 = this;
        long j2 = c3159bo.a / 1000000;
        c4913io2.m = j2;
        long j3 = c4913io2.y;
        if (j3 != -2305843009213693952L && j > j3) {
            long j4 = j - j3;
            if (j4 <= 400) {
                long j5 = c4913io2.z;
                if (j4 < j5) {
                    j4 = j5 - ((j5 - j4) / 16);
                }
                c4913io2.z = j4;
            }
        }
        if (j3 == -2305843009213693952L || j > j3) {
            c4913io2.y = j;
        }
        e(f, c3159bo.b, j2, c3159bo.e);
        int i5 = c4913io2.A;
        C5163jo c5163jo2 = c4913io2.a;
        boolean z2 = c3159bo.d;
        if (i5 == 3) {
            if (j - c4913io2.x < c5163jo2.C) {
                if (!z2) {
                    return 1;
                }
                long j6 = c4913io2.j;
                boolean z3 = j6 != -2305843009213693952L && j2 - j6 >= ((long) c5163jo2.B);
                c4913io2.j = j2;
                if (!z3) {
                    return 1;
                }
                g();
                z = z2;
                e(f, c3159bo.b, j2, c3159bo.e);
                c4913io2.j = j2;
                C = AbstractC8195vw.C(c4913io2.A);
                if (C == 0) {
                    if (C != 1) {
                        if (C == 2) {
                            return 1;
                        }
                        throw new RuntimeException();
                    }
                    if (z) {
                        c4913io2.j = j2;
                    }
                    if (j2 < c4913io2.p) {
                        if (j2 >= c4913io2.v + c5163jo2.j) {
                            int i6 = z ? 0 : c4913io2.w + 1;
                            c4913io2.w = i6;
                            if (i6 >= 2) {
                                c4913io2.p = j2;
                                c5163jo = c5163jo2;
                                c4913io2.o = Math.min(c4913io2.o, (j2 - c5163jo.i) - c5163jo.F);
                            }
                        }
                        c5163jo = c5163jo2;
                    } else {
                        c5163jo = c5163jo2;
                    }
                    long j7 = c4913io2.p;
                    boolean z4 = j2 >= j7;
                    int i7 = c3159bo.b;
                    if (z4 ? !(f >= 0.0f ? f < c5163jo.l || (c5163jo.m && i7 < c5163jo.k) : i7 < c5163jo.k) : !(c3159bo.e || i7 < c5163jo.e)) {
                        if (j2 > c4913io2.q) {
                            c4913io2.q = j2;
                        }
                        c4913io2.s++;
                        if (z4) {
                            c4913io2.r += c5163jo.F;
                        } else {
                            c4913io2.t += i7;
                            c4913io2.u++;
                        }
                    }
                    long j8 = c4913io2.q;
                    int i8 = c5163jo.F;
                    C5163jo c5163jo3 = c5163jo;
                    long j9 = (i8 + j8) - c4913io2.c;
                    int i9 = c4913io2.r;
                    int i10 = c5163jo3.n;
                    int i11 = c5163jo3.o;
                    if (i9 < i10 || j9 < i11) {
                        if (j - c4913io2.n >= (c5163jo3.v - c5163jo3.w) - c4913io2.z) {
                            i4 = c4913io2.b(j);
                        } else if (j2 < j7 + c5163jo3.q || j2 - j8 < c5163jo3.p) {
                            i4 = 1;
                        } else {
                            float max = (c4913io2.s * i8) / ((float) Math.max(j9, i8));
                            if (j9 >= i11 && max >= c5163jo3.u) {
                                long min = Math.min(c4913io2.o, c4913io2.v + c5163jo3.s);
                                long j10 = c4913io2.q;
                                if (j10 <= min - c5163jo3.r) {
                                    StringBuilder f2 = AbstractC8232w42.f(j9, "B speech_ms=", " ended_ms_before_her=");
                                    f2.append(min - j10);
                                    c4913io2.a(j, f2.toString());
                                } else {
                                    int i12 = c4913io2.u;
                                    float f3 = i12 > 0 ? c4913io2.t / i12 : 0.0f;
                                    if (f3 >= c5163jo3.t) {
                                        c4913io2.a(j, "C speech_ms=" + j9 + " mean_bands=" + String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f3)}, 1)));
                                    }
                                }
                            }
                            f(j2, j, "over speech_ms=" + j9 + " clean_ms=" + c4913io2.r);
                            i4 = 4;
                        }
                        return i4;
                    }
                    c4913io2.a(j, "A clean_ms=" + i9 + " speech_ms=" + j9);
                    i4 = 3;
                    return i4;
                }
                if (z) {
                    c4913io2.j = j2;
                }
                long j11 = c4913io2.j;
                if (j11 != -2305843009213693952L && j2 - j11 <= c5163jo2.A) {
                    long j12 = c4913io2.k;
                    if (j12 == -2305843009213693952L || j2 >= j12) {
                        int min2 = Math.min(c4913io2.l * c5163jo2.y, c5163jo2.z) + c5163jo2.a;
                        int i13 = c4913io2.i;
                        int i14 = 0;
                        int i15 = 0;
                        boolean z5 = false;
                        float f4 = -1.0f;
                        while (true) {
                            iArr = c4913io2.e;
                            zArr = c4913io2.g;
                            jArr = c4913io2.d;
                            if (i14 >= i13) {
                                break;
                            }
                            int i16 = (((c4913io2.h - 1) - i14) + 128) % 64;
                            int i17 = i13;
                            if (jArr[i16] <= j2 - c5163jo2.b) {
                                break;
                            }
                            if (!zArr[i16] && iArr[i16] >= min2) {
                                i15++;
                            }
                            float f5 = c4913io2.f[i16];
                            if (f5 >= 0.0f) {
                                if (f5 > f4) {
                                    f4 = f5;
                                }
                                z5 = true;
                            }
                            i14++;
                            i13 = i17;
                        }
                        if (i15 >= c5163jo2.c && (!z5 || f4 >= c5163jo2.d)) {
                            int i18 = c4913io2.i;
                            float f6 = f4;
                            int i19 = 0;
                            int i20 = 0;
                            long j13 = -2305843009213693952L;
                            int i21 = 0;
                            long j14 = -2305843009213693952L;
                            while (true) {
                                if (i19 >= i18) {
                                    i2 = i15;
                                    break;
                                }
                                int i22 = i18;
                                int i23 = (((c4913io2.h - 1) - i19) + 128) % 64;
                                long j15 = jArr[i23];
                                long[] jArr2 = jArr;
                                i2 = i15;
                                if (j15 < j2 - c5163jo2.g) {
                                    break;
                                }
                                boolean z6 = zArr[i23];
                                int i24 = c5163jo2.f;
                                if (!z6 && (i3 = iArr[i23]) >= c5163jo2.e) {
                                    if (j13 != -2305843009213693952L && j13 - j15 > i24 + c5163jo2.F) {
                                        break;
                                    }
                                    if (j14 == -2305843009213693952L) {
                                        j14 = j15;
                                    }
                                    i20++;
                                    i21 += i3;
                                    j13 = j15;
                                    i19++;
                                    c4913io2 = this;
                                    i18 = i22;
                                    jArr = jArr2;
                                    i15 = i2;
                                } else {
                                    if ((j13 == -2305843009213693952L ? j2 : j13) - j15 > i24) {
                                        break;
                                    }
                                    i19++;
                                    c4913io2 = this;
                                    i18 = i22;
                                    jArr = jArr2;
                                    i15 = i2;
                                }
                            }
                            if (j13 == -2305843009213693952L) {
                                c4913io = this;
                                j13 = j2;
                            } else {
                                c4913io = this;
                            }
                            c4913io.c = j13;
                            c4913io.q = j14 == -2305843009213693952L ? j2 : j14;
                            c4913io.s = Math.max(i20, 1);
                            c4913io.t = i21;
                            c4913io.u = i20;
                            long j16 = j;
                            c4913io.n = j16;
                            long j17 = j16 - j2;
                            if (-50 > j17 || j17 > c5163jo2.D) {
                                j16 = c5163jo2.E + j2;
                            }
                            c4913io.v = j16;
                            long j18 = j16 + c5163jo2.h;
                            c4913io.o = j18;
                            c4913io.p = j18 + c5163jo2.i;
                            c4913io.r = 0;
                            c4913io.w = 0;
                            i = 2;
                            c4913io.A = 2;
                            float f7 = z5 ? f6 : -1.0f;
                            long j19 = j2 - c4913io.c;
                            StringBuilder p = AbstractC5894mj.p(i2, min2, "pause votes=", " need=", " prob=");
                            p.append(f7);
                            p.append(" onset_ms_ago=");
                            p.append(j19);
                            c4913io.b = p.toString();
                        }
                    }
                    return 1;
                }
                i = 1;
                return i;
            }
            g();
        }
        z = z2;
        C = AbstractC8195vw.C(c4913io2.A);
        if (C == 0) {
        }
    }

    public final void d() {
        g();
        this.j = -2305843009213693952L;
        this.m = -2305843009213693952L;
        this.c = -2305843009213693952L;
        this.b = "";
        this.n = 0L;
        this.o = 0L;
        this.p = 0L;
        this.q = -2305843009213693952L;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0L;
        this.w = 0;
        this.x = 0L;
    }

    public final void e(float f, int i, long j, boolean z) {
        int i2 = this.h;
        this.d[i2] = j;
        this.e[i2] = i;
        this.f[i2] = f;
        this.g[i2] = z;
        this.h = (i2 + 1) % 64;
        int i3 = this.i;
        if (i3 < 64) {
            this.i = i3 + 1;
        }
    }

    public final void f(long j, long j2, String str) {
        this.A = 1;
        this.l++;
        long j3 = j2 - j;
        C5163jo c5163jo = this.a;
        if (-50 > j3 || j3 > c5163jo.D) {
            j2 = c5163jo.E + j;
        }
        this.k = j2 + c5163jo.h + c5163jo.x;
        this.i = 0;
        this.b = AbstractC5894mj.s("resume ", str);
    }

    public final void g() {
        this.A = 1;
        this.l = 0;
        this.k = -2305843009213693952L;
        this.i = 0;
    }

    public C4913io(C5163jo c5163jo) {
        this.a = c5163jo;
        this.A = 1;
        this.b = "";
        this.c = -2305843009213693952L;
        this.d = new long[64];
        this.e = new int[64];
        this.f = new float[64];
        this.g = new boolean[64];
        this.j = -2305843009213693952L;
        this.k = -2305843009213693952L;
        this.m = -2305843009213693952L;
        this.q = -2305843009213693952L;
        this.y = -2305843009213693952L;
    }
}
