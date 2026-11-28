package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: x60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC8488x60 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {
    public boolean N;
    public final /* synthetic */ View O;
    public final /* synthetic */ InterfaceC0439Ef0 P;

    public ViewOnAttachStateChangeListenerC8488x60(View view, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.O = view;
        this.P = interfaceC0439Ef0;
        view.addOnAttachStateChangeListener(this);
        if (this.N || !view.isAttachedToWindow()) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        this.N = true;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.P.a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        if (this.N) {
            return;
        }
        View view2 = this.O;
        if (view2.isAttachedToWindow()) {
            view2.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.N = true;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        if (this.N) {
            this.O.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.N = false;
        }
    }
}
