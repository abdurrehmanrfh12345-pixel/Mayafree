package defpackage;

/* renamed from: ve0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC8124ve0 implements InterfaceC6994r72 {
    public final InterfaceC6994r72 N;

    public AbstractC8124ve0(InterfaceC6994r72 interfaceC6994r72) {
        this.N = interfaceC6994r72;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.N.close();
    }

    @Override // defpackage.InterfaceC6994r72
    public final C3655dm2 f() {
        return this.N.f();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.N + ')';
    }
}
