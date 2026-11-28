package defpackage;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: tN1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7557tN1 {
    public static final List a = TK.m(Application.class, C5308kN1.class);
    public static final List b = Collections.singletonList(C5308kN1.class);

    public static final Constructor a(Class cls, List list) {
        for (Constructor<?> constructor : cls.getConstructors()) {
            List K = AbstractC6140ni.K(constructor.getParameterTypes());
            if (list.equals(K)) {
                return constructor;
            }
            if (list.size() == K.size() && K.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final AbstractC0089Av2 b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (AbstractC0089Av2) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
        }
    }
}
