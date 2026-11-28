package com.getmaya.android.scheduled;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.getmaya.android.core.MayaForegroundService;
import defpackage.AbstractC8195vw;
import defpackage.C3160bo0;
import defpackage.W5;
import java.io.File;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/scheduled/TaskWakeActivity;", "Landroid/app/Activity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class TaskWakeActivity extends Activity {
    public static volatile long N;
    public static final /* synthetic */ int O = 0;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT < 27) {
            getWindow().addFlags(2621440);
        } else {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0021, code lost:
    
        if (r0.getBooleanExtra("task_tap", false) == true) goto L12;
     */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onResume() {
        boolean z;
        super.onResume();
        Intent intent = getIntent();
        long longExtra = intent != null ? intent.getLongExtra("task_id", 0L) : 0L;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            z = true;
        }
        z = false;
        if (longExtra > 0) {
            N = longExtra;
            File file = W5.a;
            AbstractC8195vw.y(AbstractC8195vw.m("TASK front id=", longExtra, " ", z ? "tap" : "alarm"), ": starting with an activity in front");
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            C3160bo0.F(longExtra, this, z ? "tap" : "front");
        }
        finish();
        overridePendingTransition(0, 0);
    }
}
