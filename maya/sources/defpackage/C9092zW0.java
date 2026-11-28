package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: zW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9092zW0 extends DS {
    public MayaForegroundService Q;
    public long R;
    public long S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9092zW0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return MayaForegroundService.g(0L, this, this.U);
    }
}
