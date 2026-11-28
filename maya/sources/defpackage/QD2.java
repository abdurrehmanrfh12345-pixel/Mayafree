package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* loaded from: classes.dex */
public final class QD2 extends AnimatorListenerAdapter {
    public final /* synthetic */ WD2 a;
    public final /* synthetic */ View b;

    public QD2(WD2 wd2, View view) {
        this.a = wd2;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        WD2 wd2 = this.a;
        wd2.a.c(1.0f);
        SD2.d(wd2, this.b);
    }
}
