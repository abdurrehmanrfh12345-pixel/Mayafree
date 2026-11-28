package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class GX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5751m90 R = C5751m90.a;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        GX0 gx0 = (GX0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        gx0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new GX0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Context applicationContext = this.S.getApplicationContext();
        this.R.getClass();
        C5751m90.e(applicationContext);
        return C0589Fq2.a;
    }
}
