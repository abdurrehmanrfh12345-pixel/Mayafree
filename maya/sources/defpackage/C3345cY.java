package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;

/* renamed from: cY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3345cY extends L {
    public final Window V;
    public final C3419cq1 W;
    public boolean a0;
    public boolean b0;

    public C3345cY(Context context, Window window) {
        super(context);
        this.V = window;
        this.W = AbstractC6217o03.g(AbstractC7051rM.a, C7562tO2.d0);
    }

    @Override // defpackage.L
    public final void a(int i, TO to) {
        int i2;
        to.d0(1735448596);
        if ((i & 6) == 0) {
            i2 = (to.i(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && to.F()) {
            to.V();
        } else {
            ((InterfaceC0959Jf0) this.W.getValue()).j(to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(this, i, 6);
        }
    }

    @Override // defpackage.L
    public final void f(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.f(z, i, i2, i3, i4);
        if (this.a0 || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.V.setLayout(childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
    }

    @Override // defpackage.L
    public final void g(int i, int i2) {
        if (this.a0) {
            super.g(i, i2);
            return;
        }
        super.g(View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE));
    }

    @Override // defpackage.L
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.b0;
    }
}
