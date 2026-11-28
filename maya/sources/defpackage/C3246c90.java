package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: c90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3246c90 extends View {
    public List N;
    public final ArrayList O;
    public int P;
    public int Q;
    public boolean R;
    public final float S;
    public final Paint T;
    public final Paint U;
    public final Paint V;
    public final Paint W;
    public final Paint a0;
    public final Paint b0;
    public final Paint c0;
    public boolean d0;
    public float e0;
    public String f0;

    public C3246c90(Context context) {
        super(context);
        this.N = H30.N;
        this.O = new ArrayList();
        this.P = 1;
        this.Q = 1;
        float f = context.getResources().getDisplayMetrics().density;
        this.S = f;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.T = paint;
        this.U = new Paint(1);
        Paint paint2 = new Paint();
        paint2.setColor(352321535);
        paint2.setStrokeWidth(1.0f);
        this.V = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(-16777216);
        paint3.setTextSize(14.0f * f);
        paint3.setFakeBoldText(true);
        this.W = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(-1);
        paint4.setTextSize(11.0f * f);
        paint4.setFakeBoldText(true);
        paint4.setLetterSpacing(0.18f);
        this.a0 = paint4;
        this.b0 = new Paint();
        Paint paint5 = new Paint(1);
        paint5.setStyle(style);
        paint5.setStrokeWidth(f * 2.0f);
        this.c0 = paint5;
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        float f6 = f + f5;
        Paint paint = this.T;
        canvas.drawLine(f, f2, f6, f2, paint);
        float f7 = f2 + f5;
        canvas.drawLine(f, f2, f, f7, paint);
        float f8 = f3 - f5;
        canvas.drawLine(f3, f2, f8, f2, paint);
        canvas.drawLine(f3, f2, f3, f7, paint);
        canvas.drawLine(f, f4, f6, f4, paint);
        float f9 = f4 - f5;
        canvas.drawLine(f, f4, f, f9, paint);
        canvas.drawLine(f3, f4, f8, f4, paint);
        canvas.drawLine(f3, f4, f3, f9, paint);
    }

    public final float getProgress() {
        return this.e0;
    }

    public final boolean getScanning() {
        return this.d0;
    }

    public final String getVerdict() {
        return this.f0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        ArrayList arrayList;
        float f;
        Paint paint2;
        float f2;
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        long uptimeMillis = SystemClock.uptimeMillis();
        float width = getWidth();
        float height = getHeight();
        float f3 = this.S;
        float f4 = 32 * f3;
        float f5 = f4;
        while (true) {
            paint = this.V;
            if (f5 >= width) {
                break;
            }
            canvas.drawLine(f5, 0.0f, f5, height, paint);
            f5 += f4;
        }
        for (float f6 = f4; f6 < height; f6 += f4) {
            canvas.drawLine(0.0f, f6, width, f6, paint);
        }
        boolean z = this.d0;
        Paint paint3 = this.T;
        if (z) {
            float f7 = (((float) (uptimeMillis % 1800)) / 1800.0f) * height;
            Paint paint4 = this.b0;
            float f8 = f7 - (70 * f3);
            paint4.setShader(new LinearGradient(0.0f, f8, 0.0f, f7, 5209343, 1716485375, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, BU2.e(f8, 0.0f), width, f7, paint4);
            paint3.setColor(-578837761);
            paint3.setStrokeWidth(f3 * 2.0f);
            canvas.drawLine(0.0f, f7, width, f7, paint3);
        }
        paint3.setColor(-11567873);
        float f9 = f3 * 3.0f;
        paint3.setStrokeWidth(f9);
        float f10 = 10 * f3;
        float f11 = 26 * f3;
        float f12 = f9;
        a(canvas, f10, f10, width - f10, height - f10, f11);
        float max = Math.max(width / this.P, height / this.Q);
        float f13 = (width - (this.P * max)) / 2.0f;
        float f14 = (height - (this.Q * max)) / 2.0f;
        while (true) {
            arrayList = this.O;
            if (arrayList.size() >= this.N.size()) {
                break;
            } else {
                arrayList.add(new RectF());
            }
        }
        Iterator it = this.N.iterator();
        int i = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            Paint paint5 = this.U;
            if (!hasNext) {
                ArrayList arrayList2 = arrayList;
                float f15 = f3;
                float f16 = height;
                float f17 = width;
                Canvas canvas3 = canvas2;
                while (arrayList2.size() > this.N.size()) {
                    arrayList2.remove(arrayList2.size() - 1);
                }
                float f18 = 22 * f15;
                Paint paint6 = this.a0;
                canvas3.drawText("FACE SCAN", f18, 30 * f15, paint6);
                if (this.d0 && (uptimeMillis / 500) % 2 == 0) {
                    paint2 = paint5;
                    paint2.setColor(-1096636);
                    f = f11;
                    canvas3.drawCircle(paint6.measureText("FACE SCAN") + f18 + f10, f, 4 * f15, paint2);
                } else {
                    f = f11;
                    paint2 = paint5;
                }
                String str = this.f0;
                if (str == null) {
                    str = this.N.isEmpty() ? "SEARCHING…" : "ANALYSING…";
                }
                canvas3.drawText(str, f18, f16 - f, paint6);
                float f19 = f17 - f18;
                float f20 = f16 - (16 * f15);
                paint2.setColor(872415231);
                float f21 = (4 * f15) + f20;
                float f22 = 2 * f15;
                Paint paint7 = paint2;
                canvas.drawRoundRect(f18, f20, f19, f21, f22, f22, paint2);
                paint7.setColor(TX2.b(this.f0, "MATCH FOUND") ? -13315175 : -11567873);
                canvas.drawRoundRect(f18, f20, (BU2.k(this.e0, 0.0f, 1.0f) * (f19 - f18)) + f18, f21, f22, f22, paint7);
                if (!this.d0) {
                    List list = this.N;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        return;
                    }
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((C2996b90) it2.next()).e) {
                        }
                    }
                    return;
                }
                postInvalidateOnAnimation();
                return;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            C2996b90 c2996b90 = (C2996b90) next;
            RectF rectF = c2996b90.a;
            float f23 = (rectF.left * max) + f13;
            float f24 = (rectF.right * max) + f13;
            if (this.R) {
                float f25 = width - f23;
                f23 = width - f24;
                f24 = f25;
            }
            RectF rectF2 = c2996b90.a;
            RectF rectF3 = new RectF(f23, (rectF2.top * max) + f14, f24, (rectF2.bottom * max) + f14);
            RectF rectF4 = (RectF) arrayList.get(i);
            if (rectF4.isEmpty()) {
                rectF4.set(rectF3);
            } else {
                float f26 = rectF4.left;
                rectF4.left = AbstractC4244g8.c(rectF3.left, f26, 0.35f, f26);
                float f27 = rectF4.top;
                rectF4.top = AbstractC4244g8.c(rectF3.top, f27, 0.35f, f27);
                float f28 = rectF4.right;
                rectF4.right = AbstractC4244g8.c(rectF3.right, f28, 0.35f, f28);
                float f29 = rectF4.bottom;
                rectF4.bottom = AbstractC4244g8.c(rectF3.bottom, f29, 0.35f, f29);
            }
            float centerX = rectF4.centerX();
            float centerY = rectF4.centerY();
            float max2 = Math.max(rectF4.width(), rectF4.height()) * 0.66f;
            Paint paint8 = this.c0;
            int i3 = c2996b90.d;
            int i4 = i3 & 16777215;
            paint8.setColor(i4 | (-1728053248));
            float f30 = height;
            float f31 = 8 * f3;
            ArrayList arrayList3 = arrayList;
            paint8.setPathEffect(new DashPathEffect(new float[]{f10, f31}, (float) ((uptimeMillis / 12) % 1000)));
            canvas2.drawCircle(centerX, centerY, max2, paint8);
            paint8.setPathEffect(null);
            paint3.setColor(i3);
            float f32 = f12;
            paint3.setStrokeWidth(f32);
            RectF rectF5 = new RectF((centerX - max2) - f31, (centerY - max2) - f31, centerX + max2 + f31, centerY + max2 + f31);
            float f33 = -((((float) (uptimeMillis % 3000)) / 3000.0f) * 360.0f);
            C2996b90 c2996b902 = c2996b90;
            Paint paint9 = paint3;
            canvas.drawArc(rectF5, f33, 40.0f, false, paint9);
            canvas.drawArc(rectF5, f33 + 180.0f, 40.0f, false, paint9);
            paint3.setStrokeWidth(f32);
            a(canvas, rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, Math.min(rectF4.width(), rectF4.height()) * 0.24f);
            float[] fArr = new float[10];
            int i5 = 0;
            while (i5 < 5) {
                int i6 = i5 * 2;
                C2996b90 c2996b903 = c2996b902;
                float[] fArr2 = c2996b903.b;
                float f34 = (fArr2[i6] * max) + f13;
                if (this.R) {
                    f34 = width - f34;
                }
                fArr[i6] = f34;
                int i7 = i6 + 1;
                fArr[i7] = (fArr2[i7] * max) + f14;
                i5++;
                c2996b902 = c2996b903;
            }
            C2996b90 c2996b904 = c2996b902;
            paint3.setColor(i4 | (-2013265920));
            paint3.setStrokeWidth(1.5f * f3);
            float f35 = fArr[0];
            float f36 = fArr[1];
            float f37 = fArr[2];
            float f38 = fArr[3];
            float f39 = width;
            Paint paint10 = paint3;
            canvas.drawLine(f35, f36, f37, f38, paint10);
            canvas.drawLine(fArr[0], fArr[1], fArr[4], fArr[5], paint10);
            canvas.drawLine(fArr[2], fArr[3], fArr[4], fArr[5], paint10);
            canvas.drawLine(fArr[4], fArr[5], fArr[6], fArr[7], paint10);
            canvas.drawLine(fArr[4], fArr[5], fArr[8], fArr[9], paint10);
            canvas.drawLine(fArr[6], fArr[7], fArr[8], fArr[9], paint10);
            paint5.setColor(i3);
            for (int i8 = 0; i8 < 5; i8++) {
                int i9 = i8 * 2;
                canvas2.drawCircle(fArr[i9], fArr[i9 + 1], 3.5f * f3, paint5);
            }
            if (c2996b904.e) {
                float f40 = ((float) (uptimeMillis % 1200)) / 1200.0f;
                paint3.setColor(i4 | (((int) ((1.0f - f40) * 200)) << 24));
                paint3.setStrokeWidth(f32);
                float f41 = ((f40 * 0.3f) + 1.0f) * max2;
                f2 = centerX;
                canvas2.drawCircle(f2, centerY, f41, paint3);
            } else {
                f2 = centerX;
            }
            Paint paint11 = this.W;
            String str2 = c2996b904.c;
            float measureText = (16 * f3) + paint11.measureText(str2);
            float f42 = rectF4.top - (30 * f3);
            float f43 = 4 * f3;
            float e = BU2.e(f42, f43);
            float k = BU2.k(f2 - (measureText / 2.0f), f43, (f39 - measureText) - f43);
            paint5.setColor(i3);
            float f44 = 12 * f3;
            float f45 = f3;
            Canvas canvas4 = canvas2;
            canvas.drawRoundRect(k, e, measureText + k, (24 * f3) + e, f44, f44, paint5);
            canvas4.drawText(str2, f31 + k, (17 * f45) + e, paint11);
            canvas2 = canvas4;
            width = f39;
            i = i2;
            paint3 = paint3;
            f3 = f45;
            height = f30;
            f12 = f32;
            arrayList = arrayList3;
        }
    }

    public final void setProgress(float f) {
        this.e0 = f;
        invalidate();
    }

    public final void setScanning(boolean z) {
        this.d0 = z;
        invalidate();
    }

    public final void setVerdict(String str) {
        this.f0 = str;
        invalidate();
    }
}
