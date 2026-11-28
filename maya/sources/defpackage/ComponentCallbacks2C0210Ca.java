package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* renamed from: Ca, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C0210Ca implements ComponentCallbacks2 {
    public final /* synthetic */ C7295sK1 N;

    public ComponentCallbacks2C0210Ca(C7295sK1 c7295sK1) {
        this.N = c7295sK1;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        C7295sK1 c7295sK1 = this.N;
        synchronized (c7295sK1) {
            c7295sK1.a.a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        C7295sK1 c7295sK1 = this.N;
        synchronized (c7295sK1) {
            c7295sK1.a.a();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        C7295sK1 c7295sK1 = this.N;
        synchronized (c7295sK1) {
            c7295sK1.a.a();
        }
    }
}
