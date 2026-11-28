package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;

/* renamed from: sv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7444sv2 extends View {
    public static final C4599hY a0 = new C4599hY(3);
    public final View N;
    public final C4205fz O;
    public final C3954ez P;
    public boolean Q;
    public Outline R;
    public boolean S;
    public PW T;
    public HD0 U;
    public InterfaceC0543Ff0 V;
    public C1183Lj0 W;

    public C7444sv2(View view, C4205fz c4205fz, C3954ez c3954ez) {
        super(view.getContext());
        this.N = view;
        this.O = c4205fz;
        this.P = c3954ez;
        setOutlineProvider(a0);
        this.S = true;
        this.T = AbstractC6293oJ2.a;
        this.U = HD0.N;
        InterfaceC1286Mj0.a.getClass();
        this.V = C0551Fh0.a0;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C4205fz c4205fz = this.O;
        H9 h9 = c4205fz.a;
        Canvas canvas2 = h9.a;
        h9.a = canvas;
        PW pw = this.T;
        HD0 hd0 = this.U;
        long a = KZ2.a(getWidth(), getHeight());
        C1183Lj0 c1183Lj0 = this.W;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.V;
        C3954ez c3954ez = this.P;
        PW v = c3954ez.F().v();
        HD0 z = c3954ez.F().z();
        InterfaceC2489Xy t = c3954ez.F().t();
        long C = c3954ez.F().C();
        C1183Lj0 c1183Lj02 = (C1183Lj0) c3954ez.F().P;
        C4526hF2 F = c3954ez.F();
        F.R(pw);
        F.T(hd0);
        F.Q(h9);
        F.U(a);
        F.P = c1183Lj0;
        h9.o();
        try {
            interfaceC0543Ff0.l(c3954ez);
            h9.k();
            C4526hF2 F2 = c3954ez.F();
            F2.R(v);
            F2.T(z);
            F2.Q(t);
            F2.U(C);
            F2.P = c1183Lj02;
            c4205fz.a.a = canvas2;
            this.Q = false;
        } catch (Throwable th) {
            h9.k();
            C4526hF2 F3 = c3954ez.F();
            F3.R(v);
            F3.T(z);
            F3.Q(t);
            F3.U(C);
            F3.P = c1183Lj02;
            throw th;
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.S;
    }

    public final C4205fz getCanvasHolder() {
        return this.O;
    }

    public final View getOwnerView() {
        return this.N;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.S;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.Q) {
            return;
        }
        this.Q = true;
        super.invalidate();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z) {
        if (this.S != z) {
            this.S = z;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z) {
        this.Q = z;
    }
}
