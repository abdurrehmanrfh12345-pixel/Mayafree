package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: Qv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1752Qv2 {
    public static final boolean a;

    static {
        a = Build.VERSION.SDK_INT >= 27;
        try {
            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
            if (declaredMethod.isAccessible()) {
                return;
            }
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
    }

    public static boolean a(View view) {
        Field field = AbstractC3941ev2.a;
        return view.getLayoutDirection() == 1;
    }
}
