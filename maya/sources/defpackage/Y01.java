package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class Y01 extends DS {
    public MayaForegroundService Q;
    public long R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y01(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return MayaForegroundService.u0(this.T, null, null, this);
    }
}
