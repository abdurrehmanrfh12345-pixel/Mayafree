package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* renamed from: jg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5133jg1 {
    public static final /* synthetic */ int a = 0;

    static {
        C7363sb1.t("NetworkStateTracker");
    }

    public static final C4633hg1 a(ConnectivityManager connectivityManager) {
        boolean z;
        NetworkCapabilities a2;
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        try {
            a2 = AbstractC2623Zf1.a(connectivityManager, AbstractC2878ag1.a(connectivityManager));
        } catch (SecurityException unused) {
            C7363sb1.m().getClass();
        }
        if (a2 != null) {
            z = AbstractC2623Zf1.b(a2, 16);
            return new C4633hg1(z2, z, connectivityManager.isActiveNetworkMetered(), activeNetworkInfo == null && !activeNetworkInfo.isRoaming());
        }
        z = false;
        return new C4633hg1(z2, z, connectivityManager.isActiveNetworkMetered(), activeNetworkInfo == null && !activeNetworkInfo.isRoaming());
    }
}
