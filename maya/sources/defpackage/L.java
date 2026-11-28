package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.getmaya.android.R;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class L extends ViewGroup {
    public WeakReference N;
    public IBinder O;
    public AF2 P;
    public VO Q;
    public C5241k62 R;
    public boolean S;
    public boolean T;
    public boolean U;

    public /* synthetic */ L(Context context) {
        this(context, null, 0);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(VO vo) {
        if (this.Q != vo) {
            this.Q = vo;
            if (vo != null) {
                this.N = null;
            }
            AF2 af2 = this.P;
            if (af2 != null) {
                af2.a();
                this.P = null;
                if (isAttachedToWindow()) {
                    e();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.O != iBinder) {
            this.O = iBinder;
            this.N = null;
        }
    }

    public abstract void a(int i, TO to);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void b() {
        if (this.T) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.Q == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.".toString());
        }
        e();
    }

    public final void d() {
        AF2 af2 = this.P;
        if (af2 != null) {
            af2.a();
        }
        this.P = null;
        requestLayout();
    }

    public final void e() {
        if (this.P == null) {
            try {
                this.T = true;
                this.P = DF2.a(this, h(), new C5802mM(new K(this, 0), true, -656146368));
            } finally {
                this.T = false;
            }
        }
    }

    public void f(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void g(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    public final boolean getHasComposition() {
        return this.P != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.S;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        if (r2 > 0) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Type inference failed for: r0v0, types: [VO] */
    /* JADX WARN: Type inference failed for: r0v1, types: [VO] */
    /* JADX WARN: Type inference failed for: r0v17, types: [rF1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [VO] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [uc] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final VO h() {
        InterfaceC5580lT interfaceC5580lT;
        ?? r4;
        VO vo;
        C7025rF1 c7025rF1 = this.Q;
        if (c7025rF1 == 0) {
            c7025rF1 = AbstractC9022zE2.b(this);
            if (c7025rF1 == 0) {
                ViewParent parent = getParent();
                c7025rF1 = c7025rF1;
                while (c7025rF1 == 0 && (parent instanceof View)) {
                    VO b = AbstractC9022zE2.b((View) parent);
                    parent = parent.getParent();
                    c7025rF1 = b;
                }
            }
            if (c7025rF1 != 0) {
                Object obj = (!(c7025rF1 instanceof C7025rF1) || ((EnumC5526lF1) c7025rF1.r.getValue()).compareTo(EnumC5526lF1.O) > 0) ? c7025rF1 : null;
                if (obj != null) {
                    this.N = new WeakReference(obj);
                }
            } else {
                c7025rF1 = 0;
            }
            if (c7025rF1 == 0) {
                WeakReference weakReference = this.N;
                if (weakReference != null && (vo = (VO) weakReference.get()) != null) {
                    boolean z = vo instanceof C7025rF1;
                    c7025rF1 = vo;
                    if (z) {
                        int compareTo = ((EnumC5526lF1) ((C7025rF1) vo).r.getValue()).compareTo(EnumC5526lF1.O);
                        c7025rF1 = vo;
                    }
                    if (c7025rF1 == 0) {
                        if (!isAttachedToWindow()) {
                            EX2.e("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                            throw null;
                        }
                        Object parent2 = getParent();
                        View view = this;
                        while (parent2 instanceof View) {
                            View view2 = (View) parent2;
                            if (view2.getId() == 16908290) {
                                break;
                            }
                            view = view2;
                            parent2 = view2.getParent();
                        }
                        VO b2 = AbstractC9022zE2.b(view);
                        if (b2 == null) {
                            ((C6773qE2) AbstractC7272sE2.a.get()).getClass();
                            F30 f30 = F30.N;
                            C0021Ae2 c0021Ae2 = C7365sc.Y;
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                interfaceC5580lT = (InterfaceC5580lT) C7365sc.Y.getValue();
                            } else {
                                interfaceC5580lT = (InterfaceC5580lT) C7365sc.Z.get();
                                if (interfaceC5580lT == null) {
                                    throw new IllegalStateException("no AndroidUiDispatcher for this thread".toString());
                                }
                            }
                            InterfaceC5580lT I = interfaceC5580lT.I(f30);
                            InterfaceC1359Nb1 interfaceC1359Nb1 = (InterfaceC1359Nb1) I.P(C3841eW2.U);
                            if (interfaceC1359Nb1 != null) {
                                C7865uc c7865uc = new C7865uc(interfaceC1359Nb1);
                                C0311Cz0 c0311Cz0 = (C0311Cz0) c7865uc.P;
                                synchronized (c0311Cz0.b) {
                                    c0311Cz0.a = false;
                                    r4 = c7865uc;
                                }
                            } else {
                                r4 = 0;
                            }
                            ?? obj2 = new Object();
                            InterfaceC5580lT interfaceC5580lT2 = (InterfaceC1983Tb1) I.P(C8356wZ2.V);
                            if (interfaceC5580lT2 == null) {
                                interfaceC5580lT2 = new C2087Ub1();
                                obj2.N = interfaceC5580lT2;
                            }
                            if (r4 != 0) {
                                f30 = r4;
                            }
                            InterfaceC5580lT I2 = I.I(f30).I(interfaceC5580lT2);
                            C7025rF1 c7025rF12 = new C7025rF1(I2);
                            synchronized (c7025rF12.b) {
                                c7025rF12.q = true;
                            }
                            AS a = AbstractC5815mP0.a(I2);
                            InterfaceC9036zI0 b3 = AbstractC6829qS2.b(view);
                            BI0 f = b3 != null ? b3.f() : null;
                            if (f == null) {
                                EX2.f("ViewTreeLifecycleOwner not found from " + view);
                                throw null;
                            }
                            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC7522tE2(view, c7025rF12));
                            f.a(new C8522xE2(a, r4, c7025rF12, obj2, view));
                            view.setTag(R.id.androidx_compose_ui_view_composition_context, c7025rF12);
                            C7644tj0 c7644tj0 = C7644tj0.N;
                            Handler handler = view.getHandler();
                            int i = AbstractC2901am0.a;
                            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5107ja(KX2.d(c7644tj0, new C2646Zl0(handler, "windowRecomposer cleanup", false).R, 0, new C7022rE2(c7025rF12, view, null), 2), 4));
                            c7025rF1 = c7025rF12;
                        } else {
                            if (!(b2 instanceof C7025rF1)) {
                                throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer".toString());
                            }
                            c7025rF1 = (C7025rF1) b2;
                        }
                        Object obj3 = ((EnumC5526lF1) c7025rF1.r.getValue()).compareTo(EnumC5526lF1.O) > 0 ? c7025rF1 : null;
                        if (obj3 != null) {
                            this.N = new WeakReference(obj3);
                        }
                    }
                }
                c7025rF1 = 0;
                if (c7025rF1 == 0) {
                }
            }
        }
        return c7025rF1;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.U || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        e();
        g(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i);
    }

    public final void setParentCompositionContext(VO vo) {
        setParentContext(vo);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.S = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((C4105fa) ((InterfaceC1723Qo1) childAt)).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.U = true;
    }

    public final void setViewCompositionStrategy(InterfaceC4943iv2 interfaceC4943iv2) {
        C5241k62 c5241k62 = this.R;
        if (c5241k62 != null) {
            c5241k62.a();
        }
        ((AbstractC4327gS2) interfaceC4943iv2).getClass();
        ViewOnAttachStateChangeListenerC5107ja viewOnAttachStateChangeListenerC5107ja = new ViewOnAttachStateChangeListenerC5107ja(this, 3);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC5107ja);
        Object obj = new Object();
        AbstractC5833mT2.t(this).a.add(obj);
        this.R = new C5241k62(this, viewOnAttachStateChangeListenerC5107ja, obj, 10);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public L(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setClipChildren(false);
        setClipToPadding(false);
        ViewOnAttachStateChangeListenerC5107ja viewOnAttachStateChangeListenerC5107ja = new ViewOnAttachStateChangeListenerC5107ja(this, 3);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC5107ja);
        Object obj = new Object();
        AbstractC5833mT2.t(this).a.add(obj);
        this.R = new C5241k62(this, viewOnAttachStateChangeListenerC5107ja, obj, 10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        b();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        b();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        b();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i, layoutParams);
    }
}
