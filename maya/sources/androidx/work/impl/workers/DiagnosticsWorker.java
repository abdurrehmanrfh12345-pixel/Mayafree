package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import defpackage.BJ0;
import defpackage.BU2;
import defpackage.C1476Oe2;
import defpackage.C2798aM1;
import defpackage.C3022bF2;
import defpackage.C4275gF2;
import defpackage.C5777mF2;
import defpackage.C6027nF2;
import defpackage.C6527pF2;
import defpackage.C7363sb1;
import defpackage.C9083zU;
import defpackage.CJ0;
import defpackage.IQ;
import defpackage.QX;
import defpackage.ZE2;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public final BJ0 f() {
        C2798aM1 c2798aM1;
        C1476Oe2 c1476Oe2;
        C4275gF2 c4275gF2;
        C6527pF2 c6527pF2;
        int i;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        C3022bF2 l = C3022bF2.l(this.N);
        WorkDatabase workDatabase = l.k;
        C6027nF2 u = workDatabase.u();
        C4275gF2 s = workDatabase.s();
        C6527pF2 v = workDatabase.v();
        C1476Oe2 q = workDatabase.q();
        l.j.c.getClass();
        long currentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L);
        u.getClass();
        C2798aM1 g = C2798aM1.g(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        g.b0(1, currentTimeMillis);
        WorkDatabase workDatabase2 = (WorkDatabase) u.a;
        workDatabase2.b();
        Cursor n = workDatabase2.n(g, null);
        try {
            int g2 = ZE2.g(n, "id");
            int g3 = ZE2.g(n, "state");
            int g4 = ZE2.g(n, "worker_class_name");
            int g5 = ZE2.g(n, "input_merger_class_name");
            int g6 = ZE2.g(n, "input");
            int g7 = ZE2.g(n, "output");
            int g8 = ZE2.g(n, "initial_delay");
            int g9 = ZE2.g(n, "interval_duration");
            int g10 = ZE2.g(n, "flex_duration");
            int g11 = ZE2.g(n, "run_attempt_count");
            int g12 = ZE2.g(n, "backoff_policy");
            int g13 = ZE2.g(n, "backoff_delay_duration");
            int g14 = ZE2.g(n, "last_enqueue_time");
            int g15 = ZE2.g(n, "minimum_retention_duration");
            c2798aM1 = g;
            try {
                int g16 = ZE2.g(n, "schedule_requested_at");
                int g17 = ZE2.g(n, "run_in_foreground");
                int g18 = ZE2.g(n, "out_of_quota_policy");
                int g19 = ZE2.g(n, "period_count");
                int g20 = ZE2.g(n, "generation");
                int g21 = ZE2.g(n, "next_schedule_time_override");
                int g22 = ZE2.g(n, "next_schedule_time_override_generation");
                int g23 = ZE2.g(n, "stop_reason");
                int g24 = ZE2.g(n, "required_network_type");
                int g25 = ZE2.g(n, "requires_charging");
                int g26 = ZE2.g(n, "requires_device_idle");
                int g27 = ZE2.g(n, "requires_battery_not_low");
                int g28 = ZE2.g(n, "requires_storage_not_low");
                int g29 = ZE2.g(n, "trigger_content_update_delay");
                int g30 = ZE2.g(n, "trigger_max_content_delay");
                int g31 = ZE2.g(n, "content_uri_triggers");
                int i6 = g15;
                ArrayList arrayList = new ArrayList(n.getCount());
                while (n.moveToNext()) {
                    String string = n.isNull(g2) ? null : n.getString(g2);
                    int r = BU2.r(n.getInt(g3));
                    String string2 = n.isNull(g4) ? null : n.getString(g4);
                    String string3 = n.isNull(g5) ? null : n.getString(g5);
                    C9083zU a = C9083zU.a(n.isNull(g6) ? null : n.getBlob(g6));
                    C9083zU a2 = C9083zU.a(n.isNull(g7) ? null : n.getBlob(g7));
                    long j = n.getLong(g8);
                    long j2 = n.getLong(g9);
                    long j3 = n.getLong(g10);
                    int i7 = n.getInt(g11);
                    int o = BU2.o(n.getInt(g12));
                    long j4 = n.getLong(g13);
                    long j5 = n.getLong(g14);
                    int i8 = i6;
                    long j6 = n.getLong(i8);
                    int i9 = g2;
                    int i10 = g16;
                    long j7 = n.getLong(i10);
                    g16 = i10;
                    int i11 = g17;
                    if (n.getInt(i11) != 0) {
                        g17 = i11;
                        i = g18;
                        z = true;
                    } else {
                        g17 = i11;
                        i = g18;
                        z = false;
                    }
                    int q2 = BU2.q(n.getInt(i));
                    g18 = i;
                    int i12 = g19;
                    int i13 = n.getInt(i12);
                    g19 = i12;
                    int i14 = g20;
                    int i15 = n.getInt(i14);
                    g20 = i14;
                    int i16 = g21;
                    long j8 = n.getLong(i16);
                    g21 = i16;
                    int i17 = g22;
                    int i18 = n.getInt(i17);
                    g22 = i17;
                    int i19 = g23;
                    int i20 = n.getInt(i19);
                    g23 = i19;
                    int i21 = g24;
                    int p = BU2.p(n.getInt(i21));
                    g24 = i21;
                    int i22 = g25;
                    if (n.getInt(i22) != 0) {
                        g25 = i22;
                        i2 = g26;
                        z2 = true;
                    } else {
                        g25 = i22;
                        i2 = g26;
                        z2 = false;
                    }
                    if (n.getInt(i2) != 0) {
                        g26 = i2;
                        i3 = g27;
                        z3 = true;
                    } else {
                        g26 = i2;
                        i3 = g27;
                        z3 = false;
                    }
                    if (n.getInt(i3) != 0) {
                        g27 = i3;
                        i4 = g28;
                        z4 = true;
                    } else {
                        g27 = i3;
                        i4 = g28;
                        z4 = false;
                    }
                    if (n.getInt(i4) != 0) {
                        g28 = i4;
                        i5 = g29;
                        z5 = true;
                    } else {
                        g28 = i4;
                        i5 = g29;
                        z5 = false;
                    }
                    long j9 = n.getLong(i5);
                    g29 = i5;
                    int i23 = g30;
                    long j10 = n.getLong(i23);
                    g30 = i23;
                    int i24 = g31;
                    g31 = i24;
                    arrayList.add(new C5777mF2(string, r, string2, string3, a, a2, j, j2, j3, new IQ(p, z2, z3, z4, z5, j9, j10, BU2.b(n.isNull(i24) ? null : n.getBlob(i24))), i7, o, j4, j5, j6, j7, z, q2, i13, i15, j8, i18, i20));
                    g2 = i9;
                    i6 = i8;
                }
                n.close();
                c2798aM1.m();
                ArrayList j11 = u.j();
                ArrayList e = u.e();
                if (!arrayList.isEmpty()) {
                    C7363sb1 m = C7363sb1.m();
                    int i25 = QX.a;
                    m.getClass();
                    C7363sb1 m2 = C7363sb1.m();
                    c1476Oe2 = q;
                    c4275gF2 = s;
                    c6527pF2 = v;
                    QX.a(c4275gF2, c6527pF2, c1476Oe2, arrayList);
                    m2.getClass();
                } else {
                    c1476Oe2 = q;
                    c4275gF2 = s;
                    c6527pF2 = v;
                }
                if (!j11.isEmpty()) {
                    C7363sb1 m3 = C7363sb1.m();
                    int i26 = QX.a;
                    m3.getClass();
                    C7363sb1 m4 = C7363sb1.m();
                    QX.a(c4275gF2, c6527pF2, c1476Oe2, j11);
                    m4.getClass();
                }
                if (!e.isEmpty()) {
                    C7363sb1 m5 = C7363sb1.m();
                    int i27 = QX.a;
                    m5.getClass();
                    C7363sb1 m6 = C7363sb1.m();
                    QX.a(c4275gF2, c6527pF2, c1476Oe2, e);
                    m6.getClass();
                }
                return CJ0.a();
            } catch (Throwable th) {
                th = th;
                n.close();
                c2798aM1.m();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c2798aM1 = g;
        }
    }
}
