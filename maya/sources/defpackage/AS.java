package defpackage;

/* loaded from: classes2.dex */
public final class AS implements InterfaceC7329sT {
    public final InterfaceC5580lT N;

    public AS(InterfaceC5580lT interfaceC5580lT) {
        this.N = interfaceC5580lT;
    }

    @Override // defpackage.InterfaceC7329sT
    public final InterfaceC5580lT i() {
        return this.N;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.N + ')';
    }
}
