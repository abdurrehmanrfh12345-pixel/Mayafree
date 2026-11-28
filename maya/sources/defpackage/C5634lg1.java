package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: lg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5634lg1 extends AbstractC0472En1 {
    public static final float[] s = {0.88f, 0.78f, 0.94f, 0.7f};
    public static final float[] t = {12.0f, -28.0f, 58.0f, -66.0f};
    public static final float[] u = {0.4f, 1.9f, 3.1f, 2.4f};
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[][] i;
    public final int[] j;
    public final float[][] k;
    public final int[] l;
    public final float[] m;
    public float n;
    public RadialGradient o;
    public int p;
    public float q;
    public float r;

    public C5634lg1() {
        super(EnumC0576Fn1.NEURAL_CORE);
        char c;
        this.e = new float[2244];
        this.f = new float[748];
        this.g = new float[748];
        this.h = new float[748];
        float[][] fArr = new float[4];
        for (int i = 0; i < 4; i++) {
            fArr[i] = new float[2992];
        }
        this.i = fArr;
        this.j = new int[4];
        float[][] fArr2 = new float[3];
        for (int i2 = 0; i2 < 3; i2++) {
            fArr2[i2] = new float[108];
        }
        this.k = fArr2;
        this.l = new int[3];
        this.m = new float[3];
        this.p = -1;
        this.q = Float.NaN;
        this.r = Float.NaN;
        for (int i3 = 0; i3 < 22; i3++) {
            float f = (AbstractC4068fQ2.f(i3, 71) - 0.5f) * 2.4f;
            float f2 = AbstractC4068fQ2.f(i3, 137) * 6.2831855f;
            float round = Math.round(f / 0.1963495f) * 0.1963495f;
            float round2 = Math.round(f2 / 0.1963495f) * 0.1963495f;
            boolean z = AbstractC4068fQ2.f(i3, 211) > 0.5f;
            int i4 = 0;
            while (i4 < 34) {
                int i5 = ((i3 * 34) + i4) * 3;
                double d = round;
                double d2 = round2;
                float f3 = round;
                float cos = ((float) Math.cos(d)) * ((float) Math.cos(d2));
                float[] fArr3 = this.e;
                fArr3[i5] = cos;
                float f4 = round2;
                fArr3[i5 + 1] = (float) Math.sin(d);
                fArr3[i5 + 2] = ((float) Math.cos(d)) * ((float) Math.sin(d2));
                z = i4 % 4 == 3 ? !z : z;
                if (z) {
                    round2 = f4 + 0.1963495f;
                    c = 0;
                } else {
                    int i6 = (((i3 * 31) + i4) * 374761393) - 1524392417;
                    int i7 = (i6 ^ (i6 >>> 13)) * 1274126177;
                    c = 0;
                    f3 = BU2.k(((((float) ((i7 ^ (i7 >>> 16)) & Reader.READ_DONE)) / 2.1474836E9f > 0.5f ? 1.0f : -1.0f) * 0.1963495f) + f3, -1.25f, 1.25f);
                    round2 = f4;
                }
                i4++;
                round = f3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0435 A[EDGE_INSN: B:100:0x0435->B:101:0x0435 BREAK  A[LOOP:6: B:76:0x0378->B:93:0x0426], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x047c A[EDGE_INSN: B:111:0x047c->B:112:0x047c BREAK  A[LOOP:7: B:102:0x0440->B:108:0x0477], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x037f  */
    @Override // defpackage.AbstractC0472En1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1) {
        float[] fArr;
        float[] fArr2;
        float[][] fArr3;
        char c;
        float f;
        float f2;
        int i;
        float[][] fArr4;
        Shader shader;
        int i2;
        char c2;
        int i3;
        int i4;
        int i5;
        int i6;
        char c3;
        int i7;
        int i8;
        Paint paint;
        Paint paint2;
        char c4;
        Object obj;
        int[] iArr;
        float f3;
        C0160Bn1 c0160Bn12 = c0160Bn1;
        char c5 = 1;
        float f4 = c0056An1.f;
        float a = a(c0056An1, c0056An1.d() ? 1.7f : c0056An1.e() ? 1.35f : 1.0f);
        float f5 = a * 6.2831855f;
        double d = f5;
        float sin = (float) Math.sin(d);
        float cos = (float) Math.cos(d);
        float q = AbstractC4244g8.q(f4, 0.1f, 1.0f, this.n);
        float[] fArr5 = this.f;
        int length = fArr5.length;
        int i9 = 0;
        while (true) {
            fArr = this.h;
            fArr2 = this.g;
            if (i9 >= length) {
                break;
            }
            int i10 = i9 * 3;
            float[] fArr6 = this.e;
            float f6 = fArr6[i10];
            float f7 = fArr6[i10 + 1];
            float f8 = fArr6[i10 + 2];
            float f9 = (f8 * sin) + (f6 * cos);
            float f10 = (f8 * cos) + ((-f6) * sin);
            float[] fArr7 = this.m;
            fArr7[0] = f9;
            fArr7[c5] = (f7 * 0.9510565f) - (f10 * 0.309017f);
            fArr5[i9] = (f9 * q) + c0056An1.a;
            fArr2[i9] = (fArr7[1] * q) + c0056An1.b;
            fArr[i9] = (f10 * 0.9510565f) + (f7 * 0.309017f);
            i9++;
            c5 = 1;
        }
        int g = c0056An1.g(-30178);
        int f11 = c0056An1.f(-19656);
        int i11 = 0;
        while (i11 < 4) {
            float f12 = i11 % 2 == 1 ? -1.0f : 1.0f;
            float f13 = c0056An1.c * s[i11];
            int i12 = g;
            float e = BU2.e((1.0f - (0.35f * f4)) * Math.abs((float) Math.sin((((i11 * 0.09f) + 0.35f) * f5 * f12) + u[i11])), 0.1f);
            canvas.save();
            Canvas canvas2 = canvas;
            canvas2.rotate((40.0f * a * f12) + t[i11], c0056An1.a, c0056An1.b);
            canvas2.scale(1.0f, e, c0056An1.a, c0056An1.b);
            Paint paint3 = c0160Bn12.b;
            paint3.setShader(null);
            g = i12;
            paint3.setColor(AbstractC4570hQ2.d(g, (int) (c0056An1.c() * ((44 * f4) + 34))));
            paint3.setStrokeWidth(c0056An1.c * 0.01f);
            canvas2.drawCircle(c0056An1.a, c0056An1.b, f13, paint3);
            Paint paint4 = c0160Bn12.d;
            paint4.setShader(null);
            paint4.setStrokeWidth(c0056An1.c * 0.009f);
            int i13 = 0;
            while (i13 < 56) {
                float f14 = f5;
                float f15 = (i13 * 6.2831855f) / 56;
                boolean z = i13 % 6 == 0;
                float f16 = f13 - (c0056An1.c * (z ? 0.045f : 0.02f));
                float f17 = f4;
                paint4.setColor(AbstractC4570hQ2.d(z ? f11 : g, (int) ((z ? 155 : 60) * c0056An1.c())));
                double d2 = f15;
                canvas.drawLine((((float) Math.cos(d2)) * f16) + c0056An1.a, (((float) Math.sin(d2)) * f16) + c0056An1.b, (((float) Math.cos(d2)) * f13) + c0056An1.a, (((float) Math.sin(d2)) * f13) + c0056An1.b, paint4);
                i13++;
                i11 = i11;
                f5 = f14;
                canvas2 = canvas;
                f4 = f17;
                f13 = f13;
                fArr2 = fArr2;
                fArr = fArr;
                f11 = f11;
            }
            canvas.restore();
            i11++;
            c0160Bn12 = c0160Bn1;
            fArr2 = fArr2;
            fArr = fArr;
            f11 = f11;
        }
        float f18 = f4;
        float[] fArr8 = fArr2;
        float[] fArr9 = fArr;
        int[] iArr2 = this.j;
        AbstractC6140ni.n(0, iArr2);
        int i14 = 0;
        while (true) {
            fArr3 = this.i;
            float f19 = 0.5f;
            if (i14 >= 22) {
                break;
            }
            int i15 = i14 * 34;
            int i16 = 0;
            while (i16 < 33) {
                int i17 = i15 + i16;
                int i18 = i17 + 1;
                int l = BU2.l((int) ((((fArr9[i17] + fArr9[i18]) * f19) + 1.0f) * f19 * 4), 0, 3);
                float[] fArr10 = fArr3[l];
                int i19 = iArr2[l];
                fArr10[i19] = fArr5[i17];
                fArr10[i19 + 1] = fArr8[i17];
                fArr10[i19 + 2] = fArr5[i18];
                fArr10[i19 + 3] = fArr8[i18];
                iArr2[l] = i19 + 4;
                i16++;
                f19 = 0.5f;
            }
            i14++;
        }
        int g2 = c0056An1.g(-30178);
        int f20 = c0056An1.f(-19656);
        c0160Bn1.c.setShader(null);
        int i20 = 0;
        while (true) {
            c = 0;
            if (i20 >= 4) {
                break;
            }
            int i21 = iArr2[i20];
            if (i21 != 0) {
                float f21 = i20 / 3.0f;
                Paint paint5 = c0160Bn1.c;
                paint5.setColor(AbstractC4570hQ2.d(i20 == 3 ? f20 : g2, (int) (c0056An1.c() * ((205 * f21 * f21) + 28))));
                paint5.setStrokeWidth(BU2.e(((f21 * 0.013f) + 0.008f) * this.n, 1.0f));
                canvas.drawLines(fArr3[i20], 0, i21, paint5);
            }
            i20++;
        }
        int l2 = BU2.l((int) (f18 * 6.0f), 0, 6);
        float f22 = 0.0f;
        int i22 = -8029;
        if (l2 != this.p || c0056An1.a != this.q || c0056An1.b != this.r) {
            this.p = l2;
            this.q = c0056An1.a;
            this.r = c0056An1.b;
            this.o = new RadialGradient(c0056An1.a, c0056An1.b, (((l2 / 6.0f) * 0.17f) + 0.34f) * this.n, new int[]{AbstractC4570hQ2.d(c0056An1.a(-8029), 235), AbstractC4570hQ2.d(c0056An1.f(-19656), 210), AbstractC4570hQ2.d(c0056An1.g(-30178), 110), 0}, new float[]{0.0f, 0.22f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        }
        Paint paint6 = c0160Bn1.a;
        paint6.setShader(this.o);
        canvas.drawCircle(c0056An1.a, c0056An1.b, this.n * 0.54f, paint6);
        paint6.setShader(null);
        int[] iArr3 = this.l;
        AbstractC6140ni.n(0, iArr3);
        Paint paint7 = c0160Bn1.e;
        paint7.setShader(null);
        if (c0056An1.d()) {
            f2 = 2.5f;
        } else {
            if (!c0056An1.e()) {
                f = 1.0f;
                i = 0;
                while (true) {
                    fArr4 = this.k;
                    if (i < 54) {
                        break;
                    }
                    int length2 = ((i / 22) + (i * 4)) % fArr5.length;
                    float f23 = fArr9[length2];
                    if (f23 >= -0.15f) {
                        float f24 = (AbstractC4068fQ2.f(i, 7) + (a * f)) - ((int) r1);
                        if (f24 < f22) {
                            f3 = 1.0f;
                            f24 += 1.0f;
                        } else {
                            f3 = 1.0f;
                        }
                        float abs = Math.abs(f24 - f22);
                        if (abs > 0.5f) {
                            abs = f3 - abs;
                        }
                        float f25 = abs >= 0.06f ? f22 : f3 - (abs / 0.06f);
                        if (f25 > 0.01f) {
                            obj = null;
                            i8 = i;
                            paint = paint7;
                            iArr = iArr3;
                            paint2 = paint6;
                            c0160Bn1.b(canvas, fArr5[length2], fArr8[length2], AbstractC4244g8.q(f25, 0.024f, 0.016f, this.n), c0056An1.a(i22), c0056An1.c());
                            c4 = 0;
                        } else {
                            i8 = i;
                            paint = paint7;
                            iArr = iArr3;
                            paint2 = paint6;
                            obj = null;
                            c4 = 0;
                            int l3 = BU2.l((int) ((f23 + 1.0f) * 0.5f * 3.0f), 0, 2);
                            float[] fArr11 = fArr4[l3];
                            int i23 = iArr[l3];
                            fArr11[i23] = fArr5[length2];
                            fArr11[i23 + 1] = fArr8[length2];
                            iArr[l3] = i23 + 2;
                        }
                    } else {
                        i8 = i;
                        paint = paint7;
                        paint2 = paint6;
                        c4 = c;
                        obj = null;
                        iArr = iArr3;
                    }
                    paint7 = paint;
                    iArr3 = iArr;
                    paint6 = paint2;
                    f22 = 0.0f;
                    i22 = -8029;
                    c = c4;
                    i = i8 + 1;
                }
                Paint paint8 = paint7;
                int[] iArr4 = iArr3;
                Paint paint9 = paint6;
                shader = null;
                int f26 = c0056An1.f(-19656);
                i2 = 0;
                while (true) {
                    c2 = 29884;
                    if (i2 < 3) {
                        break;
                    }
                    int i24 = iArr4[i2];
                    if (i24 != 0) {
                        float f27 = i2 / 2.0f;
                        paint8.setColor(AbstractC4570hQ2.d(f26, (int) (c0056An1.c() * ((140 * f27) + 60))));
                        paint8.setStrokeWidth(((f27 * 0.015f) + 0.018f) * this.n);
                        canvas.drawPoints(fArr4[i2], 0, i24, paint8);
                    }
                    i2++;
                    shader = null;
                }
                paint9.setShader(shader);
                int a2 = c0056An1.a(-8029);
                int f28 = c0056An1.f(-19656);
                i3 = 0;
                for (i4 = 7; i3 < i4; i4 = 7) {
                    int i25 = (i3 * 5) % 22;
                    int i26 = (374761393 * i3) - 758613327;
                    int i27 = (i26 ^ (i26 >>> 13)) * 1274126177;
                    float f29 = ((i3 * 0.37f) + ((((((i27 ^ (i27 >>> 16)) & Reader.READ_DONE) / 2.1474836E9f) * 1.2f) + 1.4f) * a)) - ((int) r14);
                    if (f29 < 0.0f) {
                        f29 += 1.0f;
                    }
                    int i28 = 34;
                    float f30 = f29 * 34;
                    int i29 = 0;
                    for (int i30 = 5; i29 < i30; i30 = 5) {
                        int i31 = (((((int) f30) - i29) + i28) % i28) + (i25 * 34);
                        float f31 = fArr9[i31];
                        if (f31 >= -0.1f) {
                            float f32 = 1.0f - (i29 / 5.0f);
                            float f33 = (f31 + 1.0f) * 0.5f;
                            i5 = a2;
                            if (i29 == 0) {
                                i6 = f28;
                            } else {
                                a2 = f28;
                                i6 = a2;
                            }
                            i7 = i25;
                            paint9.setColor(AbstractC4570hQ2.d(a2, (int) (c0056An1.c() * AbstractC4244g8.q(f33, 0.6f, 0.4f, 235 * f32 * f32))));
                            c3 = 29884;
                            canvas.drawCircle(fArr5[i31], fArr8[i31], AbstractC4244g8.q(f32, 0.018f, 0.005f, this.n), paint9);
                        } else {
                            i5 = a2;
                            i6 = f28;
                            c3 = c2;
                            i7 = i25;
                        }
                        i29++;
                        c2 = c3;
                        a2 = i5;
                        f28 = i6;
                        i25 = i7;
                        i28 = 34;
                    }
                    i3++;
                }
                AbstractC3066bQ2.f(canvas, c0056An1, c0160Bn1, (c0056An1.c * 0.9f) + c0056An1.b);
            }
            f2 = 1.9f;
        }
        f = f2;
        i = 0;
        while (true) {
            fArr4 = this.k;
            if (i < 54) {
            }
            paint7 = paint;
            iArr3 = iArr;
            paint6 = paint2;
            f22 = 0.0f;
            i22 = -8029;
            c = c4;
            i = i8 + 1;
        }
        Paint paint82 = paint7;
        int[] iArr42 = iArr3;
        Paint paint92 = paint6;
        shader = null;
        int f262 = c0056An1.f(-19656);
        i2 = 0;
        while (true) {
            c2 = 29884;
            if (i2 < 3) {
            }
            i2++;
            shader = null;
        }
        paint92.setShader(shader);
        int a22 = c0056An1.a(-8029);
        int f282 = c0056An1.f(-19656);
        i3 = 0;
        while (i3 < i4) {
        }
        AbstractC3066bQ2.f(canvas, c0056An1, c0160Bn1, (c0056An1.c * 0.9f) + c0056An1.b);
    }

    @Override // defpackage.AbstractC0472En1
    public final void d(float f) {
        this.n = f * 0.58f;
        this.p = -1;
    }
}
