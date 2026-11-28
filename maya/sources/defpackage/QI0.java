package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public abstract class QI0 extends ViewGroup {
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public float T;
    public boolean U;
    public int[] V;
    public int[] W;
    public Drawable a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;

    public QI0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.N = true;
        this.O = -1;
        this.P = 0;
        this.R = 8388659;
        int[] iArr = AbstractC8521xE1.j;
        C0556Fi1 r = C0556Fi1.r(context, attributeSet, iArr, i, 0);
        AbstractC3941ev2.c(this, context, iArr, attributeSet, (TypedArray) r.P, i);
        TypedArray typedArray = (TypedArray) r.P;
        int i2 = typedArray.getInt(1, -1);
        if (i2 >= 0) {
            setOrientation(i2);
        }
        int i3 = typedArray.getInt(0, -1);
        if (i3 >= 0) {
            setGravity(i3);
        }
        boolean z = typedArray.getBoolean(2, true);
        if (!z) {
            setBaselineAligned(z);
        }
        this.T = typedArray.getFloat(4, -1.0f);
        this.O = typedArray.getInt(3, -1);
        this.U = typedArray.getBoolean(7, false);
        setDividerDrawable(r.k(5));
        this.d0 = typedArray.getInt(8, 0);
        this.e0 = typedArray.getDimensionPixelSize(6, 0);
        r.v();
    }

    public final void b(Canvas canvas, int i) {
        this.a0.setBounds(getPaddingLeft() + this.e0, i, (getWidth() - getPaddingRight()) - this.e0, this.c0 + i);
        this.a0.draw(canvas);
    }

    public final void c(Canvas canvas, int i) {
        this.a0.setBounds(i, getPaddingTop() + this.e0, this.b0 + i, (getHeight() - getPaddingBottom()) - this.e0);
        this.a0.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof PI0;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [PI0, android.widget.LinearLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r0v3, types: [PI0, android.widget.LinearLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public PI0 generateDefaultLayoutParams() {
        int i = this.Q;
        if (i == 0) {
            return new LinearLayout.LayoutParams(-2, -2);
        }
        if (i == 1) {
            return new LinearLayout.LayoutParams(-1, -2);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [PI0, android.widget.LinearLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public PI0 generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [PI0, android.widget.LinearLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public PI0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LinearLayout.LayoutParams(layoutParams);
    }

    public final boolean g(int i) {
        if (i == 0) {
            return (this.d0 & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.d0 & 4) != 0;
        }
        if ((this.d0 & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.O < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.O;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.O == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int i3 = this.P;
        if (this.Q == 1 && (i = this.R & 112) != 48) {
            if (i == 16) {
                i3 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.S) / 2;
            } else if (i == 80) {
                i3 = ((getBottom() - getTop()) - getPaddingBottom()) - this.S;
            }
        }
        return i3 + ((LinearLayout.LayoutParams) ((PI0) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.O;
    }

    public Drawable getDividerDrawable() {
        return this.a0;
    }

    public int getDividerPadding() {
        return this.e0;
    }

    public int getDividerWidth() {
        return this.b0;
    }

    public int getGravity() {
        return this.R;
    }

    public int getOrientation() {
        return this.Q;
    }

    public int getShowDividers() {
        return this.d0;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.T;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i;
        if (this.a0 == null) {
            return;
        }
        int i2 = 0;
        if (this.Q == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i2 < virtualChildCount) {
                View childAt = getChildAt(i2);
                if (childAt != null && childAt.getVisibility() != 8 && g(i2)) {
                    b(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((PI0) childAt.getLayoutParams())).topMargin) - this.c0);
                }
                i2++;
            }
            if (g(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                b(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.c0 : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((PI0) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean a = AbstractC1752Qv2.a(this);
        while (i2 < virtualChildCount2) {
            View childAt3 = getChildAt(i2);
            if (childAt3 != null && childAt3.getVisibility() != 8 && g(i2)) {
                PI0 pi0 = (PI0) childAt3.getLayoutParams();
                c(canvas, a ? childAt3.getRight() + ((LinearLayout.LayoutParams) pi0).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) pi0).leftMargin) - this.b0);
            }
            i2++;
        }
        if (g(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                PI0 pi02 = (PI0) childAt4.getLayoutParams();
                if (a) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) pi02).leftMargin;
                    i = this.b0;
                    right = left - i;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) pi02).rightMargin;
                }
            } else if (a) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i = this.b0;
                right = left - i;
            }
            c(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018c  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = 8;
        if (this.Q == 1) {
            int paddingLeft = getPaddingLeft();
            int i20 = i3 - i;
            int paddingRight = i20 - getPaddingRight();
            int paddingRight2 = (i20 - paddingLeft) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i21 = this.R;
            int i22 = i21 & 112;
            int i23 = 8388615 & i21;
            int paddingTop = i22 != 16 ? i22 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.S : getPaddingTop() + (((i4 - i2) - this.S) / 2);
            int i24 = 0;
            while (i24 < virtualChildCount) {
                View childAt = getChildAt(i24);
                if (childAt != null && childAt.getVisibility() != i19) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    PI0 pi0 = (PI0) childAt.getLayoutParams();
                    int i25 = ((LinearLayout.LayoutParams) pi0).gravity;
                    if (i25 < 0) {
                        i25 = i23;
                    }
                    Field field = AbstractC3941ev2.a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i25, getLayoutDirection()) & 7;
                    if (absoluteGravity == 1) {
                        i16 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) pi0).leftMargin;
                        i17 = ((LinearLayout.LayoutParams) pi0).rightMargin;
                    } else if (absoluteGravity != 5) {
                        i18 = ((LinearLayout.LayoutParams) pi0).leftMargin + paddingLeft;
                        if (g(i24)) {
                            paddingTop += this.c0;
                        }
                        int i26 = paddingTop + ((LinearLayout.LayoutParams) pi0).topMargin;
                        childAt.layout(i18, i26, measuredWidth + i18, i26 + measuredHeight);
                        paddingTop = measuredHeight + ((LinearLayout.LayoutParams) pi0).bottomMargin + i26;
                    } else {
                        i16 = paddingRight - measuredWidth;
                        i17 = ((LinearLayout.LayoutParams) pi0).rightMargin;
                    }
                    i18 = i16 - i17;
                    if (g(i24)) {
                    }
                    int i262 = paddingTop + ((LinearLayout.LayoutParams) pi0).topMargin;
                    childAt.layout(i18, i262, measuredWidth + i18, i262 + measuredHeight);
                    paddingTop = measuredHeight + ((LinearLayout.LayoutParams) pi0).bottomMargin + i262;
                }
                i24++;
                i19 = 8;
            }
            return;
        }
        boolean a = AbstractC1752Qv2.a(this);
        int paddingTop2 = getPaddingTop();
        int i27 = i4 - i2;
        int paddingBottom = i27 - getPaddingBottom();
        int paddingBottom2 = (i27 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i28 = this.R;
        int i29 = 8388615 & i28;
        int i30 = i28 & 112;
        boolean z2 = this.N;
        int[] iArr = this.V;
        int[] iArr2 = this.W;
        Field field2 = AbstractC3941ev2.a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i29, getLayoutDirection());
        int paddingLeft2 = absoluteGravity2 != 1 ? absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.S : getPaddingLeft() + (((i3 - i) - this.S) / 2);
        if (a) {
            i6 = virtualChildCount2 - 1;
            i5 = -1;
        } else {
            i5 = 1;
            i6 = 0;
        }
        int i31 = 0;
        while (i31 < virtualChildCount2) {
            int i32 = (i5 * i31) + i6;
            View childAt2 = getChildAt(i32);
            if (childAt2 == null) {
                i7 = i6;
                i8 = i5;
                i9 = virtualChildCount2;
                i10 = i30;
                i11 = 1;
            } else {
                i7 = i6;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    PI0 pi02 = (PI0) childAt2.getLayoutParams();
                    i8 = i5;
                    if (z2) {
                        i9 = virtualChildCount2;
                        if (((LinearLayout.LayoutParams) pi02).height != -1) {
                            i12 = childAt2.getBaseline();
                            i13 = ((LinearLayout.LayoutParams) pi02).gravity;
                            if (i13 < 0) {
                                i13 = i30;
                            }
                            i14 = i13 & 112;
                            i10 = i30;
                            if (i14 != 16) {
                                i15 = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) pi02).topMargin) - ((LinearLayout.LayoutParams) pi02).bottomMargin;
                            } else if (i14 == 48) {
                                i15 = ((LinearLayout.LayoutParams) pi02).topMargin + paddingTop2;
                                if (i12 != -1) {
                                    i15 = (iArr[1] - i12) + i15;
                                }
                            } else if (i14 != 80) {
                                i15 = paddingTop2;
                            } else {
                                i15 = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) pi02).bottomMargin;
                                if (i12 != -1) {
                                    i15 -= iArr2[2] - (childAt2.getMeasuredHeight() - i12);
                                }
                            }
                            if (g(i32)) {
                                paddingLeft2 += this.b0;
                            }
                            int i33 = paddingLeft2 + ((LinearLayout.LayoutParams) pi02).leftMargin;
                            childAt2.layout(i33, i15, i33 + measuredWidth2, i15 + measuredHeight2);
                            paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) pi02).rightMargin + i33;
                        }
                    } else {
                        i9 = virtualChildCount2;
                    }
                    i12 = -1;
                    i13 = ((LinearLayout.LayoutParams) pi02).gravity;
                    if (i13 < 0) {
                    }
                    i14 = i13 & 112;
                    i10 = i30;
                    if (i14 != 16) {
                    }
                    if (g(i32)) {
                    }
                    int i332 = paddingLeft2 + ((LinearLayout.LayoutParams) pi02).leftMargin;
                    childAt2.layout(i332, i15, i332 + measuredWidth2, i15 + measuredHeight2);
                    paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) pi02).rightMargin + i332;
                } else {
                    i8 = i5;
                    i9 = virtualChildCount2;
                    i10 = i30;
                }
                i11 = 1;
            }
            i31 += i11;
            i6 = i7;
            i5 = i8;
            virtualChildCount2 = i9;
            i30 = i10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x02e0, code lost:
    
        if (((android.widget.LinearLayout.LayoutParams) r13).width == (-1)) goto L148;
     */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:352:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x06b4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        char c;
        int i3;
        int max;
        float f;
        int i4;
        int i5;
        int i6;
        int i7;
        char c2;
        int i8;
        int i9;
        int i10;
        int i11;
        float f2;
        int i12;
        int i13;
        boolean z;
        int baseline;
        int i14;
        int i15;
        float f3;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z2;
        boolean z3;
        PI0 pi0;
        boolean z4;
        int i21;
        boolean z5;
        int i22;
        int i23;
        int baseline2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        boolean z6;
        PI0 pi02;
        boolean z7;
        int i33;
        boolean z8;
        int max2;
        int i34 = -2;
        int i35 = 1073741824;
        int i36 = 8;
        int i37 = Integer.MIN_VALUE;
        float f4 = 0.0f;
        boolean z9 = true;
        if (this.Q == 1) {
            this.S = 0;
            int virtualChildCount = getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int i38 = this.O;
            boolean z10 = this.U;
            boolean z11 = true;
            int i39 = 0;
            int i40 = 0;
            int i41 = 0;
            boolean z12 = false;
            int i42 = 0;
            int i43 = 0;
            int i44 = 0;
            boolean z13 = false;
            float f5 = 0.0f;
            while (i39 < virtualChildCount) {
                View childAt = getChildAt(i39);
                if (childAt == null) {
                    this.S = this.S;
                } else if (childAt.getVisibility() != i36) {
                    if (g(i39)) {
                        this.S += this.c0;
                    }
                    PI0 pi03 = (PI0) childAt.getLayoutParams();
                    float f6 = ((LinearLayout.LayoutParams) pi03).weight;
                    f5 += f6;
                    if (mode2 == i35 && ((LinearLayout.LayoutParams) pi03).height == 0 && f6 > f4) {
                        int i45 = this.S;
                        this.S = Math.max(i45, ((LinearLayout.LayoutParams) pi03).topMargin + i45 + ((LinearLayout.LayoutParams) pi03).bottomMargin);
                        i29 = i38;
                        i30 = mode2;
                        i31 = mode;
                        i32 = virtualChildCount;
                        pi02 = pi03;
                        z7 = true;
                        z6 = true;
                    } else {
                        if (((LinearLayout.LayoutParams) pi03).height != 0 || f6 <= f4) {
                            i28 = i37;
                        } else {
                            ((LinearLayout.LayoutParams) pi03).height = i34;
                            i28 = 0;
                        }
                        int i46 = f5 == f4 ? this.S : 0;
                        i29 = i38;
                        i30 = mode2;
                        i31 = mode;
                        i32 = virtualChildCount;
                        z6 = true;
                        pi02 = pi03;
                        measureChildWithMargins(childAt, i, 0, i2, i46);
                        if (i28 != i37) {
                            ((LinearLayout.LayoutParams) pi02).height = i28;
                        }
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i47 = this.S;
                        this.S = Math.max(i47, i47 + measuredHeight + ((LinearLayout.LayoutParams) pi02).topMargin + ((LinearLayout.LayoutParams) pi02).bottomMargin);
                        int i48 = i42;
                        if (z10) {
                            i42 = Math.max(measuredHeight, i48);
                        }
                        z7 = z12;
                    }
                    if (i29 >= 0 && i29 == i39 + 1) {
                        this.P = this.S;
                    }
                    if (i39 < i29 && ((LinearLayout.LayoutParams) pi02).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    i33 = i31;
                    if (i33 == 1073741824 || ((LinearLayout.LayoutParams) pi02).width != -1) {
                        z8 = false;
                    } else {
                        z8 = z6;
                        z13 = z8;
                    }
                    int i49 = ((LinearLayout.LayoutParams) pi02).leftMargin + ((LinearLayout.LayoutParams) pi02).rightMargin;
                    int measuredWidth = childAt.getMeasuredWidth() + i49;
                    max2 = Math.max(i43, measuredWidth);
                    int combineMeasuredStates = View.combineMeasuredStates(i44, childAt.getMeasuredState());
                    boolean z14 = (z11 && ((LinearLayout.LayoutParams) pi02).width == -1) ? z6 : false;
                    if (((LinearLayout.LayoutParams) pi02).weight > 0.0f) {
                        if (!z8) {
                            i49 = measuredWidth;
                        }
                        i41 = Math.max(i41, i49);
                    } else {
                        int i50 = i41;
                        if (!z8) {
                            i49 = measuredWidth;
                        }
                        i40 = Math.max(i40, i49);
                        i41 = i50;
                    }
                    z12 = z7;
                    i44 = combineMeasuredStates;
                    z11 = z14;
                    i39++;
                    mode = i33;
                    i43 = max2;
                    i38 = i29;
                    z9 = z6;
                    mode2 = i30;
                    virtualChildCount = i32;
                    i34 = -2;
                    i35 = 1073741824;
                    i36 = 8;
                    i37 = Integer.MIN_VALUE;
                    f4 = 0.0f;
                }
                i29 = i38;
                i30 = mode2;
                i33 = mode;
                i32 = virtualChildCount;
                max2 = i43;
                z6 = true;
                i39++;
                mode = i33;
                i43 = max2;
                i38 = i29;
                z9 = z6;
                mode2 = i30;
                virtualChildCount = i32;
                i34 = -2;
                i35 = 1073741824;
                i36 = 8;
                i37 = Integer.MIN_VALUE;
                f4 = 0.0f;
            }
            int i51 = mode2;
            int i52 = mode;
            int i53 = virtualChildCount;
            boolean z15 = z9;
            int i54 = i40;
            int i55 = i41;
            int i56 = i42;
            int i57 = i43;
            int i58 = i44;
            if (this.S > 0 && g(i53)) {
                this.S += this.c0;
            }
            int i59 = i51;
            if (z10 && (i59 == Integer.MIN_VALUE || i59 == 0)) {
                this.S = 0;
                for (int i60 = 0; i60 < i53; i60++) {
                    View childAt2 = getChildAt(i60);
                    if (childAt2 == null) {
                        this.S = this.S;
                    } else if (childAt2.getVisibility() != 8) {
                        PI0 pi04 = (PI0) childAt2.getLayoutParams();
                        int i61 = this.S;
                        this.S = Math.max(i61, i61 + i56 + ((LinearLayout.LayoutParams) pi04).topMargin + ((LinearLayout.LayoutParams) pi04).bottomMargin);
                    }
                }
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.S;
            this.S = paddingBottom;
            int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, 0);
            int i62 = (16777215 & resolveSizeAndState) - this.S;
            if (z12 || (i62 != 0 && f5 > 0.0f)) {
                float f7 = this.T;
                if (f7 > 0.0f) {
                    f5 = f7;
                }
                this.S = 0;
                int i63 = 0;
                while (i63 < i53) {
                    View childAt3 = getChildAt(i63);
                    if (childAt3.getVisibility() == 8) {
                        i25 = i59;
                    } else {
                        PI0 pi05 = (PI0) childAt3.getLayoutParams();
                        float f8 = ((LinearLayout.LayoutParams) pi05).weight;
                        if (f8 > 0.0f) {
                            int i64 = (int) ((i62 * f8) / f5);
                            f5 -= f8;
                            int i65 = i62 - i64;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) pi05).leftMargin + ((LinearLayout.LayoutParams) pi05).rightMargin, ((LinearLayout.LayoutParams) pi05).width);
                            if (((LinearLayout.LayoutParams) pi05).height == 0) {
                                i27 = 1073741824;
                                if (i59 == 1073741824) {
                                    if (i64 <= 0) {
                                        i64 = 0;
                                    }
                                    childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i64, 1073741824));
                                    i58 = View.combineMeasuredStates(i58, childAt3.getMeasuredState() & (-256));
                                    i62 = i65;
                                }
                            } else {
                                i27 = 1073741824;
                            }
                            int measuredHeight2 = childAt3.getMeasuredHeight() + i64;
                            if (measuredHeight2 < 0) {
                                measuredHeight2 = 0;
                            }
                            childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, i27));
                            i58 = View.combineMeasuredStates(i58, childAt3.getMeasuredState() & (-256));
                            i62 = i65;
                        }
                        int i66 = ((LinearLayout.LayoutParams) pi05).leftMargin + ((LinearLayout.LayoutParams) pi05).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + i66;
                        int max3 = Math.max(i57, measuredWidth2);
                        if (i52 != 1073741824) {
                            i25 = i59;
                            i26 = -1;
                        } else {
                            i25 = i59;
                            i26 = -1;
                        }
                        i66 = measuredWidth2;
                        i54 = Math.max(i54, i66);
                        boolean z16 = (z11 && ((LinearLayout.LayoutParams) pi05).width == i26) ? z15 : false;
                        int i67 = this.S;
                        this.S = Math.max(i67, childAt3.getMeasuredHeight() + i67 + ((LinearLayout.LayoutParams) pi05).topMargin + ((LinearLayout.LayoutParams) pi05).bottomMargin);
                        z11 = z16;
                        i57 = max3;
                    }
                    i63++;
                    i59 = i25;
                }
                this.S = getPaddingBottom() + getPaddingTop() + this.S;
            } else {
                i54 = Math.max(i54, i55);
                if (z10 && i59 != 1073741824) {
                    for (int i68 = 0; i68 < i53; i68++) {
                        View childAt4 = getChildAt(i68);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((PI0) childAt4.getLayoutParams())).weight > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i56, 1073741824));
                        }
                    }
                }
            }
            int i69 = i57;
            if (z11 || i52 == 1073741824) {
                i54 = i69;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + i54, getSuggestedMinimumWidth()), i, i58), resolveSizeAndState);
            if (z13) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i70 = 0; i70 < i53; i70++) {
                    View childAt5 = getChildAt(i70);
                    if (childAt5.getVisibility() != 8) {
                        PI0 pi06 = (PI0) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) pi06).width == -1) {
                            int i71 = ((LinearLayout.LayoutParams) pi06).height;
                            ((LinearLayout.LayoutParams) pi06).height = childAt5.getMeasuredHeight();
                            measureChildWithMargins(childAt5, makeMeasureSpec, 0, i2, 0);
                            ((LinearLayout.LayoutParams) pi06).height = i71;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.S = 0;
        int virtualChildCount2 = getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i);
        int mode4 = View.MeasureSpec.getMode(i2);
        if (this.V == null || this.W == null) {
            this.V = new int[4];
            this.W = new int[4];
        }
        int[] iArr = this.V;
        int[] iArr2 = this.W;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z17 = this.N;
        boolean z18 = this.U;
        boolean z19 = mode3 == 1073741824;
        boolean z20 = true;
        int i72 = 0;
        float f9 = 0.0f;
        int i73 = 0;
        int i74 = 0;
        int i75 = 0;
        int i76 = 0;
        int i77 = 0;
        boolean z21 = false;
        boolean z22 = false;
        while (i74 < virtualChildCount2) {
            View childAt6 = getChildAt(i74);
            if (childAt6 == null) {
                this.S = this.S;
                i20 = i74;
                z2 = z18;
                z3 = z17;
            } else {
                int i78 = i72;
                int i79 = i73;
                if (childAt6.getVisibility() == 8) {
                    z3 = z17;
                    i72 = i78;
                    i73 = i79;
                    i20 = i74;
                    z2 = z18;
                } else {
                    if (g(i74)) {
                        this.S += this.b0;
                    }
                    PI0 pi07 = (PI0) childAt6.getLayoutParams();
                    float f10 = ((LinearLayout.LayoutParams) pi07).weight;
                    float f11 = f9 + f10;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) pi07).width == 0 && f10 > 0.0f) {
                        if (z19) {
                            i24 = i74;
                            this.S = ((LinearLayout.LayoutParams) pi07).leftMargin + ((LinearLayout.LayoutParams) pi07).rightMargin + this.S;
                        } else {
                            i24 = i74;
                            int i80 = this.S;
                            this.S = Math.max(i80, ((LinearLayout.LayoutParams) pi07).leftMargin + i80 + ((LinearLayout.LayoutParams) pi07).rightMargin);
                        }
                        if (z17) {
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(makeMeasureSpec2, makeMeasureSpec2);
                            pi0 = pi07;
                            i17 = i78;
                            i18 = i79;
                            i20 = i24;
                            z2 = z18;
                            z3 = z17;
                        } else {
                            pi0 = pi07;
                            i17 = i78;
                            i18 = i79;
                            i20 = i24;
                            i21 = 1073741824;
                            z2 = z18;
                            z3 = z17;
                            z4 = true;
                            if (mode4 == i21 && ((LinearLayout.LayoutParams) pi0).height == -1) {
                                z5 = true;
                                z22 = true;
                            } else {
                                z5 = false;
                            }
                            i22 = ((LinearLayout.LayoutParams) pi0).topMargin + ((LinearLayout.LayoutParams) pi0).bottomMargin;
                            int measuredHeight3 = childAt6.getMeasuredHeight() + i22;
                            int combineMeasuredStates2 = View.combineMeasuredStates(i75, childAt6.getMeasuredState());
                            if (z3 || (baseline2 = childAt6.getBaseline()) == -1) {
                                i23 = i22;
                            } else {
                                int i81 = ((LinearLayout.LayoutParams) pi0).gravity;
                                if (i81 < 0) {
                                    i81 = this.R;
                                }
                                int i82 = (((i81 & 112) >> 4) & (-2)) >> 1;
                                i23 = i22;
                                iArr[i82] = Math.max(iArr[i82], baseline2);
                                iArr2[i82] = Math.max(iArr2[i82], measuredHeight3 - baseline2);
                            }
                            int max4 = Math.max(i18, measuredHeight3);
                            boolean z23 = !z20 && ((LinearLayout.LayoutParams) pi0).height == -1;
                            if (((LinearLayout.LayoutParams) pi0).weight <= 0.0f) {
                                if (z5) {
                                    measuredHeight3 = i23;
                                }
                                i77 = Math.max(i77, measuredHeight3);
                                i72 = i17;
                            } else {
                                if (z5) {
                                    measuredHeight3 = i23;
                                }
                                i72 = Math.max(i17, measuredHeight3);
                            }
                            i73 = max4;
                            i75 = combineMeasuredStates2;
                            z21 = z4;
                            z20 = z23;
                            f9 = f11;
                        }
                    } else {
                        int i83 = i74;
                        if (((LinearLayout.LayoutParams) pi07).width == 0) {
                            f3 = 0.0f;
                            if (f10 > 0.0f) {
                                ((LinearLayout.LayoutParams) pi07).width = -2;
                                i16 = 0;
                                i17 = i78;
                                i18 = i79;
                                i19 = i16;
                                i20 = i83;
                                z2 = z18;
                                z3 = z17;
                                measureChildWithMargins(childAt6, i, f11 != f3 ? this.S : 0, i2, 0);
                                if (i19 == Integer.MIN_VALUE) {
                                    pi0 = pi07;
                                    ((LinearLayout.LayoutParams) pi0).width = i19;
                                } else {
                                    pi0 = pi07;
                                }
                                int measuredWidth3 = childAt6.getMeasuredWidth();
                                if (z19) {
                                    int i84 = this.S;
                                    this.S = Math.max(i84, i84 + measuredWidth3 + ((LinearLayout.LayoutParams) pi0).leftMargin + ((LinearLayout.LayoutParams) pi0).rightMargin);
                                } else {
                                    this.S = ((LinearLayout.LayoutParams) pi0).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) pi0).rightMargin + this.S;
                                }
                                if (z2) {
                                    i76 = Math.max(measuredWidth3, i76);
                                }
                            }
                        } else {
                            f3 = 0.0f;
                        }
                        i16 = Integer.MIN_VALUE;
                        i17 = i78;
                        i18 = i79;
                        i19 = i16;
                        i20 = i83;
                        z2 = z18;
                        z3 = z17;
                        measureChildWithMargins(childAt6, i, f11 != f3 ? this.S : 0, i2, 0);
                        if (i19 == Integer.MIN_VALUE) {
                        }
                        int measuredWidth32 = childAt6.getMeasuredWidth();
                        if (z19) {
                        }
                        if (z2) {
                        }
                    }
                    z4 = z21;
                    i21 = 1073741824;
                    if (mode4 == i21) {
                    }
                    z5 = false;
                    i22 = ((LinearLayout.LayoutParams) pi0).topMargin + ((LinearLayout.LayoutParams) pi0).bottomMargin;
                    int measuredHeight32 = childAt6.getMeasuredHeight() + i22;
                    int combineMeasuredStates22 = View.combineMeasuredStates(i75, childAt6.getMeasuredState());
                    if (z3) {
                    }
                    i23 = i22;
                    int max42 = Math.max(i18, measuredHeight32);
                    if (z20) {
                    }
                    if (((LinearLayout.LayoutParams) pi0).weight <= 0.0f) {
                    }
                    i73 = max42;
                    i75 = combineMeasuredStates22;
                    z21 = z4;
                    z20 = z23;
                    f9 = f11;
                }
            }
            i74 = i20 + 1;
            z18 = z2;
            z17 = z3;
        }
        int i85 = i73;
        boolean z24 = z18;
        boolean z25 = z17;
        if (this.S > 0 && g(virtualChildCount2)) {
            this.S += this.b0;
        }
        int i86 = iArr[1];
        if (i86 == -1 && iArr[0] == -1 && iArr[2] == -1) {
            c = 3;
            if (iArr[3] == -1) {
                max = i85;
                i3 = i75;
                if (z24 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
                    this.S = 0;
                    for (i15 = 0; i15 < virtualChildCount2; i15++) {
                        View childAt7 = getChildAt(i15);
                        if (childAt7 == null) {
                            this.S = this.S;
                        } else if (childAt7.getVisibility() != 8) {
                            PI0 pi08 = (PI0) childAt7.getLayoutParams();
                            if (z19) {
                                this.S = ((LinearLayout.LayoutParams) pi08).leftMargin + i76 + ((LinearLayout.LayoutParams) pi08).rightMargin + this.S;
                            } else {
                                int i87 = this.S;
                                this.S = Math.max(i87, i87 + i76 + ((LinearLayout.LayoutParams) pi08).leftMargin + ((LinearLayout.LayoutParams) pi08).rightMargin);
                            }
                        }
                    }
                }
                int paddingRight = getPaddingRight() + getPaddingLeft() + this.S;
                this.S = paddingRight;
                int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, 0);
                int i88 = (16777215 & resolveSizeAndState2) - this.S;
                if (!z21 || (i88 != 0 && f9 > 0.0f)) {
                    f = this.T;
                    if (f > 0.0f) {
                        f9 = f;
                    }
                    iArr[3] = -1;
                    iArr[2] = -1;
                    iArr[1] = -1;
                    iArr[0] = -1;
                    iArr2[3] = -1;
                    iArr2[2] = -1;
                    iArr2[1] = -1;
                    iArr2[0] = -1;
                    this.S = 0;
                    int i89 = i3;
                    max = -1;
                    i4 = 0;
                    while (i4 < virtualChildCount2) {
                        View childAt8 = getChildAt(i4);
                        if (childAt8 == null || childAt8.getVisibility() == 8) {
                            i9 = i88;
                            i10 = virtualChildCount2;
                        } else {
                            PI0 pi09 = (PI0) childAt8.getLayoutParams();
                            float f12 = ((LinearLayout.LayoutParams) pi09).weight;
                            if (f12 > 0.0f) {
                                i10 = virtualChildCount2;
                                int i90 = (int) ((i88 * f12) / f9);
                                float f13 = f9 - f12;
                                int i91 = i88 - i90;
                                int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) pi09).topMargin + ((LinearLayout.LayoutParams) pi09).bottomMargin, ((LinearLayout.LayoutParams) pi09).height);
                                if (((LinearLayout.LayoutParams) pi09).width == 0) {
                                    i14 = 1073741824;
                                    if (mode3 == 1073741824) {
                                        if (i90 <= 0) {
                                            i90 = 0;
                                        }
                                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(i90, 1073741824), childMeasureSpec2);
                                        i89 = View.combineMeasuredStates(i89, childAt8.getMeasuredState() & (-16777216));
                                        f9 = f13;
                                        i11 = i91;
                                    }
                                } else {
                                    i14 = 1073741824;
                                }
                                int measuredWidth4 = childAt8.getMeasuredWidth() + i90;
                                if (measuredWidth4 < 0) {
                                    measuredWidth4 = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i14), childMeasureSpec2);
                                i89 = View.combineMeasuredStates(i89, childAt8.getMeasuredState() & (-16777216));
                                f9 = f13;
                                i11 = i91;
                            } else {
                                i11 = i88;
                                i10 = virtualChildCount2;
                            }
                            if (z19) {
                                f2 = f9;
                                this.S = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) pi09).leftMargin + ((LinearLayout.LayoutParams) pi09).rightMargin + this.S;
                                i12 = i11;
                            } else {
                                f2 = f9;
                                int i92 = this.S;
                                i12 = i11;
                                this.S = Math.max(i92, childAt8.getMeasuredWidth() + i92 + ((LinearLayout.LayoutParams) pi09).leftMargin + ((LinearLayout.LayoutParams) pi09).rightMargin);
                            }
                            boolean z26 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) pi09).height == -1;
                            int i93 = ((LinearLayout.LayoutParams) pi09).topMargin + ((LinearLayout.LayoutParams) pi09).bottomMargin;
                            int measuredHeight4 = childAt8.getMeasuredHeight() + i93;
                            max = Math.max(max, measuredHeight4);
                            if (!z26) {
                                i93 = measuredHeight4;
                            }
                            i72 = Math.max(i72, i93);
                            if (z20) {
                                i13 = -1;
                                if (((LinearLayout.LayoutParams) pi09).height == -1) {
                                    z = true;
                                    if (!z25 && (baseline = childAt8.getBaseline()) != i13) {
                                        int i94 = ((LinearLayout.LayoutParams) pi09).gravity;
                                        if (i94 < 0) {
                                            i94 = this.R;
                                        }
                                        int i95 = (((i94 & 112) >> 4) & (-2)) >> 1;
                                        iArr[i95] = Math.max(iArr[i95], baseline);
                                        iArr2[i95] = Math.max(iArr2[i95], measuredHeight4 - baseline);
                                    }
                                    z20 = z;
                                    i9 = i12;
                                    f9 = f2;
                                }
                            } else {
                                i13 = -1;
                            }
                            z = false;
                            if (!z25) {
                            }
                            z20 = z;
                            i9 = i12;
                            f9 = f2;
                        }
                        i4++;
                        i88 = i9;
                        virtualChildCount2 = i10;
                    }
                    i5 = i2;
                    i6 = virtualChildCount2;
                    this.S = getPaddingRight() + getPaddingLeft() + this.S;
                    i7 = iArr[1];
                    if (i7 != -1 && iArr[0] == -1 && iArr[2] == -1) {
                        c2 = 3;
                        if (iArr[3] == -1) {
                            i8 = 0;
                            i3 = i89;
                        }
                    } else {
                        c2 = 3;
                    }
                    i8 = 0;
                    max = Math.max(max, Math.max(iArr2[c2], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c2], Math.max(iArr[0], Math.max(i7, iArr[2]))));
                    i3 = i89;
                } else {
                    i72 = Math.max(i72, i77);
                    if (z24 && mode3 != 1073741824) {
                        for (int i96 = 0; i96 < virtualChildCount2; i96++) {
                            View childAt9 = getChildAt(i96);
                            if (childAt9 != null && childAt9.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((PI0) childAt9.getLayoutParams())).weight > 0.0f) {
                                childAt9.measure(View.MeasureSpec.makeMeasureSpec(i76, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt9.getMeasuredHeight(), 1073741824));
                            }
                        }
                    }
                    i5 = i2;
                    i6 = virtualChildCount2;
                    i8 = 0;
                }
                if (!z20 || mode4 == 1073741824) {
                    i72 = max;
                }
                setMeasuredDimension((i3 & (-16777216)) | resolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + i72, getSuggestedMinimumHeight()), i5, i3 << 16));
                if (z22) {
                    return;
                }
                int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                int i97 = i6;
                while (i8 < i97) {
                    View childAt10 = getChildAt(i8);
                    if (childAt10.getVisibility() != 8) {
                        PI0 pi010 = (PI0) childAt10.getLayoutParams();
                        if (((LinearLayout.LayoutParams) pi010).height == -1) {
                            int i98 = ((LinearLayout.LayoutParams) pi010).width;
                            ((LinearLayout.LayoutParams) pi010).width = childAt10.getMeasuredWidth();
                            measureChildWithMargins(childAt10, i, 0, makeMeasureSpec3, 0);
                            ((LinearLayout.LayoutParams) pi010).width = i98;
                        }
                    }
                    i8++;
                }
                return;
            }
        } else {
            c = 3;
        }
        i3 = i75;
        max = Math.max(i85, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c], Math.max(iArr[0], Math.max(i86, iArr[2]))));
        if (z24) {
            this.S = 0;
            while (i15 < virtualChildCount2) {
            }
        }
        int paddingRight2 = getPaddingRight() + getPaddingLeft() + this.S;
        this.S = paddingRight2;
        int resolveSizeAndState22 = View.resolveSizeAndState(Math.max(paddingRight2, getSuggestedMinimumWidth()), i, 0);
        int i882 = (16777215 & resolveSizeAndState22) - this.S;
        if (z21) {
        }
        f = this.T;
        if (f > 0.0f) {
        }
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        this.S = 0;
        int i892 = i3;
        max = -1;
        i4 = 0;
        while (i4 < virtualChildCount2) {
        }
        i5 = i2;
        i6 = virtualChildCount2;
        this.S = getPaddingRight() + getPaddingLeft() + this.S;
        i7 = iArr[1];
        if (i7 != -1) {
        }
        c2 = 3;
        i8 = 0;
        max = Math.max(max, Math.max(iArr2[c2], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c2], Math.max(iArr[0], Math.max(i7, iArr[2]))));
        i3 = i892;
        if (!z20) {
        }
        i72 = max;
        setMeasuredDimension((i3 & (-16777216)) | resolveSizeAndState22, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + i72, getSuggestedMinimumHeight()), i5, i3 << 16));
        if (z22) {
        }
    }

    public void setBaselineAligned(boolean z) {
        this.N = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.O = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.a0) {
            return;
        }
        this.a0 = drawable;
        if (drawable != null) {
            this.b0 = drawable.getIntrinsicWidth();
            this.c0 = drawable.getIntrinsicHeight();
        } else {
            this.b0 = 0;
            this.c0 = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.e0 = i;
    }

    public void setGravity(int i) {
        if (this.R != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.R = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.R;
        if ((8388615 & i3) != i2) {
            this.R = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.U = z;
    }

    public void setOrientation(int i) {
        if (this.Q != i) {
            this.Q = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.d0) {
            requestLayout();
        }
        this.d0 = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.R;
        if ((i3 & 112) != i2) {
            this.R = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.T = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
