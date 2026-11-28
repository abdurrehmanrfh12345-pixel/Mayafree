package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import defpackage.AbstractC2164Uu2;
import defpackage.AbstractC2372Wu2;
import defpackage.AbstractC3018bE2;
import defpackage.AbstractC3941ev2;
import defpackage.AbstractC9082zT2;
import defpackage.C0095Ax0;
import defpackage.C2444Xm2;
import defpackage.C2767aE2;
import defpackage.C5022jE2;
import defpackage.C5523lE2;
import defpackage.C5722m2;
import defpackage.C6472p2;
import defpackage.C9159zn;
import defpackage.InterfaceC2415Xf1;
import defpackage.InterfaceC2519Yf1;
import defpackage.InterfaceC6222o2;
import defpackage.InterfaceC7837uV;
import defpackage.RunnableC5972n2;
import defpackage.YD2;
import defpackage.ZD2;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC2415Xf1, InterfaceC2519Yf1 {
    public static final int[] o0 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public int N;
    public ContentFrameLayout O;
    public ActionBarContainer P;
    public InterfaceC7837uV Q;
    public Drawable R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int a0;
    public final Rect b0;
    public final Rect c0;
    public final Rect d0;
    public C5523lE2 e0;
    public C5523lE2 f0;
    public C5523lE2 g0;
    public C5523lE2 h0;
    public OverScroller i0;
    public ViewPropertyAnimator j0;
    public final C5722m2 k0;
    public final RunnableC5972n2 l0;
    public final RunnableC5972n2 m0;
    public final C9159zn n0;

    /* JADX WARN: Type inference failed for: r2v1, types: [zn, java.lang.Object] */
    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b0 = new Rect();
        this.c0 = new Rect();
        this.d0 = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        C5523lE2 c5523lE2 = C5523lE2.b;
        this.e0 = c5523lE2;
        this.f0 = c5523lE2;
        this.g0 = c5523lE2;
        this.h0 = c5523lE2;
        this.k0 = new C5722m2(this);
        this.l0 = new RunnableC5972n2(this, 0);
        this.m0 = new RunnableC5972n2(this, 1);
        e(context);
        this.n0 = new Object();
    }

    public static boolean c(View view, Rect rect, boolean z) {
        boolean z2;
        C6472p2 c6472p2 = (C6472p2) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) c6472p2).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) c6472p2).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) c6472p2).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) c6472p2).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) c6472p2).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) c6472p2).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) c6472p2).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) c6472p2).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final void b(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C6472p2;
    }

    public final void d() {
        removeCallbacks(this.l0);
        removeCallbacks(this.m0);
        ViewPropertyAnimator viewPropertyAnimator = this.j0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.R == null || this.S) {
            return;
        }
        if (this.P.getVisibility() == 0) {
            i = (int) (this.P.getTranslationY() + this.P.getBottom() + 0.5f);
        } else {
            i = 0;
        }
        this.R.setBounds(0, i, getWidth(), this.R.getIntrinsicHeight() + i);
        this.R.draw(canvas);
    }

    public final void e(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(o0);
        this.N = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.R = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.S = context.getApplicationInfo().targetSdkVersion < 19;
        this.i0 = new OverScroller(context);
    }

    @Override // defpackage.InterfaceC2519Yf1
    public final void f(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        g(view, i, i2, i3, i4, i5);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final void g(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.P;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C9159zn c9159zn = this.n0;
        return c9159zn.b | c9159zn.a;
    }

    public CharSequence getTitle() {
        j();
        return ((C2444Xm2) this.Q).a.getTitle();
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final void h(int i, int i2, int i3, int[] iArr) {
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final boolean i(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    public final void j() {
        InterfaceC7837uV wrapper;
        if (this.O == null) {
            this.O = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.P = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof InterfaceC7837uV) {
                wrapper = (InterfaceC7837uV) findViewById;
            } else {
                if (!(findViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) findViewById).getWrapper();
            }
            this.Q = wrapper;
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        j();
        C5523lE2 c = C5523lE2.c(this, windowInsets);
        C5022jE2 c5022jE2 = c.a;
        boolean c2 = c(this.P, new Rect(c5022jE2.k().a, c5022jE2.k().b, c5022jE2.k().c, c5022jE2.k().d), false);
        Field field = AbstractC3941ev2.a;
        Rect rect = this.b0;
        AbstractC2372Wu2.b(this, c, rect);
        C5523lE2 m = c5022jE2.m(rect.left, rect.top, rect.right, rect.bottom);
        this.e0 = m;
        boolean z = true;
        if (!this.f0.equals(m)) {
            this.f0 = this.e0;
            c2 = true;
        }
        Rect rect2 = this.c0;
        if (rect2.equals(rect)) {
            z = c2;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return c5022jE2.a().a.c().a.b().b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        e(getContext());
        Field field = AbstractC3941ev2.a;
        AbstractC2164Uu2.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C6472p2 c6472p2 = (C6472p2) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c6472p2).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c6472p2).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        j();
        measureChildWithMargins(this.P, i, 0, i2, 0);
        C6472p2 c6472p2 = (C6472p2) this.P.getLayoutParams();
        int max = Math.max(0, this.P.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c6472p2).leftMargin + ((ViewGroup.MarginLayoutParams) c6472p2).rightMargin);
        int max2 = Math.max(0, this.P.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c6472p2).topMargin + ((ViewGroup.MarginLayoutParams) c6472p2).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.P.getMeasuredState());
        Field field = AbstractC3941ev2.a;
        boolean z = (getWindowSystemUiVisibility() & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0;
        if (z) {
            measuredHeight = this.N;
            if (this.U && this.P.getTabContainer() != null) {
                measuredHeight += this.N;
            }
        } else {
            measuredHeight = this.P.getVisibility() != 8 ? this.P.getMeasuredHeight() : 0;
        }
        Rect rect = this.b0;
        Rect rect2 = this.d0;
        rect2.set(rect);
        C5523lE2 c5523lE2 = this.e0;
        this.g0 = c5523lE2;
        if (this.T || z) {
            C0095Ax0 b = C0095Ax0.b(c5523lE2.a.k().a, this.g0.a.k().b + measuredHeight, this.g0.a.k().c, this.g0.a.k().d);
            C5523lE2 c5523lE22 = this.g0;
            int i3 = Build.VERSION.SDK_INT;
            AbstractC3018bE2 c2767aE2 = i3 >= 30 ? new C2767aE2(c5523lE22) : i3 >= 29 ? new ZD2(c5523lE22) : new YD2(c5523lE22);
            c2767aE2.g(b);
            this.g0 = c2767aE2.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.g0 = c5523lE2.a.m(0, measuredHeight, 0, 0);
        }
        c(this.O, rect2, true);
        if (!this.h0.equals(this.g0)) {
            C5523lE2 c5523lE23 = this.g0;
            this.h0 = c5523lE23;
            ContentFrameLayout contentFrameLayout = this.O;
            WindowInsets b2 = c5523lE23.b();
            if (b2 != null) {
                WindowInsets a = AbstractC2164Uu2.a(contentFrameLayout, b2);
                if (!a.equals(b2)) {
                    C5523lE2.c(contentFrameLayout, a);
                }
            }
        }
        measureChildWithMargins(this.O, i, 0, i2, 0);
        C6472p2 c6472p22 = (C6472p2) this.O.getLayoutParams();
        int max3 = Math.max(max, this.O.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c6472p22).leftMargin + ((ViewGroup.MarginLayoutParams) c6472p22).rightMargin);
        int max4 = Math.max(max2, this.O.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c6472p22).topMargin + ((ViewGroup.MarginLayoutParams) c6472p22).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.O.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i2, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.V || !z) {
            return false;
        }
        this.i0.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Reader.READ_DONE);
        if (this.i0.getFinalY() > this.P.getHeight()) {
            d();
            this.m0.run();
        } else {
            d();
            this.l0.run();
        }
        this.W = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.a0 + i2;
        this.a0 = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n0.a = i;
        this.a0 = getActionBarHideOffset();
        d();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.P.getVisibility() != 0) {
            return false;
        }
        return this.V;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.V || this.W) {
            return;
        }
        if (this.a0 <= this.P.getHeight()) {
            d();
            postDelayed(this.l0, 600L);
        } else {
            d();
            postDelayed(this.m0, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setActionBarHideOffset(int i) {
        d();
        this.P.setTranslationY(-Math.max(0, Math.min(i, this.P.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC6222o2 interfaceC6222o2) {
        if (getWindowToken() != null) {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.U = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.V) {
            this.V = z;
            if (z) {
                return;
            }
            d();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        j();
        C2444Xm2 c2444Xm2 = (C2444Xm2) this.Q;
        c2444Xm2.d = i != 0 ? AbstractC9082zT2.j(c2444Xm2.a.getContext(), i) : null;
        c2444Xm2.c();
    }

    public void setLogo(int i) {
        j();
        C2444Xm2 c2444Xm2 = (C2444Xm2) this.Q;
        c2444Xm2.e = i != 0 ? AbstractC9082zT2.j(c2444Xm2.a.getContext(), i) : null;
        c2444Xm2.c();
    }

    public void setOverlayMode(boolean z) {
        this.T = z;
        this.S = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public void setWindowCallback(Window.Callback callback) {
        j();
        ((C2444Xm2) this.Q).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        j();
        C2444Xm2 c2444Xm2 = (C2444Xm2) this.Q;
        if (c2444Xm2.g) {
            return;
        }
        c2444Xm2.h = charSequence;
        if ((c2444Xm2.b & 8) != 0) {
            Toolbar toolbar = c2444Xm2.a;
            toolbar.setTitle(charSequence);
            if (c2444Xm2.g) {
                AbstractC3941ev2.e(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        j();
        C2444Xm2 c2444Xm2 = (C2444Xm2) this.Q;
        c2444Xm2.d = drawable;
        c2444Xm2.c();
    }
}
