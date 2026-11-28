package defpackage;

import android.app.Activity;

/* loaded from: classes.dex */
public final class GC1 extends D30 {
    final /* synthetic */ IC1 this$0;

    public GC1(IC1 ic1) {
        this.this$0 = ic1;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        this.this$0.c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        IC1 ic1 = this.this$0;
        int i = ic1.N + 1;
        ic1.N = i;
        if (i == 1 && ic1.Q) {
            ic1.S.d(EnumC5787mI0.ON_START);
            ic1.Q = false;
        }
    }
}
