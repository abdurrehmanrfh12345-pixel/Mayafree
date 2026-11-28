package defpackage;

import android.R;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: fM, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4049fM {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    public static void a(AbstractActivityC3798eM abstractActivityC3798eM, C5802mM c5802mM) {
        View childAt = ((ViewGroup) abstractActivityC3798eM.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        LO lo = childAt instanceof LO ? (LO) childAt : null;
        if (lo != null) {
            lo.setParentCompositionContext(null);
            lo.setContent(c5802mM);
            return;
        }
        LO lo2 = new LO(abstractActivityC3798eM);
        lo2.setParentCompositionContext(null);
        lo2.setContent(c5802mM);
        View decorView = abstractActivityC3798eM.getWindow().getDecorView();
        if (AbstractC6829qS2.b(decorView) == null) {
            AbstractC6829qS2.e(decorView, abstractActivityC3798eM);
        }
        if (AbstractC8078vS2.a(decorView) == null) {
            AbstractC8078vS2.b(decorView, abstractActivityC3798eM);
        }
        if (AbstractC7578tS2.d(decorView) == null) {
            AbstractC7578tS2.h(decorView, abstractActivityC3798eM);
        }
        abstractActivityC3798eM.setContentView(lo2, a);
    }
}
