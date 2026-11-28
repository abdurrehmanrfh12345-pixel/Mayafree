package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: l31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5478l31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5478l31(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5478l31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5478l31(this.R, cs);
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
        this.R.w3 = false;
        F82 f82 = this.R.x3;
        if (f82 != null) {
            f82.g(null);
        }
        U41 u41 = this.R.O;
        if (u41 != null) {
            u41.b0(true);
        }
        MayaForegroundService mayaForegroundService = this.R;
        mayaForegroundService.O = null;
        MayaForegroundService.g3(mayaForegroundService, true, false, 2);
        return c0589Fq2;
    }
}
