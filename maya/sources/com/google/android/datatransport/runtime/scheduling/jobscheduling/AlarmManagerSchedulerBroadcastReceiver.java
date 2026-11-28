package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.AbstractC8013vC1;
import defpackage.C2125Ul;
import defpackage.C2556Yo2;
import defpackage.C4431gs2;
import defpackage.EnumC7763uC1;
import defpackage.RunnableC4180fs2;
import defpackage.RunnableC6995r8;

/* loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        C2556Yo2.b(context);
        if (queryParameter == null) {
            throw new NullPointerException("Null backendName");
        }
        EnumC7763uC1 b = AbstractC8013vC1.b(intValue);
        byte[] decode = queryParameter2 != null ? Base64.decode(queryParameter2, 0) : null;
        C4431gs2 c4431gs2 = C2556Yo2.a().d;
        C2125Ul c2125Ul = new C2125Ul(queryParameter, decode, b);
        RunnableC6995r8 runnableC6995r8 = RunnableC6995r8.O;
        c4431gs2.getClass();
        c4431gs2.e.execute(new RunnableC4180fs2(c4431gs2, c2125Ul, i, runnableC6995r8));
    }
}
