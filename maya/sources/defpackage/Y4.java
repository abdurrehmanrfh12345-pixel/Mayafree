package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class Y4 implements InterfaceC6473p20, InterfaceC2594Yy0 {
    public final float[] A;
    public final boolean[] B;
    public final long[] C;
    public final short[] D;
    public long E;
    public long F;
    public final ReentrantLock G;
    public volatile boolean H;
    public volatile boolean I;
    public boolean J;
    public long K;
    public int L;
    public long M;
    public InterfaceC6223o20 N;
    public int O;
    public int P;
    public boolean Q;
    public long R;
    public int S;
    public final short[] T;
    public final short[] U;
    public final short[] V;
    public final float[] W;
    public int X;
    public final float[] Y;
    public final float[] Z;
    public final InterfaceC2073Ty a;
    public final float[] a0;
    public final C3029bH1 b;
    public final float[] b0;
    public final int c;
    public boolean c0;
    public final XE1 d;
    public final Y91 d0;
    public final C5640li e;
    public final Y91 e0;
    public final float[] f;
    public final int f0;
    public final float g;
    public final float[] g0;
    public volatile int h;
    public int h0;
    public volatile String i;
    public int i0;
    public volatile float j;
    public float j0;
    public volatile float k;
    public int k0;
    public volatile float l;
    public long l0;
    public volatile float m;
    public int m0;
    public volatile long n;
    public final float[] n0;
    public volatile boolean o;
    public final float o0;
    public volatile long p;
    public final K p0;
    public volatile int q;
    public volatile int r;
    public volatile long s;
    public volatile float t;
    public volatile float u;
    public final C6723q20 v;
    public volatile int w;
    public volatile float x;
    public volatile float y;
    public final float[] z;

    public Y4(C4073fS c4073fS) {
        Z4 z4 = Z4.D;
        this.a = c4073fS;
        this.b = new C3029bH1(z4.t, z4.u, 4);
        int i = z4.a;
        this.c = i;
        this.d = new XE1(512);
        this.e = new C5640li(z4.b, z4.c, i);
        float[] fArr = new float[320];
        for (int i2 = 0; i2 < 320; i2++) {
            fArr[i2] = (float) (0.5d - (Math.cos((i2 * 6.283185307179586d) / 320) * 0.5d));
        }
        this.f = fArr;
        double d = 0.0d;
        for (int i3 = 0; i3 < 320; i3++) {
            float f = fArr[i3];
            d += f * f;
        }
        this.g = (float) (2.0d / (512 * d));
        this.h = z4.k;
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.o = true;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.v = new C6723q20();
        this.x = Float.NaN;
        this.y = Float.NaN;
        this.z = new float[512];
        this.A = new float[512];
        this.B = new boolean[512];
        long[] jArr = new long[512];
        for (int i4 = 0; i4 < 512; i4++) {
            jArr[i4] = Long.MIN_VALUE;
        }
        this.C = jArr;
        this.D = new short[64000];
        this.E = Long.MIN_VALUE;
        this.F = Long.MIN_VALUE;
        this.G = new ReentrantLock();
        this.J = true;
        this.K = -2305843009213693952L;
        this.M = Long.MIN_VALUE;
        int i5 = z4.k;
        this.O = i5;
        int i6 = z4.j;
        this.P = i6 == -2 ? Math.max(0, i5 - z4.i) : Math.max(-1, i6);
        this.T = new short[160];
        this.U = new short[160];
        this.V = new short[160];
        this.W = new float[512];
        this.Y = new float[512];
        this.Z = new float[257];
        int i7 = this.c;
        this.a0 = new float[i7];
        this.b0 = new float[i7];
        int max = Math.max(1, z4.r / 50);
        this.d0 = new Y91(z4.s, this.c, max);
        this.e0 = new Y91(z4.s, 1, max);
        int max2 = Math.max(1, z4.e / 10);
        this.f0 = max2;
        this.g0 = new float[max2];
        this.k0 = z4.n;
        this.l0 = Long.MIN_VALUE;
        this.n0 = new float[3];
        this.o0 = (float) Math.exp((-10.0f) / BU2.e(z4.h, 0.001f));
        this.p0 = new K(this, 3);
    }

    public static float e(Y4 y4, long j, long j2) {
        C3029bH1 c3029bH1 = y4.b;
        ReentrantLock reentrantLock = y4.G;
        float f = Float.NaN;
        if (reentrantLock.tryLock()) {
            try {
                long floorDiv = Math.floorDiv(c3029bH1.g(j), 160L);
                long floorDiv2 = Math.floorDiv(c3029bH1.g(j2), 160L);
                if (floorDiv2 - floorDiv <= 512) {
                    int i = 0;
                    double d = 0.0d;
                    double d2 = 0.0d;
                    while (floorDiv < floorDiv2) {
                        int i2 = (int) (floorDiv & 511);
                        if (y4.C[i2] == floorDiv && y4.B[i2]) {
                            d += y4.z[i2];
                            d2 += y4.A[i2];
                            i++;
                        }
                        floorDiv++;
                    }
                    if (i >= 20 && d > 0.0d) {
                        f = (float) (Math.log10(d / Math.max(d2, 1.0E-12d)) * 10.0d);
                    }
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        return f;
    }

    @Override // defpackage.InterfaceC6473p20
    public final void a(long j) {
        this.b.e(2, j);
    }

    @Override // defpackage.InterfaceC6473p20
    public final void b(long j) {
        this.b.e(3, j);
    }

    public final C1727Qp1 c(int i) {
        C1727Qp1 c1727Qp1 = null;
        if (!this.G.tryLock()) {
            return null;
        }
        try {
            if (this.i == null) {
                long j = this.F;
                if (j != Long.MIN_VALUE) {
                    long max = Math.max(this.E, j - (i * 16));
                    int i2 = (int) (this.F - max);
                    if (i2 > 0) {
                        byte[] bArr = new byte[i2 * 2];
                        for (int i3 = 0; i3 < i2; i3++) {
                            long j2 = (i3 + max) % 64000;
                            short s = this.D[(int) (j2 + (64000 & (((j2 ^ 64000) & ((-j2) | j2)) >> 63)))];
                            int i4 = i3 * 2;
                            bArr[i4] = (byte) (s & 255);
                            bArr[i4 + 1] = (byte) (s >> 8);
                        }
                        c1727Qp1 = new C1727Qp1(Long.valueOf((this.F * 62500) + this.b.o), bArr);
                    }
                }
            }
            return c1727Qp1;
        } finally {
            this.G.unlock();
        }
    }

    public final void d() {
        InterfaceC6223o20 interfaceC6223o20 = this.N;
        if (interfaceC6223o20 == null) {
            return;
        }
        this.N = null;
        try {
            interfaceC6223o20.close();
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:283:0x0705, code lost:
    
        if (r11 > (r4.f * 16)) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0235, code lost:
    
        if (java.lang.Math.abs(r9) <= 12) goto L109;
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x050f A[LOOP:5: B:191:0x050b->B:193:0x050f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0536 A[LOOP:6: B:196:0x0534->B:197:0x0536, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0578 A[LOOP:7: B:208:0x0576->B:209:0x0578, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05be A[LOOP:8: B:216:0x05ba->B:218:0x05be, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05d4 A[EDGE_INSN: B:219:0x05d4->B:220:0x05d4 BREAK  A[LOOP:8: B:216:0x05ba->B:218:0x05be], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05d8 A[LOOP:9: B:220:0x05d4->B:222:0x05d8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06e3 A[LOOP:14: B:277:0x06e1->B:278:0x06e3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x072e  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x062e  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List f(long j, byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        char c;
        long j2;
        Y4 y4;
        ArrayList arrayList;
        InterfaceC6223o20 interfaceC6223o20;
        ArrayList arrayList2;
        long j3;
        Z4 z4;
        long j4;
        C3159bo c3159bo;
        long j5;
        int i6;
        int i7;
        double d;
        double d2;
        boolean z2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z3;
        int i14;
        int i15;
        float f;
        boolean z5;
        int i16;
        int i17;
        int i18;
        int i19;
        float i20;
        long j6;
        Y91 y91;
        float f2;
        int i21;
        int i22;
        boolean z6;
        InterfaceC6223o20 interfaceC6223o202;
        ArrayList arrayList3;
        int i23;
        float f3;
        float f4;
        Z4 z42;
        int i24;
        long j7;
        long j8;
        int i25;
        int i26;
        Y4 y42 = this;
        C3029bH1 c3029bH1 = y42.b;
        int i27 = 1;
        if (!c3029bH1.p) {
            c3029bH1.o = j - 10000000000L;
            c3029bH1.p = true;
        }
        c3029bH1.c(y42.p0);
        InterfaceC6223o20 interfaceC6223o203 = y42.N;
        H30 h30 = H30.N;
        if (interfaceC6223o203 == null && (interfaceC6223o203 = g()) == null) {
            return h30;
        }
        int i28 = 2;
        int i29 = i2 / 2;
        if (i29 <= 0) {
            return h30;
        }
        ArrayList arrayList4 = new ArrayList((i29 / 160) + 1);
        long g = y42.b.g(j);
        boolean z7 = false;
        ?? r10 = 0;
        long j9 = 16;
        if (y42.Q) {
            long j10 = g - y42.R;
            if (Math.abs(j10) > 800) {
                y42.R = g;
                y42.S = 0;
                AbstractC6140ni.r(y42.W, 0.0f);
                y42.X = 0;
                y42.i0 = 0;
            } else if (Math.abs(j10) > 16) {
                y42.R += j10;
            }
        } else {
            y42.Q = true;
            y42.R = g;
        }
        y42.j0 = 0.0f;
        int i30 = i;
        int i31 = 0;
        while (i31 < i29) {
            short[] sArr = y42.T;
            int i32 = y42.S;
            sArr[i32] = (short) ((bArr[i30 + 1] << 8) | (bArr[i30] & 255));
            int i33 = i30 + i28;
            long j11 = y42.R + 1;
            y42.R = j11;
            int i34 = i32 + i27;
            y42.S = i34;
            if (i34 == 160) {
                y42.S = r10;
                Z4 z43 = Z4.D;
                if (z43.z) {
                    if (y42.o) {
                        y42.K = j11;
                    }
                    if (y42.e0.k >= z43.q) {
                        long j12 = z43.A * j9;
                        if (j11 - y42.K > j12) {
                            C3029bH1 c3029bH12 = y42.b;
                            if (c3029bH12.r + j12 <= j11) {
                                long j13 = y42.R;
                                if (c3029bH12.z && j13 >= c3029bH12.B) {
                                    c3029bH12.z = r10;
                                }
                                if (y42.J) {
                                    y42.J = r10;
                                    y42.t = Float.NaN;
                                }
                                y42.p++;
                                i3 = i33;
                                i4 = i31;
                                i5 = i29;
                                c = r10;
                                j2 = 16;
                                z = false;
                            }
                        }
                    }
                }
                if (!y42.J) {
                    long j14 = y42.R - 160;
                    y42.J = true;
                    y42.q++;
                    if (!interfaceC6223o203.g()) {
                        d();
                        interfaceC6223o203 = g();
                        if (interfaceC6223o203 == null) {
                            interfaceC6223o203 = null;
                            if (interfaceC6223o203 == null) {
                                return arrayList4;
                            }
                        }
                    }
                    AbstractC6140ni.r(y42.W, 0.0f);
                    y42.X = r10;
                    y42.c0 = r10;
                    y42.i0 = r10;
                    y42.L = z43.B;
                    y42.M = j14;
                    if (interfaceC6223o203 == null) {
                    }
                }
                long j15 = y42.R;
                C3029bH1 c3029bH13 = y42.b;
                if (c3029bH13.z && j15 >= c3029bH13.B) {
                    c3029bH13.z = r10;
                }
                long j16 = 0;
                if (z43.C) {
                    boolean z8 = c3029bH13.z;
                    int i35 = r10;
                    for (int i36 = 160; i35 < i36; i36 = 160) {
                        C6723q20 c6723q20 = y42.v;
                        long j17 = j15;
                        long j18 = (j15 - i36) + i35;
                        float f5 = y42.T[i35] / 32768.0f;
                        float b = y42.b.b(j18);
                        int i37 = y42.O;
                        int i38 = c6723q20.b;
                        int i39 = i33;
                        int i40 = i31;
                        long floorDiv = Math.floorDiv(j18, i38);
                        long j19 = c6723q20.g;
                        if (floorDiv != j19) {
                            i23 = i29;
                            boolean z9 = c6723q20.n;
                            arrayList3 = arrayList4;
                            C7841uW c7841uW = c6723q20.a;
                            interfaceC6223o202 = interfaceC6223o203;
                            if (z9 && floorDiv == j19 + 1 && c6723q20.h == i38) {
                                c6723q20.x = i37;
                                f3 = f5;
                                f4 = b;
                                int i41 = (int) (j19 & 2047);
                                boolean[] zArr = c6723q20.e;
                                if (zArr[(int) ((j19 - 1200) & 2047)]) {
                                    c6723q20.f--;
                                }
                                double d3 = i38;
                                double d4 = c6723q20.j / d3;
                                float log10 = d4 <= 1.0E-10d ? -100.0f : (float) (Math.log10(d4) * 10.0d);
                                z42 = z43;
                                boolean z10 = log10 > -60.0f;
                                c6723q20.c[i41] = log10;
                                double d5 = c6723q20.i / d3;
                                float log102 = d5 <= 1.0E-10d ? -100.0f : (float) (Math.log10(d5) * 10.0d);
                                float[] fArr = c6723q20.d;
                                fArr[i41] = log102;
                                zArr[i41] = z10;
                                if (z10) {
                                    c6723q20.f++;
                                    j8 = floorDiv;
                                    long j20 = c6723q20.g - c6723q20.m;
                                    long[] jArr = c6723q20.y;
                                    if (j20 > 1000) {
                                        if (!c6723q20.s) {
                                            int i42 = 128;
                                            for (int i43 = 0; i43 < 257; i43++) {
                                                if (jArr[i43] > jArr[i42]) {
                                                    i42 = i43;
                                                }
                                            }
                                            if (jArr[i42] != 0) {
                                                i26 = ((i42 - 128) * 8) - c6723q20.x;
                                            }
                                            i26 = 0;
                                            if (c6723q20.t != i26) {
                                                c6723q20.t = i26;
                                            }
                                        }
                                        c6723q20.a(true);
                                    }
                                    c6723q20.s = false;
                                    c6723q20.m = c6723q20.g;
                                    int i44 = c6723q20.t + i37;
                                    if (!Float.isNaN(c6723q20.r)) {
                                        float f6 = i44;
                                        if (Math.abs(c6723q20.r - f6) <= 12.0f) {
                                            int l = BU2.l(AbstractC4078fT0.e(f6 / 8) + 128, 0, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                                            jArr[l] = jArr[l] + 1;
                                        }
                                    }
                                } else {
                                    j8 = floorDiv;
                                }
                                long j21 = c6723q20.g - 400;
                                float f7 = fArr[(int) (j21 & 2047)];
                                if (!z8 && c6723q20.f >= 100 && f7 > -99.0f) {
                                    c6723q20.a.a(f7, c6723q20.c, 2047, j21);
                                    int i45 = c6723q20.q + 1;
                                    c6723q20.q = i45;
                                    if (i45 >= 100) {
                                        c6723q20.q = 0;
                                        float f8 = c7841uW.r;
                                        if (c7841uW.k < 1000 || Float.isNaN(f8)) {
                                            i25 = 0;
                                        } else if (c7841uW.s < 0.5f) {
                                            i25 = 0;
                                        } else {
                                            int e = AbstractC4078fT0.e(f8 - i37);
                                            if (c6723q20.p <= 0 || Math.abs(e - c6723q20.o) > 4) {
                                                c6723q20.p = 1;
                                            } else {
                                                c6723q20.p++;
                                            }
                                            c6723q20.o = e;
                                            if (c6723q20.p >= 8) {
                                                c6723q20.r = f8;
                                                c6723q20.v = f8;
                                                if (Math.abs(e - c6723q20.t) > 12) {
                                                    c6723q20.t = BU2.l(e, (-340) - i37, 790 - i37);
                                                    c6723q20.u++;
                                                }
                                            }
                                            j7 = j8;
                                            i24 = 0;
                                        }
                                        c6723q20.p = i25;
                                        j7 = j8;
                                        i24 = 0;
                                    }
                                }
                                j7 = j8;
                                i24 = 0;
                            } else {
                                f3 = f5;
                                f4 = b;
                                z42 = z43;
                                if (z9) {
                                    c7841uW.b();
                                    i24 = 0;
                                    c6723q20.p = 0;
                                    c6723q20.q = 0;
                                    c6723q20.f = 0;
                                    AbstractC6140ni.u(c6723q20.e);
                                    AbstractC6140ni.r(c6723q20.c, -100.0f);
                                    AbstractC6140ni.r(c6723q20.d, -100.0f);
                                } else {
                                    i24 = 0;
                                }
                                j7 = floorDiv;
                            }
                            c6723q20.g = j7;
                            c6723q20.h = i24;
                            c6723q20.i = 0.0d;
                            c6723q20.j = 0.0d;
                            c6723q20.n = true;
                        } else {
                            interfaceC6223o202 = interfaceC6223o203;
                            arrayList3 = arrayList4;
                            i23 = i29;
                            f3 = f5;
                            f4 = b;
                            z42 = z43;
                        }
                        float f9 = f3 - (c6723q20.k * 0.95f);
                        float f10 = f4 - (c6723q20.l * 0.95f);
                        c6723q20.k = f3;
                        c6723q20.l = f4;
                        c6723q20.i += f9 * f9;
                        c6723q20.j += f10 * f10;
                        c6723q20.h++;
                        i35++;
                        y42 = this;
                        j15 = j17;
                        i31 = i40;
                        i33 = i39;
                        i29 = i23;
                        arrayList4 = arrayList3;
                        interfaceC6223o203 = interfaceC6223o202;
                        z43 = z42;
                    }
                    i3 = i33;
                    i4 = i31;
                    interfaceC6223o20 = interfaceC6223o203;
                    arrayList2 = arrayList4;
                    i5 = i29;
                    j3 = j15;
                    z4 = z43;
                    y4 = y42;
                    y4.w = y4.v.t;
                    y4.x = y4.v.r;
                    y4.y = y4.v.v;
                    j4 = 16;
                    j16 = y4.w * 16;
                } else {
                    i3 = i33;
                    i4 = i31;
                    interfaceC6223o20 = interfaceC6223o203;
                    arrayList2 = arrayList4;
                    i5 = i29;
                    j3 = j15;
                    z4 = z43;
                    j4 = 16;
                    y4 = y42;
                }
                long j22 = 160;
                long j23 = j3 - j22;
                Z4 z44 = z4;
                long j24 = (j23 - (z44.i * j4)) - j16;
                int i46 = 0;
                boolean z11 = false;
                for (int i47 = 160; i46 < i47; i47 = 160) {
                    int l2 = BU2.l(AbstractC4078fT0.e(y4.b.b(i46 + j24) * 32768.0f), -32768, 32767);
                    y4.U[i46] = (short) l2;
                    if (l2 != 0) {
                        z11 = true;
                    }
                    i46++;
                }
                InterfaceC6223o20 interfaceC6223o204 = interfaceC6223o20;
                if (interfaceC6223o204.f(y4.U) && interfaceC6223o204.b(y4.T, y4.V)) {
                    y4.n++;
                    if (z11) {
                        y4.s++;
                    }
                    boolean z12 = y4.L > 0;
                    long c2 = j23 - interfaceC6223o204.c();
                    long max = Math.max(c2, y4.M);
                    long j25 = j22 + c2;
                    if (max < j25) {
                        if (y4.F != max) {
                            y4.E = max;
                        }
                        while (max < j25) {
                            long j26 = j23;
                            long j27 = max % 64000;
                            y4.D[(int) (j27 + ((((j27 ^ 64000) & ((-j27) | j27)) >> 63) & 64000))] = y4.V[(int) (max - c2)];
                            max++;
                            j23 = j26;
                        }
                        j5 = j23;
                        y4.F = j25;
                        long j28 = j25 - 64000;
                        if (y4.E < j28) {
                            y4.E = j28;
                        }
                    } else {
                        j5 = j23;
                    }
                    int i48 = y4.m0 + 1;
                    y4.m0 = i48;
                    if (i48 >= z44.v) {
                        y4.m0 = 0;
                        y4.m = interfaceC6223o204.e();
                        if (!Float.isNaN(z44.x) && y4.n >= z44.y && y4.m > z44.x) {
                            String j29 = AbstractC4244g8.j("too_slow block_us=", AbstractC4078fT0.e(y4.m));
                            if (y4.i == null) {
                                y4.i = j29;
                            }
                            d();
                        } else if (interfaceC6223o204.d(y4.n0)) {
                            y4.l = y4.n0[0];
                            y4.k = y4.n0[1];
                            float f11 = y4.n0[2];
                            if (f11 <= 0.0f) {
                                f11 = Float.NaN;
                            }
                            y4.j = f11;
                            for (i6 = 0; i6 < 160; i6++) {
                                float[] fArr2 = y4.W;
                                int i49 = y4.X;
                                fArr2[i49 & 511] = y4.V[i6] / 32768.0f;
                                y4.X = i49 + 1;
                            }
                            long j30 = (j5 - (y4.O * 16)) - j16;
                            d = 0.0d;
                            for (i7 = 0; i7 < 160; i7++) {
                                float b2 = y4.b.b(i7 + j30);
                                d += b2 * b2;
                            }
                            d2 = 160;
                            long j31 = j3;
                            if (AbstractC7574tR2.i((float) (d / d2)) > z44.m) {
                                y4.l0 = j31;
                            }
                            long j32 = y4.l0;
                            z2 = j32 == Long.MIN_VALUE && j31 - j32 <= ((long) z44.l) * 16;
                            i8 = 0;
                            double d6 = 0.0d;
                            double d7 = 0.0d;
                            for (i9 = 160; i8 < i9; i9 = 160) {
                                double d8 = y4.T[i8] / 32768.0d;
                                double d9 = y4.V[i8] / 32768.0d;
                                d6 += d8 * d8;
                                d7 = (d9 * d9) + d7;
                                i8++;
                            }
                            long floorDiv2 = Math.floorDiv(j31, 160L);
                            int i50 = (int) (511 & floorDiv2);
                            y4.C[i50] = floorDiv2;
                            y4.z[i50] = (float) (d6 / d2);
                            y4.A[i50] = (float) (d7 / d2);
                            y4.B[i50] = (z2 || z12) ? false : true;
                            i10 = 0;
                            while (true) {
                                if (i10 < 320) {
                                    break;
                                }
                                y4.Y[i10] = y4.W[((y4.X - 320) + i10) & 511] * y4.f[i10];
                                i10++;
                            }
                            for (i11 = 320; i11 < 512; i11++) {
                                y4.Y[i11] = 0.0f;
                            }
                            y4.d.a(y4.Y, y4.Z);
                            i12 = y4.c;
                            for (i13 = 0; i13 < i12; i13++) {
                                C5640li c5640li = y4.e;
                                int i51 = ((int[]) c5640li.c)[i13];
                                float f12 = 0.0f;
                                for (int i52 = ((int[]) c5640li.b)[i13]; i52 < i51; i52++) {
                                    f12 += y4.Z[i52];
                                }
                                y4.a0[i13] = f12 * y4.g;
                            }
                            if (!y4.c0) {
                                int i53 = y4.c;
                                for (int i54 = 0; i54 < i53; i54++) {
                                    y4.b0[i54] = y4.a0[i54];
                                }
                                y4.c0 = true;
                            }
                            int i55 = y4.L;
                            z3 = i55 <= 0;
                            if (z3) {
                                y4.L = i55 - 1;
                            }
                            boolean z13 = y4.k0 <= 0 || y4.e0.k < z44.q || z3;
                            float f13 = -200.0f;
                            float f14 = 0.0f;
                            i15 = 0;
                            f = 0.0f;
                            int i56 = 0;
                            for (i14 = y4.c; i15 < i14; i14 = i22) {
                                float f15 = y4.a0[i15];
                                f14 += f15;
                                float[] fArr3 = y4.b0;
                                float f16 = y4.o0;
                                float c3 = AbstractC4244g8.c(1.0f, f16, f15, fArr3[i15] * f16);
                                fArr3[i15] = c3;
                                float i57 = AbstractC7574tR2.i(c3);
                                if (!z3) {
                                    y4.d0.b(i57, i15);
                                }
                                float[] fArr4 = y4.d0.g;
                                float f17 = Float.isNaN(fArr4[i15]) ? i57 : fArr4[i15];
                                float f18 = i57 - f17;
                                if (f18 >= z44.g) {
                                    i56++;
                                    double d10 = f17;
                                    i22 = i14;
                                    z6 = z3;
                                    f = Math.max(0.0f, y4.b0[i15] - ((float) Math.pow(10.0d, d10 / 10.0d))) + f;
                                } else {
                                    i22 = i14;
                                    z6 = z3;
                                }
                                if (f18 > f13) {
                                    f13 = f18;
                                }
                                i15++;
                                z3 = z6;
                            }
                            z5 = z3;
                            z = false;
                            y4.d0.a();
                            if (f > y4.j0) {
                                y4.j0 = f;
                            }
                            float[] fArr5 = y4.g0;
                            int i58 = y4.h0;
                            fArr5[i58] = f14;
                            i16 = y4.f0;
                            y4.h0 = (i58 + 1) % i16;
                            i17 = y4.i0;
                            if (i17 < i16) {
                                y4.i0 = i17 + 1;
                            }
                            i18 = y4.i0;
                            float f19 = 0.0f;
                            for (i19 = 0; i19 < i18; i19++) {
                                f19 += y4.g0[i19];
                            }
                            i20 = AbstractC7574tR2.i(f19 / y4.i0);
                            j6 = y4.l0;
                            if (j6 == Long.MIN_VALUE) {
                                long j33 = j31 - j6;
                                j2 = 16;
                            } else {
                                j2 = 16;
                            }
                            if (!z5) {
                                c = 0;
                                y4.e0.b(i20, 0);
                                y4.e0.a();
                                y91 = y4.e0;
                                if (y91.k > 0) {
                                    float[] fArr6 = y91.g;
                                    f2 = Float.isNaN(fArr6[c]) ? i20 : fArr6[c];
                                } else {
                                    f2 = Float.NaN;
                                }
                                y4.u = f2;
                                float f20 = Float.isNaN(f2) ? Float.NaN : i20 - f2;
                                char c4 = (!Float.isNaN(f20) || f20 < z44.d || (!Float.isNaN(z44.w) && i20 < z44.w)) ? c : (char) 1;
                                if (z2 && (i21 = y4.k0) > 0) {
                                    y4.k0 = i21 - 1;
                                }
                                c3159bo = new C3159bo((62500 * j5) + y4.b.o, c4 != 0 ? i56 : Math.min(i56, 1), f13, z2, z13);
                            }
                            c = 0;
                            y91 = y4.e0;
                            if (y91.k > 0) {
                            }
                            y4.u = f2;
                            if (Float.isNaN(f2)) {
                            }
                            if (Float.isNaN(f20)) {
                            }
                            if (z2) {
                                y4.k0 = i21 - 1;
                            }
                            c3159bo = new C3159bo((62500 * j5) + y4.b.o, c4 != 0 ? i56 : Math.min(i56, 1), f13, z2, z13);
                        }
                    }
                    while (i6 < 160) {
                    }
                    long j302 = (j5 - (y4.O * 16)) - j16;
                    d = 0.0d;
                    while (i7 < 160) {
                    }
                    d2 = 160;
                    long j312 = j3;
                    if (AbstractC7574tR2.i((float) (d / d2)) > z44.m) {
                    }
                    long j322 = y4.l0;
                    if (j322 == Long.MIN_VALUE) {
                    }
                    i8 = 0;
                    double d62 = 0.0d;
                    double d72 = 0.0d;
                    while (i8 < i9) {
                    }
                    long floorDiv22 = Math.floorDiv(j312, 160L);
                    int i502 = (int) (511 & floorDiv22);
                    y4.C[i502] = floorDiv22;
                    y4.z[i502] = (float) (d62 / d2);
                    y4.A[i502] = (float) (d72 / d2);
                    y4.B[i502] = (z2 || z12) ? false : true;
                    i10 = 0;
                    while (true) {
                        if (i10 < 320) {
                        }
                        y4.Y[i10] = y4.W[((y4.X - 320) + i10) & 511] * y4.f[i10];
                        i10++;
                    }
                    while (i11 < 512) {
                    }
                    y4.d.a(y4.Y, y4.Z);
                    i12 = y4.c;
                    while (i13 < i12) {
                    }
                    if (!y4.c0) {
                    }
                    int i552 = y4.L;
                    if (i552 <= 0) {
                    }
                    if (z3) {
                    }
                    if (y4.k0 <= 0) {
                    }
                    float f132 = -200.0f;
                    float f142 = 0.0f;
                    i15 = 0;
                    f = 0.0f;
                    int i562 = 0;
                    while (i15 < i14) {
                    }
                    z5 = z3;
                    z = false;
                    y4.d0.a();
                    if (f > y4.j0) {
                    }
                    float[] fArr52 = y4.g0;
                    int i582 = y4.h0;
                    fArr52[i582] = f142;
                    i16 = y4.f0;
                    y4.h0 = (i582 + 1) % i16;
                    i17 = y4.i0;
                    if (i17 < i16) {
                    }
                    i18 = y4.i0;
                    float f192 = 0.0f;
                    while (i19 < i18) {
                    }
                    i20 = AbstractC7574tR2.i(f192 / y4.i0);
                    j6 = y4.l0;
                    if (j6 == Long.MIN_VALUE) {
                    }
                    if (!z5) {
                    }
                    c = 0;
                    y91 = y4.e0;
                    if (y91.k > 0) {
                    }
                    y4.u = f2;
                    if (Float.isNaN(f2)) {
                    }
                    if (Float.isNaN(f20)) {
                    }
                    if (z2) {
                    }
                    c3159bo = new C3159bo((62500 * j5) + y4.b.o, c4 != 0 ? i562 : Math.min(i562, 1), f132, z2, z13);
                } else {
                    c = 0;
                    j2 = 16;
                    z = false;
                    if (y4.i == null) {
                        y4.i = "canceller refused a frame";
                    }
                    d();
                    c3159bo = null;
                }
                if (c3159bo == null) {
                    return arrayList2;
                }
                arrayList = arrayList2;
                arrayList.add(c3159bo);
                interfaceC6223o203 = interfaceC6223o204;
                arrayList4 = arrayList;
                y42 = y4;
                r10 = c;
                j9 = j2;
                z7 = z;
                i29 = i5;
                i27 = 1;
                i28 = 2;
                i31 = i4 + 1;
                i30 = i3;
            } else {
                i3 = i33;
                i4 = i31;
                i5 = i29;
                z = z7;
                c = r10;
                j2 = j9;
            }
            y4 = y42;
            arrayList = arrayList4;
            arrayList4 = arrayList;
            y42 = y4;
            r10 = c;
            j9 = j2;
            z7 = z;
            i29 = i5;
            i27 = 1;
            i28 = 2;
            i31 = i4 + 1;
            i30 = i3;
        }
        Y4 y43 = y42;
        ArrayList arrayList5 = arrayList4;
        if (!arrayList5.isEmpty()) {
            y43.t = AbstractC7574tR2.i(y43.j0);
        }
        return arrayList5;
    }

    public final InterfaceC6223o20 g() {
        InterfaceC2073Ty interfaceC2073Ty = this.a;
        InterfaceC6223o20 create = interfaceC2073Ty.create(16000);
        if (create != null) {
            create.a(this.P);
            this.N = create;
            return create;
        }
        String unavailable = interfaceC2073Ty.getUnavailable();
        if (unavailable == null) {
            unavailable = "no canceller";
        }
        if (this.i == null) {
            this.i = unavailable;
        }
        d();
        return null;
    }

    public final List h(long j, byte[] bArr, int i, int i2) {
        String str = this.i;
        List list = H30.N;
        if (str != null || this.I) {
            return list;
        }
        if (!this.G.tryLock()) {
            this.r++;
            return list;
        }
        try {
            if (this.I) {
                return list;
            }
            try {
                list = f(j, bArr, i, i2);
            } catch (Throwable th) {
                String concat = "onMic threw ".concat(th.getClass().getSimpleName());
                if (this.i == null) {
                    this.i = concat;
                }
                d();
            }
            if (this.H) {
                this.H = false;
                d();
            }
            this.G.unlock();
            return list;
        } finally {
            if (this.H) {
                this.H = false;
                d();
            }
            this.G.unlock();
        }
    }

    public final void i(long j) {
        boolean z;
        this.I = true;
        if (this.i == null) {
            this.i = "released";
        }
        try {
            z = j <= 0 ? this.G.tryLock() : this.G.tryLock(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            z = false;
        }
        if (z) {
            try {
                d();
                return;
            } finally {
            }
        }
        this.H = true;
        if (this.G.tryLock()) {
            try {
                if (this.H) {
                    this.H = false;
                    d();
                }
            } finally {
            }
        }
    }
}
