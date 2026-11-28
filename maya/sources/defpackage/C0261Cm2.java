package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* renamed from: Cm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0261Cm2 {
    public static final C0261Cm2 a = new Object();
    public static final ArrayList b = new ArrayList();
    public static final ArrayList c = new ArrayList();
    public static final Set d = AbstractC7835uU1.h("find_tool", "run_tool");

    public static void a(List list) {
        C0261Cm2 c0261Cm2 = a;
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (c0261Cm2) {
            try {
                Iterator it = new C3076bT0(list).iterator();
                while (((ListIterator) ((WK1) it).O).hasPrevious()) {
                    String str = (String) ((ListIterator) ((WK1) it).O).previous();
                    ArrayList arrayList = c;
                    YK.y(arrayList, new K22(str, 13));
                    arrayList.add(0, new C1727Qp1(str, Long.valueOf(currentTimeMillis)));
                }
                while (true) {
                    ArrayList arrayList2 = c;
                    if (arrayList2.size() > 6) {
                        arrayList2.remove(arrayList2.size() - 1);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static List b(List list, List list2, Set set) {
        ArrayList d0 = SK.d0(list2, list);
        ArrayList arrayList = new ArrayList();
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = (String) next;
            if ((!AbstractC2396Xa2.p(str)) && !set.contains(str) && !d.contains(str)) {
                arrayList.add(next);
            }
        }
        return SK.l0(SK.E(arrayList), 4);
    }
}
