package defpackage;

import android.os.Looper;

/* renamed from: Vh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2213Vh extends AbstractC6793qJ2 {
    public static volatile C2213Vh c;
    public static final ExecutorC2109Uh d = new ExecutorC2109Uh(0);
    public final C3588dW b = new C3588dW();

    public static C2213Vh m() {
        if (c != null) {
            return c;
        }
        synchronized (C2213Vh.class) {
            try {
                if (c == null) {
                    c = new C2213Vh();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    public final void n(Runnable runnable) {
        C3588dW c3588dW = this.b;
        if (c3588dW.d == null) {
            synchronized (c3588dW.b) {
                try {
                    if (c3588dW.d == null) {
                        c3588dW.d = C3588dW.m(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        c3588dW.d.post(runnable);
    }
}
