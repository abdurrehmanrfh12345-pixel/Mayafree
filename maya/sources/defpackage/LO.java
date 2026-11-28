package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class LO extends L {
    public final C3419cq1 V;
    public boolean W;

    public LO(Context context) {
        super(context, null, 0);
        this.V = AbstractC6217o03.g(null, C7562tO2.d0);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // defpackage.L
    public final void a(int i, TO to) {
        int i2;
        to.d0(420213850);
        if ((i & 6) == 0) {
            i2 = (to.i(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) this.V.getValue();
            if (interfaceC0959Jf0 == null) {
                to.b0(358373017);
            } else {
                to.b0(150107752);
                interfaceC0959Jf0.j(to, 0);
            }
            to.r(false);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(this, i, 3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return LO.class.getName();
    }

    @Override // defpackage.L
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.W;
    }

    public final void setContent(InterfaceC0959Jf0 interfaceC0959Jf0) {
        this.W = true;
        this.V.setValue(interfaceC0959Jf0);
        if (isAttachedToWindow()) {
            c();
        }
    }
}
