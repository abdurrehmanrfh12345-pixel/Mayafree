package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;

/* loaded from: classes.dex */
public final class X00 extends JX2 implements Y00 {
    public final /* synthetic */ int b = 1;
    public final C2185Va c;
    public final C7972v20 d;
    public Object e;

    public X00(C2185Va c2185Va, C7972v20 c7972v20) {
        this.c = c2185Va;
        this.d = c7972v20;
    }

    public static boolean o(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int save = canvas.save();
        canvas.rotate(f);
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    public static boolean p(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(f);
        canvas.translate(C7891ui1.e(j), C7891ui1.f(j));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    @Override // defpackage.Y00
    public final void e(WD0 wd0) {
        RecordingCanvas beginRecording;
        float f;
        boolean z;
        int i;
        float f2;
        int i2;
        float f3;
        C7972v20 c7972v20 = this.d;
        C2185Va c2185Va = this.c;
        switch (this.b) {
            case 0:
                c2185Va.l(wd0.N.d());
                C3954ez c3954ez = wd0.N;
                if (C5716m02.e(c3954ez.d())) {
                    wd0.b();
                    return;
                }
                wd0.b();
                c2185Va.P.getValue();
                InterfaceC2489Xy t = c3954ez.O.t();
                Canvas canvas = I9.a;
                Canvas canvas2 = ((H9) t).a;
                boolean f4 = C7972v20.f(c7972v20.f);
                C1100Ko1 c1100Ko1 = (C1100Ko1) this.e;
                boolean p = f4 ? p(270.0f, HO2.a(-C5716m02.b(wd0.N.d()), wd0.B(c1100Ko1.b.a(wd0.getLayoutDirection()))), c7972v20.c(), canvas2) : false;
                if (C7972v20.f(c7972v20.d)) {
                    p = p(0.0f, HO2.a(0.0f, wd0.B(c1100Ko1.b.d())), c7972v20.e(), canvas2) || p;
                }
                if (C7972v20.f(c7972v20.g)) {
                    p = p(90.0f, HO2.a(0.0f, wd0.B(c1100Ko1.b.b(wd0.getLayoutDirection())) + (-((float) AbstractC4078fT0.e(C5716m02.d(wd0.N.d()))))), c7972v20.d(), canvas2) || p;
                }
                if (C7972v20.f(c7972v20.e)) {
                    EdgeEffect b = c7972v20.b();
                    float B = wd0.B(c1100Ko1.b.c());
                    C3954ez c3954ez2 = wd0.N;
                    p = p(180.0f, HO2.a(-C5716m02.d(c3954ez2.d()), (-C5716m02.b(c3954ez2.d())) + B), b, canvas2) || p;
                }
                if (p) {
                    c2185Va.f();
                    return;
                }
                return;
            default:
                c2185Va.l(wd0.N.d());
                C3954ez c3954ez3 = wd0.N;
                if (C5716m02.e(c3954ez3.d())) {
                    wd0.b();
                    return;
                }
                c2185Va.P.getValue();
                float B2 = wd0.B(SG.a);
                InterfaceC2489Xy t2 = c3954ez3.O.t();
                Canvas canvas3 = I9.a;
                Canvas canvas4 = ((H9) t2).a;
                boolean z2 = C7972v20.f(c7972v20.d) || C7972v20.g(c7972v20.h) || C7972v20.f(c7972v20.e) || C7972v20.g(c7972v20.i);
                boolean z3 = C7972v20.f(c7972v20.f) || C7972v20.g(c7972v20.j) || C7972v20.f(c7972v20.g) || C7972v20.g(c7972v20.k);
                if (z2 && z3) {
                    q().setPosition(0, 0, canvas4.getWidth(), canvas4.getHeight());
                } else if (z2) {
                    q().setPosition(0, 0, (AbstractC4078fT0.e(B2) * 2) + canvas4.getWidth(), canvas4.getHeight());
                } else {
                    if (!z3) {
                        wd0.b();
                        return;
                    }
                    q().setPosition(0, 0, canvas4.getWidth(), (AbstractC4078fT0.e(B2) * 2) + canvas4.getHeight());
                }
                beginRecording = q().beginRecording();
                if (C7972v20.g(c7972v20.j)) {
                    EdgeEffect edgeEffect = c7972v20.j;
                    if (edgeEffect == null) {
                        edgeEffect = c7972v20.a();
                        c7972v20.j = edgeEffect;
                    }
                    o(90.0f, edgeEffect, beginRecording);
                    edgeEffect.finish();
                }
                boolean f5 = C7972v20.f(c7972v20.f);
                C2405Xd c2405Xd = C2405Xd.a;
                if (f5) {
                    EdgeEffect c = c7972v20.c();
                    z = o(270.0f, c, beginRecording);
                    if (C7972v20.g(c7972v20.f)) {
                        float f6 = C7891ui1.f(c2185Va.e());
                        EdgeEffect edgeEffect2 = c7972v20.j;
                        if (edgeEffect2 == null) {
                            edgeEffect2 = c7972v20.a();
                            c7972v20.j = edgeEffect2;
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 >= 31) {
                            f3 = c2405Xd.b(c);
                            f = B2;
                            i2 = 1;
                        } else {
                            f = B2;
                            i2 = 1;
                            f3 = 0.0f;
                        }
                        float f7 = i2 - f6;
                        if (i3 >= 31) {
                            c2405Xd.c(edgeEffect2, f3, f7);
                        } else {
                            edgeEffect2.onPull(f3, f7);
                        }
                    } else {
                        f = B2;
                    }
                } else {
                    f = B2;
                    z = false;
                }
                if (C7972v20.g(c7972v20.h)) {
                    EdgeEffect edgeEffect3 = c7972v20.h;
                    if (edgeEffect3 == null) {
                        edgeEffect3 = c7972v20.a();
                        c7972v20.h = edgeEffect3;
                    }
                    o(180.0f, edgeEffect3, beginRecording);
                    edgeEffect3.finish();
                }
                if (C7972v20.f(c7972v20.d)) {
                    EdgeEffect e = c7972v20.e();
                    boolean z4 = o(0.0f, e, beginRecording) || z;
                    if (C7972v20.g(c7972v20.d)) {
                        float e2 = C7891ui1.e(c2185Va.e());
                        EdgeEffect edgeEffect4 = c7972v20.h;
                        if (edgeEffect4 == null) {
                            edgeEffect4 = c7972v20.a();
                            c7972v20.h = edgeEffect4;
                        }
                        int i4 = Build.VERSION.SDK_INT;
                        float b2 = i4 >= 31 ? c2405Xd.b(e) : 0.0f;
                        if (i4 >= 31) {
                            c2405Xd.c(edgeEffect4, b2, e2);
                        } else {
                            edgeEffect4.onPull(b2, e2);
                        }
                    }
                    z = z4;
                }
                if (C7972v20.g(c7972v20.k)) {
                    EdgeEffect edgeEffect5 = c7972v20.k;
                    if (edgeEffect5 == null) {
                        edgeEffect5 = c7972v20.a();
                        c7972v20.k = edgeEffect5;
                    }
                    o(270.0f, edgeEffect5, beginRecording);
                    edgeEffect5.finish();
                }
                if (C7972v20.f(c7972v20.g)) {
                    EdgeEffect d = c7972v20.d();
                    boolean z5 = o(90.0f, d, beginRecording) || z;
                    if (C7972v20.g(c7972v20.g)) {
                        float f8 = C7891ui1.f(c2185Va.e());
                        EdgeEffect edgeEffect6 = c7972v20.k;
                        if (edgeEffect6 == null) {
                            edgeEffect6 = c7972v20.a();
                            c7972v20.k = edgeEffect6;
                        }
                        int i5 = Build.VERSION.SDK_INT;
                        float b3 = i5 >= 31 ? c2405Xd.b(d) : 0.0f;
                        if (i5 >= 31) {
                            c2405Xd.c(edgeEffect6, b3, f8);
                        } else {
                            edgeEffect6.onPull(b3, f8);
                        }
                    }
                    z = z5;
                }
                if (C7972v20.g(c7972v20.i)) {
                    EdgeEffect edgeEffect7 = c7972v20.i;
                    if (edgeEffect7 == null) {
                        edgeEffect7 = c7972v20.a();
                        c7972v20.i = edgeEffect7;
                    }
                    o(0.0f, edgeEffect7, beginRecording);
                    edgeEffect7.finish();
                }
                if (C7972v20.f(c7972v20.e)) {
                    EdgeEffect b4 = c7972v20.b();
                    boolean z6 = o(180.0f, b4, beginRecording) || z;
                    if (C7972v20.g(c7972v20.e)) {
                        float e3 = C7891ui1.e(c2185Va.e());
                        EdgeEffect edgeEffect8 = c7972v20.i;
                        if (edgeEffect8 == null) {
                            edgeEffect8 = c7972v20.a();
                            c7972v20.i = edgeEffect8;
                        }
                        int i6 = Build.VERSION.SDK_INT;
                        if (i6 >= 31) {
                            f2 = c2405Xd.b(b4);
                            i = 1;
                        } else {
                            i = 1;
                            f2 = 0.0f;
                        }
                        float f9 = i - e3;
                        if (i6 >= 31) {
                            c2405Xd.c(edgeEffect8, f2, f9);
                        } else {
                            edgeEffect8.onPull(f2, f9);
                        }
                    }
                    z = z6;
                }
                if (z) {
                    c2185Va.f();
                }
                float f10 = z3 ? 0.0f : f;
                float f11 = z2 ? 0.0f : f;
                HD0 layoutDirection = wd0.getLayoutDirection();
                H9 h9 = new H9();
                h9.a = beginRecording;
                long d2 = c3954ez3.d();
                PW v = wd0.N.O.v();
                C3954ez c3954ez4 = wd0.N;
                HD0 z7 = c3954ez4.O.z();
                InterfaceC2489Xy t3 = c3954ez4.O.t();
                long C = c3954ez4.O.C();
                C4526hF2 c4526hF2 = c3954ez4.O;
                C1183Lj0 c1183Lj0 = (C1183Lj0) c4526hF2.P;
                c4526hF2.R(wd0);
                c4526hF2.T(layoutDirection);
                c4526hF2.Q(h9);
                c4526hF2.U(d2);
                c4526hF2.P = null;
                h9.o();
                try {
                    ((CP) wd0.N.O.O).F(f10, f11);
                    try {
                        wd0.b();
                        float f12 = -f10;
                        float f13 = -f11;
                        ((CP) wd0.N.O.O).F(f12, f13);
                        h9.k();
                        C4526hF2 c4526hF22 = c3954ez4.O;
                        c4526hF22.R(v);
                        c4526hF22.T(z7);
                        c4526hF22.Q(t3);
                        c4526hF22.U(C);
                        c4526hF22.P = c1183Lj0;
                        q().endRecording();
                        int save = canvas4.save();
                        canvas4.translate(f12, f13);
                        canvas4.drawRenderNode(q());
                        canvas4.restoreToCount(save);
                        return;
                    } catch (Throwable th) {
                        ((CP) wd0.N.O.O).F(-f10, -f11);
                        throw th;
                    }
                } catch (Throwable th2) {
                    h9.k();
                    C4526hF2 c4526hF23 = c3954ez4.O;
                    c4526hF23.R(v);
                    c4526hF23.T(z7);
                    c4526hF23.Q(t3);
                    c4526hF23.U(C);
                    c4526hF23.P = c1183Lj0;
                    throw th2;
                }
        }
    }

    public RenderNode q() {
        RenderNode renderNode = (RenderNode) this.e;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode d = AbstractC2963b10.d();
        this.e = d;
        return d;
    }

    public X00(C2185Va c2185Va, C7972v20 c7972v20, C1100Ko1 c1100Ko1) {
        this.c = c2185Va;
        this.d = c7972v20;
        this.e = c1100Ko1;
    }
}
