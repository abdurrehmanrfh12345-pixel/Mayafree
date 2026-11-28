package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: kX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5347kX0 extends DS {
    public MayaForegroundService Q;
    public U41 R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5347kX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return MayaForegroundService.s(this, null, this.T);
    }
}
