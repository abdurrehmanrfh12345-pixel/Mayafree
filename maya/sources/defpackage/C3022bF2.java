package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: bF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3022bF2 extends ZE2 {
    public static C3022bF2 s;
    public static C3022bF2 t;
    public static final Object u;
    public final Context i;
    public final C7063rP j;
    public final WorkDatabase k;
    public final C3773eF2 l;
    public final List m;
    public final PC1 n;
    public final C0123Be0 o;
    public boolean p = false;
    public BroadcastReceiver.PendingResult q;
    public final C2032Tn2 r;

    static {
        C7363sb1.t("WorkManagerImpl");
        s = null;
        t = null;
        u = new Object();
    }

    public C3022bF2(Context context, final C7063rP c7063rP, C3773eF2 c3773eF2, final WorkDatabase workDatabase, final List list, PC1 pc1, C2032Tn2 c2032Tn2) {
        byte b = 0;
        Context applicationContext = context.getApplicationContext();
        if (AbstractC2771aF2.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        C7363sb1 c7363sb1 = new C7363sb1(8, b);
        synchronized (C7363sb1.k0) {
            C7363sb1.l0 = c7363sb1;
        }
        this.i = applicationContext;
        this.l = c3773eF2;
        this.k = workDatabase;
        this.n = pc1;
        this.r = c2032Tn2;
        this.j = c7063rP;
        this.m = list;
        this.o = new C0123Be0(workDatabase, 19);
        final ExecutorC3331cU1 executorC3331cU1 = c3773eF2.a;
        int i = JO1.a;
        pc1.a(new T50() { // from class: IO1
            @Override // defpackage.T50
            public final void d(SE2 se2, boolean z) {
                executorC3331cU1.execute(new RunnableC6946qw(list, se2, c7063rP, workDatabase, 6));
            }
        });
        c3773eF2.a(new RunnableC4875ie0(applicationContext, this));
    }

    public static C3022bF2 l(Context context) {
        C3022bF2 c3022bF2;
        Object obj = u;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    c3022bF2 = s;
                    if (c3022bF2 == null) {
                        c3022bF2 = t;
                    }
                }
                return c3022bF2;
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        }
        if (c3022bF2 != null) {
            return c3022bF2;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    public final WW k(String str, C1739Qs1 c1739Qs1) {
        return new LE2(this, str, 2, Collections.singletonList(c1739Qs1)).d();
    }

    public final void m() {
        synchronized (u) {
            try {
                this.p = true;
                BroadcastReceiver.PendingResult pendingResult = this.q;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.q = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        ArrayList d;
        int i = C1684Qe2.S;
        Context context = this.i;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (d = C1684Qe2.d(context, jobScheduler)) != null && !d.isEmpty()) {
            Iterator it = d.iterator();
            while (it.hasNext()) {
                C1684Qe2.b(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
        WorkDatabase workDatabase = this.k;
        C6027nF2 u2 = workDatabase.u();
        WorkDatabase workDatabase2 = (WorkDatabase) u2.a;
        workDatabase2.b();
        C1372Ne2 c1372Ne2 = (C1372Ne2) u2.m;
        C0747He0 a = c1372Ne2.a();
        workDatabase2.c();
        try {
            a.d();
            workDatabase2.p();
            workDatabase2.k();
            c1372Ne2.e(a);
            JO1.b(this.j, workDatabase, this.m);
        } catch (Throwable th) {
            workDatabase2.k();
            c1372Ne2.e(a);
            throw th;
        }
    }
}
