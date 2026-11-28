package defpackage;

import android.view.View;

/* renamed from: tE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC7522tE2 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View N;
    public final /* synthetic */ C7025rF1 O;

    public ViewOnAttachStateChangeListenerC7522tE2(View view, C7025rF1 c7025rF1) {
        this.N = view;
        this.O = c7025rF1;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.N.removeOnAttachStateChangeListener(this);
        this.O.t();
    }
}
