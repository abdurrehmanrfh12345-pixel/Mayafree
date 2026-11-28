package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: e11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3715e11 extends DS {
    public MayaForegroundService Q;
    public String R;
    public String S;
    public String T;
    public String U;
    public /* synthetic */ Object V;
    public final /* synthetic */ MayaForegroundService W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3715e11(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.W = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return MayaForegroundService.w0(this.W, null, null, null, null, this);
    }
}
