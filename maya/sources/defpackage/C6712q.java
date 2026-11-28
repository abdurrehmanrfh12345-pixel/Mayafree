package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: q, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6712q extends CancellationException {
    public final transient Object N;

    public C6712q(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.N = obj;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
