package defpackage;

import android.hardware.display.DisplayManager;
import android.view.Display;

/* renamed from: jC1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5013jC1 implements DisplayManager.DisplayListener {
    public final /* synthetic */ C6264oC1 a;

    public C5013jC1(C6264oC1 c6264oC1) {
        this.a = c6264oC1;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        C6264oC1 c6264oC1 = this.a;
        Display display = c6264oC1.getDisplay();
        if (display == null || display.getDisplayId() != i) {
            return;
        }
        c6264oC1.a();
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
