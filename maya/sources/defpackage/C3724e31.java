package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: e31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3724e31 extends DS {
    public long Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3724e31(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return MayaForegroundService.l1(this.S, this);
    }
}
