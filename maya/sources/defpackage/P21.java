package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class P21 extends DS {
    public MayaForegroundService Q;
    public C5343kW0 R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P21(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        return this.T.s3(null, this);
    }
}
