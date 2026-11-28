package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class I01 extends DS {
    public MayaForegroundService Q;
    public Object R;
    public Object S;
    public Object T;
    public Object U;
    public String V;
    public Object W;
    public String X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ MayaForegroundService Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I01(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.Z = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return MayaForegroundService.n0(this.Z, null, null, null, null, null, null, this);
    }
}
