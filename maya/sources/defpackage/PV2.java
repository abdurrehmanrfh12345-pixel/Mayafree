package defpackage;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final /* synthetic */ class PV2 implements UD1 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ PV2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, Go2] */
    @Override // defpackage.UD1
    public final Object get() {
        switch (this.a) {
            case 0:
                return ((C0556Fi1) this.b).m(new C7230s40("json"), C7363sb1.q0);
            case 1:
                return ((C0556Fi1) this.b).m(new C7230s40("proto"), C0767Hj0.m0);
            case 2:
                return ((C0556Fi1) this.b).m(new C7230s40("json"), new C3160bo0(22));
            case 3:
                return ((C0556Fi1) this.b).m(new C7230s40("proto"), new Object());
            default:
                String str = (String) this.b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (InterfaceC4802iM.class.isAssignableFrom(cls)) {
                        return (InterfaceC4802iM) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new RuntimeException("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    return null;
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(AbstractC1815Rl1.g("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new RuntimeException(AbstractC1815Rl1.g("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new RuntimeException(AbstractC5894mj.s("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException(AbstractC5894mj.s("Could not instantiate ", str), e4);
                }
        }
    }
}
