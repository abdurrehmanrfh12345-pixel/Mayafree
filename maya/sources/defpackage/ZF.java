package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class ZF {
    public static final ZF c = new ZF();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, YF yf, EnumC5787mI0 enumC5787mI0, Class cls) {
        EnumC5787mI0 enumC5787mI02 = (EnumC5787mI0) hashMap.get(yf);
        if (enumC5787mI02 == null || enumC5787mI0 == enumC5787mI02) {
            if (enumC5787mI02 == null) {
                hashMap.put(yf, enumC5787mI0);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + yf.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC5787mI02 + ", new value " + enumC5787mI0);
    }

    public final XF a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            XF xf = (XF) hashMap2.get(superclass);
            if (xf == null) {
                xf = a(superclass, null);
            }
            hashMap.putAll(xf.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            XF xf2 = (XF) hashMap2.get(cls2);
            if (xf2 == null) {
                xf2 = a(cls2, null);
            }
            for (Map.Entry entry : xf2.b.entrySet()) {
                b(hashMap, (YF) entry.getKey(), (EnumC5787mI0) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            InterfaceC0360Dl1 interfaceC0360Dl1 = (InterfaceC0360Dl1) method.getAnnotation(InterfaceC0360Dl1.class);
            if (interfaceC0360Dl1 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!InterfaceC9036zI0.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                EnumC5787mI0 value = interfaceC0360Dl1.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC5787mI0.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != EnumC5787mI0.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(hashMap, new YF(i, method), value, cls);
                z = true;
            }
        }
        XF xf3 = new XF(hashMap);
        hashMap2.put(cls, xf3);
        this.b.put(cls, Boolean.valueOf(z));
        return xf3;
    }
}
