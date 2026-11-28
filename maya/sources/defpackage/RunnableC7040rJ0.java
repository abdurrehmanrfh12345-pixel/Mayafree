package defpackage;

import java.lang.reflect.Field;

/* renamed from: rJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC7040rJ0 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ AbstractC7790uJ0 O;

    public /* synthetic */ RunnableC7040rJ0(AbstractC7790uJ0 abstractC7790uJ0, int i) {
        this.N = i;
        this.O = abstractC7790uJ0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC7790uJ0 abstractC7790uJ0 = this.O;
        switch (this.N) {
            case 0:
                C3748e91 c3748e91 = abstractC7790uJ0.P;
                if (c3748e91 != null) {
                    c3748e91.setListSelectionHidden(true);
                    c3748e91.requestLayout();
                    return;
                }
                return;
            default:
                C3748e91 c3748e912 = abstractC7790uJ0.P;
                if (c3748e912 != null) {
                    Field field = AbstractC3941ev2.a;
                    if (!c3748e912.isAttachedToWindow() || abstractC7790uJ0.P.getCount() <= abstractC7790uJ0.P.getChildCount() || abstractC7790uJ0.P.getChildCount() > Integer.MAX_VALUE) {
                        return;
                    }
                    abstractC7790uJ0.i0.setInputMethodMode(2);
                    abstractC7790uJ0.a();
                    return;
                }
                return;
        }
    }
}
