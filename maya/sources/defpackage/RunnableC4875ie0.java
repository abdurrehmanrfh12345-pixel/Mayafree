package defpackage;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: ie0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC4875ie0 implements Runnable {
    public static final long R;
    public final Context N;
    public final C3022bF2 O;
    public final C0123Be0 P;
    public int Q = 0;

    static {
        C7363sb1.t("ForceStopRunnable");
        R = TimeUnit.DAYS.toMillis(3650L);
    }

    public RunnableC4875ie0(Context context, C3022bF2 c3022bF2) {
        this.N = context.getApplicationContext();
        this.O = c3022bF2;
        this.P = c3022bF2.o;
    }

    public static void b(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long currentTimeMillis = System.currentTimeMillis() + R;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void a() {
        boolean z;
        int i;
        PendingIntent broadcast;
        List historicalProcessExitReasons;
        int reason;
        long timestamp;
        C0123Be0 c0123Be0 = this.P;
        C3022bF2 c3022bF2 = this.O;
        WorkDatabase workDatabase = c3022bF2.k;
        int i2 = C1684Qe2.S;
        Context context = this.N;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList d = C1684Qe2.d(context, jobScheduler);
        C1476Oe2 q = workDatabase.q();
        q.getClass();
        C2798aM1 g = C2798aM1.g(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        WorkDatabase workDatabase2 = (WorkDatabase) q.O;
        workDatabase2.b();
        Cursor n = workDatabase2.n(g, null);
        try {
            ArrayList arrayList = new ArrayList(n.getCount());
            while (n.moveToNext()) {
                arrayList.add(n.isNull(0) ? null : n.getString(0));
            }
            HashSet hashSet = new HashSet(d != null ? d.size() : 0);
            if (d != null && !d.isEmpty()) {
                Iterator it = d.iterator();
                while (it.hasNext()) {
                    JobInfo jobInfo = (JobInfo) it.next();
                    SE2 f = C1684Qe2.f(jobInfo);
                    if (f != null) {
                        hashSet.add(f.a);
                    } else {
                        C1684Qe2.b(jobScheduler, jobInfo.getId());
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!hashSet.contains((String) it2.next())) {
                        C7363sb1.m().getClass();
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (z) {
                workDatabase.c();
                try {
                    C6027nF2 u = workDatabase.u();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        u.q(-1L, (String) it3.next());
                    }
                    workDatabase.p();
                    workDatabase.k();
                } catch (Throwable th) {
                    throw th;
                }
            }
            workDatabase = c3022bF2.k;
            C6027nF2 u2 = workDatabase.u();
            C4526hF2 t = workDatabase.t();
            workDatabase.c();
            try {
                ArrayList j = u2.j();
                boolean z2 = !j.isEmpty();
                if (z2) {
                    Iterator it4 = j.iterator();
                    while (it4.hasNext()) {
                        String str = ((C5777mF2) it4.next()).a;
                        u2.y(1, str);
                        u2.z(-512, str);
                        u2.q(-1L, str);
                    }
                }
                WorkDatabase workDatabase3 = (WorkDatabase) t.O;
                workDatabase3.b();
                C1372Ne2 c1372Ne2 = (C1372Ne2) t.Q;
                C0747He0 a = c1372Ne2.a();
                workDatabase3.c();
                try {
                    a.d();
                    workDatabase3.p();
                    workDatabase3.k();
                    c1372Ne2.e(a);
                    workDatabase.p();
                    workDatabase.k();
                    boolean z3 = z2 || z;
                    Long m = ((WorkDatabase) c3022bF2.o.O).m().m("reschedule_needed");
                    if (m != null && m.longValue() == 1) {
                        C7363sb1.m().getClass();
                        c3022bF2.n();
                        C0123Be0 c0123Be02 = c3022bF2.o;
                        c0123Be02.getClass();
                        ((WorkDatabase) c0123Be02.O).m().q(new C6260oB1("reschedule_needed", 0L));
                        return;
                    }
                    try {
                        i = Build.VERSION.SDK_INT;
                        int i3 = i >= 31 ? 570425344 : 536870912;
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                        broadcast = PendingIntent.getBroadcast(context, -1, intent, i3);
                    } catch (IllegalArgumentException | SecurityException unused) {
                        C7363sb1.m().getClass();
                    }
                    if (i >= 30) {
                        if (broadcast != null) {
                            broadcast.cancel();
                        }
                        historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                        if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                            Long m2 = ((WorkDatabase) c0123Be0.O).m().m("last_force_stop_ms");
                            long longValue = m2 != null ? m2.longValue() : 0L;
                            for (int i4 = 0; i4 < historicalProcessExitReasons.size(); i4++) {
                                ApplicationExitInfo d2 = AbstractC4209g.d(historicalProcessExitReasons.get(i4));
                                reason = d2.getReason();
                                if (reason == 10) {
                                    timestamp = d2.getTimestamp();
                                    if (timestamp >= longValue) {
                                        C7363sb1.m().getClass();
                                        c3022bF2.n();
                                        c3022bF2.j.c.getClass();
                                        long currentTimeMillis = System.currentTimeMillis();
                                        c0123Be0.getClass();
                                        ((WorkDatabase) c0123Be0.O).m().q(new C6260oB1("last_force_stop_ms", Long.valueOf(currentTimeMillis)));
                                        return;
                                    }
                                }
                            }
                        }
                    } else if (broadcast == null) {
                        b(context);
                        C7363sb1.m().getClass();
                        c3022bF2.n();
                        c3022bF2.j.c.getClass();
                        long currentTimeMillis2 = System.currentTimeMillis();
                        c0123Be0.getClass();
                        ((WorkDatabase) c0123Be0.O).m().q(new C6260oB1("last_force_stop_ms", Long.valueOf(currentTimeMillis2)));
                        return;
                    }
                    if (z3) {
                        C7363sb1.m().getClass();
                        JO1.b(c3022bF2.j, c3022bF2.k, c3022bF2.m);
                    }
                } catch (Throwable th2) {
                    workDatabase3.k();
                    c1372Ne2.e(a);
                    throw th2;
                }
            } finally {
                workDatabase.k();
            }
        } finally {
            n.close();
            g.m();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean a;
        C3022bF2 c3022bF2 = this.O;
        try {
            c3022bF2.j.getClass();
            boolean isEmpty = TextUtils.isEmpty(null);
            Context context = this.N;
            if (isEmpty) {
                C7363sb1.m().getClass();
                a = true;
            } else {
                a = KC1.a(context);
                C7363sb1.m().getClass();
            }
            if (!a) {
                return;
            }
            while (true) {
                try {
                    AbstractC5587lU2.b(context);
                    C7363sb1.m().getClass();
                    try {
                        a();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e) {
                        int i = this.Q + 1;
                        this.Q = i;
                        if (i >= 3) {
                            String str = AbstractC8182vs2.a(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            C7363sb1.m().getClass();
                            IllegalStateException illegalStateException = new IllegalStateException(str, e);
                            c3022bF2.j.getClass();
                            throw illegalStateException;
                        }
                        C7363sb1.m().getClass();
                        try {
                            Thread.sleep(this.Q * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e2) {
                    C7363sb1.m().getClass();
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e2);
                    c3022bF2.j.getClass();
                    throw illegalStateException2;
                }
            }
        } finally {
            c3022bF2.m();
        }
    }
}
