package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class GD1 {
    public static volatile Map a = I30.N;

    public static boolean a(String str) {
        CharSequence charSequence = (CharSequence) a.get(str);
        return !(charSequence == null || charSequence.length() == 0);
    }

    public static boolean b(HashMap hashMap) {
        Set keySet = hashMap.keySet();
        List list = FD1.a;
        if (!keySet.containsAll(list)) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CharSequence charSequence = (CharSequence) hashMap.get((String) it.next());
                if (charSequence == null || charSequence.length() == 0) {
                    return false;
                }
            }
        }
        a = CP0.m(hashMap);
        return true;
    }

    public static String c(String str, C1727Qp1... c1727Qp1Arr) {
        String str2 = (String) a.get(str);
        if (str2 != null) {
            return c1727Qp1Arr.length == 0 ? str2 : OZ2.a(new C6428or1(c1727Qp1Arr, 7), str2);
        }
        throw new C3027bH(str);
    }
}
