package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: tT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7580tT0 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ MayaAccessibilityService R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7580tT0(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        super(cs);
        this.R = mayaAccessibilityService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        return this.R.P(false, this);
    }
}
