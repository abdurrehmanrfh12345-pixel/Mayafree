package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: iX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4847iX0 extends DS {
    public MayaForegroundService Q;
    public C5343kW0 R;
    public String S;
    public U41 T;
    public long U;
    public long V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MayaForegroundService X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4847iX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.X = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return MayaForegroundService.r(this.X, null, this);
    }
}
