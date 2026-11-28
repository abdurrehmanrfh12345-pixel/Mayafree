package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import java.util.Iterator;

/* renamed from: gg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4383gg2 extends View {
    public final float N;
    public final float O;
    public final Paint P;
    public final Paint Q;
    public final Paint R;
    public final int[] S;
    public final /* synthetic */ C4634hg2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4383gg2(C4634hg2 c4634hg2, Context context) {
        super(context);
        this.T = c4634hg2;
        float f = context.getResources().getDisplayMetrics().density;
        this.N = f;
        this.O = 22.0f * f;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(4.0f * f);
        paint.setColor(Color.rgb(255, 40, 40));
        this.P = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(f * 7.0f);
        paint2.setColor(-1);
        this.Q = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(Color.rgb(255, 40, 40));
        this.R = paint3;
        this.S = new int[2];
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        long uptimeMillis = SystemClock.uptimeMillis();
        C4634hg2 c4634hg2 = this.T;
        YK.y(c4634hg2.c, new C0938Ja(15, uptimeMillis));
        if (c4634hg2.c.isEmpty()) {
            c4634hg2.b.post(new RunnableC3631dg2(c4634hg2, 1));
            return;
        }
        getLocationOnScreen(this.S);
        Iterator it = c4634hg2.c.iterator();
        while (it.hasNext()) {
            C4132fg2 c4132fg2 = (C4132fg2) it.next();
            long j = uptimeMillis - c4132fg2.c;
            int i = 255;
            if (j >= 2100) {
                i = BU2.l((int) (((2500 - j) * 255) / 400), 0, 255);
            }
            float f = c4132fg2.a - r10[0];
            float f2 = c4132fg2.b - r10[1];
            Paint paint = this.Q;
            paint.setAlpha(i);
            Paint paint2 = this.P;
            paint2.setAlpha(i);
            Paint paint3 = this.R;
            paint3.setAlpha(i);
            float f3 = this.O;
            canvas.drawCircle(f, f2, f3, paint);
            canvas.drawCircle(f, f2, f3, paint2);
            canvas.drawCircle(f, f2, this.N * 4.0f, paint3);
            float f4 = f3 * 0.6f;
            canvas.drawLine((f - f3) - f4, f2, f - f3, f2, paint2);
            canvas.drawLine(f + f3, f2, f + f3 + f4, f2, paint2);
            canvas.drawLine(f, (f2 - f3) - f4, f, f2 - f3, paint2);
            canvas.drawLine(f, f2 + f3, f, f2 + f3 + f4, paint2);
        }
        postInvalidateOnAnimation();
    }
}
