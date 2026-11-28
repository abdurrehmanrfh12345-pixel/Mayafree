package defpackage;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public abstract class HX2 {
    public static C1854Rv0 a;

    public void a(int i) {
        new Handler(Looper.getMainLooper()).post(new RunnableC3369ce(this, i, 4));
    }

    public abstract void b(int i);

    public abstract void c(Typeface typeface);
}
