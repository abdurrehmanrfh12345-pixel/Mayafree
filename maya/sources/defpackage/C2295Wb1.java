package defpackage;

import android.view.MotionEvent;

/* renamed from: Wb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2295Wb1 {
    public static final C2295Wb1 a = new Object();

    public final long a(MotionEvent motionEvent, int i) {
        float rawX;
        float rawY;
        rawX = motionEvent.getRawX(i);
        rawY = motionEvent.getRawY(i);
        return HO2.a(rawX, rawY);
    }
}
