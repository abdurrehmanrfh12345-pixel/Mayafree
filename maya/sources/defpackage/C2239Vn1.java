package defpackage;

import java.util.Arrays;

/* renamed from: Vn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2239Vn1 {
    public static final float[] N;
    public static final int O;
    public static final int[] P;
    public static final int[][] Q;
    public static final int[][] R;
    public static final int[][] S;
    public final float[] A;
    public volatile int B;
    public long C;
    public float D;
    public float E;
    public float F;
    public int G;
    public int H;
    public int I;
    public float J;
    public float K;
    public float L;
    public float M;
    public final C3029bH1 a = new C3029bH1(0, 0, 7);
    public final XE1 b = new XE1(2048);
    public final float[] c;
    public final float[] d;
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final float[] k;
    public final float[] l;
    public int m;
    public int n;
    public long o;
    public int p;
    public long q;
    public final float[] r;
    public final boolean[][] s;
    public final int[] t;
    public int u;
    public int v;
    public final boolean[] w;
    public final float[] x;
    public int y;
    public final float[] z;

    static {
        int log = ((int) ((Math.log(5.714285714285714d) / Math.log(2.0d)) * 48)) + 1;
        float[] fArr = new float[log];
        for (int i = 0; i < log; i++) {
            fArr[i] = (float) (Math.pow(2.0d, i / 48.0d) * 70.0d);
        }
        N = fArr;
        O = (int) (1600.0f / fArr[0]);
        P = new int[log];
        int[][] iArr = new int[log];
        for (int i2 = 0; i2 < log; i2++) {
            iArr[i2] = new int[O];
        }
        Q = iArr;
        int length = N.length;
        int[][] iArr2 = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr2[i3] = new int[O];
        }
        R = iArr2;
        int length2 = N.length;
        int[][] iArr3 = new int[length2];
        for (int i4 = 0; i4 < length2; i4++) {
            iArr3[i4] = new int[O];
        }
        S = iArr3;
        int length3 = N.length;
        for (int i5 = 0; i5 < length3; i5++) {
            float f = N[i5];
            int i6 = 1;
            while (i6 <= O) {
                float f2 = i6;
                float f3 = (f2 + 0.5f) * f;
                if (f3 <= 1600.0f) {
                    int i7 = i6 - 1;
                    Q[i5][i7] = AbstractC4078fT0.e((f2 * f) / 7.8125f);
                    R[i5][i7] = AbstractC4078fT0.e(((f2 - 0.5f) * f) / 7.8125f);
                    S[i5][i7] = AbstractC4078fT0.e(f3 / 7.8125f);
                    i6++;
                }
            }
            P[i5] = i6 - 1;
        }
    }

    public C2239Vn1() {
        float[] fArr = new float[1024];
        for (int i = 0; i < 1024; i++) {
            fArr[i] = 0.5f - (((float) Math.cos((i * 6.283185307179586d) / 1023)) * 0.5f);
        }
        this.c = fArr;
        this.d = new float[2048];
        this.e = new float[1025];
        this.f = new float[210];
        this.g = new float[210];
        this.h = new float[210];
        this.i = new float[210];
        float[] fArr2 = new float[210];
        for (int i2 = 0; i2 < 210; i2++) {
            fArr2[i2] = Float.MAX_VALUE;
        }
        this.j = fArr2;
        this.k = new float[210];
        this.l = new float[1024];
        this.o = Long.MIN_VALUE;
        this.r = new float[31];
        boolean[][] zArr = new boolean[21];
        for (int i3 = 0; i3 < 21; i3++) {
            zArr[i3] = new boolean[210];
        }
        this.s = zArr;
        this.t = new int[210];
        this.w = new boolean[12];
        this.x = new float[12];
        this.z = new float[12];
        this.A = new float[N.length];
        this.B = 79;
        this.C = Long.MIN_VALUE;
    }

    public static void c(float[] fArr, float[] fArr2, float[] fArr3) {
        for (int i = 0; i < 208; i++) {
            fArr2[i] = (float) (Math.log10(fArr[i] + 1.0E-14d) * 10.0d);
        }
        int i2 = 1;
        fArr3[0] = Math.max(fArr2[0], fArr2[1]);
        while (i2 < 207) {
            int i3 = i2 + 1;
            fArr3[i2] = Math.max(fArr2[i2 - 1], Math.max(fArr2[i2], fArr2[i3]));
            i2 = i3;
        }
        fArr3[207] = Math.max(fArr2[206], fArr2[207]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002c, code lost:
    
        if (r11 <= r12) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0074, code lost:
    
        if (r19 > 25.0f) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float[] fArr, boolean z) {
        float[] fArr2;
        float f;
        float[] fArr3 = N;
        int length = fArr3.length;
        float f2 = 0.0f;
        int i = 0;
        while (true) {
            fArr2 = this.A;
            if (i >= length) {
                break;
            }
            if (z) {
                float f3 = this.M;
                if (f3 > 0.0f) {
                    float f4 = this.L;
                    float f5 = fArr3[i];
                    if (f4 > f5 || f5 > f3) {
                        float f6 = 2;
                        float f7 = f4 * f6;
                        float f8 = f6 * f3;
                        if (f7 <= f5) {
                        }
                    }
                    f = 0.0f;
                    fArr2[i] = f;
                    if (f > f2) {
                        f2 = f;
                    }
                    i++;
                }
            }
            int[] iArr = Q[i];
            int i2 = P[i];
            float f9 = 0.0f;
            float f10 = 0.0f;
            float f11 = 0.0f;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                int i7 = iArr[i6];
                if (!z || this.t[i7] <= 0) {
                    float f12 = fArr[i7];
                    float f13 = f12 - ((fArr[R[i][i6]] + fArr[S[i][i6]]) * 0.5f);
                    float f14 = f13 >= -5.0f ? 25.0f : -5.0f;
                    f13 = f14;
                    if (z && f12 < this.k[i7] + 14.0f && f13 > 0.0f) {
                        f13 = 0.0f;
                    }
                    f9 += f13;
                    i3++;
                    if (i6 % 2 == 0) {
                        f10 += f13;
                        i4++;
                    } else {
                        f11 += f13;
                        i5++;
                    }
                }
            }
            if (i3 >= 4) {
                f = f9 / i3;
                if (z) {
                    if (i4 >= 2 && i5 >= 2) {
                        f = Math.min(f, Math.min(f10 / i4, f11 / i5) * 1.5f);
                    }
                }
                fArr2[i] = f;
                if (f > f2) {
                }
                i++;
            }
            f = 0.0f;
            fArr2[i] = f;
            if (f > f2) {
            }
            i++;
        }
        this.J = f2;
        float max = Math.max(f2, 1.0E-6f) * 0.85f;
        int length2 = fArr3.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                i8 = 0;
                break;
            } else if (fArr2[i8] >= max) {
                break;
            } else {
                i8++;
            }
        }
        while (true) {
            int i9 = i8 + 1;
            if (i9 >= fArr3.length || fArr2[i9] <= fArr2[i8]) {
                break;
            } else {
                i8 = i9;
            }
        }
        this.K = fArr3[i8];
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01bc A[EDGE_INSN: B:70:0x01bc->B:71:0x01bc BREAK  A[LOOP:6: B:62:0x01a7->B:68:0x01b9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(byte[] bArr, int i, int i2, long j, boolean z) {
        float[] fArr;
        float f;
        int i3;
        int[] iArr;
        boolean z2;
        float[] fArr2;
        float f2;
        C3029bH1 c3029bH1 = this.a;
        if (!c3029bH1.p) {
            c3029bH1.o = j - 10000000000L;
            c3029bH1.p = true;
        }
        c3029bH1.c(new K(this, 27));
        long g = this.a.g(j);
        long j2 = this.o;
        if (j2 == Long.MIN_VALUE || Math.abs(g - j2) > 80) {
            this.o = g;
            this.n = 0;
            this.p = 0;
            Arrays.fill(this.w, false);
        }
        int i4 = i2 / 2;
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = (i5 * 2) + i;
            int i7 = bArr[i6] & 255;
            byte b = bArr[i6 + 1];
            float[] fArr3 = this.l;
            int i8 = this.m;
            fArr3[i8] = ((b << 8) | i7) / 32768.0f;
            this.m = (i8 + 1) % 1024;
            int i9 = this.n;
            if (i9 < 1024) {
                this.n = i9 + 1;
            }
            this.o++;
            int i10 = this.p + 1;
            this.p = i10;
            if (i10 >= 160) {
                this.p = 0;
                long j3 = this.q + 1;
                this.q = j3;
                if (this.n >= 1024 && (z || j3 % 5 == 0)) {
                    for (int i11 = 0; i11 < 1024; i11++) {
                        this.d[i11] = this.l[(this.m + i11) % 1024] * this.c[i11];
                    }
                    Arrays.fill(this.d, 1024, 2048, 0.0f);
                    this.b.a(this.d, this.e);
                    c(this.e, this.f, this.g);
                    int i12 = 0;
                    while (true) {
                        fArr = this.j;
                        if (i12 >= 208) {
                            break;
                        }
                        float f3 = fArr[i12];
                        float[] fArr4 = this.g;
                        fArr[i12] = f3 == Float.MAX_VALUE ? fArr4[i12] : Math.min(fArr4[i12], f3 + 0.03f);
                        i12++;
                    }
                    for (int i13 = 0; i13 < 208; i13++) {
                        float f4 = fArr[i13];
                        int max = Math.max(0, i13 - 2);
                        int min = Math.min(207, i13 + 2);
                        if (max <= min) {
                            while (true) {
                                float f5 = fArr[max];
                                if (f5 > f4) {
                                    f4 = f5;
                                }
                                if (max != min) {
                                    max++;
                                }
                            }
                        }
                        this.k[i13] = f4;
                    }
                    if (z) {
                        long j4 = ((this.o - ((this.B * 16000) / 1000)) + 800) - 1024;
                        double d = 0.0d;
                        for (int i14 = 0; i14 < 1024; i14++) {
                            d += r9 * r9;
                            this.d[i14] = this.a.b(i14 + j4) * this.c[i14];
                        }
                        Arrays.fill(this.d, 1024, 2048, 0.0f);
                        if (Math.log10((d / 1024) + 1.0E-12d) * 10.0d > -55.0d) {
                            this.b.a(this.d, this.e);
                            c(this.e, this.h, this.i);
                            a(this.i, false);
                            if (this.J >= 8.0f) {
                                f = this.K;
                                int i15 = this.u;
                                float[] fArr5 = this.r;
                                fArr5[i15] = f;
                                this.u = (i15 + 1) % fArr5.length;
                                int i16 = this.v;
                                boolean[][] zArr = this.s;
                                boolean[] zArr2 = zArr[i16];
                                i3 = 0;
                                while (true) {
                                    iArr = this.t;
                                    if (i3 < 208) {
                                        break;
                                    }
                                    if (zArr2[i3]) {
                                        zArr2[i3] = false;
                                        iArr[i3] = iArr[i3] - 1;
                                    }
                                    i3++;
                                }
                                if (f > 0.0f) {
                                    int i17 = 1;
                                    while (true) {
                                        float f6 = i17 * f;
                                        if (f6 > 1800.0f) {
                                            break;
                                        }
                                        float max2 = Math.max(2.0f, 0.035f * (f6 / 7.8125f));
                                        int max3 = Math.max(0, (int) Math.ceil(r12 - max2));
                                        int min2 = Math.min(207, (int) Math.floor(r12 + max2));
                                        if (max3 <= min2) {
                                            while (true) {
                                                if (!zArr2[max3]) {
                                                    zArr2[max3] = true;
                                                    iArr[max3] = iArr[max3] + 1;
                                                }
                                                if (max3 != min2) {
                                                    max3++;
                                                }
                                            }
                                        }
                                        i17++;
                                    }
                                }
                                this.v = (this.v + 1) % zArr.length;
                                float f7 = 0.0f;
                                float f8 = Float.MAX_VALUE;
                                for (float f9 : this.r) {
                                    if (f9 > 0.0f) {
                                        if (f9 < f8) {
                                            f8 = f9;
                                        }
                                        if (f9 > f7) {
                                            f7 = f9;
                                        }
                                    }
                                }
                                this.L = f7 <= 0.0f ? f8 * 0.88f : 0.0f;
                                this.M = f7 > 0.0f ? f7 * 1.12f : 0.0f;
                                a(this.g, true);
                                float f10 = this.J;
                                z2 = f10 < 8.0f;
                                this.D = f10;
                                float f11 = this.K;
                                this.E = f11;
                                float[] fArr6 = this.r;
                                this.F = fArr6[((this.u + fArr6.length) - 6) % fArr6.length];
                                this.G++;
                                if (z2) {
                                    this.H++;
                                }
                                boolean[] zArr3 = this.w;
                                int i18 = this.y;
                                zArr3[i18] = z2;
                                this.x[i18] = f11;
                                this.y = (i18 + 1) % 12;
                                if (!z2) {
                                    int i19 = 0;
                                    int i20 = 0;
                                    while (true) {
                                        fArr2 = this.z;
                                        if (i19 >= 12) {
                                            break;
                                        }
                                        if (this.w[i19]) {
                                            fArr2[i20] = this.x[i19];
                                            i20++;
                                        }
                                        i19++;
                                    }
                                    if (i20 >= 8) {
                                        Arrays.sort(fArr2, 0, i20);
                                        if (i20 % 2 == 1) {
                                            f2 = fArr2[i20 / 2];
                                        } else {
                                            int i21 = i20 / 2;
                                            f2 = 0.5f * (fArr2[i21 - 1] + fArr2[i21]);
                                        }
                                        int i22 = 0;
                                        for (int i23 = 0; i23 < i20; i23++) {
                                            if (Math.abs((fArr2[i23] / f2) - 1.0f) <= 0.12f) {
                                                i22++;
                                            }
                                        }
                                        if (i22 >= 8) {
                                            this.C = (this.o * 62500) + this.a.o;
                                            this.I++;
                                        }
                                    }
                                }
                            }
                        }
                        f = 0.0f;
                        int i152 = this.u;
                        float[] fArr52 = this.r;
                        fArr52[i152] = f;
                        this.u = (i152 + 1) % fArr52.length;
                        int i162 = this.v;
                        boolean[][] zArr4 = this.s;
                        boolean[] zArr22 = zArr4[i162];
                        i3 = 0;
                        while (true) {
                            iArr = this.t;
                            if (i3 < 208) {
                            }
                            i3++;
                        }
                        if (f > 0.0f) {
                        }
                        this.v = (this.v + 1) % zArr4.length;
                        float f72 = 0.0f;
                        float f82 = Float.MAX_VALUE;
                        while (r9 < r6) {
                        }
                        this.L = f72 <= 0.0f ? f82 * 0.88f : 0.0f;
                        this.M = f72 > 0.0f ? f72 * 1.12f : 0.0f;
                        a(this.g, true);
                        float f102 = this.J;
                        if (f102 < 8.0f) {
                        }
                        this.D = f102;
                        float f112 = this.K;
                        this.E = f112;
                        float[] fArr62 = this.r;
                        this.F = fArr62[((this.u + fArr62.length) - 6) % fArr62.length];
                        this.G++;
                        if (z2) {
                        }
                        boolean[] zArr32 = this.w;
                        int i182 = this.y;
                        zArr32[i182] = z2;
                        this.x[i182] = f112;
                        this.y = (i182 + 1) % 12;
                        if (!z2) {
                        }
                    }
                }
            }
        }
        C3029bH1 c3029bH12 = this.a;
        long j5 = this.o;
        if (c3029bH12.z && j5 >= c3029bH12.B) {
            c3029bH12.z = false;
        }
        if (z) {
            return;
        }
        Arrays.fill(this.w, false);
    }
}
