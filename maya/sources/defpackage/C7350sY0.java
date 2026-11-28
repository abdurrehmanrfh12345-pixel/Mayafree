package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: sY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7350sY0 extends DS {
    public String Q;
    public String R;
    public String S;
    public C9114zb2 T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaForegroundService V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7350sY0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.V = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        return this.V.Y1(null, null, null, this);
    }
}
