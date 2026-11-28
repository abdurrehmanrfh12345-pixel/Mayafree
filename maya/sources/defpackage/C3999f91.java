package defpackage;

import android.os.Build;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* renamed from: f91, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3999f91 extends AbstractC7790uJ0 implements T81 {
    public static final Method m0;
    public T81 l0;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                m0 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    @Override // defpackage.T81
    public final void d(P81 p81, U81 u81) {
        T81 t81 = this.l0;
        if (t81 != null) {
            t81.d(p81, u81);
        }
    }

    @Override // defpackage.T81
    public final void g(P81 p81, U81 u81) {
        T81 t81 = this.l0;
        if (t81 != null) {
            t81.g(p81, u81);
        }
    }
}
