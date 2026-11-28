package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* renamed from: ue0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC7874ue0 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ ViewOnTouchListenerC6722q2 O;

    public /* synthetic */ RunnableC7874ue0(ViewOnTouchListenerC6722q2 viewOnTouchListenerC6722q2, int i) {
        this.N = i;
        this.O = viewOnTouchListenerC6722q2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                ViewParent parent = this.O.Q.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                ViewOnTouchListenerC6722q2 viewOnTouchListenerC6722q2 = this.O;
                viewOnTouchListenerC6722q2.a();
                View view = viewOnTouchListenerC6722q2.Q;
                if (view.isEnabled() && !view.isLongClickable() && viewOnTouchListenerC6722q2.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    viewOnTouchListenerC6722q2.T = true;
                    return;
                }
                return;
        }
    }
}
