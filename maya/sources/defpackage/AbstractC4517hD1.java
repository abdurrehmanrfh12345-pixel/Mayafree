package defpackage;

import android.os.Handler;
import android.os.Looper;

/* renamed from: hD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4517hD1 {
    public static Handler a(Looper looper) {
        Handler createAsync;
        createAsync = Handler.createAsync(looper);
        return createAsync;
    }
}
