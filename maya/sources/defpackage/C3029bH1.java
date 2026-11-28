package defpackage;

/* renamed from: bH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3029bH1 {
    public long A;
    public long B;
    public final int a;
    public final int b;
    public final float c;
    public final C2778aH1 d;
    public final Object e;
    public volatile boolean f;
    public final int[] g;
    public final long[] h;
    public final long[] i;
    public int j;
    public final int[] k;
    public final long[] l;
    public final long[] m;
    public volatile int n;
    public long o;
    public boolean p;
    public final float[] q;
    public long r;
    public final ZG1 s;
    public boolean t;
    public long u;
    public long v;
    public int w;
    public float[] x;
    public float[] y;
    public boolean z;

    public C3029bH1(int i, int i2, int i3) {
        i = (i3 & 1) != 0 ? 200 : i;
        i2 = (i3 & 2) != 0 ? 3000 : i2;
        this.a = i;
        this.b = i2;
        this.c = 3.0f;
        this.d = new C2778aH1();
        this.e = new Object();
        this.g = new int[32];
        this.h = new long[32];
        this.i = new long[32];
        this.k = new int[32];
        this.l = new long[32];
        this.m = new long[32];
        this.q = new float[65536];
        this.r = -2305843009213693952L;
        this.s = new ZG1();
        this.x = new float[4096];
        this.y = new float[4096];
    }

    public final void a(int i, long j, InterfaceC0959Jf0 interfaceC0959Jf0) {
        int i2 = this.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 5) {
                        AbstractC6140ni.r(this.q, 0.0f);
                        this.r = -2305843009213693952L;
                        this.t = false;
                        this.z = false;
                    }
                } else if (this.p) {
                    this.t = false;
                    f(g((i2 * 1000000) + j));
                    this.z = false;
                }
            } else if (this.z) {
                this.z = false;
                this.t = false;
            }
        } else if (this.p) {
            long g = g((i2 * 1000000) + j);
            this.t = false;
            f(g);
            if (!this.z || g < this.A) {
                this.A = g;
            }
            this.z = true;
            this.B = (this.b * 16) + this.A;
        }
        interfaceC0959Jf0.j(Integer.valueOf(i), Long.valueOf(j));
    }

    public final float b(long j) {
        long j2 = this.r;
        if (j >= j2 || j < j2 - 65536) {
            return 0.0f;
        }
        return this.q[(int) (j & 65535)];
    }

    public final void c(InterfaceC0959Jf0 interfaceC0959Jf0) {
        int i;
        boolean z;
        int i2;
        long j;
        ZG1 zg1;
        int i3;
        int i4;
        ZG1 zg12;
        C3029bH1 c3029bH1 = this;
        InterfaceC0959Jf0 interfaceC0959Jf02 = interfaceC0959Jf0;
        boolean z2 = false;
        if (c3029bH1.f) {
            synchronized (c3029bH1.e) {
                i = c3029bH1.j;
                System.arraycopy(c3029bH1.g, 0, c3029bH1.k, 0, i);
                System.arraycopy(c3029bH1.h, 0, c3029bH1.l, 0, i);
                System.arraycopy(c3029bH1.i, 0, c3029bH1.m, 0, i);
                c3029bH1.j = 0;
                c3029bH1.f = false;
            }
        } else {
            i = 0;
        }
        C2778aH1 c2778aH1 = c3029bH1.d;
        long j2 = c2778aH1.i - c2778aH1.m;
        int i5 = 0;
        while (j2 > 0) {
            long j3 = c3029bH1.d.m;
            while (i5 < i && c3029bH1.m[i5] <= j3) {
                c3029bH1.a(c3029bH1.k[i5], c3029bH1.l[i5], interfaceC0959Jf02);
                i5++;
            }
            C2778aH1 c2778aH12 = c3029bH1.d;
            int b = c2778aH12.b();
            long j4 = c2778aH12.m;
            int i6 = c2778aH12.f;
            int i7 = c2778aH12.e[(int) (i6 & j4)];
            long j5 = c2778aH12.c[(int) (i6 & j4)];
            if (4000 > i7 || i7 >= 192001 || !c3029bH1.p) {
                z = z2;
                i2 = i;
                j = j2;
                long b2 = c2778aH12.n + c2778aH12.b();
                c2778aH12.n = b2;
                c2778aH12.m++;
                c2778aH12.j = b2;
                c2778aH12.k = c2778aH12.m;
            } else {
                int i8 = b / 2;
                if (c3029bH1.x.length < i8) {
                    c3029bH1.x = new float[i8];
                }
                c2778aH12.c(c3029bH1.x);
                i2 = i;
                long j6 = (i8 * 16000) / i7;
                int i9 = (int) (64 + j6);
                if (c3029bH1.y.length < i9) {
                    c3029bH1.y = new float[i9];
                }
                long g = c3029bH1.g(j5);
                if (c3029bH1.z && g >= c3029bH1.B) {
                    c3029bH1.z = false;
                }
                boolean z3 = c3029bH1.t;
                float f = c3029bH1.c;
                ZG1 zg13 = c3029bH1.s;
                if (z3 && i7 == c3029bH1.w) {
                    i4 = i7;
                    long j7 = c3029bH1.u;
                    if (g >= j7) {
                        j = j2;
                        long j8 = c3029bH1.v + j7;
                        zg1 = zg13;
                        i3 = i8;
                        long f2 = AbstractC4078fT0.f((zg13.j * 16000.0d) / i4) + j7;
                        if (j6 + g <= j8 + 24 && ((float) Math.abs(g - f2)) > f * 16.0f) {
                            z = false;
                            c3029bH1 = this;
                        }
                    } else {
                        j = j2;
                        zg1 = zg13;
                        i3 = i8;
                    }
                } else {
                    j = j2;
                    zg1 = zg13;
                    i3 = i8;
                    i4 = i7;
                }
                c3029bH1 = this;
                boolean z4 = c3029bH1.t;
                if (z4 && i4 == c3029bH1.w) {
                    zg12 = zg1;
                    if (((float) Math.abs(g - (AbstractC4078fT0.f((zg12.j * 16000.0d) / i4) + c3029bH1.u))) > f * 16.0f) {
                        if (c3029bH1.t) {
                            c3029bH1.d(c3029bH1.s.b(c3029bH1.y));
                            c3029bH1.t = false;
                        }
                        c3029bH1.s.e(i4);
                        c3029bH1.t = true;
                        c3029bH1.u = g;
                        c3029bH1.v = 0L;
                        c3029bH1.w = i4;
                    }
                } else {
                    zg12 = zg1;
                    if (z4) {
                        c3029bH1.d(c3029bH1.s.b(c3029bH1.y));
                        c3029bH1.t = false;
                    }
                    c3029bH1.s.e(i4);
                    c3029bH1.t = true;
                    c3029bH1.u = g;
                    c3029bH1.v = 0L;
                    c3029bH1.w = i4;
                }
                c3029bH1.d(zg12.d(c3029bH1.x, i3, c3029bH1.y));
                if (c3029bH1.z) {
                    c3029bH1.f(c3029bH1.A);
                    z = false;
                    c3029bH1.t = false;
                } else {
                    z = false;
                }
            }
            j2 = j - 1;
            z2 = z;
            i = i2;
            interfaceC0959Jf02 = interfaceC0959Jf0;
        }
        int i10 = i;
        while (i5 < i10) {
            c3029bH1.a(c3029bH1.k[i5], c3029bH1.l[i5], interfaceC0959Jf0);
            i5++;
        }
    }

    public final void d(int i) {
        long j;
        if (i <= 0) {
            return;
        }
        long j2 = this.u + this.v;
        int i2 = 0;
        while (i2 < i) {
            long j3 = i2 + j2;
            float f = this.y[i2];
            long j4 = this.r;
            float[] fArr = this.q;
            if (j3 >= j4) {
                if (j3 > j4) {
                    if (j3 - j4 >= 65536) {
                        AbstractC6140ni.r(fArr, 0.0f);
                    } else {
                        long max = Math.max(j4, j3 - 65536);
                        while (max < j3) {
                            fArr[(int) (max & 65535)] = 0.0f;
                            max++;
                            j2 = j2;
                        }
                    }
                }
                j = j2;
                this.r = 1 + j3;
            } else {
                j = j2;
                if (j3 < j4 - 65536) {
                    i2++;
                    j2 = j;
                }
            }
            fArr[(int) (65535 & j3)] = f;
            i2++;
            j2 = j;
        }
        this.v += i;
    }

    public final void e(int i, long j) {
        synchronized (this.e) {
            try {
                int i2 = this.j;
                if (i2 < 32) {
                    this.g[i2] = i;
                    this.h[i2] = j;
                    this.i[i2] = this.d.i;
                    this.j++;
                } else {
                    this.n++;
                }
                this.f = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(long j) {
        long j2 = this.r;
        if (j2 <= j) {
            return;
        }
        for (long max = Math.max(j, j2 - 65536); max < this.r; max++) {
            this.q[(int) (65535 & max)] = 0.0f;
        }
    }

    public final long g(long j) {
        return Math.floorDiv(((j - this.o) * 16000) + 500000000, 1000000000L);
    }
}
