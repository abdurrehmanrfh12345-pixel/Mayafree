package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.getmaya.android.R;

/* renamed from: Bn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0160Bn1 {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final RectF j;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0098, code lost:
    
        if (r1 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b6, code lost:
    
        if (r0 == null) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0160Bn1(Context context) {
        Typeface typeface;
        Typeface typeface2;
        Object rk1;
        Object rk12;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.b = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.BUTT);
        this.d = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        this.e = paint4;
        Paint paint5 = new Paint(1);
        Paint.Align align = Paint.Align.CENTER;
        paint5.setTextAlign(align);
        this.f = paint5;
        Paint paint6 = new Paint(1);
        paint6.setTypeface(Typeface.MONOSPACE);
        Paint.Align align2 = Paint.Align.LEFT;
        paint6.setTextAlign(align2);
        this.g = paint6;
        Paint paint7 = new Paint(1);
        paint7.setTypeface(Typeface.DEFAULT);
        paint7.setTextAlign(align2);
        this.h = paint7;
        Paint paint8 = new Paint(1);
        paint8.setTextAlign(align);
        this.i = paint8;
        this.j = new RectF();
        if (context != null) {
            try {
                rk12 = AbstractC8795yK1.a(context, R.font.inter_bold);
            } catch (Throwable th) {
                rk12 = new RK1(th);
            }
            typeface = (Typeface) (rk12 instanceof RK1 ? null : rk12);
        }
        typeface = Typeface.DEFAULT_BOLD;
        if (context != null) {
            try {
                rk1 = AbstractC8795yK1.a(context, R.font.inter_medium);
            } catch (Throwable th2) {
                rk1 = new RK1(th2);
            }
            typeface2 = (Typeface) (rk1 instanceof RK1 ? null : rk1);
        }
        typeface2 = Typeface.DEFAULT;
        this.f.setTypeface(typeface);
        this.i.setTypeface(typeface2);
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, float f5, int i, float f6, float f7) {
        RectF rectF = this.j;
        rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
        Paint paint = this.c;
        paint.setShader(null);
        paint.setColor(AbstractC4570hQ2.d(i, (int) (30 * f7)));
        paint.setStrokeWidth(3.2f * f6);
        canvas.drawArc(rectF, f4, f5, false, paint);
        paint.setColor(AbstractC4570hQ2.d(i, (int) (90 * f7)));
        paint.setStrokeWidth(1.8f * f6);
        canvas.drawArc(rectF, f4, f5, false, paint);
        paint.setColor(AbstractC4570hQ2.d(i, (int) (242 * f7)));
        paint.setStrokeWidth(f6);
        canvas.drawArc(rectF, f4, f5, false, paint);
    }

    public final void b(Canvas canvas, float f, float f2, float f3, int i, float f4) {
        Paint paint = this.a;
        paint.setShader(null);
        paint.setColor(AbstractC4570hQ2.d(i, (int) (60 * f4)));
        canvas.drawCircle(f, f2, 2.4f * f3, paint);
        paint.setColor(AbstractC4570hQ2.d(i, (int) (255 * f4)));
        canvas.drawCircle(f, f2, f3, paint);
    }
}
