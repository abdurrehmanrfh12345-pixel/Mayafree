package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class JA1 extends CancellationException {
    public JA1(long j) {
        super(AbstractC1815Rl1.f(j, "Timed out waiting for ", " ms"));
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(EP2.a);
        return this;
    }
}
