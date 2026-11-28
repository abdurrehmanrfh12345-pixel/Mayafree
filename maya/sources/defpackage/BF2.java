package defpackage;

import android.view.ViewParent;

/* loaded from: classes.dex */
public final class BF2 {
    public static final BF2 a = new Object();

    public final void a(C4105fa c4105fa) {
        ViewParent parent = c4105fa.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(c4105fa, c4105fa);
        }
    }
}
