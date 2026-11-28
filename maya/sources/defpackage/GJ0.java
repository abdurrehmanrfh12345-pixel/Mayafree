package defpackage;

import android.view.accessibility.AccessibilityManager;

/* loaded from: classes.dex */
public final class GJ0 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public final C3419cq1 a = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.a.setValue(Boolean.valueOf(z));
    }
}
