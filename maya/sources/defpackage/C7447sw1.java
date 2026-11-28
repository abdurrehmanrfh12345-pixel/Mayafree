package defpackage;

import android.view.View;

/* renamed from: sw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7447sw1 implements InterfaceC0259Cm0 {
    public final View a;

    public C7447sw1(View view) {
        this.a = view;
    }

    public final void a(int i) {
        boolean z = i == 0;
        View view = this.a;
        if (z) {
            view.performHapticFeedback(0);
        } else if (i == 9) {
            view.performHapticFeedback(9);
        }
    }
}
