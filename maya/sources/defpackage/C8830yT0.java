package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: yT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8830yT0 extends DS {
    public long Q;
    public long R;
    public InterfaceC0439Ef0 S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaAccessibilityService U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8830yT0(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        super(cs);
        this.U = mayaAccessibilityService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.a0(0L, 0L, null, this);
    }
}
