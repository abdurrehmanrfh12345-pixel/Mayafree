package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;

/* renamed from: Qe2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1684Qe2 implements FO1 {
    public static final /* synthetic */ int S = 0;
    public final Context N;
    public final JobScheduler O;
    public final C1580Pe2 P;
    public final WorkDatabase Q;
    public final C7063rP R;

    static {
        C7363sb1.t("SystemJobScheduler");
    }

    public C1684Qe2(Context context, WorkDatabase workDatabase, C7063rP c7063rP) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        C1580Pe2 c1580Pe2 = new C1580Pe2(context, c7063rP.c);
        this.N = context;
        this.O = jobScheduler;
        this.P = c1580Pe2;
        this.Q = workDatabase;
        this.R = c7063rP;
    }

    public static void b(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable unused) {
            C7363sb1 m = C7363sb1.m();
            String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i));
            m.getClass();
        }
    }

    public static ArrayList d(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable unused) {
            C7363sb1.m().getClass();
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : list) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static SE2 f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new SE2(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.FO1
    public final void a(String str) {
        ArrayList arrayList;
        Context context = this.N;
        JobScheduler jobScheduler = this.O;
        ArrayList d = d(context, jobScheduler);
        if (d == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            Iterator it = d.iterator();
            while (it.hasNext()) {
                JobInfo jobInfo = (JobInfo) it.next();
                SE2 f = f(jobInfo);
                if (f != null && str.equals(f.a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            b(jobScheduler, ((Integer) it2.next()).intValue());
        }
        C1476Oe2 q = this.Q.q();
        WorkDatabase workDatabase = (WorkDatabase) q.O;
        workDatabase.b();
        C1372Ne2 c1372Ne2 = (C1372Ne2) q.R;
        C0747He0 a = c1372Ne2.a();
        if (str == null) {
            a.B(1);
        } else {
            a.q(1, str);
        }
        workDatabase.c();
        try {
            a.d();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c1372Ne2.e(a);
        }
    }

    @Override // defpackage.FO1
    public final void c(C5777mF2... c5777mF2Arr) {
        int intValue;
        C7063rP c7063rP = this.R;
        WorkDatabase workDatabase = this.Q;
        final C4804iM1 c4804iM1 = new C4804iM1(workDatabase, 29);
        for (C5777mF2 c5777mF2 : c5777mF2Arr) {
            workDatabase.c();
            try {
                C5777mF2 o = workDatabase.u().o(c5777mF2.a);
                if (o == null) {
                    C7363sb1.m().getClass();
                    workDatabase.p();
                } else if (o.b != 1) {
                    C7363sb1.m().getClass();
                    workDatabase.p();
                } else {
                    SE2 d = AbstractC9086zU2.d(c5777mF2);
                    C1268Me2 r = workDatabase.q().r(d);
                    if (r != null) {
                        intValue = r.c;
                    } else {
                        c7063rP.getClass();
                        final int i = c7063rP.g;
                        intValue = ((Number) ((WorkDatabase) c4804iM1.O).o(new Callable() { // from class: Is0
                            public final /* synthetic */ int b = 0;

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                WorkDatabase workDatabase2 = (WorkDatabase) C4804iM1.this.O;
                                Long m = workDatabase2.m().m("next_job_scheduler_id");
                                int longValue = m != null ? (int) m.longValue() : 0;
                                workDatabase2.m().q(new C6260oB1("next_job_scheduler_id", Long.valueOf(longValue != Integer.MAX_VALUE ? longValue + 1 : 0)));
                                int i2 = this.b;
                                if (i2 > longValue || longValue > i) {
                                    workDatabase2.m().q(new C6260oB1("next_job_scheduler_id", Long.valueOf(i2 + 1)));
                                    longValue = i2;
                                }
                                return Integer.valueOf(longValue);
                            }
                        })).intValue();
                    }
                    if (r == null) {
                        workDatabase.q().u(new C1268Me2(d.a, d.b, intValue));
                    }
                    g(c5777mF2, intValue);
                    workDatabase.p();
                }
            } finally {
                workDatabase.k();
            }
        }
    }

    @Override // defpackage.FO1
    public final boolean e() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(C5777mF2 c5777mF2, int i) {
        int i2;
        JobScheduler jobScheduler = this.O;
        C1580Pe2 c1580Pe2 = this.P;
        c1580Pe2.getClass();
        IQ iq = c5777mF2.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", c5777mF2.a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", c5777mF2.t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c5777mF2.c());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i, c1580Pe2.a).setRequiresCharging(iq.b);
        boolean z = iq.c;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z).setExtras(persistableBundle);
        int i3 = Build.VERSION.SDK_INT;
        int i4 = iq.a;
        if (i3 < 30 || i4 != 6) {
            int C = AbstractC8195vw.C(i4);
            if (C != 0) {
                if (C != 1) {
                    if (C != 2) {
                        i2 = 3;
                        if (C != 3) {
                            i2 = 4;
                            if (C != 4) {
                                C7363sb1 m = C7363sb1.m();
                                switch (i4) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                        m.getClass();
                                        break;
                                    default:
                                        throw null;
                                }
                            }
                        }
                    } else {
                        i2 = 2;
                    }
                }
                i2 = 1;
            } else {
                i2 = 0;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!z) {
            extras.setBackoffCriteria(c5777mF2.m, c5777mF2.l == 2 ? 0 : 1);
        }
        long a = c5777mF2.a();
        c1580Pe2.b.getClass();
        long max = Math.max(a - System.currentTimeMillis(), 0L);
        if (i3 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!c5777mF2.q) {
            extras.setImportantWhileForeground(true);
        }
        Set<HQ> set = iq.h;
        if (!set.isEmpty()) {
            for (HQ hq : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(hq.a, hq.b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(iq.f);
            extras.setTriggerContentMaxDelay(iq.g);
        }
        extras.setPersisted(false);
        int i5 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(iq.d);
        extras.setRequiresStorageNotLow(iq.e);
        Object[] objArr = c5777mF2.k > 0;
        Object[] objArr2 = max > 0;
        if (i5 >= 31 && c5777mF2.q && objArr == false && objArr2 == false) {
            extras.setExpedited(true);
        }
        JobInfo build = extras.build();
        C7363sb1.m().getClass();
        try {
            if (jobScheduler.schedule(build) == 0) {
                C7363sb1.m().getClass();
                if (c5777mF2.q && c5777mF2.r == 1) {
                    c5777mF2.q = false;
                    C7363sb1.m().getClass();
                    g(c5777mF2, i);
                }
            }
        } catch (IllegalStateException e) {
            ArrayList d = d(this.N, jobScheduler);
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(d != null ? d.size() : 0), Integer.valueOf(this.Q.u().k().size()), Integer.valueOf(this.R.i));
            C7363sb1.m().getClass();
            throw new IllegalStateException(format, e);
        } catch (Throwable unused) {
            C7363sb1 m2 = C7363sb1.m();
            c5777mF2.toString();
            m2.getClass();
        }
    }
}
