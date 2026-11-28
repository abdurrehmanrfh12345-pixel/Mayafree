package defpackage;

import android.database.Cursor;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;

/* loaded from: classes.dex */
public final class M40 implements Runnable {
    public final LE2 N;
    public final WW O;

    static {
        C7363sb1.t("EnqueueRunnable");
    }

    public M40(LE2 le2, WW ww) {
        this.N = le2;
        this.O = ww;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0195  */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(LE2 le2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        le2.getClass();
        String[] strArr = (String[]) LE2.e(le2).toArray(new String[0]);
        C3022bF2 c3022bF2 = le2.a;
        c3022bF2.j.c.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        boolean z10 = strArr != null && strArr.length > 0;
        WorkDatabase workDatabase = c3022bF2.k;
        if (z10) {
            z2 = false;
            z3 = false;
            z = true;
            for (String str : strArr) {
                C5777mF2 o = workDatabase.u().o(str);
                if (o == null) {
                    C7363sb1.m().getClass();
                    break;
                }
                int i = o.b;
                z &= i == 3;
                if (i == 4) {
                    z3 = true;
                } else if (i == 6) {
                    z2 = true;
                }
            }
        } else {
            z = true;
            z2 = false;
            z3 = false;
        }
        String str2 = le2.b;
        boolean z11 = !TextUtils.isEmpty(str2);
        if (z11 && !z10) {
            ArrayList p = workDatabase.u().p(str2);
            if (!p.isEmpty()) {
                int i2 = le2.c;
                if (i2 != 3 && i2 != 4) {
                    if (i2 == 2) {
                        Iterator it = p.iterator();
                        while (it.hasNext()) {
                            int i3 = ((C5527lF2) it.next()).b;
                            if (i3 != 1 && i3 != 2) {
                            }
                            z7 = true;
                            z6 = false;
                        }
                    }
                    new C1449Ny(c3022bF2, str2, false).run();
                    C6027nF2 u = workDatabase.u();
                    Iterator it2 = p.iterator();
                    while (it2.hasNext()) {
                        u.d(((C5527lF2) it2.next()).a);
                    }
                    z5 = true;
                    while (r9.hasNext()) {
                    }
                    z6 = z5;
                    z7 = true;
                    le2.g = z7;
                    return z6;
                }
                WW f = workDatabase.f();
                ArrayList arrayList = new ArrayList();
                Iterator it3 = p.iterator();
                while (it3.hasNext()) {
                    C5527lF2 c5527lF2 = (C5527lF2) it3.next();
                    String str3 = c5527lF2.a;
                    f.getClass();
                    Iterator it4 = it3;
                    C2798aM1 g = C2798aM1.g(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                    if (str3 == null) {
                        g.B(1);
                    } else {
                        g.q(1, str3);
                    }
                    WorkDatabase workDatabase2 = (WorkDatabase) f.O;
                    workDatabase2.b();
                    Cursor n = workDatabase2.n(g, null);
                    try {
                        if (n.moveToFirst()) {
                            z8 = false;
                            if (n.getInt(0) != 0) {
                                z9 = true;
                                if (!z9) {
                                    int i4 = c5527lF2.b;
                                    z &= i4 == 3 ? true : z8;
                                    if (i4 == 4) {
                                        z3 = true;
                                    } else if (i4 == 6) {
                                        z2 = true;
                                    }
                                    arrayList.add(c5527lF2.a);
                                }
                                it3 = it4;
                            }
                        } else {
                            z8 = false;
                        }
                        z9 = z8;
                        if (!z9) {
                        }
                        it3 = it4;
                    } finally {
                        n.close();
                        g.m();
                    }
                }
                z4 = false;
                ArrayList arrayList2 = arrayList;
                arrayList2 = arrayList;
                if (i2 == 4 && (z2 || z3)) {
                    C6027nF2 u2 = workDatabase.u();
                    Iterator it5 = u2.p(str2).iterator();
                    while (it5.hasNext()) {
                        u2.d(((C5527lF2) it5.next()).a);
                    }
                    z2 = false;
                    z3 = false;
                    arrayList2 = Collections.emptyList();
                }
                strArr = (String[]) arrayList2.toArray(strArr);
                z10 = strArr.length > 0;
                z5 = z4;
                for (AbstractC5277kF2 abstractC5277kF2 : le2.d) {
                    C5777mF2 c5777mF2 = abstractC5277kF2.b;
                    if (!z10 || z) {
                        c5777mF2.n = currentTimeMillis;
                    } else if (z3) {
                        c5777mF2.b = 4;
                    } else if (z2) {
                        c5777mF2.b = 6;
                    } else {
                        c5777mF2.b = 5;
                    }
                    if (c5777mF2.b == 1) {
                        z5 = true;
                    }
                    C6027nF2 u3 = workDatabase.u();
                    WorkDatabase workDatabase3 = (WorkDatabase) u3.a;
                    workDatabase3.b();
                    workDatabase3.c();
                    try {
                        ((VW) u3.b).g(c5777mF2);
                        workDatabase3.p();
                        workDatabase3.k();
                        UUID uuid = abstractC5277kF2.a;
                        if (z10) {
                            int length = strArr.length;
                            int i5 = 0;
                            while (i5 < length) {
                                boolean z12 = z5;
                                String[] strArr2 = strArr;
                                long j = currentTimeMillis;
                                TW tw = new TW(uuid.toString(), strArr[i5]);
                                WW f2 = workDatabase.f();
                                WorkDatabase workDatabase4 = (WorkDatabase) f2.O;
                                workDatabase4.b();
                                workDatabase4.c();
                                try {
                                    ((VW) f2.P).g(tw);
                                    workDatabase4.p();
                                    workDatabase4.k();
                                    i5++;
                                    z5 = z12;
                                    strArr = strArr2;
                                    currentTimeMillis = j;
                                } finally {
                                }
                            }
                        }
                        String[] strArr3 = strArr;
                        boolean z13 = z5;
                        long j2 = currentTimeMillis;
                        workDatabase.v().h(uuid.toString(), abstractC5277kF2.c);
                        if (z11) {
                            C4275gF2 s = workDatabase.s();
                            C4024fF2 c4024fF2 = new C4024fF2(str2, uuid.toString());
                            WorkDatabase workDatabase5 = (WorkDatabase) s.O;
                            workDatabase5.b();
                            workDatabase5.c();
                            try {
                                ((VW) s.P).g(c4024fF2);
                                workDatabase5.p();
                            } finally {
                            }
                        }
                        z5 = z13;
                        strArr = strArr3;
                        currentTimeMillis = j2;
                    } finally {
                    }
                }
                z6 = z5;
                z7 = true;
                le2.g = z7;
                return z6;
            }
        }
        z4 = false;
        z5 = z4;
        while (r9.hasNext()) {
        }
        z6 = z5;
        z7 = true;
        le2.g = z7;
        return z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        WW ww = this.O;
        LE2 le2 = this.N;
        try {
            le2.getClass();
            C3022bF2 c3022bF2 = le2.a;
            HashSet hashSet = new HashSet();
            hashSet.addAll(le2.e);
            HashSet e = LE2.e(le2);
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.removeAll(le2.e);
                    z = false;
                    break;
                } else if (e.contains((String) it.next())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                throw new IllegalStateException("WorkContinuation has cycles (" + le2 + ")");
            }
            WorkDatabase workDatabase = c3022bF2.k;
            workDatabase.c();
            try {
                UO2.c(workDatabase, c3022bF2.j, le2);
                boolean a = a(le2);
                workDatabase.p();
                if (a) {
                    AbstractC7919up1.a(c3022bF2.i, RescheduleReceiver.class, true);
                    JO1.b(c3022bF2.j, c3022bF2.k, c3022bF2.m);
                }
                ww.r(WW.Q);
            } finally {
                workDatabase.k();
            }
        } catch (Throwable th) {
            ww.r(new C1819Rm1(th));
        }
    }
}
