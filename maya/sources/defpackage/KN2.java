package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class KN2 {
    public static final long[] a = {600000, 3600000, 10800000, 21600000, 43200000, 86400000};

    public static final int a(float f) {
        return ((int) (f >= 0.0f ? Math.ceil(f) : Math.floor(f))) * (-1);
    }

    public static float b(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC7722u20.b(edgeEffect);
        }
        return 0.0f;
    }

    public static C8113vb1 c(C7863ub1 c7863ub1, List list, long j) {
        long j2;
        Long valueOf;
        Object next;
        int i;
        if (c7863ub1 == null) {
            c7863ub1 = new C7863ub1(0, 7, 0, 0L);
        } else if (c7863ub1.c != 2) {
            c7863ub1 = c7863ub1.a > 0 ? new C7863ub1(1, 4, 0, j) : new C7863ub1(0, 7, 0, 0L);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            j2 = c7863ub1.b;
            if (!hasNext) {
                break;
            }
            Object next2 = it.next();
            long j3 = ((C7613tb1) next2).a;
            if (j3 > j2 && j3 <= 60000 + j) {
                arrayList.add(next2);
            }
        }
        if (arrayList.isEmpty()) {
            return new C8113vb1(c7863ub1, null);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next3 = it2.next();
            C7613tb1 c7613tb1 = (C7613tb1) next3;
            if (c7613tb1.d || j - c7613tb1.a > 600000) {
                arrayList2.add(next3);
            }
        }
        Iterator it3 = arrayList2.iterator();
        if (it3.hasNext()) {
            valueOf = Long.valueOf(((C7613tb1) it3.next()).a);
            while (it3.hasNext()) {
                Long valueOf2 = Long.valueOf(((C7613tb1) it3.next()).a);
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
        } else {
            valueOf = null;
        }
        if (valueOf != null) {
            j2 = valueOf.longValue();
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Object next4 = it4.next();
            if (((C7613tb1) next4).b) {
                arrayList3.add(next4);
            }
        }
        Iterator it5 = arrayList3.iterator();
        if (it5.hasNext()) {
            next = it5.next();
            if (it5.hasNext()) {
                long j4 = ((C7613tb1) next).a;
                do {
                    Object next5 = it5.next();
                    long j5 = ((C7613tb1) next5).a;
                    if (j4 < j5) {
                        next = next5;
                        j4 = j5;
                    }
                } while (it5.hasNext());
            }
        } else {
            next = null;
        }
        C7613tb1 c7613tb12 = (C7613tb1) next;
        return (c7613tb12 == null || (i = c7863ub1.a) >= 2) ? new C8113vb1(C7863ub1.a(c7863ub1, 0, j2, 5), null) : new C8113vb1(C7863ub1.a(c7863ub1, i + 1, j2, 4), c7613tb12);
    }

    public static void d(C0669Gk2 c0669Gk2, C2432Xj2 c2432Xj2, C2332Wk2 c2332Wk2, GD0 gd0, C1708Qk2 c1708Qk2, boolean z, InterfaceC8641xi1 interfaceC8641xi1) {
        if (z) {
            int g = interfaceC8641xi1.g(C4904il2.d(c0669Gk2.b));
            WF1 b = g < c2332Wk2.a.a.N.length() ? c2332Wk2.b(g) : g != 0 ? c2332Wk2.b(g - 1) : new WF1(0.0f, 0.0f, 1.0f, (int) (AbstractC3897ek2.b(c2432Xj2.b, c2432Xj2.g, c2432Xj2.h) & 4294967295L));
            long W = gd0.W(HO2.a(b.a, b.b));
            WF1 a2 = XU2.a(HO2.a(C7891ui1.e(W), C7891ui1.f(W)), KZ2.a(b.g(), b.d()));
            if (TX2.b((C1708Qk2) c1708Qk2.a.b.get(), c1708Qk2)) {
                c1708Qk2.b.g(a2);
            }
        }
    }

    public static float e(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC7722u20.c(edgeEffect, f, f2);
        }
        AbstractC7472t20.a(edgeEffect, f, f2);
        return f;
    }
}
