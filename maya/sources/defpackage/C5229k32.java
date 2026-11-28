package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: k32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5229k32 {
    public static final C5229k32 c = new C5229k32(CP0.f(new C1727Qp1(1, 38), new C1727Qp1(4, 14), new C1727Qp1(9, 31), new C1727Qp1(21, 42), new C1727Qp1(28, 84), new C1727Qp1(36, 44), new C1727Qp1(51, 67), new C1727Qp1(71, 91), new C1727Qp1(80, 100)), CP0.f(new C1727Qp1(16, 6), new C1727Qp1(47, 26), new C1727Qp1(49, 11), new C1727Qp1(56, 53), new C1727Qp1(62, 19), new C1727Qp1(64, 60), new C1727Qp1(87, 24), new C1727Qp1(93, 73), new C1727Qp1(95, 75), new C1727Qp1(98, 78)));
    public final TreeMap a;
    public final TreeMap b;

    public C5229k32(Map map, Map map2) {
        TreeMap treeMap = new TreeMap(map);
        this.a = treeMap;
        this.b = new TreeMap(map2);
        for (Map.Entry entry : treeMap.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            int intValue2 = ((Number) entry.getValue()).intValue();
            if (1 > intValue || intValue >= 100 || 2 > intValue2 || intValue2 >= 101 || intValue2 <= intValue) {
                throw new IllegalArgumentException(AbstractC3637di0.k(intValue, intValue2, "ladder ", "->").toString());
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            int intValue3 = ((Number) entry2.getKey()).intValue();
            int intValue4 = ((Number) entry2.getValue()).intValue();
            if (2 > intValue3 || intValue3 >= 100 || 1 > intValue4 || intValue4 >= 99 || intValue4 >= intValue3) {
                throw new IllegalArgumentException(AbstractC3637di0.k(intValue3, intValue4, "snake ", "->").toString());
            }
        }
        Set keySet = this.a.keySet();
        if ((keySet instanceof Collection) && keySet.isEmpty()) {
            return;
        }
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            if (this.b.keySet().contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                throw new IllegalArgumentException("a square is both a ladder foot and a snake head".toString());
            }
        }
    }
}
