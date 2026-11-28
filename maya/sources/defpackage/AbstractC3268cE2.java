package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* renamed from: cE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3268cE2 extends C5022jE2 {
    public static boolean h = false;
    public static Method i;
    public static Class j;
    public static Field k;
    public static Field l;
    public final WindowInsets c;
    public C0095Ax0[] d;
    public C0095Ax0 e;
    public C5523lE2 f;
    public C0095Ax0 g;

    public AbstractC3268cE2(C5523lE2 c5523lE2, WindowInsets windowInsets) {
        super(c5523lE2);
        this.e = null;
        this.c = windowInsets;
    }

    private C0095Ax0 t(int i2, boolean z) {
        C0095Ax0 c0095Ax0 = C0095Ax0.e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                c0095Ax0 = C0095Ax0.a(c0095Ax0, u(i3, z));
            }
        }
        return c0095Ax0;
    }

    private C0095Ax0 v() {
        C5523lE2 c5523lE2 = this.f;
        return c5523lE2 != null ? c5523lE2.a.i() : C0095Ax0.e;
    }

    private C0095Ax0 w(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!h) {
            y();
        }
        Method method = i;
        if (method != null && j != null && k != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    return null;
                }
                Rect rect = (Rect) k.get(l.get(invoke));
                if (rect != null) {
                    return C0095Ax0.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                e.getMessage();
            }
        }
        return null;
    }

    private static void y() {
        try {
            i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            e.getMessage();
        }
        h = true;
    }

    @Override // defpackage.C5022jE2
    public void d(View view) {
        C0095Ax0 w = w(view);
        if (w == null) {
            w = C0095Ax0.e;
        }
        z(w);
    }

    @Override // defpackage.C5022jE2
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.g, ((AbstractC3268cE2) obj).g);
        }
        return false;
    }

    @Override // defpackage.C5022jE2
    public C0095Ax0 f(int i2) {
        return t(i2, false);
    }

    @Override // defpackage.C5022jE2
    public C0095Ax0 g(int i2) {
        return t(i2, true);
    }

    @Override // defpackage.C5022jE2
    public final C0095Ax0 k() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = C0095Ax0.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // defpackage.C5022jE2
    public C5523lE2 m(int i2, int i3, int i4, int i5) {
        C5523lE2 c = C5523lE2.c(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        AbstractC3018bE2 c2767aE2 = i6 >= 30 ? new C2767aE2(c) : i6 >= 29 ? new ZD2(c) : new YD2(c);
        c2767aE2.g(C5523lE2.a(k(), i2, i3, i4, i5));
        c2767aE2.e(C5523lE2.a(i(), i2, i3, i4, i5));
        return c2767aE2.b();
    }

    @Override // defpackage.C5022jE2
    public boolean o() {
        return this.c.isRound();
    }

    @Override // defpackage.C5022jE2
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0 && !x(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.C5022jE2
    public void q(C0095Ax0[] c0095Ax0Arr) {
        this.d = c0095Ax0Arr;
    }

    @Override // defpackage.C5022jE2
    public void r(C5523lE2 c5523lE2) {
        this.f = c5523lE2;
    }

    public C0095Ax0 u(int i2, boolean z) {
        C0095Ax0 i3;
        int i4;
        if (i2 == 1) {
            return z ? C0095Ax0.b(0, Math.max(v().b, k().b), 0, 0) : C0095Ax0.b(0, k().b, 0, 0);
        }
        if (i2 == 2) {
            if (z) {
                C0095Ax0 v = v();
                C0095Ax0 i5 = i();
                return C0095Ax0.b(Math.max(v.a, i5.a), 0, Math.max(v.c, i5.c), Math.max(v.d, i5.d));
            }
            C0095Ax0 k2 = k();
            C5523lE2 c5523lE2 = this.f;
            i3 = c5523lE2 != null ? c5523lE2.a.i() : null;
            int i6 = k2.d;
            if (i3 != null) {
                i6 = Math.min(i6, i3.d);
            }
            return C0095Ax0.b(k2.a, 0, k2.c, i6);
        }
        C0095Ax0 c0095Ax0 = C0095Ax0.e;
        if (i2 == 8) {
            C0095Ax0[] c0095Ax0Arr = this.d;
            i3 = c0095Ax0Arr != null ? c0095Ax0Arr[3] : null;
            if (i3 != null) {
                return i3;
            }
            C0095Ax0 k3 = k();
            C0095Ax0 v2 = v();
            int i7 = k3.d;
            if (i7 > v2.d) {
                return C0095Ax0.b(0, 0, 0, i7);
            }
            C0095Ax0 c0095Ax02 = this.g;
            return (c0095Ax02 == null || c0095Ax02.equals(c0095Ax0) || (i4 = this.g.d) <= v2.d) ? c0095Ax0 : C0095Ax0.b(0, 0, 0, i4);
        }
        if (i2 == 16) {
            return j();
        }
        if (i2 == 32) {
            return h();
        }
        if (i2 == 64) {
            return l();
        }
        if (i2 != 128) {
            return c0095Ax0;
        }
        C5523lE2 c5523lE22 = this.f;
        C8099vY e = c5523lE22 != null ? c5523lE22.a.e() : e();
        if (e == null) {
            return c0095Ax0;
        }
        int i8 = Build.VERSION.SDK_INT;
        return C0095Ax0.b(i8 >= 28 ? AbstractC7599tY.d(e.a) : 0, i8 >= 28 ? AbstractC7599tY.f(e.a) : 0, i8 >= 28 ? AbstractC7599tY.e(e.a) : 0, i8 >= 28 ? AbstractC7599tY.c(e.a) : 0);
    }

    public boolean x(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !u(i2, false).equals(C0095Ax0.e);
    }

    public void z(C0095Ax0 c0095Ax0) {
        this.g = c0095Ax0;
    }
}
