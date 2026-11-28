package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.List;
import java.util.Locale;

/* renamed from: Nx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1446Nx0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ MayaAccessibilityService P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1446Nx0(MayaAccessibilityService mayaAccessibilityService, int i) {
        super(1);
        this.O = i;
        this.P = mayaAccessibilityService;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008f, code lost:
    
        if (defpackage.OC2.b(r8 != null ? r8.toString() : null) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c7, code lost:
    
        if (defpackage.AbstractC5574lR1.a(r8 != null ? r8.toString() : null) != false) goto L58;
     */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        String obj2;
        String obj3;
        String obj4;
        boolean z = false;
        MayaAccessibilityService mayaAccessibilityService = this.P;
        switch (this.O) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                if (TX2.b(contentDescription != null ? contentDescription.toString() : null, "Playback") && accessibilityNodeInfo.isClickable() && mayaAccessibilityService.y(accessibilityNodeInfo)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                return Boolean.valueOf(MayaAccessibilityService.a(mayaAccessibilityService, (AccessibilityNodeInfo) obj));
            case 2:
                return Boolean.valueOf(MayaAccessibilityService.a(mayaAccessibilityService, (AccessibilityNodeInfo) obj));
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo2)) {
                    C6534pH1 c6534pH1 = AbstractC1144Kz1.a;
                    CharSequence text = accessibilityNodeInfo2.getText();
                    if (text == null) {
                        text = accessibilityNodeInfo2.getContentDescription();
                    }
                    if (AbstractC1144Kz1.a(text != null ? text.toString() : null) != null) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 4:
                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo3.isClickable() && mayaAccessibilityService.y(accessibilityNodeInfo3)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                AccessibilityNodeInfo accessibilityNodeInfo4 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo4)) {
                    CharSequence contentDescription2 = accessibilityNodeInfo4.getContentDescription();
                    obj2 = contentDescription2 != null ? contentDescription2.toString() : null;
                    if (AbstractC2396Xa2.u(AbstractC1564Pa2.s0(obj2 != null ? obj2 : "").toString().toLowerCase(Locale.ROOT), "like button", false)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 6:
                AccessibilityNodeInfo accessibilityNodeInfo5 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo5)) {
                    CharSequence contentDescription3 = accessibilityNodeInfo5.getContentDescription();
                    obj2 = contentDescription3 != null ? contentDescription3.toString() : null;
                    if (AbstractC2396Xa2.u(AbstractC1564Pa2.s0(obj2 != null ? obj2 : "").toString().toLowerCase(Locale.ROOT), "reels, tab", false)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 7:
                AccessibilityNodeInfo accessibilityNodeInfo6 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo6) && accessibilityNodeInfo6.isClickable()) {
                    CharSequence contentDescription4 = accessibilityNodeInfo6.getContentDescription();
                    if (contentDescription4 == null) {
                        contentDescription4 = accessibilityNodeInfo6.getText();
                    }
                    if (contentDescription4 != null && (obj3 = contentDescription4.toString()) != null && (obj4 = AbstractC1564Pa2.s0(obj3).toString()) != null && obj4.equalsIgnoreCase("Send")) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 8:
                AccessibilityNodeInfo accessibilityNodeInfo7 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo7) && TX2.b(accessibilityNodeInfo7.getViewIdResourceName(), "com.instagram.android:id/".concat("row_search_user_username"))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                AccessibilityNodeInfo accessibilityNodeInfo8 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo8) && TX2.b(accessibilityNodeInfo8.getViewIdResourceName(), "com.instagram.android:id/".concat("row_search_keyword_subtitle"))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 10:
                AccessibilityNodeInfo accessibilityNodeInfo9 = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo9.isEditable() && mayaAccessibilityService.y(accessibilityNodeInfo9)) {
                    List list = AbstractC5574lR1.a;
                    CharSequence contentDescription5 = accessibilityNodeInfo9.getContentDescription();
                    if (!AbstractC5574lR1.a(contentDescription5 != null ? contentDescription5.toString() : null)) {
                        CharSequence text2 = accessibilityNodeInfo9.getText();
                        break;
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 11:
                AccessibilityNodeInfo accessibilityNodeInfo10 = (AccessibilityNodeInfo) obj;
                List list2 = OC2.a;
                mayaAccessibilityService.getClass();
                if (!OC2.b(MayaAccessibilityService.A(accessibilityNodeInfo10))) {
                    CharSequence text3 = accessibilityNodeInfo10.getText();
                    break;
                }
                z = true;
                return Boolean.valueOf(z);
            case 12:
                AccessibilityNodeInfo accessibilityNodeInfo11 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo11)) {
                    CharSequence contentDescription6 = accessibilityNodeInfo11.getContentDescription();
                    obj2 = contentDescription6 != null ? contentDescription6.toString() : null;
                    String lowerCase = AbstractC1564Pa2.s0(obj2 != null ? obj2 : "").toString().toLowerCase(Locale.ROOT);
                    if (AbstractC2396Xa2.u(lowerCase, "like this video", false) || lowerCase.equals("like")) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case TYPE_UINT32_VALUE:
                AccessibilityNodeInfo accessibilityNodeInfo12 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo12) && accessibilityNodeInfo12.getContentDescription() != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                AccessibilityNodeInfo accessibilityNodeInfo13 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo13) && accessibilityNodeInfo13.getContentDescription() != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
