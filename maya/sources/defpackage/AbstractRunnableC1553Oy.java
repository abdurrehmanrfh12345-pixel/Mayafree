package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: Oy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC1553Oy implements Runnable {
    public final WW N = new WW(1);

    public static void a(C3022bF2 c3022bF2, String str) {
        RunnableC7776uF2 b;
        WorkDatabase workDatabase = c3022bF2.k;
        C6027nF2 u = workDatabase.u();
        WW f = workDatabase.f();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            int l = u.l(str2);
            if (l != 3 && l != 4) {
                WorkDatabase workDatabase2 = (WorkDatabase) u.a;
                workDatabase2.b();
                C1372Ne2 c1372Ne2 = (C1372Ne2) u.e;
                C0747He0 a = c1372Ne2.a();
                if (str2 == null) {
                    a.B(1);
                } else {
                    a.q(1, str2);
                }
                workDatabase2.c();
                try {
                    a.d();
                    workDatabase2.p();
                } finally {
                    workDatabase2.k();
                    c1372Ne2.e(a);
                }
            }
            linkedList.addAll(f.m(str2));
        }
        PC1 pc1 = c3022bF2.n;
        synchronized (pc1.k) {
            C7363sb1.m().getClass();
            pc1.i.add(str);
            b = pc1.b(str);
        }
        PC1.d(b, 1);
        Iterator it = c3022bF2.m.iterator();
        while (it.hasNext()) {
            ((FO1) it.next()).a(str);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        WW ww = this.N;
        try {
            b();
            ww.r(WW.Q);
        } catch (Throwable th) {
            ww.r(new C1819Rm1(th));
        }
    }
}
