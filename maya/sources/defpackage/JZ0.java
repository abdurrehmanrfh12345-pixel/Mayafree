package defpackage;

import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* loaded from: classes.dex */
public final class JZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JZ0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        JZ0 jz0 = (JZ0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        jz0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new JZ0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        boolean z = this.R.R2 != null;
        this.R.R2 = null;
        this.R.j3 = null;
        File file = W5.a;
        String str = C3534dI1.X.v(this.R.getApplicationContext()).J;
        if (str.length() == 0) {
            str = "-";
        }
        W5.c("CALL over reason=" + ((Object) str) + " started_session=" + this.R.P);
        U41 u41 = this.R.O;
        if (u41 != null) {
            u41.M();
        }
        U41 u412 = this.R.O;
        if (u412 != null) {
            u412.U();
        }
        if (this.R.P) {
            this.R.P = false;
            MayaForegroundService mayaForegroundService = this.R;
            if (mayaForegroundService.O != null) {
                mayaForegroundService.U1();
            } else if (!mayaForegroundService.d0) {
                this.R.v1(R.string.system_status_standby_short);
            }
        } else {
            MayaForegroundService mayaForegroundService2 = this.R;
            if (mayaForegroundService2.O != null) {
                if (z && !AbstractC2396Xa2.o(mayaForegroundService2.Q2, this.R.P2)) {
                    MayaForegroundService mayaForegroundService3 = this.R;
                    U41 u413 = mayaForegroundService3.O;
                    String str2 = mayaForegroundService3.Q2;
                    if (u413 == null || !u413.I() || str2 == null) {
                        MayaForegroundService.v0(this.R, "duet over");
                    } else if (u413.c0(str2)) {
                        this.R.P2 = str2;
                    }
                }
                this.R.z3(R.string.system_notif_listening);
            }
        }
        return C0589Fq2.a;
    }
}
