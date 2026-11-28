package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.google.crypto.tink.shaded.protobuf.Reader;
import defpackage.AbstractC1752Qv2;
import defpackage.C7221s2;
import defpackage.C7721u2;
import defpackage.C7971v2;
import defpackage.C8356wZ2;
import defpackage.C8471x2;
import defpackage.CP;
import defpackage.InterfaceC4752i91;
import defpackage.InterfaceC8221w2;
import defpackage.InterfaceC8721y2;
import defpackage.N81;
import defpackage.O81;
import defpackage.P81;
import defpackage.PI0;
import defpackage.QI0;
import defpackage.U81;

/* loaded from: classes.dex */
public class ActionMenuView extends QI0 implements O81 {
    public P81 f0;
    public Context g0;
    public int h0;
    public C7971v2 i0;
    public InterfaceC4752i91 j0;
    public N81 k0;
    public boolean l0;
    public int m0;
    public final int n0;
    public final int o0;
    public InterfaceC8721y2 p0;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.n0 = (int) (56.0f * f);
        this.o0 = (int) (f * 4.0f);
        this.g0 = context;
        this.h0 = 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.LinearLayout$LayoutParams, x2] */
    public static C8471x2 h() {
        ?? layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.a = false;
        ((LinearLayout.LayoutParams) layoutParams).gravity = 16;
        return layoutParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.widget.LinearLayout$LayoutParams, x2] */
    public static C8471x2 i(ViewGroup.LayoutParams layoutParams) {
        C8471x2 c8471x2;
        if (layoutParams == null) {
            return h();
        }
        if (layoutParams instanceof C8471x2) {
            C8471x2 c8471x22 = (C8471x2) layoutParams;
            ?? layoutParams2 = new LinearLayout.LayoutParams((ViewGroup.LayoutParams) c8471x22);
            layoutParams2.a = c8471x22.a;
            c8471x2 = layoutParams2;
        } else {
            c8471x2 = new LinearLayout.LayoutParams(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c8471x2).gravity <= 0) {
            ((LinearLayout.LayoutParams) c8471x2).gravity = 16;
        }
        return c8471x2;
    }

    @Override // defpackage.O81
    public final boolean a(U81 u81) {
        return this.f0.p(u81, null, 0);
    }

    @Override // defpackage.QI0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C8471x2;
    }

    @Override // defpackage.QI0
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ PI0 generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [PI0, android.widget.LinearLayout$LayoutParams] */
    @Override // defpackage.QI0
    /* renamed from: e */
    public final PI0 generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    @Override // defpackage.QI0
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ PI0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    @Override // defpackage.QI0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // defpackage.QI0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public Menu getMenu() {
        if (this.f0 == null) {
            Context context = getContext();
            P81 p81 = new P81(context);
            this.f0 = p81;
            p81.e = new CP(this, 4);
            C7971v2 c7971v2 = new C7971v2(context);
            this.i0 = c7971v2;
            c7971v2.X = true;
            c7971v2.Y = true;
            InterfaceC4752i91 interfaceC4752i91 = this.j0;
            if (interfaceC4752i91 == null) {
                interfaceC4752i91 = new C8356wZ2(17);
            }
            c7971v2.R = interfaceC4752i91;
            this.f0.b(c7971v2, this.g0);
            C7971v2 c7971v22 = this.i0;
            c7971v22.T = this;
            this.f0 = c7971v22.P;
        }
        return this.f0;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C7971v2 c7971v2 = this.i0;
        C7721u2 c7721u2 = c7971v2.U;
        if (c7721u2 != null) {
            return c7721u2.getDrawable();
        }
        if (c7971v2.W) {
            return c7971v2.V;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.h0;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean j(int i) {
        boolean z = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof InterfaceC8221w2)) {
            z = ((InterfaceC8221w2) childAt).b();
        }
        return (i <= 0 || !(childAt2 instanceof InterfaceC8221w2)) ? z : z | ((InterfaceC8221w2) childAt2).c();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C7971v2 c7971v2 = this.i0;
        if (c7971v2 != null) {
            c7971v2.e();
            C7221s2 c7221s2 = this.i0.e0;
            if (c7221s2 == null || !c7221s2.b()) {
                return;
            }
            this.i0.f();
            this.i0.k();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C7971v2 c7971v2 = this.i0;
        if (c7971v2 != null) {
            c7971v2.f();
            C7221s2 c7221s2 = c7971v2.f0;
            if (c7221s2 == null || !c7221s2.b()) {
                return;
            }
            c7221s2.j.dismiss();
        }
    }

    @Override // defpackage.QI0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int i5;
        if (!this.l0) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i6 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i7 = i3 - i;
        int paddingRight = (i7 - getPaddingRight()) - getPaddingLeft();
        boolean a = AbstractC1752Qv2.a(this);
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C8471x2 c8471x2 = (C8471x2) childAt.getLayoutParams();
                if (c8471x2.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (j(i10)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a) {
                        i5 = getPaddingLeft() + ((LinearLayout.LayoutParams) c8471x2).leftMargin;
                        width = i5 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c8471x2).rightMargin;
                        i5 = width - measuredWidth;
                    }
                    int i11 = i6 - (measuredHeight / 2);
                    childAt.layout(i5, i11, width, measuredHeight + i11);
                    paddingRight -= measuredWidth;
                    i8 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c8471x2).leftMargin) + ((LinearLayout.LayoutParams) c8471x2).rightMargin;
                    j(i10);
                    i9++;
                }
            }
        }
        if (childCount == 1 && i8 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i12 = (i7 / 2) - (measuredWidth2 / 2);
            int i13 = i6 - (measuredHeight2 / 2);
            childAt2.layout(i12, i13, measuredWidth2 + i12, measuredHeight2 + i13);
            return;
        }
        int i14 = i9 - (i8 ^ 1);
        int max = Math.max(0, i14 > 0 ? paddingRight / i14 : 0);
        if (a) {
            int width2 = getWidth() - getPaddingRight();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt3 = getChildAt(i15);
                C8471x2 c8471x22 = (C8471x2) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c8471x22.a) {
                    int i16 = width2 - ((LinearLayout.LayoutParams) c8471x22).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i17 = i6 - (measuredHeight3 / 2);
                    childAt3.layout(i16 - measuredWidth3, i17, i16, measuredHeight3 + i17);
                    width2 = i16 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c8471x22).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt4 = getChildAt(i18);
            C8471x2 c8471x23 = (C8471x2) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c8471x23.a) {
                int i19 = paddingLeft + ((LinearLayout.LayoutParams) c8471x23).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i20 = i6 - (measuredHeight4 / 2);
                childAt4.layout(i19, i20, i19 + measuredWidth4, measuredHeight4 + i20);
                paddingLeft = measuredWidth4 + ((LinearLayout.LayoutParams) c8471x23).rightMargin + max + i19;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v26 */
    @Override // defpackage.QI0, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        int i8;
        int i9;
        ?? r1;
        int i10;
        int i11;
        int i12;
        P81 p81;
        boolean z2 = this.l0;
        boolean z3 = View.MeasureSpec.getMode(i) == 1073741824;
        this.l0 = z3;
        if (z2 != z3) {
            this.m0 = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.l0 && (p81 = this.f0) != null && size != this.m0) {
            this.m0 = size;
            p81.o(true);
        }
        int childCount = getChildCount();
        if (!this.l0 || childCount <= 0) {
            for (int i13 = 0; i13 < childCount; i13++) {
                C8471x2 c8471x2 = (C8471x2) getChildAt(i13).getLayoutParams();
                ((LinearLayout.LayoutParams) c8471x2).rightMargin = 0;
                ((LinearLayout.LayoutParams) c8471x2).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i14 = size2 - paddingRight;
        int i15 = this.n0;
        int i16 = i14 / i15;
        int i17 = i14 % i15;
        if (i16 == 0) {
            setMeasuredDimension(i14, 0);
            return;
        }
        int i18 = (i17 / i16) + i15;
        int childCount2 = getChildCount();
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        boolean z4 = false;
        int i22 = 0;
        int i23 = 0;
        long j = 0;
        while (true) {
            i3 = this.o0;
            if (i21 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i21);
            int i24 = size3;
            if (childAt.getVisibility() == 8) {
                i10 = i14;
                i11 = paddingBottom;
            } else {
                boolean z5 = childAt instanceof ActionMenuItemView;
                int i25 = i19 + 1;
                if (z5) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                C8471x2 c8471x22 = (C8471x2) childAt.getLayoutParams();
                c8471x22.f = false;
                c8471x22.c = 0;
                c8471x22.b = 0;
                c8471x22.d = false;
                ((LinearLayout.LayoutParams) c8471x22).leftMargin = 0;
                ((LinearLayout.LayoutParams) c8471x22).rightMargin = 0;
                c8471x22.e = z5 && (TextUtils.isEmpty(((ActionMenuItemView) childAt).getText()) ^ true);
                int i26 = c8471x22.a ? 1 : i16;
                C8471x2 c8471x23 = (C8471x2) childAt.getLayoutParams();
                i10 = i14;
                i11 = paddingBottom;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z5 ? (ActionMenuItemView) childAt : null;
                boolean z6 = actionMenuItemView != null && (TextUtils.isEmpty(actionMenuItemView.getText()) ^ true);
                if (i26 <= 0 || (z6 && i26 < 2)) {
                    i12 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i26 * i18, Integer.MIN_VALUE), makeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i12 = measuredWidth / i18;
                    if (measuredWidth % i18 != 0) {
                        i12++;
                    }
                    if (z6 && i12 < 2) {
                        i12 = 2;
                    }
                }
                c8471x23.d = !c8471x23.a && z6;
                c8471x23.b = i12;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i12 * i18, 1073741824), makeMeasureSpec);
                i20 = Math.max(i20, i12);
                if (c8471x22.d) {
                    i22++;
                }
                if (c8471x22.a) {
                    z4 = true;
                }
                i16 -= i12;
                i23 = Math.max(i23, childAt.getMeasuredHeight());
                if (i12 == 1) {
                    j |= 1 << i21;
                }
                i19 = i25;
            }
            i21++;
            size3 = i24;
            paddingBottom = i11;
            i14 = i10;
        }
        int i27 = i14;
        int i28 = size3;
        int i29 = i23;
        boolean z7 = z4 && i19 == 2;
        boolean z8 = false;
        while (i22 > 0 && i16 > 0) {
            int i30 = Reader.READ_DONE;
            int i31 = 0;
            int i32 = 0;
            long j2 = 0;
            while (i32 < childCount2) {
                int i33 = i29;
                C8471x2 c8471x24 = (C8471x2) getChildAt(i32).getLayoutParams();
                boolean z9 = z8;
                if (c8471x24.d) {
                    int i34 = c8471x24.b;
                    if (i34 < i30) {
                        j2 = 1 << i32;
                        i30 = i34;
                        i31 = 1;
                    } else if (i34 == i30) {
                        i31++;
                        j2 |= 1 << i32;
                    }
                }
                i32++;
                z8 = z9;
                i29 = i33;
            }
            i5 = i29;
            z = z8;
            j |= j2;
            if (i31 > i16) {
                i4 = mode;
                break;
            }
            int i35 = i30 + 1;
            int i36 = 0;
            while (i36 < childCount2) {
                View childAt2 = getChildAt(i36);
                C8471x2 c8471x25 = (C8471x2) childAt2.getLayoutParams();
                int i37 = mode;
                int i38 = childMeasureSpec;
                int i39 = childCount2;
                long j3 = 1 << i36;
                if ((j2 & j3) != 0) {
                    if (z7 && c8471x25.e) {
                        r1 = 1;
                        r1 = 1;
                        if (i16 == 1) {
                            childAt2.setPadding(i3 + i18, 0, i3, 0);
                        }
                    } else {
                        r1 = 1;
                    }
                    c8471x25.b += r1;
                    c8471x25.f = r1;
                    i16--;
                } else if (c8471x25.b == i35) {
                    j |= j3;
                }
                i36++;
                childMeasureSpec = i38;
                mode = i37;
                childCount2 = i39;
            }
            i29 = i5;
            z8 = true;
        }
        i4 = mode;
        i5 = i29;
        z = z8;
        int i40 = childMeasureSpec;
        int i41 = childCount2;
        boolean z10 = !z4 && i19 == 1;
        if (i16 <= 0 || j == 0 || (i16 >= i19 - 1 && !z10 && i20 <= 1)) {
            i6 = i41;
        } else {
            float bitCount = Long.bitCount(j);
            if (!z10) {
                if ((j & 1) != 0 && !((C8471x2) getChildAt(0).getLayoutParams()).e) {
                    bitCount -= 0.5f;
                }
                int i42 = i41 - 1;
                if ((j & (1 << i42)) != 0 && !((C8471x2) getChildAt(i42).getLayoutParams()).e) {
                    bitCount -= 0.5f;
                }
            }
            int i43 = bitCount > 0.0f ? (int) ((i16 * i18) / bitCount) : 0;
            i6 = i41;
            for (int i44 = 0; i44 < i6; i44++) {
                if ((j & (1 << i44)) != 0) {
                    View childAt3 = getChildAt(i44);
                    C8471x2 c8471x26 = (C8471x2) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c8471x26.c = i43;
                        c8471x26.f = true;
                        if (i44 == 0 && !c8471x26.e) {
                            ((LinearLayout.LayoutParams) c8471x26).leftMargin = (-i43) / 2;
                        }
                        z = true;
                    } else if (c8471x26.a) {
                        c8471x26.c = i43;
                        c8471x26.f = true;
                        ((LinearLayout.LayoutParams) c8471x26).rightMargin = (-i43) / 2;
                        z = true;
                    } else {
                        if (i44 != 0) {
                            ((LinearLayout.LayoutParams) c8471x26).leftMargin = i43 / 2;
                        }
                        if (i44 != i6 - 1) {
                            ((LinearLayout.LayoutParams) c8471x26).rightMargin = i43 / 2;
                        }
                    }
                }
            }
        }
        if (z) {
            int i45 = 0;
            while (i45 < i6) {
                View childAt4 = getChildAt(i45);
                C8471x2 c8471x27 = (C8471x2) childAt4.getLayoutParams();
                if (c8471x27.f) {
                    i9 = i40;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c8471x27.b * i18) + c8471x27.c, 1073741824), i9);
                } else {
                    i9 = i40;
                }
                i45++;
                i40 = i9;
            }
        }
        if (i4 != 1073741824) {
            i8 = i27;
            i7 = i5;
        } else {
            i7 = i28;
            i8 = i27;
        }
        setMeasuredDimension(i8, i7);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.i0.c0 = z;
    }

    public void setOnMenuItemClickListener(InterfaceC8721y2 interfaceC8721y2) {
        this.p0 = interfaceC8721y2;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C7971v2 c7971v2 = this.i0;
        C7721u2 c7721u2 = c7971v2.U;
        if (c7721u2 != null) {
            c7721u2.setImageDrawable(drawable);
        } else {
            c7971v2.W = true;
            c7971v2.V = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
    }

    public void setPopupTheme(int i) {
        if (this.h0 != i) {
            this.h0 = i;
            if (i == 0) {
                this.g0 = getContext();
            } else {
                this.g0 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(C7971v2 c7971v2) {
        this.i0 = c7971v2;
        c7971v2.T = this;
        this.f0 = c7971v2.P;
    }

    @Override // defpackage.QI0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }
}
