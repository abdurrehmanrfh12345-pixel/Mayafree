package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: m11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5720m11 extends DS {
    public MayaForegroundService Q;
    public C3699dy R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5720m11(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return MayaForegroundService.z0(this.U, null, 0, this);
    }
}
