package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class Y21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y21(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Y21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new Y21(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AS as = AbstractC3759eC0.a;
        MayaForegroundService mayaForegroundService = this.R;
        AbstractC5759mB0 d = AbstractC3759eC0.d(mayaForegroundService.getApplicationContext());
        long j = mayaForegroundService.getApplicationContext().getApplicationContext().getSharedPreferences("maya_key_standing", 0).getLong("told_at", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (j > 0) {
            long j2 = currentTimeMillis - j;
            z = j2 < 0 || j2 >= 43200000;
        }
        return new C1727Qp1(d, Boolean.valueOf(z));
    }
}
