package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* loaded from: classes.dex */
public final class XI1 implements NX {
    public final RenderNode a = WI1.c();

    @Override // defpackage.NX
    public final void A(C4205fz c4205fz, InterfaceC5424kq1 interfaceC5424kq1, C7463t00 c7463t00) {
        RecordingCanvas beginRecording;
        beginRecording = this.a.beginRecording();
        H9 h9 = c4205fz.a;
        Canvas canvas = h9.a;
        h9.a = beginRecording;
        if (interfaceC5424kq1 != null) {
            h9.o();
            h9.d(interfaceC5424kq1, 1);
        }
        c7463t00.l(h9);
        if (interfaceC5424kq1 != null) {
            h9.k();
        }
        c4205fz.a.a = canvas;
        this.a.endRecording();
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
        int right;
        right = this.a.getRight();
        return right;
    }

    @Override // defpackage.NX
    public final boolean E() {
        boolean clipToOutline;
        clipToOutline = this.a.getClipToOutline();
        return clipToOutline;
    }

    @Override // defpackage.NX
    public final void F(int i) {
        this.a.offsetTopAndBottom(i);
    }

    @Override // defpackage.NX
    public final void G(boolean z) {
        this.a.setClipToOutline(z);
    }

    @Override // defpackage.NX
    public final void H(int i) {
        RenderNode renderNode = this.a;
        if (C8499x9.p(i, 1)) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (C8499x9.p(i, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.NX
    public final void I(int i) {
        this.a.setSpotShadowColor(i);
    }

    @Override // defpackage.NX
    public final boolean J() {
        boolean hasOverlappingRendering;
        hasOverlappingRendering = this.a.setHasOverlappingRendering(true);
        return hasOverlappingRendering;
    }

    @Override // defpackage.NX
    public final void K(Matrix matrix) {
        this.a.getMatrix(matrix);
    }

    @Override // defpackage.NX
    public final float L() {
        float elevation;
        elevation = this.a.getElevation();
        return elevation;
    }

    @Override // defpackage.NX
    public final int a() {
        int height;
        height = this.a.getHeight();
        return height;
    }

    @Override // defpackage.NX
    public final int b() {
        int width;
        width = this.a.getWidth();
        return width;
    }

    @Override // defpackage.NX
    public final float c() {
        float alpha;
        alpha = this.a.getAlpha();
        return alpha;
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
        if (Build.VERSION.SDK_INT >= 31) {
            YI1.a.a(this.a, null);
        }
    }

    @Override // defpackage.NX
    public final void g(float f) {
        this.a.setRotationZ(f);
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
        this.a.discardDisplayList();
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
        this.a.setCameraDistance(f);
    }

    @Override // defpackage.NX
    public final boolean n() {
        boolean hasDisplayList;
        hasDisplayList = this.a.hasDisplayList();
        return hasDisplayList;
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
        this.a.offsetLeftAndRight(i);
    }

    @Override // defpackage.NX
    public final int r() {
        int bottom;
        bottom = this.a.getBottom();
        return bottom;
    }

    @Override // defpackage.NX
    public final boolean s() {
        boolean clipToBounds;
        clipToBounds = this.a.getClipToBounds();
        return clipToBounds;
    }

    @Override // defpackage.NX
    public final void t(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // defpackage.NX
    public final int u() {
        int top;
        top = this.a.getTop();
        return top;
    }

    @Override // defpackage.NX
    public final int v() {
        int left;
        left = this.a.getLeft();
        return left;
    }

    @Override // defpackage.NX
    public final void w(float f) {
        this.a.setPivotX(f);
    }

    @Override // defpackage.NX
    public final void x(boolean z) {
        this.a.setClipToBounds(z);
    }

    @Override // defpackage.NX
    public final boolean y(int i, int i2, int i3, int i4) {
        boolean position;
        position = this.a.setPosition(i, i2, i3, i4);
        return position;
    }

    @Override // defpackage.NX
    public final void z(int i) {
        this.a.setAmbientShadowColor(i);
    }
}
