package defpackage;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class HC1 extends D30 {
    final /* synthetic */ IC1 this$0;

    public HC1(IC1 ic1) {
        this.this$0 = ic1;
    }

    @Override // defpackage.D30, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 29) {
            int i = BJ1.O;
            ((BJ1) activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag")).N = this.this$0.U;
        }
    }

    @Override // defpackage.D30, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        IC1 ic1 = this.this$0;
        int i = ic1.O - 1;
        ic1.O = i;
        if (i == 0) {
            ic1.R.postDelayed(ic1.T, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        FC1.a(activity, new GC1(this.this$0));
    }

    @Override // defpackage.D30, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        IC1 ic1 = this.this$0;
        int i = ic1.N - 1;
        ic1.N = i;
        if (i == 0 && ic1.P) {
            ic1.S.d(EnumC5787mI0.ON_STOP);
            ic1.Q = true;
        }
    }
}
