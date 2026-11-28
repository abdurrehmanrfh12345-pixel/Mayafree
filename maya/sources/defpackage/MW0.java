package defpackage;

import android.content.Context;
import android.os.Build;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* loaded from: classes.dex */
public final class MW0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C4592hW0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MW0(MayaForegroundService mayaForegroundService, boolean z, C4592hW0 c4592hW0, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = z;
        this.T = c4592hW0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        MW0 mw0 = (MW0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        mw0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new MW0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        MayaForegroundService mayaForegroundService = this.R;
        boolean z = this.S;
        C4592hW0 c4592hW0 = this.T;
        boolean z2 = mayaForegroundService.X3;
        mayaForegroundService.X3 = z;
        if (z) {
            int i = c4592hW0.a;
            Integer num = c4592hW0.b;
            boolean z3 = true;
            if (num == null ? i <= 1 : num.intValue() <= 0) {
                z3 = false;
            }
            mayaForegroundService.g5 = z3;
            C3706dz2 c3706dz2 = C3706dz2.a;
            Context applicationContext = mayaForegroundService.getApplicationContext();
            if (z3) {
                c3706dz2.h(applicationContext, false, C2955az2.T);
            } else {
                c3706dz2.h(applicationContext, false, C2955az2.W);
            }
            if (!z2) {
                File file = W5.a;
                String str = z3 ? "another app is recording" : "a silenced recorder (no microphone type in the background, or the mic privacy switch)";
                int i2 = c4592hW0.a;
                boolean z4 = mayaForegroundService.h5;
                int i3 = Build.VERSION.SDK_INT;
                Object obj2 = c4592hW0.b;
                if (obj2 == null) {
                    obj2 = "?";
                }
                boolean z5 = mayaForegroundService.c5;
                StringBuilder q = AbstractC5894mj.q("WAKE listener hears only digital silence for 5 min: ", i2, str, " recordings=", " inForeground=");
                q.append(z4);
                q.append(" sdk=");
                q.append(i3);
                q.append(" unsilenced=");
                q.append(obj2);
                q.append(" micType=");
                q.append(z5);
                W5.c(q.toString());
            }
        } else {
            mayaForegroundService.g5 = false;
            if (z2) {
                W5.c("WAKE listener hears sound again after a silenced stretch");
            }
        }
        mayaForegroundService.K2();
        return C0589Fq2.a;
    }
}
