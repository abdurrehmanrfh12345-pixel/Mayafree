package defpackage;

import android.view.MotionEvent;

/* renamed from: Xb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2399Xb1 {
    public static final C2399Xb1 a = new Object();

    public final boolean a(MotionEvent motionEvent, int i) {
        float rawX;
        float rawY;
        rawX = motionEvent.getRawX(i);
        if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
            rawY = motionEvent.getRawY(i);
            if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                return true;
            }
        }
        return false;
    }
}
