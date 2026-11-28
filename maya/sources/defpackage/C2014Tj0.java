package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;

/* renamed from: Tj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2014Tj0 implements InterfaceC1286Mj0 {
    public static final C1910Sj0 A = new Canvas();
    public final W00 b;
    public final C4205fz c;
    public final C7444sv2 d;
    public final Resources e;
    public final Rect f;
    public int g;
    public int h;
    public long i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final int m;
    public int n;
    public float o;
    public boolean p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public long v;
    public long w;
    public float x;
    public float y;
    public float z;

    public C2014Tj0(W00 w00) {
        C4205fz c4205fz = new C4205fz();
        C3954ez c3954ez = new C3954ez();
        this.b = w00;
        this.c = c4205fz;
        C7444sv2 c7444sv2 = new C7444sv2(w00, c4205fz, c3954ez);
        this.d = c7444sv2;
        this.e = w00.getResources();
        this.f = new Rect();
        w00.addView(c7444sv2);
        c7444sv2.setClipBounds(null);
        this.i = 0L;
        View.generateViewId();
        this.m = 3;
        this.n = 0;
        this.o = 1.0f;
        this.q = 1.0f;
        this.r = 1.0f;
        long j = ZK.b;
        this.v = j;
        this.w = j;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final int A() {
        return this.n;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float B() {
        return this.x;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void C(int i) {
        this.n = i;
        if (AbstractC7966v03.i(i, 1) || (!AbstractC7348sX2.a(this.m, 3))) {
            M(1);
        } else {
            M(this.n);
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void D(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.w = j;
            C8694xv2.a.c(this.d, AbstractC5216k03.j(j));
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final Matrix E() {
        return this.d.getMatrix();
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float F() {
        return this.y;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float G() {
        return this.u;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float H() {
        return this.r;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float I() {
        return this.z;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final int J() {
        return this.m;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void K(long j) {
        boolean g = HO2.g(j);
        C7444sv2 c7444sv2 = this.d;
        if (!g) {
            this.p = false;
            c7444sv2.setPivotX(C7891ui1.e(j));
            c7444sv2.setPivotY(C7891ui1.f(j));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                C8694xv2.a.a(c7444sv2);
                return;
            }
            this.p = true;
            c7444sv2.setPivotX(((int) (this.i >> 32)) / 2.0f);
            c7444sv2.setPivotY(((int) (this.i & 4294967295L)) / 2.0f);
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final long L() {
        return this.v;
    }

    public final void M(int i) {
        boolean z = true;
        boolean i2 = AbstractC7966v03.i(i, 1);
        C7444sv2 c7444sv2 = this.d;
        if (i2) {
            c7444sv2.setLayerType(2, null);
        } else if (AbstractC7966v03.i(i, 2)) {
            c7444sv2.setLayerType(0, null);
            z = false;
        } else {
            c7444sv2.setLayerType(0, null);
        }
        c7444sv2.setCanUseCompositingLayer$ui_graphics_release(z);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final boolean a() {
        return this.l || this.d.getClipToOutline();
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float b() {
        return this.q;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float c() {
        return this.o;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void d(float f) {
        this.y = f;
        this.d.setRotationY(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void e(float f) {
        this.o = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void f() {
        if (Build.VERSION.SDK_INT >= 31) {
            C9194zv2.a.a(this.d, null);
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void g(float f) {
        this.z = f;
        this.d.setRotation(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void h(float f) {
        this.t = f;
        this.d.setTranslationY(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void i(float f) {
        this.q = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void j() {
        this.b.removeViewInLayout(this.d);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void k(float f) {
        this.s = f;
        this.d.setTranslationX(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void l(float f) {
        this.r = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void m(float f) {
        this.d.setCameraDistance(f * this.e.getDisplayMetrics().densityDpi);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void o(Outline outline) {
        C7444sv2 c7444sv2 = this.d;
        c7444sv2.R = outline;
        c7444sv2.invalidateOutline();
        if (a() && outline != null) {
            c7444sv2.setClipToOutline(true);
            if (this.l) {
                this.l = false;
                this.j = true;
            }
        }
        this.k = outline != null;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void p(float f) {
        this.x = f;
        this.d.setRotationX(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void q(float f) {
        this.u = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float r() {
        return this.t;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final long s() {
        return this.w;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void t(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.v = j;
            C8694xv2.a.b(this.d, AbstractC5216k03.j(j));
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float u() {
        return this.d.getCameraDistance() / this.e.getDisplayMetrics().densityDpi;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void v(long j, int i, int i2) {
        boolean a = C0411Dy0.a(this.i, j);
        C7444sv2 c7444sv2 = this.d;
        if (a) {
            int i3 = this.g;
            if (i3 != i) {
                c7444sv2.offsetLeftAndRight(i - i3);
            }
            int i4 = this.h;
            if (i4 != i2) {
                c7444sv2.offsetTopAndBottom(i2 - i4);
            }
        } else {
            if (a()) {
                this.j = true;
            }
            int i5 = (int) (j >> 32);
            int i6 = (int) (4294967295L & j);
            c7444sv2.layout(i, i2, i + i5, i2 + i6);
            this.i = j;
            if (this.p) {
                c7444sv2.setPivotX(i5 / 2.0f);
                c7444sv2.setPivotY(i6 / 2.0f);
            }
        }
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float w() {
        return this.s;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void x(PW pw, HD0 hd0, C1183Lj0 c1183Lj0, InterfaceC0543Ff0 interfaceC0543Ff0) {
        C7444sv2 c7444sv2 = this.d;
        ViewParent parent = c7444sv2.getParent();
        W00 w00 = this.b;
        if (parent == null) {
            w00.addView(c7444sv2);
        }
        c7444sv2.T = pw;
        c7444sv2.U = hd0;
        c7444sv2.V = interfaceC0543Ff0;
        c7444sv2.W = c1183Lj0;
        if (c7444sv2.isAttachedToWindow()) {
            c7444sv2.setVisibility(4);
            c7444sv2.setVisibility(0);
            try {
                C4205fz c4205fz = this.c;
                C1910Sj0 c1910Sj0 = A;
                H9 h9 = c4205fz.a;
                Canvas canvas = h9.a;
                h9.a = c1910Sj0;
                w00.a(h9, c7444sv2, c7444sv2.getDrawingTime());
                c4205fz.a.a = canvas;
            } catch (Throwable unused) {
            }
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void y(InterfaceC2489Xy interfaceC2489Xy) {
        Rect rect;
        boolean z = this.j;
        C7444sv2 c7444sv2 = this.d;
        if (z) {
            if (!a() || this.k) {
                rect = null;
            } else {
                rect = this.f;
                rect.left = 0;
                rect.top = 0;
                rect.right = c7444sv2.getWidth();
                rect.bottom = c7444sv2.getHeight();
            }
            c7444sv2.setClipBounds(rect);
        }
        Canvas canvas = I9.a;
        if (((H9) interfaceC2489Xy).a.isHardwareAccelerated()) {
            this.b.a(interfaceC2489Xy, c7444sv2, c7444sv2.getDrawingTime());
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void z(boolean z) {
        boolean z2 = false;
        this.l = z && !this.k;
        this.j = true;
        if (z && this.k) {
            z2 = true;
        }
        this.d.setClipToOutline(z2);
    }
}
