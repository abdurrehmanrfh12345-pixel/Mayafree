package defpackage;

import android.view.Choreographer;

/* renamed from: gD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4266gD1 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC4015fD1(runnable, 0));
    }
}
