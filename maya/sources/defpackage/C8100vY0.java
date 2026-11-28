package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: vY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8100vY0 extends DS {
    public MayaForegroundService Q;
    public String R;
    public Object S;
    public C4625he1 T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaForegroundService V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8100vY0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.V = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return MayaForegroundService.T(this, this.V, null);
    }
}
