package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public abstract class CP0 {
    public static final InterfaceC0216Cb1 a(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC1063Kf0 interfaceC1063Kf0) {
        return interfaceC0216Cb1.k(new NO(interfaceC1063Kf0));
    }

    public static boolean b(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        List<String> list = C5491l62.k;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (String str2 : list) {
            if (AbstractC2396Xa2.o(obj, str2) || (obj.length() > str2.length() && obj.regionMatches(true, 0, str2, 0, str2.length()) && !Character.isLetterOrDigit(obj.charAt(str2.length())))) {
                return true;
            }
        }
        return false;
    }

    public static Object c(Object obj, Map map) {
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static LinkedHashMap d(C1727Qp1... c1727Qp1Arr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(e(c1727Qp1Arr.length));
        k(linkedHashMap, c1727Qp1Arr);
        return linkedHashMap;
    }

    public static int e(int i) {
        return i < 0 ? i : i < 3 ? i + 1 : i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : Reader.READ_DONE;
    }

    public static Map f(C1727Qp1... c1727Qp1Arr) {
        if (c1727Qp1Arr.length <= 0) {
            return I30.N;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e(c1727Qp1Arr.length));
        k(linkedHashMap, c1727Qp1Arr);
        return linkedHashMap;
    }

    public static final InterfaceC0216Cb1 g(TO to, InterfaceC0216Cb1 interfaceC0216Cb1) {
        if (interfaceC0216Cb1.d(EG.k0)) {
            return interfaceC0216Cb1;
        }
        to.c0(1219399079);
        InterfaceC0216Cb1 interfaceC0216Cb12 = (InterfaceC0216Cb1) interfaceC0216Cb1.a(C9113zb1.b, new K(to, 10));
        to.r(false);
        return interfaceC0216Cb12;
    }

    public static final InterfaceC0216Cb1 h(TO to, InterfaceC0216Cb1 interfaceC0216Cb1) {
        to.b0(439770924);
        InterfaceC0216Cb1 g = g(to, interfaceC0216Cb1);
        to.r(false);
        return g;
    }

    public static Map i(Object obj, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.remove(obj);
        int size = linkedHashMap.size();
        if (size == 0) {
            return I30.N;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    public static C5491l62 j(EnumC7197rw1 enumC7197rw1, int i) {
        if (i == 3) {
            C4278gG1 c4278gG1 = C4278gG1.h;
            return AbstractC4088fV2.d(enumC7197rw1).a;
        }
        for (C5491l62 c5491l62 : C5491l62.j) {
            if (c5491l62.a == enumC7197rw1 && c5491l62.b == i) {
                return c5491l62;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final void k(HashMap hashMap, C1727Qp1[] c1727Qp1Arr) {
        for (C1727Qp1 c1727Qp1 : c1727Qp1Arr) {
            hashMap.put(c1727Qp1.N, c1727Qp1.O);
        }
    }

    public static Map l(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return I30.N;
        }
        if (size == 1) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) arrayList.get(0);
            return Collections.singletonMap(c1727Qp1.N, c1727Qp1.O);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1727Qp1 c1727Qp12 = (C1727Qp1) it.next();
            linkedHashMap.put(c1727Qp12.N, c1727Qp12.O);
        }
        return linkedHashMap;
    }

    public static Map m(Map map) {
        int size = map.size();
        if (size == 0) {
            return I30.N;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }
}
