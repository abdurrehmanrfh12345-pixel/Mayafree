package defpackage;

import android.content.Context;
import android.os.Build;

/* renamed from: Ua1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2083Ua1 extends L {
    public final boolean V;
    public final InterfaceC0439Ef0 W;
    public final C1569Pc a0;
    public final InterfaceC7329sT b0;
    public final C3419cq1 c0;
    public Object d0;
    public boolean e0;

    public C2083Ua1(Context context, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, C1569Pc c1569Pc, AS as) {
        super(context);
        this.V = z;
        this.W = interfaceC0439Ef0;
        this.a0 = c1569Pc;
        this.b0 = as;
        this.c0 = AbstractC6217o03.g(AbstractC9055zN.a, C7562tO2.d0);
    }

    @Override // defpackage.L
    public final void a(int i, TO to) {
        int i2;
        to.d0(576708319);
        if ((i & 6) == 0) {
            i2 = (to.i(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && to.F()) {
            to.V();
        } else {
            ((InterfaceC0959Jf0) this.c0.getValue()).j(to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(this, i, 15);
        }
    }

    @Override // defpackage.L
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.e0;
    }

    @Override // defpackage.L, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        if (!this.V || (i = Build.VERSION.SDK_INT) < 33) {
            return;
        }
        if (this.d0 == null) {
            InterfaceC0439Ef0 interfaceC0439Ef0 = this.W;
            this.d0 = i >= 34 ? AbstractC2582Yv0.g(AbstractC1979Ta1.a(interfaceC0439Ef0, this.a0, this.b0)) : AbstractC1459Oa1.a(interfaceC0439Ef0);
        }
        AbstractC1459Oa1.b(this, this.d0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC1459Oa1.c(this, this.d0);
        }
        this.d0 = null;
    }
}
