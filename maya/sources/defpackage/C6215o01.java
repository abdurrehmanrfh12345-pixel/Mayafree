package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: o01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6215o01 extends DS {
    public Object Q;
    public Object R;
    public Object S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6215o01(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return MayaForegroundService.j0(this.U, this);
    }
}
