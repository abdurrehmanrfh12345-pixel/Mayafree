package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: tY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7600tY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ U41 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C7640ti0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7600tY0(MayaForegroundService mayaForegroundService, U41 u41, String str, C7640ti0 c7640ti0, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = u41;
        this.T = str;
        this.U = c7640ti0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7600tY0 c7600tY0 = (C7600tY0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7600tY0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7600tY0(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        long j = this.U.b;
        MayaForegroundService mayaForegroundService = this.R;
        F82 f82 = mayaForegroundService.y3;
        if (f82 != null) {
            f82.g(null);
        }
        mayaForegroundService.y3 = KX2.d(mayaForegroundService.N, null, 0, new C4719i11(mayaForegroundService, this.S, this.T, mayaForegroundService.getApplicationContext(), j, null), 3);
        return C0589Fq2.a;
    }
}
