package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: pS0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6577pS0 {
    public static final C6327oS0 a = new C6327oS0(60, (int) 30.0d, (int) 25.0d);

    public static UC0 a(Context context) {
        C6327oS0 d = d(context);
        return new UC0(d.c, 1.0d, d.b);
    }

    public static XF0 b(Context context) {
        C6327oS0 d = d(context);
        int min = Math.min(35, d.a - 1);
        return new XF0(d.a, min < 1 ? 1 : min, 30, 15, 15, 10, 15, 15, 10, 5, 10, 10, 15);
    }

    public static C6327oS0 c(Context context, C6327oS0 c6327oS0) {
        int l = BU2.l(c6327oS0.a, 20, 120);
        int l2 = BU2.l(c6327oS0.b, 5, 100);
        int l3 = BU2.l(c6327oS0.c, 5, 100);
        C6327oS0 c6327oS02 = new C6327oS0(l, l2, l3);
        context.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putInt("tuning_hot_lead_score", l).putInt("tuning_leads_drop_pct", l2).putInt("tuning_cpl_rise_pct", l3).apply();
        return c6327oS02;
    }

    public static C6327oS0 d(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_marketing", 0);
        C6327oS0 c6327oS0 = a;
        return new C6327oS0(BU2.l(sharedPreferences.getInt("tuning_hot_lead_score", c6327oS0.a), 20, 120), BU2.l(sharedPreferences.getInt("tuning_leads_drop_pct", c6327oS0.b), 5, 100), BU2.l(sharedPreferences.getInt("tuning_cpl_rise_pct", c6327oS0.c), 5, 100));
    }
}
