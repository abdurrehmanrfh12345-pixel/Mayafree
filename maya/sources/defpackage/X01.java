package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;

/* loaded from: classes.dex */
public final class X01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ boolean S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X01(CS cs, Context context, boolean z) {
        super(2, cs);
        this.R = context;
        this.S = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        X01 x01 = (X01) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        x01.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new X01(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z = this.S;
        LX2.c(obj);
        long currentTimeMillis = System.currentTimeMillis();
        Context context = this.R;
        if (currentTimeMillis - context.getApplicationContext().getSharedPreferences("maya_agentic_plan_notice", 0).getLong("told_at", 0L) >= 86400000) {
            Context applicationContext = context.getApplicationContext();
            try {
                applicationContext.getApplicationContext().getSharedPreferences("maya_agentic_plan_notice", 0).edit().putLong("told_at", System.currentTimeMillis()).apply();
                NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
                notificationManager.createNotificationChannel(new NotificationChannel("maya_agentic_plan", AbstractC8320wQ2.h(applicationContext, R.string.system_channel_agentic_plan, new Object[0]), 3));
                String h = AbstractC8320wQ2.h(applicationContext, z ? R.string.system_plan_notice_title_ended : R.string.system_plan_notice_title_none, new Object[0]);
                String h2 = AbstractC8320wQ2.h(applicationContext, R.string.system_plan_notice_text, new Object[0]);
                PendingIntent activity = PendingIntent.getActivity(applicationContext, 7311, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "settings_voice_engine").addFlags(335544320), 201326592);
                PendingIntent activity2 = PendingIntent.getActivity(applicationContext, 7312, new Intent("android.intent.action.VIEW", Uri.parse("https://getmaya.online/dashboard/agentic")).addFlags(268435456), 201326592);
                C6888qh1 c6888qh1 = new C6888qh1(applicationContext, "maya_agentic_plan");
                c6888qh1.v.icon = android.R.drawable.ic_dialog_info;
                c6888qh1.e = C6888qh1.c(h);
                c6888qh1.f = C6888qh1.c(h2);
                C6510pB1 c6510pB1 = new C6510pB1(12);
                c6510pB1.P = C6888qh1.c(h2);
                c6888qh1.e(c6510pB1);
                c6888qh1.d(8);
                c6888qh1.d(16);
                c6888qh1.g = activity;
                c6888qh1.a(0, AbstractC8320wQ2.h(applicationContext, R.string.settings_voice_plan_buy, new Object[0]), activity2);
                notificationManager.notify(7311, c6888qh1.b());
            } catch (Throwable unused) {
            }
            File file = W5.a;
            AT0.l("AGENTIC plan notice posted ended=", z);
        }
        return C0589Fq2.a;
    }
}
