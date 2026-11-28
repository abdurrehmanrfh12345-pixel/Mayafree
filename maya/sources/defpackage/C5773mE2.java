package defpackage;

import android.view.View;
import android.view.Window;

/* renamed from: mE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5773mE2 extends VT2 {
    public final Window b;
    public final C2258Vs0 c;

    public C5773mE2(Window window, C2258Vs0 c2258Vs0) {
        this.b = window;
        this.c = c2258Vs0;
    }

    @Override // defpackage.VT2
    public final void a() {
        for (int i = 1; i <= 256; i <<= 1) {
            if ((7 & i) != 0) {
                if (i == 1) {
                    f(4);
                } else if (i == 2) {
                    f(2);
                } else if (i == 8) {
                    ((C0123Be0) this.c.O).g();
                }
            }
        }
    }

    @Override // defpackage.VT2
    public final void c(boolean z) {
        if (!z) {
            g(16);
            return;
        }
        Window window = this.b;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        f(16);
    }

    @Override // defpackage.VT2
    public final void d(boolean z) {
        if (!z) {
            g(8192);
            return;
        }
        Window window = this.b;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        f(8192);
    }

    @Override // defpackage.VT2
    public final void e() {
        g(2048);
        f(4096);
    }

    public final void f(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void g(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
