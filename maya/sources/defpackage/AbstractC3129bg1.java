package defpackage;

import android.net.ConnectivityManager;

/* renamed from: bg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3129bg1 {
    public static final void a(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }
}
