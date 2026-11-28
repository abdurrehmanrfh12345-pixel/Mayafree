package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class FT {
    public static final FT a = new Object();

    public static Set a(String str) {
        HashSet hashSet = new HashSet();
        Iterator it = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(str).toString(), new char[]{','}, 0, 6).iterator();
        while (it.hasNext()) {
            String obj = AbstractC1564Pa2.s0((String) it.next()).toString();
            if (obj.length() != 0) {
                int K = AbstractC1564Pa2.K(obj, '-', 0, false, 6);
                Integer k = AbstractC2292Wa2.k(10, K < 0 ? obj : obj.substring(0, K));
                M30 m30 = M30.N;
                if (k != null) {
                    int intValue = k.intValue();
                    if (K >= 0) {
                        obj = obj.substring(K + 1);
                    }
                    Integer k2 = AbstractC2292Wa2.k(10, obj);
                    if (k2 != null) {
                        int intValue2 = k2.intValue();
                        if (intValue >= 0 && intValue2 >= intValue && intValue2 - intValue <= 1024) {
                            if (intValue <= intValue2) {
                                while (true) {
                                    hashSet.add(Integer.valueOf(intValue));
                                    if (intValue != intValue2) {
                                        intValue++;
                                    }
                                }
                            }
                        }
                    }
                }
                return m30;
            }
        }
        return hashSet;
    }
}
