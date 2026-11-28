package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* renamed from: hq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4673hq1 extends AbstractC0472En1 {
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final float[][] h;
    public final int[] i;
    public final float[] j;
    public final float[] k;
    public float l;

    public C4673hq1() {
        super(EnumC0576Fn1.PARTICLE_SWARM);
        this.e = new float[660];
        this.f = new float[220];
        this.g = new float[220];
        float[][] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = new float[440];
        }
        this.h = fArr;
        this.i = new int[3];
        this.j = new float[224];
        this.k = new float[3];
        AbstractC4068fQ2.e(this.e, 220);
        for (int i2 = 0; i2 < 220; i2++) {
            this.f[i2] = (AbstractC4068fQ2.f(i2, 3) * 0.4f) + 0.55f;
            this.g[i2] = AbstractC4068fQ2.f(i2, 17);
        }
    }

    @Override // defpackage.AbstractC0472En1
    public final void c(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1) {
        float[][] fArr;
        float[] fArr2;
        Canvas canvas2;
        C0160Bn1 c0160Bn12;
        C4673hq1 c4673hq1 = this;
        float f = c0056An1.f;
        float a = c4673hq1.a(c0056An1, c0056An1.d() ? 1.5f : 1.0f);
        float f2 = a * 6.2831855f;
        double d = f2;
        float sin = (float) Math.sin(d);
        float cos = (float) Math.cos(d);
        double sin2 = ((float) Math.sin(0.31f * f2)) * 0.42f;
        float sin3 = (float) Math.sin(sin2);
        float cos2 = (float) Math.cos(sin2);
        Paint paint = c0160Bn1.b;
        paint.setShader(null);
        paint.setColor(AbstractC4570hQ2.d(c0056An1.g(c0056An1.k), (int) (c0056An1.c() * ((34 * f) + 26))));
        paint.setStrokeWidth(c0056An1.c * 0.008f);
        float f3 = 0.35f * f;
        canvas.drawCircle(c0056An1.a, c0056An1.b, c4673hq1.l * (f3 + 1.0f), paint);
        int[] iArr = c4673hq1.i;
        AbstractC6140ni.n(0, iArr);
        int i = 0;
        int i2 = 0;
        while (true) {
            fArr = c4673hq1.h;
            fArr2 = c4673hq1.j;
            if (i >= 220) {
                break;
            }
            int i3 = i * 3;
            float f4 = f;
            float f5 = a;
            float sin4 = c4673hq1.l * c4673hq1.f[i] * ((((((float) Math.sin((c4673hq1.g[i] + a) * 6.2831855f * 2.0f)) * 0.45f) + 0.55f) * f3) + 1.0f);
            float[] fArr3 = c4673hq1.e;
            float f6 = fArr3[i3];
            int i4 = i3 + 1;
            float f7 = fArr3[i4];
            int i5 = i3 + 2;
            float f8 = fArr3[i5];
            float f9 = (f8 * sin) + (f6 * cos);
            float f10 = (f8 * cos) + ((-f6) * sin);
            float f11 = (f7 * cos2) - (f10 * sin3);
            float f12 = (f10 * cos2) + (f7 * sin3);
            float f13 = cos;
            float[] fArr4 = c4673hq1.k;
            fArr4[0] = f9;
            fArr4[1] = f11;
            float f14 = (f9 * sin4) + c0056An1.a;
            float f15 = (f11 * sin4) + c0056An1.b;
            int i6 = (int) (3.0f * (f12 + 1.0f) * 0.5f);
            float f16 = sin;
            int l = BU2.l(i6, 0, 2);
            float[] fArr5 = fArr[l];
            int i7 = iArr[l];
            fArr5[i7] = f14;
            fArr5[i7 + 1] = f15;
            iArr[l] = i7 + 2;
            if (i % 18 == 0 && i2 + 16 <= fArr2.length) {
                int i8 = 1;
                while (i8 < 5) {
                    double d2 = f2 - (i8 * 0.055f);
                    int[] iArr2 = iArr;
                    float f17 = f2;
                    float sin5 = (float) Math.sin(d2);
                    float cos3 = (float) Math.cos(d2);
                    float f18 = fArr3[i3];
                    float f19 = fArr3[i4];
                    float f20 = fArr3[i5];
                    float f21 = (f20 * sin5) + (f18 * cos3);
                    float f22 = (f19 * cos2) - (((f20 * cos3) + ((-f18) * sin5)) * sin3);
                    fArr4[0] = f21;
                    fArr4[1] = f22;
                    float f23 = (f21 * sin4) + c0056An1.a;
                    float f24 = c0056An1.b + (f22 * sin4);
                    fArr2[i2] = f14;
                    fArr2[i2 + 1] = f15;
                    int i9 = i2 + 3;
                    fArr2[i2 + 2] = f23;
                    i2 += 4;
                    fArr2[i9] = f24;
                    i8++;
                    f14 = f23;
                    f15 = f24;
                    f2 = f17;
                    iArr = iArr2;
                }
            }
            i++;
            c4673hq1 = this;
            f2 = f2;
            f = f4;
            a = f5;
            cos = f13;
            sin = f16;
            iArr = iArr;
        }
        float f25 = f;
        int[] iArr3 = iArr;
        if (i2 > 0) {
            c0160Bn12 = c0160Bn1;
            Paint paint2 = c0160Bn12.c;
            paint2.setShader(null);
            float f26 = 60;
            paint2.setColor(AbstractC4570hQ2.d(c0056An1.f(c0056An1.l), (int) (c0056An1.c() * ((f26 * f25) + f26))));
            paint2.setStrokeWidth(BU2.e(c0056An1.c * 0.008f, 1.0f));
            canvas2 = canvas;
            canvas2.drawLines(fArr2, 0, i2, paint2);
        } else {
            canvas2 = canvas;
            c0160Bn12 = c0160Bn1;
        }
        Paint paint3 = c0160Bn12.e;
        paint3.setShader(null);
        int i10 = 0;
        while (i10 < 3) {
            int i11 = iArr3[i10];
            if (i11 != 0) {
                float f27 = i10 / 2.0f;
                paint3.setColor(AbstractC4570hQ2.d(i10 == 2 ? AbstractC3567dQ2.b(0.4f, c0056An1.f(c0056An1.l), -1) : c0056An1.g(c0056An1.k), (int) (c0056An1.c() * ((185 * f27) + 70))));
                paint3.setStrokeWidth(((0.3f * f25) + 1.0f) * AbstractC4244g8.q(f27, 0.018f, 0.012f, c0056An1.c));
                canvas2.drawPoints(fArr[i10], 0, i11, paint3);
            }
            i10++;
        }
        c0160Bn1.b(canvas, c0056An1.a, c0056An1.b, AbstractC4244g8.q(f25, 0.025f, 0.03f, c0056An1.c), -1, c0056An1.c());
        AbstractC3066bQ2.f(canvas2, c0056An1, c0160Bn12, (c0056An1.c * 0.92f) + c0056An1.b);
    }

    @Override // defpackage.AbstractC0472En1
    public final void d(float f) {
        this.l = f * 0.72f;
    }
}
