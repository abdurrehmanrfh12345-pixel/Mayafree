package defpackage;

import android.view.WindowInsets;

/* renamed from: dE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3519dE2 extends AbstractC3268cE2 {
    public C0095Ax0 m;

    public C3519dE2(C5523lE2 c5523lE2, WindowInsets windowInsets) {
        super(c5523lE2, windowInsets);
        this.m = null;
    }

    @Override // defpackage.C5022jE2
    public C5523lE2 b() {
        return C5523lE2.c(null, this.c.consumeStableInsets());
    }

    @Override // defpackage.C5022jE2
    public C5523lE2 c() {
        return C5523lE2.c(null, this.c.consumeSystemWindowInsets());
    }

    @Override // defpackage.C5022jE2
    public final C0095Ax0 i() {
        if (this.m == null) {
            WindowInsets windowInsets = this.c;
            this.m = C0095Ax0.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // defpackage.C5022jE2
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // defpackage.C5022jE2
    public void s(C0095Ax0 c0095Ax0) {
        this.m = c0095Ax0;
    }
}
