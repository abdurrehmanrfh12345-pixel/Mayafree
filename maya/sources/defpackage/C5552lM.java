package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: lM, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5552lM extends AbstractC7820uQ2 {
    public static final /* synthetic */ int f = 0;
    public final C6235o50 d;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final AtomicReference e = new AtomicReference();

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, o50] */
    public C5552lM(ArrayList arrayList, ArrayList arrayList2) {
        ?? obj = new Object();
        new HashMap();
        obj.a = new ArrayDeque();
        this.d = obj;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(VL.b(obj, C6235o50.class, InterfaceC1776Rb2.class, ZD1.class));
        arrayList3.add(VL.b(this, C5552lM.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            VL vl = (VL) it.next();
            if (vl != null) {
                arrayList3.add(vl);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    InterfaceC4802iM interfaceC4802iM = (InterfaceC4802iM) ((UD1) it3.next()).get();
                    if (interfaceC4802iM != null) {
                        arrayList3.addAll(interfaceC4802iM.a());
                        it3.remove();
                    }
                } catch (C9208zz0 unused) {
                    it3.remove();
                }
            }
            if (this.a.isEmpty()) {
                AbstractC3523dF2.c(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.a.keySet());
                arrayList6.addAll(arrayList3);
                AbstractC3523dF2.c(arrayList6);
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                final VL vl2 = (VL) it4.next();
                this.a.put(vl2, new C6271oE0(new UD1(this, vl2) { // from class: jM
                    public final C5552lM a;
                    public final VL b;

                    {
                        this.a = this;
                        this.b = vl2;
                    }

                    @Override // defpackage.UD1
                    public final Object get() {
                        VL vl3 = this.b;
                        return vl3.e.i(new OK1(vl3, this.a));
                    }
                }));
            }
            arrayList5.addAll(l(arrayList3));
            arrayList5.addAll(m());
            k();
        }
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        Boolean bool = (Boolean) this.e.get();
        if (bool != null) {
            j(this.a, bool.booleanValue());
        }
    }

    @Override // defpackage.AbstractC7820uQ2
    public final synchronized UD1 f(Class cls) {
        return (UD1) this.b.get(cls);
    }

    @Override // defpackage.AbstractC7820uQ2
    public final synchronized UD1 i(Class cls) {
        QF0 qf0 = (QF0) this.c.get(cls);
        if (qf0 != null) {
            return qf0;
        }
        return C5302kM.b;
    }

    public final void j(Map map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            VL vl = (VL) entry.getKey();
            UD1 ud1 = (UD1) entry.getValue();
            int i = vl.c;
            if (i == 1 || (i == 2 && z)) {
                ud1.get();
            }
        }
        C6235o50 c6235o50 = this.d;
        synchronized (c6235o50) {
            arrayDeque = c6235o50.a;
            if (arrayDeque != null) {
                c6235o50.a = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                AbstractC8232w42.l(it.next());
                throw null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [qn1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, QF0] */
    public final void k() {
        for (VL vl : this.a.keySet()) {
            for (SW sw : vl.b) {
                if (sw.b == 2 && !this.c.containsKey(sw.a)) {
                    HashMap hashMap = this.c;
                    Class cls = sw.a;
                    Set emptySet = Collections.emptySet();
                    ?? obj = new Object();
                    obj.b = null;
                    obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    obj.a.addAll(emptySet);
                    hashMap.put(cls, obj);
                } else if (this.b.containsKey(sw.a)) {
                    continue;
                } else {
                    int i = sw.b;
                    if (i == 1) {
                        throw new RuntimeException("Unsatisfied dependency for component " + vl + ": " + sw.a);
                    }
                    if (i != 2) {
                        HashMap hashMap2 = this.b;
                        Class cls2 = sw.a;
                        C1779Rc1 c1779Rc1 = C1779Rc1.V;
                        C5302kM c5302kM = C5302kM.c;
                        ?? obj2 = new Object();
                        obj2.a = c1779Rc1;
                        obj2.b = c5302kM;
                        hashMap2.put(cls2, obj2);
                    }
                }
            }
        }
    }

    public final ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            VL vl = (VL) it.next();
            if (vl.d == 0) {
                UD1 ud1 = (UD1) this.a.get(vl);
                for (Class cls : vl.a) {
                    HashMap hashMap = this.b;
                    if (hashMap.containsKey(cls)) {
                        arrayList2.add(new RunnableC2622Zf0(4, (C6912qn1) ((UD1) hashMap.get(cls)), ud1));
                    } else {
                        hashMap.put(cls, ud1);
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, QF0] */
    public final ArrayList m() {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            VL vl = (VL) entry.getKey();
            if (vl.d != 0) {
                UD1 ud1 = (UD1) entry.getValue();
                for (Class cls : vl.a) {
                    if (!hashMap.containsKey(cls)) {
                        hashMap.put(cls, new HashSet());
                    }
                    ((Set) hashMap.get(cls)).add(ud1);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            Object key = entry2.getKey();
            HashMap hashMap2 = this.c;
            if (hashMap2.containsKey(key)) {
                QF0 qf0 = (QF0) hashMap2.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new RunnableC2622Zf0(5, qf0, (UD1) it.next()));
                }
            } else {
                Class cls2 = (Class) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                ?? obj = new Object();
                obj.b = null;
                obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.a.addAll(set);
                hashMap2.put(cls2, obj);
            }
        }
        return arrayList;
    }
}
