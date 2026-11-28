package defpackage;

import android.os.Looper;

/* loaded from: classes.dex */
public abstract class S2 {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        long j;
        try {
            j = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            j = -1;
        }
        a = j;
    }
}
