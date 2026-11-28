package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* renamed from: Rj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1806Rj0 implements InterfaceC1286Mj0 {
    public final C4205fz b;
    public final C3954ez c;
    public final RenderNode d;
    public long e;
    public Matrix f;
    public boolean g;
    public float h;
    public final int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public long o;
    public long p;
    public float q;
    public float r;
    public float s;
    public float t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;

    public C1806Rj0() {
        C4205fz c4205fz = new C4205fz();
        C3954ez c3954ez = new C3954ez();
        this.b = c4205fz;
        this.c = c3954ez;
        RenderNode o = AbstractC2963b10.o();
        this.d = o;
        this.e = 0L;
        o.setClipToBounds(false);
        N(o, 0);
        this.h = 1.0f;
        this.i = 3;
        this.j = 1.0f;
        this.k = 1.0f;
        long j = ZK.b;
        this.o = j;
        this.p = j;
        this.t = 8.0f;
        this.x = 0;
    }

    public static void N(RenderNode renderNode, int i) {
        if (AbstractC7966v03.i(i, 1)) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (AbstractC7966v03.i(i, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final int A() {
        return this.x;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float B() {
        return this.q;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void C(int i) {
        this.x = i;
        if (AbstractC7966v03.i(i, 1) || (!AbstractC7348sX2.a(this.i, 3))) {
            N(this.d, 1);
        } else {
            N(this.d, this.x);
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void D(long j) {
        this.p = j;
        this.d.setSpotShadowColor(AbstractC5216k03.j(j));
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
        return this.r;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float G() {
        return this.n;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float H() {
        return this.k;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float I() {
        return this.s;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final int J() {
        return this.i;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void K(long j) {
        if (HO2.g(j)) {
            this.d.resetPivot();
        } else {
            this.d.setPivotX(C7891ui1.e(j));
            this.d.setPivotY(C7891ui1.f(j));
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final long L() {
        return this.o;
    }

    public final void M() {
        boolean z = this.u;
        boolean z2 = false;
        boolean z3 = z && !this.g;
        if (z && this.g) {
            z2 = true;
        }
        if (z3 != this.v) {
            this.v = z3;
            this.d.setClipToBounds(z3);
        }
        if (z2 != this.w) {
            this.w = z2;
            this.d.setClipToOutline(z2);
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final boolean a() {
        return this.u;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float b() {
        return this.j;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float c() {
        return this.h;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void d(float f) {
        this.r = f;
        this.d.setRotationY(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void e(float f) {
        this.h = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void f() {
        if (Build.VERSION.SDK_INT >= 31) {
            C3788eJ1.a.a(this.d, null);
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void g(float f) {
        this.s = f;
        this.d.setRotationZ(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void h(float f) {
        this.m = f;
        this.d.setTranslationY(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void i(float f) {
        this.j = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void j() {
        this.d.discardDisplayList();
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void k(float f) {
        this.l = f;
        this.d.setTranslationX(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void l(float f) {
        this.k = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void m(float f) {
        this.t = f;
        this.d.setCameraDistance(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final boolean n() {
        boolean hasDisplayList;
        hasDisplayList = this.d.hasDisplayList();
        return hasDisplayList;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void o(Outline outline) {
        this.d.setOutline(outline);
        this.g = outline != null;
        M();
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void p(float f) {
        this.q = f;
        this.d.setRotationX(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void q(float f) {
        this.n = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float r() {
        return this.m;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final long s() {
        return this.p;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void t(long j) {
        this.o = j;
        this.d.setAmbientShadowColor(AbstractC5216k03.j(j));
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float u() {
        return this.t;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void v(long j, int i, int i2) {
        this.d.setPosition(i, i2, ((int) (j >> 32)) + i, ((int) (4294967295L & j)) + i2);
        this.e = OX2.c(j);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final float w() {
        return this.l;
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void x(PW pw, HD0 hd0, C1183Lj0 c1183Lj0, InterfaceC0543Ff0 interfaceC0543Ff0) {
        RecordingCanvas beginRecording;
        C3954ez c3954ez = this.c;
        beginRecording = this.d.beginRecording();
        try {
            C4205fz c4205fz = this.b;
            H9 h9 = c4205fz.a;
            Canvas canvas = h9.a;
            h9.a = beginRecording;
            C4526hF2 c4526hF2 = c3954ez.O;
            c4526hF2.R(pw);
            c4526hF2.T(hd0);
            c4526hF2.P = c1183Lj0;
            c4526hF2.U(this.e);
            c4526hF2.Q(h9);
            interfaceC0543Ff0.l(c3954ez);
            c4205fz.a.a = canvas;
        } finally {
            this.d.endRecording();
        }
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void y(InterfaceC2489Xy interfaceC2489Xy) {
        Canvas canvas = I9.a;
        ((H9) interfaceC2489Xy).a.drawRenderNode(this.d);
    }

    @Override // defpackage.InterfaceC1286Mj0
    public final void z(boolean z) {
        this.u = z;
        M();
    }
}
