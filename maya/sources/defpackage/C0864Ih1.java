package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;

/* renamed from: Ih1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0864Ih1 extends AbstractC0472En1 {
    public static final float[] p = {-72.0f, -18.0f, 34.0f, 96.0f, 148.0f, 206.0f, 262.0f, 312.0f};
    public static final float[] q = {0.93f, 0.72f, 0.9f, 0.75f, 0.93f, 0.73f, 0.89f, 0.77f};
    public static final float[] r = {0.9f, 0.7f, 0.88f, 0.74f, 0.9f, 0.72f, 0.86f, 0.76f};
    public static final float[] s = {-0.46f, 0.1f, 0.09f, -0.09f, -0.17f, 0.06f, 0.07f, -0.05f, 0.07f, 0.07f, 0.06f, 0.06f, 0.38f, 0.11f, 0.08f, 0.1f};
    public float e;
    public float f;
    public float g;
    public int h;
    public int i;
    public boolean j;
    public RadialGradient k;
    public RadialGradient l;
    public SweepGradient m;
    public RadialGradient n;
    public int o;

    @Override // defpackage.AbstractC0472En1
    public final void c(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1) {
        float f;
        float f2;
        float f3;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        C0056An1 c0056An12 = c0056An1;
        boolean z2 = c0056An12.p;
        float f4 = c0056An12.d;
        float f5 = f4 * 6.2831855f;
        float f6 = f4 * 360.0f;
        float f7 = c0056An12.f;
        float sin = z2 ? c0056An1.b() ? (0.09f * f7) + 1.0f : 0.985f + (((((float) Math.sin(2.6f * f5)) * 0.5f) + 0.5f) * 0.03f) : (f7 * 0.05f) + (((float) Math.sin(f5 * 2.4f)) * 0.03f) + 0.97f;
        float f8 = c0056An12.c;
        float f9 = (z2 ? 1.0f : 0.94f) * f8 * sin;
        if (f8 != this.e || c0056An12.a != this.f || c0056An12.b != this.g || c0056An12.g(c0056An12.k) != this.h || c0056An12.f(c0056An12.l) != this.i || c0056An12.p != this.j) {
            this.e = c0056An12.c;
            this.f = c0056An12.a;
            this.g = c0056An12.b;
            this.h = c0056An12.g(c0056An12.k);
            this.i = c0056An12.f(c0056An12.l);
            boolean z3 = c0056An12.p;
            this.j = z3;
            float f10 = c0056An12.c;
            float f11 = z3 ? 0.6f : 0.62f;
            float f12 = c0056An12.a - (0.18f * f10);
            float f13 = c0056An12.b - (0.22f * f10);
            float f14 = f10 * f11;
            float f15 = f14 * 1.9f;
            int[] iArr = z3 ? new int[]{-15064265, -15656921, -16052192} : new int[]{-15853000, -16315364, -16579316};
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.k = new RadialGradient(f12, f13, f15, iArr, new float[]{0.0f, 0.55f, 1.0f}, tileMode);
            this.l = new RadialGradient(c0056An12.a, c0056An12.b, f14, new int[]{0, AbstractC4570hQ2.d(c0056An12.g(c0056An12.k), z3 ? 41 : 44)}, new float[]{0.0f, 1.0f}, tileMode);
            this.m = new SweepGradient(c0056An12.a, c0056An12.b, new int[]{AbstractC4570hQ2.d(c0056An12.f(c0056An12.l), 217), AbstractC4570hQ2.d(-1, 140), AbstractC4570hQ2.d(c0056An12.g(c0056An12.k), 217), AbstractC4570hQ2.d(c0056An12.f(c0056An12.l), 64), AbstractC4570hQ2.d(c0056An12.f(c0056An12.l), 217)}, (float[]) null);
            this.o = -1;
        }
        float f16 = z2 ? 0.82f : 0.9f;
        float f17 = z2 ? 0.72f : 0.8f;
        float f18 = z2 ? 0.61f : 0.63f;
        float f19 = z2 ? 0.6f : 0.62f;
        int l = BU2.l((int) (f7 * 8.0f), 0, 8);
        if (l != this.o) {
            this.o = l;
            this.n = new RadialGradient(c0056An12.a, c0056An12.b, c0056An12.c, new int[]{AbstractC4570hQ2.d(c0056An12.g(c0056An12.k), (int) (((l / 8.0f) * 40) + 54)), AbstractC4570hQ2.d(c0056An12.f(c0056An12.l), 26), 0}, new float[]{0.0f, 0.62f, 1.0f}, Shader.TileMode.CLAMP);
        }
        Paint paint = c0160Bn1.a;
        paint.setShader(this.n);
        canvas.drawCircle(c0056An12.a, c0056An12.b, c0056An12.c, paint);
        paint.setShader(null);
        Paint paint2 = c0160Bn1.d;
        if (z2) {
            paint2.setShader(null);
            paint2.setStrokeWidth(1.6f);
            paint.setShader(null);
            int b = RT2.b(0, 15, 4);
            if (b >= 0) {
                int i6 = 0;
                while (true) {
                    float[] fArr = s;
                    float f20 = fArr[i6];
                    float f21 = fArr[i6 + 1];
                    float f22 = fArr[i6 + 2];
                    float f23 = fArr[i6 + 3];
                    int b2 = RT2.b(-1, 1, 2);
                    if (-1 <= b2) {
                        int i7 = -1;
                        while (true) {
                            float f24 = (f9 * f20) + c0056An12.b;
                            i5 = b;
                            f = f7;
                            float h = BU2.h(((float) Math.sqrt(BU2.e((f16 * f16) - (f20 * f20), 0.0f))) + 0.02f, 0.93f);
                            float h2 = BU2.h(h + f21, 0.96000004f);
                            float f25 = f6;
                            float h3 = BU2.h(h2 + f22, 0.99f);
                            float f26 = c0056An12.a;
                            z = z2;
                            float f27 = i7 * f9;
                            float f28 = (h * f27) + f26;
                            float f29 = (h2 * f27) + f26;
                            float f30 = (f27 * h3) + f26;
                            float f31 = (f9 * f23) + f24;
                            int i8 = i6 / 4;
                            int d = AbstractC4570hQ2.d(i8 % 2 == 0 ? c0056An12.g(c0056An12.k) : c0056An12.f(c0056An12.l), (int) (77 * c0056An1.c()));
                            paint2.setColor(d);
                            i3 = i6;
                            i2 = 0;
                            f3 = f16;
                            i = 40;
                            f2 = f25;
                            canvas.drawLine(f28, f24, f29, f24, paint2);
                            canvas.drawLine(f29, f24, f29, f31, paint2);
                            canvas.drawLine(f29, f31, f30, f31, paint2);
                            paint.setColor(AbstractC4570hQ2.d(d, (int) (c0056An1.c() * 140)));
                            canvas.drawCircle(f30, f31, f9 * 0.012f, paint);
                            float f32 = ((i8 * 0.23f) + (c0056An12.d * 2.5f)) - ((int) r2);
                            if (f32 < 0.0f) {
                                f32 += 1.0f;
                            }
                            paint.setColor(AbstractC4570hQ2.d(-1, (int) (c0056An1.c() * (1.0f - f32) * 230)));
                            canvas.drawCircle(((f29 - f28) * f32) + f28, f24, 0.011f * f9, paint);
                            if (i7 == b2) {
                                break;
                            }
                            i7 += 2;
                            i6 = i3;
                            f7 = f;
                            z2 = z;
                            f16 = f3;
                            b = i5;
                            f6 = f2;
                        }
                        i4 = i5;
                    } else {
                        i3 = i6;
                        f = f7;
                        f2 = f6;
                        f3 = f16;
                        z = z2;
                        i = 40;
                        i2 = 0;
                        i4 = b;
                    }
                    if (i3 == i4) {
                        break;
                    }
                    b = i4;
                    f7 = f;
                    z2 = z;
                    f16 = f3;
                    f6 = f2;
                    i6 = i3 + 4;
                }
            } else {
                i2 = 0;
                f = f7;
                f2 = f6;
                f3 = f16;
                z = z2;
                i = 40;
            }
        } else {
            f = f7;
            f2 = f6;
            f3 = f16;
            z = z2;
            i = 40;
            i2 = 0;
        }
        boolean z4 = c0056An12.p;
        Paint paint3 = c0160Bn1.b;
        paint3.setShader(null);
        paint3.setColor(AbstractC4570hQ2.d(c0056An12.g(c0056An12.k), (int) (c0056An1.c() * (z4 ? 41 : i))));
        float f33 = 0.008f * f9;
        paint3.setStrokeWidth(f33);
        float f34 = f9 * f3;
        canvas.drawCircle(c0056An12.a, c0056An12.b, f34, paint3);
        paint2.setShader(null);
        paint2.setStrokeWidth(f33);
        int i9 = z4 ? 72 : 60;
        float f35 = 360.0f / i9;
        int i10 = z4 ? 6 : 5;
        int i11 = i2;
        while (true) {
            float f36 = 0.018f;
            if (i11 >= i9) {
                break;
            }
            float radians = (float) Math.toRadians(i11 * f35);
            int i12 = i11 % i10 == 0 ? 1 : i2;
            if (i12 != 0) {
                f36 = z4 ? 0.035f : 0.05f;
            } else if (!z4) {
                f36 = 0.026f;
            }
            float f37 = (f3 - f36) * f9;
            paint2.setColor(AbstractC4570hQ2.d(c0056An12.g(c0056An12.k), (int) (c0056An1.c() * (i12 != 0 ? 76 : 34))));
            double d2 = radians;
            canvas.drawLine(c0056An12.a + (((float) Math.cos(d2)) * f37), (((float) Math.sin(d2)) * f37) + c0056An12.b, (((float) Math.cos(d2)) * f34) + c0056An12.a, (((float) Math.sin(d2)) * f34) + c0056An12.b, paint2);
            i11++;
            i9 = i9;
        }
        paint3.setShader(null);
        paint3.setColor(AbstractC4570hQ2.d(-1, 16));
        paint3.setStrokeWidth(0.075f * f9);
        float f38 = f9 * f17;
        canvas.drawCircle(c0056An12.a, c0056An12.b, f38, paint3);
        float f39 = 56;
        paint3.setColor(AbstractC4570hQ2.d(c0056An12.g(c0056An12.k), (int) (c0056An1.c() * f39)));
        paint3.setStrokeWidth(0.009f * f9);
        canvas.drawCircle(c0056An12.a, c0056An12.b, f38, paint3);
        float f40 = (c0056An12.p ? 0.045f : 0.055f) * f9;
        float f41 = f2;
        float f42 = (-f41) * 0.7f;
        float c = c0056An1.c();
        boolean z5 = z;
        c0160Bn1.a(canvas, c0056An12.a, c0056An12.b, f38, f41 + 150.0f, 78.0f, -1, f40 * 1.15f, c);
        c0160Bn1.a(canvas, c0056An12.a, c0056An12.b, f38, f41 - 20.0f, 62.0f, c0056An12.f(c0056An12.l), f40, c);
        float f43 = 0.65f;
        c0160Bn1.a(canvas, c0056An12.a, c0056An12.b, (f17 - 0.11f) * f9, f42 + 40.0f, 46.0f, c0056An12.g(c0056An12.k), f40 * 0.65f, c * 0.9f);
        c0160Bn1.a(canvas, c0056An12.a, c0056An12.b, f34, f42 + 220.0f, 26.0f, c0056An12.f(c0056An12.l), f40 * 0.5f, c * 0.8f);
        paint.setShader(this.k);
        float f44 = f9 * f19;
        canvas.drawCircle(c0056An12.a, c0056An12.b, f44, paint);
        paint.setShader(this.l);
        canvas.drawCircle(c0056An12.a, c0056An12.b, f44, paint);
        paint.setShader(null);
        canvas.save();
        canvas.rotate(f41 * 0.5f, c0056An12.a, c0056An12.b);
        paint3.setShader(this.m);
        paint3.setStrokeWidth(f9 * (c0056An12.p ? 0.012f : 0.018f));
        float f45 = f9 * f18;
        canvas.drawCircle(c0056An12.a, c0056An12.b, f45, paint3);
        paint3.setShader(null);
        canvas.restore();
        paint3.setColor(AbstractC4570hQ2.d(c0056An12.g(c0056An12.k), (int) (c0056An1.c() * ((f * f39) + 26))));
        paint3.setStrokeWidth(f9 * (c0056An12.p ? 0.05f : 0.07f));
        canvas.drawCircle(c0056An12.a, c0056An12.b, f45, paint3);
        float[] fArr2 = z5 ? r : q;
        paint2.setShader(null);
        paint.setShader(null);
        int i13 = i2;
        while (i13 < 8) {
            float radians2 = (float) Math.toRadians(p[i13]);
            float f46 = fArr2[i13] * f9;
            float abs = (Math.abs((float) Math.sin((i13 * 1.7f) + f5)) * f43) + 0.35f;
            Paint paint4 = paint;
            double d3 = radians2;
            float cos = (((float) Math.cos(d3)) * f46) + c0056An12.a;
            c0056An12 = c0056An1;
            float sin2 = (((float) Math.sin(d3)) * f46) + c0056An12.b;
            float f47 = f9 * 0.035f * abs;
            int f48 = i13 % 3 == 0 ? c0056An12.f(c0056An12.l) : -1;
            int c2 = (int) (c0056An1.c() * 230 * abs);
            paint4.setColor(AbstractC4570hQ2.d(f48, (int) (c2 * 0.35f)));
            canvas.drawCircle(cos, sin2, f47 * 0.9f, paint4);
            paint2.setColor(AbstractC4570hQ2.d(f48, c2));
            paint2.setStrokeWidth(0.42f * f47);
            float f49 = f47 * 2.4f;
            canvas.drawLine(cos - f49, sin2, cos + f49, sin2, paint2);
            canvas.drawLine(cos, sin2 - f49, cos, sin2 + f49, paint2);
            i13++;
            paint = paint4;
            f43 = 0.65f;
        }
        AbstractC3066bQ2.e(canvas, c0056An12, c0160Bn1, f44 * 2.0f * 0.8f);
    }
}
