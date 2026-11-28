package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: yW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8842yW0 extends DS {
    public int Q;
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8842yW0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return MayaForegroundService.f(this.T, this);
    }
}
