package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class VF1 implements InterfaceC8286wI0 {
    public final /* synthetic */ int N;
    public final Object O;

    public /* synthetic */ VF1(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    @Override // defpackage.InterfaceC8286wI0
    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        switch (this.N) {
            case 0:
                if (enumC5787mI0 != EnumC5787mI0.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC9036zI0.f().f(this);
                InterfaceC7057rN1 interfaceC7057rN1 = (InterfaceC7057rN1) this.O;
                Bundle a = interfaceC7057rN1.b().a("androidx.savedstate.Restarter");
                if (a == null) {
                    return;
                }
                ArrayList<String> stringArrayList = a.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> asSubclass = Class.forName(str, false, VF1.class.getClassLoader()).asSubclass(InterfaceC6558pN1.class);
                        try {
                            Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                if (!(interfaceC7057rN1 instanceof InterfaceC0713Gv2)) {
                                    throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
                                }
                                C0609Fv2 e = ((InterfaceC0713Gv2) interfaceC7057rN1).e();
                                H50 b = interfaceC7057rN1.b();
                                e.getClass();
                                LinkedHashMap linkedHashMap = e.a;
                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    AbstractC6357oZ2.m((AbstractC0089Av2) linkedHashMap.get((String) it.next()), b, interfaceC7057rN1.f());
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    b.f();
                                }
                            } catch (Exception e2) {
                                throw new RuntimeException(AbstractC5894mj.s("Failed to instantiate ", str), e2);
                            }
                        } catch (NoSuchMethodException e3) {
                            throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
                        }
                    } catch (ClassNotFoundException e4) {
                        throw new RuntimeException(AbstractC1815Rl1.g("Class ", str, " wasn't found"), e4);
                    }
                }
                return;
            case 1:
                AbstractActivityC3798eM abstractActivityC3798eM = (AbstractActivityC3798eM) this.O;
                if (abstractActivityC3798eM.R == null) {
                    C2796aM c2796aM = (C2796aM) abstractActivityC3798eM.getLastNonConfigurationInstance();
                    if (c2796aM != null) {
                        abstractActivityC3798eM.R = c2796aM.a;
                    }
                    if (abstractActivityC3798eM.R == null) {
                        abstractActivityC3798eM.R = new C0609Fv2();
                    }
                }
                abstractActivityC3798eM.N.f(this);
                return;
            case 2:
                new HashMap();
                InterfaceC0967Jh0[] interfaceC0967Jh0Arr = (InterfaceC0967Jh0[]) this.O;
                if (interfaceC0967Jh0Arr.length > 0) {
                    InterfaceC0967Jh0 interfaceC0967Jh0 = interfaceC0967Jh0Arr[0];
                    throw null;
                }
                if (interfaceC0967Jh0Arr.length <= 0) {
                    return;
                }
                InterfaceC0967Jh0 interfaceC0967Jh02 = interfaceC0967Jh0Arr[0];
                throw null;
            default:
                if (enumC5787mI0 != EnumC5787mI0.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC5787mI0).toString());
                }
                interfaceC9036zI0.f().f(this);
                ((C6058nN1) this.O).b();
                return;
        }
    }
}
