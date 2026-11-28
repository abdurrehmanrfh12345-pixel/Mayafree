package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* renamed from: Kt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1121Kt2 implements InterfaceC0809Ht2, InterfaceC0568Fl1, HN2, InterfaceC4663ho {
    public final Object N;

    public /* synthetic */ C1121Kt2(Object obj) {
        this.N = obj;
    }

    public static void c(C0019Ae0 c0019Ae0) {
        c0019Ae0.w("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c0019Ae0.w("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        c0019Ae0.w("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        c0019Ae0.w("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        c0019Ae0.w("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        c0019Ae0.w("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        c0019Ae0.w("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c0019Ae0.w("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        c0019Ae0.w("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c0019Ae0.w("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c0019Ae0.w("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        c0019Ae0.w("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c0019Ae0.w("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        c0019Ae0.w("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        c0019Ae0.w("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
    }

    public static C4138fi0 r(C0019Ae0 c0019Ae0) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("work_spec_id", new C6881qf2(1, 1, "work_spec_id", "TEXT", null, true));
        hashMap.put("prerequisite_id", new C6881qf2(2, 1, "prerequisite_id", "TEXT", null, true));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new C7130rf2("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        hashSet.add(new C7130rf2("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new C7630tf2("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new C7630tf2("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        C7880uf2 c7880uf2 = new C7880uf2("Dependency", hashMap, hashSet, hashSet2);
        C7880uf2 a = C7880uf2.a(c0019Ae0, "Dependency");
        if (!c7880uf2.equals(a)) {
            return new C4138fi0(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + c7880uf2 + "\n Found:\n" + a);
        }
        HashMap hashMap2 = new HashMap(30);
        hashMap2.put("id", new C6881qf2(1, 1, "id", "TEXT", null, true));
        hashMap2.put("state", new C6881qf2(0, 1, "state", "INTEGER", null, true));
        hashMap2.put("worker_class_name", new C6881qf2(0, 1, "worker_class_name", "TEXT", null, true));
        hashMap2.put("input_merger_class_name", new C6881qf2(0, 1, "input_merger_class_name", "TEXT", null, true));
        hashMap2.put("input", new C6881qf2(0, 1, "input", "BLOB", null, true));
        hashMap2.put("output", new C6881qf2(0, 1, "output", "BLOB", null, true));
        hashMap2.put("initial_delay", new C6881qf2(0, 1, "initial_delay", "INTEGER", null, true));
        hashMap2.put("interval_duration", new C6881qf2(0, 1, "interval_duration", "INTEGER", null, true));
        hashMap2.put("flex_duration", new C6881qf2(0, 1, "flex_duration", "INTEGER", null, true));
        hashMap2.put("run_attempt_count", new C6881qf2(0, 1, "run_attempt_count", "INTEGER", null, true));
        hashMap2.put("backoff_policy", new C6881qf2(0, 1, "backoff_policy", "INTEGER", null, true));
        hashMap2.put("backoff_delay_duration", new C6881qf2(0, 1, "backoff_delay_duration", "INTEGER", null, true));
        hashMap2.put("last_enqueue_time", new C6881qf2(0, 1, "last_enqueue_time", "INTEGER", "-1", true));
        hashMap2.put("minimum_retention_duration", new C6881qf2(0, 1, "minimum_retention_duration", "INTEGER", null, true));
        hashMap2.put("schedule_requested_at", new C6881qf2(0, 1, "schedule_requested_at", "INTEGER", null, true));
        hashMap2.put("run_in_foreground", new C6881qf2(0, 1, "run_in_foreground", "INTEGER", null, true));
        hashMap2.put("out_of_quota_policy", new C6881qf2(0, 1, "out_of_quota_policy", "INTEGER", null, true));
        hashMap2.put("period_count", new C6881qf2(0, 1, "period_count", "INTEGER", "0", true));
        hashMap2.put("generation", new C6881qf2(0, 1, "generation", "INTEGER", "0", true));
        hashMap2.put("next_schedule_time_override", new C6881qf2(0, 1, "next_schedule_time_override", "INTEGER", "9223372036854775807", true));
        hashMap2.put("next_schedule_time_override_generation", new C6881qf2(0, 1, "next_schedule_time_override_generation", "INTEGER", "0", true));
        hashMap2.put("stop_reason", new C6881qf2(0, 1, "stop_reason", "INTEGER", "-256", true));
        hashMap2.put("required_network_type", new C6881qf2(0, 1, "required_network_type", "INTEGER", null, true));
        hashMap2.put("requires_charging", new C6881qf2(0, 1, "requires_charging", "INTEGER", null, true));
        hashMap2.put("requires_device_idle", new C6881qf2(0, 1, "requires_device_idle", "INTEGER", null, true));
        hashMap2.put("requires_battery_not_low", new C6881qf2(0, 1, "requires_battery_not_low", "INTEGER", null, true));
        hashMap2.put("requires_storage_not_low", new C6881qf2(0, 1, "requires_storage_not_low", "INTEGER", null, true));
        hashMap2.put("trigger_content_update_delay", new C6881qf2(0, 1, "trigger_content_update_delay", "INTEGER", null, true));
        hashMap2.put("trigger_max_content_delay", new C6881qf2(0, 1, "trigger_max_content_delay", "INTEGER", null, true));
        hashMap2.put("content_uri_triggers", new C6881qf2(0, 1, "content_uri_triggers", "BLOB", null, true));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new C7630tf2("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new C7630tf2("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        C7880uf2 c7880uf22 = new C7880uf2("WorkSpec", hashMap2, hashSet3, hashSet4);
        C7880uf2 a2 = C7880uf2.a(c0019Ae0, "WorkSpec");
        if (!c7880uf22.equals(a2)) {
            return new C4138fi0(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + c7880uf22 + "\n Found:\n" + a2);
        }
        HashMap hashMap3 = new HashMap(2);
        hashMap3.put("tag", new C6881qf2(1, 1, "tag", "TEXT", null, true));
        hashMap3.put("work_spec_id", new C6881qf2(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new C7130rf2("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new C7630tf2("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        C7880uf2 c7880uf23 = new C7880uf2("WorkTag", hashMap3, hashSet5, hashSet6);
        C7880uf2 a3 = C7880uf2.a(c0019Ae0, "WorkTag");
        if (!c7880uf23.equals(a3)) {
            return new C4138fi0(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + c7880uf23 + "\n Found:\n" + a3);
        }
        HashMap hashMap4 = new HashMap(3);
        hashMap4.put("work_spec_id", new C6881qf2(1, 1, "work_spec_id", "TEXT", null, true));
        hashMap4.put("generation", new C6881qf2(2, 1, "generation", "INTEGER", "0", true));
        hashMap4.put("system_id", new C6881qf2(0, 1, "system_id", "INTEGER", null, true));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new C7130rf2("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        C7880uf2 c7880uf24 = new C7880uf2("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
        C7880uf2 a4 = C7880uf2.a(c0019Ae0, "SystemIdInfo");
        if (!c7880uf24.equals(a4)) {
            return new C4138fi0(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + c7880uf24 + "\n Found:\n" + a4);
        }
        HashMap hashMap5 = new HashMap(2);
        hashMap5.put("name", new C6881qf2(1, 1, "name", "TEXT", null, true));
        hashMap5.put("work_spec_id", new C6881qf2(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new C7130rf2("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new C7630tf2("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        C7880uf2 c7880uf25 = new C7880uf2("WorkName", hashMap5, hashSet8, hashSet9);
        C7880uf2 a5 = C7880uf2.a(c0019Ae0, "WorkName");
        if (!c7880uf25.equals(a5)) {
            return new C4138fi0(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + c7880uf25 + "\n Found:\n" + a5);
        }
        HashMap hashMap6 = new HashMap(2);
        hashMap6.put("work_spec_id", new C6881qf2(1, 1, "work_spec_id", "TEXT", null, true));
        hashMap6.put("progress", new C6881qf2(0, 1, "progress", "BLOB", null, true));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new C7130rf2("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        C7880uf2 c7880uf26 = new C7880uf2("WorkProgress", hashMap6, hashSet10, new HashSet(0));
        C7880uf2 a6 = C7880uf2.a(c0019Ae0, "WorkProgress");
        if (!c7880uf26.equals(a6)) {
            return new C4138fi0(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + c7880uf26 + "\n Found:\n" + a6);
        }
        HashMap hashMap7 = new HashMap(2);
        hashMap7.put("key", new C6881qf2(1, 1, "key", "TEXT", null, true));
        hashMap7.put("long_value", new C6881qf2(0, 1, "long_value", "INTEGER", null, false));
        C7880uf2 c7880uf27 = new C7880uf2("Preference", hashMap7, new HashSet(0), new HashSet(0));
        C7880uf2 a7 = C7880uf2.a(c0019Ae0, "Preference");
        if (c7880uf27.equals(a7)) {
            return new C4138fi0(true, (String) null);
        }
        return new C4138fi0(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + c7880uf27 + "\n Found:\n" + a7);
    }

    public void A(int i, double d) {
        ((PL2) this.N).s(i, Double.doubleToRawLongBits(d));
    }

    public void B(int i, int i2) {
        ((PL2) this.N).u(i, i2);
    }

    public void C(int i, int i2) {
        ((PL2) this.N).q(i, i2);
    }

    public void D(int i, long j) {
        ((PL2) this.N).s(i, j);
    }

    public void E(float f, int i) {
        ((PL2) this.N).q(i, Float.floatToRawIntBits(f));
    }

    public void F(int i, Object obj, FO2 fo2) {
        PL2 pl2 = (PL2) this.N;
        pl2.x(i, 3);
        fo2.b((AbstractC4299gL2) obj, pl2.b);
        pl2.x(i, 4);
    }

    public void G(int i, int i2) {
        ((PL2) this.N).u(i, i2);
    }

    public void H(int i, long j) {
        ((PL2) this.N).A(i, j);
    }

    public void I(int i, Object obj, FO2 fo2) {
        AbstractC4299gL2 abstractC4299gL2 = (AbstractC4299gL2) obj;
        PL2 pl2 = (PL2) this.N;
        pl2.z((i << 3) | 2);
        pl2.z(abstractC4299gL2.b(fo2));
        fo2.b(abstractC4299gL2, pl2.b);
    }

    public void J(int i, Object obj) {
        boolean z = obj instanceof JL2;
        PL2 pl2 = (PL2) this.N;
        if (z) {
            pl2.z(11);
            pl2.y(2, i);
            pl2.p(3, (JL2) obj);
            pl2.z(12);
            return;
        }
        pl2.z(11);
        pl2.y(2, i);
        pl2.z(26);
        IM2 im2 = (IM2) ((AbstractC4299gL2) obj);
        pl2.z(im2.c());
        im2.l(pl2);
        pl2.z(12);
    }

    public void K(int i, int i2) {
        ((PL2) this.N).q(i, i2);
    }

    public void L(int i, long j) {
        ((PL2) this.N).s(i, j);
    }

    @Override // defpackage.InterfaceC0809Ht2, defpackage.InterfaceC0601Ft2
    public boolean a() {
        ((C1476Oe2) this.N).getClass();
        return false;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public long b(AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return ((C1476Oe2) this.N).b(abstractC7869ud, abstractC7869ud2, abstractC7869ud3);
    }

    public AbstractC0089Av2 d(WF wf) {
        String str;
        Class cls = wf.a;
        String str2 = null;
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            boolean isArray = cls.isArray();
            HashMap hashMap = WF.c;
            if (isArray) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) hashMap.get(componentType.getName())) != null) {
                    str2 = str.concat("Array");
                }
                if (str2 == null) {
                    str2 = "kotlin.Array";
                }
            } else {
                str2 = (String) hashMap.get(cls.getName());
                if (str2 == null) {
                    str2 = cls.getCanonicalName();
                }
            }
        }
        if (str2 != null) {
            return ((C0556Fi1) this.N).n(wf, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str2));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels".toString());
    }

    @Override // defpackage.InterfaceC0568Fl1
    public void e(Object obj) {
        ((C5885mg2) ((C1121Kt2) this.N).N).a.i();
    }

    @Override // defpackage.HN2
    public C4813iO2 g(Class cls) {
        for (int i = 0; i < 2; i++) {
            HN2 hn2 = ((HN2[]) this.N)[i];
            if (hn2.q(cls)) {
                return hn2.g(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // defpackage.InterfaceC4663ho
    public int h() {
        return ((C3462d03) this.N).N;
    }

    @Override // defpackage.InterfaceC4663ho
    public Rect i() {
        C3462d03 c3462d03 = (C3462d03) this.N;
        if (c3462d03.R == null) {
            return null;
        }
        int i = 0;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = c3462d03.R;
            if (i >= pointArr.length) {
                return new Rect(i3, i4, i2, i5);
            }
            Point point = pointArr[i];
            i3 = Math.min(i3, point.x);
            i2 = Math.max(i2, point.x);
            i4 = Math.min(i4, point.y);
            i5 = Math.max(i5, point.y);
            i++;
        }
    }

    @Override // defpackage.InterfaceC4663ho
    public String j() {
        return ((C3462d03) this.N).O;
    }

    @Override // defpackage.InterfaceC4663ho
    public int k() {
        return ((C3462d03) this.N).Q;
    }

    @Override // defpackage.InterfaceC4663ho
    public Point[] l() {
        return ((C3462d03) this.N).R;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud m(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return ((C1476Oe2) this.N).m(j, abstractC7869ud, abstractC7869ud2, abstractC7869ud3);
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud o(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return ((C1476Oe2) this.N).o(j, abstractC7869ud, abstractC7869ud2, abstractC7869ud3);
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud p(AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return ((C1476Oe2) this.N).p(abstractC7869ud, abstractC7869ud2, abstractC7869ud3);
    }

    @Override // defpackage.HN2
    public boolean q(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((HN2[]) this.N)[i].q(cls)) {
                return true;
            }
        }
        return false;
    }

    public void s(int i, int i2) {
        ((PL2) this.N).y(i, (i2 >> 31) ^ (i2 + i2));
    }

    public void t(int i, long j) {
        ((PL2) this.N).A(i, (j >> 63) ^ (j + j));
    }

    public void u(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((PL2) this.N).w(i, (String) list.get(i2));
        }
    }

    public void v(int i, int i2) {
        ((PL2) this.N).y(i, i2);
    }

    public void w(int i, long j) {
        ((PL2) this.N).A(i, j);
    }

    public void x(int i, boolean z) {
        PL2 pl2 = (PL2) this.N;
        pl2.z(i << 3);
        pl2.n(z ? (byte) 1 : (byte) 0);
    }

    public void y(int i, JL2 jl2) {
        ((PL2) this.N).p(i, jl2);
    }

    public void z(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((PL2) this.N).p(i, (JL2) list.get(i2));
        }
    }

    public C1121Kt2(PL2 pl2) {
        Charset charset = XM2.a;
        this.N = pl2;
        pl2.b = this;
    }

    public /* synthetic */ C1121Kt2(C0609Fv2 c0609Fv2, InterfaceC0401Dv2 interfaceC0401Dv2, int i) {
        this(c0609Fv2, interfaceC0401Dv2, NT.O);
    }

    public C1121Kt2(C0609Fv2 c0609Fv2, InterfaceC0401Dv2 interfaceC0401Dv2, CP2 cp2) {
        this.N = new C0556Fi1(c0609Fv2, interfaceC0401Dv2, cp2, 18);
    }

    public C1121Kt2(float f, float f2, AbstractC7869ud abstractC7869ud) {
        InterfaceC8119vd c2258Vs0;
        if (abstractC7869ud != null) {
            c2258Vs0 = new C6522pE1(f, f2, abstractC7869ud);
        } else {
            c2258Vs0 = new C2258Vs0(f, f2);
        }
        this.N = new C1476Oe2(c2258Vs0);
    }
}
