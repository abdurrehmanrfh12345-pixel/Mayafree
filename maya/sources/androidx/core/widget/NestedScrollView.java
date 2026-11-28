package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.google.crypto.tink.shaded.protobuf.Reader;
import defpackage.AbstractC0817Hv2;
import defpackage.AbstractC1328Mt2;
import defpackage.AbstractC1432Nt2;
import defpackage.AbstractC2103Uf1;
import defpackage.AbstractC2372Wu2;
import defpackage.AbstractC3941ev2;
import defpackage.AbstractC5945mv2;
import defpackage.AbstractC7722u20;
import defpackage.C0123Be0;
import defpackage.C1536Ot2;
import defpackage.C1999Tf1;
import defpackage.C2311Wf1;
import defpackage.C5099jY;
import defpackage.C7567tQ;
import defpackage.C9159zn;
import defpackage.InterfaceC2207Vf1;
import defpackage.InterfaceC2415Xf1;
import defpackage.InterfaceC2519Yf1;
import defpackage.KN2;
import defpackage.L0;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC2519Yf1 {
    public static final float r0 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final C1999Tf1 s0 = new L0();
    public static final int[] t0 = {R.attr.fillViewport};
    public final float N;
    public long O;
    public final Rect P;
    public final OverScroller Q;
    public final EdgeEffect R;
    public final EdgeEffect S;
    public int T;
    public boolean U;
    public boolean V;
    public View W;
    public boolean a0;
    public VelocityTracker b0;
    public boolean c0;
    public boolean d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public int h0;
    public final int[] i0;
    public final int[] j0;
    public int k0;
    public int l0;
    public C2311Wf1 m0;
    public final C9159zn n0;
    public final C7567tQ o0;
    public float p0;
    public final C5099jY q0;

    /* JADX WARN: Type inference failed for: r7v2, types: [zn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, tQ] */
    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.getmaya.android.R.attr.nestedScrollViewStyle);
        this.P = new Rect();
        this.U = true;
        this.V = false;
        this.W = null;
        this.a0 = false;
        this.d0 = true;
        this.h0 = -1;
        this.i0 = new int[2];
        this.j0 = new int[2];
        this.q0 = new C5099jY(getContext(), new C0123Be0(this, 17));
        int i = Build.VERSION.SDK_INT;
        this.R = i >= 31 ? AbstractC7722u20.a(context, attributeSet) : new EdgeEffect(context);
        this.S = i >= 31 ? AbstractC7722u20.a(context, attributeSet) : new EdgeEffect(context);
        this.N = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.Q = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.e0 = viewConfiguration.getScaledTouchSlop();
        this.f0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.g0 = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t0, com.getmaya.android.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.n0 = new Object();
        ?? obj = new Object();
        obj.d = this;
        this.o0 = obj;
        setNestedScrollingEnabled(true);
        AbstractC3941ev2.d(this, s0);
    }

    public static boolean k(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && k((View) parent, view2);
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final void a(View view, View view2, int i, int i2) {
        C9159zn c9159zn = this.n0;
        if (i2 == 1) {
            c9159zn.b = i;
        } else {
            c9159zn.a = i;
        }
        u(2, i2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final void b(View view, int i) {
        C9159zn c9159zn = this.n0;
        if (i == 1) {
            c9159zn.b = 0;
        } else {
            c9159zn.a = 0;
        }
        w(i);
    }

    public final boolean c(int i) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !l(findNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            r(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.P;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            r(d(rect), 0, 1, true);
            findNextFocus.requestFocus(i);
        }
        if (findFocus != null && findFocus.isFocused() && (!l(findFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void computeScroll() {
        int round;
        int i;
        if (this.Q.isFinished()) {
            return;
        }
        this.Q.computeScrollOffset();
        int currY = this.Q.getCurrY();
        int i2 = currY - this.l0;
        int height = getHeight();
        EdgeEffect edgeEffect = this.S;
        EdgeEffect edgeEffect2 = this.R;
        if (i2 <= 0 || KN2.b(edgeEffect2) == 0.0f) {
            if (i2 < 0 && KN2.b(edgeEffect) != 0.0f) {
                float f = height;
                round = Math.round(KN2.e(edgeEffect, (i2 * 4.0f) / f, 0.5f) * (f / 4.0f));
                if (round != i2) {
                    edgeEffect.finish();
                }
            }
            this.l0 = currY;
            int[] iArr = this.j0;
            iArr[1] = 0;
            this.o0.g(0, i2, 1, iArr, null);
            i = i2 - iArr[1];
            int scrollRange = getScrollRange();
            if (i != 0) {
                int scrollY = getScrollY();
                o(i, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i3 = i - scrollY2;
                iArr[1] = 0;
                this.o0.i(0, scrollY2, 0, i3, this.i0, 1, iArr);
                i = i3 - iArr[1];
            }
            if (i != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) this.Q.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.Q.getCurrVelocity());
                    }
                }
                this.Q.abortAnimation();
                w(1);
            }
            if (this.Q.isFinished()) {
                postInvalidateOnAnimation();
                return;
            } else {
                w(1);
                return;
            }
        }
        round = Math.round(KN2.e(edgeEffect2, ((-i2) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (round != i2) {
            edgeEffect2.finish();
        }
        i2 -= round;
        this.l0 = currY;
        int[] iArr2 = this.j0;
        iArr2[1] = 0;
        this.o0.g(0, i2, 1, iArr2, null);
        i = i2 - iArr2[1];
        int scrollRange2 = getScrollRange();
        if (i != 0) {
        }
        if (i != 0) {
        }
        if (this.Q.isFinished()) {
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? bottom + (scrollY - max) : bottom;
    }

    public final int d(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i2 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i3 = rect.bottom;
        if (i3 > i2 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i2, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        }
        if (rect.top >= scrollY || i3 >= i2) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i2 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        this.P.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        z = keyEvent.isAltPressed() ? j(33) : c(33);
                    } else if (keyCode == 20) {
                        z = keyEvent.isAltPressed() ? j(130) : c(130);
                    } else if (keyCode == 62) {
                        p(keyEvent.isShiftPressed() ? 33 : 130);
                    } else if (keyCode == 92) {
                        z = j(33);
                    } else if (keyCode == 93) {
                        z = j(130);
                    } else if (keyCode == 122) {
                        p(33);
                    } else if (keyCode == 123) {
                        p(130);
                    }
                    return !z;
                }
                z = false;
                if (!z) {
                }
            }
        }
        if (isFocused() && keyEvent.getKeyCode() != 4) {
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
            if (findNextFocus != null && findNextFocus != this && findNextFocus.requestFocus(130)) {
                z = true;
                if (!z) {
                }
            }
        }
        z = false;
        if (!z) {
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.o0.e(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.o0.f(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.o0.g(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.o0.i(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.R;
        int i2 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (AbstractC2103Uf1.a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                i = getPaddingLeft();
            } else {
                i = 0;
            }
            if (AbstractC2103Uf1.a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate(i, min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.S;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int save2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int max = Math.max(getScrollRange(), scrollY) + height2;
        if (AbstractC2103Uf1.a(this)) {
            width2 -= getPaddingRight() + getPaddingLeft();
            i2 = getPaddingLeft();
        }
        if (AbstractC2103Uf1.a(this)) {
            height2 -= getPaddingBottom() + getPaddingTop();
            max -= getPaddingBottom();
        }
        canvas.translate(i2 - width2, max);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(save2);
    }

    public final void e(int i) {
        if (getChildCount() > 0) {
            this.Q.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Reader.READ_DONE, 0, 0);
            u(2, 1);
            this.l0 = getScrollY();
            postInvalidateOnAnimation();
        }
    }

    @Override // defpackage.InterfaceC2519Yf1
    public final void f(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        m(i4, i5, iArr);
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final void g(View view, int i, int i2, int i3, int i4, int i5) {
        m(i4, i5, null);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C9159zn c9159zn = this.n0;
        return c9159zn.b | c9159zn.a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.p0 == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.p0 = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.p0;
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final void h(int i, int i2, int i3, int[] iArr) {
        this.o0.g(i, i2, i3, iArr, null);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.o0.k(0) != null;
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final boolean i(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.o0.a;
    }

    public final boolean j(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.P;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return q(i, rect.top, rect.bottom);
    }

    public final boolean l(View view, int i, int i2) {
        Rect rect = this.P;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i >= getScrollY() && rect.top - i <= getScrollY() + i2;
    }

    public final void m(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.o0.h(scrollY2, i - scrollY2, i2, iArr);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.h0) {
            int i = actionIndex == 0 ? 1 : 0;
            this.T = (int) motionEvent.getY(i);
            this.h0 = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.b0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean o(int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i5 = i3 + i;
        if (i2 <= 0 && i2 >= 0) {
            z = false;
        } else {
            i2 = 0;
            z = true;
        }
        if (i5 <= i4) {
            if (i5 >= 0) {
                i4 = i5;
                z2 = false;
                if (z2 && this.o0.k(1) == null) {
                    this.Q.springBack(i2, i4, 0, 0, 0, getScrollRange());
                }
                super.scrollTo(i2, i4);
                return z || z2;
            }
            i4 = 0;
        }
        z2 = true;
        if (z2) {
            this.Q.springBack(i2, i4, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i2, i4);
        if (z) {
            return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.V = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x00d0, code lost:
    
        if (r7 >= 0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02ba  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        int i;
        int i2;
        int i3;
        int scaledMaximumFlingVelocity;
        int dimensionPixelSize;
        char c;
        boolean z;
        VelocityTracker velocityTracker;
        float f2;
        float f3;
        long j;
        float sqrt;
        int i4;
        VelocityTracker velocityTracker2;
        int i5;
        float f4;
        if (motionEvent.getAction() != 8 || this.a0) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            i = 9;
            f = motionEvent.getAxisValue(9);
            i2 = (int) motionEvent.getX();
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            f = motionEvent.getAxisValue(26);
            i2 = getWidth() / 2;
            i = 26;
        } else {
            f = 0.0f;
            i = 0;
            i2 = 0;
        }
        if (f == 0.0f) {
            return false;
        }
        r(-((int) (getVerticalScrollFactorCompat() * f)), i2, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i == 0) {
            return true;
        }
        C5099jY c5099jY = this.q0;
        c5099jY.getClass();
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i6 = c5099jY.h;
        int[] iArr = c5099jY.j;
        if (i6 == source && c5099jY.i == deviceId && c5099jY.g == i) {
            c = 0;
            z = false;
        } else {
            c5099jY.c.getClass();
            Context context = c5099jY.a;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int deviceId2 = motionEvent.getDeviceId();
            int source2 = motionEvent.getSource();
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 34) {
                i3 = AbstractC5945mv2.b(viewConfiguration, deviceId2, i, source2);
            } else {
                InputDevice device = InputDevice.getDevice(deviceId2);
                if (device != null && device.getMotionRange(i, source2) != null) {
                    Resources resources = context.getResources();
                    int identifier = (source2 == 4194304 && i == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier == -1) {
                        i3 = viewConfiguration.getScaledMinimumFlingVelocity();
                    } else if (identifier != 0) {
                        i3 = resources.getDimensionPixelSize(identifier);
                    }
                }
                i3 = Reader.READ_DONE;
            }
            iArr[0] = i3;
            int deviceId3 = motionEvent.getDeviceId();
            int source3 = motionEvent.getSource();
            if (i7 >= 34) {
                scaledMaximumFlingVelocity = AbstractC5945mv2.a(viewConfiguration, deviceId3, i, source3);
            } else {
                InputDevice device2 = InputDevice.getDevice(deviceId3);
                int i8 = Integer.MIN_VALUE;
                if ((device2 == null || device2.getMotionRange(i, source3) == null) ? false : true) {
                    Resources resources2 = context.getResources();
                    int identifier2 = (source3 == 4194304 && i == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier2 == -1) {
                        scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                    } else if (identifier2 != 0 && (dimensionPixelSize = resources2.getDimensionPixelSize(identifier2)) >= 0) {
                        i8 = dimensionPixelSize;
                    }
                }
                scaledMaximumFlingVelocity = i8;
            }
            iArr[1] = scaledMaximumFlingVelocity;
            c5099jY.h = source;
            c5099jY.i = deviceId;
            c5099jY.g = i;
            c = 0;
            z = true;
        }
        if (iArr[c] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker3 = c5099jY.e;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                c5099jY.e = null;
            }
        } else {
            if (c5099jY.e == null) {
                c5099jY.e = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker4 = c5099jY.e;
            c5099jY.d.getClass();
            Map map = AbstractC1432Nt2.a;
            velocityTracker4.addMovement(motionEvent);
            if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                Map map2 = AbstractC1432Nt2.a;
                if (!map2.containsKey(velocityTracker4)) {
                    map2.put(velocityTracker4, new C1536Ot2());
                }
                C1536Ot2 c1536Ot2 = (C1536Ot2) map2.get(velocityTracker4);
                c1536Ot2.getClass();
                long eventTime = motionEvent.getEventTime();
                int i9 = c1536Ot2.d;
                long[] jArr = c1536Ot2.b;
                if (i9 != 0 && eventTime - jArr[c1536Ot2.e] > 40) {
                    c1536Ot2.d = 0;
                    c1536Ot2.c = 0.0f;
                }
                int i10 = (c1536Ot2.e + 1) % 20;
                c1536Ot2.e = i10;
                int i11 = c1536Ot2.d;
                if (i11 != 20) {
                    c1536Ot2.d = i11 + 1;
                }
                c1536Ot2.a[i10] = motionEvent.getAxisValue(26);
                jArr[c1536Ot2.e] = eventTime;
            }
            velocityTracker4.computeCurrentVelocity(1000, Float.MAX_VALUE);
            C1536Ot2 c1536Ot22 = (C1536Ot2) AbstractC1432Nt2.a.get(velocityTracker4);
            if (c1536Ot22 != null) {
                int i12 = c1536Ot22.d;
                if (i12 >= 2) {
                    int i13 = c1536Ot22.e;
                    int i14 = ((i13 + 20) - (i12 - 1)) % 20;
                    long[] jArr2 = c1536Ot22.b;
                    long j2 = jArr2[i13];
                    while (true) {
                        j = jArr2[i14];
                        if (j2 - j <= 100) {
                            break;
                        }
                        c1536Ot22.d--;
                        i14 = (i14 + 1) % 20;
                    }
                    int i15 = c1536Ot22.d;
                    if (i15 >= 2) {
                        float[] fArr = c1536Ot22.a;
                        if (i15 == 2) {
                            int i16 = (i14 + 1) % 20;
                            long j3 = jArr2[i16];
                            if (j != j3) {
                                velocityTracker = velocityTracker4;
                                i4 = 1000;
                                sqrt = fArr[i16] / ((float) (j3 - j));
                            }
                        } else {
                            float f5 = 0.0f;
                            int i17 = 0;
                            int i18 = 0;
                            while (true) {
                                if (i17 >= c1536Ot22.d - 1) {
                                    break;
                                }
                                int i19 = i17 + i14;
                                long j4 = jArr2[i19 % 20];
                                int i20 = (i19 + 1) % 20;
                                if (jArr2[i20] == j4) {
                                    velocityTracker2 = velocityTracker4;
                                    i5 = 1;
                                } else {
                                    i18++;
                                    velocityTracker2 = velocityTracker4;
                                    float sqrt2 = (f5 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f5) * 2.0f));
                                    float f6 = fArr[i20] / ((float) (jArr2[i20] - j4));
                                    float abs = (Math.abs(f6) * (f6 - sqrt2)) + f5;
                                    i5 = 1;
                                    if (i18 == 1) {
                                        abs *= 0.5f;
                                    }
                                    f5 = abs;
                                }
                                i17 += i5;
                                velocityTracker4 = velocityTracker2;
                            }
                            velocityTracker = velocityTracker4;
                            sqrt = ((float) Math.sqrt(Math.abs(f5) * 2.0f)) * (f5 < 0.0f ? -1.0f : 1.0f);
                            i4 = 1000;
                        }
                        f4 = sqrt * i4;
                        c1536Ot22.c = f4;
                        if (f4 >= (-Math.abs(Float.MAX_VALUE))) {
                            c1536Ot22.c = -Math.abs(Float.MAX_VALUE);
                        } else if (c1536Ot22.c > Math.abs(Float.MAX_VALUE)) {
                            c1536Ot22.c = Math.abs(Float.MAX_VALUE);
                        }
                    }
                }
                velocityTracker = velocityTracker4;
                i4 = 1000;
                sqrt = 0.0f;
                f4 = sqrt * i4;
                c1536Ot22.c = f4;
                if (f4 >= (-Math.abs(Float.MAX_VALUE))) {
                }
            } else {
                velocityTracker = velocityTracker4;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                f2 = AbstractC1328Mt2.a(velocityTracker, i);
            } else {
                VelocityTracker velocityTracker5 = velocityTracker;
                if (i == 0) {
                    f2 = velocityTracker5.getXVelocity();
                } else if (i == 1) {
                    f2 = velocityTracker5.getYVelocity();
                } else {
                    C1536Ot2 c1536Ot23 = (C1536Ot2) AbstractC1432Nt2.a.get(velocityTracker5);
                    f2 = (c1536Ot23 == null || i != 26) ? 0.0f : c1536Ot23.c;
                }
            }
            C0123Be0 c0123Be0 = c5099jY.b;
            float f7 = f2 * (-((NestedScrollView) c0123Be0.O).getVerticalScrollFactorCompat());
            float signum = Math.signum(f7);
            NestedScrollView nestedScrollView = (NestedScrollView) c0123Be0.O;
            if (z || (signum != Math.signum(c5099jY.f) && signum != 0.0f)) {
                nestedScrollView.Q.abortAnimation();
            }
            if (Math.abs(f7) >= iArr[0]) {
                float max = Math.max(-r4, Math.min(f7, iArr[1]));
                if (max == 0.0f) {
                    f3 = 0.0f;
                } else {
                    nestedScrollView.Q.abortAnimation();
                    nestedScrollView.e((int) max);
                    f3 = max;
                }
                c5099jY.f = f3;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int findPointerIndex;
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.a0) {
            return true;
        }
        int i = action & 255;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    int i2 = this.h0;
                    if (i2 != -1 && (findPointerIndex = motionEvent.findPointerIndex(i2)) != -1) {
                        int y = (int) motionEvent.getY(findPointerIndex);
                        if (Math.abs(y - this.T) > this.e0 && (2 & getNestedScrollAxes()) == 0) {
                            this.a0 = true;
                            this.T = y;
                            if (this.b0 == null) {
                                this.b0 = VelocityTracker.obtain();
                            }
                            this.b0.addMovement(motionEvent);
                            this.k0 = 0;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                } else if (i != 3) {
                    if (i == 6) {
                        n(motionEvent);
                    }
                }
            }
            this.a0 = false;
            this.h0 = -1;
            VelocityTracker velocityTracker = this.b0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.b0 = null;
            }
            if (this.Q.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            w(0);
        } else {
            int y2 = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y2 >= childAt.getTop() - scrollY && y2 < childAt.getBottom() - scrollY && x >= childAt.getLeft() && x < childAt.getRight()) {
                    this.T = y2;
                    this.h0 = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.b0;
                    if (velocityTracker2 == null) {
                        this.b0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.b0.addMovement(motionEvent);
                    this.Q.computeScrollOffset();
                    if (!v(motionEvent) && this.Q.isFinished()) {
                        z = false;
                    }
                    this.a0 = z;
                    u(2, 0);
                }
            }
            if (!v(motionEvent) && this.Q.isFinished()) {
                z = false;
            }
            this.a0 = z;
            VelocityTracker velocityTracker3 = this.b0;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.b0 = null;
            }
        }
        return this.a0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        int i6 = 0;
        this.U = false;
        View view = this.W;
        if (view != null && k(view, this)) {
            View view2 = this.W;
            Rect rect = this.P;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int d = d(rect);
            if (d != 0) {
                scrollBy(0, d);
            }
        }
        this.W = null;
        if (!this.V) {
            if (this.m0 != null) {
                scrollTo(getScrollX(), this.m0.N);
                this.m0 = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i5 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i5 = 0;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i5 && scrollY >= 0) {
                i6 = paddingTop + scrollY > i5 ? i5 - paddingTop : scrollY;
            }
            if (i6 != scrollY) {
                scrollTo(getScrollX(), i6);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.V = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.c0 && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        e((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.o0.f(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        this.o0.g(i, i2, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        m(i4, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        a(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        View findNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (findNextFocus == null || (true ^ l(findNextFocus, 0, getHeight()))) {
            return false;
        }
        return findNextFocus.requestFocus(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2311Wf1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2311Wf1 c2311Wf1 = (C2311Wf1) parcelable;
        super.onRestoreInstanceState(c2311Wf1.getSuperState());
        this.m0 = c2311Wf1;
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, Wf1, android.os.Parcelable] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.N = getScrollY();
        return baseSavedState;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View findFocus = findFocus();
        if (findFocus == null || this == findFocus || !l(findFocus, 0, i4)) {
            return;
        }
        Rect rect = this.P;
        findFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(findFocus, rect);
        int d = d(rect);
        if (d != 0) {
            if (this.d0) {
                t(0, d, false);
            } else {
                scrollBy(0, d);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return i(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.b0 == null) {
            this.b0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.k0 = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float f = 0.0f;
        obtain.offsetLocation(0.0f, this.k0);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.S;
            EdgeEffect edgeEffect2 = this.R;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.b0;
                velocityTracker.computeCurrentVelocity(1000, this.g0);
                int yVelocity = (int) velocityTracker.getYVelocity(this.h0);
                if (Math.abs(yVelocity) >= this.f0) {
                    if (KN2.b(edgeEffect2) != 0.0f) {
                        if (s(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            e(-yVelocity);
                        }
                    } else if (KN2.b(edgeEffect) != 0.0f) {
                        int i = -yVelocity;
                        if (s(edgeEffect, i)) {
                            edgeEffect.onAbsorb(i);
                        } else {
                            e(i);
                        }
                    } else {
                        int i2 = -yVelocity;
                        float f2 = i2;
                        if (!this.o0.f(0.0f, f2)) {
                            dispatchNestedFling(0.0f, f2, true);
                            e(i2);
                        }
                    }
                } else if (this.Q.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.h0 = -1;
                this.a0 = false;
                VelocityTracker velocityTracker2 = this.b0;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.b0 = null;
                }
                w(0);
                this.R.onRelease();
                this.S.onRelease();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.h0);
                if (findPointerIndex != -1) {
                    int y = (int) motionEvent.getY(findPointerIndex);
                    int i3 = this.T - y;
                    float x = motionEvent.getX(findPointerIndex) / getWidth();
                    float height = i3 / getHeight();
                    if (KN2.b(edgeEffect2) != 0.0f) {
                        float f3 = -KN2.e(edgeEffect2, -height, x);
                        if (KN2.b(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                        f = f3;
                    } else if (KN2.b(edgeEffect) != 0.0f) {
                        float e = KN2.e(edgeEffect, height, 1.0f - x);
                        if (KN2.b(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                        f = e;
                    }
                    int round = Math.round(f * getHeight());
                    if (round != 0) {
                        invalidate();
                    }
                    int i4 = i3 - round;
                    if (!this.a0 && Math.abs(i4) > this.e0) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.a0 = true;
                        i4 = i4 > 0 ? i4 - this.e0 : i4 + this.e0;
                    }
                    if (this.a0) {
                        int r = r(i4, (int) motionEvent.getX(findPointerIndex), 0, false);
                        this.T = y - r;
                        this.k0 += r;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.a0 && getChildCount() > 0 && this.Q.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.h0 = -1;
                this.a0 = false;
                VelocityTracker velocityTracker3 = this.b0;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.b0 = null;
                }
                w(0);
                this.R.onRelease();
                this.S.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.T = (int) motionEvent.getY(actionIndex);
                this.h0 = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                n(motionEvent);
                this.T = (int) motionEvent.getY(motionEvent.findPointerIndex(this.h0));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.a0 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.Q.isFinished()) {
                this.Q.abortAnimation();
                w(1);
            }
            int y2 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.T = y2;
            this.h0 = pointerId;
            u(2, 0);
        }
        VelocityTracker velocityTracker4 = this.b0;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public final void p(int i) {
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.P;
        if (z) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i2 = rect.top;
        int i3 = height + i2;
        rect.bottom = i3;
        q(i, i2, i3);
    }

    public final boolean q(int i, int i2, int i3) {
        boolean z;
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z2 = i == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z3 = false;
        for (int i5 = 0; i5 < size; i5++) {
            View view2 = focusables.get(i5);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i2 < bottom && top < i3) {
                boolean z4 = i2 < top && bottom < i3;
                if (view == null) {
                    view = view2;
                    z3 = z4;
                } else {
                    boolean z5 = (z2 && top < view.getTop()) || (!z2 && bottom > view.getBottom());
                    if (z3) {
                        if (z4) {
                            if (!z5) {
                            }
                            view = view2;
                        }
                    } else if (z4) {
                        view = view2;
                        z3 = true;
                    } else {
                        if (!z5) {
                        }
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i2 < scrollY || i3 > i4) {
            r(z2 ? i2 - scrollY : i3 - i4, 0, 1, true);
            z = true;
        } else {
            z = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i);
        }
        return z;
    }

    public final int r(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        boolean z2;
        VelocityTracker velocityTracker;
        if (i3 == 1) {
            u(2, i3);
        }
        boolean g = this.o0.g(0, i, i3, this.j0, this.i0);
        int[] iArr = this.j0;
        int[] iArr2 = this.i0;
        if (g) {
            i4 = i - iArr[1];
            i5 = iArr2[1];
        } else {
            i4 = i;
            i5 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z3 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z;
        boolean z4 = o(i4, 0, scrollY, scrollRange) && this.o0.k(i3) == null;
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        this.o0.i(0, scrollY2, 0, i4 - scrollY2, this.i0, i3, iArr);
        int i6 = i5 + iArr2[1];
        int i7 = i4 - iArr[1];
        int i8 = scrollY + i7;
        EdgeEffect edgeEffect = this.S;
        EdgeEffect edgeEffect2 = this.R;
        if (i8 < 0) {
            if (z3) {
                KN2.e(edgeEffect2, (-i7) / getHeight(), i2 / getWidth());
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i8 > scrollRange && z3) {
            KN2.e(edgeEffect, i7 / getHeight(), 1.0f - (i2 / getWidth()));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (edgeEffect2.isFinished() && edgeEffect.isFinished()) {
            z2 = z4;
        } else {
            postInvalidateOnAnimation();
            z2 = false;
        }
        if (z2 && i3 == 0 && (velocityTracker = this.b0) != null) {
            velocityTracker.clear();
        }
        if (i3 == 1) {
            w(i3);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i6;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.U) {
            this.W = view2;
        } else {
            Rect rect = this.P;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int d = d(rect);
            if (d != 0) {
                scrollBy(0, d);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int d = d(rect);
        boolean z2 = d != 0;
        if (z2) {
            if (z) {
                scrollBy(0, d);
            } else {
                t(0, d, false);
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.b0) != null) {
            velocityTracker.recycle();
            this.b0 = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.U = true;
        super.requestLayout();
    }

    public final boolean s(EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        float b = KN2.b(edgeEffect) * getHeight();
        float abs = Math.abs(-i) * 0.35f;
        float f = this.N * 0.015f;
        double log = Math.log(abs / f);
        double d = r0;
        return ((float) (Math.exp((d / (d - 1.0d)) * log) * ((double) f))) < b;
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i < 0) {
                i = 0;
            } else if (width + i > width2) {
                i = width2 - width;
            }
            if (height >= height2 || i2 < 0) {
                i2 = 0;
            } else if (height + i2 > height2) {
                i2 = height2 - height;
            }
            if (i == getScrollX() && i2 == getScrollY()) {
                return;
            }
            super.scrollTo(i, i2);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.c0) {
            this.c0 = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        C7567tQ c7567tQ = this.o0;
        if (c7567tQ.a) {
            Field field = AbstractC3941ev2.a;
            AbstractC2372Wu2.z((View) c7567tQ.d);
        }
        c7567tQ.a = z;
    }

    public void setOnScrollChangeListener(InterfaceC2207Vf1 interfaceC2207Vf1) {
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.d0 = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return u(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        w(0);
    }

    public final void t(int i, int i2, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.O > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.Q.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z) {
                u(2, 1);
            } else {
                w(1);
            }
            this.l0 = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.Q.isFinished()) {
                this.Q.abortAnimation();
                w(1);
            }
            scrollBy(i, i2);
        }
        this.O = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean u(int i, int i2) {
        boolean f;
        C7567tQ c7567tQ = this.o0;
        if (!(c7567tQ.k(i2) != null)) {
            if (!c7567tQ.a) {
                return false;
            }
            View view = (View) c7567tQ.d;
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z = parent instanceof InterfaceC2415Xf1;
                if (z) {
                    f = ((InterfaceC2415Xf1) parent).i(view2, view, i, i2);
                } else {
                    if (i2 == 0) {
                        try {
                            f = AbstractC0817Hv2.f(parent, view2, view, i);
                        } catch (AbstractMethodError unused) {
                            Objects.toString(parent);
                        }
                    }
                    f = false;
                }
                if (f) {
                    if (i2 == 0) {
                        c7567tQ.b = parent;
                    } else if (i2 == 1) {
                        c7567tQ.c = parent;
                    }
                    if (z) {
                        ((InterfaceC2415Xf1) parent).a(view2, view, i, i2);
                    } else if (i2 == 0) {
                        try {
                            AbstractC0817Hv2.e(parent, view2, view, i);
                        } catch (AbstractMethodError unused2) {
                            Objects.toString(parent);
                        }
                    }
                } else {
                    if (parent instanceof View) {
                        view2 = parent;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.R;
        if (KN2.b(edgeEffect) != 0.0f) {
            KN2.e(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.S;
        if (KN2.b(edgeEffect2) == 0.0f) {
            return z;
        }
        KN2.e(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public final void w(int i) {
        C7567tQ c7567tQ = this.o0;
        ViewParent k = c7567tQ.k(i);
        if (k != null) {
            boolean z = k instanceof InterfaceC2415Xf1;
            View view = (View) c7567tQ.d;
            if (z) {
                ((InterfaceC2415Xf1) k).b(view, i);
            } else if (i == 0) {
                try {
                    AbstractC0817Hv2.g(k, view);
                } catch (AbstractMethodError unused) {
                    Objects.toString(k);
                }
            }
            if (i == 0) {
                c7567tQ.b = null;
            } else {
                if (i != 1) {
                    return;
                }
                c7567tQ.c = null;
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
