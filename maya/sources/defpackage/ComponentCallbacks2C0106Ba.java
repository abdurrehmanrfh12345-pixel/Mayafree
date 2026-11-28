package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;

/* renamed from: Ba, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C0106Ba implements ComponentCallbacks2 {
    public final /* synthetic */ Configuration N;
    public final /* synthetic */ C2166Uv0 O;

    public ComponentCallbacks2C0106Ba(Configuration configuration, C2166Uv0 c2166Uv0) {
        this.N = configuration;
        this.O = c2166Uv0;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.N;
        int updateFrom = configuration2.updateFrom(configuration);
        Iterator it = this.O.a.entrySet().iterator();
        while (it.hasNext()) {
            C1958Sv0 c1958Sv0 = (C1958Sv0) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (c1958Sv0 == null || Configuration.needNewResources(updateFrom, c1958Sv0.b)) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.O.a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        this.O.a.clear();
    }
}
