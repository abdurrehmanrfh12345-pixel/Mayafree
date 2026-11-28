package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class M01 extends DS {
    public MayaForegroundService Q;
    public U41 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M01(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return MayaForegroundService.q0(this, null, this.U);
    }
}
