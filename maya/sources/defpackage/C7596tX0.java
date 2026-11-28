package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: tX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7596tX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7596tX0(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7596tX0 c7596tX0 = (C7596tX0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7596tX0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7596tX0(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        U41 u41 = this.R.O;
        if (u41 != null) {
            U41.V(u41, this.S, false, false, 6);
        }
        return C0589Fq2.a;
    }
}
