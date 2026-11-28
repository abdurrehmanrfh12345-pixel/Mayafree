package defpackage;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class IQ2 {
    public static C1854Rv0 a;

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        if (r4 >= 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2148Uq2 a(C2148Uq2 c2148Uq2, C2252Vq2 c2252Vq2) {
        long j = c2252Vq2.b;
        long j2 = j - c2148Uq2.c;
        long j3 = c2252Vq2.a;
        long j4 = c2148Uq2.b;
        long f = BU2.f(j3 - j4, 0L);
        int i = c2148Uq2.d;
        int i2 = c2252Vq2.c;
        boolean z = (i2 == -1 || i == -1) ? false : true;
        long j5 = (z && i2 == i) ? 0L : 0L;
        j2 = (z || j2 < j5) ? Math.max(f, BU2.f(j, j5)) : Math.max(f, j2);
        long j6 = Long.MAX_VALUE - j2;
        long j7 = c2148Uq2.a;
        return new C2148Uq2(c2252Vq2.c, BU2.f(j7 <= j6 ? j7 + j2 : Long.MAX_VALUE, j7), Math.max(j4, j3), c2252Vq2.b);
    }

    public static final WF1 b(View view) {
        int[] iArr = MJ2.a;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        return new WF1(i, iArr[1], i + view.getWidth(), iArr[1] + view.getHeight());
    }

    public static final boolean c(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if ((!viewGroup.isFocusable() || view.hasFocus()) && !(view instanceof C4105fa)) {
            if (rect != null) {
                View findNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
                return findNextFocusFromRect != null ? findNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
            return findNextFocus != null ? findNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
        }
        return view.requestFocus(num.intValue(), rect);
    }

    public static final Integer d(int i) {
        if (C8866yc0.a(i, 5)) {
            return 33;
        }
        if (C8866yc0.a(i, 6)) {
            return 130;
        }
        if (C8866yc0.a(i, 3)) {
            return 17;
        }
        if (C8866yc0.a(i, 4)) {
            return 66;
        }
        if (C8866yc0.a(i, 1)) {
            return 2;
        }
        return C8866yc0.a(i, 2) ? 1 : null;
    }

    public static final C8866yc0 e(int i) {
        if (i == 1) {
            return new C8866yc0(2);
        }
        if (i == 2) {
            return new C8866yc0(1);
        }
        if (i == 17) {
            return new C8866yc0(3);
        }
        if (i == 33) {
            return new C8866yc0(5);
        }
        if (i == 66) {
            return new C8866yc0(4);
        }
        if (i != 130) {
            return null;
        }
        return new C8866yc0(6);
    }
}
