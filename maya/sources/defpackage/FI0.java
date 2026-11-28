package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class FI0 {
    public static final Set a = AbstractC7835uU1.h(1, 3, 5);

    public static ArrayList a(long j, ArrayList arrayList) {
        long j2 = j - 5184000000L;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            EI0 ei0 = (EI0) it.next();
            long j3 = ei0.c;
            if (j3 >= j2 && j3 <= j) {
                if (a.contains(Integer.valueOf(ei0.b))) {
                    StringBuilder sb = new StringBuilder();
                    String str = ei0.a;
                    int length = str.length();
                    for (int i = 0; i < length; i++) {
                        char charAt = str.charAt(i);
                        if (Character.isDigit(charAt)) {
                            sb.append(charAt);
                        }
                    }
                    String q0 = AbstractC1564Pa2.q0(10, sb.toString());
                    if (q0.length() >= 6) {
                        Integer num = (Integer) hashMap.get(q0);
                        if (num == null) {
                            num = 0;
                        }
                        hashMap.put(q0, Integer.valueOf(num.intValue() + 1));
                        EI0 ei02 = (EI0) hashMap2.get(q0);
                        if ((ei02 != null ? ei02.c : Long.MIN_VALUE) < ei0.c) {
                            hashMap2.put(q0, ei0);
                        }
                    }
                }
            }
        }
        List l0 = SK.l0(SK.k0(hashMap.keySet(), new C7639ti(new F10(hashMap, 2), hashMap2)), 12);
        ArrayList arrayList2 = new ArrayList(UK.t(l0, 10));
        Iterator it2 = l0.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((EI0) hashMap2.get((String) it2.next())).a);
        }
        return arrayList2;
    }
}
