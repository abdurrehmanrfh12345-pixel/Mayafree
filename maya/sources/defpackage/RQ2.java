package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class RQ2 {
    public static C1854Rv0 a;

    public static C0006Ab a(String str, C6655pl2 c6655pl2, long j, PW pw, InterfaceC0119Bd0 interfaceC0119Bd0, List list, int i, int i2) {
        int i3 = i2 & 32;
        H30 h30 = H30.N;
        return new C0006Ab(new C0422Eb(str, c6655pl2, i3 != 0 ? h30 : list, h30, interfaceC0119Bd0, pw), i, false, j);
    }

    public static int b(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : AbstractC9137zh1.a(new C0136Bh1(context).a) ? 0 : -1;
        }
        throw new NullPointerException("permission must be non-null");
    }

    public static Executor c(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? AbstractC5075jS.a(context) : new U50(new Handler(context.getMainLooper()), 0);
    }

    public static void d(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC5326kS.a(context, broadcastReceiver, intentFilter, null, null, 4);
        } else {
            AbstractC4826iS.a(context, broadcastReceiver, intentFilter, null, null, 4);
        }
    }

    public static boolean e(Activity activity, String str) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return i >= 32 ? C2.a(activity, str) : i == 31 ? B2.b(activity, str) : A2.c(activity, str);
        }
        return false;
    }

    public static final double f(long j) {
        return ((j >>> 11) * 2048) + (j & 2047);
    }
}
