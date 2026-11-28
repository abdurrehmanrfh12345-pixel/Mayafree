package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.List;

/* loaded from: classes.dex */
public final class ZY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZY0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((ZY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new ZY0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        M92 m92 = MayaForegroundService.D5;
        EnumC5732m41 enumC5732m41 = EnumC5732m41.O;
        m92.getClass();
        m92.j(null, enumC5732m41);
        boolean z = this.R.i2;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (z) {
            return c0589Fq2;
        }
        U41 u41 = this.R.O;
        if (u41 != null) {
            List list = U41.R0;
            u41.b0(false);
        }
        MayaForegroundService mayaForegroundService = this.R;
        mayaForegroundService.O = null;
        MayaForegroundService.g3(mayaForegroundService, false, false, 2);
        return c0589Fq2;
    }
}
