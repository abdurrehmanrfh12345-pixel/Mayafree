package defpackage;

import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class GY2 {
    public static Method a;
    public static Method b;
    public static boolean c;
    public static C1854Rv0 d;

    public static void a(Canvas canvas, boolean z) {
        Method method;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            C4456gz.a.a(canvas, z);
            return;
        }
        if (!c) {
            try {
                if (i == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    a = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    b = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    a = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    b = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = a;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = b;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            c = true;
        }
        if (z) {
            try {
                Method method4 = a;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = b) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static GV b(TO to) {
        float f = AbstractC5499l82.a;
        PW pw = (PW) to.l(AbstractC3560dP.f);
        boolean d2 = to.d(pw.a());
        Object Q = to.Q();
        Object obj = OO.a;
        if (d2 || Q == obj) {
            Q = new C7087rV(new C0123Be0(pw));
            to.l0(Q);
        }
        C7087rV c7087rV = (C7087rV) Q;
        boolean g = to.g(c7087rV);
        Object Q2 = to.Q();
        if (g || Q2 == obj) {
            Q2 = new GV(c7087rV);
            to.l0(Q2);
        }
        return (GV) Q2;
    }
}
