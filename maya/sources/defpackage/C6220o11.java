package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: o11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6220o11 extends DS {
    public MayaForegroundService Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6220o11(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return MayaForegroundService.A0(this.S, this);
    }
}
