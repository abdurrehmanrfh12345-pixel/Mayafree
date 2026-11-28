package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: mZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5855mZ0 extends DS {
    public MayaForegroundService Q;
    public FI R;
    public String S;
    public String T;
    public boolean U;
    public /* synthetic */ Object V;
    public final /* synthetic */ MayaForegroundService W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5855mZ0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.W = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return MayaForegroundService.d0(this.W, false, null, null, this);
    }
}
