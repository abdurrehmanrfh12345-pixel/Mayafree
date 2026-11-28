package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.input.key.a;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* renamed from: fa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4105fa extends ViewGroup implements InterfaceC1723Qo1, InterfaceC4302gM1, InterfaceC4258gB1, OV {
    public static Class m1;
    public static Method n1;
    public final int[] A0;
    public final float[] B0;
    public final float[] C0;
    public final float[] D0;
    public long E0;
    public boolean F0;
    public long G0;
    public boolean H0;
    public final C3419cq1 I0;
    public final C2840aX J0;
    public InterfaceC0543Ff0 K0;
    public final N9 L0;
    public final O9 M0;
    public long N;
    public final P9 N0;
    public final boolean O;
    public final C1500Ok2 O0;
    public final WD0 P;
    public final C1292Mk2 P0;
    public final C3419cq1 Q;
    public final AtomicReference Q0;
    public final b R;
    public final BW R0;
    public InterfaceC5580lT S;
    public final C0767Hj0 S0;
    public final ViewOnDragListenerC3960f00 T;
    public final C3419cq1 T0;
    public final ND2 U;
    public int U0;
    public final C4205fz V;
    public final C3419cq1 V0;
    public final UD0 W;
    public final C7447sw1 W0;
    public final C8700xx0 X0;
    public final C0424Eb1 Y0;
    public final C6366oc Z0;
    public final C4105fa a0;
    public MotionEvent a1;
    public final C8331wT1 b0;
    public long b1;
    public final C7357sa c0;
    public final WW c1;
    public ViewOnAttachStateChangeListenerC0522Fa d0;
    public final C2199Vd1 d1;
    public final B9 e0;
    public final RunnableC3353ca e1;
    public final C3858eb f0;
    public final Q9 f1;
    public final C4404gm g0;
    public boolean g1;
    public final ArrayList h0;
    public final C3103ba h1;
    public ArrayList i0;
    public final InterfaceC4687hu i1;
    public boolean j0;
    public boolean j1;
    public boolean k0;
    public final SP1 k1;
    public final C2191Vb1 l0;
    public final Z9 l1;
    public final C7567tQ m0;
    public InterfaceC0543Ff0 n0;
    public final E9 o0;
    public boolean p0;
    public final L9 q0;
    public final C2914ap1 r0;
    public boolean s0;
    public C1154Lc t0;
    public V00 u0;
    public JQ v0;
    public boolean w0;
    public final H61 x0;
    public final C8615xc y0;
    public long z0;

    /* JADX WARN: Type inference failed for: r0v20, types: [B9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Object, tQ] */
    /* JADX WARN: Type inference failed for: r12v0, types: [Bb1, K30] */
    /* JADX WARN: Type inference failed for: r16v0, types: [V9, Rf0] */
    /* JADX WARN: Type inference failed for: r3v14, types: [N9] */
    /* JADX WARN: Type inference failed for: r3v15, types: [O9] */
    /* JADX WARN: Type inference failed for: r3v16, types: [P9] */
    public C4105fa(Context context, InterfaceC5580lT interfaceC5580lT) {
        super(context);
        this.N = 9205357640488583168L;
        this.O = true;
        this.P = new WD0();
        RW a = AS2.a(context);
        C8356wZ2 c8356wZ2 = C8356wZ2.a0;
        this.Q = AbstractC6217o03.g(a, c8356wZ2);
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(abstractC0112Bb1);
        this.R = new b(new U9(1, this, C4105fa.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0, 0), new AbstractC1790Rf0(2, 0, C4105fa.class, this, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z"), new U9(1, this, C4105fa.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0, 1), new T9(0, this, C4105fa.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0, 1), new T9(0, this, C4105fa.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0, 2), new W9(0, 0, C4105fa.class, this, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;"));
        ViewOnDragListenerC3960f00 viewOnDragListenerC3960f00 = new ViewOnDragListenerC3960f00();
        this.S = interfaceC5580lT;
        this.T = viewOnDragListenerC3960f00;
        this.U = new ND2();
        InterfaceC0216Cb1 a2 = a.a(C9113zb1.b, new Y9(this, 0));
        InterfaceC0216Cb1 a3 = androidx.compose.ui.input.rotary.a.a();
        this.V = new C4205fz();
        UD0 ud0 = new UD0(3, 0, false);
        ud0.a0(C4553hM1.c);
        ud0.X(getDensity());
        ud0.b0(emptySemanticsElement.k(a3).k(a2).k(((b) getFocusOwner()).i).k(viewOnDragListenerC3960f00.c));
        this.W = ud0;
        this.a0 = this;
        this.b0 = new C8331wT1(getRoot(), abstractC0112Bb1);
        C7357sa c7357sa = new C7357sa(this);
        this.c0 = c7357sa;
        this.d0 = new ViewOnAttachStateChangeListenerC0522Fa(this, new T9(0, this, AbstractC9107za.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 0));
        ?? obj = new Object();
        this.e0 = obj;
        this.f0 = new C3858eb(this);
        this.g0 = new C4404gm();
        this.h0 = new ArrayList();
        this.l0 = new C2191Vb1();
        UD0 root = getRoot();
        ?? obj2 = new Object();
        obj2.b = root;
        obj2.c = new C4526hF2((C5451kx0) root.j0.c);
        obj2.d = new C0123Be0(18);
        obj2.e = new C8410wn0();
        this.m0 = obj2;
        this.n0 = G1.l0;
        this.o0 = new E9(this, getAutofillTree());
        this.q0 = new L9(context);
        this.r0 = new C2914ap1(new Y9(this, 1));
        this.x0 = new H61(getRoot());
        this.y0 = new C8615xc(ViewConfiguration.get(context));
        this.z0 = MX2.a(Reader.READ_DONE, Reader.READ_DONE);
        this.A0 = new int[]{0, 0};
        float[] a4 = C4329gT0.a();
        this.B0 = a4;
        this.C0 = C4329gT0.a();
        this.D0 = C4329gT0.a();
        this.E0 = -1L;
        this.G0 = 9187343241974906880L;
        this.H0 = true;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.I0 = AbstractC6217o03.g(null, c7562tO2);
        this.J0 = AbstractC6217o03.e(new C3103ba(this, 1));
        this.L0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: N9
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C4105fa.this.G();
            }
        };
        this.M0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: O9
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                C4105fa.this.G();
            }
        };
        this.N0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: P9
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z) {
                C8700xx0 c8700xx0 = C4105fa.this.X0;
                int i = z ? 1 : 2;
                c8700xx0.getClass();
                c8700xx0.a.setValue(new C8200vx0(i));
            }
        };
        C1500Ok2 c1500Ok2 = new C1500Ok2(getView(), this);
        this.O0 = c1500Ok2;
        this.P0 = new C1292Mk2(c1500Ok2);
        this.Q0 = new AtomicReference(null);
        this.R0 = new BW(getTextInputService());
        this.S0 = new C0767Hj0(18);
        this.T0 = AbstractC6217o03.g(H2.b(context), c8356wZ2);
        Configuration configuration = context.getResources().getConfiguration();
        int i = Build.VERSION.SDK_INT;
        this.U0 = i >= 31 ? configuration.fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        HD0 hd0 = HD0.N;
        HD0 hd02 = layoutDirection != 0 ? layoutDirection != 1 ? null : HD0.O : hd0;
        this.V0 = AbstractC6217o03.g(hd02 != null ? hd02 : hd0, c7562tO2);
        this.W0 = new C7447sw1(this);
        this.X0 = new C8700xx0(isInTouchMode() ? 1 : 2);
        this.Y0 = new C0424Eb1(this);
        this.Z0 = new C6366oc(this);
        this.c1 = new WW(19);
        this.d1 = new C2199Vd1(new InterfaceC0439Ef0[16]);
        int i2 = 0;
        this.e1 = new RunnableC3353ca(this, i2);
        this.f1 = new Q9(this, i2);
        this.h1 = new C3103ba(this, i2);
        this.i1 = i < 29 ? new C4936iu(a4) : new C5187ju();
        addOnAttachStateChangeListener(this.d0);
        setWillNotDraw(false);
        setFocusable(true);
        C8857ya.a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        AbstractC3941ev2.d(this, c7357sa);
        setOnDragListener(viewOnDragListenerC3960f00);
        getRoot().b(this);
        if (i >= 29) {
            C7857ua.a.a(this);
        }
        this.k1 = i >= 31 ? new SP1() : null;
        this.l1 = new Z9(this);
    }

    public static final void a(C4105fa c4105fa, int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int e;
        C7357sa c7357sa = c4105fa.c0;
        if (TX2.b(str, c7357sa.E)) {
            int e2 = c7357sa.C.e(i);
            if (e2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, e2);
                return;
            }
            return;
        }
        if (!TX2.b(str, c7357sa.F) || (e = c7357sa.D.e(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, e);
    }

    public static final boolean d(C4105fa c4105fa, C8866yc0 c8866yc0, WF1 wf1) {
        Integer d;
        if (c4105fa.isFocused() || c4105fa.hasFocus()) {
            return true;
        }
        return super.requestFocus((c8866yc0 == null || (d = IQ2.d(c8866yc0.a)) == null) ? 130 : d.intValue(), wf1 != null ? VU2.f(wf1) : null);
    }

    public static void e(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof C4105fa) {
                ((C4105fa) childAt).s();
            } else if (childAt instanceof ViewGroup) {
                e((ViewGroup) childAt);
            }
        }
    }

    public static long f(int i) {
        long j;
        long j2;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            j = 0 << 32;
        } else {
            if (mode != 0) {
                if (mode != 1073741824) {
                    throw new IllegalStateException();
                }
                j2 = size;
                j = j2 << 32;
                return j | j2;
            }
            j = 0 << 32;
            size = Reader.READ_DONE;
        }
        j2 = size;
        return j | j2;
    }

    @XW
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final R9 get_viewTreeOwners() {
        return (R9) this.I0.getValue();
    }

    public static View h(View view, int i) {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (TX2.b(declaredMethod.invoke(view, null), Integer.valueOf(i))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View h = h(viewGroup.getChildAt(i2), i);
                    if (h != null) {
                        return h;
                    }
                }
            }
        }
        return null;
    }

    public static void j(UD0 ud0) {
        ud0.z();
        C2199Vd1 v = ud0.v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                j((UD0) objArr[i2]);
                i2++;
            } while (i2 < i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082 A[LOOP:0: B:20:0x004c->B:35:0x0082, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[EDGE_INSN: B:36:0x0085->B:39:0x0085 BREAK  A[LOOP:0: B:20:0x004c->B:35:0x0082], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean l(MotionEvent motionEvent) {
        boolean z;
        float x = motionEvent.getX();
        if (!Float.isInfinite(x) && !Float.isNaN(x)) {
            float y = motionEvent.getY();
            if (!Float.isInfinite(y) && !Float.isNaN(y)) {
                float rawX = motionEvent.getRawX();
                if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
                    float rawY = motionEvent.getRawY();
                    if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                        z = false;
                        if (!z) {
                            int pointerCount = motionEvent.getPointerCount();
                            for (int i = 1; i < pointerCount; i++) {
                                float x2 = motionEvent.getX(i);
                                if (!Float.isInfinite(x2) && !Float.isNaN(x2)) {
                                    float y2 = motionEvent.getY(i);
                                    if (!Float.isInfinite(y2) && !Float.isNaN(y2) && (Build.VERSION.SDK_INT < 29 || C2399Xb1.a.a(motionEvent, i))) {
                                        z = false;
                                        if (!z) {
                                            break;
                                        }
                                    }
                                }
                                z = true;
                                if (!z) {
                                }
                            }
                        }
                        return z;
                    }
                }
            }
        }
        z = true;
        if (!z) {
        }
        return z;
    }

    private void setDensity(PW pw) {
        this.Q.setValue(pw);
    }

    private void setFontFamilyResolver(InterfaceC0119Bd0 interfaceC0119Bd0) {
        this.T0.setValue(interfaceC0119Bd0);
    }

    private void setLayoutDirection(HD0 hd0) {
        this.V0.setValue(hd0);
    }

    private final void set_viewTreeOwners(R9 r9) {
        this.I0.setValue(r9);
    }

    public final void A(InterfaceC1619Po1 interfaceC1619Po1) {
        WW ww;
        Reference poll;
        C2199Vd1 c2199Vd1;
        if (this.u0 != null) {
            C4599hY c4599hY = C7194rv2.f0;
        }
        do {
            ww = this.c1;
            poll = ((ReferenceQueue) ww.P).poll();
            c2199Vd1 = (C2199Vd1) ww.O;
            if (poll != null) {
                c2199Vd1.n(poll);
            }
        } while (poll != null);
        c2199Vd1.c(new WeakReference(interfaceC1619Po1, (ReferenceQueue) ww.P));
    }

    public final void B(UD0 ud0) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (ud0 != null) {
            while (ud0 != null && ud0.k0.r.X == 1) {
                if (!this.w0) {
                    UD0 s = ud0.s();
                    if (s == null) {
                        break;
                    }
                    long j = ((C5451kx0) s.j0.c).Q;
                    if (JQ.g(j) && JQ.f(j)) {
                        break;
                    }
                }
                ud0 = ud0.s();
            }
            if (ud0 == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long C(long j) {
        z();
        float e = C7891ui1.e(j) - C7891ui1.e(this.G0);
        float f = C7891ui1.f(j) - C7891ui1.f(this.G0);
        return C4329gT0.b(HO2.a(e, f), this.D0);
    }

    public final int D(MotionEvent motionEvent) {
        Object obj;
        int i = 0;
        if (this.j1) {
            this.j1 = false;
            int metaState = motionEvent.getMetaState();
            this.U.getClass();
            ND2.b.setValue(new TA1(metaState));
        }
        C2191Vb1 c2191Vb1 = this.l0;
        C4275gF2 a = c2191Vb1.a(motionEvent, this);
        C7567tQ c7567tQ = this.m0;
        if (a != null) {
            List list = (List) a.O;
            int size = list.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i2 = size - 1;
                    obj = list.get(size);
                    if (((QA1) obj).e) {
                        break;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    size = i2;
                }
            }
            obj = null;
            QA1 qa1 = (QA1) obj;
            if (qa1 != null) {
                this.N = qa1.d;
            }
            i = c7567tQ.n(a, this, m(motionEvent));
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 0 || actionMasked == 5) && (i & 1) == 0) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                c2191Vb1.c.delete(pointerId);
                c2191Vb1.b.delete(pointerId);
            }
        } else {
            c7567tQ.o();
        }
        return i;
    }

    public final void E(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int i2 = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                i2 = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            i2 = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (i2 >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i4 = 0; i4 < pointerCount; i4++) {
            pointerCoordsArr[i4] = new MotionEvent.PointerCoords();
        }
        int i5 = 0;
        while (i5 < pointerCount) {
            int i6 = ((i2 < 0 || i5 < i2) ? 0 : 1) + i5;
            motionEvent.getPointerProperties(i6, pointerPropertiesArr[i5]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i5];
            motionEvent.getPointerCoords(i6, pointerCoords);
            long o = o(HO2.a(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = C7891ui1.e(o);
            pointerCoords.y = C7891ui1.f(o);
            i5++;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        this.m0.n(this.l0.a(obtain, this), this, true);
        obtain.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(C6862qb c6862qb, CS cs) {
        C3854ea c3854ea;
        int i;
        if (cs instanceof C3854ea) {
            c3854ea = (C3854ea) cs;
            int i2 = c3854ea.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3854ea.S = i2 - Integer.MIN_VALUE;
                Object obj = c3854ea.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3854ea.S;
                if (i != 0) {
                    LX2.c(obj);
                    AtomicReference atomicReference = this.Q0;
                    Y9 y9 = new Y9(this, 2);
                    c3854ea.S = 1;
                    if (AbstractC5815mP0.c(new C6336oU1(y9, atomicReference, c6862qb, null), c3854ea) == enumC7579tT) {
                        return;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                throw new RuntimeException();
            }
        }
        c3854ea = new C3854ea(this, cs);
        Object obj2 = c3854ea.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3854ea.S;
        if (i != 0) {
        }
        throw new RuntimeException();
    }

    public final void G() {
        int[] iArr = this.A0;
        getLocationOnScreen(iArr);
        long j = this.z0;
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        boolean z = false;
        int i3 = iArr[0];
        if (i != i3 || i2 != iArr[1]) {
            this.z0 = MX2.a(i3, iArr[1]);
            if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
                getRoot().k0.r.F0();
                z = true;
            }
        }
        this.x0.a(z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        E9 e9 = this.o0;
        if (e9 != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int keyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(keyAt);
                C3652dm c3652dm = C3652dm.a;
                if (c3652dm.d(autofillValue)) {
                    c3652dm.i(autofillValue).toString();
                    AbstractC8232w42.l(e9.b.a.get(Integer.valueOf(keyAt)));
                } else {
                    if (c3652dm.b(autofillValue)) {
                        throw new Error("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (c3652dm.c(autofillValue)) {
                        throw new Error("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (c3652dm.e(autofillValue)) {
                        throw new Error("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.c0.h(i, this.N, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.c0.h(i, this.N, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (!isAttachedToWindow()) {
            j(getRoot());
        }
        p(true);
        synchronized (AbstractC2731a52.b) {
            C1056Kd1 c1056Kd1 = ((C8144vj0) AbstractC2731a52.i.get()).h;
            if (c1056Kd1 != null) {
                z = c1056Kd1.h();
            }
        }
        if (z) {
            AbstractC2731a52.a();
        }
        this.j0 = true;
        C4205fz c4205fz = this.V;
        H9 h9 = c4205fz.a;
        Canvas canvas2 = h9.a;
        h9.a = canvas;
        getRoot().j(h9, null);
        c4205fz.a.a = canvas2;
        if (true ^ this.h0.isEmpty()) {
            int size = this.h0.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC1619Po1) this.h0.get(i)).k();
            }
        }
        if (C7194rv2.j0) {
            int save = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(save);
        }
        this.h0.clear();
        this.j0 = false;
        ArrayList arrayList = this.i0;
        if (arrayList != null) {
            this.h0.addAll(arrayList);
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        C5304kM1 c5304kM1;
        int size;
        XO xo;
        AbstractC0112Bb1 abstractC0112Bb1;
        XO xo2;
        if (this.g1) {
            Q9 q9 = this.f1;
            removeCallbacks(q9);
            if (motionEvent.getActionMasked() == 8) {
                this.g1 = false;
            } else {
                q9.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (l(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.isFromSource(4194304)) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            float f = -motionEvent.getAxisValue(26);
            getContext();
            float b = AbstractC5445kv2.b(viewConfiguration) * f;
            getContext();
            C5554lM1 c5554lM1 = new C5554lM1(b, AbstractC5445kv2.a(viewConfiguration) * f, motionEvent.getDeviceId(), motionEvent.getEventTime());
            b bVar = (b) getFocusOwner();
            if (!(!bVar.g.a())) {
                throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.".toString());
            }
            C1882Sc0 a = PQ2.a(bVar.f);
            if (a != null) {
                AbstractC0112Bb1 abstractC0112Bb12 = a.N;
                if (!abstractC0112Bb12.Z) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                UD0 g = AbstractC4793iJ2.g(a);
                loop0: while (true) {
                    if (g == null) {
                        abstractC0112Bb1 = null;
                        break;
                    }
                    if ((((AbstractC0112Bb1) g.j0.f).Q & 16384) != 0) {
                        while (abstractC0112Bb12 != null) {
                            if ((abstractC0112Bb12.P & 16384) != 0) {
                                C2199Vd1 c2199Vd1 = null;
                                abstractC0112Bb1 = abstractC0112Bb12;
                                while (abstractC0112Bb1 != null) {
                                    if (abstractC0112Bb1 instanceof C5304kM1) {
                                        break loop0;
                                    }
                                    if ((abstractC0112Bb1.P & 16384) != 0 && (abstractC0112Bb1 instanceof AbstractC9091zW)) {
                                        int i = 0;
                                        for (AbstractC0112Bb1 abstractC0112Bb13 = ((AbstractC9091zW) abstractC0112Bb1).b0; abstractC0112Bb13 != null; abstractC0112Bb13 = abstractC0112Bb13.S) {
                                            if ((abstractC0112Bb13.P & 16384) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    abstractC0112Bb1 = abstractC0112Bb13;
                                                } else {
                                                    if (c2199Vd1 == null) {
                                                        c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                    }
                                                    if (abstractC0112Bb1 != null) {
                                                        c2199Vd1.c(abstractC0112Bb1);
                                                        abstractC0112Bb1 = null;
                                                    }
                                                    c2199Vd1.c(abstractC0112Bb13);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    abstractC0112Bb1 = AbstractC4793iJ2.b(c2199Vd1);
                                }
                            }
                            abstractC0112Bb12 = abstractC0112Bb12.R;
                        }
                    }
                    g = g.s();
                    abstractC0112Bb12 = (g == null || (xo2 = g.j0) == null) ? null : (C8630xf2) xo2.e;
                }
                c5304kM1 = (C5304kM1) abstractC0112Bb1;
            } else {
                c5304kM1 = null;
            }
            if (c5304kM1 == null) {
                return false;
            }
            C5304kM1 c5304kM12 = c5304kM1;
            AbstractC0112Bb1 abstractC0112Bb14 = c5304kM12.N;
            if (!abstractC0112Bb14.Z) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            AbstractC0112Bb1 abstractC0112Bb15 = abstractC0112Bb14.R;
            UD0 g2 = AbstractC4793iJ2.g(c5304kM1);
            ArrayList arrayList = null;
            while (g2 != null) {
                if ((((AbstractC0112Bb1) g2.j0.f).Q & 16384) != 0) {
                    while (abstractC0112Bb15 != null) {
                        if ((abstractC0112Bb15.P & 16384) != 0) {
                            AbstractC0112Bb1 abstractC0112Bb16 = abstractC0112Bb15;
                            C2199Vd1 c2199Vd12 = null;
                            while (abstractC0112Bb16 != null) {
                                if (abstractC0112Bb16 instanceof C5304kM1) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC0112Bb16);
                                } else if ((abstractC0112Bb16.P & 16384) != 0 && (abstractC0112Bb16 instanceof AbstractC9091zW)) {
                                    int i2 = 0;
                                    for (AbstractC0112Bb1 abstractC0112Bb17 = ((AbstractC9091zW) abstractC0112Bb16).b0; abstractC0112Bb17 != null; abstractC0112Bb17 = abstractC0112Bb17.S) {
                                        if ((abstractC0112Bb17.P & 16384) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                abstractC0112Bb16 = abstractC0112Bb17;
                                            } else {
                                                if (c2199Vd12 == null) {
                                                    c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC0112Bb16 != null) {
                                                    c2199Vd12.c(abstractC0112Bb16);
                                                    abstractC0112Bb16 = null;
                                                }
                                                c2199Vd12.c(abstractC0112Bb17);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC0112Bb16 = AbstractC4793iJ2.b(c2199Vd12);
                            }
                        }
                        abstractC0112Bb15 = abstractC0112Bb15.R;
                    }
                }
                g2 = g2.s();
                abstractC0112Bb15 = (g2 == null || (xo = g2.j0) == null) ? null : (C8630xf2) xo.e;
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i3 = size - 1;
                    InterfaceC0543Ff0 interfaceC0543Ff0 = ((C5304kM1) arrayList.get(size)).b0;
                    if (interfaceC0543Ff0 != null ? ((Boolean) interfaceC0543Ff0.l(c5554lM1)).booleanValue() : false) {
                        break;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    size = i3;
                }
            }
            AbstractC0112Bb1 abstractC0112Bb18 = c5304kM12.N;
            C2199Vd1 c2199Vd13 = null;
            while (true) {
                if (abstractC0112Bb18 != null) {
                    if (abstractC0112Bb18 instanceof C5304kM1) {
                        InterfaceC0543Ff0 interfaceC0543Ff02 = ((C5304kM1) abstractC0112Bb18).b0;
                        if (interfaceC0543Ff02 != null ? ((Boolean) interfaceC0543Ff02.l(c5554lM1)).booleanValue() : false) {
                            break;
                        }
                    } else if ((abstractC0112Bb18.P & 16384) != 0 && (abstractC0112Bb18 instanceof AbstractC9091zW)) {
                        int i4 = 0;
                        for (AbstractC0112Bb1 abstractC0112Bb19 = ((AbstractC9091zW) abstractC0112Bb18).b0; abstractC0112Bb19 != null; abstractC0112Bb19 = abstractC0112Bb19.S) {
                            if ((abstractC0112Bb19.P & 16384) != 0) {
                                i4++;
                                if (i4 == 1) {
                                    abstractC0112Bb18 = abstractC0112Bb19;
                                } else {
                                    if (c2199Vd13 == null) {
                                        c2199Vd13 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                    }
                                    if (abstractC0112Bb18 != null) {
                                        c2199Vd13.c(abstractC0112Bb18);
                                        abstractC0112Bb18 = null;
                                    }
                                    c2199Vd13.c(abstractC0112Bb19);
                                }
                            }
                        }
                        if (i4 == 1) {
                        }
                    }
                    abstractC0112Bb18 = AbstractC4793iJ2.b(c2199Vd13);
                } else {
                    AbstractC0112Bb1 abstractC0112Bb110 = c5304kM12.N;
                    C2199Vd1 c2199Vd14 = null;
                    while (true) {
                        if (abstractC0112Bb110 == null) {
                            if (arrayList == null) {
                                return false;
                            }
                            int size2 = arrayList.size();
                            for (int i5 = 0; i5 < size2; i5++) {
                                InterfaceC0543Ff0 interfaceC0543Ff03 = ((C5304kM1) arrayList.get(i5)).a0;
                                if (!(interfaceC0543Ff03 != null ? ((Boolean) interfaceC0543Ff03.l(c5554lM1)).booleanValue() : false)) {
                                }
                            }
                            return false;
                        }
                        if (abstractC0112Bb110 instanceof C5304kM1) {
                            InterfaceC0543Ff0 interfaceC0543Ff04 = ((C5304kM1) abstractC0112Bb110).a0;
                            if (interfaceC0543Ff04 != null ? ((Boolean) interfaceC0543Ff04.l(c5554lM1)).booleanValue() : false) {
                                break;
                            }
                        } else if ((abstractC0112Bb110.P & 16384) != 0 && (abstractC0112Bb110 instanceof AbstractC9091zW)) {
                            int i6 = 0;
                            for (AbstractC0112Bb1 abstractC0112Bb111 = ((AbstractC9091zW) abstractC0112Bb110).b0; abstractC0112Bb111 != null; abstractC0112Bb111 = abstractC0112Bb111.S) {
                                if ((abstractC0112Bb111.P & 16384) != 0) {
                                    i6++;
                                    if (i6 == 1) {
                                        abstractC0112Bb110 = abstractC0112Bb111;
                                    } else {
                                        if (c2199Vd14 == null) {
                                            c2199Vd14 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                        }
                                        if (abstractC0112Bb110 != null) {
                                            c2199Vd14.c(abstractC0112Bb110);
                                            abstractC0112Bb110 = null;
                                        }
                                        c2199Vd14.c(abstractC0112Bb111);
                                    }
                                }
                            }
                            if (i6 == 1) {
                            }
                        }
                        abstractC0112Bb110 = AbstractC4793iJ2.b(c2199Vd14);
                    }
                }
            }
        } else if ((i(motionEvent) & 1) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0107  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        XO xo;
        boolean z;
        boolean z2 = this.g1;
        Q9 q9 = this.f1;
        if (z2) {
            removeCallbacks(q9);
            q9.run();
        }
        if (l(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        C7357sa c7357sa = this.c0;
        AccessibilityManager accessibilityManager = c7357sa.g;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            C4105fa c4105fa = c7357sa.d;
            if (action == 7 || action == 9) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                c4105fa.p(true);
                C8410wn0 c8410wn0 = new C8410wn0();
                UD0 root = c4105fa.getRoot();
                long a = HO2.a(x, y);
                XO xo2 = root.j0;
                AbstractC8883yg1 abstractC8883yg1 = (AbstractC8883yg1) xo2.d;
                TK1 tk1 = AbstractC8883yg1.t0;
                ((AbstractC8883yg1) xo2.d).d1(AbstractC8883yg1.x0, abstractC8883yg1.W0(a, true), c8410wn0, true, true);
                AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) SK.T(c8410wn0);
                UD0 g = abstractC0112Bb1 != null ? AbstractC4793iJ2.g(abstractC0112Bb1) : null;
                if (g != null && (xo = g.j0) != null && xo.f(8)) {
                    C7581tT1 b = AbstractC3352cZ2.b(g, false);
                    AbstractC8883yg1 c = b.c();
                    if (!(c != null ? c.g1() : false)) {
                        if (!b.d.N.containsKey(C8581xT1.m)) {
                            z = true;
                            if (z && c4105fa.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(g) == null) {
                                i = c7357sa.z(g.O);
                                c4105fa.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                                i2 = c7357sa.e;
                                if (i2 != i) {
                                    c7357sa.e = i;
                                    C7357sa.D(c7357sa, i, 128, null, 12);
                                    C7357sa.D(c7357sa, i2, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, null, 12);
                                }
                            }
                        }
                    }
                    z = false;
                    if (z) {
                        i = c7357sa.z(g.O);
                        c4105fa.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                        i2 = c7357sa.e;
                        if (i2 != i) {
                        }
                    }
                }
                i = Integer.MIN_VALUE;
                c4105fa.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                i2 = c7357sa.e;
                if (i2 != i) {
                }
            } else if (action == 10) {
                int i3 = c7357sa.e;
                if (i3 == Integer.MIN_VALUE) {
                    c4105fa.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                } else if (i3 != Integer.MIN_VALUE) {
                    c7357sa.e = Integer.MIN_VALUE;
                    C7357sa.D(c7357sa, Integer.MIN_VALUE, 128, null, 12);
                    C7357sa.D(c7357sa, i3, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, null, 12);
                }
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && m(motionEvent)) {
                if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent2 = this.a1;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.a1 = MotionEvent.obtainNoHistory(motionEvent);
                this.g1 = true;
                postDelayed(q9, 8L);
                return false;
            }
        } else if (!n(motionEvent)) {
            return false;
        }
        return (i(motionEvent) & 1) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((b) getFocusOwner()).b(keyEvent, new D1(1, this, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.U.getClass();
        ND2.b.setValue(new TA1(metaState));
        return ((b) getFocusOwner()).b(keyEvent, C3309cP.p0) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        XO xo;
        if (isFocused()) {
            b bVar = (b) getFocusOwner();
            if (!(!bVar.g.a())) {
                throw new IllegalStateException("Dispatching intercepted soft keyboard event while focus system is invalidated.".toString());
            }
            C1882Sc0 a = PQ2.a(bVar.f);
            if (a != null) {
                AbstractC0112Bb1 abstractC0112Bb1 = a.N;
                if (!abstractC0112Bb1.Z) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                UD0 g = AbstractC4793iJ2.g(a);
                while (g != null) {
                    if ((((AbstractC0112Bb1) g.j0.f).Q & 131072) != 0) {
                        while (abstractC0112Bb1 != null) {
                            if ((abstractC0112Bb1.P & 131072) != 0) {
                                AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1;
                                C2199Vd1 c2199Vd1 = null;
                                while (abstractC0112Bb12 != null) {
                                    if ((abstractC0112Bb12.P & 131072) != 0 && (abstractC0112Bb12 instanceof AbstractC9091zW)) {
                                        int i = 0;
                                        for (AbstractC0112Bb1 abstractC0112Bb13 = ((AbstractC9091zW) abstractC0112Bb12).b0; abstractC0112Bb13 != null; abstractC0112Bb13 = abstractC0112Bb13.S) {
                                            if ((abstractC0112Bb13.P & 131072) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    abstractC0112Bb12 = abstractC0112Bb13;
                                                } else {
                                                    if (c2199Vd1 == null) {
                                                        c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                    }
                                                    if (abstractC0112Bb12 != null) {
                                                        c2199Vd1.c(abstractC0112Bb12);
                                                        abstractC0112Bb12 = null;
                                                    }
                                                    c2199Vd1.c(abstractC0112Bb13);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    abstractC0112Bb12 = AbstractC4793iJ2.b(c2199Vd1);
                                }
                            }
                            abstractC0112Bb1 = abstractC0112Bb1.R;
                        }
                    }
                    g = g.s();
                    abstractC0112Bb1 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            C7607ta.a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.g1) {
            Q9 q9 = this.f1;
            removeCallbacks(q9);
            MotionEvent motionEvent2 = this.a1;
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.g1 = false;
            } else {
                q9.run();
            }
        }
        if (l(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !n(motionEvent)) {
            return false;
        }
        int i = i(motionEvent);
        if ((i & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (i & 1) != 0;
    }

    public final View findViewByAccessibilityIdTraversal(int i) {
        View view = null;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(this, Integer.valueOf(i));
                if (invoke instanceof View) {
                    view = (View) invoke;
                }
            } else {
                view = h(this, i);
            }
        } catch (NoSuchMethodException unused) {
        }
        return view;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        if (view != null) {
            WF1 b = IQ2.b(view);
            C8866yc0 e = IQ2.e(i);
            if (TX2.b(((b) getFocusOwner()).c(e != null ? e.a : 6, b, G1.m0), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i);
    }

    public final InterfaceC1619Po1 g(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0439Ef0 interfaceC0439Ef0, C1183Lj0 c1183Lj0) {
        Reference poll;
        C2199Vd1 c2199Vd1;
        Object obj;
        if (c1183Lj0 != null) {
            return new C1390Nj0(c1183Lj0, null, this, interfaceC0959Jf0, interfaceC0439Ef0);
        }
        do {
            WW ww = this.c1;
            poll = ((ReferenceQueue) ww.P).poll();
            c2199Vd1 = (C2199Vd1) ww.O;
            if (poll != null) {
                c2199Vd1.n(poll);
            }
        } while (poll != null);
        while (true) {
            if (!c2199Vd1.m()) {
                obj = null;
                break;
            }
            obj = ((Reference) c2199Vd1.o(c2199Vd1.P - 1)).get();
            if (obj != null) {
                break;
            }
        }
        InterfaceC1619Po1 interfaceC1619Po1 = (InterfaceC1619Po1) obj;
        if (interfaceC1619Po1 != null) {
            interfaceC1619Po1.f(interfaceC0959Jf0, interfaceC0439Ef0);
            return interfaceC1619Po1;
        }
        if (isHardwareAccelerated() && Build.VERSION.SDK_INT != 28) {
            return new C1390Nj0(getGraphicsContext().b(), getGraphicsContext(), this, interfaceC0959Jf0, interfaceC0439Ef0);
        }
        if (isHardwareAccelerated() && this.H0) {
            try {
                return new ZI1(this, interfaceC0959Jf0, interfaceC0439Ef0);
            } catch (Throwable unused) {
                this.H0 = false;
            }
        }
        if (this.u0 == null) {
            if (!C7194rv2.i0) {
                AbstractC5078jS2.f(new View(getContext()));
            }
            V00 v00 = C7194rv2.j0 ? new V00(getContext()) : new V00(getContext());
            this.u0 = v00;
            addView(v00, -1);
        }
        return new C7194rv2(this, this.u0, interfaceC0959Jf0, interfaceC0439Ef0);
    }

    public final C1154Lc getAndroidViewsHandler$ui_release() {
        if (this.t0 == null) {
            C1154Lc c1154Lc = new C1154Lc(getContext());
            this.t0 = c1154Lc;
            addView(c1154Lc, -1);
            requestLayout();
        }
        return this.t0;
    }

    public InterfaceC3151bm getAutofill() {
        return this.o0;
    }

    public C4404gm getAutofillTree() {
        return this.g0;
    }

    public final InterfaceC0543Ff0 getConfigurationChangeObserver() {
        return this.n0;
    }

    public final ViewOnAttachStateChangeListenerC0522Fa getContentCaptureManager$ui_release() {
        return this.d0;
    }

    public InterfaceC5580lT getCoroutineContext() {
        return this.S;
    }

    public PW getDensity() {
        return (PW) this.Q.getValue();
    }

    public InterfaceC3709e00 getDragAndDropManager() {
        return this.T;
    }

    public InterfaceC0843Ic0 getFocusOwner() {
        return this.R;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        C0589Fq2 c0589Fq2;
        WF1 t = t();
        if (t != null) {
            rect.left = Math.round(t.a);
            rect.top = Math.round(t.b);
            rect.right = Math.round(t.c);
            rect.bottom = Math.round(t.d);
            c0589Fq2 = C0589Fq2.a;
        } else {
            c0589Fq2 = null;
        }
        if (c0589Fq2 == null) {
            super.getFocusedRect(rect);
        }
    }

    public InterfaceC0119Bd0 getFontFamilyResolver() {
        return (InterfaceC0119Bd0) this.T0.getValue();
    }

    public InterfaceC0015Ad0 getFontLoader() {
        return this.S0;
    }

    public InterfaceC1079Kj0 getGraphicsContext() {
        return this.f0;
    }

    public InterfaceC0259Cm0 getHapticFeedBack() {
        return this.W0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.x0.b.q();
    }

    public InterfaceC8450wx0 getInputModeManager() {
        return this.X0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.E0;
    }

    @Override // android.view.View, android.view.ViewParent
    public HD0 getLayoutDirection() {
        return (HD0) this.V0.getValue();
    }

    public long getMeasureIteration() {
        H61 h61 = this.x0;
        if (h61.c) {
            return h61.g;
        }
        EX2.d("measureIteration should be only used during the measure/layout pass");
        throw null;
    }

    public C0424Eb1 getModifierLocalManager() {
        return this.Y0;
    }

    public AbstractC8443wv1 getPlacementScope() {
        int i = AbstractC8943yv1.b;
        return new C8302wM0(this, 1);
    }

    public MA1 getPointerIconService() {
        return this.l1;
    }

    public UD0 getRoot() {
        return this.W;
    }

    public InterfaceC4302gM1 getRootForTest() {
        return this.a0;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        SP1 sp1;
        if (Build.VERSION.SDK_INT < 31 || (sp1 = this.k1) == null) {
            return false;
        }
        return ((Boolean) sp1.a.getValue()).booleanValue();
    }

    public C8331wT1 getSemanticsOwner() {
        return this.b0;
    }

    public WD0 getSharedDrawScope() {
        return this.P;
    }

    public boolean getShowLayoutBounds() {
        return this.s0;
    }

    public C2914ap1 getSnapshotObserver() {
        return this.r0;
    }

    public I62 getSoftwareKeyboardController() {
        return this.R0;
    }

    public C1292Mk2 getTextInputService() {
        return this.P0;
    }

    public InterfaceC6905ql2 getTextToolbar() {
        return this.Z0;
    }

    public View getView() {
        return this;
    }

    public InterfaceC5194jv2 getViewConfiguration() {
        return this.y0;
    }

    public final R9 getViewTreeOwners() {
        return (R9) this.J0.getValue();
    }

    public MD2 getWindowInfo() {
        return this.U;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0085 A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:5:0x004f, B:7:0x0058, B:12:0x006b, B:14:0x0075, B:19:0x0085, B:22:0x00ae, B:23:0x008c, B:29:0x0098, B:32:0x00a0, B:34:0x00b1, B:42:0x00c4, B:44:0x00ca, B:46:0x00de, B:47:0x00e1, B:49:0x00e5, B:51:0x00eb, B:53:0x00ef, B:54:0x00f5, B:57:0x00fd, B:60:0x0105, B:61:0x0111, B:63:0x0117, B:65:0x011d, B:67:0x0123, B:68:0x0129, B:70:0x012d, B:71:0x0131, B:76:0x0144, B:78:0x0148, B:79:0x014f, B:85:0x015f, B:86:0x0169, B:92:0x0176), top: B:4:0x004f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(MotionEvent motionEvent) {
        int i;
        boolean z;
        int actionMasked;
        float[] fArr = this.C0;
        removeCallbacks(this.e1);
        try {
            this.E0 = AnimationUtils.currentAnimationTimeMillis();
            this.i1.a(this, fArr);
            WX2.h(fArr, this.D0);
            long b = C4329gT0.b(HO2.a(motionEvent.getX(), motionEvent.getY()), fArr);
            this.G0 = HO2.a(motionEvent.getRawX() - C7891ui1.e(b), motionEvent.getRawY() - C7891ui1.f(b));
            boolean z2 = true;
            this.F0 = true;
            p(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.a1;
                boolean z3 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                C7567tQ c7567tQ = this.m0;
                if (motionEvent2 != null) {
                    if (motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                        z = false;
                        if (z) {
                            if (motionEvent2.getButtonState() == 0 && (actionMasked = motionEvent2.getActionMasked()) != 0 && actionMasked != 2 && actionMasked != 6) {
                                if (motionEvent2.getActionMasked() != 10 && z3) {
                                    E(motionEvent2, 10, motionEvent2.getEventTime(), true);
                                }
                            }
                            c7567tQ.o();
                        }
                    }
                    z = true;
                    if (z) {
                    }
                }
                boolean z4 = motionEvent.getToolType(0) == 3;
                if (z3 || !z4 || actionMasked2 == 3 || actionMasked2 == 9 || !m(motionEvent)) {
                    i = 9;
                } else {
                    i = 9;
                    E(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = this.a1;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = this.a1;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    C2191Vb1 c2191Vb1 = this.l0;
                    if (action == i && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            c2191Vb1.c.delete(pointerId);
                            c2191Vb1.b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = this.a1;
                        float x = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = this.a1;
                        boolean z5 = (x == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = this.a1;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z2 = false;
                        }
                        if (z5 || z2) {
                            if (pointerId >= 0) {
                                c2191Vb1.c.delete(pointerId);
                                c2191Vb1.b.delete(pointerId);
                            }
                            ((C2253Vr) ((C4526hF2) c7567tQ.c).P).a.h();
                        }
                    }
                }
                this.a1 = MotionEvent.obtainNoHistory(motionEvent);
                return D(motionEvent);
            } finally {
                Trace.endSection();
            }
        } finally {
            this.F0 = false;
        }
    }

    public final void k(UD0 ud0) {
        int i = 0;
        this.x0.p(ud0, false);
        C2199Vd1 v = ud0.v();
        int i2 = v.P;
        if (i2 > 0) {
            Object[] objArr = v.N;
            do {
                k((UD0) objArr[i]);
                i++;
            } while (i < i2);
        }
    }

    public final boolean m(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean n(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.a1) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final long o(long j) {
        z();
        long b = C4329gT0.b(j, this.C0);
        return HO2.a(C7891ui1.e(this.G0) + C7891ui1.e(b), C7891ui1.f(this.G0) + C7891ui1.f(b));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC9036zI0 interfaceC9036zI0;
        BI0 f;
        InterfaceC9036zI0 interfaceC9036zI02;
        InterfaceC9036zI0 interfaceC9036zI03;
        super.onAttachedToWindow();
        this.U.a.setValue(Boolean.valueOf(hasWindowFocus()));
        k(getRoot());
        j(getRoot());
        getSnapshotObserver().a.d();
        E9 e9 = this.o0;
        if (e9 != null) {
            C3902em.a.a(e9);
        }
        InterfaceC9036zI0 b = AbstractC6829qS2.b(this);
        InterfaceC7057rN1 d = AbstractC7578tS2.d(this);
        R9 viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (b != null && d != null && (b != (interfaceC9036zI03 = viewTreeOwners.a) || d != interfaceC9036zI03))) {
            if (b == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (d == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (interfaceC9036zI0 = viewTreeOwners.a) != null && (f = interfaceC9036zI0.f()) != null) {
                f.f(this);
            }
            b.f().a(this);
            R9 r9 = new R9(b, d);
            set_viewTreeOwners(r9);
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.K0;
            if (interfaceC0543Ff0 != null) {
                interfaceC0543Ff0.l(r9);
            }
            this.K0 = null;
        }
        int i = isInTouchMode() ? 1 : 2;
        C8700xx0 c8700xx0 = this.X0;
        c8700xx0.getClass();
        c8700xx0.a.setValue(new C8200vx0(i));
        R9 viewTreeOwners2 = getViewTreeOwners();
        BI0 f2 = (viewTreeOwners2 == null || (interfaceC9036zI02 = viewTreeOwners2.a) == null) ? null : interfaceC9036zI02.f();
        if (f2 == null) {
            EX2.f("No lifecycle owner exists");
            throw null;
        }
        f2.a(this);
        f2.a(this.d0);
        getViewTreeObserver().addOnGlobalLayoutListener(this.L0);
        getViewTreeObserver().addOnScrollChangedListener(this.M0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.N0);
        if (Build.VERSION.SDK_INT >= 31) {
            C8357wa.a.b(this);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        C6086nU1 c6086nU1 = (C6086nU1) this.Q0.get();
        C1253Mb c1253Mb = (C1253Mb) (c6086nU1 != null ? c6086nU1.b : null);
        if (c1253Mb == null) {
            return this.O0.d;
        }
        C6086nU1 c6086nU12 = (C6086nU1) c1253Mb.Q.get();
        C7950ux0 c7950ux0 = (C7950ux0) (c6086nU12 != null ? c6086nU12.b : null);
        return c7950ux0 != null && (c7950ux0.e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(AS2.a(getContext()));
        int i = Build.VERSION.SDK_INT;
        if ((i >= 31 ? configuration.fontWeightAdjustment : 0) != this.U0) {
            this.U0 = i >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(H2.b(getContext()));
        }
        this.n0.l(configuration);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        if (r7 != false) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i = 7;
        C6086nU1 c6086nU1 = (C6086nU1) this.Q0.get();
        InputConnectionC1487Oh1 inputConnectionC1487Oh1 = null;
        C1253Mb c1253Mb = (C1253Mb) (c6086nU1 != null ? c6086nU1.b : null);
        if (c1253Mb != null) {
            C6086nU1 c6086nU12 = (C6086nU1) c1253Mb.Q.get();
            C7950ux0 c7950ux0 = (C7950ux0) (c6086nU12 != null ? c6086nU12.b : null);
            if (c7950ux0 != null) {
                synchronized (c7950ux0.c) {
                    if (!c7950ux0.e) {
                        JF1 a = c7950ux0.a.a(editorInfo);
                        C2893ak0 c2893ak0 = new C2893ak0(c7950ux0, i);
                        inputConnectionC1487Oh1 = Build.VERSION.SDK_INT >= 34 ? new InputConnectionC1487Oh1(a, c2893ak0) : new InputConnectionC1487Oh1(a, c2893ak0);
                        c7950ux0.d.c(new WeakReference(inputConnectionC1487Oh1));
                    }
                }
            }
            return inputConnectionC1487Oh1;
        }
        C1500Ok2 c1500Ok2 = this.O0;
        if (!c1500Ok2.d) {
            return null;
        }
        C2478Xv0 c2478Xv0 = c1500Ok2.h;
        C0669Gk2 c0669Gk2 = c1500Ok2.g;
        int i2 = c2478Xv0.e;
        boolean a2 = C2374Wv0.a(i2, 1);
        boolean z = c2478Xv0.a;
        int i3 = 0;
        if (!a2) {
            if (C2374Wv0.a(i2, 0)) {
                i3 = 1;
            } else if (C2374Wv0.a(i2, 2)) {
                i3 = 2;
            } else if (C2374Wv0.a(i2, 6)) {
                i3 = 5;
            } else if (C2374Wv0.a(i2, 5)) {
                i3 = 7;
            } else if (C2374Wv0.a(i2, 3)) {
                i3 = 3;
            } else if (C2374Wv0.a(i2, 4)) {
                i3 = 4;
            } else {
                if (!C2374Wv0.a(i2, 7)) {
                    throw new IllegalStateException("invalid ImeAction".toString());
                }
                i3 = 6;
            }
            editorInfo.imeOptions = i3;
            int i4 = c2478Xv0.d;
            if (C6263oC0.a(i4, 1)) {
                editorInfo.inputType = 1;
            } else if (C6263oC0.a(i4, 2)) {
                editorInfo.inputType = 1;
                editorInfo.imeOptions |= Integer.MIN_VALUE;
            } else if (C6263oC0.a(i4, 3)) {
                editorInfo.inputType = 2;
            } else if (C6263oC0.a(i4, 4)) {
                editorInfo.inputType = 3;
            } else if (C6263oC0.a(i4, 5)) {
                editorInfo.inputType = 17;
            } else if (C6263oC0.a(i4, 6)) {
                editorInfo.inputType = 33;
            } else if (C6263oC0.a(i4, 7)) {
                editorInfo.inputType = 129;
            } else if (C6263oC0.a(i4, 8)) {
                editorInfo.inputType = 18;
            } else {
                if (!C6263oC0.a(i4, 9)) {
                    throw new IllegalStateException("Invalid Keyboard Type".toString());
                }
                editorInfo.inputType = 8194;
            }
            if (!z) {
                int i5 = editorInfo.inputType;
                if ((i5 & 1) == 1) {
                    editorInfo.inputType = i5 | 131072;
                    if (C2374Wv0.a(c2478Xv0.e, 1)) {
                        editorInfo.imeOptions |= 1073741824;
                    }
                }
            }
            if ((editorInfo.inputType & 1) == 1) {
                int i6 = c2478Xv0.b;
                if (C5763mC0.a(i6, 1)) {
                    editorInfo.inputType |= 4096;
                } else if (C5763mC0.a(i6, 2)) {
                    editorInfo.inputType |= 8192;
                } else if (C5763mC0.a(i6, 3)) {
                    editorInfo.inputType |= 16384;
                }
                if (c2478Xv0.c) {
                    editorInfo.inputType |= 32768;
                }
            }
            long j = c0669Gk2.b;
            int i7 = C4904il2.c;
            editorInfo.initialSelStart = (int) (j >> 32);
            editorInfo.initialSelEnd = (int) (j & 4294967295L);
            VN2.b(editorInfo, c0669Gk2.a.N);
            editorInfo.imeOptions |= 33554432;
            if (C4976j30.c()) {
                C4976j30.a().i(editorInfo);
            }
            IF1 if1 = new IF1(c1500Ok2.g, new C2258Vs0(c1500Ok2, 25), c1500Ok2.h.c);
            c1500Ok2.i.add(new WeakReference(if1));
            return if1;
        }
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        ViewOnAttachStateChangeListenerC0522Fa viewOnAttachStateChangeListenerC0522Fa = this.d0;
        viewOnAttachStateChangeListenerC0522Fa.getClass();
        C0314Da.a.b(viewOnAttachStateChangeListenerC0522Fa, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        InterfaceC9036zI0 interfaceC9036zI0;
        super.onDetachedFromWindow();
        C7986v52 c7986v52 = getSnapshotObserver().a;
        C1267Me1 c1267Me1 = c7986v52.g;
        if (c1267Me1 != null) {
            c1267Me1.a();
        }
        c7986v52.b();
        R9 viewTreeOwners = getViewTreeOwners();
        BI0 f = (viewTreeOwners == null || (interfaceC9036zI0 = viewTreeOwners.a) == null) ? null : interfaceC9036zI0.f();
        if (f == null) {
            EX2.f("No lifecycle owner exists");
            throw null;
        }
        f.f(this.d0);
        f.f(this);
        E9 e9 = this.o0;
        if (e9 != null) {
            C3902em.a.b(e9);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.L0);
        getViewTreeObserver().removeOnScrollChangedListener(this.M0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.N0);
        if (Build.VERSION.SDK_INT >= 31) {
            C8357wa.a.a(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        b bVar = (b) getFocusOwner();
        C4862ib c4862ib = bVar.h;
        boolean z2 = c4862ib.O;
        C1882Sc0 c1882Sc0 = bVar.f;
        if (z2) {
            NQ2.b(c1882Sc0, true, true);
            return;
        }
        try {
            c4862ib.O = true;
            NQ2.b(c1882Sc0, true, true);
        } finally {
            C4862ib.d(c4862ib);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.x0.j(this.h1);
        this.v0 = null;
        G();
        if (this.t0 != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i3 - i, i4 - i2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        H61 h61 = this.x0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                k(getRoot());
            }
            long f = f(i);
            int i3 = (int) (f >>> 32);
            int i4 = (int) (f & 4294967295L);
            long f2 = f(i2);
            int i5 = (int) (4294967295L & f2);
            int min = Math.min((int) (f2 >>> 32), 262142);
            int i6 = Reader.READ_DONE;
            int min2 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
            int d = I03.d(min2 == Integer.MAX_VALUE ? min : min2);
            if (i4 != Integer.MAX_VALUE) {
                i6 = Math.min(d, i4);
            }
            long a = I03.a(Math.min(d, i3), i6, min, min2);
            JQ jq = this.v0;
            if (jq == null) {
                this.v0 = new JQ(a);
                this.w0 = false;
            } else if (!JQ.c(jq.a, a)) {
                this.w0 = true;
            }
            h61.q(a);
            h61.l();
            setMeasuredDimension(getRoot().k0.r.N, getRoot().k0.r.O);
            if (this.t0 != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().k0.r.N, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().k0.r.O, 1073741824));
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        E9 e9;
        if (viewStructure == null || (e9 = this.o0) == null) {
            return;
        }
        C3401cm c3401cm = C3401cm.a;
        C4404gm c4404gm = e9.b;
        int a = c3401cm.a(viewStructure, c4404gm.a.size());
        for (Map.Entry entry : c4404gm.a.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            AbstractC8232w42.l(entry.getValue());
            ViewStructure b = c3401cm.b(viewStructure, a);
            if (b != null) {
                C3652dm c3652dm = C3652dm.a;
                c3652dm.g(b, c3652dm.a(viewStructure), intValue);
                c3401cm.d(b, intValue, e9.a.getContext().getPackageName(), null, null);
                c3652dm.h(b, 1);
                throw null;
            }
            a++;
        }
    }

    @Override // defpackage.OV
    public final void onResume(InterfaceC9036zI0 interfaceC9036zI0) {
        setShowLayoutBounds(UG.h());
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (this.O) {
            HD0 hd0 = HD0.N;
            HD0 hd02 = i != 0 ? i != 1 ? null : HD0.O : hd0;
            if (hd02 != null) {
                hd0 = hd02;
            }
            setLayoutDirection(hd0);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        SP1 sp1;
        if (Build.VERSION.SDK_INT < 31 || (sp1 = this.k1) == null) {
            return;
        }
        sp1.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        ViewOnAttachStateChangeListenerC0522Fa viewOnAttachStateChangeListenerC0522Fa = this.d0;
        viewOnAttachStateChangeListenerC0522Fa.getClass();
        C0314Da.a.c(viewOnAttachStateChangeListenerC0522Fa, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean h;
        this.U.a.setValue(Boolean.valueOf(z));
        this.j1 = true;
        super.onWindowFocusChanged(z);
        if (!z || getShowLayoutBounds() == (h = UG.h())) {
            return;
        }
        setShowLayoutBounds(h);
        j(getRoot());
    }

    public final void p(boolean z) {
        C3103ba c3103ba;
        H61 h61 = this.x0;
        if (h61.b.q() || ((C2199Vd1) h61.e.O).m()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z) {
                try {
                    c3103ba = this.h1;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } else {
                c3103ba = null;
            }
            if (h61.j(c3103ba)) {
                requestLayout();
            }
            h61.a(false);
            if (this.k0) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.k0 = false;
            }
            Trace.endSection();
        }
    }

    public final void q(UD0 ud0, long j) {
        H61 h61 = this.x0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            h61.k(ud0, j);
            if (!h61.b.q()) {
                h61.a(false);
                if (this.k0) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.k0 = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void r(InterfaceC1619Po1 interfaceC1619Po1, boolean z) {
        ArrayList arrayList = this.h0;
        if (!z) {
            if (this.j0) {
                return;
            }
            arrayList.remove(interfaceC1619Po1);
            ArrayList arrayList2 = this.i0;
            if (arrayList2 != null) {
                arrayList2.remove(interfaceC1619Po1);
                return;
            }
            return;
        }
        if (!this.j0) {
            arrayList.add(interfaceC1619Po1);
            return;
        }
        ArrayList arrayList3 = this.i0;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.i0 = arrayList3;
        }
        arrayList3.add(interfaceC1619Po1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (isFocused()) {
            return true;
        }
        int ordinal = ((b) getFocusOwner()).f.R0().ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return super.requestFocus(i, rect);
        }
        if (ordinal != 3) {
            throw new RuntimeException();
        }
        C8866yc0 e = IQ2.e(i);
        int i2 = e != null ? e.a : 7;
        Boolean c = ((b) getFocusOwner()).c(i2, rect != null ? VU2.h(rect) : null, new C2852aa(i2, 0));
        if (c != null) {
            return c.booleanValue();
        }
        return false;
    }

    public final void s() {
        if (this.p0) {
            C7986v52 c7986v52 = getSnapshotObserver().a;
            synchronized (c7986v52.f) {
                try {
                    C2199Vd1 c2199Vd1 = c7986v52.f;
                    int i = c2199Vd1.P;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        C7736u52 c7736u52 = (C7736u52) c2199Vd1.N[i3];
                        c7736u52.e();
                        if (!(c7736u52.f.e != 0)) {
                            i2++;
                        } else if (i2 > 0) {
                            Object[] objArr = c2199Vd1.N;
                            objArr[i3 - i2] = objArr[i3];
                        }
                    }
                    int i4 = i - i2;
                    Arrays.fill(c2199Vd1.N, i4, i, (Object) null);
                    c2199Vd1.P = i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.p0 = false;
        }
        C1154Lc c1154Lc = this.t0;
        if (c1154Lc != null) {
            e(c1154Lc);
        }
        while (this.d1.m()) {
            int i5 = this.d1.P;
            for (int i6 = 0; i6 < i5; i6++) {
                Object[] objArr2 = this.d1.N;
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) objArr2[i6];
                objArr2[i6] = null;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                }
            }
            this.d1.p(0, i5);
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.c0.h = j;
    }

    public final void setConfigurationChangeObserver(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.n0 = interfaceC0543Ff0;
    }

    public final void setContentCaptureManager$ui_release(ViewOnAttachStateChangeListenerC0522Fa viewOnAttachStateChangeListenerC0522Fa) {
        this.d0 = viewOnAttachStateChangeListenerC0522Fa;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public void setCoroutineContext(InterfaceC5580lT interfaceC5580lT) {
        int i;
        int i2;
        this.S = interfaceC5580lT;
        AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) getRoot().j0.f;
        if (abstractC0112Bb1 instanceof C0329Dd2) {
            ((C0329Dd2) abstractC0112Bb1).S0();
        }
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.N;
        if (!abstractC0112Bb12.Z) {
            EX2.e("visitSubtree called on an unattached node");
            throw null;
        }
        AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12.S;
        UD0 g = AbstractC4793iJ2.g(abstractC0112Bb1);
        int[] iArr = new int[16];
        C2199Vd1[] c2199Vd1Arr = new C2199Vd1[16];
        int i3 = 0;
        while (g != null) {
            if (abstractC0112Bb13 == null) {
                abstractC0112Bb13 = (AbstractC0112Bb1) g.j0.f;
            }
            if ((abstractC0112Bb13.Q & 16) != 0) {
                while (abstractC0112Bb13 != null) {
                    if ((abstractC0112Bb13.P & 16) != 0) {
                        AbstractC9091zW abstractC9091zW = abstractC0112Bb13;
                        ?? r9 = 0;
                        while (abstractC9091zW != 0) {
                            if (abstractC9091zW instanceof RA1) {
                                RA1 ra1 = (RA1) abstractC9091zW;
                                if (ra1 instanceof C0329Dd2) {
                                    ((C0329Dd2) ra1).S0();
                                }
                            } else if ((abstractC9091zW.P & 16) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                AbstractC0112Bb1 abstractC0112Bb14 = abstractC9091zW.b0;
                                int i4 = 0;
                                abstractC9091zW = abstractC9091zW;
                                r9 = r9;
                                while (abstractC0112Bb14 != null) {
                                    if ((abstractC0112Bb14.P & 16) != 0) {
                                        i4++;
                                        r9 = r9;
                                        if (i4 == 1) {
                                            abstractC9091zW = abstractC0112Bb14;
                                        } else {
                                            if (r9 == 0) {
                                                r9 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC9091zW != 0) {
                                                r9.c(abstractC9091zW);
                                                abstractC9091zW = 0;
                                            }
                                            r9.c(abstractC0112Bb14);
                                        }
                                    }
                                    abstractC0112Bb14 = abstractC0112Bb14.S;
                                    abstractC9091zW = abstractC9091zW;
                                    r9 = r9;
                                }
                                if (i4 == 1) {
                                }
                            }
                            abstractC9091zW = AbstractC4793iJ2.b(r9);
                        }
                    }
                    abstractC0112Bb13 = abstractC0112Bb13.S;
                }
            }
            C2199Vd1 v = g.v();
            if (!v.l()) {
                if (i3 >= iArr.length) {
                    iArr = Arrays.copyOf(iArr, iArr.length * 2);
                    c2199Vd1Arr = (C2199Vd1[]) Arrays.copyOf(c2199Vd1Arr, c2199Vd1Arr.length * 2);
                }
                iArr[i3] = v.P - 1;
                c2199Vd1Arr[i3] = v;
                i3++;
            }
            if (i3 <= 0 || (i2 = iArr[i3 - 1]) < 0) {
                g = null;
            } else {
                if (i3 <= 0) {
                    throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()".toString());
                }
                C2199Vd1 c2199Vd1 = c2199Vd1Arr[i];
                if (i2 > 0) {
                    iArr[i] = i2 - 1;
                } else if (i2 == 0) {
                    c2199Vd1Arr[i] = null;
                    i3--;
                }
                g = (UD0) c2199Vd1.N[i2];
            }
            abstractC0112Bb13 = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j) {
        this.E0 = j;
    }

    public final void setOnViewTreeOwnersAvailable(InterfaceC0543Ff0 interfaceC0543Ff0) {
        R9 viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            interfaceC0543Ff0.l(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.K0 = interfaceC0543Ff0;
    }

    public void setShowLayoutBounds(boolean z) {
        this.s0 = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final WF1 t() {
        if (isFocused()) {
            C1882Sc0 a = PQ2.a(((b) getFocusOwner()).f);
            if (a != null) {
                return PQ2.b(a);
            }
            return null;
        }
        View findFocus = findFocus();
        if (findFocus != null) {
            return IQ2.b(findFocus);
        }
        return null;
    }

    public final void u(UD0 ud0) {
        C7357sa c7357sa = this.c0;
        c7357sa.y = true;
        if (c7357sa.t()) {
            c7357sa.v(ud0);
        }
        ViewOnAttachStateChangeListenerC0522Fa viewOnAttachStateChangeListenerC0522Fa = this.d0;
        viewOnAttachStateChangeListenerC0522Fa.U = true;
        if (viewOnAttachStateChangeListenerC0522Fa.c() && viewOnAttachStateChangeListenerC0522Fa.V.add(ud0)) {
            viewOnAttachStateChangeListenerC0522Fa.W.o(C0589Fq2.a);
        }
    }

    public final void v(UD0 ud0, boolean z, boolean z2, boolean z3) {
        UD0 s;
        UD0 s2;
        ZD0 zd0;
        VD0 vd0;
        H61 h61 = this.x0;
        if (!z) {
            if (h61.p(ud0, z2) && z3) {
                B(ud0);
                return;
            }
            return;
        }
        h61.getClass();
        if (ud0.P == null) {
            EX2.e("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            throw null;
        }
        C3016bE0 c3016bE0 = ud0.k0;
        int C = AbstractC8195vw.C(c3016bE0.c);
        if (C != 0) {
            if (C == 1) {
                return;
            }
            if (C != 2 && C != 3) {
                if (C != 4) {
                    throw new RuntimeException();
                }
                if (!c3016bE0.g || z2) {
                    c3016bE0.g = true;
                    c3016bE0.d = true;
                    if (ud0.t0) {
                        return;
                    }
                    boolean b = TX2.b(ud0.G(), Boolean.TRUE);
                    WW ww = h61.b;
                    if ((b || (c3016bE0.g && (ud0.q() == 1 || !((zd0 = c3016bE0.s) == null || (vd0 = zd0.e0) == null || !vd0.f())))) && ((s = ud0.s()) == null || !s.k0.g)) {
                        ww.a(ud0, true);
                    } else if ((ud0.F() || H61.h(ud0)) && ((s2 = ud0.s()) == null || !s2.k0.d)) {
                        ww.a(ud0, false);
                    }
                    if (h61.d || !z3) {
                        return;
                    }
                    B(ud0);
                    return;
                }
                return;
            }
        }
        h61.h.c(new G61(ud0, true, z2));
    }

    public final void x(UD0 ud0, boolean z, boolean z2) {
        H61 h61 = this.x0;
        if (!z) {
            h61.getClass();
            int C = AbstractC8195vw.C(ud0.k0.c);
            if (C == 0 || C == 1 || C == 2 || C == 3) {
                return;
            }
            if (C != 4) {
                throw new RuntimeException();
            }
            C3016bE0 c3016bE0 = ud0.k0;
            if (!z2 && ud0.F() == c3016bE0.r.g0 && (c3016bE0.d || c3016bE0.e)) {
                return;
            }
            c3016bE0.e = true;
            c3016bE0.f = true;
            if (!ud0.t0 && c3016bE0.r.g0) {
                UD0 s = ud0.s();
                if ((s == null || !s.k0.e) && (s == null || !s.k0.d)) {
                    h61.b.a(ud0, false);
                }
                if (h61.d) {
                    return;
                }
                B(null);
                return;
            }
            return;
        }
        h61.getClass();
        int C2 = AbstractC8195vw.C(ud0.k0.c);
        if (C2 != 0) {
            if (C2 == 1) {
                return;
            }
            if (C2 != 2) {
                if (C2 == 3) {
                    return;
                }
                if (C2 != 4) {
                    throw new RuntimeException();
                }
            }
        }
        C3016bE0 c3016bE02 = ud0.k0;
        if ((c3016bE02.g || c3016bE02.h) && !z2) {
            return;
        }
        c3016bE02.h = true;
        c3016bE02.i = true;
        c3016bE02.e = true;
        c3016bE02.f = true;
        if (ud0.t0) {
            return;
        }
        UD0 s2 = ud0.s();
        boolean b = TX2.b(ud0.G(), Boolean.TRUE);
        WW ww = h61.b;
        if (b && ((s2 == null || !s2.k0.g) && (s2 == null || !s2.k0.h))) {
            ww.a(ud0, true);
        } else if (ud0.F() && ((s2 == null || !s2.k0.e) && (s2 == null || !s2.k0.d))) {
            ww.a(ud0, false);
        }
        if (h61.d) {
            return;
        }
        B(null);
    }

    public final void y() {
        C7357sa c7357sa = this.c0;
        c7357sa.y = true;
        if (c7357sa.t() && !c7357sa.J) {
            c7357sa.J = true;
            c7357sa.l.post(c7357sa.K);
        }
        ViewOnAttachStateChangeListenerC0522Fa viewOnAttachStateChangeListenerC0522Fa = this.d0;
        viewOnAttachStateChangeListenerC0522Fa.U = true;
        if (!viewOnAttachStateChangeListenerC0522Fa.c() || viewOnAttachStateChangeListenerC0522Fa.c0) {
            return;
        }
        viewOnAttachStateChangeListenerC0522Fa.c0 = true;
        viewOnAttachStateChangeListenerC0522Fa.X.post(viewOnAttachStateChangeListenerC0522Fa.d0);
    }

    public final void z() {
        if (this.F0) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (currentAnimationTimeMillis != this.E0) {
            this.E0 = currentAnimationTimeMillis;
            InterfaceC4687hu interfaceC4687hu = this.i1;
            float[] fArr = this.C0;
            interfaceC4687hu.a(this, fArr);
            WX2.h(fArr, this.D0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.A0;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.G0 = HO2.a(f - iArr[0], f2 - iArr[1]);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    /* renamed from: getAccessibilityManager, reason: merged with bridge method [inline-methods] */
    public B9 m4x7e922ef5() {
        return this.e0;
    }

    /* renamed from: getClipboardManager, reason: merged with bridge method [inline-methods] */
    public L9 m5x98bdcad() {
        return this.q0;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = i;
        generateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, generateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}
