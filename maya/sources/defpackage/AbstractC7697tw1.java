package defpackage;

import java.lang.reflect.Method;

/* renamed from: tw1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC7697tw1 {
    public static final Method a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                break;
            }
            Method method2 = methods[i];
            if (TX2.b(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                if (TX2.b(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i++;
        }
        a = method;
        int length2 = methods.length;
        for (int i2 = 0; i2 < length2 && !TX2.b(methods[i2].getName(), "getSuppressed"); i2++) {
        }
    }
}
