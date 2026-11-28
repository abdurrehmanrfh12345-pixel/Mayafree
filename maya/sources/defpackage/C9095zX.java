package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: zX, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9095zX extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ MayaAccessibilityService P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9095zX(MayaAccessibilityService mayaAccessibilityService, String str) {
        super(1);
        this.P = mayaAccessibilityService;
        this.Q = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0093, code lost:
    
        if (r8 == false) goto L46;
     */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        CharSequence contentDescription;
        String obj2;
        String obj3;
        boolean z;
        String str = this.Q;
        MayaAccessibilityService mayaAccessibilityService = this.P;
        switch (this.O) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                CharSequence text = accessibilityNodeInfo.getText();
                return Boolean.valueOf(!((text == null || (obj3 = text.toString()) == null || !AbstractC1564Pa2.x(obj3, str, true)) && ((contentDescription = accessibilityNodeInfo.getContentDescription()) == null || (obj2 = contentDescription.toString()) == null || !AbstractC1564Pa2.x(obj2, str, true))) && mayaAccessibilityService.y(accessibilityNodeInfo));
            default:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                CharSequence contentDescription2 = accessibilityNodeInfo2.getContentDescription();
                if (contentDescription2 == null) {
                    contentDescription2 = accessibilityNodeInfo2.getText();
                }
                String obj4 = contentDescription2 != null ? contentDescription2.toString() : null;
                if (mayaAccessibilityService.y(accessibilityNodeInfo2)) {
                    C6534pH1 c6534pH1 = AbstractC1144Kz1.a;
                    CharSequence text2 = accessibilityNodeInfo2.getText();
                    if (text2 == null) {
                        text2 = accessibilityNodeInfo2.getContentDescription();
                    }
                    if (AbstractC1144Kz1.a(text2 != null ? text2.toString() : null) == null) {
                        String b = AbstractC1144Kz1.b(obj4);
                        String b2 = AbstractC1144Kz1.b(str);
                        if (b2.length() != 0 && b.length() > b2.length()) {
                            if (!AbstractC1564Pa2.x(obj4 == null ? "" : obj4, "प्रायोजित", false) && !AbstractC2396Xa2.u(b, "sponsored", false) && !AbstractC1564Pa2.x(b, " sponsored ", false) && !AbstractC2396Xa2.m(b, " sponsored", false) && (!AbstractC2396Xa2.u(b, "ad ", false) || AbstractC2396Xa2.u(b2, "ad ", false))) {
                                z = AbstractC1144Kz1.c(obj4, str);
                                break;
                            }
                        }
                        z = false;
                        break;
                    }
                }
                r0 = false;
                return Boolean.valueOf(r0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9095zX(String str, MayaAccessibilityService mayaAccessibilityService) {
        super(1);
        this.Q = str;
        this.P = mayaAccessibilityService;
    }
}
