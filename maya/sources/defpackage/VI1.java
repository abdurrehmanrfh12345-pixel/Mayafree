package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;

/* loaded from: classes.dex */
public final class VI1 implements NX {
    public static boolean g = true;
    public final RenderNode a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;

    public VI1(C4105fa c4105fa) {
        RenderNode create = RenderNode.create("Compose", c4105fa);
        this.a = create;
        if (g) {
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
                C3287cJ1 c3287cJ1 = C3287cJ1.a;
                c3287cJ1.c(create, c3287cJ1.a(create));
                c3287cJ1.d(create, c3287cJ1.b(create));
            }
            C2786aJ1.a.a(create);
            create.setLayerType(0);
            create.setHasOverlappingRendering(create.hasOverlappingRendering());
            g = false;
        }
    }

    @Override // defpackage.NX
    public final void A(C4205fz c4205fz, InterfaceC5424kq1 interfaceC5424kq1, C7463t00 c7463t00) {
        DisplayListCanvas start = this.a.start(b(), a());
        Canvas w = c4205fz.a().w();
        c4205fz.a().x((Canvas) start);
        H9 a = c4205fz.a();
        if (interfaceC5424kq1 != null) {
            a.o();
            a.d(interfaceC5424kq1, 1);
        }
        c7463t00.l(a);
        if (interfaceC5424kq1 != null) {
            a.k();
        }
        c4205fz.a().x(w);
        this.a.end(start);
    }

    @Override // defpackage.NX
    public final void B(float f) {
        this.a.setPivotY(f);
    }

    @Override // defpackage.NX
    public final void C(float f) {
        this.a.setElevation(f);
    }

    @Override // defpackage.NX
    public final int D() {
        return this.d;
    }

    @Override // defpackage.NX
    public final boolean E() {
        return this.a.getClipToOutline();
    }

    @Override // defpackage.NX
    public final void F(int i) {
        this.c += i;
        this.e += i;
        this.a.offsetTopAndBottom(i);
    }

    @Override // defpackage.NX
    public final void G(boolean z) {
        this.a.setClipToOutline(z);
    }

    @Override // defpackage.NX
    public final void H(int i) {
        if (C8499x9.p(i, 1)) {
            this.a.setLayerType(2);
            this.a.setHasOverlappingRendering(true);
        } else if (C8499x9.p(i, 2)) {
            this.a.setLayerType(0);
            this.a.setHasOverlappingRendering(false);
        } else {
            this.a.setLayerType(0);
            this.a.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.NX
    public final void I(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            C3287cJ1.a.d(this.a, i);
        }
    }

    @Override // defpackage.NX
    public final boolean J() {
        return this.a.setHasOverlappingRendering(true);
    }

    @Override // defpackage.NX
    public final void K(Matrix matrix) {
        this.a.getMatrix(matrix);
    }

    @Override // defpackage.NX
    public final float L() {
        return this.a.getElevation();
    }

    @Override // defpackage.NX
    public final int a() {
        return this.e - this.c;
    }

    @Override // defpackage.NX
    public final int b() {
        return this.d - this.b;
    }

    @Override // defpackage.NX
    public final float c() {
        return this.a.getAlpha();
    }

    @Override // defpackage.NX
    public final void d(float f) {
        this.a.setRotationY(f);
    }

    @Override // defpackage.NX
    public final void e(float f) {
        this.a.setAlpha(f);
    }

    @Override // defpackage.NX
    public final void f() {
    }

    @Override // defpackage.NX
    public final void g(float f) {
        this.a.setRotation(f);
    }

    @Override // defpackage.NX
    public final void h(float f) {
        this.a.setTranslationY(f);
    }

    @Override // defpackage.NX
    public final void i(float f) {
        this.a.setScaleX(f);
    }

    @Override // defpackage.NX
    public final void j() {
        C2786aJ1.a.a(this.a);
    }

    @Override // defpackage.NX
    public final void k(float f) {
        this.a.setTranslationX(f);
    }

    @Override // defpackage.NX
    public final void l(float f) {
        this.a.setScaleY(f);
    }

    @Override // defpackage.NX
    public final void m(float f) {
        this.a.setCameraDistance(-f);
    }

    @Override // defpackage.NX
    public final boolean n() {
        return this.a.isValid();
    }

    @Override // defpackage.NX
    public final void o(Outline outline) {
        this.a.setOutline(outline);
    }

    @Override // defpackage.NX
    public final void p(float f) {
        this.a.setRotationX(f);
    }

    @Override // defpackage.NX
    public final void q(int i) {
        this.b += i;
        this.d += i;
        this.a.offsetLeftAndRight(i);
    }

    @Override // defpackage.NX
    public final int r() {
        return this.e;
    }

    @Override // defpackage.NX
    public final boolean s() {
        return this.f;
    }

    @Override // defpackage.NX
    public final void t(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.a);
    }

    @Override // defpackage.NX
    public final int u() {
        return this.c;
    }

    @Override // defpackage.NX
    public final int v() {
        return this.b;
    }

    @Override // defpackage.NX
    public final void w(float f) {
        this.a.setPivotX(f);
    }

    @Override // defpackage.NX
    public final void x(boolean z) {
        this.f = z;
        this.a.setClipToBounds(z);
    }

    @Override // defpackage.NX
    public final boolean y(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        return this.a.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.NX
    public final void z(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            C3287cJ1.a.c(this.a, i);
        }
    }
}
