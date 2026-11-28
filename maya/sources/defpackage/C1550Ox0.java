package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: Ox0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1550Ox0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3700dy0 P;
    public final /* synthetic */ MayaAccessibilityService Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1550Ox0(C3700dy0 c3700dy0, MayaAccessibilityService mayaAccessibilityService, int i) {
        super(0);
        this.O = i;
        this.P = c3700dy0;
        this.Q = mayaAccessibilityService;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return C3700dy0.a(this.P, this.Q);
            case 1:
                C3776eG1 r = this.P.r(this.Q);
                if (AbstractC1031Jx0.j(r) == 4) {
                    return r;
                }
                return null;
            case 2:
                C3776eG1 r2 = this.P.r(this.Q);
                if (AbstractC1031Jx0.j(r2) != 3) {
                    return r2;
                }
                return null;
            case 3:
                this.P.getClass();
                return (AccessibilityNodeInfo) SK.M(C3700dy0.B(this.Q, "layout_comment_thread_edittext_multiline"));
            case 4:
                this.P.getClass();
                return (AccessibilityNodeInfo) SK.M(C3700dy0.B(this.Q, "layout_comment_thread_post_button_icon"));
            default:
                this.P.getClass();
                return (AccessibilityNodeInfo) SK.M(C3700dy0.B(this.Q, "clips_tab"));
        }
    }
}
