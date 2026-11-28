package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: vT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8080vT0 extends DS {
    public MayaAccessibilityService Q;
    public AccessibilityNodeInfo R;
    public String S;
    public String T;
    public long U;
    public boolean V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MayaAccessibilityService X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8080vT0(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        super(cs);
        this.X = mayaAccessibilityService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.U(null, 0L, this);
    }
}
