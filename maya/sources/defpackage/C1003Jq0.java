package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;

/* renamed from: Jq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1003Jq0 extends AbstractC0472En1 {
    public static final String[] T = {"NEURAL", "SYS 01", "VOX", "CORE", "LINK", "MEM"};
    public static final float[] U = {0.7f, 2.27f, 3.84f, 5.41f};
    public static final float[] V = {0.5f, 1.0f};
    public static final float[] W;
    public static final float[] X;
    public static final float[] Y;
    public static final float[] Z;
    public static final C6484p5 a0;
    public C0691Gq0 A;
    public C6484p5 B;
    public float[] C;
    public float[] D;
    public float[] E;
    public float[][] F;
    public final int[] G;
    public float[][] H;
    public final int[] I;
    public float[][] J;
    public final int[] K;
    public float[][] L;
    public float[][] M;
    public float[][] N;
    public double O;
    public float P;
    public float Q;
    public final float[] R;
    public float S;
    public final boolean e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public final Path n;
    public final RectF o;
    public final C0899Iq0 p;
    public final RadialGradient[] q;
    public RadialGradient r;
    public RadialGradient s;
    public final float[] t;
    public final float[] u;
    public final float[] v;
    public final float[][] w;
    public final int[] x;
    public final float[] y;
    public final float[] z;

    /* JADX WARN: Type inference failed for: r10v0, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r11v0, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r8v0, types: [float[], java.io.Serializable] */
    static {
        float[] fArr = new float[6];
        for (int i = 0; i < 6; i++) {
            fArr[i] = ((i + 0.5f) / 6) * 6.2831855f;
        }
        W = fArr;
        X = new float[]{0.3667f, 0.7f, 1.0333f};
        float[] fArr2 = new float[4];
        for (int i2 = 0; i2 < 4; i2++) {
            fArr2[i2] = ((i2 + 0.5f) / 4) * 6.2831855f;
        }
        Y = fArr2;
        Z = new float[]{0.7f, 1.3f};
        a0 = new C6484p5(new float[0], new float[0], new int[0], new int[0], new float[0], 8);
    }

    public C1003Jq0(boolean z) {
        super(EnumC0576Fn1.HUD_RED);
        this.e = z;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.BUTT;
        paint2.setStrokeCap(cap);
        this.g = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        this.h = paint3;
        this.i = new Paint(1);
        this.j = new Paint(1);
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        this.k = paint4;
        Paint paint5 = new Paint(1);
        paint5.setTypeface(Typeface.MONOSPACE);
        paint5.setTextAlign(Paint.Align.LEFT);
        this.l = paint5;
        Paint paint6 = new Paint(1);
        paint6.setTypeface(Typeface.DEFAULT_BOLD);
        paint6.setTextAlign(Paint.Align.CENTER);
        paint6.setLetterSpacing(0.12f);
        this.m = paint6;
        Path path = new Path();
        path.addCircle(0.0f, 0.0f, 1.0f, Path.Direction.CW);
        this.n = path;
        this.o = new RectF();
        C0899Iq0 c0899Iq0 = new C0899Iq0();
        c0899Iq0.b = -54724;
        c0899Iq0.c = -29566;
        c0899Iq0.d = -30176;
        c0899Iq0.e = -14286;
        this.p = c0899Iq0;
        this.q = new RadialGradient[11];
        float[] fArr = new float[96];
        for (int i = 0; i < 96; i++) {
            fArr[i] = (float) Math.cos((i * 6.2831855f) / 96);
        }
        this.t = fArr;
        float[] fArr2 = new float[96];
        for (int i2 = 0; i2 < 96; i2++) {
            fArr2[i2] = (float) Math.sin((i2 * 6.2831855f) / 96);
        }
        this.u = fArr2;
        float[] fArr3 = new float[96];
        for (int i3 = 0; i3 < 96; i3++) {
            fArr3[i3] = 0.06f;
        }
        this.v = fArr3;
        float[][] fArr4 = new float[8];
        for (int i4 = 0; i4 < 8; i4++) {
            fArr4[i4] = new float[384];
        }
        this.w = fArr4;
        this.x = new int[8];
        float[] fArr5 = new float[336];
        float[] fArr6 = new float[24];
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < 180; i7++) {
            float f = (i7 * 6.2831855f) / 180;
            if (i7 % 15 == 0) {
                int i8 = i6 + 1;
                double d = f;
                fArr6[i6] = ((float) Math.cos(d)) * 2.077397f;
                i6 += 2;
                fArr6[i8] = ((float) Math.sin(d)) * 2.077397f;
            } else {
                int i9 = i5 + 1;
                double d2 = f;
                fArr5[i5] = ((float) Math.cos(d2)) * 2.05f;
                i5 += 2;
                fArr5[i9] = ((float) Math.sin(d2)) * 2.05f;
            }
        }
        this.y = fArr5;
        this.z = fArr6;
        this.B = a0;
        this.C = new float[0];
        this.D = new float[0];
        this.E = new float[0];
        float[][] fArr7 = new float[4];
        for (int i10 = 0; i10 < 4; i10++) {
            fArr7[i10] = new float[0];
        }
        this.F = fArr7;
        this.G = new int[4];
        float[][] fArr8 = new float[3];
        for (int i11 = 0; i11 < 3; i11++) {
            fArr8[i11] = new float[0];
        }
        this.H = fArr8;
        this.I = new int[3];
        float[][] fArr9 = new float[5];
        for (int i12 = 0; i12 < 5; i12++) {
            fArr9[i12] = new float[0];
        }
        this.J = fArr9;
        this.K = new int[5];
        this.L = new float[0];
        this.M = new float[0];
        this.N = new float[0];
        this.P = -1.0f;
        this.R = new float[3];
    }

    public static int e(float f) {
        return BU2.l((int) (f * 255.0f), 0, 255);
    }

    public static float[][] h(float[] fArr, float[] fArr2, int[] iArr, int[] iArr2) {
        int length = iArr2.length;
        float[][] fArr3 = new float[length];
        for (int i = 0; i < length; i++) {
            fArr3[i] = new float[iArr2[i] * 2];
        }
        int[] iArr3 = new int[iArr2.length];
        int length2 = fArr.length;
        for (int i2 = 0; i2 < length2; i2++) {
            int i3 = iArr[i2];
            float[] fArr4 = fArr3[i3];
            int i4 = iArr3[i3];
            int i5 = i4 + 1;
            iArr3[i3] = i5;
            fArr4[i4] = fArr[i2];
            iArr3[i3] = i4 + 2;
            fArr4[i5] = fArr2[i2];
        }
        return fArr3;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0792 A[EDGE_INSN: B:197:0x0792->B:198:0x0792 BREAK  A[LOOP:16: B:179:0x066f->B:192:0x0744], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x084a A[EDGE_INSN: B:214:0x084a->B:215:0x084a BREAK  A[LOOP:17: B:199:0x07b2->B:211:0x0843], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0a0a  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0aa4  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0bb2  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0bc5  */
    /* JADX WARN: Removed duplicated region for block: B:265:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0bb7  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0407  */
    /* JADX WARN: Type inference failed for: r14v21, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v91, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r7v62, types: [int[], java.io.Serializable] */
    @Override // defpackage.AbstractC0472En1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1) {
        int[] iArr;
        Paint paint;
        float f;
        float f2;
        int i;
        int i2;
        int C;
        float max;
        float c;
        int i3;
        float f3;
        float f4;
        float f5;
        C0691Gq0 c0691Gq0;
        int i4;
        float min;
        float f6;
        Paint paint2;
        float f7;
        float l;
        long floor;
        float f8;
        float f9;
        float f10;
        C0899Iq0 c0899Iq0;
        int[] iArr2;
        int i5;
        float f11;
        float[][] fArr;
        int i6;
        Paint paint3;
        boolean z;
        float f12;
        int i7;
        float f13;
        float f14;
        float f15;
        float f16;
        RadialGradient radialGradient;
        int i8;
        int i9;
        int i10;
        int i11;
        String str;
        Canvas canvas2;
        C0899Iq0 c0899Iq02;
        int i12;
        C0899Iq0 c0899Iq03;
        float f17;
        float[][] fArr2;
        float f18;
        float floor2;
        float f19;
        float f20;
        int[] iArr3;
        float d;
        float d2;
        float d3;
        C1003Jq0 c1003Jq0 = this;
        int[] iArr4 = c1003Jq0.x;
        Paint paint4 = c1003Jq0.f;
        float f21 = c1003Jq0.P;
        float f22 = f21 < 0.0f ? 0.0f : c0056An1.d - f21;
        float f23 = 1.0f;
        if (f22 < 0.0f) {
            f22 += 1.0f;
        }
        c1003Jq0.P = c0056An1.d;
        float k = BU2.k((f22 * c1003Jq0.a.O) / 1000.0f, 0.0f, 0.1f);
        c1003Jq0.O += k;
        float f24 = 60.0f * k;
        C0691Gq0 c0691Gq02 = (!c0056An1.p || c1003Jq0.e) ? C0691Gq0.i : C0691Gq0.h;
        if (c0691Gq02.equals(c1003Jq0.A)) {
            iArr = iArr4;
            paint = paint4;
            f = f24;
            f2 = k;
        } else {
            c1003Jq0.A = c0691Gq02;
            MF2 a = AbstractC9086zU2.a(45549);
            int i13 = c0691Gq02.a;
            int i14 = c0691Gq02.b + i13;
            float[] fArr3 = new float[i14 * 3];
            ?? r14 = new float[i14];
            int i15 = 0;
            while (i15 < i13) {
                float f25 = i15;
                int[] iArr5 = iArr4;
                float f26 = f23 - ((f25 / (i13 - f23)) * 2.0f);
                int i16 = i13;
                Paint paint5 = paint4;
                float sqrt = (float) Math.sqrt(BU2.e(f23 - (f26 * f26), 0.0f));
                float f27 = k;
                double d4 = f25 * 2.399963f;
                float f28 = f24;
                float cos = ((float) Math.cos(d4)) * sqrt;
                float sin = ((float) Math.sin(d4)) * sqrt;
                float d5 = ((a.d() * 0.1f) + 0.93f) * ((((float) Math.sin((cos * 2.1f) + (4.0f * sin))) * 0.05f) + (((float) Math.sin((cos * 3.0f) + 1.3f)) * 0.07f * ((float) Math.cos((f26 * 2.0f) - 0.4f))) + 1.0f);
                int i17 = i15 * 3;
                fArr3[i17] = cos * d5;
                fArr3[i17 + 1] = f26 * d5 * 0.97f;
                fArr3[i17 + 2] = sin * d5;
                r14[i15] = a.d() * 6.2831855f;
                i15++;
                f24 = f28;
                i13 = i16;
                iArr4 = iArr5;
                paint4 = paint5;
                k = f27;
                f23 = 1.0f;
            }
            iArr = iArr4;
            paint = paint4;
            f2 = k;
            int i18 = i13;
            float f29 = f24;
            for (int i19 = i18; i19 < i14; i19++) {
                do {
                    d = (a.d() * 2.0f) - 1.0f;
                    d2 = (a.d() * 2.0f) - 1.0f;
                    d3 = (a.d() * 2.0f) - 1.0f;
                } while ((d3 * d3) + (d2 * d2) + (d * d) > 1.0f);
                float d6 = (a.d() * 0.45f) + 0.35f;
                int i20 = i19 * 3;
                fArr3[i20] = d * d6;
                fArr3[i20 + 1] = d2 * d6;
                fArr3[i20 + 2] = d3 * d6;
                r14[i19] = a.d() * 6.2831855f;
            }
            int i21 = 0;
            int i22 = 0;
            while (true) {
                f20 = c0691Gq02.c;
                if (i21 >= i14) {
                    break;
                }
                int i23 = i21 + 1;
                for (int i24 = i23; i24 < i14; i24++) {
                    if (AbstractC9086zU2.c(i21, i24, fArr3) < f20) {
                        i22++;
                    }
                }
                i21 = i23;
            }
            int[] iArr6 = new int[i22];
            ?? r7 = new int[i22];
            ?? r2 = new float[i22];
            int i25 = 0;
            int i26 = 0;
            while (i25 < i14) {
                int i27 = i25 + 1;
                for (int i28 = i27; i28 < i14; i28++) {
                    if (AbstractC9086zU2.c(i25, i28, fArr3) < f20) {
                        iArr6[i26] = i25;
                        r7[i26] = i28;
                        r2[i26] = a.d() * 6.2831855f;
                        i26++;
                    }
                }
                i25 = i27;
            }
            C6484p5 c6484p5 = new C6484p5(fArr3, r14, iArr6, r7, r2, 8);
            c1003Jq0.B = c6484p5;
            c1003Jq0.C = new float[i14];
            c1003Jq0.D = new float[i14];
            c1003Jq0.E = new float[i14];
            int i29 = 4;
            float[][] fArr4 = new float[4];
            int i30 = 0;
            while (true) {
                iArr3 = (int[]) c6484p5.d;
                if (i30 >= i29) {
                    break;
                }
                fArr4[i30] = new float[iArr3.length * i29];
                i30++;
                i29 = 4;
            }
            c1003Jq0.F = fArr4;
            float[][] fArr5 = new float[3];
            int i31 = 0;
            for (int i32 = 3; i31 < i32; i32 = 3) {
                fArr5[i31] = new float[iArr3.length * 2];
                i31++;
            }
            c1003Jq0.H = fArr5;
            float[][] fArr6 = new float[5];
            int i33 = 0;
            for (int i34 = 5; i33 < i34; i34 = 5) {
                fArr6[i33] = new float[((float[]) c6484p5.c).length * 2];
                i33++;
            }
            c1003Jq0.J = fArr6;
            MF2 a2 = AbstractC9086zU2.a(45550);
            int i35 = c0691Gq02.f;
            float[] fArr7 = new float[i35];
            float[] fArr8 = new float[i35];
            int[] iArr7 = new int[i35];
            int[] iArr8 = new int[8];
            int i36 = 0;
            while (i36 < i35) {
                float sqrt2 = (float) Math.sqrt((a2.d() * 4.3124995f) + 1.21f);
                double d7 = a2.d() * 6.2831855f;
                float f30 = f29;
                fArr7[i36] = ((float) Math.cos(d7)) * sqrt2;
                fArr8[i36] = ((float) Math.sin(d7)) * sqrt2;
                int d8 = (int) (a2.d() * 4);
                if (d8 > 3) {
                    d8 = 3;
                }
                int i37 = (d8 * 2) + (a2.d() < 0.5f ? 0 : 1);
                iArr7[i36] = i37;
                iArr8[i37] = iArr8[i37] + 1;
                i36++;
                f29 = f30;
            }
            f = f29;
            c1003Jq0.L = h(fArr7, fArr8, iArr7, iArr8);
            int i38 = c0691Gq02.e;
            float[] fArr9 = new float[i38];
            float[] fArr10 = new float[i38];
            int[] iArr9 = new int[i38];
            int[] iArr10 = new int[6];
            for (int i39 = 0; i39 < i38; i39++) {
                float f31 = i39;
                float f32 = ((((i39 * 37) % 100) / 100.0f) * 0.1f) + 1.0f;
                double d9 = 2.399f * f31;
                fArr9[i39] = ((float) Math.cos(d9)) * f32;
                fArr10[i39] = ((float) Math.sin(d9)) * f32;
                float f33 = (f31 / 6.2831855f) - ((int) r7);
                if (f33 < 0.0f) {
                    f33 += 1.0f;
                }
                int i40 = (int) (f33 * 6);
                if (i40 > 5) {
                    i40 = 5;
                }
                iArr9[i39] = i40;
                iArr10[i40] = iArr10[i40] + 1;
            }
            c1003Jq0.M = h(fArr9, fArr10, iArr9, iArr10);
            MF2 a3 = AbstractC9086zU2.a(45551);
            int i41 = c0691Gq02.d;
            float[] fArr11 = new float[i41];
            float[] fArr12 = new float[i41];
            int[] iArr11 = new int[i41];
            int[] iArr12 = new int[24];
            int i42 = 0;
            while (i42 < i41) {
                float d10 = a3.d() * 6.2831855f;
                float sqrt3 = (float) Math.sqrt(a3.d());
                float d11 = (a3.d() * 1.2f) + 0.4f;
                float d12 = a3.d() * 6.2831855f;
                float d13 = (a3.d() * 1.0f) + 0.2f;
                double d14 = d10;
                MF2 mf2 = a3;
                int i43 = i41;
                fArr11[i42] = ((float) Math.cos(d14)) * sqrt3;
                fArr12[i42] = ((float) Math.sin(d14)) * sqrt3;
                int l2 = (((BU2.l((int) ((d13 - 0.2f) * 3), 0, 2) * 4) + BU2.l((int) ((d12 / 6.2831855f) * 4), 0, 3)) * 2) + (d11 < 1.0f ? 0 : 1);
                iArr11[i42] = l2;
                iArr12[l2] = iArr12[l2] + 1;
                i42++;
                a3 = mf2;
                i41 = i43;
            }
            c1003Jq0.N = h(fArr11, fArr12, iArr11, iArr12);
        }
        C0795Hq0 c0795Hq0 = c0056An1.s;
        EnumC1719Qn1 enumC1719Qn1 = c0056An1.m;
        C0899Iq0 c0899Iq04 = c1003Jq0.p;
        boolean equals = c0795Hq0.equals((C0795Hq0) c0899Iq04.f);
        RadialGradient[] radialGradientArr = c1003Jq0.q;
        if (!equals || enumC1719Qn1 != ((EnumC1719Qn1) c0899Iq04.g)) {
            c0899Iq04.f = c0795Hq0;
            c0899Iq04.g = enumC1719Qn1;
            if (enumC1719Qn1.a()) {
                EnumC0587Fq0 enumC0587Fq0 = c0795Hq0.a;
                c0899Iq04.b = enumC0587Fq0.O;
                c0899Iq04.c = enumC0587Fq0.P;
                EnumC0587Fq0 enumC0587Fq02 = c0795Hq0.b;
                c0899Iq04.d = enumC0587Fq02.O;
                c0899Iq04.e = enumC0587Fq02.P;
            } else {
                int i44 = enumC1719Qn1.O;
                c0899Iq04.b = i44;
                c0899Iq04.c = AbstractC3567dQ2.b(0.45f, i44, -1);
                c0899Iq04.d = enumC1719Qn1.P;
                c0899Iq04.e = enumC1719Qn1.Q;
            }
            AbstractC6140ni.t(radialGradientArr, null);
            c1003Jq0.r = null;
            c1003Jq0.s = null;
        }
        int C2 = AbstractC8195vw.C(c0056An1.i);
        if (C2 != 0) {
            if (C2 == 1 || C2 == 2) {
                i = 3;
                i2 = 2;
            } else if (C2 == 3) {
                i = 3;
                i2 = 3;
            } else if (C2 == 4) {
                i = 3;
                i2 = 4;
            } else if (C2 != 5) {
                throw new RuntimeException();
            }
            boolean z2 = i2 != i;
            float f34 = c1003Jq0.Q;
            float f35 = c0056An1.e;
            float f36 = c1003Jq0.f(2.2d);
            float k2 = BU2.k(f35, 0.0f, 1.0f);
            C = AbstractC8195vw.C(i2);
            if (C != 0) {
                max = Math.max(k2, 0.03f);
            } else if (C == 1) {
                max = Math.max(k2, (((float) Math.sin(f36)) * 0.06f) + 0.12f);
            } else if (C == 2) {
                max = Math.max(k2, 0.08f);
            } else {
                if (C != 3) {
                    throw new RuntimeException();
                }
                max = Math.max(k2, 0.03f);
            }
            float f37 = f;
            c = AbstractC4244g8.c(max, f34, 1.0f - ((float) Math.pow(1.0f - BU2.k(max > f34 ? 0.35f : 0.08f, 0.0f, 1.0f), BU2.k(f37, 0.0f, 30.0f))), f34);
            c1003Jq0.Q = c;
            float f38 = !c0056An1.g ? 0.72f : c0056An1.i == 6 ? 0.6f : 1.0f;
            for (i3 = 0; i3 < 3; i3++) {
                float[] fArr13 = c1003Jq0.R;
                float f39 = ((z2 ? 0.6f : 0.12f) * f2 * X[i3]) + fArr13[i3];
                if (f39 >= 6.2831855f) {
                    f39 -= ((float) Math.floor(f39 / 6.2831855f)) * 6.2831855f;
                }
                fArr13[i3] = f39;
            }
            f3 = ((!z2 ? 0.9f : 0.35f) * f2) + c1003Jq0.S;
            if (f3 >= 6.2831855f) {
                f3 -= ((float) Math.floor(f3 / 6.2831855f)) * 6.2831855f;
            }
            c1003Jq0.S = f3;
            float f40 = c0056An1.c;
            float f41 = 0.41666666f * f40;
            float f42 = f41 * 0.006849315f;
            float sin2 = (c * 0.06f) + (((float) Math.sin(c1003Jq0.f(1.3d))) * 0.015f) + 1.0f;
            float f43 = f41 * sin2;
            float f44 = c0056An1.a;
            f4 = c0056An1.b;
            int b = c0899Iq04.b(0.8f);
            int i45 = i2;
            f5 = f37;
            float f45 = c1003Jq0.f(1.5d);
            canvas.save();
            canvas.translate(f44, f4);
            canvas.scale(f41, f41);
            c0691Gq0 = c0691Gq02;
            i4 = 0;
            while (i4 < 4) {
                float f46 = f44;
                Paint paint6 = paint;
                paint6.setColor(AbstractC4570hQ2.d(b, e(((((((float) Math.sin(U[i4] + f45)) * 0.5f) + 0.5f) * 0.35f) + 0.25f) * 0.5f * f38)));
                float f47 = f45;
                int i46 = 0;
                while (i46 < 2) {
                    int i47 = b;
                    float[] fArr14 = c1003Jq0.L[(i4 * 2) + i46];
                    if (fArr14.length == 0) {
                        f19 = f42;
                    } else {
                        f19 = f42;
                        paint6.setStrokeWidth(Math.max((V[i46] * 2.0f) * f42, 0.75f) / f41);
                        canvas.drawPoints(fArr14, paint6);
                    }
                    i46++;
                    b = i47;
                    f42 = f19;
                }
                i4++;
                f45 = f47;
                paint = paint6;
                f44 = f46;
            }
            float f48 = f44;
            float f49 = f42;
            Paint paint7 = paint;
            canvas.restore();
            float f50 = f40 * 0.985f;
            min = Math.min(((c * 0.8f) + 2.1f) * f43, f50);
            f6 = 0.9f * f43;
            if (min > f6) {
                paint2 = paint7;
                f7 = f48;
            } else {
                float f51 = 10;
                int l3 = BU2.l(AbstractC4078fT0.e((((f6 / min) - 0.25f) / 0.25f) * f51), 0, 10);
                RadialGradient radialGradient2 = radialGradientArr[l3];
                if (radialGradient2 == null) {
                    int i48 = c0899Iq04.b;
                    paint2 = paint7;
                    radialGradient2 = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{i48, i48, i48 & 16777215}, new float[]{0.0f, ((l3 * 0.25f) / f51) + 0.25f, 1.0f}, Shader.TileMode.CLAMP);
                    radialGradientArr[l3] = radialGradient2;
                } else {
                    paint2 = paint7;
                }
                Paint paint8 = c1003Jq0.j;
                paint8.setShader(radialGradient2);
                paint8.setAlpha(e(((c * 0.35f) + 0.28f) * f38));
                canvas.save();
                f7 = f48;
                canvas.translate(f7, f4);
                canvas.scale(min, min);
                canvas.drawCircle(0.0f, 0.0f, 1.0f, paint8);
                canvas.restore();
                paint8.setShader(null);
            }
            l = BU2.l(c0056An1.s.c, 50, 150) / 100.0f;
            floor = (long) Math.floor(c1003Jq0.O * 8.0d);
            f8 = c1003Jq0.f(2.0d);
            f9 = c1003Jq0.f(5.0d);
            f10 = 1.16f * f43;
            float f52 = f50 - f10;
            c0899Iq0 = c0899Iq04;
            iArr2 = iArr;
            AbstractC6140ni.n(0, iArr2);
            i5 = 0;
            while (true) {
                f11 = f4;
                fArr = c1003Jq0.w;
                if (i5 < 96) {
                    break;
                }
                float f53 = f7;
                int i49 = i45;
                if (i49 == 3) {
                    i45 = i49;
                    floor2 = (Math.max(0.0f, (float) Math.sin((i5 * 0.26f) - f9)) * 0.25f) + 0.1f;
                    fArr2 = fArr;
                    f18 = l;
                    f17 = f9;
                } else {
                    i45 = i49;
                    float sin3 = (((float) Math.sin((i5 * 0.37f) + f8)) * 0.5f) + 0.5f;
                    f17 = f9;
                    fArr2 = fArr;
                    f18 = l;
                    double sin4 = Math.sin(((floor % 1000000) * 78.233d) + (i5 * 12.9898d)) * 43758.5453d;
                    floor2 = (((((float) (sin4 - Math.floor(sin4))) * 1.25f * sin3) + 0.35f) * c) + 0.06f;
                }
                float[] fArr15 = c1003Jq0.v;
                float f54 = fArr15[i5];
                float f55 = f8;
                long j = floor;
                float f56 = c;
                float f57 = f5;
                float c2 = AbstractC4244g8.c(floor2, f54, 1.0f - ((float) Math.pow(1.0f - BU2.k(0.25f, 0.0f, 1.0f), BU2.k(f57, 0.0f, 30.0f))), f54);
                fArr15[i5] = c2;
                float f58 = f41 * c2 * 2.6f * f18;
                if (f52 <= 0.0f || f58 <= 0.0f) {
                    f58 = 0.0f;
                } else {
                    float f59 = f52 * 0.6f;
                    if (f58 > f59) {
                        f58 = ((f52 - f59) * ((float) Math.tanh((f58 - f59) / r4))) + f59;
                    }
                }
                float f60 = f58 + f10;
                int l4 = BU2.l((int) ((c2 / 1.2f) * 8), 0, 7);
                int i50 = iArr2[l4];
                float[] fArr16 = fArr2[l4];
                c1003Jq0 = this;
                float[] fArr17 = c1003Jq0.t;
                fArr16[i50] = fArr17[i5] * f10;
                float[] fArr18 = c1003Jq0.u;
                fArr16[i50 + 1] = fArr18[i5] * f10;
                fArr16[i50 + 2] = fArr17[i5] * f60;
                fArr16[i50 + 3] = fArr18[i5] * f60;
                iArr2[l4] = i50 + 4;
                i5++;
                f5 = f57;
                c = f56;
                f4 = f11;
                f9 = f17;
                f8 = f55;
                f7 = f53;
                l = f18;
                floor = j;
            }
            float f61 = c;
            canvas.save();
            canvas.translate(f7, f11);
            canvas.rotate(c1003Jq0.f(0.05d) * 57.29578f);
            i6 = 0;
            while (true) {
                paint3 = c1003Jq0.h;
                C0691Gq0 c0691Gq03 = c0691Gq0;
                z = c0691Gq03.g;
                if (i6 < 8) {
                    break;
                }
                int i51 = iArr2[i6];
                if (i51 != 0) {
                    float f62 = ((i6 + 0.5f) / 8) * 1.2f;
                    float max2 = Math.max(((f62 * 1.1f) + 1.0f) * f49, 0.75f);
                    if (z) {
                        float min2 = Math.min(1.0f, f62 * 3.0f) * 0.22f * f38;
                        if (min2 > 0.01f) {
                            c0899Iq03 = c0899Iq0;
                            paint3.setColor(AbstractC4570hQ2.d(c0899Iq03.b, e(min2)));
                            paint3.setStrokeWidth((f49 * 6.0f) + max2);
                            canvas.drawLines(fArr[i6], 0, i51, paint3);
                            paint3.setColor(AbstractC4570hQ2.d(c0899Iq03.b(Math.min(1.0f, f62)), e(((Math.min(1.0f, f62 * 2.0f) * 0.65f) + 0.35f) * f38)));
                            paint3.setStrokeWidth(max2);
                            canvas.drawLines(fArr[i6], 0, i51, paint3);
                        }
                    }
                    c0899Iq03 = c0899Iq0;
                    paint3.setColor(AbstractC4570hQ2.d(c0899Iq03.b(Math.min(1.0f, f62)), e(((Math.min(1.0f, f62 * 2.0f) * 0.65f) + 0.35f) * f38)));
                    paint3.setStrokeWidth(max2);
                    canvas.drawLines(fArr[i6], 0, i51, paint3);
                } else {
                    c0899Iq03 = c0899Iq0;
                }
                i6++;
                c0691Gq0 = c0691Gq03;
                c0899Iq0 = c0899Iq03;
            }
            C0899Iq0 c0899Iq05 = c0899Iq0;
            canvas.restore();
            if (c0056An1.s.d) {
                f12 = f11;
                i7 = 0;
                f13 = f43;
                f14 = f49;
                f15 = 0.25f;
                f16 = f7;
            } else {
                canvas.save();
                canvas.translate(f7, f11);
                canvas.rotate(-(c1003Jq0.f(0.08d) * 57.29578f));
                canvas.save();
                f13 = f43;
                canvas.scale(f13, f13);
                int b2 = c0899Iq05.b(0.5f);
                Paint paint9 = paint2;
                paint9.setColor(AbstractC4570hQ2.d(b2, e(f38 * 0.35f)));
                paint9.setStrokeWidth(Math.max(1.8f * f49, 0.75f) / f13);
                canvas.drawPoints(c1003Jq0.y, paint9);
                paint9.setColor(AbstractC4570hQ2.d(b2, e(f38 * 0.75f)));
                paint9.setStrokeWidth(Math.max(3.2f * f49, 0.75f) / f13);
                canvas.drawPoints(c1003Jq0.z, paint9);
                paint3.setColor(AbstractC4570hQ2.d(c0899Iq05.b, e(0.18f * f38)));
                paint3.setStrokeWidth(Math.max(f49, 0.75f) / f13);
                RectF rectF = c1003Jq0.o;
                rectF.set(-1.55f, -1.55f, 1.55f, 1.55f);
                f12 = f11;
                f14 = f49;
                f15 = 0.25f;
                i7 = 0;
                f16 = f7;
                canvas.drawArc(rectF, 11.459156f, 137.50987f, false, paint3);
                canvas.drawArc(rectF, 194.80563f, 143.23944f, false, paint3);
                canvas.restore();
                float f63 = f14 * 9.0f;
                if (f63 >= 5.0f) {
                    Paint paint10 = c1003Jq0.l;
                    paint10.setTextSize(f63);
                    paint10.setColor(AbstractC4570hQ2.d(c0899Iq05.b(0.8f), e(f38 * 0.55f)));
                    float f64 = (10.0f * f14) + (2.05f * f13);
                    float f65 = f14 * 3.0f;
                    int i52 = 0;
                    for (int i53 = 6; i52 < i53; i53 = 6) {
                        canvas.save();
                        canvas.rotate((((i52 * 6.2831855f) / i53) + 0.3f) * 57.29578f);
                        canvas.drawText(T[i52], f64, f65, paint10);
                        canvas.restore();
                        i52++;
                    }
                }
                canvas.restore();
            }
            radialGradient = c1003Jq0.r;
            if (radialGradient == null) {
                int i54 = c0899Iq05.b;
                int i55 = 16777215 & i54;
                radialGradient = new RadialGradient(0.0f, 0.0f, 1.15f, new int[]{i55, i54, i55}, new float[]{0.82608694f, 0.91304344f, 1.0f}, Shader.TileMode.CLAMP);
                c1003Jq0.r = radialGradient;
            }
            Paint paint11 = c1003Jq0.k;
            paint11.setShader(radialGradient);
            paint11.setStrokeWidth(0.1f);
            float f66 = f61 * 0.4f;
            paint11.setAlpha(e(Math.min(1.0f, 0.55f + f66) * f38));
            canvas.save();
            float f67 = f12;
            canvas.translate(f16, f67);
            canvas.scale(f13, f13);
            canvas.drawCircle(0.0f, 0.0f, 1.05f, paint11);
            paint11.setShader(null);
            canvas.rotate(c1003Jq0.f(0.15d) * 57.29578f);
            float f68 = c1003Jq0.f(4.0d);
            Paint paint12 = c1003Jq0.g;
            paint12.setStrokeWidth(Math.max(f14 * 1.3f, 0.75f) / f13);
            i8 = i7;
            for (i9 = 6; i8 < i9; i9 = 6) {
                float[] fArr19 = c1003Jq0.M[i8];
                if (fArr19.length == 0) {
                    c0899Iq02 = c0899Iq05;
                    i12 = 1;
                } else {
                    float sin5 = (((float) Math.sin(W[i8] + f68)) * 0.5f) + 0.5f;
                    c0899Iq02 = c0899Iq05;
                    paint12.setColor(AbstractC4570hQ2.d(c0899Iq02.b((0.73f * sin5) + 1.1f), e(Math.min(1.0f, ((f61 + 0.4f) * sin5 * 0.5f) + f15) * f38)));
                    canvas.drawPoints(fArr19, paint12);
                    i12 = 1;
                }
                i8 += i12;
                c0899Iq05 = c0899Iq02;
            }
            C0899Iq0 c0899Iq06 = c0899Iq05;
            canvas.restore();
            float f69 = f13;
            float f70 = f67;
            Canvas canvas3 = canvas;
            Paint paint13 = paint3;
            float f71 = f16;
            float f72 = f14;
            float f73 = 0.12f;
            float g = g(canvas, f16, f67, f13, f14, f61, i45, sin2, z, f38);
            int b3 = AbstractC3567dQ2.b(0.6f, c0899Iq06.d, -1);
            i10 = i7;
            i11 = 2;
            while (i10 < i11) {
                float f74 = i10;
                float q = AbstractC4244g8.q(f74, f73, 1.35f, g);
                float f75 = ((f74 * 0.1f) + 0.28f) * g;
                canvas.save();
                canvas3.translate(f71, f70);
                canvas3.rotate(i10 == 1 ? -20.053522f : 12.605072f);
                Paint paint14 = paint13;
                paint14.setColor(AbstractC4570hQ2.d(i10 == 1 ? c0899Iq06.b(0.1f) : AbstractC3567dQ2.b(0.8f, c0899Iq06.b, c0899Iq06.d), e(Math.min(1.0f, f66 + 0.35f) * f38)));
                paint14.setStrokeWidth(Math.max((f61 + 1.2f) * f72, 0.75f));
                RectF rectF2 = this.o;
                rectF2.set(-q, -f75, q, f75);
                canvas3.drawOval(rectF2, paint14);
                double f76 = i10 == 1 ? -f(1.3d) : f(0.9d);
                float f77 = f70;
                float cos2 = ((float) Math.cos(f76)) * q;
                float sin6 = ((float) Math.sin(f76)) * f75;
                Paint paint15 = this.i;
                if (z) {
                    paint15.setColor(AbstractC4570hQ2.d(c0899Iq06.b, e(f38 * 0.12f)));
                    canvas2 = canvas;
                    canvas2.drawCircle(cos2, sin6, f72 * 9.6f, paint15);
                    paint15.setColor(AbstractC4570hQ2.d(c0899Iq06.b, e(f38 * 0.3f)));
                    canvas2.drawCircle(cos2, sin6, f72 * 5.6f, paint15);
                } else {
                    canvas2 = canvas;
                }
                paint15.setColor(AbstractC4570hQ2.d(b3, e(f38)));
                canvas2.drawCircle(cos2, sin6, Math.max(f72 * 2.6f, 1.0f), paint15);
                canvas.restore();
                i10++;
                canvas3 = canvas2;
                paint13 = paint14;
                f70 = f77;
                i11 = 2;
                f73 = 0.12f;
            }
            Canvas canvas4 = canvas3;
            float f78 = f70;
            str = !c0056An1.g ? c0056An1.o.g : c0056An1.i == 6 ? c0056An1.o.e : null;
            if (str == null) {
                Paint paint16 = this.m;
                paint16.setTextSize(Math.max(0.17f * f69, 9.0f));
                paint16.setColor(-42386);
                canvas4.drawText(str, f71, (paint16.getTextSize() * 0.35f) + (1.36f * f69) + f78, paint16);
                return;
            }
            return;
        }
        i = 3;
        i2 = 1;
        if (i2 != i) {
        }
        float f342 = c1003Jq0.Q;
        float f352 = c0056An1.e;
        float f362 = c1003Jq0.f(2.2d);
        float k22 = BU2.k(f352, 0.0f, 1.0f);
        C = AbstractC8195vw.C(i2);
        if (C != 0) {
        }
        float f372 = f;
        c = AbstractC4244g8.c(max, f342, 1.0f - ((float) Math.pow(1.0f - BU2.k(max > f342 ? 0.35f : 0.08f, 0.0f, 1.0f), BU2.k(f372, 0.0f, 30.0f))), f342);
        c1003Jq0.Q = c;
        if (!c0056An1.g) {
        }
        while (i3 < 3) {
        }
        f3 = ((!z2 ? 0.9f : 0.35f) * f2) + c1003Jq0.S;
        if (f3 >= 6.2831855f) {
        }
        c1003Jq0.S = f3;
        float f402 = c0056An1.c;
        float f412 = 0.41666666f * f402;
        float f422 = f412 * 0.006849315f;
        float sin22 = (c * 0.06f) + (((float) Math.sin(c1003Jq0.f(1.3d))) * 0.015f) + 1.0f;
        float f432 = f412 * sin22;
        float f442 = c0056An1.a;
        f4 = c0056An1.b;
        int b4 = c0899Iq04.b(0.8f);
        int i452 = i2;
        f5 = f372;
        float f452 = c1003Jq0.f(1.5d);
        canvas.save();
        canvas.translate(f442, f4);
        canvas.scale(f412, f412);
        c0691Gq0 = c0691Gq02;
        i4 = 0;
        while (i4 < 4) {
        }
        float f482 = f442;
        float f492 = f422;
        Paint paint72 = paint;
        canvas.restore();
        float f502 = f402 * 0.985f;
        min = Math.min(((c * 0.8f) + 2.1f) * f432, f502);
        f6 = 0.9f * f432;
        if (min > f6) {
        }
        l = BU2.l(c0056An1.s.c, 50, 150) / 100.0f;
        floor = (long) Math.floor(c1003Jq0.O * 8.0d);
        f8 = c1003Jq0.f(2.0d);
        f9 = c1003Jq0.f(5.0d);
        f10 = 1.16f * f432;
        float f522 = f502 - f10;
        c0899Iq0 = c0899Iq04;
        iArr2 = iArr;
        AbstractC6140ni.n(0, iArr2);
        i5 = 0;
        while (true) {
            f11 = f4;
            fArr = c1003Jq0.w;
            if (i5 < 96) {
            }
            float f602 = f58 + f10;
            int l42 = BU2.l((int) ((c2 / 1.2f) * 8), 0, 7);
            int i502 = iArr2[l42];
            float[] fArr162 = fArr2[l42];
            c1003Jq0 = this;
            float[] fArr172 = c1003Jq0.t;
            fArr162[i502] = fArr172[i5] * f10;
            float[] fArr182 = c1003Jq0.u;
            fArr162[i502 + 1] = fArr182[i5] * f10;
            fArr162[i502 + 2] = fArr172[i5] * f602;
            fArr162[i502 + 3] = fArr182[i5] * f602;
            iArr2[l42] = i502 + 4;
            i5++;
            f5 = f57;
            c = f56;
            f4 = f11;
            f9 = f17;
            f8 = f55;
            f7 = f53;
            l = f18;
            floor = j;
        }
        float f612 = c;
        canvas.save();
        canvas.translate(f7, f11);
        canvas.rotate(c1003Jq0.f(0.05d) * 57.29578f);
        i6 = 0;
        while (true) {
            paint3 = c1003Jq0.h;
            C0691Gq0 c0691Gq032 = c0691Gq0;
            z = c0691Gq032.g;
            if (i6 < 8) {
            }
            i6++;
            c0691Gq0 = c0691Gq032;
            c0899Iq0 = c0899Iq03;
        }
        C0899Iq0 c0899Iq052 = c0899Iq0;
        canvas.restore();
        if (c0056An1.s.d) {
        }
        radialGradient = c1003Jq0.r;
        if (radialGradient == null) {
        }
        Paint paint112 = c1003Jq0.k;
        paint112.setShader(radialGradient);
        paint112.setStrokeWidth(0.1f);
        float f662 = f612 * 0.4f;
        paint112.setAlpha(e(Math.min(1.0f, 0.55f + f662) * f38));
        canvas.save();
        float f672 = f12;
        canvas.translate(f16, f672);
        canvas.scale(f13, f13);
        canvas.drawCircle(0.0f, 0.0f, 1.05f, paint112);
        paint112.setShader(null);
        canvas.rotate(c1003Jq0.f(0.15d) * 57.29578f);
        float f682 = c1003Jq0.f(4.0d);
        Paint paint122 = c1003Jq0.g;
        paint122.setStrokeWidth(Math.max(f14 * 1.3f, 0.75f) / f13);
        i8 = i7;
        while (i8 < i9) {
        }
        C0899Iq0 c0899Iq062 = c0899Iq052;
        canvas.restore();
        float f692 = f13;
        float f702 = f672;
        Canvas canvas32 = canvas;
        Paint paint132 = paint3;
        float f712 = f16;
        float f722 = f14;
        float f732 = 0.12f;
        float g2 = g(canvas, f16, f672, f13, f14, f612, i452, sin22, z, f38);
        int b32 = AbstractC3567dQ2.b(0.6f, c0899Iq062.d, -1);
        i10 = i7;
        i11 = 2;
        while (i10 < i11) {
        }
        Canvas canvas42 = canvas32;
        float f782 = f702;
        if (!c0056An1.g) {
        }
        if (str == null) {
        }
    }

    public final float f(double d) {
        return (float) ((this.O * d) % 6.283185307179586d);
    }

    public final float g(Canvas canvas, float f, float f2, float f3, float f4, float f5, int i, float f6, boolean z, float f7) {
        int i2;
        float f8;
        int i3 = 4;
        int i4 = 3;
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        canvas.clipPath(this.n);
        RadialGradient radialGradient = this.s;
        C0899Iq0 c0899Iq0 = this.p;
        if (radialGradient == null) {
            radialGradient = new RadialGradient(-0.3f, -0.35f, 1.3f, new int[]{AbstractC3567dQ2.b(0.1f, -16777216, c0899Iq0.b), AbstractC3567dQ2.b(0.008f, -16777216, c0899Iq0.b)}, new float[]{0.077f, 1.0f}, Shader.TileMode.CLAMP);
            this.s = radialGradient;
        }
        Paint paint = this.j;
        paint.setShader(radialGradient);
        paint.setAlpha(255);
        canvas.drawCircle(0.0f, 0.0f, 1.0f, paint);
        paint.setShader(null);
        int i5 = 0;
        while (true) {
            float f9 = 0.35f;
            float f10 = 0.45f;
            if (i5 >= i4) {
                break;
            }
            canvas.save();
            canvas.rotate(this.R[i5] * 57.29578f);
            C0899Iq0 c0899Iq02 = c0899Iq0;
            float f11 = (float) (((this.O * 3.0d) * X[i5]) % 6.283185307179586d);
            int i6 = 0;
            while (i6 < i3) {
                float sin = (((float) Math.sin(Y[i6] + f11)) * 0.5f) + 0.5f;
                float min = Math.min(1.0f, (((0.9f * f5) + f10) * sin) + 0.15f);
                Paint paint2 = this.g;
                C0899Iq0 c0899Iq03 = c0899Iq02;
                paint2.setColor(AbstractC4570hQ2.d(c0899Iq03.b((sin * 1.08f) + 0.5f), e(min * f9 * f7)));
                int i7 = 0;
                for (int i8 = 2; i7 < i8; i8 = 2) {
                    float[] fArr = this.N[(((i5 * 4) + i6) * 2) + i7];
                    if (fArr.length != 0) {
                        paint2.setStrokeWidth(Math.max(Z[i7] * f4, 0.75f) / f3);
                        canvas.drawPoints(fArr, paint2);
                    }
                    i7++;
                }
                i6++;
                c0899Iq02 = c0899Iq03;
                i3 = 4;
                f9 = 0.35f;
                f10 = 0.45f;
            }
            canvas.restore();
            i5++;
            c0899Iq0 = c0899Iq02;
            i3 = 4;
            i4 = 3;
        }
        C0899Iq0 c0899Iq04 = c0899Iq0;
        float q = AbstractC4244g8.q((float) Math.sin(f(2.0d)), 0.02f, 1.0f, (0.28f * f5) + 0.62f);
        float cos = (float) Math.cos(this.S);
        float sin2 = (float) Math.sin(this.S);
        float f12 = 0.03f + (f5 * 0.12f);
        float f13 = f(6.0d);
        C6484p5 c6484p5 = this.B;
        float[] fArr2 = (float[]) c6484p5.b;
        float[] fArr3 = (float[]) c6484p5.c;
        int length = fArr3.length;
        int i9 = 0;
        while (i9 < length) {
            int i10 = length;
            float f14 = f13;
            float sin3 = (((float) Math.sin(f13 + fArr3[i9])) * f12) + 1.0f;
            int i11 = i9 * 3;
            fArr3 = fArr3;
            float f15 = f12;
            float f16 = fArr2[i11] * sin3;
            float f17 = fArr2[i11 + 1] * sin3;
            float f18 = fArr2[i11 + 2] * sin3;
            float f19 = (f18 * sin2) + (f16 * cos);
            float f20 = (f18 * cos) + ((-f16) * sin2);
            float f21 = (f17 * 0.9004471f) - (f20 * 0.43496552f);
            float f22 = (f20 * 0.9004471f) + (f17 * 0.43496552f);
            float f23 = 2.6f / (f22 + 2.6f);
            this.C[i9] = f19 * q * f23;
            this.D[i9] = f21 * q * f23;
            this.E[i9] = f22;
            i9++;
            f13 = f14;
            length = i10;
            cos = cos;
            f12 = f15;
        }
        int[] iArr = this.G;
        AbstractC6140ni.n(0, iArr);
        int[] iArr2 = this.I;
        AbstractC6140ni.n(0, iArr2);
        float f24 = 0.92f - (f5 * 0.5f);
        float f25 = f(1.7d);
        float f26 = (float) ((this.O * 1.5d) % 1.0d);
        int[] iArr3 = (int[]) c6484p5.d;
        int length2 = iArr3.length;
        int i12 = 0;
        while (i12 < length2) {
            int i13 = iArr3[i12];
            int i14 = length2;
            int i15 = ((int[]) c6484p5.e)[i12];
            int[] iArr4 = iArr3;
            float[] fArr4 = this.E;
            float[] fArr5 = fArr3;
            float k = BU2.k(0.5f - ((fArr4[i13] + fArr4[i15]) * 0.25f), 0.0f, 1.0f);
            int i16 = (int) (4 * k);
            if (i16 > 3) {
                i16 = 3;
            }
            int i17 = iArr[i16];
            float[] fArr6 = this.F[i16];
            C0899Iq0 c0899Iq05 = c0899Iq04;
            float[] fArr7 = this.C;
            fArr6[i17] = fArr7[i13];
            float[] fArr8 = this.D;
            fArr6[i17 + 1] = fArr8[i13];
            fArr6[i17 + 2] = fArr7[i15];
            fArr6[i17 + 3] = fArr8[i15];
            iArr[i16] = i17 + 4;
            float f27 = ((float[]) c6484p5.f)[i12];
            C6484p5 c6484p52 = c6484p5;
            float f28 = f25;
            if (((float) Math.sin((3.0f * f27) + f25)) > f24) {
                float f29 = (f27 + f26) - ((int) r2);
                if (f29 < 0.0f) {
                    f29 += 1.0f;
                }
                int i18 = (int) (k * 3);
                if (i18 > 2) {
                    i18 = 2;
                }
                int i19 = iArr2[i18];
                float[] fArr9 = this.H[i18];
                float[] fArr10 = this.C;
                float f30 = fArr10[i13];
                fArr9[i19] = AbstractC4244g8.c(fArr10[i15], f30, f29, f30);
                float[] fArr11 = this.D;
                f8 = f24;
                float f31 = fArr11[i13];
                fArr9[i19 + 1] = AbstractC4244g8.c(fArr11[i15], f31, f29, f31);
                iArr2[i18] = i19 + 2;
            } else {
                f8 = f24;
            }
            i12++;
            c6484p5 = c6484p52;
            f25 = f28;
            length2 = i14;
            iArr3 = iArr4;
            fArr3 = fArr5;
            c0899Iq04 = c0899Iq05;
            f24 = f8;
        }
        float[] fArr12 = fArr3;
        C0899Iq0 c0899Iq06 = c0899Iq04;
        Paint paint3 = this.h;
        paint3.setStrokeWidth(Math.max(0.8f * f4, 0.75f) / f3);
        float f32 = 0.7f * f5;
        int i20 = c0899Iq06.d;
        int i21 = c0899Iq06.e;
        int b = f32 <= 1.0f ? AbstractC3567dQ2.b(f32, i20, i21) : AbstractC3567dQ2.b(f32 - 1.0f, i21, -1);
        for (int i22 = 0; i22 < 4; i22++) {
            int i23 = iArr[i22];
            if (i23 != 0) {
                paint3.setColor(AbstractC4570hQ2.d(b, e(((f5 * 0.6f) + 0.6f) * ((((i22 + 0.5f) / 4) * 0.45f) + 0.12f) * f7)));
                canvas.drawLines(this.F[i22], 0, i23, paint3);
            }
        }
        Paint paint4 = this.f;
        paint4.setStrokeWidth(Math.max(2.8f * f4, 0.75f) / f3);
        int b2 = AbstractC3567dQ2.b(0.45000005f, c0899Iq06.e, -1);
        for (int i24 = 0; i24 < 3; i24++) {
            int i25 = iArr2[i24];
            if (i25 != 0) {
                paint4.setColor(AbstractC4570hQ2.d(b2, e(((((i24 + 0.5f) / 3) * 0.5f) + 0.5f) * f7)));
                canvas.drawPoints(this.H[i24], 0, i25, paint4);
            }
        }
        int[] iArr5 = this.K;
        AbstractC6140ni.n(0, iArr5);
        int length3 = fArr12.length;
        int i26 = 0;
        while (true) {
            if (i26 >= length3) {
                break;
            }
            int k2 = (int) (BU2.k(0.5f - (this.E[i26] * 0.5f), 0.0f, 1.0f) * 5);
            if (k2 > 4) {
                k2 = 4;
            }
            int i27 = iArr5[k2];
            float[] fArr13 = this.J[k2];
            fArr13[i27] = this.C[i26];
            fArr13[i27 + 1] = this.D[i26];
            iArr5[k2] = i27 + 2;
            i26++;
        }
        int i28 = 0;
        for (i2 = 5; i28 < i2; i2 = 5) {
            int i29 = iArr5[i28];
            if (i29 != 0) {
                float f33 = (i28 + 0.5f) / i2;
                float q2 = AbstractC4244g8.q(f5, 1.4f, (1.6f * f33) + 1.0f, f4);
                if (z) {
                    paint4.setColor(AbstractC4570hQ2.d(c0899Iq06.d, e(0.22f * f33 * f7)));
                    paint4.setStrokeWidth(((((5.0f * f4) * f33) + q2) * 2.0f) / f3);
                    canvas.drawPoints(this.J[i28], 0, i29, paint4);
                }
                int i30 = c0899Iq06.d;
                int i31 = c0899Iq06.e;
                paint4.setColor(AbstractC4570hQ2.d(f33 <= 1.0f ? AbstractC3567dQ2.b(f33, i30, i31) : AbstractC3567dQ2.b(f33 - 1.0f, i31, -1), e(((f33 * 0.6f) + 0.35f) * f7)));
                paint4.setStrokeWidth(Math.max(q2 * 2.0f, 0.75f) / f3);
                canvas.drawPoints(this.J[i28], 0, i29, paint4);
            }
            i28++;
        }
        int i32 = 0;
        if (i != 4) {
            Paint paint5 = this.i;
            paint5.setColor(AbstractC4570hQ2.d(c0899Iq06.b, e(((i == 1 ? 0.0f : 0.05f) + 0.04f) * f7)));
            float max = Math.max(f4 * 2.0f, 0.75f) / f3;
            while (i32 < 6) {
                int i33 = i32 + 1;
                float f34 = ((float) ((((i32 * 97.0d) + ((this.O * 40.0d) * i33)) / (f6 * 146.0d)) % 2.0d)) - 1.0f;
                canvas.drawRect(-1.0f, f34, 1.0f, f34 + max, paint5);
                i32 = i33;
            }
        }
        canvas.restore();
        return q * f3;
    }
}
