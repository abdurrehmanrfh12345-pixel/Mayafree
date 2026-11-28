package com.getmaya.android.marketing;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.AbstractC8195vw;
import defpackage.AbstractC8466x03;
import defpackage.AbstractC9072zR0;
import defpackage.C4239g62;
import defpackage.KX2;
import defpackage.SK;
import defpackage.TX2;
import defpackage.VQ0;
import defpackage.WQ0;
import defpackage.YQ0;
import defpackage.ZQ0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/marketing/MarketingAlarmReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "w03", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MarketingAlarmReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int a2;
        Context applicationContext = context.getApplicationContext();
        if (TX2.b(intent.getAction(), "com.getmaya.android.marketing.DAILY_TRENDS")) {
            AbstractC9072zR0.a(applicationContext);
            if (applicationContext.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("trends_daily", false) && applicationContext.getApplicationContext().getSharedPreferences("maya_marketing", 0).getInt("trends_last_day", -1) != (a2 = C4239g62.a())) {
                KX2.d(AbstractC9072zR0.a, null, 0, new YQ0(applicationContext, a2, null), 3);
                return;
            }
            return;
        }
        if (TX2.b(intent.getAction(), "com.getmaya.android.marketing.FOLLOWUPS_DUE")) {
            long currentTimeMillis = System.currentTimeMillis();
            AbstractC8195vw.e(0, applicationContext, "maya_marketing").putLong("followups_announced_at", currentTimeMillis).apply();
            AbstractC9072zR0.a(applicationContext);
            KX2.d(AbstractC9072zR0.a, null, 0, new VQ0(applicationContext, currentTimeMillis, null), 3);
            return;
        }
        if (TX2.b(intent.getAction(), "com.getmaya.android.marketing.WEEKLY_NUMBERS")) {
            AbstractC9072zR0.a(applicationContext);
            if (applicationContext.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("weekly_summary", false)) {
                KX2.d(AbstractC9072zR0.a, null, 0, new ZQ0(applicationContext, null), 3);
                return;
            }
            return;
        }
        if (TX2.b(intent.getAction(), "com.getmaya.android.marketing.CALENDAR_DUE")) {
            long currentTimeMillis2 = System.currentTimeMillis();
            List h = AbstractC8466x03.h(applicationContext);
            ArrayList arrayList = new ArrayList();
            for (Object obj : h) {
                if (((Number) obj).longValue() > currentTimeMillis2) {
                    arrayList.add(obj);
                }
            }
            AbstractC8195vw.e(0, applicationContext, "maya_marketing").putString("calendar_upcoming", SK.R(SK.l0(SK.j0(arrayList), 40), ",", null, null, null, 62)).apply();
            AbstractC9072zR0.a(applicationContext);
            KX2.d(AbstractC9072zR0.a, null, 0, new WQ0(applicationContext, null), 3);
        }
    }
}
