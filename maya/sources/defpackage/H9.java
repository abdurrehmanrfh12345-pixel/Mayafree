package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;

/* loaded from: classes.dex */
public final class H9 implements InterfaceC2489Xy {
    public Canvas a = I9.a;
    public Rect b;
    public Rect c;

    @Override // defpackage.InterfaceC2489Xy
    public final void a(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void b(float f) {
        this.a.rotate(f);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void c(float f, long j, C8861yb c8861yb) {
        this.a.drawCircle(C7891ui1.e(j), C7891ui1.f(j), f, (Paint) c8861yb.O);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void d(InterfaceC5424kq1 interfaceC5424kq1, int i) {
        Canvas canvas = this.a;
        if (!(interfaceC5424kq1 instanceof C0526Fb)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C0526Fb) interfaceC5424kq1).a, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void e(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void f(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void g(C4109fb c4109fb, long j, C8861yb c8861yb) {
        this.a.drawBitmap(HS2.i(c4109fb), C7891ui1.e(j), C7891ui1.f(j), (Paint) c8861yb.O);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void h(C4109fb c4109fb, long j, long j2, long j3, long j4, C8861yb c8861yb) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap i = HS2.i(c4109fb);
        Rect rect = this.b;
        int i2 = (int) (j >> 32);
        rect.left = i2;
        int i3 = (int) (j & 4294967295L);
        rect.top = i3;
        rect.right = i2 + ((int) (j2 >> 32));
        rect.bottom = i3 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        int i4 = (int) (j3 >> 32);
        rect2.left = i4;
        int i5 = (int) (j3 & 4294967295L);
        rect2.top = i5;
        rect2.right = i4 + ((int) (j4 >> 32));
        rect2.bottom = i5 + ((int) (j4 & 4294967295L));
        canvas.drawBitmap(i, rect, rect2, (Paint) c8861yb.O);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void i(InterfaceC5424kq1 interfaceC5424kq1, C8861yb c8861yb) {
        Canvas canvas = this.a;
        if (!(interfaceC5424kq1 instanceof C0526Fb)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C0526Fb) interfaceC5424kq1).a, (Paint) c8861yb.O);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void j(float f, float f2, float f3, float f4, C8861yb c8861yb) {
        this.a.drawOval(f, f2, f3, f4, (Paint) c8861yb.O);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void k() {
        this.a.restore();
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void l(float f, float f2, float f3, float f4, float f5, float f6, C8861yb c8861yb) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, (Paint) c8861yb.O);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void o() {
        this.a.save();
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void p(long j, long j2, C8861yb c8861yb) {
        this.a.drawLine(C7891ui1.e(j), C7891ui1.f(j), C7891ui1.e(j2), C7891ui1.f(j2), (Paint) c8861yb.O);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void q() {
        GY2.a(this.a, false);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void r(WF1 wf1, C8861yb c8861yb) {
        Canvas canvas = this.a;
        Paint paint = (Paint) c8861yb.O;
        canvas.saveLayer(wf1.a, wf1.b, wf1.c, wf1.d, paint, 31);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void s(float f, float f2, float f3, float f4, C8861yb c8861yb) {
        this.a.drawRect(f, f2, f3, f4, (Paint) c8861yb.O);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void t(float[] fArr) {
        int i = 0;
        while (i < 4) {
            int i2 = 0;
            while (i2 < 4) {
                if (fArr[(i * 4) + i2] != (i == i2 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    JS2.e(matrix, fArr);
                    this.a.concat(matrix);
                    return;
                }
                i2++;
            }
            i++;
        }
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void u() {
        GY2.a(this.a, true);
    }

    @Override // defpackage.InterfaceC2489Xy
    public final void v(float f, float f2, float f3, float f4, float f5, float f6, C8861yb c8861yb) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, (Paint) c8861yb.O);
    }

    public final Canvas w() {
        return this.a;
    }

    public final void x(Canvas canvas) {
        this.a = canvas;
    }
}
