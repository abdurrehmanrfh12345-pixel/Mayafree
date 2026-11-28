package defpackage;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: n2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC5972n2 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ ActionBarOverlayLayout O;

    public /* synthetic */ RunnableC5972n2(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.N = i;
        this.O = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.O;
                actionBarOverlayLayout.d();
                actionBarOverlayLayout.j0 = actionBarOverlayLayout.P.animate().translationY(0.0f).setListener(actionBarOverlayLayout.k0);
                return;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.O;
                actionBarOverlayLayout2.d();
                actionBarOverlayLayout2.j0 = actionBarOverlayLayout2.P.animate().translationY(-actionBarOverlayLayout2.P.getHeight()).setListener(actionBarOverlayLayout2.k0);
                return;
        }
    }
}
