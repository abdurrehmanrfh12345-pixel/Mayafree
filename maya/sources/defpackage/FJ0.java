package defpackage;

import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityManager$AccessibilityServicesStateChangeListener;

/* loaded from: classes.dex */
public final class FJ0 implements AccessibilityManager$AccessibilityServicesStateChangeListener {
    public final C3419cq1 a = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
    public final /* synthetic */ HJ0 b;

    public FJ0(HJ0 hj0) {
        this.b = hj0;
    }

    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        this.b.getClass();
        this.a.setValue(Boolean.valueOf(HJ0.c(accessibilityManager)));
    }
}
