package defpackage;

import android.database.Cursor;
import androidx.compose.material3.internal.a;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;

/* renamed from: nF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6027nF2 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public final Object n;

    public C6027nF2(WorkDatabase workDatabase) {
        this.a = workDatabase;
        this.b = new VW(workDatabase, 5);
        new C1372Ne2(workDatabase, 12);
        this.c = new C1372Ne2(workDatabase, 13);
        this.d = new C1372Ne2(workDatabase, 14);
        this.e = new C1372Ne2(workDatabase, 15);
        this.f = new C1372Ne2(workDatabase, 16);
        this.g = new C1372Ne2(workDatabase, 17);
        this.h = new C1372Ne2(workDatabase, 18);
        this.i = new C1372Ne2(workDatabase, 19);
        this.j = new C1372Ne2(workDatabase, 4);
        new C1372Ne2(workDatabase, 5);
        this.k = new C1372Ne2(workDatabase, 6);
        this.l = new C1372Ne2(workDatabase, 7);
        this.m = new C1372Ne2(workDatabase, 8);
        new C1372Ne2(workDatabase, 9);
        new C1372Ne2(workDatabase, 10);
        this.n = new C1372Ne2(workDatabase, 11);
    }

    public Object A(float f, CS cs) {
        Object value = ((C3419cq1) this.g).getValue();
        Object c = c(s(), f, value);
        boolean booleanValue = ((Boolean) ((InterfaceC0543Ff0) this.d).l(c)).booleanValue();
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        if (booleanValue) {
            Object b = a.b(this, c, f, cs);
            return b == enumC7579tT ? b : c0589Fq2;
        }
        Object b2 = a.b(this, value, f, cs);
        return b2 == enumC7579tT ? b2 : c0589Fq2;
    }

    public void B(C8064vP0 c8064vP0, Object obj) {
        if (TX2.b(f(), c8064vP0)) {
            return;
        }
        ((C3419cq1) this.m).setValue(c8064vP0);
        C4625he1 c4625he1 = ((C2386Wy0) this.e).b;
        boolean e = c4625he1.e(null);
        if (e) {
            try {
                C7749u9 c7749u9 = (C7749u9) this.n;
                float d = f().d(obj);
                if (!Float.isNaN(d)) {
                    C7749u9.a(c7749u9, d);
                    v(null);
                }
                u(obj);
            } finally {
                c4625he1.f(null);
            }
        }
        if (e) {
            return;
        }
        v(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(EnumC2407Xd1 enumC2407Xd1, C7999v9 c7999v9, CS cs) {
        C6500p9 c6500p9;
        int i;
        Throwable th;
        C6027nF2 c6027nF2;
        Object a;
        Object a2;
        if (cs instanceof C6500p9) {
            c6500p9 = (C6500p9) cs;
            int i2 = c6500p9.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6500p9.T = i2 - Integer.MIN_VALUE;
                Object obj = c6500p9.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6500p9.T;
                if (i != 0) {
                    LX2.c(obj);
                    try {
                        C2386Wy0 c2386Wy0 = (C2386Wy0) this.e;
                        try {
                            Z6 z6 = new Z6(this, c7999v9, null, 2);
                            c6500p9.Q = this;
                            c6500p9.T = 1;
                            try {
                                c2386Wy0.getClass();
                                if (AbstractC5815mP0.c(new C2282Vy0(enumC2407Xd1, c2386Wy0, z6, null), c6500p9) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c6027nF2 = this;
                            } catch (Throwable th2) {
                                th = th2;
                                th = th;
                                c6027nF2 = this;
                                C8064vP0 f = c6027nF2.f();
                                C2559Yp1 c2559Yp1 = (C2559Yp1) c6027nF2.j;
                                a = f.a(c2559Yp1.h());
                                if (a != null && Math.abs(c2559Yp1.h() - c6027nF2.f().d(a)) <= 0.5f && ((Boolean) ((InterfaceC0543Ff0) c6027nF2.d).l(a)).booleanValue()) {
                                    c6027nF2.u(a);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            c6027nF2 = this;
                            C8064vP0 f2 = c6027nF2.f();
                            C2559Yp1 c2559Yp12 = (C2559Yp1) c6027nF2.j;
                            a = f2.a(c2559Yp12.h());
                            if (a != null) {
                                c6027nF2.u(a);
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6027nF2 = c6500p9.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th5) {
                        th = th5;
                        C8064vP0 f22 = c6027nF2.f();
                        C2559Yp1 c2559Yp122 = (C2559Yp1) c6027nF2.j;
                        a = f22.a(c2559Yp122.h());
                        if (a != null) {
                        }
                        throw th;
                    }
                }
                C8064vP0 f3 = c6027nF2.f();
                C2559Yp1 c2559Yp13 = (C2559Yp1) c6027nF2.j;
                a2 = f3.a(c2559Yp13.h());
                if (a2 != null && Math.abs(c2559Yp13.h() - c6027nF2.f().d(a2)) <= 0.5f && ((Boolean) ((InterfaceC0543Ff0) c6027nF2.d).l(a2)).booleanValue()) {
                    c6027nF2.u(a2);
                }
                return C0589Fq2.a;
            }
        }
        c6500p9 = new C6500p9(this, cs);
        Object obj2 = c6500p9.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6500p9.T;
        if (i != 0) {
        }
        C8064vP0 f32 = c6027nF2.f();
        C2559Yp1 c2559Yp132 = (C2559Yp1) c6027nF2.j;
        a2 = f32.a(c2559Yp132.h());
        if (a2 != null) {
            c6027nF2.u(a2);
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(Object obj, EnumC2407Xd1 enumC2407Xd1, InterfaceC1167Lf0 interfaceC1167Lf0, CS cs) {
        C7249s9 c7249s9;
        int i;
        C6027nF2 c6027nF2;
        Object a;
        Object a2;
        if (cs instanceof C7249s9) {
            c7249s9 = (C7249s9) cs;
            int i2 = c7249s9.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7249s9.T = i2 - Integer.MIN_VALUE;
                C7249s9 c7249s92 = c7249s9;
                Object obj2 = c7249s92.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7249s92.T;
                CS cs2 = null;
                if (i != 0) {
                    LX2.c(obj2);
                    if (!f().a.containsKey(obj)) {
                        u(obj);
                        return C0589Fq2.a;
                    }
                    try {
                        C2386Wy0 c2386Wy0 = (C2386Wy0) this.e;
                        C8229w4 c8229w4 = new C8229w4(this, obj, interfaceC1167Lf0, cs2, 1);
                        c7249s92.Q = this;
                        c7249s92.T = 1;
                        c2386Wy0.getClass();
                        if (AbstractC5815mP0.c(new C2282Vy0(enumC2407Xd1, c2386Wy0, c8229w4, null), c7249s92) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6027nF2 = this;
                    } catch (Throwable th) {
                        th = th;
                        c6027nF2 = this;
                        c6027nF2.v(null);
                        C8064vP0 f = c6027nF2.f();
                        C2559Yp1 c2559Yp1 = (C2559Yp1) c6027nF2.j;
                        a = f.a(c2559Yp1.h());
                        if (a != null) {
                            c6027nF2.u(a);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6027nF2 = c7249s92.Q;
                    try {
                        LX2.c(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        c6027nF2.v(null);
                        C8064vP0 f2 = c6027nF2.f();
                        C2559Yp1 c2559Yp12 = (C2559Yp1) c6027nF2.j;
                        a = f2.a(c2559Yp12.h());
                        if (a != null && Math.abs(c2559Yp12.h() - c6027nF2.f().d(a)) <= 0.5f && ((Boolean) ((InterfaceC0543Ff0) c6027nF2.d).l(a)).booleanValue()) {
                            c6027nF2.u(a);
                        }
                        throw th;
                    }
                }
                c6027nF2.v(null);
                C8064vP0 f3 = c6027nF2.f();
                C2559Yp1 c2559Yp13 = (C2559Yp1) c6027nF2.j;
                a2 = f3.a(c2559Yp13.h());
                if (a2 != null && Math.abs(c2559Yp13.h() - c6027nF2.f().d(a2)) <= 0.5f && ((Boolean) ((InterfaceC0543Ff0) c6027nF2.d).l(a2)).booleanValue()) {
                    c6027nF2.u(a2);
                }
                return C0589Fq2.a;
            }
        }
        c7249s9 = new C7249s9(this, cs);
        C7249s9 c7249s922 = c7249s9;
        Object obj22 = c7249s922.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7249s922.T;
        CS cs22 = null;
        if (i != 0) {
        }
        c6027nF2.v(null);
        C8064vP0 f32 = c6027nF2.f();
        C2559Yp1 c2559Yp132 = (C2559Yp1) c6027nF2.j;
        a2 = f32.a(c2559Yp132.h());
        if (a2 != null) {
            c6027nF2.u(a2);
        }
        return C0589Fq2.a;
    }

    public Object c(float f, float f2, Object obj) {
        Object b;
        C8064vP0 f3 = f();
        float d = f3.d(obj);
        float floatValue = ((Number) ((InterfaceC0439Ef0) this.b).a()).floatValue();
        if (d == f || Float.isNaN(d)) {
            return obj;
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.a;
        if (d < f) {
            if (f2 >= floatValue) {
                return f3.b(f, true);
            }
            b = f3.b(f, true);
            if (f < Math.abs(Math.abs(((Number) interfaceC0543Ff0.l(Float.valueOf(Math.abs(f3.d(b) - d)))).floatValue()) + d)) {
                return obj;
            }
        } else {
            if (f2 <= (-floatValue)) {
                return f3.b(f, false);
            }
            b = f3.b(f, false);
            float abs = Math.abs(d - Math.abs(((Number) interfaceC0543Ff0.l(Float.valueOf(Math.abs(d - f3.d(b))))).floatValue()));
            if (f < 0.0f) {
                if (Math.abs(f) < abs) {
                    return obj;
                }
            } else if (f > abs) {
                return obj;
            }
        }
        return b;
    }

    public void d(String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C1372Ne2 c1372Ne2 = (C1372Ne2) this.c;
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

    public ArrayList e() {
        C2798aM1 c2798aM1;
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
        C2798aM1 g = C2798aM1.g(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        g.b0(1, 200);
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor n = workDatabase.n(g, null);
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
                    int q = BU2.q(n.getInt(i));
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
                    arrayList.add(new C5777mF2(string, r, string2, string3, a, a2, j, j2, j3, new IQ(p, z2, z3, z4, z5, j9, j10, BU2.b(n.isNull(i24) ? null : n.getBlob(i24))), i7, o, j4, j5, j6, j7, z, q, i13, i15, j8, i18, i20));
                    g2 = i9;
                    i6 = i8;
                }
                n.close();
                c2798aM1.m();
                return arrayList;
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

    public C8064vP0 f() {
        return (C8064vP0) ((C3419cq1) this.m).getValue();
    }

    public ArrayList g(int i) {
        C2798aM1 c2798aM1;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        boolean z5;
        C2798aM1 g = C2798aM1.g(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        g.b0(1, i);
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor n = workDatabase.n(g, null);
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
                int i7 = g15;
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
                    int i8 = n.getInt(g11);
                    int o = BU2.o(n.getInt(g12));
                    long j4 = n.getLong(g13);
                    long j5 = n.getLong(g14);
                    int i9 = i7;
                    long j6 = n.getLong(i9);
                    int i10 = g2;
                    int i11 = g16;
                    long j7 = n.getLong(i11);
                    g16 = i11;
                    int i12 = g17;
                    if (n.getInt(i12) != 0) {
                        g17 = i12;
                        i2 = g18;
                        z = true;
                    } else {
                        g17 = i12;
                        i2 = g18;
                        z = false;
                    }
                    int q = BU2.q(n.getInt(i2));
                    g18 = i2;
                    int i13 = g19;
                    int i14 = n.getInt(i13);
                    g19 = i13;
                    int i15 = g20;
                    int i16 = n.getInt(i15);
                    g20 = i15;
                    int i17 = g21;
                    long j8 = n.getLong(i17);
                    g21 = i17;
                    int i18 = g22;
                    int i19 = n.getInt(i18);
                    g22 = i18;
                    int i20 = g23;
                    int i21 = n.getInt(i20);
                    g23 = i20;
                    int i22 = g24;
                    int p = BU2.p(n.getInt(i22));
                    g24 = i22;
                    int i23 = g25;
                    if (n.getInt(i23) != 0) {
                        g25 = i23;
                        i3 = g26;
                        z2 = true;
                    } else {
                        g25 = i23;
                        i3 = g26;
                        z2 = false;
                    }
                    if (n.getInt(i3) != 0) {
                        g26 = i3;
                        i4 = g27;
                        z3 = true;
                    } else {
                        g26 = i3;
                        i4 = g27;
                        z3 = false;
                    }
                    if (n.getInt(i4) != 0) {
                        g27 = i4;
                        i5 = g28;
                        z4 = true;
                    } else {
                        g27 = i4;
                        i5 = g28;
                        z4 = false;
                    }
                    if (n.getInt(i5) != 0) {
                        g28 = i5;
                        i6 = g29;
                        z5 = true;
                    } else {
                        g28 = i5;
                        i6 = g29;
                        z5 = false;
                    }
                    long j9 = n.getLong(i6);
                    g29 = i6;
                    int i24 = g30;
                    long j10 = n.getLong(i24);
                    g30 = i24;
                    int i25 = g31;
                    g31 = i25;
                    arrayList.add(new C5777mF2(string, r, string2, string3, a, a2, j, j2, j3, new IQ(p, z2, z3, z4, z5, j9, j10, BU2.b(n.isNull(i25) ? null : n.getBlob(i25))), i8, o, j4, j5, j6, j7, z, q, i14, i16, j8, i19, i21));
                    g2 = i10;
                    i7 = i9;
                }
                n.close();
                c2798aM1.m();
                return arrayList;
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

    public ArrayList h() {
        C2798aM1 c2798aM1;
        int g;
        int g2;
        int g3;
        int g4;
        int g5;
        int g6;
        int g7;
        int g8;
        int g9;
        int g10;
        int g11;
        int g12;
        int g13;
        int g14;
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
        C2798aM1 g15 = C2798aM1.g(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor n = workDatabase.n(g15, null);
        try {
            g = ZE2.g(n, "id");
            g2 = ZE2.g(n, "state");
            g3 = ZE2.g(n, "worker_class_name");
            g4 = ZE2.g(n, "input_merger_class_name");
            g5 = ZE2.g(n, "input");
            g6 = ZE2.g(n, "output");
            g7 = ZE2.g(n, "initial_delay");
            g8 = ZE2.g(n, "interval_duration");
            g9 = ZE2.g(n, "flex_duration");
            g10 = ZE2.g(n, "run_attempt_count");
            g11 = ZE2.g(n, "backoff_policy");
            g12 = ZE2.g(n, "backoff_delay_duration");
            g13 = ZE2.g(n, "last_enqueue_time");
            g14 = ZE2.g(n, "minimum_retention_duration");
            c2798aM1 = g15;
        } catch (Throwable th) {
            th = th;
            c2798aM1 = g15;
        }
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
            int i6 = g14;
            ArrayList arrayList = new ArrayList(n.getCount());
            while (n.moveToNext()) {
                String string = n.isNull(g) ? null : n.getString(g);
                int r = BU2.r(n.getInt(g2));
                String string2 = n.isNull(g3) ? null : n.getString(g3);
                String string3 = n.isNull(g4) ? null : n.getString(g4);
                C9083zU a = C9083zU.a(n.isNull(g5) ? null : n.getBlob(g5));
                C9083zU a2 = C9083zU.a(n.isNull(g6) ? null : n.getBlob(g6));
                long j = n.getLong(g7);
                long j2 = n.getLong(g8);
                long j3 = n.getLong(g9);
                int i7 = n.getInt(g10);
                int o = BU2.o(n.getInt(g11));
                long j4 = n.getLong(g12);
                long j5 = n.getLong(g13);
                int i8 = i6;
                long j6 = n.getLong(i8);
                int i9 = g;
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
                int q = BU2.q(n.getInt(i));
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
                arrayList.add(new C5777mF2(string, r, string2, string3, a, a2, j, j2, j3, new IQ(p, z2, z3, z4, z5, j9, j10, BU2.b(n.isNull(i24) ? null : n.getBlob(i24))), i7, o, j4, j5, j6, j7, z, q, i13, i15, j8, i18, i20));
                g = i9;
                i6 = i8;
            }
            n.close();
            c2798aM1.m();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            n.close();
            c2798aM1.m();
            throw th;
        }
    }

    public float i() {
        return ((C2559Yp1) this.j).h();
    }

    public ArrayList j() {
        C2798aM1 c2798aM1;
        int g;
        int g2;
        int g3;
        int g4;
        int g5;
        int g6;
        int g7;
        int g8;
        int g9;
        int g10;
        int g11;
        int g12;
        int g13;
        int g14;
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
        C2798aM1 g15 = C2798aM1.g(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor n = workDatabase.n(g15, null);
        try {
            g = ZE2.g(n, "id");
            g2 = ZE2.g(n, "state");
            g3 = ZE2.g(n, "worker_class_name");
            g4 = ZE2.g(n, "input_merger_class_name");
            g5 = ZE2.g(n, "input");
            g6 = ZE2.g(n, "output");
            g7 = ZE2.g(n, "initial_delay");
            g8 = ZE2.g(n, "interval_duration");
            g9 = ZE2.g(n, "flex_duration");
            g10 = ZE2.g(n, "run_attempt_count");
            g11 = ZE2.g(n, "backoff_policy");
            g12 = ZE2.g(n, "backoff_delay_duration");
            g13 = ZE2.g(n, "last_enqueue_time");
            g14 = ZE2.g(n, "minimum_retention_duration");
            c2798aM1 = g15;
        } catch (Throwable th) {
            th = th;
            c2798aM1 = g15;
        }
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
            int i6 = g14;
            ArrayList arrayList = new ArrayList(n.getCount());
            while (n.moveToNext()) {
                String string = n.isNull(g) ? null : n.getString(g);
                int r = BU2.r(n.getInt(g2));
                String string2 = n.isNull(g3) ? null : n.getString(g3);
                String string3 = n.isNull(g4) ? null : n.getString(g4);
                C9083zU a = C9083zU.a(n.isNull(g5) ? null : n.getBlob(g5));
                C9083zU a2 = C9083zU.a(n.isNull(g6) ? null : n.getBlob(g6));
                long j = n.getLong(g7);
                long j2 = n.getLong(g8);
                long j3 = n.getLong(g9);
                int i7 = n.getInt(g10);
                int o = BU2.o(n.getInt(g11));
                long j4 = n.getLong(g12);
                long j5 = n.getLong(g13);
                int i8 = i6;
                long j6 = n.getLong(i8);
                int i9 = g;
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
                int q = BU2.q(n.getInt(i));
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
                arrayList.add(new C5777mF2(string, r, string2, string3, a, a2, j, j2, j3, new IQ(p, z2, z3, z4, z5, j9, j10, BU2.b(n.isNull(i24) ? null : n.getBlob(i24))), i7, o, j4, j5, j6, j7, z, q, i13, i15, j8, i18, i20));
                g = i9;
                i6 = i8;
            }
            n.close();
            c2798aM1.m();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            n.close();
            c2798aM1.m();
            throw th;
        }
    }

    public ArrayList k() {
        C2798aM1 c2798aM1;
        int g;
        int g2;
        int g3;
        int g4;
        int g5;
        int g6;
        int g7;
        int g8;
        int g9;
        int g10;
        int g11;
        int g12;
        int g13;
        int g14;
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
        C2798aM1 g15 = C2798aM1.g(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor n = workDatabase.n(g15, null);
        try {
            g = ZE2.g(n, "id");
            g2 = ZE2.g(n, "state");
            g3 = ZE2.g(n, "worker_class_name");
            g4 = ZE2.g(n, "input_merger_class_name");
            g5 = ZE2.g(n, "input");
            g6 = ZE2.g(n, "output");
            g7 = ZE2.g(n, "initial_delay");
            g8 = ZE2.g(n, "interval_duration");
            g9 = ZE2.g(n, "flex_duration");
            g10 = ZE2.g(n, "run_attempt_count");
            g11 = ZE2.g(n, "backoff_policy");
            g12 = ZE2.g(n, "backoff_delay_duration");
            g13 = ZE2.g(n, "last_enqueue_time");
            g14 = ZE2.g(n, "minimum_retention_duration");
            c2798aM1 = g15;
        } catch (Throwable th) {
            th = th;
            c2798aM1 = g15;
        }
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
            int i6 = g14;
            ArrayList arrayList = new ArrayList(n.getCount());
            while (n.moveToNext()) {
                String string = n.isNull(g) ? null : n.getString(g);
                int r = BU2.r(n.getInt(g2));
                String string2 = n.isNull(g3) ? null : n.getString(g3);
                String string3 = n.isNull(g4) ? null : n.getString(g4);
                C9083zU a = C9083zU.a(n.isNull(g5) ? null : n.getBlob(g5));
                C9083zU a2 = C9083zU.a(n.isNull(g6) ? null : n.getBlob(g6));
                long j = n.getLong(g7);
                long j2 = n.getLong(g8);
                long j3 = n.getLong(g9);
                int i7 = n.getInt(g10);
                int o = BU2.o(n.getInt(g11));
                long j4 = n.getLong(g12);
                long j5 = n.getLong(g13);
                int i8 = i6;
                long j6 = n.getLong(i8);
                int i9 = g;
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
                int q = BU2.q(n.getInt(i));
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
                arrayList.add(new C5777mF2(string, r, string2, string3, a, a2, j, j2, j3, new IQ(p, z2, z3, z4, z5, j9, j10, BU2.b(n.isNull(i24) ? null : n.getBlob(i24))), i7, o, j4, j5, j6, j7, z, q, i13, i15, j8, i18, i20));
                g = i9;
                i6 = i8;
            }
            n.close();
            c2798aM1.m();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            n.close();
            c2798aM1.m();
            throw th;
        }
    }

    public int l(String str) {
        C2798aM1 g = C2798aM1.g(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            g.B(1);
        } else {
            g.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Integer num = null;
        Cursor n = workDatabase.n(g, null);
        try {
            int i = 0;
            if (n.moveToFirst()) {
                if (!n.isNull(0)) {
                    num = Integer.valueOf(n.getInt(0));
                }
                if (num != null) {
                    i = BU2.r(num.intValue());
                }
            }
            return i;
        } finally {
            n.close();
            g.m();
        }
    }

    public Object m() {
        return ((C2840aX) this.h).getValue();
    }

    public ArrayList n(String str) {
        C2798aM1 g = C2798aM1.g(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            g.B(1);
        } else {
            g.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor n = workDatabase.n(g, null);
        try {
            ArrayList arrayList = new ArrayList(n.getCount());
            while (n.moveToNext()) {
                arrayList.add(n.isNull(0) ? null : n.getString(0));
            }
            return arrayList;
        } finally {
            n.close();
            g.m();
        }
    }

    public C5777mF2 o(String str) {
        C2798aM1 c2798aM1;
        C5777mF2 c5777mF2;
        boolean z;
        int i;
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        C2798aM1 g = C2798aM1.g(1, "SELECT * FROM workspec WHERE id=?");
        if (str == null) {
            g.B(1);
        } else {
            g.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor n = workDatabase.n(g, null);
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
                if (n.moveToFirst()) {
                    String string = n.isNull(g2) ? null : n.getString(g2);
                    int r = BU2.r(n.getInt(g3));
                    String string2 = n.isNull(g4) ? null : n.getString(g4);
                    String string3 = n.isNull(g5) ? null : n.getString(g5);
                    C9083zU a = C9083zU.a(n.isNull(g6) ? null : n.getBlob(g6));
                    C9083zU a2 = C9083zU.a(n.isNull(g7) ? null : n.getBlob(g7));
                    long j = n.getLong(g8);
                    long j2 = n.getLong(g9);
                    long j3 = n.getLong(g10);
                    int i6 = n.getInt(g11);
                    int o = BU2.o(n.getInt(g12));
                    long j4 = n.getLong(g13);
                    long j5 = n.getLong(g14);
                    long j6 = n.getLong(g15);
                    long j7 = n.getLong(g16);
                    if (n.getInt(g17) != 0) {
                        i = g18;
                        z = true;
                    } else {
                        z = false;
                        i = g18;
                    }
                    int q = BU2.q(n.getInt(i));
                    int i7 = n.getInt(g19);
                    int i8 = n.getInt(g20);
                    long j8 = n.getLong(g21);
                    int i9 = n.getInt(g22);
                    int i10 = n.getInt(g23);
                    int p = BU2.p(n.getInt(g24));
                    if (n.getInt(g25) != 0) {
                        i2 = g26;
                        z2 = true;
                    } else {
                        z2 = false;
                        i2 = g26;
                    }
                    if (n.getInt(i2) != 0) {
                        i3 = g27;
                        z3 = true;
                    } else {
                        z3 = false;
                        i3 = g27;
                    }
                    if (n.getInt(i3) != 0) {
                        i4 = g28;
                        z4 = true;
                    } else {
                        z4 = false;
                        i4 = g28;
                    }
                    if (n.getInt(i4) != 0) {
                        i5 = g29;
                        z5 = true;
                    } else {
                        z5 = false;
                        i5 = g29;
                    }
                    c5777mF2 = new C5777mF2(string, r, string2, string3, a, a2, j, j2, j3, new IQ(p, z2, z3, z4, z5, n.getLong(i5), n.getLong(g30), BU2.b(n.isNull(g31) ? null : n.getBlob(g31))), i6, o, j4, j5, j6, j7, z, q, i7, i8, j8, i9, i10);
                } else {
                    c5777mF2 = null;
                }
                n.close();
                c2798aM1.m();
                return c5777mF2;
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

    /* JADX WARN: Type inference failed for: r6v0, types: [lF2, java.lang.Object] */
    public ArrayList p(String str) {
        C2798aM1 g = C2798aM1.g(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            g.B(1);
        } else {
            g.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor n = workDatabase.n(g, null);
        try {
            ArrayList arrayList = new ArrayList(n.getCount());
            while (n.moveToNext()) {
                String string = n.isNull(0) ? null : n.getString(0);
                int r = BU2.r(n.getInt(1));
                ?? obj = new Object();
                obj.a = string;
                obj.b = r;
                arrayList.add(obj);
            }
            return arrayList;
        } finally {
            n.close();
            g.m();
        }
    }

    public void q(long j, String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C1372Ne2 c1372Ne2 = (C1372Ne2) this.l;
        C0747He0 a = c1372Ne2.a();
        a.b0(1, j);
        if (str == null) {
            a.B(2);
        } else {
            a.q(2, str);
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

    public float r(float f) {
        float i = (Float.isNaN(i()) ? 0.0f : i()) + f;
        float c = f().c();
        Float V = SK.V(f().a.values());
        return BU2.k(i, c, V != null ? V.floatValue() : Float.NaN);
    }

    public float s() {
        if (!Float.isNaN(i())) {
            return i();
        }
        throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?".toString());
    }

    public void t(int i, String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C1372Ne2 c1372Ne2 = (C1372Ne2) this.k;
        C0747He0 a = c1372Ne2.a();
        if (str == null) {
            a.B(1);
        } else {
            a.q(1, str);
        }
        a.b0(2, i);
        workDatabase.c();
        try {
            a.d();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c1372Ne2.e(a);
        }
    }

    public void u(Object obj) {
        ((C3419cq1) this.g).setValue(obj);
    }

    public void v(Object obj) {
        ((C3419cq1) this.l).setValue(obj);
    }

    public void w(long j, String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C1372Ne2 c1372Ne2 = (C1372Ne2) this.h;
        C0747He0 a = c1372Ne2.a();
        a.b0(1, j);
        if (str == null) {
            a.B(2);
        } else {
            a.q(2, str);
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

    public void x(String str, C9083zU c9083zU) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C1372Ne2 c1372Ne2 = (C1372Ne2) this.g;
        C0747He0 a = c1372Ne2.a();
        byte[] b = C9083zU.b(c9083zU);
        if (b == null) {
            a.B(1);
        } else {
            a.h0(1, b);
        }
        if (str == null) {
            a.B(2);
        } else {
            a.q(2, str);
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

    public void y(int i, String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C1372Ne2 c1372Ne2 = (C1372Ne2) this.d;
        C0747He0 a = c1372Ne2.a();
        a.b0(1, BU2.t(i));
        if (str == null) {
            a.B(2);
        } else {
            a.q(2, str);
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

    public void z(int i, String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C1372Ne2 c1372Ne2 = (C1372Ne2) this.n;
        C0747He0 a = c1372Ne2.a();
        a.b0(1, i);
        if (str == null) {
            a.B(2);
        } else {
            a.q(2, str);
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

    public C6027nF2(Object obj, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC6370od interfaceC6370od, InterfaceC0543Ff0 interfaceC0543Ff02) {
        this.a = interfaceC0543Ff0;
        this.b = interfaceC0439Ef0;
        this.c = interfaceC6370od;
        this.d = interfaceC0543Ff02;
        this.e = new C2386Wy0();
        this.f = new C4275gF2(this);
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.g = AbstractC6217o03.g(obj, c7562tO2);
        this.h = AbstractC6217o03.e(new C6750q9(this, 4));
        this.i = AbstractC6217o03.e(new C6750q9(this, 2));
        this.j = JT2.k(Float.NaN);
        AbstractC6217o03.f(new C6750q9(this, 3), c7562tO2);
        this.k = JT2.k(0.0f);
        this.l = AbstractC6217o03.g(null, c7562tO2);
        this.m = AbstractC6217o03.g(new C8064vP0(I30.N), c7562tO2);
        this.n = new C7749u9(this);
    }
}
