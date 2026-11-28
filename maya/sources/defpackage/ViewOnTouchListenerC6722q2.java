package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* renamed from: q2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC6722q2 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float N;
    public final int O;
    public final int P;
    public final View Q;
    public RunnableC7874ue0 R;
    public RunnableC7874ue0 S;
    public boolean T;
    public int U;
    public final int[] V;
    public final /* synthetic */ int W;
    public final /* synthetic */ View X;

    public ViewOnTouchListenerC6722q2(View view) {
        this.V = new int[2];
        this.Q = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.N = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.O = tapTimeout;
        this.P = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        RunnableC7874ue0 runnableC7874ue0 = this.S;
        View view = this.Q;
        if (runnableC7874ue0 != null) {
            view.removeCallbacks(runnableC7874ue0);
        }
        RunnableC7874ue0 runnableC7874ue02 = this.R;
        if (runnableC7874ue02 != null) {
            view.removeCallbacks(runnableC7874ue02);
        }
    }

    public final X81 b() {
        C7221s2 c7221s2;
        switch (this.W) {
            case 0:
                AbstractC6971r2 abstractC6971r2 = ((ActionMenuItemView) this.X).c0;
                if (abstractC6971r2 == null || (c7221s2 = ((C7471t2) abstractC6971r2).a.f0) == null) {
                    return null;
                }
                return c7221s2.a();
            default:
                C7221s2 c7221s22 = ((C7721u2) this.X).Q.e0;
                if (c7221s22 == null) {
                    return null;
                }
                return c7221s22.a();
        }
    }

    public final boolean c() {
        X81 b;
        switch (this.W) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.X;
                O81 o81 = actionMenuItemView.a0;
                return o81 != null && o81.a(actionMenuItemView.U) && (b = b()) != null && b.k();
            default:
                ((C7721u2) this.X).Q.k();
                return true;
        }
    }

    public boolean d() {
        switch (this.W) {
            case 1:
                C7971v2 c7971v2 = ((C7721u2) this.X).Q;
                if (c7971v2.g0 != null) {
                    return false;
                }
                c7971v2.f();
                return true;
            default:
                return e();
        }
    }

    public final boolean e() {
        X81 b = b();
        if (b == null || !b.k()) {
            return true;
        }
        b.dismiss();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        if (r14 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007d, code lost:
    
        if (r4 != 3) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0102  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        AbstractC8968z10 abstractC8968z10;
        boolean z2 = this.T;
        View view2 = this.Q;
        if (z2) {
            X81 b = b();
            if (b != null && b.k() && (abstractC8968z10 = (AbstractC8968z10) b.f()) != null && abstractC8968z10.isShown()) {
                MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.V;
                view2.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                abstractC8968z10.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean b2 = abstractC8968z10.b(obtainNoHistory, this.U);
                obtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z3 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (b2) {
                }
            }
            if (d()) {
                z = false;
            }
            z = true;
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 != 0) {
                    if (actionMasked2 != 1) {
                        if (actionMasked2 == 2) {
                            int findPointerIndex = motionEvent.findPointerIndex(this.U);
                            if (findPointerIndex >= 0) {
                                float x = motionEvent.getX(findPointerIndex);
                                float y = motionEvent.getY(findPointerIndex);
                                float f = this.N;
                                float f2 = -f;
                                if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                                    a();
                                    view2.getParent().requestDisallowInterceptTouchEvent(true);
                                    if (c()) {
                                        z = true;
                                        if (z) {
                                            long uptimeMillis = SystemClock.uptimeMillis();
                                            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                                            view2.onTouchEvent(obtain);
                                            obtain.recycle();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    a();
                } else {
                    this.U = motionEvent.getPointerId(0);
                    if (this.R == null) {
                        this.R = new RunnableC7874ue0(this, 0);
                    }
                    view2.postDelayed(this.R, this.O);
                    if (this.S == null) {
                        this.S = new RunnableC7874ue0(this, 1);
                    }
                    view2.postDelayed(this.S, this.P);
                }
            }
            z = false;
            if (z) {
            }
        }
        this.T = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.T = false;
        this.U = -1;
        RunnableC7874ue0 runnableC7874ue0 = this.R;
        if (runnableC7874ue0 != null) {
            this.Q.removeCallbacks(runnableC7874ue0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC6722q2(ActionMenuItemView actionMenuItemView) {
        this((View) actionMenuItemView);
        this.W = 0;
        this.X = actionMenuItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC6722q2(C7721u2 c7721u2, View view) {
        this(view);
        this.W = 1;
        this.X = c7721u2;
    }
}
