package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: h31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4477h31 extends DS {
    public MayaForegroundService Q;
    public C8811yO1 R;
    public Context S;
    public boolean T;
    public boolean U;
    public /* synthetic */ Object V;
    public final /* synthetic */ MayaForegroundService W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4477h31(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.W = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        return this.W.C3(null, false, this);
    }
}
