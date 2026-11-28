package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Set;

/* renamed from: yh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8885yh implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (C0030Ah.O.contains(activity.getClass().getName())) {
            synchronized (C0030Ah.N) {
                C2625Zg c2625Zg = C0030Ah.Q;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                c2625Zg.c++;
                Set set = AbstractC7746u80.a;
                c2625Zg.a = (c2625Zg.a > elapsedRealtime ? 1 : (c2625Zg.a == elapsedRealtime ? 0 : -1)) > 0 ? Long.MAX_VALUE : 0L;
            }
            M92 m92 = C0030Ah.S;
            m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Context context;
        if (C0030Ah.O.contains(activity.getClass().getName()) && (context = C0030Ah.P) != null) {
            synchronized (C0030Ah.N) {
                C2625Zg c2625Zg = C0030Ah.Q;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                EnumC7496t80 a = C2313Wg.b.s(context).a();
                boolean isChangingConfigurations = activity.isChangingConfigurations();
                boolean z = true;
                int i = c2625Zg.c - 1;
                if (i < 0) {
                    i = 0;
                }
                c2625Zg.c = i;
                if (i <= 0 && !isChangingConfigurations) {
                    Set set = AbstractC7746u80.a;
                    long j = c2625Zg.a;
                    if (j <= elapsedRealtime) {
                        z = false;
                    }
                    if (z) {
                        c2625Zg.b = elapsedRealtime;
                    }
                    c2625Zg.a = AbstractC7746u80.b(j, elapsedRealtime, a);
                }
            }
        }
    }
}
