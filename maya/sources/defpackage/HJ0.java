package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import java.util.List;

/* loaded from: classes.dex */
public final class HJ0 implements AccessibilityManager.AccessibilityStateChangeListener, J92 {
    public final C3419cq1 N = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
    public final GJ0 O;
    public final FJ0 P;

    public HJ0(boolean z, boolean z2) {
        FJ0 fj0 = null;
        this.O = z ? new GJ0() : null;
        if (z2 && Build.VERSION.SDK_INT >= 33) {
            fj0 = new FJ0(this);
        }
        this.P = fj0;
    }

    public static boolean c(AccessibilityManager accessibilityManager) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16);
        int size = enabledAccessibilityServiceList.size();
        for (int i = 0; i < size; i++) {
            String settingsActivityName = enabledAccessibilityServiceList.get(i).getSettingsActivityName();
            if (settingsActivityName != null && AbstractC1564Pa2.x(settingsActivityName, "SwitchAccess", false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        if ((r0 != null ? ((java.lang.Boolean) r0.a.getValue()).booleanValue() : false) != false) goto L14;
     */
    @Override // defpackage.J92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getValue() {
        boolean z = false;
        if (((Boolean) this.N.getValue()).booleanValue()) {
            GJ0 gj0 = this.O;
            if (!(gj0 != null ? ((Boolean) gj0.a.getValue()).booleanValue() : false)) {
                FJ0 fj0 = this.P;
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.N.setValue(Boolean.valueOf(z));
    }
}
