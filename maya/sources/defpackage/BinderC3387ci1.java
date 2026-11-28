package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;

/* renamed from: ci1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC3387ci1 extends AbstractBinderC6785qH2 implements InterfaceC8930ys0 {
    public final Object b;

    public BinderC3387ci1(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 1);
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [mH2, ys0] */
    public static InterfaceC8930ys0 h(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return queryLocalInterface instanceof InterfaceC8930ys0 ? (InterfaceC8930ys0) queryLocalInterface : new AbstractC5785mH2(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 1);
    }

    public static Object i(InterfaceC8930ys0 interfaceC8930ys0) {
        if (interfaceC8930ys0 instanceof BinderC3387ci1) {
            return ((BinderC3387ci1) interfaceC8930ys0).b;
        }
        IBinder asBinder = interfaceC8930ys0.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            throw new IllegalArgumentException(AbstractC4244g8.j("Unexpected number of IObjectWrapper declared fields: ", declaredFields.length));
        }
        AbstractC8082vT2.k(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(asBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }
}
