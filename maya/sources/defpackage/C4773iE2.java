package defpackage;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* renamed from: iE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4773iE2 extends C4271gE2 {
    public static final C5523lE2 q;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        q = C5523lE2.c(null, windowInsets);
    }

    public C4773iE2(C5523lE2 c5523lE2, WindowInsets windowInsets) {
        super(c5523lE2, windowInsets);
    }

    @Override // defpackage.AbstractC3268cE2, defpackage.C5022jE2
    public final void d(View view) {
    }

    @Override // defpackage.AbstractC3268cE2, defpackage.C5022jE2
    public C0095Ax0 f(int i) {
        Insets insets;
        insets = this.c.getInsets(AbstractC5273kE2.a(i));
        return C0095Ax0.c(insets);
    }

    @Override // defpackage.AbstractC3268cE2, defpackage.C5022jE2
    public C0095Ax0 g(int i) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.c.getInsetsIgnoringVisibility(AbstractC5273kE2.a(i));
        return C0095Ax0.c(insetsIgnoringVisibility);
    }

    @Override // defpackage.AbstractC3268cE2, defpackage.C5022jE2
    public boolean p(int i) {
        boolean isVisible;
        isVisible = this.c.isVisible(AbstractC5273kE2.a(i));
        return isVisible;
    }
}
