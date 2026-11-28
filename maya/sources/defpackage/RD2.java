package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* loaded from: classes.dex */
public final class RD2 implements View.OnApplyWindowInsetsListener {
    public final RunnableC0199Bx0 a;
    public C5523lE2 b;

    public RD2(View view, RunnableC0199Bx0 runnableC0199Bx0) {
        C5523lE2 c5523lE2;
        this.a = runnableC0199Bx0;
        Field field = AbstractC3941ev2.a;
        C5523lE2 a = AbstractC2476Xu2.a(view);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            c5523lE2 = (i >= 30 ? new C2767aE2(a) : i >= 29 ? new ZD2(a) : new YD2(a)).b();
        } else {
            c5523lE2 = null;
        }
        this.b = c5523lE2;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C5022jE2 c5022jE2;
        if (!view.isLaidOut()) {
            this.b = C5523lE2.c(view, windowInsets);
            return SD2.h(view, windowInsets);
        }
        C5523lE2 c = C5523lE2.c(view, windowInsets);
        if (this.b == null) {
            Field field = AbstractC3941ev2.a;
            this.b = AbstractC2476Xu2.a(view);
        }
        if (this.b == null) {
            this.b = c;
            return SD2.h(view, windowInsets);
        }
        RunnableC0199Bx0 i = SD2.i(view);
        if (i != null && Objects.equals(i.N, windowInsets)) {
            return SD2.h(view, windowInsets);
        }
        C5523lE2 c5523lE2 = this.b;
        int i2 = 1;
        int i3 = 0;
        while (true) {
            c5022jE2 = c.a;
            if (i2 > 256) {
                break;
            }
            if (!c5022jE2.f(i2).equals(c5523lE2.a.f(i2))) {
                i3 |= i2;
            }
            i2 <<= 1;
        }
        if (i3 == 0) {
            return SD2.h(view, windowInsets);
        }
        C5523lE2 c5523lE22 = this.b;
        WD2 wd2 = new WD2(i3, (i3 & 8) != 0 ? c5022jE2.f(8).d > c5523lE22.a.f(8).d ? SD2.d : SD2.e : SD2.f, 160L);
        wd2.a.c(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(wd2.a.a());
        C0095Ax0 f = c5022jE2.f(i3);
        C0095Ax0 f2 = c5523lE22.a.f(i3);
        int min = Math.min(f.a, f2.a);
        int i4 = f.b;
        int i5 = f2.b;
        int min2 = Math.min(i4, i5);
        int i6 = f.c;
        int i7 = f2.c;
        int min3 = Math.min(i6, i7);
        int i8 = f.d;
        int i9 = i3;
        int i10 = f2.d;
        C7700tx0 c7700tx0 = new C7700tx0(17, C0095Ax0.b(min, min2, min3, Math.min(i8, i10)), C0095Ax0.b(Math.max(f.a, f2.a), Math.max(i4, i5), Math.max(i6, i7), Math.max(i8, i10)));
        SD2.e(view, windowInsets, false);
        duration.addUpdateListener(new PD2(wd2, c, c5523lE22, i9, view));
        duration.addListener(new QD2(wd2, view));
        RunnableC2622Zf0 runnableC2622Zf0 = new RunnableC2622Zf0(view, wd2, c7700tx0, duration);
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC0776Hl1 viewTreeObserverOnPreDrawListenerC0776Hl1 = new ViewTreeObserverOnPreDrawListenerC0776Hl1(view, runnableC2622Zf0);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0776Hl1);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0776Hl1);
        this.b = c;
        return SD2.h(view, windowInsets);
    }
}
