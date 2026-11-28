package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* renamed from: iJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4791iJ0 extends AbstractC0472En1 {
    public final /* synthetic */ int e;
    public final Path f;
    public final Path g;
    public RadialGradient h;
    public int i;
    public float j;
    public float k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4791iJ0(int i) {
        super(EnumC0576Fn1.LIQUID_CORE);
        this.e = i;
        switch (i) {
            case 1:
                super(EnumC0576Fn1.PULSE_REACTOR);
                this.f = new Path();
                this.g = new Path();
                this.i = -1;
                this.j = Float.NaN;
                this.k = Float.NaN;
                return;
            default:
                this.f = new Path();
                this.g = new Path();
                this.i = -1;
                this.j = Float.NaN;
                this.k = Float.NaN;
                return;
        }
    }

    public static void e(Path path, C0056An1 c0056An1, float f, float f2, float f3, float f4) {
        path.reset();
        for (int i = 0; i < 72; i++) {
            float q = AbstractC4244g8.q(0.04f * f3, (float) Math.sin((1.7f * f2) + (7.0f * r3) + f4), (0.056f * f3 * ((float) Math.sin(((5.0f * r3) - (3.0f * f2)) + f4))) + (0.08f * f3 * ((float) Math.sin((2.0f * f2) + (r3 * 3.0f) + f4))) + 1.0f, f);
            double d = (i * 6.2831855f) / 72;
            float cos = (((float) Math.cos(d)) * q) + c0056An1.a;
            float sin = (((float) Math.sin(d)) * q) + c0056An1.b;
            if (i == 0) {
                path.moveTo(cos, sin);
            } else {
                path.lineTo(cos, sin);
            }
        }
        path.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012d  */
    @Override // defpackage.AbstractC0472En1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1) {
        String str;
        String str2;
        String str3;
        Paint paint;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        switch (this.e) {
            case 0:
                float f = c0056An1.c;
                float f2 = c0056An1.f;
                float a = a(c0056An1, c0056An1.d() ? 1.6f : 1.0f) * 6.2831855f;
                float f3 = (1.2f * f2) + 1.0f;
                Path path = this.f;
                e(path, c0056An1, f * 0.6f, a, f3, 0.0f);
                Path path2 = this.g;
                e(path2, c0056An1, f * 0.4f, a * 1.31f, f3 * 0.8f, 2.1f);
                Paint paint2 = c0160Bn1.a;
                paint2.setShader(null);
                float f4 = 34;
                paint2.setColor(AbstractC4570hQ2.d(c0056An1.g(c0056An1.k), (int) (c0056An1.c() * ((f4 * f2) + 30))));
                canvas.drawCircle(c0056An1.a, c0056An1.b, AbstractC4244g8.q(f2, 0.1f, 0.72f, c0056An1.c), paint2);
                Paint paint3 = c0160Bn1.b;
                paint3.setShader(null);
                paint3.setStrokeWidth(f * 0.03f);
                float f5 = 70;
                paint3.setColor(AbstractC4570hQ2.d(-45096, (int) (c0056An1.c() * f5)));
                canvas.save();
                float f6 = -f;
                canvas.translate(f6 * 0.016f, f * 0.008f);
                canvas.drawPath(path, paint3);
                canvas.restore();
                paint3.setColor(AbstractC4570hQ2.d(-11536897, (int) (c0056An1.c() * f5)));
                canvas.save();
                canvas.translate(0.016f * f, f6 * 0.008f);
                canvas.drawPath(path, paint3);
                canvas.restore();
                int g = (c0056An1.g(c0056An1.k) ^ (c0056An1.f(c0056An1.l) * 31)) ^ ((int) c0056An1.c);
                if (g != this.i || c0056An1.a != this.j || c0056An1.b != this.k) {
                    this.i = g;
                    this.j = c0056An1.a;
                    this.k = c0056An1.b;
                    float f7 = c0056An1.a;
                    float f8 = c0056An1.c;
                    this.h = new RadialGradient(f7 - (0.18f * f8), c0056An1.b - (0.22f * f8), f8 * 0.95f, new int[]{AbstractC4570hQ2.d(AbstractC3567dQ2.b(0.45f, c0056An1.f(c0056An1.l), -1), 235), AbstractC4570hQ2.d(c0056An1.g(c0056An1.k), 220), AbstractC4570hQ2.d(-15721933, 245)}, new float[]{0.0f, 0.42f, 1.0f}, Shader.TileMode.CLAMP);
                }
                paint2.setShader(this.h);
                canvas.drawPath(path, paint2);
                paint2.setShader(null);
                paint3.setShader(null);
                float f9 = 60;
                paint3.setColor(AbstractC4570hQ2.d(c0056An1.f(c0056An1.l), (int) (c0056An1.c() * f9)));
                paint3.setStrokeWidth(0.055f * f);
                canvas.drawPath(path, paint3);
                paint3.setColor(AbstractC4570hQ2.d(AbstractC3567dQ2.b(0.5f, c0056An1.f(c0056An1.l), -1), (int) (c0056An1.c() * 225)));
                paint3.setStrokeWidth(0.014f * f);
                canvas.drawPath(path, paint3);
                paint3.setColor(AbstractC4570hQ2.d(-1, (int) (c0056An1.c() * ((46 * f2) + f4))));
                paint3.setStrokeWidth(f * 0.01f);
                canvas.drawPath(path2, paint3);
                paint2.setShader(null);
                paint2.setColor(AbstractC4570hQ2.d(-1, (int) (c0056An1.c() * 150)));
                canvas.drawCircle(c0056An1.a - (((((float) Math.cos(a)) * 0.02f) + 0.2f) * f), c0056An1.b - (((((float) Math.sin(a * 1.3f)) * 0.02f) + 0.24f) * f), 0.045f * f, paint2);
                paint2.setColor(AbstractC4570hQ2.d(-1, (int) (c0056An1.c() * f9)));
                canvas.drawCircle(c0056An1.a - (0.2f * f), c0056An1.b - (0.24f * f), f * 0.085f, paint2);
                AbstractC3066bQ2.f(canvas, c0056An1, c0160Bn1, (f * 0.86f) + c0056An1.b);
                return;
            default:
                float f10 = c0056An1.c;
                float f11 = c0056An1.f;
                float a2 = a(c0056An1, c0056An1.d() ? 1.5f : 1.0f);
                int l = BU2.l((int) (f11 * 6.0f), 0, 6);
                if (l != this.i || c0056An1.a != this.j || c0056An1.b != this.k) {
                    this.i = l;
                    this.j = c0056An1.a;
                    this.k = c0056An1.b;
                    this.h = new RadialGradient(c0056An1.a, c0056An1.b, (((l / 6.0f) * 0.12f) + 0.5f) * c0056An1.c, new int[]{AbstractC4570hQ2.d(-1, 120), AbstractC4570hQ2.d(c0056An1.f(c0056An1.l), 90), AbstractC4570hQ2.d(c0056An1.g(c0056An1.k), 40), 0}, new float[]{0.0f, 0.3f, 0.62f, 1.0f}, Shader.TileMode.CLAMP);
                }
                Paint paint4 = c0160Bn1.a;
                paint4.setShader(this.h);
                canvas.drawCircle(c0056An1.a, c0056An1.b, c0056An1.c * 0.62f, paint4);
                paint4.setShader(null);
                float f12 = c0056An1.c * 0.9f;
                Path path3 = this.f;
                path3.reset();
                RectF rectF = c0160Bn1.j;
                float f13 = c0056An1.a;
                float f14 = c0056An1.b;
                rectF.set(f13 - f12, f14 - f12, f13 + f12, f14 + f12);
                path3.addArc(rectF, 0.0f, 360.0f);
                boolean z = c0056An1.g;
                Paint paint5 = c0160Bn1.g;
                if (!z) {
                    EnumC5732m41 enumC5732m41 = c0056An1.h;
                    EnumC5732m41 enumC5732m412 = EnumC5732m41.P;
                    Paint paint6 = c0160Bn1.h;
                    if (enumC5732m41 == enumC5732m412) {
                        str2 = "सुन रही हूँ  •  सुन रही हूँ  •  ";
                    } else if (c0056An1.d()) {
                        str = "SPEAKING  •  ONLINE  •  SPEAKING  •  ONLINE  •  ";
                    } else if (c0056An1.h == EnumC5732m41.R) {
                        str = "RECONNECT  •  RECONNECT  •  ";
                    } else if (c0056An1.b()) {
                        str2 = "मैं यहाँ हूँ  •  मैं यहाँ हूँ  •  ";
                    } else {
                        str = "STANDBY  •  ONLINE  •  STANDBY  •  ONLINE  •  ";
                    }
                    str3 = str2;
                    paint = paint6;
                    paint.setTextSize(c0056An1.c * (c0056An1.p ? 0.085f : 0.105f));
                    paint.setColor(AbstractC4570hQ2.d(!c0056An1.g ? -42386 : c0056An1.f(c0056An1.l), (int) (185 * c0056An1.c())));
                    canvas.save();
                    canvas.rotate(a2 * 360.0f, c0056An1.a, c0056An1.b);
                    canvas.drawTextOnPath(str3, path3, 0.0f, 0.0f, paint);
                    canvas.restore();
                    Paint paint7 = c0160Bn1.b;
                    Shader shader = null;
                    paint7.setShader(null);
                    float f15 = 46;
                    paint7.setColor(AbstractC4570hQ2.d(c0056An1.g(c0056An1.k), (int) (c0056An1.c() * f15)));
                    paint7.setStrokeWidth(c0056An1.c * 0.006f);
                    canvas.drawCircle(c0056An1.a, c0056An1.b, (c0056An1.c * 0.075f) + f12, paint7);
                    float f16 = c0056An1.c * 0.76f;
                    canvas.save();
                    canvas.rotate((-a2) * 360.0f * 0.55f, c0056An1.a, c0056An1.b);
                    Paint paint8 = c0160Bn1.d;
                    paint8.setShader(null);
                    paint8.setStrokeWidth(c0056An1.c * 0.01f);
                    i2 = 0;
                    for (i = 60; i2 < i; i = 60) {
                        float f17 = (i2 * 6.2831855f) / 60.0f;
                        boolean z2 = i2 % 5 == 0;
                        float f18 = f16 - (c0056An1.c * (z2 ? 0.052f : 0.026f));
                        paint8.setColor(AbstractC4570hQ2.d(c0056An1.g(c0056An1.k), (int) ((z2 ? 170 : 60) * c0056An1.c())));
                        double d = f17;
                        Paint paint9 = paint8;
                        canvas.drawLine((((float) Math.cos(d)) * f18) + c0056An1.a, c0056An1.b + (((float) Math.sin(d)) * f18), c0056An1.a + (((float) Math.cos(d)) * f16), c0056An1.b + (((float) Math.sin(d)) * f16), paint9);
                        i2++;
                        shader = null;
                        paint8 = paint9;
                        f15 = f15;
                        f16 = f16;
                        paint7 = paint7;
                    }
                    float f19 = f15;
                    Shader shader2 = shader;
                    Paint paint10 = paint7;
                    canvas.restore();
                    float f20 = c0056An1.c * 0.62f;
                    float f21 = 36;
                    int i7 = (int) (f21 * f11);
                    int i8 = ((int) ((a2 * f21) * 2.0f)) % 36;
                    float f22 = c0056An1.a;
                    float f23 = c0056An1.b;
                    rectF.set(f22 - f20, f23 - f20, f22 + f20, f23 + f20);
                    Paint paint11 = c0160Bn1.c;
                    paint11.setShader(shader2);
                    paint11.setStrokeWidth(c0056An1.c * 0.038f);
                    i4 = 0;
                    for (i3 = 36; i4 < i3; i3 = 36) {
                        paint11.setColor(i4 == i8 ? AbstractC4570hQ2.d(-1, (int) (c0056An1.c() * 220)) : i4 < i7 ? AbstractC4570hQ2.d(AbstractC3567dQ2.b(0.35f, c0056An1.f(c0056An1.l), -1), (int) (c0056An1.c() * 235)) : AbstractC4570hQ2.d(c0056An1.g(c0056An1.k), (int) (c0056An1.c() * f19)));
                        Paint paint12 = paint11;
                        canvas.drawArc(rectF, ((i4 * 10.0f) - 90.0f) + 1.5f, 7.0f, false, paint12);
                        i4++;
                        paint11 = paint12;
                        i8 = i8;
                    }
                    float q = AbstractC4244g8.q(f11, 0.03f, 0.46f, c0056An1.c);
                    Path path4 = this.g;
                    path4.reset();
                    for (i5 = 0; i5 < 6; i5++) {
                        double d2 = ((i5 * 6.2831855f) / 6.0f) - 0.5235988f;
                        float cos = (((float) Math.cos(d2)) * q) + c0056An1.a;
                        float sin = (((float) Math.sin(d2)) * q) + c0056An1.b;
                        if (i5 == 0) {
                            path4.moveTo(cos, sin);
                        } else {
                            path4.lineTo(cos, sin);
                        }
                    }
                    path4.close();
                    canvas.save();
                    canvas.rotate(a2 * 60.0f, c0056An1.a, c0056An1.b);
                    paint10.setShader(shader2);
                    paint10.setColor(AbstractC4570hQ2.d(c0056An1.f(c0056An1.l), (int) (c0056An1.c() * 44)));
                    paint10.setStrokeWidth(c0056An1.c * 0.034f);
                    canvas.drawPath(path4, paint10);
                    paint10.setColor(AbstractC4570hQ2.d(AbstractC3567dQ2.b(0.6f, c0056An1.f(c0056An1.l), -1), (int) (c0056An1.c() * 225)));
                    paint10.setStrokeWidth(c0056An1.c * 0.01f);
                    canvas.drawPath(path4, paint10);
                    paint4.setShader(shader2);
                    for (i6 = 0; i6 < 6; i6++) {
                        float f24 = i6;
                        float f25 = ((f24 * 6.2831855f) / 6.0f) - 0.5235988f;
                        float f26 = (a2 * 3.0f) - ((int) r4);
                        if (f26 < 0.0f) {
                            f26 += 1.0f;
                        }
                        float abs = Math.abs(f26 - (f24 / 6.0f));
                        if (abs > 0.5f) {
                            abs = 1.0f - abs;
                        }
                        float f27 = ((abs >= 0.1f ? 0.0f : 1.0f - (abs / 0.1f)) * 0.55f) + 0.45f;
                        double d3 = f25;
                        c0160Bn1.b(canvas, c0056An1.a + (((float) Math.cos(d3)) * q), (((float) Math.sin(d3)) * q) + c0056An1.b, c0056An1.c * 0.014f * f27, -1, c0056An1.c() * f27);
                    }
                    canvas.restore();
                    AbstractC3066bQ2.e(canvas, c0056An1, c0160Bn1, f10 * 0.74f);
                    return;
                }
                str = "MIC OFF  •  MIC OFF  •  MIC OFF  •  ";
                paint = paint5;
                str3 = str;
                paint.setTextSize(c0056An1.c * (c0056An1.p ? 0.085f : 0.105f));
                paint.setColor(AbstractC4570hQ2.d(!c0056An1.g ? -42386 : c0056An1.f(c0056An1.l), (int) (185 * c0056An1.c())));
                canvas.save();
                canvas.rotate(a2 * 360.0f, c0056An1.a, c0056An1.b);
                canvas.drawTextOnPath(str3, path3, 0.0f, 0.0f, paint);
                canvas.restore();
                Paint paint72 = c0160Bn1.b;
                Shader shader3 = null;
                paint72.setShader(null);
                float f152 = 46;
                paint72.setColor(AbstractC4570hQ2.d(c0056An1.g(c0056An1.k), (int) (c0056An1.c() * f152)));
                paint72.setStrokeWidth(c0056An1.c * 0.006f);
                canvas.drawCircle(c0056An1.a, c0056An1.b, (c0056An1.c * 0.075f) + f12, paint72);
                float f162 = c0056An1.c * 0.76f;
                canvas.save();
                canvas.rotate((-a2) * 360.0f * 0.55f, c0056An1.a, c0056An1.b);
                Paint paint82 = c0160Bn1.d;
                paint82.setShader(null);
                paint82.setStrokeWidth(c0056An1.c * 0.01f);
                i2 = 0;
                while (i2 < i) {
                }
                float f192 = f152;
                Shader shader22 = shader3;
                Paint paint102 = paint72;
                canvas.restore();
                float f202 = c0056An1.c * 0.62f;
                float f212 = 36;
                int i72 = (int) (f212 * f11);
                int i82 = ((int) ((a2 * f212) * 2.0f)) % 36;
                float f222 = c0056An1.a;
                float f232 = c0056An1.b;
                rectF.set(f222 - f202, f232 - f202, f222 + f202, f232 + f202);
                Paint paint112 = c0160Bn1.c;
                paint112.setShader(shader22);
                paint112.setStrokeWidth(c0056An1.c * 0.038f);
                i4 = 0;
                while (i4 < i3) {
                }
                float q2 = AbstractC4244g8.q(f11, 0.03f, 0.46f, c0056An1.c);
                Path path42 = this.g;
                path42.reset();
                while (i5 < 6) {
                }
                path42.close();
                canvas.save();
                canvas.rotate(a2 * 60.0f, c0056An1.a, c0056An1.b);
                paint102.setShader(shader22);
                paint102.setColor(AbstractC4570hQ2.d(c0056An1.f(c0056An1.l), (int) (c0056An1.c() * 44)));
                paint102.setStrokeWidth(c0056An1.c * 0.034f);
                canvas.drawPath(path42, paint102);
                paint102.setColor(AbstractC4570hQ2.d(AbstractC3567dQ2.b(0.6f, c0056An1.f(c0056An1.l), -1), (int) (c0056An1.c() * 225)));
                paint102.setStrokeWidth(c0056An1.c * 0.01f);
                canvas.drawPath(path42, paint102);
                paint4.setShader(shader22);
                while (i6 < 6) {
                }
                canvas.restore();
                AbstractC3066bQ2.e(canvas, c0056An1, c0160Bn1, f10 * 0.74f);
                return;
        }
    }

    @Override // defpackage.AbstractC0472En1
    public final void d(float f) {
        switch (this.e) {
            case 0:
                this.i = -1;
                return;
            default:
                this.i = -1;
                return;
        }
    }
}
