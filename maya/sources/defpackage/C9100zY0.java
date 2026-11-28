package defpackage;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* renamed from: zY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9100zY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9100zY0(CS cs, MayaForegroundService mayaForegroundService, boolean z) {
        super(2, cs);
        this.S = z;
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9100zY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C9100zY0(cs, this.T, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C5688lu c5688lu;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            if (this.S) {
                C6438ou c6438ou = C6438ou.a;
                Context applicationContext = this.T.getApplicationContext();
                this.R = 1;
                obj = c6438ou.a(applicationContext, EnumC0710Gv.P, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                c5688lu = (C5688lu) obj;
            } else {
                C6438ou c6438ou2 = C6438ou.a;
                Context applicationContext2 = this.T.getApplicationContext();
                this.R = 2;
                obj = c6438ou2.e(this, applicationContext2, true);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                c5688lu = (C5688lu) obj;
            }
        } else if (i == 1) {
            LX2.c(obj);
            c5688lu = (C5688lu) obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            c5688lu = (C5688lu) obj;
        }
        if (c5688lu.a) {
            MayaForegroundService mayaForegroundService = this.T;
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            mayaForegroundService.F1();
        } else {
            File file = W5.a;
            IB0.l("CALL button ", this.S ? "answer" : "reject", " FAILED: ", c5688lu.b);
            MayaForegroundService mayaForegroundService2 = this.T;
            boolean z = this.S;
            String str = c5688lu.b;
            C3160bo0 c3160bo02 = MayaForegroundService.p5;
            NotificationManager notificationManager = (NotificationManager) mayaForegroundService2.getSystemService("notification");
            PendingIntent service = PendingIntent.getService(mayaForegroundService2, 21, new Intent(mayaForegroundService2, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ANSWER_CALL"), 67108864);
            PendingIntent service2 = PendingIntent.getService(mayaForegroundService2, 22, new Intent(mayaForegroundService2, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REJECT_CALL"), 67108864);
            String h = AbstractC8320wQ2.h(mayaForegroundService2, z ? R.string.system_call_pick_up_failed : R.string.system_call_reject_failed, new Object[0]);
            C6888qh1 c6888qh1 = new C6888qh1(mayaForegroundService2, "maya_calls");
            c6888qh1.v.icon = android.R.drawable.sym_call_incoming;
            c6888qh1.e = C6888qh1.c(h);
            c6888qh1.f = C6888qh1.c(AbstractC1564Pa2.p0(120, str));
            C6510pB1 c6510pB1 = new C6510pB1(12);
            c6510pB1.P = C6888qh1.c(str);
            c6888qh1.e(c6510pB1);
            c6888qh1.o = "call";
            c6888qh1.j = 1;
            c6888qh1.d(2);
            c6888qh1.a(android.R.drawable.sym_action_call, AbstractC8320wQ2.h(mayaForegroundService2, R.string.system_call_action_pick_up, new Object[0]), service);
            c6888qh1.a(android.R.drawable.ic_menu_close_clear_cancel, AbstractC8320wQ2.h(mayaForegroundService2, R.string.system_call_action_reject, new Object[0]), service2);
            try {
                notificationManager.notify(23, c6888qh1.b());
            } catch (Throwable unused) {
            }
        }
        MayaForegroundService mayaForegroundService3 = this.T;
        C3160bo0 c3160bo03 = MayaForegroundService.p5;
        mayaForegroundService3.P2();
        if (this.T.d0) {
            MayaForegroundService mayaForegroundService4 = this.T;
            if (mayaForegroundService4.f0 == null) {
                mayaForegroundService4.j3();
            }
        }
        return C0589Fq2.a;
    }
}
