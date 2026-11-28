package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.concurrent.Executor;

/* renamed from: bM, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC3047bM implements ViewTreeObserver.OnDrawListener, Runnable, Executor {
    public final long N = SystemClock.uptimeMillis() + ModuleDescriptor.MODULE_VERSION;
    public Runnable O;
    public boolean P;
    public final /* synthetic */ AbstractActivityC3798eM Q;

    public ViewTreeObserverOnDrawListenerC3047bM(AbstractActivityC3798eM abstractActivityC3798eM) {
        this.Q = abstractActivityC3798eM;
    }

    public final void a(View view) {
        if (this.P) {
            return;
        }
        this.P = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.O = runnable;
        View decorView = this.Q.getWindow().getDecorView();
        if (!this.P) {
            decorView.postOnAnimation(new Q9(this, 13));
        } else if (TX2.b(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.O;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.N) {
                this.P = false;
                this.Q.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.O = null;
        C0335Df0 c0335Df0 = (C0335Df0) this.Q.T.getValue();
        synchronized (c0335Df0.a) {
            z = c0335Df0.b;
        }
        if (z) {
            this.P = false;
            this.Q.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.Q.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
