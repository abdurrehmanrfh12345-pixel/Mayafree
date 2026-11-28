package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.getmaya.android.R;
import java.util.UUID;

/* loaded from: classes.dex */
public final class YA1 extends L {
    public InterfaceC0439Ef0 V;
    public C3005bB1 W;
    public String a0;
    public final View b0;
    public final C3160bo0 c0;
    public final WindowManager d0;
    public final WindowManager.LayoutParams e0;
    public InterfaceC2754aB1 f0;
    public HD0 g0;
    public final C3419cq1 h0;
    public final C3419cq1 i0;
    public C0099Ay0 j0;
    public final C2840aX k0;
    public final Rect l0;
    public final C7986v52 m0;
    public Object n0;
    public final C3419cq1 o0;
    public boolean p0;
    public final int[] q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YA1(InterfaceC0439Ef0 interfaceC0439Ef0, C3005bB1 c3005bB1, String str, View view, PW pw, InterfaceC2754aB1 interfaceC2754aB1, UUID uuid) {
        super(view.getContext());
        C3160bo0 c3160bo0 = Build.VERSION.SDK_INT >= 29 ? new C3160bo0(9) : new C3160bo0(9);
        this.V = interfaceC0439Ef0;
        this.W = c3005bB1;
        this.a0 = str;
        this.b0 = view;
        this.c0 = c3160bo0;
        this.d0 = (WindowManager) view.getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        C3005bB1 c3005bB12 = this.W;
        boolean b = AbstractC2293Wb.b(view);
        boolean z = c3005bB12.b;
        int i = c3005bB12.a;
        if (z && b) {
            i |= 8192;
        } else if (z && !b) {
            i &= -8193;
        }
        layoutParams.flags = i;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.e0 = layoutParams;
        this.f0 = interfaceC2754aB1;
        this.g0 = HD0.N;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.h0 = AbstractC6217o03.g(null, c7562tO2);
        this.i0 = AbstractC6217o03.g(null, c7562tO2);
        this.k0 = AbstractC6217o03.e(new C7450sx0(this, 28));
        this.l0 = new Rect();
        this.m0 = new C7986v52(new C1773Rb(this, 2));
        setId(android.R.id.content);
        AbstractC6829qS2.e(this, AbstractC6829qS2.b(view));
        AbstractC8078vS2.b(this, AbstractC8078vS2.a(view));
        AbstractC7578tS2.h(this, AbstractC7578tS2.d(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(pw.B((float) 8));
        setOutlineProvider(new C4599hY(2));
        this.o0 = AbstractC6217o03.g(AbstractC7301sM.a, c7562tO2);
        this.q0 = new int[2];
    }

    private final InterfaceC0959Jf0 getContent() {
        return (InterfaceC0959Jf0) this.o0.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    public final GD0 getParentLayoutCoordinates() {
        return (GD0) this.i0.getValue();
    }

    public static final /* synthetic */ GD0 i(YA1 ya1) {
        return ya1.getParentLayoutCoordinates();
    }

    private final void setContent(InterfaceC0959Jf0 interfaceC0959Jf0) {
        this.o0.setValue(interfaceC0959Jf0);
    }

    private final void setParentLayoutCoordinates(GD0 gd0) {
        this.i0.setValue(gd0);
    }

    @Override // defpackage.L
    public final void a(int i, TO to) {
        int i2;
        to.d0(-857613600);
        if ((i & 6) == 0) {
            i2 = (to.i(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && to.F()) {
            to.V();
        } else {
            getContent().j(to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(this, i, 18);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4 && this.W.c) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.V;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // defpackage.L
    public final void f(boolean z, int i, int i2, int i3, int i4) {
        super.f(z, i, i2, i3, i4);
        this.W.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.e0;
        layoutParams.width = childAt.getMeasuredWidth();
        layoutParams.height = childAt.getMeasuredHeight();
        this.c0.getClass();
        this.d0.updateViewLayout(this, layoutParams);
    }

    @Override // defpackage.L
    public final void g(int i, int i2) {
        this.W.getClass();
        super.g(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.k0.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.e0;
    }

    public final HD0 getParentLayoutDirection() {
        return this.g0;
    }

    /* renamed from: getPopupContentSize-bOM6tXw */
    public final C0411Dy0 m0x99e2a2d4() {
        return (C0411Dy0) this.h0.getValue();
    }

    public final InterfaceC2754aB1 getPositionProvider() {
        return this.f0;
    }

    @Override // defpackage.L
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.p0;
    }

    public L getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.a0;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void j(VO vo, InterfaceC0959Jf0 interfaceC0959Jf0) {
        setParentCompositionContext(vo);
        setContent(interfaceC0959Jf0);
        this.p0 = true;
    }

    public final void k(InterfaceC0439Ef0 interfaceC0439Ef0, C3005bB1 c3005bB1, String str, HD0 hd0) {
        int i;
        this.V = interfaceC0439Ef0;
        this.a0 = str;
        if (!TX2.b(this.W, c3005bB1)) {
            c3005bB1.getClass();
            WindowManager.LayoutParams layoutParams = this.e0;
            this.W = c3005bB1;
            boolean b = AbstractC2293Wb.b(this.b0);
            boolean z = c3005bB1.b;
            int i2 = c3005bB1.a;
            if (z && b) {
                i2 |= 8192;
            } else if (z && !b) {
                i2 &= -8193;
            }
            layoutParams.flags = i2;
            this.c0.getClass();
            this.d0.updateViewLayout(this, layoutParams);
        }
        int ordinal = hd0.ordinal();
        if (ordinal != 0) {
            i = 1;
            if (ordinal != 1) {
                throw new RuntimeException();
            }
        } else {
            i = 0;
        }
        super.setLayoutDirection(i);
    }

    public final void l() {
        GD0 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.I()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long V = parentLayoutCoordinates.V();
            long g = parentLayoutCoordinates.g(0L);
            C0099Ay0 a = NX2.a(MX2.a(Math.round(C7891ui1.e(g)), Math.round(C7891ui1.f(g))), V);
            if (a.equals(this.j0)) {
                return;
            }
            this.j0 = a;
            n();
        }
    }

    public final void m(GD0 gd0) {
        setParentLayoutCoordinates(gd0);
        l();
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, TG1] */
    public final void n() {
        C0411Dy0 m0x99e2a2d4;
        C0099Ay0 c0099Ay0 = this.j0;
        if (c0099Ay0 == null || (m0x99e2a2d4 = m0x99e2a2d4()) == null) {
            return;
        }
        C3160bo0 c3160bo0 = this.c0;
        c3160bo0.getClass();
        View view = this.b0;
        Rect rect = this.l0;
        view.getWindowVisibleDisplayFrame(rect);
        long a = OX2.a(rect.right - rect.left, rect.bottom - rect.top);
        ?? obj = new Object();
        obj.N = 0L;
        this.m0.c(this, C5690lu1.l0, new XA1(obj, this, c0099Ay0, a, m0x99e2a2d4.a));
        WindowManager.LayoutParams layoutParams = this.e0;
        long j = obj.N;
        layoutParams.x = (int) (j >> 32);
        layoutParams.y = (int) (j & 4294967295L);
        this.W.getClass();
        c3160bo0.D(this, (int) (a >> 32), (int) (a & 4294967295L));
        this.d0.updateViewLayout(this, layoutParams);
    }

    @Override // defpackage.L, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.m0.d();
        if (!this.W.c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.n0 == null) {
            this.n0 = AbstractC2868ae.a(this.V);
        }
        AbstractC2868ae.b(this, this.n0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C7986v52 c7986v52 = this.m0;
        C1267Me1 c1267Me1 = c7986v52.g;
        if (c1267Me1 != null) {
            c1267Me1.a();
        }
        c7986v52.b();
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC2868ae.c(this, this.n0);
        }
        this.n0 = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.W.d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            InterfaceC0439Ef0 interfaceC0439Ef0 = this.V;
            if (interfaceC0439Ef0 != null) {
                interfaceC0439Ef0.a();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        InterfaceC0439Ef0 interfaceC0439Ef02 = this.V;
        if (interfaceC0439Ef02 != null) {
            interfaceC0439Ef02.a();
        }
        return true;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }

    public final void setParentLayoutDirection(HD0 hd0) {
        this.g0 = hd0;
    }

    /* renamed from: setPopupContentSize-fhxjrPA */
    public final void m1x4a670db2(C0411Dy0 c0411Dy0) {
        this.h0.setValue(c0411Dy0);
    }

    public final void setPositionProvider(InterfaceC2754aB1 interfaceC2754aB1) {
        this.f0 = interfaceC2754aB1;
    }

    public final void setTestTag(String str) {
        this.a0 = str;
    }
}
