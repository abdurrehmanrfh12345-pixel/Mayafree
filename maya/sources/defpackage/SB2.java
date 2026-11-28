package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* loaded from: classes.dex */
public final class SB2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ MayaAccessibilityService O;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ C1937Sq R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SB2(MayaAccessibilityService mayaAccessibilityService, int i, int i2, C1937Sq c1937Sq, int i3) {
        super(1);
        this.O = mayaAccessibilityService;
        this.P = i;
        this.Q = i2;
        this.R = c1937Sq;
        this.S = i3;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        this.O.getClass();
        C1937Sq e = MayaAccessibilityService.e((AccessibilityNodeInfo) obj);
        boolean z = false;
        if (e != null) {
            if (e.d > this.P) {
                if (e.b < this.Q) {
                    double d = (e.a + e.c) / 2;
                    this.R.getClass();
                    if (d > (this.S * 0.3d) + 0) {
                        z = true;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
