package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: gf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4377gf0 extends AbstractC0472En1 {
    public final Path e;
    public final StringBuilder f;
    public final StringBuilder g;

    public C4377gf0() {
        super(EnumC0576Fn1.FRIDAY);
        this.e = new Path();
        this.f = new StringBuilder(48);
        this.g = new StringBuilder(4);
    }

    public static void e(Canvas canvas, C0160Bn1 c0160Bn1, float f, float f2, float f3, float f4, float f5) {
        canvas.drawLine(f, f2, (f4 * f3) + f, f2, c0160Bn1.d);
        canvas.drawLine(f, f2, f, (f3 * f5) + f2, c0160Bn1.d);
    }

    @Override // defpackage.AbstractC0472En1
    public final void c(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1) {
        String str;
        int i;
        float f = c0056An1.f;
        float a = a(c0056An1, 1.0f);
        float f2 = c0056An1.c * 0.96f;
        float f3 = c0056An1.a;
        float f4 = f3 - f2;
        float f5 = f3 + f2;
        float f6 = c0056An1.b;
        float f7 = f6 - f2;
        float f8 = f6 + f2;
        Paint paint = c0160Bn1.a;
        paint.setShader(null);
        paint.setColor(AbstractC4570hQ2.d(-15595006, (int) (c0056An1.c() * 150)));
        RectF rectF = c0160Bn1.j;
        rectF.set(f4, f7, f5, f8);
        float f9 = c0056An1.c * 0.06f;
        canvas.drawRoundRect(rectF, f9, f9, paint);
        Paint paint2 = c0160Bn1.b;
        paint2.setShader(null);
        float f10 = 50;
        paint2.setColor(AbstractC4570hQ2.d(-34280, (int) (c0056An1.c() * ((f10 * f) + 40))));
        paint2.setStrokeWidth(c0056An1.c * 0.008f);
        float f11 = c0056An1.c * 0.06f;
        canvas.drawRoundRect(rectF, f11, f11, paint2);
        float f12 = c0056An1.c;
        float f13 = f12 * 0.28f;
        float q = AbstractC4244g8.q((float) Math.sin(r5 * 2.0f), 0.5f, 0.5f, f12 * 0.03f);
        float c = c0056An1.c();
        Paint paint3 = c0160Bn1.d;
        paint3.setShader(null);
        paint3.setStrokeWidth(c0056An1.c * 0.022f);
        float f14 = 235;
        paint3.setColor(AbstractC4570hQ2.d(-19396, (int) (c * f14)));
        float f15 = f4 + q;
        float f16 = f7 + q;
        float f17 = a * 6.2831855f;
        float f18 = f7;
        e(canvas, c0160Bn1, f15, f16, f13, 1.0f, 1.0f);
        float f19 = f5 - q;
        e(canvas, c0160Bn1, f19, f16, f13, -1.0f, 1.0f);
        float f20 = f8 - q;
        e(canvas, c0160Bn1, f15, f20, f13, 1.0f, -1.0f);
        e(canvas, c0160Bn1, f19, f20, f13, -1.0f, -1.0f);
        float f21 = f2 * 0.44f;
        f(canvas, c0056An1, c0160Bn1, ((0.08f * f) + 1.0f) * f21, a * 60.0f, -34280, 0.02f, 225);
        f(canvas, c0056An1, c0160Bn1, f2 * 0.27f, (-a) * 110.0f, -19396, 0.012f, 170);
        paint3.setShader(null);
        paint3.setStrokeWidth(c0056An1.c * 0.012f);
        paint3.setColor(AbstractC4570hQ2.d(-19396, (int) (c0056An1.c() * 200)));
        float f22 = f2 * 0.1f;
        float f23 = f2 * 0.17f;
        float f24 = c0056An1.a;
        float f25 = c0056An1.b;
        canvas.drawLine(f24 - f23, f25, f24 - f22, f25, paint3);
        float f26 = c0056An1.a;
        float f27 = c0056An1.b;
        canvas.drawLine(f26 + f22, f27, f26 + f23, f27, paint3);
        float f28 = c0056An1.a;
        float f29 = c0056An1.b;
        canvas.drawLine(f28, f29 - f23, f28, f29 - f22, paint3);
        float f30 = c0056An1.a;
        float f31 = c0056An1.b;
        canvas.drawLine(f30, f31 + f22, f30, f31 + f23, paint3);
        c0160Bn1.b(canvas, c0056An1.a, c0056An1.b, AbstractC4244g8.q(f, 0.03f, 0.014f, c0056An1.c), -6209, c0056An1.c());
        float f32 = (c0056An1.d * 2.0f) - ((int) r0);
        if (f32 < 0.0f) {
            f32 += 1.0f;
        }
        float c2 = AbstractC4244g8.c(f8, f18, f32, f18);
        paint3.setShader(null);
        paint3.setStrokeWidth(c0056An1.c * 0.01f);
        int i2 = 6;
        while (i2 > 0) {
            float f33 = i2;
            float f34 = c2 - ((c0056An1.c * f33) * 0.022f);
            if (f34 >= f18) {
                paint3.setColor(AbstractC4570hQ2.d(-34280, (int) (c0056An1.c() * (1.0f - (f33 / 6.0f)) * 70)));
                i = i2;
                canvas.drawLine(f4, f34, f5, f34, paint3);
            } else {
                i = i2;
            }
            i2 = i - 1;
        }
        paint3.setColor(AbstractC4570hQ2.d(-6209, (int) (c0056An1.c() * 220)));
        canvas.drawLine(f4, c2, f5, c2, paint3);
        float f35 = 0.2f;
        float f36 = f5 - (f2 * 0.2f);
        float f37 = (0.34f * f2) + f18;
        float f38 = f2 * 0.03f;
        float f39 = f2 * 0.045f;
        paint3.setShader(null);
        paint3.setStrokeWidth(f38);
        int i3 = 0;
        while (i3 < 4) {
            float q2 = AbstractC4244g8.q(f, 0.8f, f35, (Math.abs((float) Math.sin(AbstractC4244g8.q(r1, 0.6f, 1.7f, f17))) * 0.88f) + 0.12f);
            float f40 = (i3 * f39) + f36;
            paint3.setColor(AbstractC4570hQ2.d(-34280, (int) (c0056An1.c() * f10)));
            float f41 = f37 + f21;
            float f42 = f18;
            float f43 = f17;
            int i4 = i3;
            float f44 = f38;
            float f45 = f35;
            canvas.drawLine(f40, f37, f40, f41, paint3);
            paint3.setColor(AbstractC4570hQ2.d(i4 == 3 ? -6209 : -19396, (int) (c0056An1.c() * f14)));
            canvas.drawLine(f40, f41, f40, f41 - (q2 * f21), paint3);
            i3 = i4 + 1;
            f18 = f42;
            f38 = f44;
            f17 = f43;
            f35 = f45;
        }
        float f46 = f38;
        float f47 = f18;
        Paint paint4 = c0160Bn1.g;
        float f48 = f2 * 0.11f;
        paint4.setTextSize(f48);
        paint4.setColor(AbstractC4570hQ2.d(-19396, (int) (c0056An1.c() * 215)));
        StringBuilder sb = this.g;
        sb.setLength(0);
        if (c0056An1.g) {
            sb.append("---");
        } else {
            int l = BU2.l((int) (f * 100.0f), 0, 99);
            sb.append('0');
            sb.append((char) ((l / 10) + 48));
            sb.append((char) ((l % 10) + 48));
        }
        canvas.drawText(sb, 0, sb.length(), f36 - (0.02f * f2), f37 - (0.06f * f2), paint4);
        StringBuilder sb2 = this.f;
        sb2.setLength(0);
        int i5 = (int) (64.0f * a);
        for (int i6 = 0; i6 < 22; i6++) {
            int i7 = (((i5 / 4) + i6) * 374761393) - 1239016699;
            int i8 = (i7 ^ (i7 >>> 13)) * 1274126177;
            sb2.append("0123456789ABCDEF".charAt(BU2.l((int) ((((i8 ^ (i8 >>> 16)) & Reader.READ_DONE) / 2.1474836E9f) * 16.0f), 0, 15)));
            if (i6 % 4 == 3) {
                sb2.append(' ');
            }
        }
        float f49 = f2 * 0.085f;
        paint4.setTextSize(f49);
        paint4.setColor(AbstractC4570hQ2.d(-34280, (int) (c0056An1.c() * 120)));
        canvas.save();
        float f50 = f4 + f22;
        rectF.set(f50, f47, f5 - f22, (0.18f * f2) + f47);
        canvas.clipRect(rectF);
        int length = sb2.length();
        float f51 = (3.0f * a) - ((int) r2);
        if (f51 < 0.0f) {
            f51 += 1.0f;
        }
        float f52 = f2 * 0.13f;
        canvas.drawText(sb2, 0, length, f50 - ((f51 * f2) * 0.25f), f52 + f47, paint4);
        canvas.restore();
        float f53 = (0.12f * f2) + f4;
        float f54 = f8 - (0.14f * f2);
        paint4.setTextSize(0.15f * f2);
        paint4.setColor(AbstractC4570hQ2.d(-6209, (int) (c0056An1.c() * 240)));
        canvas.drawText(c0056An1.n, f53, f54, paint4);
        float measureText = paint4.measureText(c0056An1.n);
        float f55 = (a * 8.0f) - ((int) r15);
        if (f55 < 0.0f) {
            f55 += 1.0f;
        }
        if (f55 < 0.5f) {
            paint.setShader(null);
            paint.setColor(AbstractC4570hQ2.d(-19396, (int) (c0056An1.c() * f14)));
            float f56 = measureText + f53 + f46;
            canvas.drawRect(f56, f54 - f48, (0.055f * f2) + f56, (f2 * 0.015f) + f54, paint);
        }
        paint4.setTextSize(f49);
        paint4.setColor(AbstractC4570hQ2.d(c0056An1.g ? -42386 : -34280, (int) (c0056An1.c() * 190)));
        if (c0056An1.g && c0056An1.b()) {
            str = c0056An1.o.a;
        } else {
            EnumC5732m41 enumC5732m41 = c0056An1.h;
            str = enumC5732m41 == EnumC5732m41.O ? c0056An1.o.b : enumC5732m41 == EnumC5732m41.P ? c0056An1.o.c : enumC5732m41 == EnumC5732m41.Q ? c0056An1.o.d : enumC5732m41 == EnumC5732m41.R ? c0056An1.o.e : c0056An1.o.f;
        }
        canvas.drawText(str, f53, f52 + f54, paint4);
    }

    public final void f(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1, float f, float f2, int i, float f3, int i2) {
        Path path = this.e;
        path.reset();
        for (int i3 = 0; i3 < 6; i3++) {
            double d = (i3 * 6.2831855f) / 6.0f;
            float cos = (((float) Math.cos(d)) * f) + c0056An1.a;
            float sin = (((float) Math.sin(d)) * f) + c0056An1.b;
            if (i3 == 0) {
                path.moveTo(cos, sin);
            } else {
                path.lineTo(cos, sin);
            }
        }
        path.close();
        canvas.save();
        canvas.rotate(f2, c0056An1.a, c0056An1.b);
        c0160Bn1.b.setShader(null);
        Paint paint = c0160Bn1.b;
        float f4 = i2;
        paint.setColor(AbstractC4570hQ2.d(i, (int) (c0056An1.c() * 0.22f * f4)));
        paint.setStrokeWidth(c0056An1.c * f3 * 3.0f);
        canvas.drawPath(path, paint);
        paint.setColor(AbstractC4570hQ2.d(i, (int) (c0056An1.c() * f4)));
        paint.setStrokeWidth(c0056An1.c * f3);
        canvas.drawPath(path, paint);
        canvas.restore();
    }
}
