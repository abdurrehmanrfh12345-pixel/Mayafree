package defpackage;

import android.graphics.Insets;
import android.view.WindowInsets;

/* renamed from: gE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4271gE2 extends C3769eE2 {
    public C0095Ax0 n;
    public C0095Ax0 o;
    public C0095Ax0 p;

    public C4271gE2(C5523lE2 c5523lE2, WindowInsets windowInsets) {
        super(c5523lE2, windowInsets);
        this.n = null;
        this.o = null;
        this.p = null;
    }

    @Override // defpackage.C5022jE2
    public C0095Ax0 h() {
        Insets mandatorySystemGestureInsets;
        if (this.o == null) {
            mandatorySystemGestureInsets = this.c.getMandatorySystemGestureInsets();
            this.o = C0095Ax0.c(mandatorySystemGestureInsets);
        }
        return this.o;
    }

    @Override // defpackage.C5022jE2
    public C0095Ax0 j() {
        Insets systemGestureInsets;
        if (this.n == null) {
            systemGestureInsets = this.c.getSystemGestureInsets();
            this.n = C0095Ax0.c(systemGestureInsets);
        }
        return this.n;
    }

    @Override // defpackage.C5022jE2
    public C0095Ax0 l() {
        Insets tappableElementInsets;
        if (this.p == null) {
            tappableElementInsets = this.c.getTappableElementInsets();
            this.p = C0095Ax0.c(tappableElementInsets);
        }
        return this.p;
    }

    @Override // defpackage.AbstractC3268cE2, defpackage.C5022jE2
    public C5523lE2 m(int i, int i2, int i3, int i4) {
        WindowInsets inset;
        inset = this.c.inset(i, i2, i3, i4);
        return C5523lE2.c(null, inset);
    }

    @Override // defpackage.C3519dE2, defpackage.C5022jE2
    public void s(C0095Ax0 c0095Ax0) {
    }
}
