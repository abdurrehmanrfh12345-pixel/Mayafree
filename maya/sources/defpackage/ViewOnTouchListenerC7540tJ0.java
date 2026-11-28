package defpackage;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: tJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC7540tJ0 implements View.OnTouchListener {
    public final /* synthetic */ AbstractC7790uJ0 N;

    public ViewOnTouchListenerC7540tJ0(AbstractC7790uJ0 abstractC7790uJ0) {
        this.N = abstractC7790uJ0;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C4376gf c4376gf;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        AbstractC7790uJ0 abstractC7790uJ0 = this.N;
        if (action == 0 && (c4376gf = abstractC7790uJ0.i0) != null && c4376gf.isShowing() && x >= 0 && x < abstractC7790uJ0.i0.getWidth() && y >= 0 && y < abstractC7790uJ0.i0.getHeight()) {
            abstractC7790uJ0.e0.postDelayed(abstractC7790uJ0.a0, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        abstractC7790uJ0.e0.removeCallbacks(abstractC7790uJ0.a0);
        return false;
    }
}
