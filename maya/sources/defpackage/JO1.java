package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class JO1 {
    public static final /* synthetic */ int a = 0;

    static {
        C7363sb1.t("Schedulers");
    }

    public static void a(C6027nF2 c6027nF2, C0555Fi0 c0555Fi0, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            c0555Fi0.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c6027nF2.q(currentTimeMillis, ((C5777mF2) it.next()).a);
            }
        }
    }

    public static void b(C7063rP c7063rP, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        C6027nF2 u = workDatabase.u();
        workDatabase.c();
        try {
            ArrayList h = u.h();
            a(u, c7063rP.c, h);
            ArrayList g = u.g(c7063rP.i);
            a(u, c7063rP.c, g);
            g.addAll(h);
            ArrayList e = u.e();
            workDatabase.p();
            workDatabase.k();
            if (g.size() > 0) {
                C5777mF2[] c5777mF2Arr = (C5777mF2[]) g.toArray(new C5777mF2[g.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    FO1 fo1 = (FO1) it.next();
                    if (fo1.e()) {
                        fo1.c(c5777mF2Arr);
                    }
                }
            }
            if (e.size() > 0) {
                C5777mF2[] c5777mF2Arr2 = (C5777mF2[]) e.toArray(new C5777mF2[e.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    FO1 fo12 = (FO1) it2.next();
                    if (!fo12.e()) {
                        fo12.c(c5777mF2Arr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.k();
            throw th;
        }
    }
}
