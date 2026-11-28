package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class SD2 extends VD2 {
    public static final PathInterpolator d = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final T90 e = new T90();
    public static final DecelerateInterpolator f = new DecelerateInterpolator();

    public static void d(WD2 wd2, View view) {
        RunnableC0199Bx0 i = i(view);
        if (i != null) {
            i.b(wd2);
            if (i.O == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                d(wd2, viewGroup.getChildAt(i2));
            }
        }
    }

    public static void e(View view, WindowInsets windowInsets, boolean z) {
        RunnableC0199Bx0 i = i(view);
        if (i != null) {
            i.N = windowInsets;
            if (!z) {
                z = true;
                i.Q = true;
                i.R = true;
                if (i.O != 0) {
                    z = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), windowInsets, z);
            }
        }
    }

    public static void f(View view, C5523lE2 c5523lE2) {
        RunnableC0199Bx0 i = i(view);
        if (i != null) {
            C6273oE2 c6273oE2 = i.P;
            C6273oE2.a(c6273oE2, c5523lE2);
            if (c6273oE2.s) {
                c5523lE2 = C5523lE2.b;
            }
            if (i.O == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), c5523lE2);
            }
        }
    }

    public static void g(View view) {
        RunnableC0199Bx0 i = i(view);
        if (i != null) {
            i.Q = false;
            if (i.O == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2));
            }
        }
    }

    public static WindowInsets h(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static RunnableC0199Bx0 i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof RD2) {
            return ((RD2) tag).a;
        }
        return null;
    }
}
