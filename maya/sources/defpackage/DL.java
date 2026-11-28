package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class DL implements T50 {
    public static final /* synthetic */ int S = 0;
    public final Context N;
    public final HashMap O = new HashMap();
    public final Object P = new Object();
    public final C0555Fi0 Q;
    public final C5954my R;

    static {
        C7363sb1.t("CommandHandler");
    }

    public DL(Context context, C0555Fi0 c0555Fi0, C5954my c5954my) {
        this.N = context;
        this.Q = c0555Fi0;
        this.R = c5954my;
    }

    public static SE2 b(Intent intent) {
        return new SE2(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void c(Intent intent, SE2 se2) {
        intent.putExtra("KEY_WORKSPEC_ID", se2.a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", se2.b);
    }

    public final void a(Intent intent, int i, C0541Fe2 c0541Fe2) {
        List<C92> list;
        int i2 = 2;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            C7363sb1 m = C7363sb1.m();
            Objects.toString(intent);
            m.getClass();
            KQ kq = new KQ(this.N, this.Q, i, c0541Fe2);
            ArrayList k = c0541Fe2.R.k.u().k();
            int i3 = CQ.a;
            Iterator it = k.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            while (it.hasNext()) {
                IQ iq = ((C5777mF2) it.next()).j;
                z |= iq.d;
                z2 |= iq.b;
                z3 |= iq.e;
                z4 |= iq.a != 1;
                if (z && z2 && z3 && z4) {
                    break;
                }
            }
            int i4 = ConstraintProxyUpdateReceiver.a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = kq.a;
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
            context.sendBroadcast(intent2);
            ArrayList arrayList = new ArrayList(k.size());
            kq.b.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it2 = k.iterator();
            while (it2.hasNext()) {
                C5777mF2 c5777mF2 = (C5777mF2) it2.next();
                if (currentTimeMillis >= c5777mF2.a() && (!c5777mF2.b() || kq.d.n(c5777mF2))) {
                    arrayList.add(c5777mF2);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C5777mF2 c5777mF22 = (C5777mF2) it3.next();
                String str = c5777mF22.a;
                SE2 d = AbstractC9086zU2.d(c5777mF22);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                c(intent3, d);
                C7363sb1.m().getClass();
                c0541Fe2.O.d.execute(new RunnableC5127jf(c0541Fe2, intent3, kq.c, i2));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            C7363sb1 m2 = C7363sb1.m();
            Objects.toString(intent);
            m2.getClass();
            c0541Fe2.R.n();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            C7363sb1.m().getClass();
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            SE2 b = b(intent);
            C7363sb1 m3 = C7363sb1.m();
            b.toString();
            m3.getClass();
            WorkDatabase workDatabase = c0541Fe2.R.k;
            workDatabase.c();
            try {
                C5777mF2 o = workDatabase.u().o(b.a);
                if (o == null) {
                    C7363sb1 m4 = C7363sb1.m();
                    b.toString();
                    m4.getClass();
                } else if (AbstractC8452wx2.a(o.b)) {
                    C7363sb1 m5 = C7363sb1.m();
                    b.toString();
                    m5.getClass();
                } else {
                    long a = o.a();
                    boolean b2 = o.b();
                    Context context2 = this.N;
                    if (b2) {
                        C7363sb1 m6 = C7363sb1.m();
                        b.toString();
                        m6.getClass();
                        AbstractC7995v8.b(context2, workDatabase, b, a);
                        Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                        intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                        c0541Fe2.O.d.execute(new RunnableC5127jf(c0541Fe2, intent4, i, i2));
                    } else {
                        C7363sb1 m7 = C7363sb1.m();
                        b.toString();
                        m7.getClass();
                        AbstractC7995v8.b(context2, workDatabase, b, a);
                    }
                    workDatabase.p();
                }
                return;
            } finally {
                workDatabase.k();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.P) {
                try {
                    SE2 b3 = b(intent);
                    C7363sb1 m8 = C7363sb1.m();
                    b3.toString();
                    m8.getClass();
                    if (this.O.containsKey(b3)) {
                        C7363sb1 m9 = C7363sb1.m();
                        b3.toString();
                        m9.getClass();
                    } else {
                        C7591tW c7591tW = new C7591tW(this.N, i, c0541Fe2, this.R.e(b3));
                        this.O.put(b3, c7591tW);
                        c7591tW.e();
                    }
                } finally {
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                C7363sb1 m10 = C7363sb1.m();
                intent.toString();
                m10.getClass();
                return;
            } else {
                SE2 b4 = b(intent);
                boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
                C7363sb1 m11 = C7363sb1.m();
                intent.toString();
                m11.getClass();
                d(b4, z5);
                return;
            }
        }
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        boolean containsKey = extras2.containsKey("KEY_WORKSPEC_GENERATION");
        C5954my c5954my = this.R;
        if (containsKey) {
            int i5 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            C92 c = c5954my.c(new SE2(string, i5));
            list = arrayList2;
            if (c != null) {
                arrayList2.add(c);
                list = arrayList2;
            }
        } else {
            list = c5954my.d(string);
        }
        for (C92 c92 : list) {
            C7363sb1.m().getClass();
            c0541Fe2.W.p(c92, -512);
            WorkDatabase workDatabase2 = c0541Fe2.R.k;
            int i6 = AbstractC7995v8.a;
            C1476Oe2 q = workDatabase2.q();
            SE2 se2 = c92.a;
            C1268Me2 r = q.r(se2);
            if (r != null) {
                AbstractC7995v8.a(this.N, se2, r.c);
                C7363sb1 m12 = C7363sb1.m();
                se2.toString();
                m12.getClass();
                WorkDatabase workDatabase3 = (WorkDatabase) q.O;
                workDatabase3.b();
                C1372Ne2 c1372Ne2 = (C1372Ne2) q.Q;
                C0747He0 a2 = c1372Ne2.a();
                String str2 = se2.a;
                if (str2 == null) {
                    a2.B(1);
                } else {
                    a2.q(1, str2);
                }
                a2.b0(2, se2.b);
                workDatabase3.c();
                try {
                    a2.d();
                    workDatabase3.p();
                } finally {
                    workDatabase3.k();
                    c1372Ne2.e(a2);
                }
            }
            c0541Fe2.d(se2, false);
        }
    }

    @Override // defpackage.T50
    public final void d(SE2 se2, boolean z) {
        synchronized (this.P) {
            try {
                C7591tW c7591tW = (C7591tW) this.O.remove(se2);
                this.R.c(se2);
                if (c7591tW != null) {
                    c7591tW.f(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
