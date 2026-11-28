package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.os.Build;
import android.view.RenderNode;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Pj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1598Pj0 implements InterfaceC1286Mj0 {
    public static final AtomicBoolean z = new AtomicBoolean(true);
    public final C4205fz b;
    public final C3954ez c;
    public final RenderNode d;
    public long e;
    public Matrix f;
    public boolean g;
    public int h;
    public final int i;
    public float j;
    public boolean k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public long q;
    public long r;
    public float s;
    public float t;
    public float u;
    public float v;
    public boolean w;
    public boolean x;
    public boolean y;

    public C1598Pj0(View view, C4205fz c4205fz, C3954ez c3954ez) {
        this.b = c4205fz;
        this.c = c3954ez;
        RenderNode create = RenderNode.create("Compose", view);
        this.d = create;
        this.e = 0L;
        if (z.getAndSet(false)) {
            create.setScaleX(create.getScaleX());
            create.setScaleY(create.getScaleY());
            create.setTranslationX(create.getTranslationX());
            create.setTranslationY(create.getTranslationY());
            create.setElevation(create.getElevation());
            create.setRotation(create.getRotation());
            create.setRotationX(create.getRotationX());
            create.setRotationY(create.getRotationY());
            create.setCameraDistance(create.getCameraDistance());
            create.setPivotX(create.getPivotX());
            create.setPivotY(create.getPivotY());
            create.setClipToOutline(create.getClipToOutline());
            create.setClipToBounds(false);
            create.setAlpha(create.getAlpha());
            create.isValid();
            create.setLeftTopRightBottom(0, 0, 0, 0);
            create.offsetLeftAndRight(0);
            create.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                C3538dJ1 c3538dJ1 = C3538dJ1.a;
                c3538dJ1.c(create, c3538dJ1.a(create));
                c3538dJ1.d(create, c3538dJ1.b(create));
            }
            C3037bJ1.a.a(create);
            create.setLayerType(0);
            create.setHasOverlappingRendering(create.hasOverlappingRendering());
        }
        create.setClipToBounds(false);
        N(0);
        this.h = 0;
        this.i = 3;
        this.j = 1.0f;
        this.l = 1.0f;
        this.m = 1.0f;
        int i = ZK.i;
        this.q = AbstractC4965j03.b();
        this.r = AbstractC4965j03.b();
        this.v = 8.0f;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final int A() {
        return this.h;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float B() {
        return this.s;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void C(int i) {
        this.h = i;
        if (AbstractC7966v03.i(i, 1) || !AbstractC7348sX2.a(this.i, 3)) {
            N(1);
        } else {
            N(this.h);
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void D(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.r = j;
            C3538dJ1.a.d(this.d, AbstractC5216k03.j(j));
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final Matrix E() {
        Matrix matrix = this.f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f = matrix;
        }
        this.d.getMatrix(matrix);
        return matrix;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float F() {
        return this.t;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float G() {
        return this.p;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float H() {
        return this.m;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float I() {
        return this.u;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final int J() {
        return this.i;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void K(long j) {
        if (HO2.g(j)) {
            this.k = true;
            this.d.setPivotX(C0411Dy0.c(this.e) / 2.0f);
            this.d.setPivotY(C0411Dy0.b(this.e) / 2.0f);
        } else {
            this.k = false;
            this.d.setPivotX(C7891ui1.e(j));
            this.d.setPivotY(C7891ui1.f(j));
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final long L() {
        return this.q;
    }

    public final void M() {
        boolean z2 = this.w;
        boolean z3 = false;
        boolean z4 = z2 && !this.g;
        if (z2 && this.g) {
            z3 = true;
        }
        if (z4 != this.x) {
            this.x = z4;
            this.d.setClipToBounds(z4);
        }
        if (z3 != this.y) {
            this.y = z3;
            this.d.setClipToOutline(z3);
        }
    }

    public final void N(int i) {
        RenderNode renderNode = this.d;
        if (AbstractC7966v03.i(i, 1)) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        } else if (AbstractC7966v03.i(i, 2)) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final boolean a() {
        return this.w;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float b() {
        return this.l;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float c() {
        return this.j;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void d(float f) {
        this.t = f;
        this.d.setRotationY(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void e(float f) {
        this.j = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void f() {
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void g(float f) {
        this.u = f;
        this.d.setRotation(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void h(float f) {
        this.o = f;
        this.d.setTranslationY(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void i(float f) {
        this.l = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void j() {
        C3037bJ1.a.a(this.d);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void k(float f) {
        this.n = f;
        this.d.setTranslationX(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void l(float f) {
        this.m = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void m(float f) {
        this.v = f;
        this.d.setCameraDistance(-f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final boolean n() {
        return this.d.isValid();
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void o(Outline outline) {
        this.d.setOutline(outline);
        this.g = outline != null;
        M();
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void p(float f) {
        this.s = f;
        this.d.setRotationX(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void q(float f) {
        this.p = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float r() {
        return this.o;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final long s() {
        return this.r;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void t(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.q = j;
            C3538dJ1.a.c(this.d, AbstractC5216k03.j(j));
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float u() {
        return this.v;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void v(long j, int i, int i2) {
        this.d.setLeftTopRightBottom(i, i2, C0411Dy0.c(j) + i, C0411Dy0.b(j) + i2);
        if (C0411Dy0.a(this.e, j)) {
            return;
        }
        if (this.k) {
            this.d.setPivotX(C0411Dy0.c(j) / 2.0f);
            this.d.setPivotY(C0411Dy0.b(j) / 2.0f);
        }
        this.e = j;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float w() {
        return this.n;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void x(PW pw, HD0 hd0, C1183Lj0 c1183Lj0, InterfaceC0543Ff0 interfaceC0543Ff0) {
        Canvas start = this.d.start(C0411Dy0.c(this.e), C0411Dy0.b(this.e));
        try {
            C4205fz c4205fz = this.b;
            Canvas w = c4205fz.a().w();
            c4205fz.a().x(start);
            H9 a = c4205fz.a();
            C3954ez c3954ez = this.c;
            long c = OX2.c(this.e);
            PW v = c3954ez.F().v();
            HD0 z2 = c3954ez.F().z();
            InterfaceC2489Xy t = c3954ez.F().t();
            long C = c3954ez.F().C();
            C1183Lj0 x = c3954ez.F().x();
            C4526hF2 F = c3954ez.F();
            F.R(pw);
            F.T(hd0);
            F.Q(a);
            F.U(c);
            F.S(c1183Lj0);
            a.o();
            try {
                interfaceC0543Ff0.l(c3954ez);
                a.k();
                C4526hF2 F2 = c3954ez.F();
                F2.R(v);
                F2.T(z2);
                F2.Q(t);
                F2.U(C);
                F2.S(x);
                c4205fz.a().x(w);
            } catch (Throwable th) {
                a.k();
                C4526hF2 F3 = c3954ez.F();
                F3.R(v);
                F3.T(z2);
                F3.Q(t);
                F3.U(C);
                F3.S(x);
                throw th;
            }
        } finally {
            this.d.end(start);
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void y(InterfaceC2489Xy interfaceC2489Xy) {
        I9.a(interfaceC2489Xy).drawRenderNode(this.d);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void z(boolean z2) {
        this.w = z2;
        M();
    }
}
