package defpackage;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.TypedValue;

/* renamed from: Bj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0143Bj0 extends C0247Cj0 {
    public static final Object c = new Object();
    public static final C0143Bj0 d = new Object();

    public static AlertDialog e(Context context, int i, MH2 mh2, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(AbstractC8284wH2.b(context, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = context.getResources();
        String string = i != 1 ? i != 2 ? i != 3 ? resources.getString(R.string.ok) : resources.getString(com.getmaya.android.R.string.common_google_play_services_enable_button) : resources.getString(com.getmaya.android.R.string.common_google_play_services_update_button) : resources.getString(com.getmaya.android.R.string.common_google_play_services_install_button);
        if (string != null) {
            builder.setPositiveButton(string, mh2);
        }
        String c2 = AbstractC8284wH2.c(context, i);
        if (c2 != null) {
            builder.setTitle(c2);
        }
        new IllegalArgumentException();
        return builder.create();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [n50, android.app.DialogFragment] */
    public static void f(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        AbstractC8082vT2.l(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragment.N = alertDialog;
        if (onCancelListener != null) {
            dialogFragment.O = onCancelListener;
        }
        dialogFragment.show(fragmentManager, str);
    }

    public final void d(Activity activity, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e = e(activity, i, new EH2(super.b(i, activity, "d"), activity), onCancelListener);
        if (e == null) {
            return;
        }
        f(activity, e, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        new IllegalArgumentException();
        if (i == 18) {
            new GH2(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            return;
        }
        String e = i == 6 ? AbstractC8284wH2.e(context, "common_google_play_services_resolution_required_title") : AbstractC8284wH2.c(context, i);
        if (e == null) {
            e = context.getResources().getString(com.getmaya.android.R.string.common_google_play_services_notification_ticker);
        }
        String d2 = (i == 6 || i == 19) ? AbstractC8284wH2.d(context, "common_google_play_services_resolution_required_text", AbstractC8284wH2.a(context)) : AbstractC8284wH2.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        AbstractC8082vT2.k(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        C6888qh1 c6888qh1 = new C6888qh1(context, null);
        c6888qh1.n = true;
        c6888qh1.d(16);
        c6888qh1.e = C6888qh1.c(e);
        C6510pB1 c6510pB1 = new C6510pB1(12);
        c6510pB1.P = C6888qh1.c(d2);
        c6888qh1.e(c6510pB1);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC8292wJ2.b == null) {
            AbstractC8292wJ2.b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (AbstractC8292wJ2.b.booleanValue()) {
            c6888qh1.v.icon = context.getApplicationInfo().icon;
            c6888qh1.j = 2;
            if (AbstractC8292wJ2.c(context)) {
                c6888qh1.a(com.getmaya.android.R.drawable.common_full_open_on_phone, resources.getString(com.getmaya.android.R.string.common_open_on_phone), pendingIntent);
            } else {
                c6888qh1.g = pendingIntent;
            }
        } else {
            c6888qh1.v.icon = R.drawable.stat_sys_warning;
            c6888qh1.v.tickerText = C6888qh1.c(resources.getString(com.getmaya.android.R.string.common_google_play_services_notification_ticker));
            c6888qh1.v.when = System.currentTimeMillis();
            c6888qh1.g = pendingIntent;
            c6888qh1.f = C6888qh1.c(d2);
        }
        synchronized (c) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.getmaya.android.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        c6888qh1.s = "com.google.android.gms.availability";
        Notification b = c6888qh1.b();
        if (i == 1 || i == 2 || i == 3) {
            AbstractC0663Gj0.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }

    public final void h(Activity activity, InterfaceC8536xI0 interfaceC8536xI0, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e = e(activity, i, new LH2(super.b(i, activity, "d"), interfaceC8536xI0), onCancelListener);
        if (e == null) {
            return;
        }
        f(activity, e, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
