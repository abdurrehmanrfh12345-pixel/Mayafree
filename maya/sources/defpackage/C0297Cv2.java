package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

/* renamed from: Cv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0297Cv2 extends C0505Ev2 {
    public static C0297Cv2 c;
    public static final C1310Mp0 d = new C1310Mp0(18);
    public final Application b;

    public C0297Cv2(Application application) {
        this.b = application;
    }

    public static AbstractC0089Av2 d(Class cls, Application application) {
        if (!AbstractC0738Hc.class.isAssignableFrom(cls)) {
            return AbstractC5353kY2.a(cls);
        }
        try {
            return (AbstractC0089Av2) cls.getConstructor(Application.class).newInstance(application);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        }
    }

    @Override // defpackage.C0505Ev2, defpackage.InterfaceC0401Dv2
    public final AbstractC0089Av2 a(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // defpackage.C0505Ev2, defpackage.InterfaceC0401Dv2
    public final AbstractC0089Av2 b(Class cls, C5872md1 c5872md1) {
        if (this.b != null) {
            return a(cls);
        }
        Application application = (Application) ((LinkedHashMap) c5872md1.N).get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (AbstractC0738Hc.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return AbstractC5353kY2.a(cls);
    }
}
