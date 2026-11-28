package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* loaded from: classes.dex */
public final class RZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C7562tO2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RZ0(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        C7562tO2 c7562tO2 = C7562tO2.W;
        this.R = mayaForegroundService;
        this.S = str;
        this.T = c7562tO2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        RZ0 rz0 = (RZ0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        rz0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new RZ0(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        MayaForegroundService mayaForegroundService = this.R;
        String str = this.S;
        this.T.getClass();
        String str2 = C7562tO2.a0;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        mayaForegroundService.getClass();
        try {
            AbstractC1250Ma0.o(new C2848aZ(mayaForegroundService.getApplicationContext()).b("Script - ".concat(AbstractC1564Pa2.p0(60, str)), "txt"), str + "\n\n" + str2);
        } catch (Exception e) {
            File file = W5.a;
            YK1.d("SCRIPT doc save failed: ", e.getMessage());
        }
        return C0589Fq2.a;
    }
}
