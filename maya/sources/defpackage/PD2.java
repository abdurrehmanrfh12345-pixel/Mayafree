package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* loaded from: classes.dex */
public final class PD2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ WD2 a;
    public final /* synthetic */ C5523lE2 b;
    public final /* synthetic */ C5523lE2 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public PD2(WD2 wd2, C5523lE2 c5523lE2, C5523lE2 c5523lE22, int i, View view) {
        this.a = wd2;
        this.b = c5523lE2;
        this.c = c5523lE22;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        WD2 wd2;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        WD2 wd22 = this.a;
        wd22.a.c(animatedFraction);
        float b = wd22.a.b();
        PathInterpolator pathInterpolator = SD2.d;
        int i = Build.VERSION.SDK_INT;
        C5523lE2 c5523lE2 = this.b;
        AbstractC3018bE2 c2767aE2 = i >= 30 ? new C2767aE2(c5523lE2) : i >= 29 ? new ZD2(c5523lE2) : new YD2(c5523lE2);
        int i2 = 1;
        while (i2 <= 256) {
            if ((this.d & i2) == 0) {
                c2767aE2.c(i2, c5523lE2.a.f(i2));
                f = b;
                wd2 = wd22;
            } else {
                C0095Ax0 f2 = c5523lE2.a.f(i2);
                C0095Ax0 f3 = this.c.a.f(i2);
                int i3 = (int) (((f2.a - f3.a) * r10) + 0.5d);
                int i4 = (int) (((f2.b - f3.b) * r10) + 0.5d);
                f = b;
                int i5 = (int) (((f2.c - f3.c) * r10) + 0.5d);
                float f4 = (f2.d - f3.d) * (1.0f - b);
                wd2 = wd22;
                c2767aE2.c(i2, C5523lE2.a(f2, i3, i4, i5, (int) (f4 + 0.5d)));
            }
            i2 <<= 1;
            b = f;
            wd22 = wd2;
        }
        C5523lE2 b2 = c2767aE2.b();
        Collections.singletonList(wd22);
        SD2.f(this.e, b2);
    }
}
