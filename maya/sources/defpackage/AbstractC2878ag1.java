package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;

/* renamed from: ag1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2878ag1 {
    public static final Network a(ConnectivityManager connectivityManager) {
        return connectivityManager.getActiveNetwork();
    }
}
