package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class M21 extends DS {
    public MayaForegroundService Q;
    public U41 R;
    public long S;
    public long T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MayaForegroundService X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M21(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.X = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return MayaForegroundService.h1(this.X, null, 0L, this);
    }
}
