package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Locale;

/* loaded from: classes.dex */
public final class P52 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ W52 P;
    public final /* synthetic */ MayaAccessibilityService Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P52(W52 w52, MayaAccessibilityService mayaAccessibilityService, int i) {
        super(0);
        this.O = i;
        this.P = w52;
        this.Q = mayaAccessibilityService;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bf, code lost:
    
        if (r0.equals("follow back") != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e3, code lost:
    
        r0 = defpackage.EnumC3951ey0.N;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00de, code lost:
    
        if (r0.equals("follow") == false) goto L48;
     */
    @Override // defpackage.InterfaceC0439Ef0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        CharSequence text;
        String obj;
        EnumC3951ey0 enumC3951ey0;
        switch (this.O) {
            case 0:
                String concat = "com.instagram.android:id/".concat("layout_comment_thread_post_button_icon");
                this.P.getClass();
                return W52.e(this.Q, concat);
            case 1:
                String concat2 = "com.instagram.android:id/".concat("profile_header_follow_button");
                this.P.getClass();
                AccessibilityNodeInfo e = W52.e(this.Q, concat2);
                if (e == null || (text = e.getText()) == null || (obj = text.toString()) == null) {
                    return null;
                }
                String lowerCase = AbstractC1564Pa2.s0(obj).toString().toLowerCase(Locale.ROOT);
                int hashCode = lowerCase.hashCode();
                EnumC3951ey0 enumC3951ey02 = EnumC3951ey0.P;
                EnumC3951ey0 enumC3951ey03 = EnumC3951ey0.O;
                switch (hashCode) {
                    case -1268958287:
                        break;
                    case 693933934:
                        if (lowerCase.equals("requested")) {
                            enumC3951ey0 = enumC3951ey02;
                            break;
                        }
                        enumC3951ey0 = EnumC3951ey0.Q;
                        break;
                    case 765915793:
                        if (lowerCase.equals("following")) {
                            enumC3951ey0 = enumC3951ey03;
                            break;
                        }
                        enumC3951ey0 = EnumC3951ey0.Q;
                        break;
                    case 1537892342:
                        break;
                    default:
                        enumC3951ey0 = EnumC3951ey0.Q;
                        break;
                }
                if (enumC3951ey0 == enumC3951ey03 || enumC3951ey0 == enumC3951ey02) {
                    return enumC3951ey0;
                }
                return null;
            case 2:
                String concat3 = "com.instagram.android:id/".concat("row_thread_composer_edittext");
                this.P.getClass();
                return W52.e(this.Q, concat3);
            case 3:
                String concat4 = "com.instagram.android:id/".concat("row_thread_composer_edittext");
                this.P.getClass();
                AccessibilityNodeInfo e2 = W52.e(this.Q, concat4);
                if (e2 == null) {
                    return null;
                }
                try {
                    e2.refresh();
                } catch (Throwable unused) {
                }
                CharSequence text2 = e2.getText();
                String obj2 = text2 != null ? text2.toString() : null;
                if (obj2 == null) {
                    obj2 = "";
                }
                if (obj2.length() == 0 || AbstractC2396Xa2.u(obj2, "Message", false)) {
                    return Boolean.TRUE;
                }
                return null;
            case 4:
                String concat5 = "com.instagram.android:id/".concat("action_bar_search_edit_text");
                this.P.getClass();
                return W52.e(this.Q, concat5);
            default:
                String concat6 = "com.instagram.android:id/".concat("search_tab");
                this.P.getClass();
                return W52.e(this.Q, concat6);
        }
    }
}
