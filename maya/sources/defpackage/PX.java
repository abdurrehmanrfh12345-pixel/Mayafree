package defpackage;

/* loaded from: classes2.dex */
public final class PX extends RuntimeException {
    public final transient InterfaceC5580lT N;

    public PX(InterfaceC5580lT interfaceC5580lT) {
        this.N = interfaceC5580lT;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.N.toString();
    }
}
