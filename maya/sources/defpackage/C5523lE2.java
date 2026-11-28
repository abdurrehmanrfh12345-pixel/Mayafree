package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* renamed from: lE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5523lE2 {
    public static final C5523lE2 b;
    public final C5022jE2 a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = C4773iE2.q;
        } else {
            b = C5022jE2.b;
        }
    }

    public C5523lE2(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.a = new C4773iE2(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new C4271gE2(this, windowInsets);
        } else if (i >= 28) {
            this.a = new C3769eE2(this, windowInsets);
        } else {
            this.a = new C3519dE2(this, windowInsets);
        }
    }

    public static C0095Ax0 a(C0095Ax0 c0095Ax0, int i, int i2, int i3, int i4) {
        int max = Math.max(0, c0095Ax0.a - i);
        int max2 = Math.max(0, c0095Ax0.b - i2);
        int max3 = Math.max(0, c0095Ax0.c - i3);
        int max4 = Math.max(0, c0095Ax0.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? c0095Ax0 : C0095Ax0.b(max, max2, max3, max4);
    }

    public static C5523lE2 c(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        C5523lE2 c5523lE2 = new C5523lE2(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = AbstractC3941ev2.a;
            C5523lE2 a = AbstractC2476Xu2.a(view);
            C5022jE2 c5022jE2 = c5523lE2.a;
            c5022jE2.r(a);
            c5022jE2.d(view.getRootView());
        }
        return c5523lE2;
    }

    public final WindowInsets b() {
        C5022jE2 c5022jE2 = this.a;
        if (c5022jE2 instanceof AbstractC3268cE2) {
            return ((AbstractC3268cE2) c5022jE2).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5523lE2)) {
            return false;
        }
        return Objects.equals(this.a, ((C5523lE2) obj).a);
    }

    public final int hashCode() {
        C5022jE2 c5022jE2 = this.a;
        if (c5022jE2 == null) {
            return 0;
        }
        return c5022jE2.hashCode();
    }

    public C5523lE2() {
        this.a = new C5022jE2(this);
    }
}
