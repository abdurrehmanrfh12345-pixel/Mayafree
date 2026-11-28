package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.getmaya.android.R;

/* renamed from: ir2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4928ir2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4928ir2(Context context, long j, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4928ir2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4928ir2 c4928ir2 = new C4928ir2(this.S, this.T, cs);
        c4928ir2.R = obj;
        return c4928ir2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Context context = this.S;
        try {
            if (NQ2.b == null) {
                C9135zh c9135zh = new C9135zh(2);
                RQ2.d(context, c9135zh, new IntentFilter("com.getmaya.android.UNLOCK_WAIT_CANCEL"));
                NQ2.b = c9135zh;
            }
        } catch (Throwable unused) {
        }
        Context context2 = this.S;
        long j = this.T;
        try {
            NotificationManager notificationManager = (NotificationManager) context2.getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("maya_unlock_wait", AbstractC8320wQ2.h(context2, R.string.system_channel_unlock, new Object[0]), 4));
            PendingIntent broadcast = PendingIntent.getBroadcast(context2, 7365, new Intent("com.getmaya.android.UNLOCK_WAIT_CANCEL").setPackage(context2.getPackageName()), 201326592);
            String h = AbstractC8320wQ2.h(context2, R.string.system_unlock_wait_text, new Object[0]);
            C6888qh1 c6888qh1 = new C6888qh1(context2, "maya_unlock_wait");
            c6888qh1.v.icon = android.R.drawable.ic_lock_lock;
            c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(context2, R.string.system_unlock_wait_title, new Object[0]));
            c6888qh1.f = C6888qh1.c(h);
            C6510pB1 c6510pB1 = new C6510pB1(12);
            c6510pB1.P = C6888qh1.c(h);
            c6888qh1.e(c6510pB1);
            c6888qh1.q = 1;
            c6888qh1.j = 1;
            c6888qh1.o = "reminder";
            c6888qh1.d(8);
            c6888qh1.d(2);
            c6888qh1.t = j + 5000;
            c6888qh1.a(0, AbstractC8320wQ2.h(context2, R.string.system_unlock_wait_cancel, new Object[0]), broadcast);
            notificationManager.notify(7365, c6888qh1.b());
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
