package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.getmaya.android.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* renamed from: z10, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8968z10 extends ListView {
    public final Rect N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public C8468x10 T;
    public boolean U;
    public final boolean V;
    public boolean W;
    public ViewOnTouchListenerC8290wJ0 a0;
    public RunnableC3353ca b0;

    public AbstractC8968z10(Context context, boolean z) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.N = new Rect();
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.V = z;
        setCacheColorHint(0);
    }

    public final int a(int i, int i2) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i3 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i4 = 0;
        View view = null;
        for (int i5 = 0; i5 < count; i5++) {
            int itemViewType = adapter.getItemViewType(i5);
            if (itemViewType != i4) {
                view = null;
                i4 = itemViewType;
            }
            view = adapter.getView(i5, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i6 = layoutParams.height;
            view.measure(i, i6 > 0 ? View.MeasureSpec.makeMeasureSpec(i6, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i5 > 0) {
                i3 += dividerHeight;
            }
            i3 += view.getMeasuredHeight();
            if (i3 >= i2) {
                return i2;
            }
        }
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0147 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(MotionEvent motionEvent, int i) {
        boolean z;
        boolean z2;
        View childAt;
        View childAt2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z3 = false;
        if (actionMasked == 1) {
            z = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z = true;
                    if (z || z3) {
                        this.W = false;
                        setPressed(false);
                        drawableStateChanged();
                        childAt2 = getChildAt(this.S - getFirstVisiblePosition());
                        if (childAt2 != null) {
                            childAt2.setPressed(false);
                        }
                    }
                    if (z) {
                        ViewOnTouchListenerC8290wJ0 viewOnTouchListenerC8290wJ0 = this.a0;
                        if (viewOnTouchListenerC8290wJ0 != null) {
                            if (viewOnTouchListenerC8290wJ0.c0) {
                                viewOnTouchListenerC8290wJ0.d();
                            }
                            viewOnTouchListenerC8290wJ0.c0 = false;
                        }
                    } else {
                        if (this.a0 == null) {
                            this.a0 = new ViewOnTouchListenerC8290wJ0(this);
                        }
                        ViewOnTouchListenerC8290wJ0 viewOnTouchListenerC8290wJ02 = this.a0;
                        boolean z4 = viewOnTouchListenerC8290wJ02.c0;
                        viewOnTouchListenerC8290wJ02.c0 = true;
                        viewOnTouchListenerC8290wJ02.onTouch(this, motionEvent);
                    }
                    return z;
                }
                z = false;
                if (z) {
                }
                this.W = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.S - getFirstVisiblePosition());
                if (childAt2 != null) {
                }
                if (z) {
                }
                return z;
            }
            z = true;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i);
        if (findPointerIndex >= 0) {
            int x = (int) motionEvent.getX(findPointerIndex);
            int y = (int) motionEvent.getY(findPointerIndex);
            int pointToPosition = pointToPosition(x, y);
            if (pointToPosition == -1) {
                z3 = true;
            } else {
                View childAt3 = getChildAt(pointToPosition - getFirstVisiblePosition());
                float f = x;
                float f2 = y;
                this.W = true;
                AbstractC7718u10.a(this, f, f2);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i2 = this.S;
                if (i2 != -1 && (childAt = getChildAt(i2 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.S = pointToPosition;
                AbstractC7718u10.a(childAt3, f - childAt3.getLeft(), f2 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z5 = (selector == null || pointToPosition == -1) ? false : true;
                if (z5) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.N;
                rect.set(left, top, right, bottom);
                rect.left -= this.O;
                rect.top -= this.P;
                rect.right += this.Q;
                rect.bottom += this.R;
                if (AbstractC5934mt.a()) {
                    z2 = AbstractC8218w10.a(this);
                } else {
                    Field field = AbstractC8718y10.a;
                    if (field != null) {
                        try {
                            z2 = field.getBoolean(this);
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                        }
                    }
                    z2 = false;
                }
                if (childAt3.isEnabled() != z2) {
                    boolean z6 = !z2;
                    if (AbstractC5934mt.a()) {
                        AbstractC8218w10.b(this, z6);
                    } else {
                        Field field2 = AbstractC8718y10.a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z6));
                            } catch (IllegalAccessException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    if (pointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z5) {
                    float exactCenterX = rect.exactCenterX();
                    float exactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    AbstractC3965f10.e(selector, exactCenterX, exactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && pointToPosition != -1) {
                    AbstractC3965f10.e(selector2, f, f2);
                }
                C8468x10 c8468x10 = this.T;
                if (c8468x10 != null) {
                    c8468x10.O = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, pointToPosition, getItemIdAtPosition(pointToPosition));
                }
                z = true;
                z3 = false;
            }
            if (z) {
            }
            this.W = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.S - getFirstVisiblePosition());
            if (childAt2 != null) {
            }
            if (z) {
            }
            return z;
        }
        z = false;
        if (z) {
        }
        this.W = false;
        setPressed(false);
        drawableStateChanged();
        childAt2 = getChildAt(this.S - getFirstVisiblePosition());
        if (childAt2 != null) {
        }
        if (z) {
        }
        return z;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.N;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.b0 != null) {
            return;
        }
        super.drawableStateChanged();
        C8468x10 c8468x10 = this.T;
        if (c8468x10 != null) {
            c8468x10.O = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.W && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.V || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.V || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.V || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.V && this.U) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.b0 = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.b0 == null) {
            RunnableC3353ca runnableC3353ca = new RunnableC3353ca(this, 3);
            this.b0 = runnableC3353ca;
            post(runnableC3353ca);
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (pointToPosition != -1 && pointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i < 30 || !AbstractC7968v10.d) {
                        setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                    } else {
                        try {
                            AbstractC7968v10.a.invoke(this, Integer.valueOf(pointToPosition), childAt, Boolean.FALSE, -1, -1);
                            AbstractC7968v10.b.invoke(this, Integer.valueOf(pointToPosition));
                            AbstractC7968v10.c.invoke(this, Integer.valueOf(pointToPosition));
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                        } catch (InvocationTargetException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.W && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.S = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC3353ca runnableC3353ca = this.b0;
        if (runnableC3353ca != null) {
            AbstractC8968z10 abstractC8968z10 = (AbstractC8968z10) runnableC3353ca.O;
            abstractC8968z10.b0 = null;
            abstractC8968z10.removeCallbacks(runnableC3353ca);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.U = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [x10, android.graphics.drawable.Drawable$Callback, android.graphics.drawable.Drawable] */
    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C8468x10 c8468x10 = null;
        if (drawable != 0) {
            ?? drawable2 = new Drawable();
            Drawable drawable3 = drawable2.N;
            if (drawable3 != null) {
                drawable3.setCallback(null);
            }
            drawable2.N = drawable;
            drawable.setCallback(drawable2);
            drawable2.O = true;
            c8468x10 = drawable2;
        }
        this.T = c8468x10;
        super.setSelector(c8468x10);
        Rect rect = new Rect();
        if (drawable != 0) {
            drawable.getPadding(rect);
        }
        this.O = rect.left;
        this.P = rect.top;
        this.Q = rect.right;
        this.R = rect.bottom;
    }
}
