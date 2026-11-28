package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: r31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6977r31 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ MayaForegroundService R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6977r31(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        return MayaForegroundService.n1(this.R, null, null, this);
    }
}
