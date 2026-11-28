package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: Xu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2476Xu2 {
    public static C5523lE2 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        C5523lE2 c = C5523lE2.c(null, rootWindowInsets);
        C5022jE2 c5022jE2 = c.a;
        c5022jE2.r(c);
        c5022jE2.d(view.getRootView());
        return c;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i) {
        view.setScrollIndicators(i);
    }

    public static void d(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
