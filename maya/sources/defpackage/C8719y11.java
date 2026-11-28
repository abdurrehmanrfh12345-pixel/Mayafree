package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;

/* renamed from: y11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8719y11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8719y11(CS cs, Context context, String str) {
        super(2, cs);
        this.R = context;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8719y11 c8719y11 = (C8719y11) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8719y11.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8719y11(cs, this.R, this.S);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(4:5|(1:9)|18|19)(4:21|(1:23)|18|19))(4:24|(1:26)|18|19)|10|11|12|(1:14)(1:15)|18|19) */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        LX2.c(obj);
        String str = this.S;
        int hashCode = str.hashCode();
        if (hashCode == -1824412521) {
            if (str.equals("phone_deaf")) {
                i = R.string.system_ears_notice_phone_deaf;
            }
            return C0589Fq2.a;
        }
        if (hashCode == 73114979) {
            if (str.equals("deepgram_key")) {
                i = R.string.system_ears_notice_deepgram_key;
            }
            return C0589Fq2.a;
        }
        if (hashCode == 213893897 && str.equals("phone_language")) {
            i = R.string.system_ears_notice_phone_language;
        }
        return C0589Fq2.a;
        Context applicationContext = this.R.getApplicationContext();
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("maya_agentic_ears_notice", 0);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - sharedPreferences.getLong(str, 0L) >= 86400000) {
            sharedPreferences.edit().putLong(str, currentTimeMillis).apply();
            NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("maya_setup_ears", AbstractC8320wQ2.h(applicationContext, R.string.system_channel_setup, new Object[0]), 3));
            PendingIntent activity = PendingIntent.getActivity(applicationContext, 7313, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "settings_voice_engine").addFlags(335544320), 201326592);
            String h = AbstractC8320wQ2.h(applicationContext, i, new Object[0]);
            C6888qh1 c6888qh1 = new C6888qh1(applicationContext, "maya_setup_ears");
            c6888qh1.v.icon = android.R.drawable.ic_dialog_info;
            c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(applicationContext, R.string.system_ears_notice_title, new Object[0]));
            c6888qh1.f = C6888qh1.c(h);
            C6510pB1 c6510pB1 = new C6510pB1(12);
            c6510pB1.P = C6888qh1.c(h);
            c6888qh1.e(c6510pB1);
            c6888qh1.d(8);
            c6888qh1.d(16);
            c6888qh1.g = activity;
            notificationManager.notify(7313, c6888qh1.b());
        }
        return C0589Fq2.a;
    }
}
