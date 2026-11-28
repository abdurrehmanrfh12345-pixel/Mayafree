package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.LinearInterpolator;

/* loaded from: classes.dex */
public final class RV0 extends View {
    public static final int[] h0 = {-16718337, -14059009, -8630785, -45614, -34215, -13246326, -16718337};
    public final float N;
    public final float O;
    public final float P;
    public final Paint Q;
    public final Paint R;
    public final Paint S;
    public final Path T;
    public final Matrix U;
    public float V;
    public float W;
    public SweepGradient a0;
    public LinearGradient b0;
    public LinearGradient c0;
    public LinearGradient d0;
    public LinearGradient e0;
    public float f0;
    public final ValueAnimator g0;

    public RV0(Context context) {
        super(context);
        float f = getResources().getDisplayMetrics().density;
        this.N = 4.5f * f;
        this.O = 34.0f * f;
        float f2 = f * 42.0f;
        this.P = f2;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.Q = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.R = paint2;
        this.S = new Paint(1);
        this.T = new Path();
        this.U = new Matrix();
        this.W = f2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 6.2831855f);
        ofFloat.setDuration(6000L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new QV0(this, 0));
        this.g0 = ofFloat;
    }

    public static int c(float f, float f2) {
        return Color.HSVToColor(new float[]{(f + f2) % 360.0f, 0.85f, 1.0f});
    }

    public final void a(Canvas canvas, LinearGradient linearGradient, int i, float f, float f2, float f3, float f4, float f5) {
        Paint paint = this.S;
        if (linearGradient != null) {
            paint.setShader(linearGradient);
            paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            paint.setAlpha(BU2.l((int) (58 * f5), 0, 255));
            canvas.drawRect(f, f2, f3, f4, paint);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{f, this.V - f}, f2);
        Paint paint = this.R;
        paint.setPathEffect(dashPathEffect);
        paint.setShader(null);
        paint.setColor(i);
        float f3 = this.N;
        paint.setStrokeWidth(3.5f * f3);
        paint.setAlpha(60);
        Path path = this.T;
        canvas.drawPath(path, paint);
        paint.setColor(-1);
        paint.setStrokeWidth(f3 * 1.3f);
        paint.setAlpha(230);
        canvas.drawPath(path, paint);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g0.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.g0.cancel();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f || this.V <= 0.0f) {
            return;
        }
        float f = this.f0 / 6.2831855f;
        float f2 = f * 360.0f;
        float sin = (((((float) Math.sin(r1 * 2.0f)) * 0.5f) + 0.5f) * 0.4f) + 0.6f;
        a(canvas, this.b0, c(f2, 0.0f), 0.0f, 0.0f, width, this.O, sin);
        LinearGradient linearGradient = this.c0;
        int c = c(f2, 200.0f);
        float f3 = this.O;
        a(canvas, linearGradient, c, 0.0f, height - f3, width, height, sin);
        a(canvas, this.d0, c(f2, 90.0f), 0.0f, 0.0f, this.O, height, sin);
        a(canvas, this.e0, c(f2, 280.0f), width - f3, 0.0f, width, height, sin);
        SweepGradient sweepGradient = this.a0;
        if (sweepGradient == null) {
            return;
        }
        Matrix matrix = this.U;
        matrix.setRotate(f2, width / 2.0f, height / 2.0f);
        sweepGradient.setLocalMatrix(matrix);
        Paint paint = this.Q;
        paint.setShader(sweepGradient);
        float f4 = this.N;
        paint.setStrokeWidth(5.0f * f4);
        paint.setAlpha(BU2.l((int) (70 * sin), 0, 255));
        Path path = this.T;
        canvas.drawPath(path, paint);
        paint.setStrokeWidth(2.2f * f4);
        paint.setAlpha(BU2.l((int) (120 * sin), 0, 255));
        canvas.drawPath(path, paint);
        paint.setStrokeWidth(f4);
        paint.setAlpha(BU2.l((int) (255 * sin), 0, 255));
        canvas.drawPath(path, paint);
        float f5 = this.V;
        float f6 = 0.14f * f5;
        float f7 = ((f % 1.0f) + 1.0f) % 1.0f;
        b(canvas, f6, (1.0f - f7) * f5, -1);
        b(canvas, f6 * 0.6f, (1.0f - ((f7 + 0.5f) % 1.0f)) * this.V, Color.HSVToColor(new float[]{(f2 + 150.0f) % 360.0f, 0.55f, 1.0f}));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        RoundedCorner roundedCorner;
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        int i5 = Build.VERSION.SDK_INT;
        float f = this.P;
        if (i5 >= 31 && (rootWindowInsets = getRootWindowInsets()) != null) {
            roundedCorner = rootWindowInsets.getRoundedCorner(0);
            int radius = roundedCorner != null ? roundedCorner.getRadius() : 0;
            if (radius > 0) {
                f = radius;
            }
        }
        this.W = f;
        float f2 = i;
        float f3 = i2;
        float f4 = this.N / 2.0f;
        Path path = this.T;
        path.reset();
        RectF rectF = new RectF(f4, f4, f2 - f4, f3 - f4);
        float f5 = this.W;
        path.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        this.V = new PathMeasure(path, true).getLength();
        this.a0 = new SweepGradient(f2 / 2.0f, f3 / 2.0f, h0, (float[]) null);
        int[] iArr = {-1, 0};
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.b0 = new LinearGradient(0.0f, 0.0f, 0.0f, this.O, iArr, (float[]) null, tileMode);
        float f6 = this.O;
        this.c0 = new LinearGradient(0.0f, f3, 0.0f, f3 - f6, iArr, (float[]) null, tileMode);
        this.d0 = new LinearGradient(0.0f, 0.0f, this.O, 0.0f, iArr, (float[]) null, tileMode);
        this.e0 = new LinearGradient(f2, 0.0f, f2 - f6, 0.0f, iArr, (float[]) null, tileMode);
    }
}
