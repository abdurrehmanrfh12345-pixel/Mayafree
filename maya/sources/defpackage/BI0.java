package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class BI0 {
    public AtomicReference a = new AtomicReference(null);
    public final boolean b = true;
    public U90 c = new U90();
    public EnumC6037nI0 d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public final ArrayList i;
    public final M92 j;

    public BI0(InterfaceC9036zI0 interfaceC9036zI0) {
        EnumC6037nI0 enumC6037nI0 = EnumC6037nI0.O;
        this.d = enumC6037nI0;
        this.i = new ArrayList();
        this.e = new WeakReference(interfaceC9036zI0);
        this.j = AbstractC8066vP2.b(enumC6037nI0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [AI0, java.lang.Object] */
    public final void a(InterfaceC8786yI0 interfaceC8786yI0) {
        InterfaceC8286wI0 qv;
        InterfaceC9036zI0 interfaceC9036zI0;
        ArrayList arrayList = this.i;
        int i = 2;
        c("addObserver");
        EnumC6037nI0 enumC6037nI0 = this.d;
        EnumC6037nI0 enumC6037nI02 = EnumC6037nI0.N;
        if (enumC6037nI0 != enumC6037nI02) {
            enumC6037nI02 = EnumC6037nI0.O;
        }
        ?? obj = new Object();
        HashMap hashMap = DI0.a;
        boolean z = interfaceC8786yI0 instanceof InterfaceC8286wI0;
        boolean z2 = interfaceC8786yI0 instanceof OV;
        Object obj2 = null;
        if (z && z2) {
            qv = new QV(r2, (OV) interfaceC8786yI0, (InterfaceC8286wI0) interfaceC8786yI0);
        } else if (z2) {
            qv = new QV(r2, (OV) interfaceC8786yI0, obj2);
        } else if (z) {
            qv = (InterfaceC8286wI0) interfaceC8786yI0;
        } else {
            Class<?> cls = interfaceC8786yI0.getClass();
            if (DI0.b(cls) == 2) {
                List list = (List) DI0.b.get(cls);
                if (list.size() == 1) {
                    DI0.a((Constructor) list.get(0), interfaceC8786yI0);
                    throw null;
                }
                int size = list.size();
                InterfaceC0967Jh0[] interfaceC0967Jh0Arr = new InterfaceC0967Jh0[size];
                if (size > 0) {
                    DI0.a((Constructor) list.get(0), interfaceC8786yI0);
                    throw null;
                }
                qv = new VF1(interfaceC0967Jh0Arr, i);
            } else {
                qv = new QV(interfaceC8786yI0);
            }
        }
        obj.b = qv;
        obj.a = enumC6037nI02;
        if (((AI0) this.c.f(interfaceC8786yI0, obj)) == null && (interfaceC9036zI0 = (InterfaceC9036zI0) this.e.get()) != null) {
            r2 = (this.f != 0 || this.g) ? 1 : 0;
            EnumC6037nI0 b = b(interfaceC8786yI0);
            this.f++;
            while (obj.a.compareTo(b) < 0 && this.c.R.containsKey(interfaceC8786yI0)) {
                arrayList.add(obj.a);
                C5287kI0 c5287kI0 = EnumC5787mI0.Companion;
                EnumC6037nI0 enumC6037nI03 = obj.a;
                c5287kI0.getClass();
                int ordinal = enumC6037nI03.ordinal();
                EnumC5787mI0 enumC5787mI0 = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : EnumC5787mI0.ON_RESUME : EnumC5787mI0.ON_START : EnumC5787mI0.ON_CREATE;
                if (enumC5787mI0 == null) {
                    throw new IllegalStateException("no event up from " + obj.a);
                }
                obj.a(interfaceC9036zI0, enumC5787mI0);
                arrayList.remove(arrayList.size() - 1);
                b = b(interfaceC8786yI0);
            }
            if (r2 == 0) {
                h();
            }
            this.f--;
        }
    }

    public final EnumC6037nI0 b(InterfaceC8786yI0 interfaceC8786yI0) {
        AI0 ai0;
        HashMap hashMap = this.c.R;
        UM1 um1 = hashMap.containsKey(interfaceC8786yI0) ? ((UM1) hashMap.get(interfaceC8786yI0)).Q : null;
        EnumC6037nI0 enumC6037nI0 = (um1 == null || (ai0 = (AI0) um1.O) == null) ? null : ai0.a;
        ArrayList arrayList = this.i;
        EnumC6037nI0 enumC6037nI02 = arrayList.isEmpty() ^ true ? (EnumC6037nI0) AbstractC6454oy.d(arrayList, 1) : null;
        EnumC6037nI0 enumC6037nI03 = this.d;
        if (enumC6037nI0 == null || enumC6037nI0.compareTo(enumC6037nI03) >= 0) {
            enumC6037nI0 = enumC6037nI03;
        }
        return (enumC6037nI02 == null || enumC6037nI02.compareTo(enumC6037nI0) >= 0) ? enumC6037nI0 : enumC6037nI02;
    }

    public final void c(String str) {
        if (this.b) {
            C2213Vh.m().b.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(AbstractC1815Rl1.g("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(EnumC5787mI0 enumC5787mI0) {
        c("handleLifecycleEvent");
        e(enumC5787mI0.a());
    }

    public final void e(EnumC6037nI0 enumC6037nI0) {
        EnumC6037nI0 enumC6037nI02 = this.d;
        if (enumC6037nI02 == enumC6037nI0) {
            return;
        }
        EnumC6037nI0 enumC6037nI03 = EnumC6037nI0.O;
        EnumC6037nI0 enumC6037nI04 = EnumC6037nI0.N;
        if (enumC6037nI02 == enumC6037nI03 && enumC6037nI0 == enumC6037nI04) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + enumC6037nI0 + ", but was " + this.d + " in component " + this.e.get()).toString());
        }
        this.d = enumC6037nI0;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        h();
        this.g = false;
        if (this.d == enumC6037nI04) {
            this.c = new U90();
        }
    }

    public final void f(InterfaceC8786yI0 interfaceC8786yI0) {
        c("removeObserver");
        this.c.e(interfaceC8786yI0);
    }

    public final void g(EnumC6037nI0 enumC6037nI0) {
        c("setCurrentState");
        e(enumC6037nI0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        r11.h = false;
        r11.j.i(r11.d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        EnumC6037nI0 enumC6037nI0;
        EnumC6037nI0 enumC6037nI02;
        InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) this.e.get();
        if (interfaceC9036zI0 == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            U90 u90 = this.c;
            if (u90.Q != 0 && ((enumC6037nI0 = ((AI0) u90.N.O).a) != (enumC6037nI02 = ((AI0) u90.O.O).a) || this.d != enumC6037nI02)) {
                this.h = false;
                if (this.d.compareTo(enumC6037nI0) < 0) {
                    U90 u902 = this.c;
                    TM1 tm1 = new TM1(u902.O, u902.N, 1);
                    u902.P.put(tm1, Boolean.FALSE);
                    while (tm1.hasNext() && !this.h) {
                        Map.Entry entry = (Map.Entry) tm1.next();
                        InterfaceC8786yI0 interfaceC8786yI0 = (InterfaceC8786yI0) entry.getKey();
                        AI0 ai0 = (AI0) entry.getValue();
                        while (ai0.a.compareTo(this.d) > 0 && !this.h && this.c.R.containsKey(interfaceC8786yI0)) {
                            C5287kI0 c5287kI0 = EnumC5787mI0.Companion;
                            EnumC6037nI0 enumC6037nI03 = ai0.a;
                            c5287kI0.getClass();
                            int ordinal = enumC6037nI03.ordinal();
                            EnumC5787mI0 enumC5787mI0 = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : EnumC5787mI0.ON_PAUSE : EnumC5787mI0.ON_STOP : EnumC5787mI0.ON_DESTROY;
                            if (enumC5787mI0 == null) {
                                throw new IllegalStateException("no event down from " + ai0.a);
                            }
                            this.i.add(enumC5787mI0.a());
                            ai0.a(interfaceC9036zI0, enumC5787mI0);
                            ArrayList arrayList = this.i;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                UM1 um1 = this.c.O;
                if (!this.h && um1 != null && this.d.compareTo(((AI0) um1.O).a) > 0) {
                    U90 u903 = this.c;
                    u903.getClass();
                    VM1 vm1 = new VM1(u903);
                    u903.P.put(vm1, Boolean.FALSE);
                    while (vm1.hasNext() && !this.h) {
                        Map.Entry entry2 = (Map.Entry) vm1.next();
                        InterfaceC8786yI0 interfaceC8786yI02 = (InterfaceC8786yI0) entry2.getKey();
                        AI0 ai02 = (AI0) entry2.getValue();
                        while (ai02.a.compareTo(this.d) < 0 && !this.h && this.c.R.containsKey(interfaceC8786yI02)) {
                            this.i.add(ai02.a);
                            C5287kI0 c5287kI02 = EnumC5787mI0.Companion;
                            EnumC6037nI0 enumC6037nI04 = ai02.a;
                            c5287kI02.getClass();
                            int ordinal2 = enumC6037nI04.ordinal();
                            EnumC5787mI0 enumC5787mI02 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : EnumC5787mI0.ON_RESUME : EnumC5787mI0.ON_START : EnumC5787mI0.ON_CREATE;
                            if (enumC5787mI02 == null) {
                                throw new IllegalStateException("no event up from " + ai02.a);
                            }
                            ai02.a(interfaceC9036zI0, enumC5787mI02);
                            ArrayList arrayList2 = this.i;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
