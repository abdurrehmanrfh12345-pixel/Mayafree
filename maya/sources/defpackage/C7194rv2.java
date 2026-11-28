package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.security.crypto.MasterKey;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: rv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7194rv2 extends View implements InterfaceC1619Po1 {
    public static final C4599hY f0 = new C4599hY(4);
    public static Method g0;
    public static Field h0;
    public static boolean i0;
    public static boolean j0;
    public final C4105fa N;
    public final V00 O;
    public InterfaceC0959Jf0 P;
    public InterfaceC0439Ef0 Q;
    public final C3912eo1 R;
    public boolean S;
    public Rect T;
    public boolean U;
    public boolean V;
    public final C4205fz W;
    public final CD0 a0;
    public long b0;
    public boolean c0;
    public final long d0;
    public int e0;

    public C7194rv2(C4105fa c4105fa, V00 v00, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(c4105fa.getContext());
        this.N = c4105fa;
        this.O = v00;
        this.P = interfaceC0959Jf0;
        this.Q = interfaceC0439Ef0;
        this.R = new C3912eo1();
        this.W = new C4205fz();
        this.a0 = new CD0(C8807yN1.s0);
        int i = C0269Co2.c;
        this.b0 = C0269Co2.b;
        this.c0 = true;
        setWillNotDraw(false);
        v00.addView(this);
        this.d0 = View.generateViewId();
    }

    private final InterfaceC5424kq1 getManualClipPath() {
        if (getClipToOutline()) {
            C3912eo1 c3912eo1 = this.R;
            if (!(!c3912eo1.g)) {
                c3912eo1.d();
                return c3912eo1.e;
            }
        }
        return null;
    }

    private final void setInvalidated(boolean z) {
        if (z != this.U) {
            this.U = z;
            this.N.r(this, z);
        }
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void a(TK1 tk1) {
        InterfaceC0439Ef0 interfaceC0439Ef0;
        int i = tk1.N | this.e0;
        if ((i & 4096) != 0) {
            long j = tk1.a0;
            this.b0 = j;
            setPivotX(C0269Co2.b(j) * getWidth());
            setPivotY(C0269Co2.c(this.b0) * getHeight());
        }
        if ((i & 1) != 0) {
            setScaleX(tk1.O);
        }
        if ((i & 2) != 0) {
            setScaleY(tk1.P);
        }
        if ((i & 4) != 0) {
            setAlpha(tk1.Q);
        }
        if ((i & 8) != 0) {
            setTranslationX(tk1.R);
        }
        if ((i & 16) != 0) {
            setTranslationY(tk1.S);
        }
        if ((i & 32) != 0) {
            setElevation(tk1.T);
        }
        if ((i & 1024) != 0) {
            setRotation(tk1.Y);
        }
        if ((i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
            setRotationX(tk1.W);
        }
        if ((i & 512) != 0) {
            setRotationY(tk1.X);
        }
        if ((i & 2048) != 0) {
            setCameraDistancePx(tk1.Z);
        }
        boolean z = true;
        boolean z2 = getManualClipPath() != null;
        boolean z3 = tk1.c0;
        C2366Wt0 c2366Wt0 = PO2.a;
        boolean z4 = z3 && tk1.b0 != c2366Wt0;
        if ((i & 24576) != 0) {
            this.S = z3 && tk1.b0 == c2366Wt0;
            m();
            setClipToOutline(z4);
        }
        boolean c = this.R.c(tk1.h0, tk1.Q, z4, tk1.T, tk1.e0);
        C3912eo1 c3912eo1 = this.R;
        if (c3912eo1.f) {
            setOutlineProvider(c3912eo1.b() != null ? f0 : null);
        }
        boolean z5 = getManualClipPath() != null;
        if (z2 != z5 || (z5 && c)) {
            invalidate();
        }
        if (!this.V && getElevation() > 0.0f && (interfaceC0439Ef0 = this.Q) != null) {
            interfaceC0439Ef0.a();
        }
        if ((i & 7963) != 0) {
            this.a0.c();
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int i3 = i & 64;
            C8444wv2 c8444wv2 = C8444wv2.a;
            if (i3 != 0) {
                c8444wv2.a(this, AbstractC5216k03.j(tk1.U));
            }
            if ((i & 128) != 0) {
                c8444wv2.b(this, AbstractC5216k03.j(tk1.V));
            }
        }
        if (i2 >= 31 && (131072 & i) != 0) {
            C8944yv2.a.a(this, null);
        }
        if ((i & 32768) != 0) {
            int i4 = tk1.d0;
            if (C8499x9.p(i4, 1)) {
                setLayerType(2, null);
            } else if (C8499x9.p(i4, 2)) {
                setLayerType(0, null);
                z = false;
            } else {
                setLayerType(0, null);
            }
            this.c0 = z;
        }
        this.e0 = tk1.N;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final long b(long j, boolean z) {
        CD0 cd0 = this.a0;
        if (!z) {
            return C4329gT0.b(j, cd0.b(this));
        }
        float[] a = cd0.a(this);
        if (a != null) {
            return C4329gT0.b(j, a);
        }
        return 9187343241974906880L;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void c(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (i == getWidth() && i2 == getHeight()) {
            return;
        }
        setPivotX(C0269Co2.b(this.b0) * i);
        setPivotY(C0269Co2.c(this.b0) * i2);
        setOutlineProvider(this.R.b() != null ? f0 : null);
        layout(getLeft(), getTop(), getLeft() + i, getTop() + i2);
        m();
        this.a0.c();
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void d(float[] fArr) {
        C4329gT0.g(fArr, this.a0.b(this));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        C4205fz c4205fz = this.W;
        H9 h9 = c4205fz.a;
        Canvas canvas2 = h9.a;
        h9.a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z = false;
        } else {
            h9.o();
            this.R.a(h9);
            z = true;
        }
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.P;
        if (interfaceC0959Jf0 != null) {
            interfaceC0959Jf0.j(h9, null);
        }
        if (z) {
            h9.k();
        }
        c4205fz.a.a = canvas2;
        setInvalidated(false);
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void e(C0536Fd1 c0536Fd1, boolean z) {
        CD0 cd0 = this.a0;
        if (!z) {
            C4329gT0.c(cd0.b(this), c0536Fd1);
            return;
        }
        float[] a = cd0.a(this);
        if (a != null) {
            C4329gT0.c(a, c0536Fd1);
            return;
        }
        c0536Fd1.b = 0.0f;
        c0536Fd1.c = 0.0f;
        c0536Fd1.d = 0.0f;
        c0536Fd1.e = 0.0f;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void f(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.O.addView(this);
        this.S = false;
        this.V = false;
        int i = C0269Co2.c;
        this.b0 = C0269Co2.b;
        this.P = interfaceC0959Jf0;
        this.Q = interfaceC0439Ef0;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void g(InterfaceC2489Xy interfaceC2489Xy, C1183Lj0 c1183Lj0) {
        boolean z = getElevation() > 0.0f;
        this.V = z;
        if (z) {
            interfaceC2489Xy.u();
        }
        this.O.a(interfaceC2489Xy, this, getDrawingTime());
        if (this.V) {
            interfaceC2489Xy.q();
        }
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final V00 getContainer() {
        return this.O;
    }

    public long getLayerId() {
        return this.d0;
    }

    public final C4105fa getOwnerView() {
        return this.N;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC6945qv2.a(this.N);
        }
        return -1L;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void h(float[] fArr) {
        float[] a = this.a0.a(this);
        if (a != null) {
            C4329gT0.g(fArr, a);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.c0;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void i() {
        setInvalidated(false);
        C4105fa c4105fa = this.N;
        c4105fa.p0 = true;
        this.P = null;
        this.Q = null;
        c4105fa.A(this);
        this.O.removeViewInLayout(this);
    }

    @Override // android.view.View, defpackage.InterfaceC1619Po1
    public final void invalidate() {
        if (this.U) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.N.invalidate();
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void j(long j) {
        int i = (int) (j >> 32);
        int left = getLeft();
        CD0 cd0 = this.a0;
        if (i != left) {
            offsetLeftAndRight(i - getLeft());
            cd0.c();
        }
        int i2 = (int) (j & 4294967295L);
        if (i2 != getTop()) {
            offsetTopAndBottom(i2 - getTop());
            cd0.c();
        }
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void k() {
        if (!this.U || j0) {
            return;
        }
        AbstractC5078jS2.f(this);
        setInvalidated(false);
    }

    @Override // defpackage.InterfaceC1619Po1
    public final boolean l(long j) {
        AbstractC3661do1 abstractC3661do1;
        float e = C7891ui1.e(j);
        float f = C7891ui1.f(j);
        if (this.S) {
            return 0.0f <= e && e < ((float) getWidth()) && 0.0f <= f && f < ((float) getHeight());
        }
        if (!getClipToOutline()) {
            return true;
        }
        C3912eo1 c3912eo1 = this.R;
        if (c3912eo1.m && (abstractC3661do1 = c3912eo1.c) != null) {
            return AbstractC7606tZ2.c(abstractC3661do1, C7891ui1.e(j), C7891ui1.f(j), null, null);
        }
        return true;
    }

    public final void m() {
        Rect rect;
        if (this.S) {
            Rect rect2 = this.T;
            if (rect2 == null) {
                this.T = new Rect(0, 0, getWidth(), getHeight());
            } else {
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.T;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setCameraDistancePx(float f) {
        setCameraDistance(f * getResources().getDisplayMetrics().densityDpi);
    }
}
