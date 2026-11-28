package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class RY0 extends DS {
    public MayaForegroundService Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RY0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        return this.S.k2(0L, false, this);
    }
}
