package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class NZ0 extends DS {
    public MayaForegroundService Q;
    public Object R;
    public Context S;
    public long T;
    public long U;
    public /* synthetic */ Object V;
    public final /* synthetic */ MayaForegroundService W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NZ0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.W = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return MayaForegroundService.g0(this.W, 0L, null, this);
    }
}
