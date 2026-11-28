package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: iu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4939iu2 {
    public final C5390ki a;
    public final C5390ki b;
    public final C5390ki c;

    public AbstractC4939iu2(C5390ki c5390ki, C5390ki c5390ki2, C5390ki c5390ki3) {
        this.a = c5390ki;
        this.b = c5390ki2;
        this.c = c5390ki3;
    }

    public abstract C5190ju2 a();

    public final Class b(Class cls) {
        String name = cls.getName();
        C5390ki c5390ki = this.c;
        Class cls2 = (Class) c5390ki.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(AbstractC2628Zg2.l(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        c5390ki.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        C5390ki c5390ki = this.a;
        Method method = (Method) c5390ki.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC4939iu2.class.getClassLoader()).getDeclaredMethod("read", AbstractC4939iu2.class);
        c5390ki.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        C5390ki c5390ki = this.b;
        Method method = (Method) c5390ki.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, AbstractC4939iu2.class);
        c5390ki.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((C5190ju2) this).e.readParcelable(C5190ju2.class.getClassLoader());
    }

    public final InterfaceC5441ku2 g() {
        String readString = ((C5190ju2) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (InterfaceC5441ku2) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public abstract void h(int i);

    public final void i(InterfaceC5441ku2 interfaceC5441ku2) {
        if (interfaceC5441ku2 == null) {
            ((C5190ju2) this).e.writeString(null);
            return;
        }
        try {
            ((C5190ju2) this).e.writeString(b(interfaceC5441ku2.getClass()).getName());
            C5190ju2 a = a();
            try {
                d(interfaceC5441ku2.getClass()).invoke(null, interfaceC5441ku2, a);
                int i = a.i;
                if (i >= 0) {
                    int i2 = a.d.get(i);
                    Parcel parcel = a.e;
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(dataPosition - i2);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(interfaceC5441ku2.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
