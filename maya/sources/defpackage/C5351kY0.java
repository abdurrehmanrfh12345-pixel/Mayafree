package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: kY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5351kY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5351kY0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5351kY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5351kY0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        boolean z = this.R.i2;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z) {
            MayaForegroundService mayaForegroundService = this.R;
            if (mayaForegroundService.O == null && !mayaForegroundService.k3()) {
                this.R.v1(MayaForegroundService.u5);
                M92 m92 = MayaForegroundService.D5;
                EnumC5732m41 enumC5732m41 = EnumC5732m41.R;
                m92.getClass();
                m92.j(null, enumC5732m41);
            }
        }
        return c0589Fq2;
    }
}
