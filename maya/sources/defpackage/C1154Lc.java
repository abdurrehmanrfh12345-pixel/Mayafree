package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;

/* renamed from: Lc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1154Lc extends ViewGroup {
    public final HashMap N;
    public final HashMap O;

    public C1154Lc(Context context) {
        super(context);
        setClipChildren(false);
        this.N = new HashMap();
        this.O = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<AbstractC0530Fc, UD0> getHolderToLayoutNode() {
        return this.N;
    }

    public final HashMap<UD0, AbstractC0530Fc> getLayoutNodeToHolder() {
        return this.O;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (AbstractC0530Fc abstractC0530Fc : this.N.keySet()) {
            abstractC0530Fc.layout(abstractC0530Fc.getLeft(), abstractC0530Fc.getTop(), abstractC0530Fc.getRight(), abstractC0530Fc.getBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (!(View.MeasureSpec.getMode(i) == 1073741824)) {
            EX2.d("widthMeasureSpec should be EXACTLY");
            throw null;
        }
        if (!(View.MeasureSpec.getMode(i2) == 1073741824)) {
            EX2.d("heightMeasureSpec should be EXACTLY");
            throw null;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        for (AbstractC0530Fc abstractC0530Fc : this.N.keySet()) {
            int i4 = abstractC0530Fc.h0;
            if (i4 != Integer.MIN_VALUE && (i3 = abstractC0530Fc.i0) != Integer.MIN_VALUE) {
                abstractC0530Fc.measure(i4, i3);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            UD0 ud0 = (UD0) this.N.get(childAt);
            if (childAt.isLayoutRequested() && ud0 != null) {
                UD0.U(ud0, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
