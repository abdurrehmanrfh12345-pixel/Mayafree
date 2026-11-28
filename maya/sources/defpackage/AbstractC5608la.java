package defpackage;

import android.R;

/* renamed from: la, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5608la {
    public static final void a(C2962b1 c2962b1, C7581tT1 c7581tT1) {
        if (AbstractC8828yS2.a(c7581tT1)) {
            AT1 at1 = AbstractC6082nT1.a;
            AT1 at12 = AbstractC6082nT1.w;
            C6332oT1 c6332oT1 = c7581tT1.d;
            I0 i0 = (I0) AbstractC2851aZ2.b(c6332oT1, at12);
            if (i0 != null) {
                c2962b1.a(new V0(R.id.accessibilityActionPageUp, i0.a));
            }
            I0 i02 = (I0) AbstractC2851aZ2.b(c6332oT1, AbstractC6082nT1.y);
            if (i02 != null) {
                c2962b1.a(new V0(R.id.accessibilityActionPageDown, i02.a));
            }
            I0 i03 = (I0) AbstractC2851aZ2.b(c6332oT1, AbstractC6082nT1.x);
            if (i03 != null) {
                c2962b1.a(new V0(R.id.accessibilityActionPageLeft, i03.a));
            }
            I0 i04 = (I0) AbstractC2851aZ2.b(c6332oT1, AbstractC6082nT1.z);
            if (i04 != null) {
                c2962b1.a(new V0(R.id.accessibilityActionPageRight, i04.a));
            }
        }
    }
}
