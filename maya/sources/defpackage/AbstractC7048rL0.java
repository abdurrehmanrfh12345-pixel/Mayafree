package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* renamed from: rL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7048rL0 {
    public static final PD1 a;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0028, code lost:
    
        r1 = r1.invoke(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x002e, code lost:
    
        if ((r1 instanceof defpackage.PD1) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0030, code lost:
    
        r1 = (defpackage.PD1) r1;
     */
    static {
        Object rk1;
        try {
            Method method = InterfaceC9036zI0.class.getClassLoader().loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (annotations[i] instanceof XW) {
                    break;
                } else {
                    i++;
                }
            }
            rk1 = null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        PD1 pd1 = (PD1) (rk1 instanceof RK1 ? null : rk1);
        if (pd1 == null) {
            pd1 = new PD1(C7294sK0.S);
        }
        a = pd1;
    }
}
