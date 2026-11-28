package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class P10 {
    public static final Map a = CP0.f(new C1727Qp1("Sulafat", 261), new C1727Qp1("Autonoe", 253), new C1727Qp1("Leda", 245), new C1727Qp1("Zephyr", 233), new C1727Qp1("Kore", 231), new C1727Qp1("Aoede", 226), new C1727Qp1("Vindemiatrix", 226), new C1727Qp1("Despina", 224), new C1727Qp1("Laomedeia", 212), new C1727Qp1("Erinome", 205), new C1727Qp1("Callirrhoe", 197), new C1727Qp1("Gacrux", 168), new C1727Qp1("Pulcherrima", 161), new C1727Qp1("Achernar", 156), new C1727Qp1("Fenrir", 137), new C1727Qp1("Rasalgethi", 129), new C1727Qp1("Orus", 128), new C1727Qp1("Alnilam", 118), new C1727Qp1("Puck", 117), new C1727Qp1("Achird", 107), new C1727Qp1("Sadachbia", 106), new C1727Qp1("Algieba", 103), new C1727Qp1("Sadaltager", 101), new C1727Qp1("Schedar", 100), new C1727Qp1("Zubenelgenubi", 100), new C1727Qp1("Umbriel", 101), new C1727Qp1("Charon", 99), new C1727Qp1("Enceladus", 95), new C1727Qp1("Algenib", 92), new C1727Qp1("Iapetus", 83));
    public static final List b = TK.m("Zephyr", "Aoede");

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        if (r5 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str, String str2, boolean z) {
        String str3;
        Object obj;
        Object obj2 = null;
        if (str2 != null && (str3 = AbstractC1564Pa2.s0(str2).toString()) != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
        }
        str3 = "Aoede";
        if (!str.equalsIgnoreCase(str3)) {
            return null;
        }
        if (z) {
            Iterator it = b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (!AbstractC2396Xa2.o((String) next, str3)) {
                    obj2 = next;
                    break;
                }
            }
            return (String) obj2;
        }
        ArrayList arrayList = AbstractC2688Zv2.c;
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C3702dy2) it2.next()).a);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (!AbstractC2396Xa2.o((String) next2, str3)) {
                arrayList3.add(next2);
            }
        }
        if (arrayList3.isEmpty()) {
            return null;
        }
        Map map = a;
        Iterator it4 = map.entrySet().iterator();
        while (true) {
            if (!it4.hasNext()) {
                obj = null;
                break;
            }
            obj = it4.next();
            if (AbstractC2396Xa2.o((String) ((Map.Entry) obj).getKey(), str3)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null) {
            return (String) SK.K(arrayList3);
        }
        int intValue = ((Number) entry.getValue()).intValue();
        Iterator it5 = arrayList3.iterator();
        if (it5.hasNext()) {
            obj2 = it5.next();
            if (it5.hasNext()) {
                Integer num = (Integer) map.get((String) obj2);
                int abs = Math.abs((num != null ? num.intValue() : intValue) - intValue);
                do {
                    Object next3 = it5.next();
                    Integer num2 = (Integer) map.get((String) next3);
                    int abs2 = Math.abs((num2 != null ? num2.intValue() : intValue) - intValue);
                    if (abs < abs2) {
                        obj2 = next3;
                        abs = abs2;
                    }
                } while (it5.hasNext());
            }
        }
        return (String) obj2;
    }
}
