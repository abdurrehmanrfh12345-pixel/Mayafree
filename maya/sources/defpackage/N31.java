package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class N31 extends View {
    public final C0160Bn1 N;
    public final C0056An1 O;
    public final C0264Cn1 P;
    public EnumC0576Fn1 Q;
    public final boolean R;
    public AbstractC0472En1 S;
    public ValueAnimator T;
    public int U;

    public N31(Context context) {
        super(context);
        this.N = new C0160Bn1(context);
        C0056An1 c0056An1 = new C0056An1();
        this.O = c0056An1;
        this.P = new C0264Cn1();
        this.Q = EnumC0576Fn1.S;
        boolean b = YP2.b(context);
        this.R = b;
        this.S = AbstractC5321kQ2.i(this.Q, b);
        c0056An1.n = "M.A.Y.A";
        c0056An1.h = EnumC5732m41.P;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(this.Q.O);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new QV0(this, 1));
        ofFloat.start();
        this.T = ofFloat;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        Object rk1;
        super.onAttachedToWindow();
        try {
            rk1 = AbstractC6571pQ2.j(getContext());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        C0056An1 c0056An1 = this.O;
        Object obj = c0056An1.o;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        c0056An1.o = (C8911yn1) rk1;
        a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.T = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float min = Math.min(getWidth(), getHeight());
        if (min <= 0.0f) {
            return;
        }
        C0056An1 c0056An1 = this.O;
        c0056An1.a = getWidth() / 2.0f;
        c0056An1.b = getHeight() / 2.0f;
        c0056An1.c = min / 2.0f;
        float f = c0056An1.f;
        float f2 = c0056An1.e;
        c0056An1.f = (BU2.k(f2 > f ? 0.45f : 0.12f, 0.0f, 1.0f) * (f2 - f)) + f;
        c0056An1.p = false;
        EnumC5732m41 enumC5732m41 = c0056An1.h;
        float f3 = c0056An1.e;
        c0056An1.i = this.P.a(enumC5732m41, f3);
        c0056An1.j = Math.round(r2.b * 8.0f) / 8.0f;
        this.S.b(canvas, c0056An1, this.N);
    }

    public final void setAccent(int i) {
        C0056An1 c0056An1 = this.O;
        c0056An1.k = i;
        Color.colorToHSV(i, r1);
        float[] fArr = {(fArr[0] + 28.0f) % 360.0f, BU2.k(fArr[1] * 0.85f, 0.0f, 1.0f), 1.0f};
        c0056An1.l = Color.HSVToColor(fArr);
        invalidate();
    }

    public final void setHudLook(C0795Hq0 c0795Hq0) {
        C0056An1 c0056An1 = this.O;
        if (TX2.b(c0056An1.s, c0795Hq0)) {
            return;
        }
        c0056An1.s = c0795Hq0;
        invalidate();
    }

    public final void setLevel(float f) {
        this.O.e = BU2.k(f, 0.0f, 1.0f);
    }

    public final void setMuted(boolean z) {
        C0056An1 c0056An1 = this.O;
        if (c0056An1.g != z) {
            c0056An1.g = z;
            invalidate();
        }
    }

    public final void setState(EnumC5732m41 enumC5732m41) {
        C0056An1 c0056An1 = this.O;
        if (c0056An1.h != enumC5732m41) {
            c0056An1.h = enumC5732m41;
            invalidate();
        }
    }

    public final void setStyle(EnumC0576Fn1 enumC0576Fn1) {
        if (enumC0576Fn1 == this.Q) {
            return;
        }
        this.Q = enumC0576Fn1;
        this.S = AbstractC5321kQ2.i(enumC0576Fn1.b(YP2.a(getContext())), this.R);
        if (isAttachedToWindow()) {
            a();
        }
        invalidate();
    }

    public final void setTheme(EnumC1719Qn1 enumC1719Qn1) {
        C0056An1 c0056An1 = this.O;
        if (c0056An1.m != enumC1719Qn1) {
            c0056An1.m = enumC1719Qn1;
            invalidate();
        }
    }

    public final void setTitle(String str) {
        this.O.n = AbstractC6140ni.z(str.toUpperCase(Locale.ROOT).toCharArray());
        invalidate();
    }
}
