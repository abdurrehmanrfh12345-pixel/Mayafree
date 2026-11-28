package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.Arrays;

/* renamed from: pY1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6602pY1 extends AbstractC0472En1 {
    public final float[] e;
    public final int[] f;
    public final float[] g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final float[] k;
    public final float[][] l;
    public final int[] m;
    public final float[][] n;
    public final int[] o;
    public final float[] p;
    public float q;
    public RadialGradient r;
    public int s;
    public float t;
    public float u;

    public C6602pY1() {
        super(EnumC0576Fn1.SHARD);
        int[] iArr;
        this.e = new float[288];
        this.f = new int[384];
        this.g = new float[384];
        this.h = new float[96];
        this.i = new float[96];
        this.j = new float[96];
        this.k = new float[96];
        float[][] fArr = new float[4];
        for (int i = 0; i < 4; i++) {
            fArr[i] = new float[1536];
        }
        this.l = fArr;
        this.m = new int[4];
        float[][] fArr2 = new float[3];
        for (int i2 = 0; i2 < 3; i2++) {
            fArr2[i2] = new float[192];
        }
        this.n = fArr2;
        this.o = new int[3];
        this.p = new float[3];
        this.s = -1;
        this.t = Float.NaN;
        this.u = Float.NaN;
        AbstractC4068fQ2.e(this.e, 96);
        float[] fArr3 = new float[4];
        for (int i3 = 0; i3 < 96; i3++) {
            Arrays.fill(fArr3, 0, 4, Float.MAX_VALUE);
            int i4 = 0;
            while (true) {
                iArr = this.f;
                if (i4 >= 4) {
                    break;
                }
                iArr[(i3 * 4) + i4] = -1;
                i4++;
            }
            for (int i5 = 0; i5 < 96; i5++) {
                if (i3 != i5) {
                    int i6 = i3 * 3;
                    float[] fArr4 = this.e;
                    int i7 = i5 * 3;
                    float f = fArr4[i6] - fArr4[i7];
                    float f2 = fArr4[i6 + 1] - fArr4[i7 + 1];
                    float f3 = fArr4[i6 + 2] - fArr4[i7 + 2];
                    float f4 = (f3 * f3) + (f2 * f2) + (f * f);
                    int i8 = 0;
                    while (true) {
                        if (i8 >= 4) {
                            break;
                        }
                        if (f4 < fArr3[i8]) {
                            int i9 = i8 + 1;
                            if (i9 <= 3) {
                                int i10 = 3;
                                while (true) {
                                    fArr3[i10] = fArr3[i10 - 1];
                                    int i11 = (i3 * 4) + i10;
                                    iArr[i11] = iArr[i11 - 1];
                                    if (i10 == i9) {
                                        break;
                                    } else {
                                        i10--;
                                    }
                                }
                            }
                            fArr3[i8] = f4;
                            iArr[(i3 * 4) + i8] = i5;
                        } else {
                            i8++;
                        }
                    }
                }
            }
            for (int i12 = 0; i12 < 4; i12++) {
                this.g[(i3 * 4) + i12] = (float) Math.sqrt(fArr3[i12]);
            }
        }
    }

    @Override // defpackage.AbstractC0472En1
    public final void c(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float[][] fArr5;
        float[][] fArr6;
        int i;
        float f;
        char c;
        int i2;
        float f2;
        C0056An1 c0056An12 = c0056An1;
        float f3 = c0056An12.f;
        float a = a(c0056An12, c0056An1.d() ? 1.6f : c0056An1.e() ? 1.3f : 1.0f);
        double d = a * 6.2831855f;
        float sin = (float) Math.sin(d);
        float cos = (float) Math.cos(d);
        float f4 = f3;
        double sin2 = ((float) Math.sin(0.37f * r5)) * 0.6f;
        float sin3 = (float) Math.sin(sin2);
        float cos2 = (float) Math.cos(sin2);
        float cos3 = (float) Math.cos(r5 * 0.6f);
        float sin4 = (float) Math.sin(0.43f * r5);
        float sin5 = (float) Math.sin(0.77f * r5);
        int i3 = 0;
        while (true) {
            fArr = this.k;
            fArr2 = this.j;
            fArr3 = this.i;
            fArr4 = this.h;
            if (i3 >= 96) {
                break;
            }
            int i4 = i3 * 3;
            float f5 = AbstractC4068fQ2.f(i3, 5) * 6.2831855f;
            float f6 = sin3;
            float f7 = cos2;
            float sin6 = (0.22f * f4 * ((float) Math.sin((f5 * 0.7f) + (2.3f * r5)))) + (((float) Math.sin((2.1f * f5) + (1.7f * r5))) * 0.033f) + (((float) Math.sin((0.9f * r5) + f5)) * 0.055f) + 1.0f;
            float[] fArr7 = this.e;
            float f8 = fArr7[i4] * sin6;
            float f9 = fArr7[i4 + 1] * sin6;
            float f10 = fArr7[i4 + 2] * sin6;
            float f11 = f8 - cos3;
            float f12 = f9 - sin4;
            float f13 = f10 - sin5;
            fArr[i3] = ((float) Math.sqrt((f13 * f13) + (f12 * f12) + (f11 * f11))) * 0.5f;
            float h = AbstractC4068fQ2.h(f8, f9, f10, sin, cos, f6, f7, this.p);
            float f14 = c0056An1.a;
            float[] fArr8 = this.p;
            float f15 = fArr8[0];
            float f16 = this.q;
            fArr4[i3] = (f15 * f16) + f14;
            fArr3[i3] = (fArr8[1] * f16) + c0056An1.b;
            fArr2[i3] = h;
            i3++;
            c0056An12 = c0056An1;
            sin3 = f6;
            cos2 = f7;
        }
        C0056An1 c0056An13 = c0056An12;
        int l = BU2.l((int) (f4 * 6.0f), 0, 6);
        float f17 = 0.0f;
        int i5 = -14774017;
        if (l != this.s || c0056An13.a != this.t || c0056An13.b != this.u) {
            this.s = l;
            this.t = c0056An13.a;
            this.u = c0056An13.b;
            this.r = new RadialGradient(c0056An13.a, c0056An13.b, (((l / 6.0f) * 0.3f) + 0.9f) * this.q, new int[]{AbstractC4570hQ2.d(c0056An13.g(-16041332), 165), AbstractC4570hQ2.d(c0056An13.g(-14774017), 70), 0}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP);
        }
        int i6 = 96;
        Paint paint = c0160Bn1.a;
        paint.setShader(this.r);
        canvas.drawCircle(c0056An13.a, c0056An13.b, this.q * 1.2f, paint);
        paint.setShader(null);
        int[] iArr = this.m;
        AbstractC6140ni.n(0, iArr);
        float f18 = (0.42f * f4) + 0.34f + (c0056An1.d() ? 0.12f : 0.0f);
        int i7 = 0;
        while (true) {
            fArr5 = this.l;
            if (i7 >= i6) {
                break;
            }
            int i8 = 0;
            int i9 = 4;
            while (i8 < i9) {
                int i10 = (i7 * 4) + i8;
                int i11 = this.f[i10];
                if (i11 >= 0) {
                    if (i11 < i7) {
                        i2 = 1;
                        i8 += i2;
                        i9 = 4;
                        f17 = 0.0f;
                    } else {
                        float f19 = (AbstractC4068fQ2.f(i10, 61) + (((AbstractC4068fQ2.f(i10, 23) * 1.4f) + 0.6f) * a)) - ((int) r2);
                        if (f19 < f17) {
                            f2 = 1.0f;
                            f19 += 1.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        if (f19 <= f18) {
                            int l2 = BU2.l((int) ((((fArr2[i7] + fArr2[i11]) * 0.5f) + f2) * 0.5f * 4), 0, 3);
                            float[] fArr9 = fArr5[l2];
                            int i12 = iArr[l2];
                            int i13 = i12 + 4;
                            if (i13 <= fArr9.length) {
                                fArr9[i12] = fArr4[i7];
                                fArr9[i12 + 1] = fArr3[i7];
                                fArr9[i12 + 2] = fArr4[i11];
                                fArr9[i12 + 3] = fArr3[i11];
                                iArr[l2] = i13;
                            }
                        }
                    }
                }
                i2 = 1;
                i8 += i2;
                i9 = 4;
                f17 = 0.0f;
            }
            i7++;
            i5 = -14774017;
            f17 = 0.0f;
            i6 = 96;
        }
        int g = c0056An13.g(i5);
        int f20 = c0056An13.f(-10499841);
        Paint paint2 = c0160Bn1.c;
        paint2.setShader(null);
        int i14 = 0;
        while (i14 < 4) {
            int i15 = iArr[i14];
            if (i15 != 0) {
                float f21 = i14 / 3.0f;
                paint2.setColor(AbstractC4570hQ2.d(i14 == 3 ? f20 : g, (int) (c0056An1.c() * ((190 * f21 * f21) + 22))));
                paint2.setStrokeWidth(BU2.e(((f21 * 0.01f) + 0.005f) * c0056An13.c, 1.0f));
                canvas.drawLines(fArr5[i14], 0, i15, paint2);
            }
            i14++;
        }
        int[] iArr2 = this.o;
        AbstractC6140ni.n(0, iArr2);
        Paint paint3 = c0160Bn1.e;
        paint3.setShader(null);
        float f22 = (((c0056An1.d() ? 2.2f : c0056An1.e() ? 1.6f : 1.0f) * a) * 1.6f) - ((int) r1);
        if (f22 < 0.0f) {
            f22 += 1.0f;
        }
        float f23 = f22 * 2.2f;
        int a2 = c0056An13.a(-2690817);
        int i16 = 0;
        while (true) {
            fArr6 = this.n;
            if (i16 >= 96) {
                break;
            }
            float f24 = fArr2[i16];
            float k = 1.0f - BU2.k(Math.abs(f23 - fArr[i16]) / 0.3f, 0.0f, 1.0f);
            if (k > 0.05f) {
                f = f4;
                i = i16;
                c0160Bn1.b(canvas, fArr4[i16], fArr3[i16], AbstractC4244g8.q(f, 0.008f, (k * 0.02f) + 0.01f, c0056An13.c), a2, (((f24 + 1.0f) * 0.5f * 0.65f) + 0.35f) * c0056An1.c());
                c = 0;
            } else {
                i = i16;
                f = f4;
                c = 0;
                int l3 = BU2.l((int) ((f24 + 1.0f) * 0.5f * 3.0f), 0, 2);
                float[] fArr10 = fArr6[l3];
                int i17 = iArr2[l3];
                fArr10[i17] = fArr4[i];
                fArr10[i17 + 1] = fArr3[i];
                iArr2[l3] = i17 + 2;
            }
            i16 = i + 1;
            f4 = f;
        }
        int f25 = c0056An13.f(-10499841);
        for (int i18 = 0; i18 < 3; i18++) {
            int i19 = iArr2[i18];
            if (i19 != 0) {
                float f26 = i18 / 2.0f;
                paint3.setColor(AbstractC4570hQ2.d(f25, (int) (c0056An1.c() * ((150 * f26) + 55))));
                paint3.setStrokeWidth(((f26 * 0.011f) + 0.009f) * c0056An13.c);
                canvas.drawPoints(fArr6[i18], 0, i19, paint3);
            }
        }
        AbstractC3066bQ2.f(canvas, c0056An13, c0160Bn1, (c0056An13.c * 0.94f) + c0056An13.b);
    }

    @Override // defpackage.AbstractC0472En1
    public final void d(float f) {
        this.q = f * 0.66f;
        this.s = -1;
    }
}
