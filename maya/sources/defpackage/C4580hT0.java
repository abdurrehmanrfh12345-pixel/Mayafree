package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* renamed from: hT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4580hT0 extends AbstractC0472En1 {
    public static final float[] q = {0.94f, 0.82f, 0.7f};
    public static final float[] r = {18.0f, -34.0f, 62.0f};
    public static final float[] s = {0.3f, 2.1f, 4.0f};
    public static final float[] t = {20.0f, 140.0f, 260.0f};
    public static final float[] u = {214.0f, 168.0f, 122.0f};
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[][] i;
    public final int[] j;
    public final float[] k;
    public float l;
    public RadialGradient m;
    public int n;
    public float o;
    public float p;

    public C4580hT0() {
        super(EnumC0576Fn1.MAYA_2047);
        this.e = new float[780];
        this.f = new float[1040];
        this.g = new float[1040];
        this.h = new float[450];
        float[][] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = new float[300];
        }
        this.i = fArr;
        this.j = new int[3];
        this.k = new float[3];
        this.n = -1;
        this.o = Float.NaN;
        this.p = Float.NaN;
        for (int i2 = 0; i2 < 260; i2++) {
            float f = (i2 / 260.0f) * 6.2831855f;
            float f2 = 7.0f * f;
            int i3 = i2 * 3;
            double sin = ((float) Math.sin(f)) * 1.15f;
            double d = f2;
            this.e[i3] = ((float) Math.cos(sin)) * ((float) Math.cos(d));
            this.e[i3 + 1] = (float) Math.sin(sin);
            this.e[i3 + 2] = ((float) Math.cos(sin)) * ((float) Math.sin(d));
        }
        AbstractC4068fQ2.e(this.h, 150);
    }

    @Override // defpackage.AbstractC0472En1
    public final void c(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1) {
        float[] fArr;
        float[][] fArr2;
        float f;
        float[] fArr3;
        float[] fArr4;
        float f2;
        float f3;
        int[] iArr;
        C4580hT0 c4580hT0 = this;
        float f4 = c0056An1.f;
        float sin = (((float) Math.sin(r1 * 6.2831855f)) * 0.035f) + c4580hT0.a(c0056An1, c0056An1.d() ? 1.5f : c0056An1.e() ? 1.2f : 0.85f);
        float f5 = sin * 6.2831855f;
        double d = f5;
        float sin2 = (float) Math.sin(d);
        float cos = (float) Math.cos(d);
        double sin3 = ((float) Math.sin(0.41f * f5)) * 0.42f;
        float f6 = cos;
        float sin4 = (float) Math.sin(sin3);
        float cos2 = (float) Math.cos(sin3);
        int l = BU2.l((int) (f4 * 6.0f), 0, 6);
        float f7 = 0.0f;
        int i = 150;
        if (l != c4580hT0.n || c0056An1.a != c4580hT0.o || c0056An1.b != c4580hT0.p) {
            c4580hT0.n = l;
            c4580hT0.o = c0056An1.a;
            c4580hT0.p = c0056An1.b;
            float f8 = c0056An1.a;
            float f9 = c4580hT0.l;
            c4580hT0.m = new RadialGradient(f8 - (0.16f * f9), c0056An1.b - (f9 * 0.2f), (((l / 6.0f) * 0.3f) + 1.05f) * f9, new int[]{AbstractC4570hQ2.d(c0056An1.a(-1378561), 150), AbstractC4570hQ2.d(c0056An1.f(-14030873), 96), AbstractC4570hQ2.d(c0056An1.g(-9675545), 52), 0}, new float[]{0.0f, 0.26f, 0.58f, 1.0f}, Shader.TileMode.CLAMP);
        }
        Paint paint = c0160Bn1.a;
        paint.setShader(c4580hT0.m);
        canvas.drawCircle(c0056An1.a, c0056An1.b, c0056An1.c * 0.98f, paint);
        paint.setShader(null);
        int[] iArr2 = c4580hT0.j;
        AbstractC6140ni.n(0, iArr2);
        int i2 = 0;
        while (true) {
            fArr = c4580hT0.k;
            fArr2 = c4580hT0.i;
            if (i2 >= i) {
                break;
            }
            int i3 = i2 * 3;
            float sin5 = (f4 * 0.2f * ((float) Math.sin((1.6f * f5) + (AbstractC4068fQ2.f(i2, 13) * 6.2831855f)))) + (AbstractC4068fQ2.f(i2, 29) * 0.42f) + 1.1f;
            float[] fArr5 = c4580hT0.h;
            float f10 = cos2;
            int l2 = BU2.l((int) ((AbstractC4068fQ2.h(fArr5[i3], fArr5[i3 + 1], fArr5[i3 + 2], sin2, f6, sin4, cos2, c4580hT0.k) + 1.0f) * 0.5f * 3.0f), 0, 2);
            float[] fArr6 = fArr2[l2];
            int i4 = iArr2[l2];
            float f11 = sin4;
            float f12 = c0056An1.a;
            float f13 = fArr[0];
            float f14 = c4580hT0.l;
            fArr6[i4] = (f13 * f14 * sin5) + f12;
            fArr6[i4 + 1] = (fArr[1] * f14 * sin5) + c0056An1.b;
            iArr2[l2] = i4 + 2;
            i2++;
            cos2 = f10;
            sin4 = f11;
            i = 150;
        }
        float f15 = cos2;
        float f16 = sin4;
        float f17 = 0.42f;
        Paint paint2 = c0160Bn1.e;
        paint2.setShader(null);
        int i5 = 0;
        while (i5 < 3) {
            int i6 = iArr2[i5];
            if (i6 != 0) {
                float f18 = i5 / 2.0f;
                iArr = iArr2;
                paint2.setColor(AbstractC4570hQ2.d(i5 == 2 ? c0056An1.f(-14030873) : c0056An1.g(-9675545), (int) (c0056An1.c() * ((130 * f18) + 40))));
                paint2.setStrokeWidth(((f4 * 0.3f) + 1.0f) * AbstractC4244g8.q(f18, 0.01f, 0.005f, c0056An1.c));
                canvas.drawPoints(fArr2[i5], 0, i6, paint2);
            } else {
                iArr = iArr2;
            }
            i5++;
            iArr2 = iArr;
        }
        int i7 = 1;
        int g = c0056An1.g(-9675545);
        int f19 = c0056An1.f(-14030873);
        int i8 = 0;
        while (true) {
            f = 0.1f;
            if (i8 >= 3) {
                break;
            }
            float f20 = i8 == i7 ? -1.0f : 1.0f;
            float f21 = q[i8] * c0056An1.c;
            float e = BU2.e((Math.abs((float) Math.sin((((i8 * 0.1f) + 0.28f) * f5 * f20) + s[i8])) * 0.92f) + 0.08f, 0.12f);
            canvas.save();
            canvas.rotate((55.0f * sin * f20) + r[i8], c0056An1.a, c0056An1.b);
            canvas.scale(1.0f, e, c0056An1.a, c0056An1.b);
            RectF rectF = c0160Bn1.j;
            float f22 = c0056An1.a;
            float f23 = c0056An1.b;
            rectF.set(f22 - f21, f23 - f21, f22 + f21, f23 + f21);
            float f24 = c0056An1.a;
            float f25 = c0056An1.b;
            float[] fArr7 = t;
            float f26 = fArr7[i8];
            float[] fArr8 = u;
            float f27 = fArr8[i8];
            int i9 = i8 == 0 ? f19 : g;
            int i10 = i8;
            float f28 = f17;
            c0160Bn1.a(canvas, f24, f25, f21, f26, f27, i9, c0056An1.c * 0.011f, AbstractC4244g8.q(f4, 0.3f, 0.7f, c0056An1.c()));
            c0160Bn1.a(canvas, c0056An1.a, c0056An1.b, f21, fArr7[i10] + 180.0f, fArr8[i10] * f28, g, c0056An1.c * 0.007f, c0056An1.c() * 0.55f);
            canvas.restore();
            i8 = i10 + 1;
            f17 = f28;
            i7 = 1;
            paint = paint;
            fArr = fArr;
            sin2 = sin2;
            f5 = f5;
            f4 = f4;
            f6 = f6;
            f16 = f16;
        }
        float f29 = sin2;
        float f30 = f5;
        float[] fArr9 = fArr;
        float f31 = f4;
        int i11 = i7;
        float f32 = f16;
        float f33 = f6;
        Paint paint3 = paint;
        float f34 = f17;
        float f35 = 0.0f;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            fArr3 = c4580hT0.f;
            fArr4 = c4580hT0.g;
            if (i13 >= 260) {
                break;
            }
            int i16 = i13 * 3;
            float[] fArr10 = c4580hT0.e;
            float f36 = fArr10[i16];
            float f37 = fArr10[i16 + 1];
            float f38 = fArr10[i16 + 2];
            float f39 = (f38 * f29) + (f36 * f33);
            float f40 = (f38 * f33) + ((-f36) * f29);
            float f41 = (f37 * f15) - (f40 * f32);
            float f42 = (f40 * f15) + (f37 * f32);
            fArr9[0] = f39;
            fArr9[i11] = f41;
            if (f42 < -0.05f) {
                f3 = f34;
                f2 = f31;
                i15 = 0;
            } else {
                float f43 = (i13 / 260.0f) * 6.2831855f;
                f2 = f31;
                float abs = ((Math.abs((((float) Math.sin((1.4f * f30) + (f43 * 11.0f))) * 0.22f) + (((float) Math.sin((f43 * 6.0f) - (2.2f * f30))) * 0.35f)) * 0.55f) + 0.45f) * ((0.9f * f2) + f);
                float f44 = c0056An1.a;
                float f45 = fArr9[0];
                float f46 = c4580hT0.l;
                float f47 = (f45 * f46) + f44;
                float f48 = c0056An1.b;
                float f49 = fArr9[i11];
                float f50 = (f49 * f46) + f48;
                f3 = 0.42f;
                float q2 = AbstractC4244g8.q(abs, 0.42f, 1.0f, f46);
                float f51 = (f45 * q2) + f44;
                float f52 = (f49 * q2) + f48;
                fArr3[i14] = f47;
                fArr3[i14 + 1] = f50;
                int i17 = i14 + 3;
                fArr3[i14 + 2] = f51;
                i14 += 4;
                fArr3[i17] = f52;
                if (i15 != 0) {
                    fArr4[i12] = f7;
                    fArr4[i12 + 1] = f35;
                    int i18 = i12 + 3;
                    fArr4[i12 + 2] = f51;
                    i12 += 4;
                    fArr4[i18] = f52;
                }
                f7 = f51;
                i15 = i11;
                f35 = f52;
            }
            i13++;
            f31 = f2;
            f = 0.1f;
            f34 = f3;
            c4580hT0 = this;
        }
        float f53 = f31;
        Paint paint4 = c0160Bn1.c;
        paint4.setShader(null);
        float f54 = 70;
        paint4.setColor(AbstractC4570hQ2.d(c0056An1.g(-9675545), (int) (c0056An1.c() * ((90 * f53) + f54))));
        paint4.setStrokeWidth(BU2.e(c0056An1.c * 0.011f, 1.0f));
        if (i14 > 0) {
            canvas.drawLines(fArr3, 0, i14, paint4);
        }
        paint4.setColor(AbstractC4570hQ2.d(c0056An1.f(-14030873), (int) (c0056An1.c() * ((100 * f53) + 150))));
        paint4.setStrokeWidth(BU2.e(c0056An1.c * 0.013f, 1.2f));
        if (i12 > 0) {
            canvas.drawLines(fArr4, 0, i12, paint4);
        }
        paint4.setColor(AbstractC4570hQ2.d(-49730, (int) (c0056An1.c() * f54)));
        paint4.setStrokeWidth(BU2.e(c0056An1.c * 0.007f, 1.0f));
        canvas.save();
        float f55 = c0056An1.c;
        canvas.translate(f55 * 0.01f, (-f55) * 0.006f);
        if (i12 > 0) {
            canvas.drawLines(fArr4, 0, i12, paint4);
        }
        canvas.restore();
        float q3 = AbstractC4244g8.q(f53, 0.1f, 0.3f, this.l);
        paint3.setShader(null);
        paint3.setColor(AbstractC4570hQ2.d(c0056An1.g(-15459784), (int) (c0056An1.c() * 215)));
        canvas.drawCircle(c0056An1.a, c0056An1.b, q3, paint3);
        Paint paint5 = c0160Bn1.b;
        paint5.setShader(null);
        paint5.setStrokeWidth(c0056An1.c * 0.008f);
        paint5.setColor(AbstractC4570hQ2.d(-49730, (int) (c0056An1.c() * 110)));
        canvas.drawCircle(c0056An1.a - (c0056An1.c * 0.006f), c0056An1.b, q3, paint5);
        paint5.setColor(AbstractC4570hQ2.d(c0056An1.f(-14030873), (int) (c0056An1.c() * 130)));
        canvas.drawCircle((c0056An1.c * 0.006f) + c0056An1.a, c0056An1.b, q3, paint5);
        paint5.setColor(AbstractC4570hQ2.d(c0056An1.a(-1378561), (int) (c0056An1.c() * ((80 * f53) + 160))));
        canvas.drawCircle(c0056An1.a, c0056An1.b, q3, paint5);
        double d2 = f30 * 1.7f;
        c0160Bn1.b(canvas, c0056An1.a + (((float) Math.cos(d2)) * q3), (((float) Math.sin(d2)) * q3) + c0056An1.b, AbstractC4244g8.q(f53, 0.012f, 0.011f, c0056An1.c), c0056An1.a(-1378561), c0056An1.c());
        AbstractC3066bQ2.f(canvas, c0056An1, c0160Bn1, (c0056An1.c * 0.92f) + c0056An1.b);
    }

    @Override // defpackage.AbstractC0472En1
    public final void d(float f) {
        this.l = f * 0.56f;
        this.n = -1;
    }
}
