package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class I50 {
    public static final C8356wZ2 b = new C8356wZ2(27);
    public static volatile I50 c;
    public final SharedPreferences a;

    public I50(Context context) {
        this.a = context.getSharedPreferences("maya_event_triggers", 0);
    }

    public final int a() {
        return BU2.l(this.a.getInt("_battery_low_pct", 20), 11, 95);
    }

    public final ArrayList b() {
        C2980b50 c2980b50 = EnumC6735q50.n0;
        ArrayList arrayList = new ArrayList();
        c2980b50.getClass();
        C2957b0 c2957b0 = new C2957b0(c2980b50, 0);
        while (c2957b0.hasNext()) {
            Object next = c2957b0.next();
            EnumC6735q50 enumC6735q50 = (EnumC6735q50) next;
            if (this.a.getBoolean(enumC6735q50.N, enumC6735q50.Q)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final boolean c() {
        return this.a.getBoolean("_master", true);
    }

    public final void d(boolean z) {
        AbstractC4244g8.p(this.a, "_master", z);
    }
}
