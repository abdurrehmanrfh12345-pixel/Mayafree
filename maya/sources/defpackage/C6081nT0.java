package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: nT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6081nT0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ MayaAccessibilityService O;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ long R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6081nT0(MayaAccessibilityService mayaAccessibilityService, int i, int i2, long j) {
        super(1);
        this.O = mayaAccessibilityService;
        this.P = i;
        this.Q = i2;
        this.R = j;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean z;
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        MayaAccessibilityService mayaAccessibilityService = this.O;
        mayaAccessibilityService.getClass();
        C1937Sq e = MayaAccessibilityService.e(accessibilityNodeInfo);
        if (e != null && e.b(this.P, this.Q)) {
            if (e.c() < this.R / 2 && mayaAccessibilityService.y(accessibilityNodeInfo)) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
