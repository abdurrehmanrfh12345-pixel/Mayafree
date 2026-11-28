package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: nX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6097nX0 extends DS {
    public MayaForegroundService Q;
    public AbstractC5032jH0 R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6097nX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return MayaForegroundService.t(this, null, this.T, null);
    }
}
