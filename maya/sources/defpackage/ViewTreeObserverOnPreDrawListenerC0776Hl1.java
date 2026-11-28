package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: Hl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0776Hl1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public final View N;
    public ViewTreeObserver O;
    public final Runnable P;

    public ViewTreeObserverOnPreDrawListenerC0776Hl1(View view, Runnable runnable) {
        this.N = view;
        this.O = view.getViewTreeObserver();
        this.P = runnable;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.O.isAlive();
        View view = this.N;
        if (isAlive) {
            this.O.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.P.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.O = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.O.isAlive();
        View view2 = this.N;
        if (isAlive) {
            this.O.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
