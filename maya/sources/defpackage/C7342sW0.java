package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: sW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7342sW0 extends DS {
    public MayaForegroundService Q;
    public C2392Wz2 R;
    public String S;
    public String T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaForegroundService V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7342sW0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.V = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return MayaForegroundService.d(this.V, null, null, this);
    }
}
