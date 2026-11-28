package defpackage;

import android.app.NotificationManager;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: sX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7346sX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public MayaForegroundService R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7346sX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7346sX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7346sX0 c7346sX0 = new C7346sX0(this.U, cs);
        c7346sX0.T = obj;
        return c7346sX0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        MayaForegroundService mayaForegroundService;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.T;
            MayaForegroundService mayaForegroundService2 = this.U;
            IW1 d = IW1.g.d(mayaForegroundService2.getApplicationContext());
            this.T = interfaceC7329sT;
            this.R = mayaForegroundService2;
            this.S = 1;
            obj = AbstractC7070rQ2.i(d.f, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            mayaForegroundService = mayaForegroundService2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mayaForegroundService = this.R;
            LX2.c(obj);
        }
        ((V41) obj).getClass();
        mayaForegroundService.c0 = true;
        boolean z = this.U.c0;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (z && this.U.i2()) {
            this.U.v1(R.string.system_status_standby_short);
            return c0589Fq2;
        }
        try {
            ((NotificationManager) this.U.getSystemService("notification")).cancel(7);
        } catch (Throwable unused) {
        }
        this.U.X2("restart not wanted");
        return c0589Fq2;
    }
}
