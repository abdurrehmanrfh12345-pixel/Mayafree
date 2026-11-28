package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.input.nestedscroll.a;
import com.getmaya.android.R;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* renamed from: Fc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0530Fc extends ViewGroup implements InterfaceC2519Yf1, BO, InterfaceC2659Zo1 {
    public final C1583Pf1 N;
    public final View O;
    public final InterfaceC1723Qo1 P;
    public InterfaceC0439Ef0 Q;
    public boolean R;
    public InterfaceC0439Ef0 S;
    public InterfaceC0439Ef0 T;
    public InterfaceC0216Cb1 U;
    public InterfaceC0543Ff0 V;
    public PW W;
    public InterfaceC0543Ff0 a0;
    public InterfaceC9036zI0 b0;
    public InterfaceC7057rN1 c0;
    public final C0426Ec d0;
    public final C0426Ec e0;
    public InterfaceC0543Ff0 f0;
    public final int[] g0;
    public int h0;
    public int i0;
    public final C9159zn j0;
    public boolean k0;
    public final UD0 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [zn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4, types: [Ff0, java.lang.Object, SJ1] */
    public AbstractC0530Fc(Context context, VO vo, int i, C1583Pf1 c1583Pf1, View view, InterfaceC1723Qo1 interfaceC1723Qo1) {
        super(context);
        int i2 = 2;
        int i3 = 1;
        int i4 = 0;
        this.N = c1583Pf1;
        this.O = view;
        this.P = interfaceC1723Qo1;
        if (vo != null) {
            LinkedHashMap linkedHashMap = AbstractC9022zE2.a;
            setTag(R.id.androidx_compose_ui_view_composition_context, vo);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        this.Q = C7711u.m0;
        this.S = C7711u.l0;
        this.T = C7711u.k0;
        C9113zb1 c9113zb1 = C9113zb1.b;
        this.U = c9113zb1;
        this.W = AbstractC6793qJ2.a();
        C6445ov2 c6445ov2 = (C6445ov2) this;
        this.d0 = new C0426Ec(c6445ov2, i3);
        this.e0 = new C0426Ec(c6445ov2, i4);
        this.g0 = new int[2];
        this.h0 = Integer.MIN_VALUE;
        this.i0 = Integer.MIN_VALUE;
        this.j0 = new Object();
        UD0 ud0 = new UD0(3, 0, false);
        ud0.W = this;
        InterfaceC0216Cb1 b = AbstractC6832qT1.b(a.a(c9113zb1, AbstractC7204ry0.c, c1583Pf1), true, C2085Ub.S);
        SA1 sa1 = new SA1();
        sa1.b = new C0010Ac(c6445ov2, i3);
        ?? obj = new Object();
        SJ1 sj1 = sa1.c;
        if (sj1 != null) {
            sj1.N = null;
        }
        sa1.c = obj;
        obj.N = sa1;
        setOnRequestDisallowInterceptTouchEvent$ui_release(obj);
        InterfaceC0216Cb1 d = androidx.compose.ui.layout.a.d(androidx.compose.ui.draw.a.a(b.k(sa1), new A1(c6445ov2, ud0, c6445ov2, i2)), new C9115zc(c6445ov2, ud0, i2));
        ud0.b0(this.U.k(d));
        this.V = new C1(11, ud0, d);
        ud0.X(this.W);
        this.a0 = new I(ud0, 8);
        ud0.q0 = new C9115zc(c6445ov2, ud0, i4);
        ud0.r0 = new C0010Ac(c6445ov2, i4);
        ud0.a0(new C0114Bc(c6445ov2, ud0));
        this.l0 = ud0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2914ap1 getSnapshotObserver() {
        if (isAttachedToWindow()) {
            return ((C4105fa) this.P).getSnapshotObserver();
        }
        EX2.e("Expected AndroidViewHolder to be attached when observing reads.");
        throw null;
    }

    public static final int k(AbstractC0530Fc abstractC0530Fc, int i, int i2, int i3) {
        abstractC0530Fc.getClass();
        return (i3 >= 0 || i == i2) ? View.MeasureSpec.makeMeasureSpec(BU2.l(i3, i, i2), 1073741824) : (i3 != -2 || i2 == Integer.MAX_VALUE) ? (i3 != -1 || i2 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i2, 1073741824) : View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
    }

    @Override // defpackage.InterfaceC2659Zo1
    public final boolean C() {
        return isAttachedToWindow();
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final void a(View view, View view2, int i, int i2) {
        C9159zn c9159zn = this.j0;
        if (i2 == 1) {
            c9159zn.b = i;
        } else {
            c9159zn.a = i;
        }
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final void b(View view, int i) {
        C9159zn c9159zn = this.j0;
        if (i == 1) {
            c9159zn.b = 0;
        } else {
            c9159zn.a = 0;
        }
    }

    @Override // defpackage.BO
    public final void c() {
        View view = this.O;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.S.a();
        }
    }

    @Override // defpackage.BO
    public final void d() {
        this.T.a();
    }

    @Override // defpackage.BO
    public final void e() {
        this.S.a();
        removeAllViewsInLayout();
    }

    @Override // defpackage.InterfaceC2519Yf1
    public final void f(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.O.isNestedScrollingEnabled()) {
            float f = i;
            float f2 = -1;
            long a = HO2.a(f * f2, i2 * f2);
            long a2 = HO2.a(i3 * f2, i4 * f2);
            int i6 = i5 == 0 ? 1 : 2;
            C1895Sf1 c1895Sf1 = this.N.a;
            C1895Sf1 c1895Sf12 = null;
            if (c1895Sf1 != null && c1895Sf1.Z) {
                c1895Sf12 = (C1895Sf1) RP2.c(c1895Sf1);
            }
            C1895Sf1 c1895Sf13 = c1895Sf12;
            long Q = c1895Sf13 != null ? c1895Sf13.Q(i6, a, a2) : 0L;
            iArr[0] = KN2.a(C7891ui1.e(Q));
            iArr[1] = KN2.a(C7891ui1.f(Q));
        }
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final void g(View view, int i, int i2, int i3, int i4, int i5) {
        if (this.O.isNestedScrollingEnabled()) {
            float f = i;
            float f2 = -1;
            long a = HO2.a(f * f2, i2 * f2);
            long a2 = HO2.a(i3 * f2, i4 * f2);
            int i6 = i5 == 0 ? 1 : 2;
            C1895Sf1 c1895Sf1 = this.N.a;
            C1895Sf1 c1895Sf12 = null;
            if (c1895Sf1 != null && c1895Sf1.Z) {
                c1895Sf12 = (C1895Sf1) RP2.c(c1895Sf1);
            }
            C1895Sf1 c1895Sf13 = c1895Sf12;
            if (c1895Sf13 != null) {
                c1895Sf13.Q(i6, a, a2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.g0;
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.op(i, iArr[1], getWidth() + i, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final PW getDensity() {
        return this.W;
    }

    public final View getInteropView() {
        return this.O;
    }

    public final UD0 getLayoutNode() {
        return this.l0;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.O.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final InterfaceC9036zI0 getLifecycleOwner() {
        return this.b0;
    }

    public final InterfaceC0216Cb1 getModifier() {
        return this.U;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C9159zn c9159zn = this.j0;
        return c9159zn.b | c9159zn.a;
    }

    public final InterfaceC0543Ff0 getOnDensityChanged$ui_release() {
        return this.a0;
    }

    public final InterfaceC0543Ff0 getOnModifierChanged$ui_release() {
        return this.V;
    }

    public final InterfaceC0543Ff0 getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.f0;
    }

    public final InterfaceC0439Ef0 getRelease() {
        return this.T;
    }

    public final InterfaceC0439Ef0 getReset() {
        return this.S;
    }

    public final InterfaceC7057rN1 getSavedStateRegistryOwner() {
        return this.c0;
    }

    public final InterfaceC0439Ef0 getUpdate() {
        return this.Q;
    }

    public final View getView() {
        return this.O;
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final void h(int i, int i2, int i3, int[] iArr) {
        if (this.O.isNestedScrollingEnabled()) {
            float f = -1;
            long a = HO2.a(i * f, i2 * f);
            int i4 = i3 == 0 ? 1 : 2;
            C1895Sf1 c1895Sf1 = this.N.a;
            C1895Sf1 c1895Sf12 = null;
            if (c1895Sf1 != null && c1895Sf1.Z) {
                c1895Sf12 = (C1895Sf1) RP2.c(c1895Sf1);
            }
            long s0 = c1895Sf12 != null ? c1895Sf12.s0(i4, a) : 0L;
            iArr[0] = KN2.a(C7891ui1.e(s0));
            iArr[1] = KN2.a(C7891ui1.f(s0));
        }
    }

    @Override // defpackage.InterfaceC2415Xf1
    public final boolean i(View view, View view2, int i, int i2) {
        return ((i & 2) == 0 && (i & 1) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.k0) {
            this.l0.y();
            return null;
        }
        this.O.postOnAnimation(new RunnableC3604da(this.e0, 1));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.O.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d0.a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.k0) {
            this.l0.y();
        } else {
            this.O.postOnAnimation(new RunnableC3604da(this.e0, 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0087 A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:4:0x000e, B:6:0x0016, B:9:0x007a, B:12:0x0084, B:14:0x0087, B:16:0x0097, B:18:0x008c, B:22:0x0029, B:25:0x0035, B:27:0x004a, B:29:0x0056, B:31:0x0060, B:33:0x006d, B:39:0x0075, B:42:0x009b), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        C7986v52 c7986v52 = getSnapshotObserver().a;
        synchronized (c7986v52.f) {
            try {
                C2199Vd1 c2199Vd1 = c7986v52.f;
                int i2 = c2199Vd1.P;
                int i3 = 0;
                int i4 = 0;
                while (i3 < i2) {
                    C7736u52 c7736u52 = (C7736u52) c2199Vd1.N[i3];
                    C8871yd1 c8871yd1 = (C8871yd1) c7736u52.f.g(this);
                    if (c8871yd1 != null) {
                        Object[] objArr = c8871yd1.b;
                        int[] iArr = c8871yd1.c;
                        long[] jArr = c8871yd1.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i5 = 0;
                            while (true) {
                                long j = jArr[i5];
                                i = i3;
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i6 = 8;
                                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        if ((j & 255) < 128) {
                                            int i9 = (i5 << 3) + i8;
                                            Object obj = objArr[i9];
                                            int i10 = iArr[i9];
                                            c7736u52.d(this, obj);
                                            i6 = 8;
                                        }
                                        j >>= i6;
                                    }
                                    if (i7 != i6) {
                                        break;
                                    }
                                }
                                if (i5 == length) {
                                    break;
                                }
                                i5++;
                                i3 = i;
                            }
                            if (!(!(c7736u52.f.e == 0))) {
                                i4++;
                            } else if (i4 > 0) {
                                Object[] objArr2 = c2199Vd1.N;
                                objArr2[i - i4] = objArr2[i];
                            }
                            i3 = i + 1;
                        }
                    }
                    i = i3;
                    if (!(!(c7736u52.f.e == 0))) {
                    }
                    i3 = i + 1;
                }
                int i11 = i2 - i4;
                Arrays.fill(c2199Vd1.N, i11, i2, (Object) null);
                c2199Vd1.P = i11;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.O.layout(0, 0, i3 - i, i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View view = this.O;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.h0 = i;
        this.i0 = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.O.isNestedScrollingEnabled()) {
            return false;
        }
        KX2.d(this.N.c(), null, 0, new C0218Cc(z, this, AbstractC8824yR2.d(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.O.isNestedScrollingEnabled()) {
            return false;
        }
        KX2.d(this.N.c(), null, 0, new C0322Dc(this, AbstractC8824yR2.d(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.f0;
        if (interfaceC0543Ff0 != null) {
            interfaceC0543Ff0.l(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(PW pw) {
        if (pw != this.W) {
            this.W = pw;
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.a0;
            if (interfaceC0543Ff0 != null) {
                interfaceC0543Ff0.l(pw);
            }
        }
    }

    public final void setLifecycleOwner(InterfaceC9036zI0 interfaceC9036zI0) {
        if (interfaceC9036zI0 != this.b0) {
            this.b0 = interfaceC9036zI0;
            AbstractC6829qS2.e(this, interfaceC9036zI0);
        }
    }

    public final void setModifier(InterfaceC0216Cb1 interfaceC0216Cb1) {
        if (interfaceC0216Cb1 != this.U) {
            this.U = interfaceC0216Cb1;
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.V;
            if (interfaceC0543Ff0 != null) {
                interfaceC0543Ff0.l(interfaceC0216Cb1);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a0 = interfaceC0543Ff0;
    }

    public final void setOnModifierChanged$ui_release(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.V = interfaceC0543Ff0;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.f0 = interfaceC0543Ff0;
    }

    public final void setRelease(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.T = interfaceC0439Ef0;
    }

    public final void setReset(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.S = interfaceC0439Ef0;
    }

    public final void setSavedStateRegistryOwner(InterfaceC7057rN1 interfaceC7057rN1) {
        if (interfaceC7057rN1 != this.c0) {
            this.c0 = interfaceC7057rN1;
            AbstractC7578tS2.h(this, interfaceC7057rN1);
        }
    }

    public final void setUpdate(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.Q = interfaceC0439Ef0;
        this.R = true;
        this.d0.a();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
