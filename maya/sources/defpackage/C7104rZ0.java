package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: rZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7104rZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7104rZ0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7104rZ0 c7104rZ0 = (C7104rZ0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7104rZ0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7104rZ0 c7104rZ0 = new C7104rZ0(this.S, cs);
        c7104rZ0.R = obj;
        return c7104rZ0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        MayaForegroundService mayaForegroundService = this.S;
        try {
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            ((C5735m50) mayaForegroundService.W0.getValue()).b();
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
