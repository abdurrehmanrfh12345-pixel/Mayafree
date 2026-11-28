package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: Wx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2382Wx0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ MayaAccessibilityService P;
    public final /* synthetic */ C1937Sq Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2382Wx0(MayaAccessibilityService mayaAccessibilityService, C1937Sq c1937Sq, int i) {
        super(1);
        this.O = i;
        this.P = mayaAccessibilityService;
        this.Q = c1937Sq;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean z;
        CharSequence text;
        switch (this.O) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                MayaAccessibilityService mayaAccessibilityService = this.P;
                mayaAccessibilityService.getClass();
                C1937Sq e = MayaAccessibilityService.e(accessibilityNodeInfo);
                if (e != null) {
                    if (this.Q.b(e.d(), e.e()) && (text = accessibilityNodeInfo.getText()) != null && !AbstractC2396Xa2.p(text) && mayaAccessibilityService.y(accessibilityNodeInfo)) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            default:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                this.P.getClass();
                return Boolean.valueOf(TX2.b(MayaAccessibilityService.e(accessibilityNodeInfo2), this.Q) && accessibilityNodeInfo2.isClickable());
        }
    }
}
