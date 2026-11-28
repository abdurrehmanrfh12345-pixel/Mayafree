package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* loaded from: classes.dex */
public final class KZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KZ0(MayaForegroundService mayaForegroundService, String str, String str2, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        KZ0 kz0 = (KZ0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        kz0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new KZ0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        String str = this.S;
        String str2 = this.T;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        MayaForegroundService mayaForegroundService = this.R;
        mayaForegroundService.getClass();
        try {
            C2848aZ c2848aZ = new C2848aZ(mayaForegroundService.getApplicationContext());
            String concat = "Research - ".concat(AbstractC1564Pa2.p0(60, str));
            EO2.j(c2848aZ.b(concat, "pdf"), MayaForegroundService.O2(concat, str2));
        } catch (Exception e) {
            File file = W5.a;
            YK1.d("RESEARCH doc save failed: ", e.getMessage());
        }
        return C0589Fq2.a;
    }
}
