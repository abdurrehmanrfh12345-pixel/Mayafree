package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* renamed from: sN1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7307sN1 implements InterfaceC0401Dv2 {
    public final Application a;
    public final C0297Cv2 b;
    public final Bundle c;
    public final BI0 d;
    public final H50 e;

    public C7307sN1(Application application, InterfaceC7057rN1 interfaceC7057rN1, Bundle bundle) {
        C0297Cv2 c0297Cv2;
        this.e = interfaceC7057rN1.b();
        this.d = interfaceC7057rN1.f();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            if (C0297Cv2.c == null) {
                C0297Cv2.c = new C0297Cv2(application);
            }
            c0297Cv2 = C0297Cv2.c;
        } else {
            c0297Cv2 = new C0297Cv2(null);
        }
        this.b = c0297Cv2;
    }

    @Override // defpackage.InterfaceC0401Dv2
    public final AbstractC0089Av2 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // defpackage.InterfaceC0401Dv2
    public final AbstractC0089Av2 b(Class cls, C5872md1 c5872md1) {
        C0767Hj0 c0767Hj0 = C0767Hj0.k0;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c5872md1.N;
        String str = (String) linkedHashMap.get(c0767Hj0);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(WO2.a) == null || linkedHashMap.get(WO2.b) == null) {
            if (this.d != null) {
                return d(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(C0297Cv2.d);
        boolean isAssignableFrom = AbstractC0738Hc.class.isAssignableFrom(cls);
        Constructor a = (!isAssignableFrom || application == null) ? AbstractC7557tN1.a(cls, AbstractC7557tN1.b) : AbstractC7557tN1.a(cls, AbstractC7557tN1.a);
        return a == null ? this.b.b(cls, c5872md1) : (!isAssignableFrom || application == null) ? AbstractC7557tN1.b(cls, a, WO2.b(c5872md1)) : AbstractC7557tN1.b(cls, a, application, WO2.b(c5872md1));
    }

    /* JADX WARN: Type inference failed for: r10v6, types: [Ev2, java.lang.Object] */
    public final AbstractC0089Av2 d(Class cls, String str) {
        BI0 bi0 = this.d;
        if (bi0 == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = AbstractC0738Hc.class.isAssignableFrom(cls);
        Application application = this.a;
        Constructor a = (!isAssignableFrom || application == null) ? AbstractC7557tN1.a(cls, AbstractC7557tN1.b) : AbstractC7557tN1.a(cls, AbstractC7557tN1.a);
        if (a == null) {
            if (application != null) {
                return this.b.a(cls);
            }
            if (C0505Ev2.a == null) {
                C0505Ev2.a = new Object();
            }
            return C0505Ev2.a.a(cls);
        }
        H50 h50 = this.e;
        Bundle bundle = this.c;
        Bundle a2 = h50.a(str);
        Class[] clsArr = C5308kN1.f;
        C5308kN1 a3 = AbstractC4853iY2.a(a2, bundle);
        C5558lN1 c5558lN1 = new C5558lN1(str, a3);
        c5558lN1.c(h50, bi0);
        AbstractC6357oZ2.o(h50, bi0);
        AbstractC0089Av2 b = (!isAssignableFrom || application == null) ? AbstractC7557tN1.b(cls, a, a3) : AbstractC7557tN1.b(cls, a, application, a3);
        b.a(c5558lN1);
        return b;
    }

    public final void e(AbstractC0089Av2 abstractC0089Av2) {
        BI0 bi0 = this.d;
        if (bi0 != null) {
            AbstractC6357oZ2.m(abstractC0089Av2, this.e, bi0);
        }
    }
}
