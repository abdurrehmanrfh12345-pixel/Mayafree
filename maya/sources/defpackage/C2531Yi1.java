package defpackage;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* renamed from: Yi1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2531Yi1 {
    public static final C2531Yi1 a = new Object();

    public final OnBackInvokedCallback a(InterfaceC0439Ef0 interfaceC0439Ef0) {
        return new C2613Zd(interfaceC0439Ef0, 2);
    }

    public final void b(Object obj, int i, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
