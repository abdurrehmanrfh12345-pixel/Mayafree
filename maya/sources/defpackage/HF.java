package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public final class HF extends CancellationException {
    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
