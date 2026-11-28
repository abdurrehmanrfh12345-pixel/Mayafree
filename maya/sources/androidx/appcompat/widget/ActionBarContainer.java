package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.getmaya.android.R;
import defpackage.AbstractC3941ev2;
import defpackage.AbstractC8521xE1;
import defpackage.C5472l2;
import defpackage.GQ1;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {
    public boolean N;
    public View O;
    public View P;
    public Drawable Q;
    public Drawable R;
    public Drawable S;
    public final boolean T;
    public boolean U;
    public final int V;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C5472l2 c5472l2 = new C5472l2(this);
        Field field = AbstractC3941ev2.a;
        setBackground(c5472l2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC8521xE1.a);
        boolean z = false;
        this.Q = obtainStyledAttributes.getDrawable(0);
        this.R = obtainStyledAttributes.getDrawable(2);
        this.V = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.T = true;
            this.S = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.T ? !(this.Q != null || this.R != null) : this.S == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.Q;
        if (drawable != null && drawable.isStateful()) {
            this.Q.setState(getDrawableState());
        }
        Drawable drawable2 = this.R;
        if (drawable2 != null && drawable2.isStateful()) {
            this.R.setState(getDrawableState());
        }
        Drawable drawable3 = this.S;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.S.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.Q;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.R;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.S;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.O = findViewById(R.id.action_bar);
        this.P = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.N || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (this.T) {
            Drawable drawable = this.S;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.Q == null) {
                z2 = false;
            } else if (this.O.getVisibility() == 0) {
                this.Q.setBounds(this.O.getLeft(), this.O.getTop(), this.O.getRight(), this.O.getBottom());
            } else {
                View view = this.P;
                if (view == null || view.getVisibility() != 0) {
                    this.Q.setBounds(0, 0, 0, 0);
                } else {
                    this.Q.setBounds(this.P.getLeft(), this.P.getTop(), this.P.getRight(), this.P.getBottom());
                }
            }
            this.U = false;
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.O == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.V) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.O == null) {
            return;
        }
        View.MeasureSpec.getMode(i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.Q;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.Q);
        }
        this.Q = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.O;
            if (view != null) {
                this.Q.setBounds(view.getLeft(), this.O.getTop(), this.O.getRight(), this.O.getBottom());
            }
        }
        boolean z = false;
        if (!this.T ? !(this.Q != null || this.R != null) : this.S == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.S;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.S);
        }
        this.S = drawable;
        boolean z = this.T;
        boolean z2 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z && (drawable2 = this.S) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z ? !(this.Q != null || this.R != null) : this.S == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.R;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.R);
        }
        this.R = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.U && this.R != null) {
                throw null;
            }
        }
        boolean z = false;
        if (!this.T ? !(this.Q != null || this.R != null) : this.S == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(GQ1 gq1) {
    }

    public void setTransitioning(boolean z) {
        this.N = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.Q;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.R;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.S;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.Q;
        boolean z = this.T;
        return (drawable == drawable2 && !z) || (drawable == this.R && this.U) || ((drawable == this.S && z) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }
}
