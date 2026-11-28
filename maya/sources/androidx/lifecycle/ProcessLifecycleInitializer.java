package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.AbstractC7786uI0;
import defpackage.C4526hF2;
import defpackage.C7536tI0;
import defpackage.EnumC5787mI0;
import defpackage.H30;
import defpackage.HC1;
import defpackage.IC1;
import defpackage.InterfaceC4449gx0;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lgx0;", "LzI0;", "<init>", "()V", "lifecycle-process_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC4449gx0 {
    @Override // defpackage.InterfaceC4449gx0
    public final List a() {
        return H30.N;
    }

    @Override // defpackage.InterfaceC4449gx0
    public final Object b(Context context) {
        if (!((HashSet) C4526hF2.y(context).P).contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        if (!AbstractC7786uI0.a.getAndSet(true)) {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new C7536tI0());
        }
        IC1 ic1 = IC1.V;
        ic1.getClass();
        ic1.R = new Handler();
        ic1.S.d(EnumC5787mI0.ON_CREATE);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new HC1(ic1));
        return ic1;
    }
}
