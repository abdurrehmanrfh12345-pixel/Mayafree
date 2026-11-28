package defpackage;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class ZD2 extends AbstractC3018bE2 {
    public final WindowInsets.Builder c;

    public ZD2() {
        this.c = WI1.f();
    }

    @Override // defpackage.AbstractC3018bE2
    public C5523lE2 b() {
        WindowInsets build;
        a();
        build = this.c.build();
        C5523lE2 c = C5523lE2.c(null, build);
        c.a.q(this.b);
        return c;
    }

    @Override // defpackage.AbstractC3018bE2
    public void d(C0095Ax0 c0095Ax0) {
        this.c.setMandatorySystemGestureInsets(c0095Ax0.d());
    }

    @Override // defpackage.AbstractC3018bE2
    public void e(C0095Ax0 c0095Ax0) {
        this.c.setStableInsets(c0095Ax0.d());
    }

    @Override // defpackage.AbstractC3018bE2
    public void f(C0095Ax0 c0095Ax0) {
        this.c.setSystemGestureInsets(c0095Ax0.d());
    }

    @Override // defpackage.AbstractC3018bE2
    public void g(C0095Ax0 c0095Ax0) {
        this.c.setSystemWindowInsets(c0095Ax0.d());
    }

    @Override // defpackage.AbstractC3018bE2
    public void h(C0095Ax0 c0095Ax0) {
        this.c.setTappableElementInsets(c0095Ax0.d());
    }

    public ZD2(C5523lE2 c5523lE2) {
        super(c5523lE2);
        WindowInsets.Builder f;
        WindowInsets b = c5523lE2.b();
        if (b != null) {
            f = WI1.g(b);
        } else {
            f = WI1.f();
        }
        this.c = f;
    }
}
