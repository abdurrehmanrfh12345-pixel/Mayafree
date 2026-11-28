package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class UY0 extends DS {
    public MayaForegroundService Q;
    public String R;
    public Object S;
    public Object T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaForegroundService V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UY0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.V = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return MayaForegroundService.Y(this, this.V, null);
    }
}
