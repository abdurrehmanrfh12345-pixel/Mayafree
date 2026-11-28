package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public final class S9 extends L0 {
    public final /* synthetic */ C4105fa d;
    public final /* synthetic */ UD0 e;
    public final /* synthetic */ C4105fa f;

    public S9(C4105fa c4105fa, UD0 ud0, C4105fa c4105fa2) {
        this.d = c4105fa;
        this.e = ud0;
        this.f = c4105fa2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r3.intValue() == r7.getSemanticsOwner().a().g) goto L19;
     */
    @Override // defpackage.L0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(View view, C2962b1 c2962b1) {
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        AccessibilityNodeInfo accessibilityNodeInfo = c2962b1.a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        C4105fa c4105fa = this.d;
        if (c4105fa.c0.t()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        UD0 ud0 = this.e;
        UD0 s = ud0.s();
        while (true) {
            if (s == null) {
                s = null;
                break;
            } else if (s.j0.f(8)) {
                break;
            } else {
                s = s.s();
            }
        }
        Integer valueOf = s != null ? Integer.valueOf(s.O) : null;
        if (valueOf != null) {
        }
        valueOf = -1;
        int intValue = valueOf.intValue();
        c2962b1.b = intValue;
        C4105fa c4105fa2 = this.f;
        accessibilityNodeInfo.setParent(c4105fa2, intValue);
        int i = ud0.O;
        C7357sa c7357sa = c4105fa.c0;
        int e = c7357sa.C.e(i);
        if (e != -1) {
            AbstractC0530Fc f = AbstractC3813eP2.f(c4105fa.getAndroidViewsHandler$ui_release(), e);
            if (f != null) {
                accessibilityNodeInfo.setTraversalBefore(f);
            } else {
                accessibilityNodeInfo.setTraversalBefore(c4105fa2, e);
            }
            C4105fa.a(c4105fa, i, accessibilityNodeInfo, c7357sa.E);
        }
        int e2 = c7357sa.D.e(i);
        if (e2 != -1) {
            AbstractC0530Fc f2 = AbstractC3813eP2.f(c4105fa.getAndroidViewsHandler$ui_release(), e2);
            if (f2 != null) {
                accessibilityNodeInfo.setTraversalAfter(f2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(c4105fa2, e2);
            }
            C4105fa.a(c4105fa, i, accessibilityNodeInfo, c7357sa.F);
        }
    }
}
