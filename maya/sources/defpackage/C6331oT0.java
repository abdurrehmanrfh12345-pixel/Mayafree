package defpackage;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;

/* renamed from: oT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6331oT0 extends AccessibilityService.GestureResultCallback {
    public final /* synthetic */ InterfaceC0543Ff0 a;

    public C6331oT0(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = interfaceC0543Ff0;
    }

    @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
    public final void onCancelled(GestureDescription gestureDescription) {
        this.a.l(Boolean.FALSE);
    }

    @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
    public final void onCompleted(GestureDescription gestureDescription) {
        this.a.l(Boolean.TRUE);
    }
}
