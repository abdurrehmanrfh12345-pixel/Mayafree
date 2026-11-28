package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class UO2 {
    public static final C5300kL1 a = new C5300kL1(0.16f, 0.1f, 0.08f, 0.1f);

    /* JADX WARN: Type inference failed for: r4v1, types: [TL, java.lang.RuntimeException] */
    public static final TL a(InterfaceC0543Ff0 interfaceC0543Ff0, Object obj, TL tl) {
        try {
            interfaceC0543Ff0.l(obj);
        } catch (Throwable th) {
            if (tl == null || tl.getCause() == th) {
                return new RuntimeException("Exception in undelivered element handler for " + obj, th);
            }
            AbstractC4817iP2.c(tl, th);
        }
        return tl;
    }

    public static final void b(long j) {
        if (!(!f(j))) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
    }

    public static final void c(WorkDatabase workDatabase, C7063rP c7063rP, LE2 le2) {
        int i;
        ArrayList o = TK.o(le2);
        int i2 = 0;
        while (!o.isEmpty()) {
            if (o.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            List list = ((LE2) o.remove(TK.l(o))).d;
            if (list.isEmpty()) {
                i = 0;
            } else {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if ((!((AbstractC5277kF2) it.next()).b.j.h.isEmpty()) && (i = i + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
            i2 += i;
        }
        if (i2 == 0) {
            return;
        }
        C6027nF2 u = workDatabase.u();
        u.getClass();
        C2798aM1 g = C2798aM1.g(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase workDatabase2 = (WorkDatabase) u.a;
        workDatabase2.b();
        Cursor n = workDatabase2.n(g, null);
        try {
            int i3 = n.moveToFirst() ? n.getInt(0) : 0;
            n.close();
            g.m();
            int i4 = i3 + i2;
            int i5 = c7063rP.h;
            if (i4 > i5) {
                throw new IllegalArgumentException(AbstractC5894mj.m(AbstractC5894mj.p(i5, i3, "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", ";\nalready enqueued count: ", ";\ncurrent enqueue operation count: "), i2, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
            }
        } catch (Throwable th) {
            n.close();
            g.m();
            throw th;
        }
    }

    public static final long d(double d) {
        return g((float) d, 4294967296L);
    }

    public static final long e(int i) {
        return g(i, 4294967296L);
    }

    public static final boolean f(long j) {
        C7654tl2[] c7654tl2Arr = C7404sl2.b;
        return (j & 1095216660480L) == 0;
    }

    public static final long g(float f, long j) {
        long floatToIntBits = j | (Float.floatToIntBits(f) & 4294967295L);
        C7654tl2[] c7654tl2Arr = C7404sl2.b;
        return floatToIntBits;
    }
}
