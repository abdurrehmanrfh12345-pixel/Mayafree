package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class D11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D11(MayaForegroundService mayaForegroundService, int i, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((D11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new D11(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        MayaForegroundService mayaForegroundService = this.R;
        U41 u41 = mayaForegroundService.O;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (u41 == null && !mayaForegroundService.k3() && !this.R.d0) {
            this.R.i2 = false;
            this.R.v1(this.S);
        }
        return c0589Fq2;
    }
}
