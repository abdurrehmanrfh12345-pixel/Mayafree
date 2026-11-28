package com.getmaya.android.core;

import android.app.Activity;
import defpackage.C3160bo0;
import defpackage.W5;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/core/WakeRearmActivity;", "Landroid/app/Activity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class WakeRearmActivity extends Activity {
    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        W5.c("WAKE deaf notification tapped: re-arming with the app in front");
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        C3160bo0.s(2, this, "by the deaf notification's tap", false);
        finish();
        overridePendingTransition(0, 0);
    }
}
