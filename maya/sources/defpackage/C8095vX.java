package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;

/* renamed from: vX, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8095vX extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ MayaAccessibilityService P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8095vX(MayaAccessibilityService mayaAccessibilityService, String str, int i) {
        super(0);
        this.O = i;
        this.P = mayaAccessibilityService;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                ArrayList z = this.P.z(this.Q);
                if (z.isEmpty()) {
                    return null;
                }
                return z;
            case 1:
                if (TX2.b(this.P.k(), this.Q)) {
                    return Boolean.TRUE;
                }
                return null;
            default:
                String str = this.Q;
                MayaAccessibilityService mayaAccessibilityService = this.P;
                return (AccessibilityNodeInfo) SK.M(mayaAccessibilityService.i(new C9095zX(mayaAccessibilityService, str)));
        }
    }
}
