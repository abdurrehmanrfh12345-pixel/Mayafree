package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class U {
    public static final U d = new U(null, null);
    public final Runnable a;
    public final Executor b;
    public U c;

    public U(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
