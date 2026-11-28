package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;

/* renamed from: w03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8216w03 {
    public static final void a(TO to, InterfaceC0216Cb1 interfaceC0216Cb1) {
        C1561Pa c1561Pa = C1561Pa.j;
        int i = to.P;
        InterfaceC0216Cb1 h = CP0.h(to, interfaceC0216Cb1);
        InterfaceC3431ct1 n = to.n();
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to, JO.f, c1561Pa);
        YQ2.c(to, JO.e, n);
        YQ2.c(to, JO.d, h);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
            AbstractC4244g8.n(i, to, i, c6060nO);
        }
        to.r(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object b(ZO zo, PD1 pd1) {
        if (!((AbstractC0112Bb1) zo).N.Z) {
            EX2.e("Cannot read CompositionLocal because the Modifier node is not currently attached.");
            throw null;
        }
        C3181bt1 c3181bt1 = (C3181bt1) AbstractC4793iJ2.g(zo).h0;
        c3181bt1.getClass();
        return AbstractC8716y03.b(c3181bt1, pd1);
    }

    public static void c(int i, Context context, String str, String str2) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.createNotificationChannel(new NotificationChannel("maya_marketing", AbstractC8320wQ2.h(context, R.string.system_channel_marketing, new Object[0]), 3));
        PendingIntent activity = PendingIntent.getActivity(context, i, new Intent(context, (Class<?>) MainActivity.class).addFlags(335544320), 201326592);
        try {
            C6888qh1 c6888qh1 = new C6888qh1(context, "maya_marketing");
            c6888qh1.v.icon = android.R.drawable.ic_menu_agenda;
            c6888qh1.e = C6888qh1.c(str);
            c6888qh1.f = C6888qh1.c(str2);
            C6510pB1 c6510pB1 = new C6510pB1(12);
            c6510pB1.P = C6888qh1.c(str2);
            c6888qh1.e(c6510pB1);
            c6888qh1.d(16);
            c6888qh1.g = activity;
            HT2.d(context, c6888qh1, "maya_marketing");
            notificationManager.notify(i, c6888qh1.b());
        } catch (Throwable unused) {
        }
    }
}
