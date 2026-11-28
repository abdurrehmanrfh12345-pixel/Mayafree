package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: Uz0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2182Uz0 extends CancellationException {
    public final transient InterfaceC1974Sz0 N;

    public C2182Uz0(String str, Throwable th, InterfaceC1974Sz0 interfaceC1974Sz0) {
        super(str);
        this.N = interfaceC1974Sz0;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C2182Uz0) {
                C2182Uz0 c2182Uz0 = (C2182Uz0) obj;
                if (!TX2.b(c2182Uz0.getMessage(), getMessage()) || !TX2.b(c2182Uz0.N, this.N) || !TX2.b(c2182Uz0.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int hashCode = (this.N.hashCode() + (getMessage().hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.N;
    }
}
