package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class QV0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ QV0(View view, int i) {
        this.a = i;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RV0 rv0 = (RV0) this.b;
                rv0.f0 = floatValue;
                rv0.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                N31 n31 = (N31) this.b;
                C0056An1 c0056An1 = n31.O;
                c0056An1.d = floatValue2;
                if (c0056An1.e <= 0.02f && c0056An1.f <= 0.02f) {
                    int i = n31.U;
                    n31.U = i + 1;
                    if ((i & 1) != 0) {
                        return;
                    }
                }
                n31.invalidate();
                return;
        }
    }
}
