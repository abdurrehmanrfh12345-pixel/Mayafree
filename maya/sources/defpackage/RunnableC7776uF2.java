package defpackage;

import android.content.Context;
import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* renamed from: uF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC7776uF2 implements Runnable {
    public static final /* synthetic */ int e0 = 0;
    public final Context N;
    public final String O;
    public final C5777mF2 P;
    public DJ0 Q;
    public final C3773eF2 R;
    public final C7063rP T;
    public final C0555Fi0 U;
    public final InterfaceC5375ke0 V;
    public final WorkDatabase W;
    public final C6027nF2 X;
    public final WW Y;
    public final List Z;
    public String a0;
    public CJ0 S = new C9040zJ0();
    public final C8085vU1 b0 = new Object();
    public final C8085vU1 c0 = new Object();
    public volatile int d0 = -256;

    static {
        C7363sb1.t("WorkerWrapper");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [vU1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [vU1, java.lang.Object] */
    public RunnableC7776uF2(C6402ol c6402ol) {
        this.N = (Context) c6402ol.N;
        this.R = (C3773eF2) c6402ol.P;
        this.V = (InterfaceC5375ke0) c6402ol.O;
        C5777mF2 c5777mF2 = (C5777mF2) c6402ol.S;
        this.P = c5777mF2;
        this.O = c5777mF2.a;
        this.Q = null;
        C7063rP c7063rP = (C7063rP) c6402ol.Q;
        this.T = c7063rP;
        this.U = c7063rP.c;
        WorkDatabase workDatabase = (WorkDatabase) c6402ol.R;
        this.W = workDatabase;
        this.X = workDatabase.u();
        this.Y = workDatabase.f();
        this.Z = (List) c6402ol.T;
    }

    public final void a(CJ0 cj0) {
        boolean z = cj0 instanceof BJ0;
        C5777mF2 c5777mF2 = this.P;
        if (!z) {
            if (cj0 instanceof AJ0) {
                C7363sb1.m().getClass();
                c();
                return;
            }
            C7363sb1.m().getClass();
            if (c5777mF2.c()) {
                d();
                return;
            } else {
                g();
                return;
            }
        }
        C7363sb1.m().getClass();
        if (c5777mF2.c()) {
            d();
            return;
        }
        WW ww = this.Y;
        String str = this.O;
        C6027nF2 c6027nF2 = this.X;
        WorkDatabase workDatabase = this.W;
        workDatabase.c();
        try {
            c6027nF2.y(3, str);
            c6027nF2.x(str, ((BJ0) this.S).a);
            this.U.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = ww.m(str).iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (c6027nF2.l(str2) == 5 && ww.n(str2)) {
                    C7363sb1.m().getClass();
                    c6027nF2.y(1, str2);
                    c6027nF2.w(currentTimeMillis, str2);
                }
            }
            workDatabase.p();
            workDatabase.k();
            e(false);
        } catch (Throwable th) {
            workDatabase.k();
            e(false);
            throw th;
        }
    }

    public final void b() {
        if (h()) {
            return;
        }
        this.W.c();
        try {
            int l = this.X.l(this.O);
            this.W.t().j(this.O);
            if (l == 0) {
                e(false);
            } else if (l == 2) {
                a(this.S);
            } else if (!AbstractC8452wx2.a(l)) {
                this.d0 = -512;
                c();
            }
            this.W.p();
            this.W.k();
        } catch (Throwable th) {
            this.W.k();
            throw th;
        }
    }

    public final void c() {
        String str = this.O;
        C6027nF2 c6027nF2 = this.X;
        WorkDatabase workDatabase = this.W;
        workDatabase.c();
        try {
            c6027nF2.y(1, str);
            this.U.getClass();
            c6027nF2.w(System.currentTimeMillis(), str);
            c6027nF2.t(this.P.v, str);
            c6027nF2.q(-1L, str);
            workDatabase.p();
        } finally {
            workDatabase.k();
            e(true);
        }
    }

    public final void d() {
        String str = this.O;
        C6027nF2 c6027nF2 = this.X;
        WorkDatabase workDatabase = this.W;
        workDatabase.c();
        try {
            this.U.getClass();
            c6027nF2.w(System.currentTimeMillis(), str);
            WorkDatabase workDatabase2 = (WorkDatabase) c6027nF2.a;
            c6027nF2.y(1, str);
            workDatabase2.b();
            C1372Ne2 c1372Ne2 = (C1372Ne2) c6027nF2.j;
            C0747He0 a = c1372Ne2.a();
            if (str == null) {
                a.B(1);
            } else {
                a.q(1, str);
            }
            workDatabase2.c();
            try {
                a.d();
                workDatabase2.p();
                workDatabase2.k();
                c1372Ne2.e(a);
                c6027nF2.t(this.P.v, str);
                workDatabase2.b();
                c1372Ne2 = (C1372Ne2) c6027nF2.f;
                a = c1372Ne2.a();
                if (str == null) {
                    a.B(1);
                } else {
                    a.q(1, str);
                }
                workDatabase2.c();
                try {
                    a.d();
                    workDatabase2.p();
                    workDatabase2.k();
                    c1372Ne2.e(a);
                    c6027nF2.q(-1L, str);
                    workDatabase.p();
                } finally {
                }
            } finally {
            }
        } finally {
            workDatabase.k();
            e(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:3:0x0005, B:10:0x0033, B:12:0x003b, B:14:0x0047, B:15:0x0060, B:22:0x0074, B:23:0x007a, B:5:0x0021, B:7:0x0028), top: B:2:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047 A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:3:0x0005, B:10:0x0033, B:12:0x003b, B:14:0x0047, B:15:0x0060, B:22:0x0074, B:23:0x007a, B:5:0x0021, B:7:0x0028), top: B:2:0x0005, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(boolean z) {
        boolean z2;
        this.W.c();
        try {
            C6027nF2 u = this.W.u();
            u.getClass();
            C2798aM1 g = C2798aM1.g(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
            WorkDatabase workDatabase = (WorkDatabase) u.a;
            workDatabase.b();
            Cursor n = workDatabase.n(g, null);
            try {
                if (n.moveToFirst()) {
                    if (n.getInt(0) != 0) {
                        z2 = true;
                        if (!z2) {
                            AbstractC7919up1.a(this.N, RescheduleReceiver.class, false);
                        }
                        if (z) {
                            this.X.y(1, this.O);
                            this.X.z(this.d0, this.O);
                            this.X.q(-1L, this.O);
                        }
                        this.W.p();
                        this.W.k();
                        this.b0.j(Boolean.valueOf(z));
                    }
                }
                z2 = false;
                if (!z2) {
                }
                if (z) {
                }
                this.W.p();
                this.W.k();
                this.b0.j(Boolean.valueOf(z));
            } finally {
                n.close();
                g.m();
            }
        } catch (Throwable th) {
            this.W.k();
            throw th;
        }
    }

    public final void f() {
        if (this.X.l(this.O) == 2) {
            C7363sb1.m().getClass();
            e(true);
        } else {
            C7363sb1.m().getClass();
            e(false);
        }
    }

    public final void g() {
        String str = this.O;
        WorkDatabase workDatabase = this.W;
        workDatabase.c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (true) {
                boolean isEmpty = linkedList.isEmpty();
                C6027nF2 c6027nF2 = this.X;
                if (isEmpty) {
                    C9083zU c9083zU = ((C9040zJ0) this.S).a;
                    c6027nF2.t(this.P.v, str);
                    c6027nF2.x(str, c9083zU);
                    workDatabase.p();
                    return;
                }
                String str2 = (String) linkedList.remove();
                if (c6027nF2.l(str2) != 6) {
                    c6027nF2.y(4, str2);
                }
                linkedList.addAll(this.Y.m(str2));
            }
        } finally {
            workDatabase.k();
            e(false);
        }
    }

    public final boolean h() {
        if (this.d0 == -256) {
            return false;
        }
        C7363sb1.m().getClass();
        if (this.X.l(this.O) == 0) {
            e(false);
        } else {
            e(!AbstractC8452wx2.a(r0));
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        if ((r3.b == 1 && r3.k > 0) != false) goto L29;
     */
    /* JADX WARN: Type inference failed for: r7v8, types: [androidx.work.WorkerParameters, java.lang.Object] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        AbstractC6951qx0 abstractC6951qx0;
        boolean z2 = false;
        StringBuilder sb = new StringBuilder("Work [ id=");
        String str = this.O;
        sb.append(str);
        sb.append(", tags={ ");
        List<String> list = this.Z;
        boolean z3 = true;
        for (String str2 : list) {
            if (z3) {
                z3 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str2);
        }
        sb.append(" } ]");
        this.a0 = sb.toString();
        C5777mF2 c5777mF2 = this.P;
        if (h()) {
            return;
        }
        WorkDatabase workDatabase = this.W;
        workDatabase.c();
        try {
            if (c5777mF2.b == 1) {
                if (!c5777mF2.c()) {
                }
                this.U.getClass();
                if (System.currentTimeMillis() < c5777mF2.a()) {
                    C7363sb1.m().getClass();
                    e(true);
                    workDatabase.p();
                }
                workDatabase.p();
                workDatabase.k();
                boolean c = c5777mF2.c();
                C9083zU c9083zU = c5777mF2.e;
                C6027nF2 c6027nF2 = this.X;
                C7063rP c7063rP = this.T;
                if (!c) {
                    C7363sb1 c7363sb1 = c7063rP.e;
                    String str3 = c5777mF2.d;
                    c7363sb1.getClass();
                    int i = AbstractC7200rx0.a;
                    try {
                        abstractC6951qx0 = (AbstractC6951qx0) Class.forName(str3).getDeclaredConstructor(null).newInstance(null);
                    } catch (Exception unused) {
                        C7363sb1.m().getClass();
                        abstractC6951qx0 = null;
                    }
                    if (abstractC6951qx0 == null) {
                        C7363sb1.m().getClass();
                        g();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(c9083zU);
                    c6027nF2.getClass();
                    C2798aM1 g = C2798aM1.g(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                    if (str == null) {
                        g.B(1);
                    } else {
                        g.q(1, str);
                    }
                    WorkDatabase workDatabase2 = (WorkDatabase) c6027nF2.a;
                    workDatabase2.b();
                    Cursor n = workDatabase2.n(g, null);
                    try {
                        ArrayList arrayList2 = new ArrayList(n.getCount());
                        while (n.moveToNext()) {
                            arrayList2.add(C9083zU.a(n.isNull(0) ? null : n.getBlob(0)));
                        }
                        n.close();
                        g.m();
                        arrayList.addAll(arrayList2);
                        c9083zU = abstractC6951qx0.a(arrayList);
                    } catch (Throwable th) {
                        n.close();
                        g.m();
                        throw th;
                    }
                }
                UUID fromString = UUID.fromString(str);
                ExecutorService executorService = c7063rP.a;
                InterfaceC5375ke0 interfaceC5375ke0 = this.V;
                C3773eF2 c3773eF2 = this.R;
                RE2 re2 = new RE2(workDatabase, interfaceC5375ke0, c3773eF2);
                ?? obj = new Object();
                obj.a = fromString;
                obj.b = c9083zU;
                new HashSet(list);
                obj.c = executorService;
                obj.d = c3773eF2;
                C7526tF2 c7526tF2 = c7063rP.d;
                obj.e = c7526tF2;
                if (this.Q == null) {
                    Context context = this.N;
                    String str4 = c5777mF2.c;
                    c7526tF2.getClass();
                    this.Q = C7526tF2.a(context, str4, obj);
                }
                DJ0 dj0 = this.Q;
                if (dj0 == null) {
                    C7363sb1.m().getClass();
                    g();
                    return;
                }
                if (dj0.Q) {
                    C7363sb1.m().getClass();
                    g();
                    return;
                }
                dj0.Q = true;
                workDatabase.c();
                try {
                    if (c6027nF2.l(str) == 1) {
                        c6027nF2.y(2, str);
                        WorkDatabase workDatabase3 = (WorkDatabase) c6027nF2.a;
                        workDatabase3.b();
                        C1372Ne2 c1372Ne2 = (C1372Ne2) c6027nF2.i;
                        C0747He0 a = c1372Ne2.a();
                        if (str == null) {
                            a.B(1);
                        } else {
                            a.q(1, str);
                        }
                        workDatabase3.c();
                        try {
                            a.d();
                            workDatabase3.p();
                            workDatabase3.k();
                            c1372Ne2.e(a);
                            c6027nF2.z(-256, str);
                            z = true;
                        } catch (Throwable th2) {
                            workDatabase3.k();
                            c1372Ne2.e(a);
                            throw th2;
                        }
                    } else {
                        z = false;
                    }
                    workDatabase.p();
                    if (!z) {
                        f();
                        return;
                    }
                    if (h()) {
                        return;
                    }
                    PE2 pe2 = new PE2(this.N, this.P, this.Q, re2, this.R);
                    c3773eF2.d.execute(pe2);
                    C8085vU1 c8085vU1 = pe2.N;
                    RunnableC3154bm2 runnableC3154bm2 = new RunnableC3154bm2(8, this, c8085vU1);
                    ExecutorC5600lY executorC5600lY = new ExecutorC5600lY(1);
                    C8085vU1 c8085vU12 = this.c0;
                    c8085vU12.a(runnableC3154bm2, executorC5600lY);
                    c8085vU1.a(new RunnableC2622Zf0(this, c8085vU1, z2, 17), c3773eF2.d);
                    c8085vU12.a(new RunnableC3353ca(this, this.a0), c3773eF2.a);
                    return;
                } finally {
                }
            }
            f();
            workDatabase.p();
            C7363sb1.m().getClass();
        } finally {
            workDatabase.k();
        }
    }
}
