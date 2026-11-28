package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public final class XJ1 extends T91 {
    public final /* synthetic */ int c = 1;
    public final Context d;

    public XJ1(Context context, int i, int i2) {
        super(i, i2);
        this.d = context;
    }

    @Override // defpackage.T91
    public final void a(C0019Ae0 c0019Ae0) {
        switch (this.c) {
            case 0:
                if (this.b >= 10) {
                    c0019Ae0.y(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    this.d.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                c0019Ae0.w("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                Context context = this.d;
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    c0019Ae0.c();
                    try {
                        c0019Ae0.y(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                        c0019Ae0.y(new Object[]{"reschedule_needed", Long.valueOf(j2)});
                        sharedPreferences.edit().clear().apply();
                        c0019Ae0.P();
                    } finally {
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i2 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    c0019Ae0.c();
                    try {
                        c0019Ae0.y(new Object[]{"next_job_scheduler_id", Integer.valueOf(i)});
                        c0019Ae0.y(new Object[]{"next_alarm_manager_id", Integer.valueOf(i2)});
                        sharedPreferences2.edit().clear().apply();
                        c0019Ae0.P();
                        return;
                    } finally {
                    }
                }
                return;
        }
    }

    public XJ1(Context context) {
        super(9, 10);
        this.d = context;
    }
}
