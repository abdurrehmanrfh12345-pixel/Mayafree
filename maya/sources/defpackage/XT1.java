package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class XT1 extends YT1 {
    public static VT1 d(Iterator it) {
        return new C8817yQ(new C6390oi(it, 3));
    }

    public static int e(VT1 vt1) {
        Iterator it = vt1.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                TK.r();
                throw null;
            }
        }
        return i;
    }

    public static C2498Ya0 f(VT1 vt1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return new C2498Ya0(vt1, true, interfaceC0543Ff0);
    }

    public static Object g(VT1 vt1) {
        Iterator it = vt1.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static VT1 h(Object obj, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (obj == null) {
            return L30.a;
        }
        return new C1590Ph0(0, new C5776mF1(obj, 7), interfaceC0543Ff0);
    }

    public static String i(VT1 vt1, String str, InterfaceC0543Ff0 interfaceC0543Ff0, int i) {
        if ((i & 32) != 0) {
            interfaceC0543Ff0 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : vt1) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            AbstractC9107za.c(sb, obj, interfaceC0543Ff0);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static C2498Ya0 j(VT1 vt1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return new C2498Ya0(new C0893Io2(vt1, interfaceC0543Ff0), false, C3315cQ1.r0);
    }

    public static C8612xb0 k(VT1 vt1, VT1 vt12) {
        return new C8612xb0(new C6390oi(new VT1[]{vt1, vt12}, 0), C3315cQ1.p0, C3315cQ1.o0);
    }

    public static VT1 l(VT1 vt1, int i) {
        if (i >= 0) {
            return i == 0 ? L30.a : vt1 instanceof C10 ? ((C10) vt1).a(i) : new B10(vt1, i, 1);
        }
        throw new IllegalArgumentException(AbstractC5894mj.i("Requested element count ", i, " is less than zero.").toString());
    }

    public static List m(VT1 vt1) {
        Iterator it = vt1.iterator();
        if (!it.hasNext()) {
            return H30.N;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Collections.singletonList(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static List n(VT1 vt1) {
        ArrayList arrayList = new ArrayList();
        Iterator it = vt1.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static Set o(VT1 vt1) {
        Iterator it = vt1.iterator();
        if (!it.hasNext()) {
            return M30.N;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Collections.singleton(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }
}
