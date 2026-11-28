package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class W01 extends DS {
    public MayaForegroundService Q;
    public X5 R;
    public UU1 S;
    public boolean T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaForegroundService V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W01(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.V = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return MayaForegroundService.t0(this.V, false, false, this);
    }
}
