package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: dX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3593dX0 extends DS {
    public MayaForegroundService Q;
    public C8811yO1 R;
    public String S;
    public Context T;
    public C8811yO1 U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MayaForegroundService X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3593dX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.X = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        return this.X.K1(null, null, this);
    }
}
