package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: uT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7830uT0 extends DS {
    public MayaAccessibilityService Q;
    public AccessibilityNodeInfo R;
    public String S;
    public int T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ MayaAccessibilityService W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7830uT0(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        super(cs);
        this.W = mayaAccessibilityService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return this.W.R(null, null, this);
    }
}
