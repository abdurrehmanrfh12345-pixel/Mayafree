package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: yX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8846yX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8846yX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8846yX0 c8846yX0 = (C8846yX0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8846yX0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8846yX0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.o3("user");
        return C0589Fq2.a;
    }
}
