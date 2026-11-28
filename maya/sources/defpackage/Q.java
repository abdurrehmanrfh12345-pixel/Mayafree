package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class Q {
    public static final Q c;
    public static final Q d;
    public final boolean a;
    public final Throwable b;

    static {
        if (Z.Q) {
            d = null;
            c = null;
        } else {
            d = new Q(false, null);
            c = new Q(true, null);
        }
    }

    public Q(boolean z, CancellationException cancellationException) {
        this.a = z;
        this.b = cancellationException;
    }
}
