package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: wX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8346wX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8346wX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8346wX0 c8346wX0 = (C8346wX0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8346wX0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8346wX0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        MayaForegroundService mayaForegroundService = this.R;
        if (mayaForegroundService.O == null) {
            mayaForegroundService.P = true;
            MayaForegroundService.g3(this.R, false, false, 3);
        }
        return C0589Fq2.a;
    }
}
