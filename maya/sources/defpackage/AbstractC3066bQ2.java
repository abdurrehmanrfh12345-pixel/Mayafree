package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;

/* renamed from: bQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3066bQ2 {
    public static final C3605da0 a;
    public static final C3605da0[] b;

    static {
        C3605da0 c3605da0 = new C3605da0(1L, "CLIENT_TELEMETRY");
        a = c3605da0;
        b = new C3605da0[]{c3605da0};
    }

    public static final Object[] a(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        AbstractC6140ni.l(objArr, objArr2, 0, i, 6);
        AbstractC6140ni.i(objArr, objArr2, i + 2, i, objArr.length);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final Object[] b(Object[] objArr, int i) {
        Object[] objArr2 = new Object[objArr.length - 2];
        AbstractC6140ni.l(objArr, objArr2, 0, i, 6);
        AbstractC6140ni.i(objArr, objArr2, i, i + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] c(Object[] objArr, int i) {
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC6140ni.l(objArr, objArr2, 0, i, 6);
        AbstractC6140ni.i(objArr, objArr2, i, i + 1, objArr.length);
        return objArr2;
    }

    public static String d(C0056An1 c0056An1) {
        if (c0056An1.g && c0056An1.b()) {
            return c0056An1.o.a;
        }
        EnumC5732m41 enumC5732m41 = c0056An1.h;
        return enumC5732m41 == EnumC5732m41.O ? c0056An1.o.b : enumC5732m41 == EnumC5732m41.P ? c0056An1.o.c : enumC5732m41 == EnumC5732m41.Q ? c0056An1.o.d : enumC5732m41 == EnumC5732m41.R ? c0056An1.o.e : c0056An1.o.f;
    }

    public static void e(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1, float f) {
        float f2 = c0056An1.a;
        float f3 = c0056An1.b;
        float f4 = c0056An1.c;
        Paint paint = c0160Bn1.f;
        paint.setShader(null);
        float f5 = f * 0.3f;
        paint.setTextSize(f5);
        float measureText = paint.measureText(c0056An1.n);
        if (measureText > 0.0f) {
            paint.setTextSize((f / measureText) * paint.getTextSize());
        }
        float textSize = paint.getTextSize();
        float f6 = f / 2.0f;
        float f7 = f2 - f6;
        float f8 = f2 + f6;
        paint.setShader(new LinearGradient(f7, 0.0f, f8, 0.0f, new int[]{c0056An1.f(c0056An1.l), -1, c0056An1.g(c0056An1.k), -34081}, (float[]) null, Shader.TileMode.CLAMP));
        float f9 = ((c0056An1.p ? 0.1f : 0.2f) * textSize) + f3;
        canvas.drawText(c0056An1.n, f2, f9, paint);
        paint.setShader(null);
        float f10 = f9 - (1.15f * textSize);
        Paint paint2 = c0160Bn1.d;
        paint2.setShader(null);
        paint2.setColor(AbstractC4570hQ2.d(c0056An1.g(c0056An1.k), (int) (c0056An1.c() * 150)));
        paint2.setStrokeWidth(f4 * 0.008f);
        canvas.drawLine(f7, f10, f7 + f5, f10, paint2);
        canvas.drawLine(f8 - f5, f10, f8, f10, paint2);
        boolean z = c0056An1.p;
        Paint paint3 = c0160Bn1.i;
        float f11 = 7.0f;
        if (z) {
            paint3.setColor(AbstractC4570hQ2.d(-460036, 217));
            paint3.setTextSize(BU2.k(0.26f * textSize, 7.0f, 13.0f));
            paint3.setLetterSpacing(0.18f);
            canvas.drawText(c0056An1.o.h, f2, (paint3.getTextSize() * 0.36f) + f10, paint3);
            paint3.setLetterSpacing(0.0f);
        }
        float f12 = textSize * 0.62f;
        float f13 = f12 / 2.0f;
        float f14 = (textSize * 0.3f) + f9 + f13;
        if (c0056An1.g) {
            paint.setShader(null);
            paint.setTextSize(0.52f * textSize);
            paint.setColor(-42386);
            canvas.drawText(c0056An1.o.g, f2, (paint.getTextSize() * 0.35f) + f14, paint);
        } else {
            int i = c0056An1.p ? 34 : 22;
            float f15 = c0056An1.d * 6.2831855f;
            float f16 = i;
            float f17 = f / f16;
            Paint paint4 = c0160Bn1.c;
            paint4.setShader(null);
            paint4.setStrokeWidth(BU2.e(0.42f * f17, 1.2f));
            int i2 = 0;
            while (i2 < i) {
                float sin = (float) Math.sin((r0 / (f16 - 1.0f)) * 3.1415927f);
                float q = AbstractC4244g8.q(c0056An1.f, 0.78f, 0.22f, AbstractC4244g8.q((Math.abs((float) Math.sin((0.19f * r0) + (2.7f * f15))) * 0.3f) + (Math.abs((float) Math.sin((0.55f * r0) + (f15 * 1.6f))) * 0.7f), 0.9f, 0.1f, f13 * sin));
                float f18 = ((i2 + 0.5f) * f17) + f7;
                paint4.setColor(AbstractC4570hQ2.d(i2 % 2 == 0 ? c0056An1.f(c0056An1.l) : c0056An1.g(c0056An1.k), (int) (c0056An1.c() * ((115 * sin) + 140))));
                canvas.drawLine(f18, f14 - q, f18, f14 + q, paint4);
                i2++;
                f11 = 7.0f;
                f16 = f16;
            }
        }
        float f19 = f11;
        if (c0056An1.p) {
            paint3.setColor(AbstractC4570hQ2.d(-7035976, 255));
            paint3.setTextSize(BU2.k(textSize * 0.24f, f19, 12.0f));
            paint3.setLetterSpacing(0.14f);
            canvas.drawText(d(c0056An1), f2, (paint3.getTextSize() * 1.6f) + (f12 * 0.5f) + f14, paint3);
            paint3.setLetterSpacing(0.0f);
        }
    }

    public static void f(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1, float f) {
        float f2 = c0056An1.a;
        float f3 = c0056An1.c;
        float f4 = f3 * (c0056An1.p ? 0.1f : 0.14f);
        Paint paint = c0160Bn1.f;
        paint.setShader(null);
        paint.setTextSize(f4);
        paint.setLetterSpacing(0.16f);
        float measureText = paint.measureText(c0056An1.n);
        Paint paint2 = c0160Bn1.d;
        paint2.setShader(null);
        paint2.setColor(AbstractC4570hQ2.d(c0056An1.g(c0056An1.k), (int) (c0056An1.c() * 110)));
        paint2.setStrokeWidth(f3 * 0.006f);
        float f5 = measureText * 0.62f;
        float f6 = f - (0.95f * f4);
        canvas.drawLine(f2 - f5, f6, f2 + f5, f6, paint2);
        float f7 = measureText / 2.0f;
        paint.setShader(new LinearGradient(f2 - f7, 0.0f, f2 + f7, 0.0f, new int[]{c0056An1.f(c0056An1.l), -1, c0056An1.g(c0056An1.k)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawText(c0056An1.n, f2, f, paint);
        paint.setShader(null);
        paint.setLetterSpacing(0.0f);
        boolean z = c0056An1.g;
        Paint paint3 = c0160Bn1.i;
        if (z) {
            paint3.setColor(-42386);
            paint3.setTextSize(f4 * 0.62f);
            paint3.setLetterSpacing(0.2f);
            canvas.drawText(c0056An1.o.g, f2, (f4 * 1.15f) + f, paint3);
            paint3.setLetterSpacing(0.0f);
            return;
        }
        if (c0056An1.p) {
            paint3.setColor(AbstractC4570hQ2.d(-7035976, 255));
            paint3.setTextSize(0.58f * f4);
            paint3.setLetterSpacing(0.16f);
            canvas.drawText(d(c0056An1), f2, (f4 * 1.15f) + f, paint3);
            paint3.setLetterSpacing(0.0f);
        }
    }

    public static final int g(int i, int i2) {
        return (i >> i2) & 31;
    }
}
