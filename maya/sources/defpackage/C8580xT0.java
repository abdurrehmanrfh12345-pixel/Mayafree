package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: xT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8580xT0 extends DS {
    public MayaAccessibilityService Q;
    public AccessibilityNodeInfo R;
    public String S;
    public EnumC3921eq2 T;
    public StringBuilder U;
    public int V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ MayaAccessibilityService Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8580xT0(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        super(cs);
        this.Y = mayaAccessibilityService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.Z(null, null, null, this);
    }
}
