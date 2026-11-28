package defpackage;

import android.view.autofill.AutofillManager;

/* renamed from: em, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3902em extends AutofillManager.AutofillCallback {
    public static final C3902em a = new AutofillManager.AutofillCallback();

    public final void a(E9 e9) {
        e9.c.registerCallback(this);
    }

    public final void b(E9 e9) {
        e9.c.unregisterCallback(this);
    }
}
