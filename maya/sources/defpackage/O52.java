package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* loaded from: classes.dex */
public final class O52 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ W52 P;
    public final /* synthetic */ MayaAccessibilityService Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O52(W52 w52, MayaAccessibilityService mayaAccessibilityService, String str, int i) {
        super(0);
        this.O = i;
        this.P = w52;
        this.Q = mayaAccessibilityService;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        CharSequence text;
        String obj;
        String obj2;
        switch (this.O) {
            case 0:
                this.P.getClass();
                return W52.e(this.Q, this.R);
            default:
                String concat = "com.instagram.android:id/".concat("action_bar_title");
                this.P.getClass();
                AccessibilityNodeInfo e = W52.e(this.Q, concat);
                if (e == null || (text = e.getText()) == null || (obj = text.toString()) == null || (obj2 = AbstractC1564Pa2.s0(obj).toString()) == null || !obj2.equalsIgnoreCase(this.R)) {
                    return null;
                }
                return obj2;
        }
    }
}
