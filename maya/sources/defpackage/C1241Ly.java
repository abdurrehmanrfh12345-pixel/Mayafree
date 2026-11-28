package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: Ly, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1241Ly extends CancellationException {
    public static final C1241Ly N = new CancellationException();

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(EP2.a);
        return this;
    }
}
