package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: uX, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7845uX extends DS {
    public AX Q;
    public String R;
    public MayaAccessibilityService S;
    public AccessibilityNodeInfo T;
    public boolean U;
    public /* synthetic */ Object V;
    public final /* synthetic */ AX W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7845uX(AX ax, CS cs) {
        super(cs);
        this.W = ax;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return this.W.u(this, null, false);
    }
}
