package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: wW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8342wW0 extends DS {
    public MayaForegroundService Q;
    public long R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8342wW0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        return this.T.w1(0L, this);
    }
}
