package defpackage;

/* renamed from: n20, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5973n20 implements InterfaceC2594Yy0 {
    public static final float h1 = (float) (Math.log(10.0d) / 10.0d);
    public final float[] A;
    public int A0;
    public long B;
    public final float[] B0;
    public long C;
    public final float[] C0;
    public final ZG1 D;
    public final float[] D0;
    public boolean E;
    public final float[] E0;
    public long F;
    public final float[] F0;
    public long G;
    public final float[] G0;
    public int H;
    public final float[] H0;
    public float[] I;
    public boolean I0;
    public float[] J;
    public float J0;
    public boolean K;
    public float K0;
    public long L;
    public int L0;
    public long M;
    public int M0;
    public long N;
    public final boolean[] N0;
    public boolean O;
    public final float[] O0;
    public long P;
    public int P0;
    public final float[] Q;
    public int Q0;
    public int R;
    public int R0;
    public int S;
    public int S0;
    public final float[] T;
    public float T0;
    public final float[] U;
    public int U0;
    public float V;
    public final float[] V0;
    public long W;
    public final float[] W0;
    public float X;
    public final float[] X0;
    public int Y;
    public final float[] Y0;
    public final float[] Z;
    public final float[] Z0;
    public final long[] a0;
    public final float a1;
    public final long[] b0;
    public final float b1;
    public final boolean[] c0;
    public final float c1;
    public final float[] d0;
    public final float d1;
    public final float[] e;
    public long e0;
    public final float[][] e1;
    public final float f;
    public long f0;
    public final int[] f1;
    public final C2778aH1 g;
    public final C7841uW g0;
    public int g1;
    public final Object h;
    public final int h0;
    public volatile boolean i;
    public final long[] i0;
    public final int[] j;
    public final float[] j0;
    public final long[] k;
    public final float[] k0;
    public final long[] l;
    public final float[] l0;
    public int m;
    public final float[] m0;
    public final int[] n;
    public final float[] n0;
    public final long[] o;
    public final float[] o0;
    public final long[] p;
    public final float[] p0;
    public volatile float q;
    public final float[] q0;
    public volatile boolean r;
    public final float[] r0;
    public volatile int s;
    public final float[] s0;
    public volatile float t;
    public final float[] t0;
    public volatile float u;
    public final float[] u0;
    public float v;
    public final float[] v0;
    public float w;
    public final float[] w0;
    public float x;
    public final float[] x0;
    public long y;
    public final float[] y0;
    public boolean z;
    public final float[] z0;
    public final C5723m20 a = new C5723m20();
    public final int b = 20;
    public final XE1 c = new XE1(512);
    public final C5640li d = new C5640li(100.0f, 7000.0f, 20);

    public C5973n20() {
        float[] fArr = new float[320];
        for (int i = 0; i < 320; i++) {
            fArr[i] = (float) (0.5d - (Math.cos((i * 6.283185307179586d) / 320) * 0.5d));
        }
        this.e = fArr;
        C5723m20 c5723m20 = this.a;
        if (c5723m20.k <= c5723m20.j) {
            throw new IllegalArgumentException("delay range".toString());
        }
        double d = 0.0d;
        for (int i2 = 0; i2 < 320; i2++) {
            float f = fArr[i2];
            d += f * f;
        }
        this.f = (float) (2.0d / (512 * d));
        this.g = new C2778aH1();
        this.h = new Object();
        this.j = new int[32];
        this.k = new long[32];
        this.l = new long[32];
        this.n = new int[32];
        this.o = new long[32];
        this.p = new long[32];
        this.q = Float.NaN;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.A = new float[65536];
        this.B = -2305843009213693952L;
        this.C = Long.MAX_VALUE;
        this.D = new ZG1();
        this.I = new float[4096];
        this.J = new float[4096];
        this.N = Long.MIN_VALUE;
        this.Q = new float[512];
        this.T = new float[512];
        this.U = new float[257];
        this.W = Long.MIN_VALUE;
        this.Z = new float[1024];
        long[] jArr = new long[1024];
        for (int i3 = 0; i3 < 1024; i3++) {
            jArr[i3] = Long.MIN_VALUE;
        }
        this.a0 = jArr;
        long[] jArr2 = new long[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            jArr2[i4] = Long.MIN_VALUE;
        }
        this.b0 = jArr2;
        this.c0 = new boolean[1024];
        this.d0 = new float[1024];
        this.e0 = Long.MIN_VALUE;
        this.f0 = Long.MIN_VALUE;
        C5723m20 c5723m202 = this.a;
        this.g0 = new C7841uW(c5723m202.j, c5723m202.k);
        this.h0 = Math.max(0, -this.a.j) + 30;
        long[] jArr3 = new long[64];
        for (int i5 = 0; i5 < 64; i5++) {
            jArr3[i5] = Long.MIN_VALUE;
        }
        this.i0 = jArr3;
        int i6 = this.b;
        this.j0 = new float[i6 * 64];
        this.k0 = new float[64];
        this.l0 = new float[i6];
        this.m0 = new float[i6];
        this.n0 = new float[i6];
        this.o0 = new float[i6];
        this.p0 = new float[i6];
        this.q0 = new float[i6];
        this.r0 = new float[i6];
        this.s0 = new float[i6];
        this.t0 = new float[i6];
        this.u0 = new float[i6];
        this.v0 = new float[i6];
        this.w0 = new float[i6];
        this.x0 = new float[i6];
        this.y0 = new float[i6];
        this.z0 = new float[i6];
        this.B0 = new float[i6];
        this.C0 = new float[i6];
        this.D0 = new float[i6];
        this.E0 = new float[i6];
        this.F0 = new float[i6];
        this.G0 = new float[i6];
        this.H0 = new float[i6];
        this.J0 = this.a.E;
        this.K0 = -200.0f;
        this.N0 = new boolean[40];
        this.O0 = new float[i6];
        this.V0 = new float[i6];
        this.W0 = new float[i6];
        this.X0 = new float[i6];
        this.Y0 = new float[i6];
        this.Z0 = new float[i6];
        this.a1 = 1.0f - (1.0f / r1.x);
        this.b1 = (float) Math.exp((-10.0f) / BU2.e(r1.o, 0.001f));
        this.c1 = (float) Math.exp((-this.a.D) * h1);
        this.d1 = this.a.u * 25.0f;
        g();
        this.e1 = new float[32];
        int[] iArr = new int[32];
        for (int i7 = 0; i7 < 32; i7++) {
            iArr[i7] = -1;
        }
        this.f1 = iArr;
        this.g1 = -1;
    }

    public final void a(int i, long j) {
        float[] fArr;
        boolean z = false;
        if (i == 1) {
            long j2 = j((this.a.F * 1000000) + j);
            this.E = false;
            h(j2);
            if (!this.K || j2 < this.L) {
                this.L = j2;
            }
            this.K = true;
            this.M = (this.a.G * 16) + this.L;
            return;
        }
        if (i == 2) {
            if (this.K) {
                this.K = false;
                this.E = false;
                this.N = (this.a.n * 16) + j((this.a.F * 1000000) + j);
                return;
            }
            return;
        }
        if (i == 3) {
            this.E = false;
            h(j((this.a.F * 1000000) + j));
            this.K = false;
            return;
        }
        int i2 = -1;
        if (i != 4) {
            if (i != 5) {
                return;
            }
            AbstractC6140ni.r(this.A, 0.0f);
            this.B = -2305843009213693952L;
            this.C = Long.MAX_VALUE;
            this.E = false;
            this.K = false;
            this.N = Long.MIN_VALUE;
            this.O = false;
            this.S = 0;
            this.R = 0;
            AbstractC6140ni.r(this.Q, 0.0f);
            this.V = 0.0f;
            this.W = Long.MIN_VALUE;
            this.X = 0.0f;
            this.Y = 0;
            AbstractC6140ni.s(this.a0, Long.MIN_VALUE);
            AbstractC6140ni.s(this.b0, Long.MIN_VALUE);
            this.e0 = Long.MIN_VALUE;
            this.f0 = Long.MIN_VALUE;
            AbstractC6140ni.s(this.i0, Long.MIN_VALUE);
            this.g0.b();
            this.r = false;
            this.q = Float.NaN;
            g();
            AbstractC6140ni.n(-1, this.f1);
            this.g1 = -1;
            this.P0 = 0;
            this.S0 = 0;
            return;
        }
        int i3 = (int) j;
        if (i3 < 0) {
            f(this.a.z);
            return;
        }
        int i4 = this.g1;
        int i5 = this.b;
        float[][] fArr2 = this.e1;
        int[] iArr = this.f1;
        if (i4 >= 0 && i4 != i3) {
            int length = iArr.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    i6 = -1;
                    break;
                } else if (i4 == iArr[i6]) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 < 0) {
                int length2 = iArr.length;
                i6 = 0;
                while (true) {
                    if (i6 >= length2) {
                        i6 = -1;
                        break;
                    } else if (-1 == iArr[i6]) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            if (i6 < 0) {
                i6 = (Integer.MAX_VALUE & i4) % 32;
            }
            float[][] e = e();
            float[] fArr3 = fArr2[i6];
            if (fArr3 == null) {
                fArr3 = new float[(16 * i5) + 1];
                fArr2[i6] = fArr3;
            }
            for (int i7 = 0; i7 < 16; i7++) {
                System.arraycopy(e[i7], 0, fArr3, i7 * i5, i5);
            }
            fArr3[16 * i5] = this.J0;
            iArr[i6] = i4;
        }
        if (this.g1 != i3) {
            int length3 = iArr.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length3) {
                    break;
                }
                if (i3 == iArr[i8]) {
                    i2 = i8;
                    break;
                }
                i8++;
            }
            if (i2 >= 0 && (fArr = fArr2[i2]) != null) {
                float[][] e2 = e();
                for (int i9 = 0; i9 < 16; i9++) {
                    System.arraycopy(fArr, i9 * i5, e2[i9], 0, i5);
                }
                this.J0 = fArr[16 * i5];
                z = true;
            }
        }
        this.g1 = i3;
        if (z) {
            f(this.a.A);
        } else {
            f(this.a.z);
        }
    }

    public final void b(int i) {
        long j;
        if (i <= 0) {
            return;
        }
        long j2 = this.F + this.G;
        if (j2 < this.C) {
            this.C = j2;
        }
        int i2 = 0;
        while (i2 < i) {
            long j3 = i2 + j2;
            float f = this.J[i2];
            long j4 = this.B;
            float[] fArr = this.A;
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
                this.B = 1 + j3;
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
        this.G += i;
    }

    public final void c(int i, long j) {
        synchronized (this.h) {
            try {
                int i2 = this.m;
                if (i2 < 32) {
                    this.j[i2] = i;
                    this.k[i2] = j;
                    this.l[i2] = this.g.i;
                    this.m++;
                }
                this.i = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:307:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x07d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0800 A[LOOP:21: B:339:0x07fa->B:341:0x0800, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x080e A[EDGE_INSN: B:342:0x080e->B:343:0x080e BREAK  A[LOOP:21: B:339:0x07fa->B:341:0x0800], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x08d5 A[EDGE_INSN: B:383:0x08d5->B:384:0x08d5 BREAK  A[LOOP:22: B:348:0x082c->B:357:0x082c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0203 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C3159bo d(long j) {
        int i;
        int i2;
        long floorDiv;
        long floorDiv2;
        char c;
        boolean z;
        int i3;
        float f;
        boolean z2;
        boolean z3;
        boolean z4;
        float f2;
        int i4;
        boolean z5;
        long floorDiv3;
        long floorDiv4;
        long j2;
        long floorDiv5;
        long j3;
        long j4;
        float[] fArr;
        float f3;
        float f4;
        int i5;
        float f5;
        boolean z6;
        int i6;
        float f6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i7;
        int i8;
        int i9;
        int i10;
        float f7;
        int i11;
        long j5;
        boolean z10;
        char c2;
        int i12;
        int i13;
        float f8;
        if (this.K && j >= this.M) {
            this.K = false;
        }
        long j6 = this.C;
        int i14 = 80;
        if (j6 != Long.MAX_VALUE) {
            this.C = Long.MAX_VALUE;
            for (int i15 = 0; i15 < 64; i15++) {
                long[] jArr = this.i0;
                long j7 = jArr[i15];
                if (j7 != Long.MIN_VALUE && j7 * 80 > j6) {
                    jArr[i15] = Long.MIN_VALUE;
                }
            }
            long floorDiv6 = Math.floorDiv(j6, 16L);
            long j8 = this.e0;
            if (j8 != Long.MIN_VALUE && j8 > floorDiv6) {
                this.e0 = floorDiv6;
            }
        }
        int i16 = 0;
        while (true) {
            i = 320;
            if (i16 >= 320) {
                break;
            }
            this.T[i16] = this.Q[((this.R - 320) + i16) & 511] * this.e[i16];
            i16++;
        }
        for (int i17 = 320; i17 < 512; i17++) {
            this.T[i17] = 0.0f;
        }
        this.c.a(this.T, this.U);
        float[] fArr2 = this.U;
        float[] fArr3 = this.W0;
        int i18 = 0;
        while (true) {
            i2 = this.b;
            if (i18 >= i2) {
                break;
            }
            C5640li c5640li = this.d;
            int i19 = ((int[]) c5640li.c)[i18];
            float f9 = 0.0f;
            for (int i20 = ((int[]) c5640li.b)[i18]; i20 < i19; i20++) {
                f9 += fArr2[i20];
            }
            fArr3[i18] = f9 * this.f;
            i18++;
        }
        if (!this.I0) {
            for (int i21 = 0; i21 < i2; i21++) {
                float[] fArr4 = this.G0;
                float[] fArr5 = this.W0;
                fArr4[i21] = fArr5[i21];
                this.H0[i21] = fArr5[i21];
            }
            this.I0 = true;
        }
        if (this.g0.o) {
            long floorDiv7 = Math.floorDiv((j - AbstractC4078fT0.f(r3.p * 16.0f)) + 40, 80L);
            long ceil = (long) Math.ceil(((j < this.N ? this.a.m : this.a.l) * 16.0d) / 80);
            floorDiv = floorDiv7 - ceil;
            floorDiv2 = floorDiv7 + ceil;
        } else {
            floorDiv = Math.floorDiv(j - (this.a.k * 16), 80L) - 1;
            floorDiv2 = Math.floorDiv(j - (this.a.j * 16), 80L) + 1;
        }
        int i22 = this.b;
        int i23 = 0;
        while (true) {
            c = 0;
            if (i23 >= i22) {
                break;
            }
            this.V0[i23] = -120.0f;
            i23++;
        }
        float f10 = -120.0f;
        while (floorDiv <= floorDiv2) {
            int i24 = (int) (63 & floorDiv);
            long[] jArr2 = this.i0;
            if (jArr2[i24] == floorDiv) {
                j5 = floorDiv2;
                i11 = i24;
                c2 = c;
            } else {
                jArr2[i24] = floorDiv;
                int i25 = this.b;
                int i26 = i24 * i25;
                i11 = i24;
                long j9 = i14 * floorDiv;
                long j10 = j9 - i;
                long j11 = this.B;
                j5 = floorDiv2;
                float[] fArr6 = this.T;
                if (j10 >= j11 || j9 <= j11 - 65536) {
                    z10 = false;
                } else {
                    z10 = false;
                    for (int i27 = 0; i27 < 320; i27++) {
                        float i28 = i(i27 + j10);
                        if (i28 != 0.0f) {
                            z10 = true;
                        }
                        fArr6[i27] = i28 * this.e[i27];
                    }
                }
                float[] fArr7 = this.k0;
                float[] fArr8 = this.j0;
                if (z10) {
                    c2 = 0;
                    for (int i29 = 320; i29 < 512; i29++) {
                        fArr6[i29] = 0.0f;
                    }
                    XE1 xe1 = this.c;
                    float[] fArr9 = this.U;
                    xe1.a(fArr6, fArr9);
                    float f11 = 0.0f;
                    for (int i30 = 0; i30 < i25; i30++) {
                        C5640li c5640li2 = this.d;
                        int i31 = ((int[]) c5640li2.c)[i30];
                        float f12 = 0.0f;
                        for (int i32 = ((int[]) c5640li2.b)[i30]; i32 < i31; i32++) {
                            f12 += fArr9[i32];
                        }
                        float f13 = f12 * this.f;
                        f11 += f13;
                        fArr8[i26 + i30] = AbstractC5797mK2.c(f13);
                    }
                    fArr7[i11] = AbstractC5797mK2.c(f11);
                    i12 = this.b;
                    int i33 = i11 * i12;
                    for (i13 = 0; i13 < i12; i13++) {
                        float f14 = this.j0[i33 + i13];
                        float[] fArr10 = this.V0;
                        if (f14 > fArr10[i13]) {
                            fArr10[i13] = f14;
                        }
                    }
                    f8 = this.k0[i11];
                    if (f8 <= f10) {
                        f10 = f8;
                    }
                    floorDiv++;
                    c = c2;
                    floorDiv2 = j5;
                    i = 320;
                    i14 = 80;
                } else {
                    for (int i34 = 0; i34 < i25; i34++) {
                        fArr8[i26 + i34] = -120.0f;
                    }
                    c2 = 0;
                    fArr7[i11] = -120.0f;
                }
            }
            i12 = this.b;
            int i332 = i11 * i12;
            while (i13 < i12) {
            }
            f8 = this.k0[i11];
            if (f8 <= f10) {
            }
            floorDiv++;
            c = c2;
            floorDiv2 = j5;
            i = 320;
            i14 = 80;
        }
        float f15 = -100.0f;
        boolean z11 = f10 > -100.0f;
        if (z11) {
            this.K0 = Math.max(f10, this.K0 - 0.02f);
        }
        boolean z12 = z11 && f10 >= this.K0 - this.a.C;
        float exp = (float) Math.exp(this.J0 * h1);
        int i35 = this.b;
        float f16 = -200.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        int i36 = 0;
        int i37 = 0;
        int i38 = 0;
        while (i36 < i35) {
            float f20 = this.V0[i36];
            if (f20 > f15) {
                float c3 = AbstractC4244g8.c(f10, this.r0[i36], this.w0[i36], AbstractC4244g8.c(f20, this.l0[i36], this.v0[i36], this.m0[i36]));
                if (z12) {
                    c3 += this.B0[i36];
                }
                f7 = (float) Math.exp(Math.min(c3, 10.0f) * h1);
            } else {
                f7 = 0.0f;
            }
            this.X0[i36] = f7;
            float max = Math.max(this.C0[i36] * this.c1, this.D0[i36] * exp);
            this.C0[i36] = max;
            this.D0[i36] = f7;
            float f21 = exp;
            int i39 = i35;
            this.Z0[i36] = (float) Math.exp((Float.isNaN(this.F0[i36]) ? -90.0f : this.F0[i36]) * h1);
            float f22 = f7 + max;
            float f23 = this.Z0[i36] + f22;
            float[] fArr11 = this.G0;
            float f24 = this.b1;
            float f25 = 1.0f - f24;
            boolean z13 = z12;
            fArr11[i36] = (this.W0[i36] * f25) + (fArr11[i36] * f24);
            float[] fArr12 = this.H0;
            fArr12[i36] = (f25 * f23) + (f24 * fArr12[i36]);
            float c4 = AbstractC5797mK2.c(fArr11[i36]) - AbstractC5797mK2.c(this.H0[i36]);
            this.Y0[i36] = c4;
            float max2 = Math.max(0.0f, this.G0[i36] - this.H0[i36]);
            f19 += this.H0[i36];
            f17 += max2;
            C5723m20 c5723m20 = this.a;
            if (c4 >= Math.min(c5723m20.e, Math.max(c5723m20.b, this.z0[i36] + c5723m20.d))) {
                i38++;
                f18 += max2;
            }
            if (c4 > f16) {
                f16 = c4;
            }
            if (f22 >= this.Z0[i36] * 2.0f) {
                i37++;
            }
            i36++;
            exp = f21;
            i35 = i39;
            z12 = z13;
            f15 = -100.0f;
        }
        boolean z14 = z12;
        boolean z15 = i37 >= 2;
        if (f17 > this.v) {
            this.v = f17;
        }
        if (f18 > this.w) {
            this.w = f18;
        }
        if (f19 > this.x) {
            this.x = f19;
        }
        C7841uW c7841uW = this.g0;
        boolean z16 = c7841uW.o;
        boolean z17 = this.M0 > 0 || !z16;
        C5723m20 c5723m202 = this.a;
        boolean z18 = i38 <= c5723m202.B;
        if (z16) {
            int i40 = this.S0;
            int i41 = c7841uW.q;
            if (i40 != i41) {
                this.S0 = i41;
                f(c5723m202.z);
            }
        }
        if (z16 && z15 && !this.K) {
            C5723m20 c5723m203 = this.a;
            if (i38 <= c5723m203.f || this.A0 > 0) {
                float f26 = c5723m203.c;
                float f27 = f26 * 0.15f;
                float f28 = (1.0f - f26) * 0.15f;
                for (int i42 = 0; i42 < this.b; i42++) {
                    if (this.X0[i42] + this.C0[i42] >= this.Z0[i42]) {
                        float f29 = this.Y0[i42];
                        float[] fArr13 = this.z0;
                        float f30 = fArr13[i42];
                        float f31 = f29 > f30 ? f30 + f27 : f30 - f28;
                        fArr13[i42] = f31;
                        if (f31 < -6.0f) {
                            fArr13[i42] = -6.0f;
                        }
                    }
                }
            }
        }
        if (z16 && z15 && (i10 = this.A0) > 0) {
            this.A0 = i10 - 1;
        }
        if (z15 && this.L0 == 0 && !this.K && z16) {
            int i43 = this.b;
            int i44 = 0;
            int i45 = 0;
            for (int i46 = 0; i46 < i43; i46++) {
                if (this.X0[i46] + this.C0[i46] > this.Z0[i46] * 10.0f) {
                    i44++;
                    if (this.Y0[i46] <= -12.0f) {
                        i45++;
                    }
                }
            }
            if (i44 < 6 || i45 * 2 < i44) {
                i8 = 1;
                i9 = 0;
            } else {
                i8 = 1;
                i9 = this.P0 + 1;
            }
            this.P0 = i9;
            if (i9 >= 4) {
                this.P0 = 0;
                this.s += i8;
                long f32 = this.g0.o ? AbstractC4078fT0.f(r1.p * 16.0f) : 0L;
                this.E = false;
                h((j - 320) - f32);
                if (z16 || !z15) {
                    z = z18;
                    i3 = i38;
                    f = f16;
                    z2 = z15;
                    z3 = z17;
                    z4 = true;
                    f2 = 0.0f;
                } else {
                    boolean z19 = this.L0 > 0;
                    if (z18 || z19) {
                        int i47 = 0;
                        int i48 = 0;
                        while (i47 < this.b) {
                            float f33 = this.X0[i47];
                            if (f33 > 0.0f) {
                                float[] fArr14 = this.W0;
                                float c5 = AbstractC5797mK2.c(fArr14[i47]);
                                float max3 = Math.max(f33, fArr14[i47]);
                                float f34 = this.C0[i47];
                                float f35 = this.Z0[i47];
                                if (max3 > (f34 + f35) * 4.0f) {
                                    float[] fArr15 = this.m0;
                                    float f36 = fArr15[i47];
                                    float[] fArr16 = this.v0;
                                    float f37 = fArr16[i47];
                                    z8 = z17;
                                    float[] fArr17 = this.V0;
                                    f6 = f16;
                                    float f38 = fArr17[i47];
                                    i6 = i38;
                                    float[] fArr18 = this.l0;
                                    float c6 = AbstractC4244g8.c(f38, fArr18[i47], f37, f36);
                                    float[] fArr19 = this.w0;
                                    float f39 = fArr19[i47];
                                    float[] fArr20 = this.r0;
                                    float c7 = AbstractC4244g8.c(f10, fArr20[i47], f39, c6);
                                    float[] fArr21 = this.B0;
                                    float f40 = z14 ? fArr21[i47] : 0.0f;
                                    if (z19 || c5 - (c7 + f40) >= -20.0f) {
                                        z7 = z15;
                                        float[] fArr22 = this.y0;
                                        float f41 = fArr22[i47];
                                        z6 = z18;
                                        float f42 = this.a1;
                                        float f43 = (f41 * f42) + 1.0f;
                                        fArr22[i47] = f43;
                                        float f44 = c5 - c7;
                                        float f45 = (f44 - f40) / f43;
                                        fArr15[i47] = fArr15[i47] + f45;
                                        float[] fArr23 = this.x0;
                                        if (z19) {
                                            fArr23[i47] = fArr23[i47] + f45;
                                        }
                                        float f46 = fArr17[i47];
                                        float[] fArr24 = this.n0;
                                        float f47 = (fArr24[i47] * f42) + 1.0f;
                                        fArr24[i47] = f47;
                                        float f48 = 1.0f / f47;
                                        float f49 = fArr18[i47];
                                        fArr18[i47] = AbstractC4244g8.c(f46, f49, f48, f49);
                                        float f50 = fArr20[i47];
                                        fArr20[i47] = AbstractC4244g8.c(f10, f50, f48, f50);
                                        float f51 = fArr23[i47];
                                        fArr23[i47] = AbstractC4244g8.c(c5, f51, f48, f51);
                                        float[] fArr25 = this.o0;
                                        float f52 = (fArr25[i47] * f42) + 1.0f;
                                        fArr25[i47] = f52;
                                        float f53 = 1.0f / f52;
                                        float f54 = f46 - fArr18[i47];
                                        float f55 = f10 - fArr20[i47];
                                        float f56 = c5 - fArr23[i47];
                                        float f57 = 1.0f - f53;
                                        float[] fArr26 = this.p0;
                                        float f58 = f53 * f54;
                                        fArr26[i47] = (f54 * f58) + (fArr26[i47] * f57);
                                        float[] fArr27 = this.q0;
                                        fArr27[i47] = (f58 * f56) + (fArr27[i47] * f57);
                                        float[] fArr28 = this.s0;
                                        fArr28[i47] = (f58 * f55) + (fArr28[i47] * f57);
                                        f5 = f10;
                                        float[] fArr29 = this.t0;
                                        float f59 = f53 * f55;
                                        fArr29[i47] = (f55 * f59) + (fArr29[i47] * f57);
                                        float[] fArr30 = this.u0;
                                        float f60 = (f59 * f56) + (f57 * fArr30[i47]);
                                        fArr30[i47] = f60;
                                        float f61 = fArr25[i47];
                                        float f62 = fArr26[i47] * f61;
                                        float f63 = this.d1;
                                        float f64 = f62 + f63;
                                        float f65 = fArr28[i47] * f61;
                                        float f66 = (fArr29[i47] * f61) + f63;
                                        float f67 = fArr27[i47] * f61;
                                        C5723m20 c5723m204 = this.a;
                                        float f68 = (f63 * c5723m204.p) + f67;
                                        float f69 = f61 * f60;
                                        float f70 = (f64 * f66) - (f65 * f65);
                                        if (f70 > 1.0E-6f) {
                                            fArr16[i47] = BU2.k(((f66 * f68) - (f65 * f69)) / f70, c5723m204.q, c5723m204.r);
                                            fArr19[i47] = BU2.k(((f64 * f69) - (f65 * f68)) / f70, c5723m204.s, c5723m204.t);
                                        }
                                        i48++;
                                        if (z14) {
                                            float f71 = fArr21[i47];
                                            fArr21[i47] = BU2.k(AbstractC4244g8.c(f44, f71, 0.05f, f71), -12.0f, 6.0f);
                                        }
                                    } else {
                                        f5 = f10;
                                        z6 = z18;
                                        z7 = z15;
                                    }
                                } else {
                                    f5 = f10;
                                    z6 = z18;
                                    i6 = i38;
                                    f6 = f16;
                                    z7 = z15;
                                    z8 = z17;
                                    if (z6) {
                                        if (f34 > f33 * 2.0f && f34 > f35 * 2.0f) {
                                            this.J0 = BU2.k((BU2.k(c5 - AbstractC5797mK2.c((f33 + f34) + f35), -6.0f, 6.0f) * 0.005f) + this.J0, -30.0f, -1.0f);
                                            i47++;
                                            z17 = z8;
                                            f16 = f6;
                                            i38 = i6;
                                            z15 = z7;
                                            f10 = f5;
                                            z18 = z6;
                                        }
                                        i47++;
                                        z17 = z8;
                                        f16 = f6;
                                        i38 = i6;
                                        z15 = z7;
                                        f10 = f5;
                                        z18 = z6;
                                    }
                                }
                                i47++;
                                z17 = z8;
                                f16 = f6;
                                i38 = i6;
                                z15 = z7;
                                f10 = f5;
                                z18 = z6;
                            } else {
                                f5 = f10;
                                z6 = z18;
                                i6 = i38;
                                f6 = f16;
                                z7 = z15;
                                z8 = z17;
                            }
                            i47++;
                            z17 = z8;
                            f16 = f6;
                            i38 = i6;
                            z15 = z7;
                            f10 = f5;
                            z18 = z6;
                        }
                        z = z18;
                        i3 = i38;
                        f = f16;
                        z2 = z15;
                        z3 = z17;
                        f2 = 0.0f;
                        i5 = i48;
                    } else {
                        z = z18;
                        i3 = i38;
                        f = f16;
                        z2 = z15;
                        z3 = z17;
                        i5 = 0;
                        f2 = 0.0f;
                    }
                    if (i5 >= 3) {
                        float f72 = this.T0;
                        float f73 = ((z ? 1.0f - f72 : -f72) / 30.0f) + f72;
                        this.T0 = f73;
                        int i49 = this.L0;
                        if (i49 > 0) {
                            int i50 = i49 - 1;
                            this.L0 = i50;
                            if (i50 == 0 && f73 < 0.8f && (i7 = this.U0) < 250) {
                                this.L0 = 25;
                                this.U0 = i7 + 25;
                                this.M0 = Math.max(this.M0, 25);
                            }
                        }
                        int i51 = this.M0;
                        if (i51 > 0) {
                            this.M0 = i51 - 1;
                        }
                    }
                    if (z19) {
                        z4 = true;
                    } else {
                        int i52 = this.b;
                        int i53 = 0;
                        for (int i54 = 0; i54 < i52; i54++) {
                            if (this.X0[i54] > (this.C0[i54] + this.Z0[i54]) * 4.0f) {
                                this.O0[i53] = this.Y0[i54];
                                i53++;
                            }
                        }
                        if (i53 >= 6) {
                            for (int i55 = 1; i55 < i53; i55++) {
                                float f74 = this.O0[i55];
                                int i56 = i55 - 1;
                                while (i56 >= 0) {
                                    float[] fArr31 = this.O0;
                                    float f75 = fArr31[i56];
                                    if (f75 > f74) {
                                        fArr31[i56 + 1] = f75;
                                        i56--;
                                    }
                                }
                                this.O0[i56 + 1] = f74;
                            }
                            float[] fArr32 = this.O0;
                            float f76 = fArr32[i53 / 4];
                            float f77 = fArr32[(i53 * 3) / 4];
                            z9 = (f76 >= 4.0f || f77 <= -4.0f) && f77 - f76 <= 6.0f;
                        } else {
                            z9 = false;
                        }
                        boolean[] zArr = this.N0;
                        int i57 = this.Q0;
                        if (zArr[i57]) {
                            this.R0--;
                        }
                        zArr[i57] = z9;
                        if (z9) {
                            z4 = true;
                            this.R0++;
                        } else {
                            z4 = true;
                        }
                        this.Q0 = (i57 + (z4 ? 1 : 0)) % 40;
                        if (this.R0 >= 25) {
                            f(this.a.z);
                        }
                    }
                }
                for (i4 = 0; i4 < this.b; i4++) {
                    if (this.X0[i4] + this.C0[i4] < this.Z0[i4] * 0.1f) {
                        float c8 = AbstractC5797mK2.c(this.G0[i4]);
                        float[] fArr33 = this.E0;
                        if (!Float.isNaN(fArr33[i4])) {
                            float f78 = fArr33[i4];
                            if (c8 >= f78) {
                                fArr33[i4] = f78 + 0.05f;
                                fArr = this.F0;
                                if (!Float.isNaN(fArr[i4])) {
                                    fArr[i4] = c8;
                                } else if (c8 < fArr33[i4] + 6.0f) {
                                    float f79 = fArr[i4];
                                    fArr[i4] = AbstractC4244g8.c(c8, f79, 0.05f, f79);
                                    f3 = fArr[i4];
                                    f4 = fArr33[i4];
                                    if (f3 < f4) {
                                        fArr[i4] = f4;
                                    }
                                }
                                f3 = fArr[i4];
                                f4 = fArr33[i4];
                                if (f3 < f4) {
                                }
                            }
                        }
                        fArr33[i4] = c8;
                        fArr = this.F0;
                        if (!Float.isNaN(fArr[i4])) {
                        }
                        f3 = fArr[i4];
                        f4 = fArr33[i4];
                        if (f3 < f4) {
                        }
                    }
                }
                z5 = (z2 || this.K || (!z && this.g0.o)) ? false : z4;
                long j12 = j - 160;
                floorDiv3 = Math.floorDiv(j12, 16L);
                floorDiv4 = Math.floorDiv(j - 1, 16L);
                while (true) {
                    j2 = 1023;
                    if (floorDiv3 <= floorDiv4) {
                        break;
                    }
                    int i58 = (int) (floorDiv3 & 1023);
                    this.b0[i58] = floorDiv3;
                    this.c0[i58] = z5;
                    floorDiv3++;
                }
                floorDiv5 = (Math.floorDiv(j, 16L) - 1) - this.h0;
                j3 = this.f0;
                if (j3 != Long.MIN_VALUE || floorDiv5 - j3 > 512) {
                    this.f0 = floorDiv5;
                }
                while (true) {
                    j4 = this.f0;
                    if (j4 <= floorDiv5) {
                        break;
                    }
                    this.f0 = j4 + 1;
                    int i59 = (int) (j4 & j2);
                    if (this.a0[i59] == j4 && this.b0[i59] == j4) {
                        if (this.c0[i59]) {
                            C5723m20 c5723m205 = this.a;
                            long j13 = j4 - c5723m205.j;
                            long j14 = (j4 - c5723m205.k) - 1;
                            long j15 = this.e0;
                            if (j15 == Long.MIN_VALUE || j15 < j14 || j13 - j15 > 960) {
                                this.e0 = j14;
                            }
                            while (true) {
                                long j16 = this.e0;
                                if (j16 > j13) {
                                    break;
                                }
                                this.e0 = j16 + 1;
                                long j17 = 16 * j16;
                                long j18 = j13;
                                float i60 = i(j17 - 1);
                                float f80 = f2;
                                int i61 = 0;
                                while (i61 < 16) {
                                    long j19 = j17 + 1;
                                    float i62 = i(j17);
                                    float f81 = i62 - (i60 * 0.9f);
                                    f80 += f81 * f81;
                                    i61++;
                                    i60 = i62;
                                    j17 = j19;
                                }
                                this.d0[(int) (j16 & 1023)] = Math.max(-80.0f, AbstractC5797mK2.c(f80 / 16));
                                j13 = j18;
                            }
                            this.g0.a(this.Z[i59], this.d0, 1023, j4);
                            j2 = 1023;
                        }
                    }
                }
                this.r = this.g0.o;
                C7841uW c7841uW2 = this.g0;
                this.q = !c7841uW2.o ? c7841uW2.p : Float.NaN;
                return new C3159bo((j12 * 62500) + this.y, i3, f, z2, z3);
            }
        }
        if (z16) {
        }
        z = z18;
        i3 = i38;
        f = f16;
        z2 = z15;
        z3 = z17;
        z4 = true;
        f2 = 0.0f;
        while (i4 < this.b) {
        }
        if (z2) {
        }
        long j122 = j - 160;
        floorDiv3 = Math.floorDiv(j122, 16L);
        floorDiv4 = Math.floorDiv(j - 1, 16L);
        while (true) {
            j2 = 1023;
            if (floorDiv3 <= floorDiv4) {
            }
            int i582 = (int) (floorDiv3 & 1023);
            this.b0[i582] = floorDiv3;
            this.c0[i582] = z5;
            floorDiv3++;
        }
        floorDiv5 = (Math.floorDiv(j, 16L) - 1) - this.h0;
        j3 = this.f0;
        if (j3 != Long.MIN_VALUE) {
        }
        this.f0 = floorDiv5;
        while (true) {
            j4 = this.f0;
            if (j4 <= floorDiv5) {
            }
        }
        this.r = this.g0.o;
        C7841uW c7841uW22 = this.g0;
        this.q = !c7841uW22.o ? c7841uW22.p : Float.NaN;
        return new C3159bo((j122 * 62500) + this.y, i3, f, z2, z3);
    }

    public final float[][] e() {
        return new float[][]{this.l0, this.m0, this.x0, this.y0, this.r0, this.n0, this.o0, this.p0, this.q0, this.s0, this.t0, this.u0, this.v0, this.w0, this.B0, this.z0};
    }

    public final void f(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            float[] fArr = this.y0;
            fArr[i2] = Math.min(fArr[i2], 2.0f);
            float[] fArr2 = this.o0;
            fArr2[i2] = Math.min(fArr2[i2], 100.0f);
        }
        this.L0 = this.a.y;
        this.M0 = i;
        this.U0 = 0;
        this.T0 = 0.0f;
        AbstractC6140ni.u(this.N0);
        this.R0 = 0;
    }

    public final void g() {
        int i = 0;
        while (true) {
            int i2 = this.b;
            C5723m20 c5723m20 = this.a;
            if (i >= i2) {
                this.I0 = false;
                this.J0 = c5723m20.E;
                this.K0 = -200.0f;
                this.L0 = c5723m20.y;
                this.M0 = c5723m20.z;
                this.U0 = 0;
                this.T0 = 0.0f;
                this.A0 = c5723m20.g;
                AbstractC6140ni.u(this.N0);
                this.R0 = 0;
                this.Q0 = 0;
                return;
            }
            float f = c5723m20.w;
            this.l0[i] = f;
            float f2 = c5723m20.v + f;
            this.m0[i] = f2;
            this.n0[i] = 3.0f;
            this.o0[i] = 0.0f;
            this.p0[i] = 0.0f;
            this.q0[i] = 0.0f;
            this.r0[i] = f + 13.0f;
            this.s0[i] = 0.0f;
            this.t0[i] = 0.0f;
            this.u0[i] = 0.0f;
            this.v0[i] = c5723m20.p;
            this.w0[i] = 0.0f;
            this.x0[i] = f2;
            this.y0[i] = 3.0f;
            this.z0[i] = 0.0f;
            this.B0[i] = 0.0f;
            this.C0[i] = 0.0f;
            this.D0[i] = 0.0f;
            this.E0[i] = Float.NaN;
            this.F0[i] = Float.NaN;
            i++;
        }
    }

    public final void h(long j) {
        long j2 = this.B;
        if (j2 <= j) {
            return;
        }
        for (long max = Math.max(j, j2 - 65536); max < this.B; max++) {
            this.A[(int) (65535 & max)] = 0.0f;
        }
        if (j < this.C) {
            this.C = j;
        }
    }

    public final float i(long j) {
        long j2 = this.B;
        if (j >= j2 || j < j2 - 65536) {
            return 0.0f;
        }
        return this.A[(int) (j & 65535)];
    }

    public final long j(long j) {
        return Math.floorDiv(((j - this.y) * 16000) + 500000000, 1000000000L);
    }
}
