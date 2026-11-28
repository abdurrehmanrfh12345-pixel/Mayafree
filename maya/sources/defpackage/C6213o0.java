package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6213o0 {
    public static final C6213o0 b;
    public static final C6213o0 c;
    public final Throwable a;

    static {
        if (AbstractC7712u0.Q) {
            c = null;
            b = null;
        } else {
            c = new C6213o0(false, null);
            b = new C6213o0(true, null);
        }
    }

    public C6213o0(boolean z, CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
