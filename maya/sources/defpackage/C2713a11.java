package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: a11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2713a11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2713a11(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2713a11 c2713a11 = (C2713a11) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2713a11.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2713a11(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        MayaForegroundService mayaForegroundService = this.R;
        F82 f82 = mayaForegroundService.K3;
        if (f82 == null || !f82.c()) {
            mayaForegroundService.K3 = KX2.d(mayaForegroundService.N, null, 0, new C6847qX0(mayaForegroundService, null), 3);
        }
        return C0589Fq2.a;
    }
}
