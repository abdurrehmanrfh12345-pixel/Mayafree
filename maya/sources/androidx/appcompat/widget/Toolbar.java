package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.getmaya.android.R;
import defpackage.AbstractC1752Qv2;
import defpackage.AbstractC1924Sm2;
import defpackage.AbstractC2652Zm2;
import defpackage.AbstractC3941ev2;
import defpackage.AbstractC8211w;
import defpackage.AbstractC8521xE1;
import defpackage.AbstractC9082zT2;
import defpackage.BM1;
import defpackage.C0123Be0;
import defpackage.C0556Fi1;
import defpackage.C2028Tm2;
import defpackage.C2132Um2;
import defpackage.C2258Vs0;
import defpackage.C2340Wm2;
import defpackage.C2444Xm2;
import defpackage.C3364cc2;
import defpackage.C3624df;
import defpackage.C4125ff;
import defpackage.C7127rf;
import defpackage.C7221s2;
import defpackage.C7971v2;
import defpackage.C9126ze2;
import defpackage.InterfaceC2236Vm2;
import defpackage.InterfaceC7837uV;
import defpackage.P81;
import defpackage.RunnableC3353ca;
import defpackage.U81;
import defpackage.ViewOnClickListenerC1820Rm2;
import defpackage.WB1;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public boolean A0;
    public OnBackInvokedCallback B0;
    public OnBackInvokedDispatcher C0;
    public boolean D0;
    public final RunnableC3353ca E0;
    public ActionMenuView N;
    public C7127rf O;
    public C7127rf P;
    public C3624df Q;
    public C4125ff R;
    public final Drawable S;
    public final CharSequence T;
    public C3624df U;
    public View V;
    public Context W;
    public int a0;
    public int b0;
    public int c0;
    public final int d0;
    public final int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public BM1 j0;
    public int k0;
    public int l0;
    public final int m0;
    public CharSequence n0;
    public CharSequence o0;
    public ColorStateList p0;
    public ColorStateList q0;
    public boolean r0;
    public boolean s0;
    public final ArrayList t0;
    public final ArrayList u0;
    public final int[] v0;
    public final C0123Be0 w0;
    public final C9126ze2 x0;
    public C2444Xm2 y0;
    public C2028Tm2 z0;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.m0 = 8388627;
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new int[2];
        this.w0 = new C0123Be0(16);
        new ArrayList();
        this.x0 = new C9126ze2(this, 3);
        this.E0 = new RunnableC3353ca(this, 13);
        Context context2 = getContext();
        int[] iArr = AbstractC8521xE1.s;
        C0556Fi1 r = C0556Fi1.r(context2, attributeSet, iArr, R.attr.toolbarStyle, 0);
        AbstractC3941ev2.c(this, context, iArr, attributeSet, (TypedArray) r.P, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) r.P;
        this.b0 = typedArray.getResourceId(28, 0);
        this.c0 = typedArray.getResourceId(19, 0);
        this.m0 = typedArray.getInteger(0, 8388627);
        this.d0 = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.i0 = dimensionPixelOffset;
        this.h0 = dimensionPixelOffset;
        this.g0 = dimensionPixelOffset;
        this.f0 = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f0 = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.g0 = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.h0 = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.i0 = dimensionPixelOffset5;
        }
        this.e0 = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        BM1 bm1 = this.j0;
        bm1.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            bm1.e = dimensionPixelSize;
            bm1.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            bm1.f = dimensionPixelSize2;
            bm1.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            bm1.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.k0 = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.l0 = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.S = r.k(4);
        this.T = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.W = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable k = r.k(16);
        if (k != null) {
            setNavigationIcon(k);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable k2 = r.k(11);
        if (k2 != null) {
            setLogo(k2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(r.j(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(r.j(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        r.v();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup$MarginLayoutParams, Um2] */
    public static C2132Um2 g() {
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.b = 0;
        marginLayoutParams.a = 8388627;
        return marginLayoutParams;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C3364cc2(getContext());
    }

    public static C2132Um2 h(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof C2132Um2;
        if (z) {
            C2132Um2 c2132Um2 = (C2132Um2) layoutParams;
            C2132Um2 c2132Um22 = new C2132Um2(c2132Um2);
            c2132Um22.b = 0;
            c2132Um22.b = c2132Um2.b;
            return c2132Um22;
        }
        if (z) {
            C2132Um2 c2132Um23 = new C2132Um2((C2132Um2) layoutParams);
            c2132Um23.b = 0;
            return c2132Um23;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            C2132Um2 c2132Um24 = new C2132Um2(layoutParams);
            c2132Um24.b = 0;
            return c2132Um24;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        C2132Um2 c2132Um25 = new C2132Um2(marginLayoutParams);
        c2132Um25.b = 0;
        ((ViewGroup.MarginLayoutParams) c2132Um25).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) c2132Um25).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) c2132Um25).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) c2132Um25).bottomMargin = marginLayoutParams.bottomMargin;
        return c2132Um25;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i) {
        Field field = AbstractC3941ev2.a;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                C2132Um2 c2132Um2 = (C2132Um2) childAt.getLayoutParams();
                if (c2132Um2.b == 0 && r(childAt) && i(c2132Um2.a) == absoluteGravity) {
                    arrayList.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            C2132Um2 c2132Um22 = (C2132Um2) childAt2.getLayoutParams();
            if (c2132Um22.b == 0 && r(childAt2) && i(c2132Um22.a) == absoluteGravity) {
                arrayList.add(childAt2);
            }
        }
    }

    public final void b(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C2132Um2 g = layoutParams == null ? g() : !checkLayoutParams(layoutParams) ? h(layoutParams) : (C2132Um2) layoutParams;
        g.b = 1;
        if (!z || this.V == null) {
            addView(view, g);
        } else {
            view.setLayoutParams(g);
            this.u0.add(view);
        }
    }

    public final void c() {
        if (this.U == null) {
            C3624df c3624df = new C3624df(getContext());
            this.U = c3624df;
            c3624df.setImageDrawable(this.S);
            this.U.setContentDescription(this.T);
            C2132Um2 g = g();
            g.a = (this.d0 & 112) | 8388611;
            g.b = 2;
            this.U.setLayoutParams(g);
            this.U.setOnClickListener(new ViewOnClickListenerC1820Rm2(this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C2132Um2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [BM1, java.lang.Object] */
    public final void d() {
        if (this.j0 == null) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = 0;
            obj.c = Integer.MIN_VALUE;
            obj.d = Integer.MIN_VALUE;
            obj.e = 0;
            obj.f = 0;
            obj.g = false;
            obj.h = false;
            this.j0 = obj;
        }
    }

    public final void e() {
        if (this.N == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.N = actionMenuView;
            actionMenuView.setPopupTheme(this.a0);
            this.N.setOnMenuItemClickListener(this.x0);
            ActionMenuView actionMenuView2 = this.N;
            C2258Vs0 c2258Vs0 = new C2258Vs0(this, 27);
            actionMenuView2.j0 = null;
            actionMenuView2.k0 = c2258Vs0;
            C2132Um2 g = g();
            g.a = (this.d0 & 112) | 8388613;
            this.N.setLayoutParams(g);
            b(this.N, false);
        }
        ActionMenuView actionMenuView3 = this.N;
        if (actionMenuView3.f0 == null) {
            P81 p81 = (P81) actionMenuView3.getMenu();
            if (this.z0 == null) {
                this.z0 = new C2028Tm2(this);
            }
            this.N.setExpandedActionViewsExclusive(true);
            p81.b(this.z0, this.W);
            s();
        }
    }

    public final void f() {
        if (this.Q == null) {
            this.Q = new C3624df(getContext());
            C2132Um2 g = g();
            g.a = (this.d0 & 112) | 8388611;
            this.Q.setLayoutParams(g);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C3624df c3624df = this.U;
        if (c3624df != null) {
            return c3624df.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C3624df c3624df = this.U;
        if (c3624df != null) {
            return c3624df.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        BM1 bm1 = this.j0;
        if (bm1 != null) {
            return bm1.g ? bm1.a : bm1.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.l0;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        BM1 bm1 = this.j0;
        if (bm1 != null) {
            return bm1.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        BM1 bm1 = this.j0;
        if (bm1 != null) {
            return bm1.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        BM1 bm1 = this.j0;
        if (bm1 != null) {
            return bm1.g ? bm1.b : bm1.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.k0;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        P81 p81;
        ActionMenuView actionMenuView = this.N;
        return (actionMenuView == null || (p81 = actionMenuView.f0) == null || !p81.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.l0, 0));
    }

    public int getCurrentContentInsetLeft() {
        Field field = AbstractC3941ev2.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        Field field = AbstractC3941ev2.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.k0, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C4125ff c4125ff = this.R;
        if (c4125ff != null) {
            return c4125ff.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C4125ff c4125ff = this.R;
        if (c4125ff != null) {
            return c4125ff.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.N.getMenu();
    }

    public View getNavButtonView() {
        return this.Q;
    }

    public CharSequence getNavigationContentDescription() {
        C3624df c3624df = this.Q;
        if (c3624df != null) {
            return c3624df.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C3624df c3624df = this.Q;
        if (c3624df != null) {
            return c3624df.getDrawable();
        }
        return null;
    }

    public C7971v2 getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.N.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.W;
    }

    public int getPopupTheme() {
        return this.a0;
    }

    public CharSequence getSubtitle() {
        return this.o0;
    }

    public final TextView getSubtitleTextView() {
        return this.P;
    }

    public CharSequence getTitle() {
        return this.n0;
    }

    public int getTitleMarginBottom() {
        return this.i0;
    }

    public int getTitleMarginEnd() {
        return this.g0;
    }

    public int getTitleMarginStart() {
        return this.f0;
    }

    public int getTitleMarginTop() {
        return this.h0;
    }

    public final TextView getTitleTextView() {
        return this.O;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, Xm2] */
    public InterfaceC7837uV getWrapper() {
        Drawable drawable;
        if (this.y0 == null) {
            ?? obj = new Object();
            obj.l = 0;
            obj.a = this;
            obj.h = getTitle();
            obj.i = getSubtitle();
            obj.g = obj.h != null;
            obj.f = getNavigationIcon();
            C0556Fi1 r = C0556Fi1.r(getContext(), null, AbstractC8521xE1.a, R.attr.actionBarStyle, 0);
            obj.m = r.k(15);
            TypedArray typedArray = (TypedArray) r.P;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                obj.g = true;
                obj.h = text;
                if ((obj.b & 8) != 0) {
                    Toolbar toolbar = obj.a;
                    toolbar.setTitle(text);
                    if (obj.g) {
                        AbstractC3941ev2.e(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                obj.i = text2;
                if ((obj.b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable k = r.k(20);
            if (k != null) {
                obj.e = k;
                obj.c();
            }
            Drawable k2 = r.k(17);
            if (k2 != null) {
                obj.d = k2;
                obj.c();
            }
            if (obj.f == null && (drawable = obj.m) != null) {
                obj.f = drawable;
                int i = obj.b & 4;
                Toolbar toolbar2 = obj.a;
                if (i != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            obj.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = obj.c;
                if (view != null && (obj.b & 16) != 0) {
                    removeView(view);
                }
                obj.c = inflate;
                if (inflate != null && (obj.b & 16) != 0) {
                    addView(inflate);
                }
                obj.a(obj.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int max = Math.max(dimensionPixelOffset, 0);
                int max2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.j0.a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.b0 = resourceId2;
                C7127rf c7127rf = this.O;
                if (c7127rf != null) {
                    c7127rf.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.c0 = resourceId3;
                C7127rf c7127rf2 = this.P;
                if (c7127rf2 != null) {
                    c7127rf2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            r.v();
            if (R.string.abc_action_bar_up_description != obj.l) {
                obj.l = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i2 = obj.l;
                    obj.j = i2 != 0 ? getContext().getString(i2) : null;
                    obj.b();
                }
            }
            obj.j = getNavigationContentDescription();
            setNavigationOnClickListener(new ViewOnClickListenerC1820Rm2((C2444Xm2) obj));
            this.y0 = obj;
        }
        return this.y0;
    }

    public final int i(int i) {
        Field field = AbstractC3941ev2.a;
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, layoutDirection) & 7;
        return (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) ? absoluteGravity : layoutDirection == 1 ? 5 : 3;
    }

    public final int j(View view, int i) {
        C2132Um2 c2132Um2 = (C2132Um2) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = c2132Um2.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.m0 & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c2132Um2).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i4 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i5 = ((ViewGroup.MarginLayoutParams) c2132Um2).topMargin;
        if (i4 < i5) {
            i4 = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - i4) - paddingTop;
            int i7 = ((ViewGroup.MarginLayoutParams) c2132Um2).bottomMargin;
            if (i6 < i7) {
                i4 = Math.max(0, i4 - (i7 - i6));
            }
        }
        return paddingTop + i4;
    }

    public final boolean m(View view) {
        return view.getParent() == this || this.u0.contains(view);
    }

    public final int n(View view, int i, int i2, int[] iArr) {
        C2132Um2 c2132Um2 = (C2132Um2) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c2132Um2).leftMargin - iArr[0];
        int max = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int j = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, j, max + measuredWidth, view.getMeasuredHeight() + j);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) c2132Um2).rightMargin + max;
    }

    public final int o(View view, int i, int i2, int[] iArr) {
        C2132Um2 c2132Um2 = (C2132Um2) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c2132Um2).rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int j = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, j, max, view.getMeasuredHeight() + j);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) c2132Um2).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.E0);
        s();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.s0 = false;
        }
        if (!this.s0) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.s0 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.s0 = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x029b A[LOOP:0: B:40:0x0299->B:41:0x029b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02b8 A[LOOP:1: B:44:0x02b6->B:45:0x02b8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02d6 A[LOOP:2: B:48:0x02d4->B:49:0x02d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0325 A[LOOP:3: B:57:0x0323->B:58:0x0325, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0222  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        boolean r;
        boolean r2;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z2;
        int i11;
        int i12;
        int i13;
        int paddingTop;
        int i14;
        int i15;
        int i16;
        int i17;
        int size;
        int i18;
        int i19;
        int size2;
        int i20;
        int size3;
        int i21;
        int i22;
        int size4;
        int i23;
        Field field = AbstractC3941ev2.a;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i24 = width - paddingRight;
        int[] iArr = this.v0;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int min = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (!r(this.Q)) {
            i5 = paddingLeft;
        } else {
            if (z3) {
                i6 = o(this.Q, i24, min, iArr);
                i5 = paddingLeft;
                if (r(this.U)) {
                    if (z3) {
                        i6 = o(this.U, i6, min, iArr);
                    } else {
                        i5 = n(this.U, i5, min, iArr);
                    }
                }
                if (r(this.N)) {
                    if (z3) {
                        i5 = n(this.N, i5, min, iArr);
                    } else {
                        i6 = o(this.N, i6, min, iArr);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i5);
                iArr[1] = Math.max(0, currentContentInsetRight - (i24 - i6));
                int max = Math.max(i5, currentContentInsetLeft);
                int min2 = Math.min(i6, i24 - currentContentInsetRight);
                if (r(this.V)) {
                    if (z3) {
                        min2 = o(this.V, min2, min, iArr);
                    } else {
                        max = n(this.V, max, min, iArr);
                    }
                }
                if (r(this.R)) {
                    if (z3) {
                        min2 = o(this.R, min2, min, iArr);
                    } else {
                        max = n(this.R, max, min, iArr);
                    }
                }
                r = r(this.O);
                r2 = r(this.P);
                if (r) {
                    i7 = paddingRight;
                    i8 = 0;
                } else {
                    C2132Um2 c2132Um2 = (C2132Um2) this.O.getLayoutParams();
                    i7 = paddingRight;
                    i8 = ((ViewGroup.MarginLayoutParams) c2132Um2).bottomMargin + this.O.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c2132Um2).topMargin;
                }
                if (r2) {
                    i9 = width;
                } else {
                    C2132Um2 c2132Um22 = (C2132Um2) this.P.getLayoutParams();
                    i9 = width;
                    i8 += this.P.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c2132Um22).topMargin + ((ViewGroup.MarginLayoutParams) c2132Um22).bottomMargin;
                }
                if (!r || r2) {
                    C7127rf c7127rf = !r ? this.O : this.P;
                    C7127rf c7127rf2 = !r2 ? this.P : this.O;
                    C2132Um2 c2132Um23 = (C2132Um2) c7127rf.getLayoutParams();
                    C2132Um2 c2132Um24 = (C2132Um2) c7127rf2.getLayoutParams();
                    if ((r || this.O.getMeasuredWidth() <= 0) && (!r2 || this.P.getMeasuredWidth() <= 0)) {
                        i10 = paddingLeft;
                        z2 = false;
                    } else {
                        i10 = paddingLeft;
                        z2 = true;
                    }
                    i11 = this.m0 & 112;
                    i12 = min;
                    if (i11 != 48) {
                        i13 = max;
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c2132Um23).topMargin + this.h0;
                    } else if (i11 != 80) {
                        int i25 = (((height - paddingTop2) - paddingBottom) - i8) / 2;
                        i13 = max;
                        int i26 = ((ViewGroup.MarginLayoutParams) c2132Um23).topMargin + this.h0;
                        if (i25 < i26) {
                            i25 = i26;
                        } else {
                            int i27 = (((height - paddingBottom) - i8) - i25) - paddingTop2;
                            int i28 = ((ViewGroup.MarginLayoutParams) c2132Um23).bottomMargin;
                            int i29 = this.i0;
                            if (i27 < i28 + i29) {
                                i25 = Math.max(0, i25 - ((((ViewGroup.MarginLayoutParams) c2132Um24).bottomMargin + i29) - i27));
                            }
                        }
                        paddingTop = paddingTop2 + i25;
                    } else {
                        i13 = max;
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c2132Um24).bottomMargin) - this.i0) - i8;
                    }
                    if (z3) {
                        int i30 = (z2 ? this.f0 : 0) - iArr[0];
                        int max2 = Math.max(0, i30) + i13;
                        iArr[0] = Math.max(0, -i30);
                        if (r) {
                            C2132Um2 c2132Um25 = (C2132Um2) this.O.getLayoutParams();
                            int measuredWidth = this.O.getMeasuredWidth() + max2;
                            int measuredHeight = this.O.getMeasuredHeight() + paddingTop;
                            this.O.layout(max2, paddingTop, measuredWidth, measuredHeight);
                            i14 = measuredWidth + this.g0;
                            paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) c2132Um25).bottomMargin;
                        } else {
                            i14 = max2;
                        }
                        if (r2) {
                            int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C2132Um2) this.P.getLayoutParams())).topMargin;
                            int measuredWidth2 = this.P.getMeasuredWidth() + max2;
                            this.P.layout(max2, i31, measuredWidth2, this.P.getMeasuredHeight() + i31);
                            i15 = measuredWidth2 + this.g0;
                        } else {
                            i15 = max2;
                        }
                        max = z2 ? Math.max(i14, i15) : max2;
                    } else {
                        int i32 = (z2 ? this.f0 : 0) - iArr[1];
                        min2 -= Math.max(0, i32);
                        iArr[1] = Math.max(0, -i32);
                        if (r) {
                            C2132Um2 c2132Um26 = (C2132Um2) this.O.getLayoutParams();
                            int measuredWidth3 = min2 - this.O.getMeasuredWidth();
                            int measuredHeight2 = this.O.getMeasuredHeight() + paddingTop;
                            this.O.layout(measuredWidth3, paddingTop, min2, measuredHeight2);
                            i16 = measuredWidth3 - this.g0;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c2132Um26).bottomMargin;
                        } else {
                            i16 = min2;
                        }
                        if (r2) {
                            int i33 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C2132Um2) this.P.getLayoutParams())).topMargin;
                            this.P.layout(min2 - this.P.getMeasuredWidth(), i33, min2, this.P.getMeasuredHeight() + i33);
                            i17 = min2 - this.g0;
                        } else {
                            i17 = min2;
                        }
                        if (z2) {
                            min2 = Math.min(i16, i17);
                        }
                        max = i13;
                    }
                } else {
                    i10 = paddingLeft;
                    i12 = min;
                }
                ArrayList arrayList = this.t0;
                a(arrayList, 3);
                size = arrayList.size();
                i18 = max;
                for (i19 = 0; i19 < size; i19++) {
                    i18 = n((View) arrayList.get(i19), i18, i12, iArr);
                }
                int i34 = i12;
                a(arrayList, 5);
                size2 = arrayList.size();
                for (i20 = 0; i20 < size2; i20++) {
                    min2 = o((View) arrayList.get(i20), min2, i34, iArr);
                }
                a(arrayList, 1);
                int i35 = iArr[0];
                int i36 = iArr[1];
                size3 = arrayList.size();
                int i37 = i36;
                int i38 = i35;
                i21 = 0;
                int i39 = 0;
                while (i21 < size3) {
                    View view = (View) arrayList.get(i21);
                    C2132Um2 c2132Um27 = (C2132Um2) view.getLayoutParams();
                    int i40 = ((ViewGroup.MarginLayoutParams) c2132Um27).leftMargin - i38;
                    int i41 = ((ViewGroup.MarginLayoutParams) c2132Um27).rightMargin - i37;
                    int max3 = Math.max(0, i40);
                    int max4 = Math.max(0, i41);
                    int max5 = Math.max(0, -i40);
                    int max6 = Math.max(0, -i41);
                    i39 += view.getMeasuredWidth() + max3 + max4;
                    i21++;
                    i37 = max6;
                    i38 = max5;
                }
                i22 = ((((i9 - i10) - i7) / 2) + i10) - (i39 / 2);
                int i42 = i39 + i22;
                if (i22 >= i18) {
                    i18 = i42 > min2 ? i22 - (i42 - min2) : i22;
                }
                size4 = arrayList.size();
                for (i23 = 0; i23 < size4; i23++) {
                    i18 = n((View) arrayList.get(i23), i18, i34, iArr);
                }
                arrayList.clear();
            }
            i5 = n(this.Q, paddingLeft, min, iArr);
        }
        i6 = i24;
        if (r(this.U)) {
        }
        if (r(this.N)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i5);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i24 - i6));
        int max7 = Math.max(i5, currentContentInsetLeft2);
        int min22 = Math.min(i6, i24 - currentContentInsetRight2);
        if (r(this.V)) {
        }
        if (r(this.R)) {
        }
        r = r(this.O);
        r2 = r(this.P);
        if (r) {
        }
        if (r2) {
        }
        if (r) {
        }
        if (!r) {
        }
        if (!r2) {
        }
        C2132Um2 c2132Um232 = (C2132Um2) c7127rf.getLayoutParams();
        C2132Um2 c2132Um242 = (C2132Um2) c7127rf2.getLayoutParams();
        if (r) {
        }
        i10 = paddingLeft;
        z2 = false;
        i11 = this.m0 & 112;
        i12 = min;
        if (i11 != 48) {
        }
        if (z3) {
        }
        ArrayList arrayList2 = this.t0;
        a(arrayList2, 3);
        size = arrayList2.size();
        i18 = max7;
        while (i19 < size) {
        }
        int i342 = i12;
        a(arrayList2, 5);
        size2 = arrayList2.size();
        while (i20 < size2) {
        }
        a(arrayList2, 1);
        int i352 = iArr[0];
        int i362 = iArr[1];
        size3 = arrayList2.size();
        int i372 = i362;
        int i382 = i352;
        i21 = 0;
        int i392 = 0;
        while (i21 < size3) {
        }
        i22 = ((((i9 - i10) - i7) / 2) + i10) - (i392 / 2);
        int i422 = i392 + i22;
        if (i22 >= i18) {
        }
        size4 = arrayList2.size();
        while (i23 < size4) {
        }
        arrayList2.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean a = AbstractC1752Qv2.a(this);
        int i10 = !a ? 1 : 0;
        int i11 = 0;
        if (r(this.Q)) {
            q(this.Q, i, 0, i2, this.e0);
            i3 = k(this.Q) + this.Q.getMeasuredWidth();
            i4 = Math.max(0, l(this.Q) + this.Q.getMeasuredHeight());
            i5 = View.combineMeasuredStates(0, this.Q.getMeasuredState());
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if (r(this.U)) {
            q(this.U, i, 0, i2, this.e0);
            i3 = k(this.U) + this.U.getMeasuredWidth();
            i4 = Math.max(i4, l(this.U) + this.U.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.U.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i3);
        int max2 = Math.max(0, currentContentInsetStart - i3);
        int[] iArr = this.v0;
        iArr[a ? 1 : 0] = max2;
        if (r(this.N)) {
            q(this.N, i, max, i2, this.e0);
            i6 = k(this.N) + this.N.getMeasuredWidth();
            i4 = Math.max(i4, l(this.N) + this.N.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.N.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i6);
        iArr[i10] = Math.max(0, currentContentInsetEnd - i6);
        if (r(this.V)) {
            max3 += p(this.V, i, max3, i2, 0, iArr);
            i4 = Math.max(i4, l(this.V) + this.V.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.V.getMeasuredState());
        }
        if (r(this.R)) {
            max3 += p(this.R, i, max3, i2, 0, iArr);
            i4 = Math.max(i4, l(this.R) + this.R.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.R.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (((C2132Um2) childAt.getLayoutParams()).b == 0 && r(childAt)) {
                max3 += p(childAt, i, max3, i2, 0, iArr);
                i4 = Math.max(i4, l(childAt) + childAt.getMeasuredHeight());
                i5 = View.combineMeasuredStates(i5, childAt.getMeasuredState());
            }
        }
        int i13 = this.h0 + this.i0;
        int i14 = this.f0 + this.g0;
        if (r(this.O)) {
            p(this.O, i, max3 + i14, i2, i13, iArr);
            int k = k(this.O) + this.O.getMeasuredWidth();
            i7 = l(this.O) + this.O.getMeasuredHeight();
            i8 = View.combineMeasuredStates(i5, this.O.getMeasuredState());
            i9 = k;
        } else {
            i7 = 0;
            i8 = i5;
            i9 = 0;
        }
        if (r(this.P)) {
            i9 = Math.max(i9, p(this.P, i, max3 + i14, i2, i7 + i13, iArr));
            i7 += l(this.P) + this.P.getMeasuredHeight();
            i8 = View.combineMeasuredStates(i8, this.P.getMeasuredState());
        }
        int max4 = Math.max(i4, i7);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max4;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + max3 + i9, getSuggestedMinimumWidth()), i, (-16777216) & i8);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, i8 << 16);
        if (this.A0) {
            int childCount2 = getChildCount();
            for (int i15 = 0; i15 < childCount2; i15++) {
                View childAt2 = getChildAt(i15);
                if (!r(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i11);
        }
        i11 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof C2340Wm2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2340Wm2 c2340Wm2 = (C2340Wm2) parcelable;
        super.onRestoreInstanceState(c2340Wm2.N);
        ActionMenuView actionMenuView = this.N;
        P81 p81 = actionMenuView != null ? actionMenuView.f0 : null;
        int i = c2340Wm2.P;
        if (i != 0 && this.z0 != null && p81 != null && (findItem = p81.findItem(i)) != null) {
            findItem.expandActionView();
        }
        if (c2340Wm2.Q) {
            RunnableC3353ca runnableC3353ca = this.E0;
            removeCallbacks(runnableC3353ca);
            post(runnableC3353ca);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        BM1 bm1 = this.j0;
        boolean z = i == 1;
        if (z == bm1.g) {
            return;
        }
        bm1.g = z;
        if (!bm1.h) {
            bm1.a = bm1.e;
            bm1.b = bm1.f;
            return;
        }
        if (z) {
            int i2 = bm1.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = bm1.e;
            }
            bm1.a = i2;
            int i3 = bm1.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = bm1.f;
            }
            bm1.b = i3;
            return;
        }
        int i4 = bm1.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = bm1.e;
        }
        bm1.a = i4;
        int i5 = bm1.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = bm1.f;
        }
        bm1.b = i5;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Parcelable, w, Wm2] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C7971v2 c7971v2;
        C7221s2 c7221s2;
        U81 u81;
        ?? abstractC8211w = new AbstractC8211w(super.onSaveInstanceState());
        C2028Tm2 c2028Tm2 = this.z0;
        if (c2028Tm2 != null && (u81 = c2028Tm2.O) != null) {
            abstractC8211w.P = u81.a;
        }
        ActionMenuView actionMenuView = this.N;
        abstractC8211w.Q = (actionMenuView == null || (c7971v2 = actionMenuView.i0) == null || (c7221s2 = c7971v2.e0) == null || !c7221s2.b()) ? false : true;
        return abstractC8211w;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.r0 = false;
        }
        if (!this.r0) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.r0 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.r0 = false;
        }
        return true;
    }

    public final int p(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + max + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void q(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final void s() {
        boolean z;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a = AbstractC1924Sm2.a(this);
            C2028Tm2 c2028Tm2 = this.z0;
            if (c2028Tm2 != null && c2028Tm2.O != null && a != null) {
                Field field = AbstractC3941ev2.a;
                if (isAttachedToWindow() && this.D0) {
                    z = true;
                    if (!z && this.C0 == null) {
                        if (this.B0 == null) {
                            this.B0 = AbstractC1924Sm2.b(new WB1(this, 14));
                        }
                        AbstractC1924Sm2.c(a, this.B0);
                        this.C0 = a;
                        return;
                    }
                    if (!z || (onBackInvokedDispatcher = this.C0) == null) {
                    }
                    AbstractC1924Sm2.d(onBackInvokedDispatcher, this.B0);
                    this.C0 = null;
                    return;
                }
            }
            z = false;
            if (!z) {
            }
            if (z) {
            }
        }
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            s();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(AbstractC9082zT2.j(getContext(), i));
    }

    public void setCollapsible(boolean z) {
        this.A0 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.l0) {
            this.l0 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.k0) {
            this.k0 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(AbstractC9082zT2.j(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(AbstractC9082zT2.j(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.Q.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC2236Vm2 interfaceC2236Vm2) {
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.N.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.a0 != i) {
            this.a0 = i;
            if (i == 0) {
                this.W = getContext();
            } else {
                this.W = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.i0 = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.g0 = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.f0 = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.h0 = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, Um2] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC8521xE1.b);
        marginLayoutParams.a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        marginLayoutParams.b = 0;
        return marginLayoutParams;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C3624df c3624df = this.U;
        if (c3624df != null) {
            c3624df.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.U.setImageDrawable(drawable);
        } else {
            C3624df c3624df = this.U;
            if (c3624df != null) {
                c3624df.setImageDrawable(this.S);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.R == null) {
                this.R = new C4125ff(getContext(), 0);
            }
            if (!m(this.R)) {
                b(this.R, true);
            }
        } else {
            C4125ff c4125ff = this.R;
            if (c4125ff != null && m(c4125ff)) {
                removeView(this.R);
                this.u0.remove(this.R);
            }
        }
        C4125ff c4125ff2 = this.R;
        if (c4125ff2 != null) {
            c4125ff2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.R == null) {
            this.R = new C4125ff(getContext(), 0);
        }
        C4125ff c4125ff = this.R;
        if (c4125ff != null) {
            c4125ff.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        C3624df c3624df = this.Q;
        if (c3624df != null) {
            c3624df.setContentDescription(charSequence);
            AbstractC2652Zm2.a(this.Q, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!m(this.Q)) {
                b(this.Q, true);
            }
        } else {
            C3624df c3624df = this.Q;
            if (c3624df != null && m(c3624df)) {
                removeView(this.Q);
                this.u0.remove(this.Q);
            }
        }
        C3624df c3624df2 = this.Q;
        if (c3624df2 != null) {
            c3624df2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.P == null) {
                Context context = getContext();
                C7127rf c7127rf = new C7127rf(context, null);
                this.P = c7127rf;
                c7127rf.setSingleLine();
                this.P.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.c0;
                if (i != 0) {
                    this.P.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.q0;
                if (colorStateList != null) {
                    this.P.setTextColor(colorStateList);
                }
            }
            if (!m(this.P)) {
                b(this.P, true);
            }
        } else {
            C7127rf c7127rf2 = this.P;
            if (c7127rf2 != null && m(c7127rf2)) {
                removeView(this.P);
                this.u0.remove(this.P);
            }
        }
        C7127rf c7127rf3 = this.P;
        if (c7127rf3 != null) {
            c7127rf3.setText(charSequence);
        }
        this.o0 = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.q0 = colorStateList;
        C7127rf c7127rf = this.P;
        if (c7127rf != null) {
            c7127rf.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.O == null) {
                Context context = getContext();
                C7127rf c7127rf = new C7127rf(context, null);
                this.O = c7127rf;
                c7127rf.setSingleLine();
                this.O.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.b0;
                if (i != 0) {
                    this.O.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.p0;
                if (colorStateList != null) {
                    this.O.setTextColor(colorStateList);
                }
            }
            if (!m(this.O)) {
                b(this.O, true);
            }
        } else {
            C7127rf c7127rf2 = this.O;
            if (c7127rf2 != null && m(c7127rf2)) {
                removeView(this.O);
                this.u0.remove(this.O);
            }
        }
        C7127rf c7127rf3 = this.O;
        if (c7127rf3 != null) {
            c7127rf3.setText(charSequence);
        }
        this.n0 = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.p0 = colorStateList;
        C7127rf c7127rf = this.O;
        if (c7127rf != null) {
            c7127rf.setTextColor(colorStateList);
        }
    }
}
