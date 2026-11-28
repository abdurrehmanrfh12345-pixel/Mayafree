package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class ZZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZZ0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ZZ0 zz0 = (ZZ0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        zz0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new ZZ0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        if (this.R.d0) {
            this.R.C2();
        }
        return C0589Fq2.a;
    }
}
