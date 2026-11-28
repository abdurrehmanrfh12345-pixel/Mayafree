package defpackage;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class YD2 extends AbstractC3018bE2 {
    public static Field e = null;
    public static boolean f = false;
    public static Constructor g = null;
    public static boolean h = false;
    public WindowInsets c;
    public C0095Ax0 d;

    public YD2() {
        this.c = i();
    }

    private static WindowInsets i() {
        if (!f) {
            try {
                e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f = true;
        }
        Field field = e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!h) {
            try {
                g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            h = true;
        }
        Constructor constructor = g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // defpackage.AbstractC3018bE2
    public C5523lE2 b() {
        a();
        C5523lE2 c = C5523lE2.c(null, this.c);
        C0095Ax0[] c0095Ax0Arr = this.b;
        C5022jE2 c5022jE2 = c.a;
        c5022jE2.q(c0095Ax0Arr);
        c5022jE2.s(this.d);
        return c;
    }

    @Override // defpackage.AbstractC3018bE2
    public void e(C0095Ax0 c0095Ax0) {
        this.d = c0095Ax0;
    }

    @Override // defpackage.AbstractC3018bE2
    public void g(C0095Ax0 c0095Ax0) {
        WindowInsets windowInsets = this.c;
        if (windowInsets != null) {
            this.c = windowInsets.replaceSystemWindowInsets(c0095Ax0.a, c0095Ax0.b, c0095Ax0.c, c0095Ax0.d);
        }
    }

    public YD2(C5523lE2 c5523lE2) {
        super(c5523lE2);
        this.c = c5523lE2.b();
    }
}
