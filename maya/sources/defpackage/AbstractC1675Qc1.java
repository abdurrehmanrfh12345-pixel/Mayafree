package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Qc1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1675Qc1 {
    public static final R50 a = new R50("RESUME_TOKEN", 2);

    public static HT a(List list, long j, long j2) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            long j3 = ((GT) obj).b;
            if (j3 > j2 && j3 <= 60000 + j) {
                arrayList.add(obj);
            }
        }
        List l0 = SK.l0(SK.k0(arrayList, new IT(0)), 3);
        if (l0.size() < 3) {
            return new HT(0L, 0L, false);
        }
        long j4 = ((GT) SK.K(l0)).b - ((GT) SK.S(l0)).b;
        long f = BU2.f(j - ((GT) SK.K(l0)).b, 0L);
        if (!l0.isEmpty()) {
            Iterator it = l0.iterator();
            while (it.hasNext()) {
                if (!((GT) it.next()).a) {
                    break;
                }
            }
        }
        if (j4 <= 600000 && f <= 300000) {
            z = true;
            return new HT(j4, f, z);
        }
        z = false;
        return new HT(j4, f, z);
    }
}
