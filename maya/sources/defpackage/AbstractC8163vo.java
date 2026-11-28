package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: vo, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC8163vo implements CS, InterfaceC7829uT, Serializable {
    public final CS N;

    public AbstractC8163vo(CS cs) {
        this.N = cs;
    }

    public InterfaceC7829uT e() {
        CS cs = this.N;
        if (cs instanceof InterfaceC7829uT) {
            return (InterfaceC7829uT) cs;
        }
        return null;
    }

    @Override // defpackage.CS
    public final void k(Object obj) {
        CS cs = this;
        while (true) {
            AbstractC8163vo abstractC8163vo = (AbstractC8163vo) cs;
            CS cs2 = abstractC8163vo.N;
            try {
                obj = abstractC8163vo.u(obj);
                if (obj == EnumC7579tT.N) {
                    return;
                }
            } catch (Throwable th) {
                obj = new RK1(th);
            }
            abstractC8163vo.w();
            if (!(cs2 instanceof AbstractC8163vo)) {
                cs2.k(obj);
                return;
            }
            cs = cs2;
        }
    }

    public CS r(CS cs, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement s() {
        int i;
        String str;
        InterfaceC6338oV interfaceC6338oV = (InterfaceC6338oV) getClass().getAnnotation(InterfaceC6338oV.class);
        String str2 = null;
        if (interfaceC6338oV == null) {
            return null;
        }
        int v = interfaceC6338oV.v();
        if (v > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i = -1;
        }
        int i2 = i >= 0 ? interfaceC6338oV.l()[i] : -1;
        VG vg = PN2.b;
        VG vg2 = PN2.a;
        if (vg == null) {
            try {
                VG vg3 = new VG(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                PN2.b = vg3;
                vg = vg3;
            } catch (Exception unused2) {
                PN2.b = vg2;
                vg = vg2;
            }
        }
        if (vg != vg2) {
            Method method = vg.a;
            Object invoke = method != null ? method.invoke(getClass(), null) : null;
            if (invoke != null) {
                Method method2 = vg.b;
                Object invoke2 = method2 != null ? method2.invoke(invoke, null) : null;
                if (invoke2 != null) {
                    Method method3 = vg.c;
                    Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
                    if (invoke3 instanceof String) {
                        str2 = (String) invoke3;
                    }
                }
            }
        }
        if (str2 == null) {
            str = interfaceC6338oV.c();
        } else {
            str = str2 + '/' + interfaceC6338oV.c();
        }
        return new StackTraceElement(str, interfaceC6338oV.m(), interfaceC6338oV.f(), i2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object s = s();
        if (s == null) {
            s = getClass().getName();
        }
        sb.append(s);
        return sb.toString();
    }

    public abstract Object u(Object obj);

    public void w() {
    }
}
