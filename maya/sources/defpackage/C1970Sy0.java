package defpackage;

/* renamed from: Sy0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1970Sy0 implements InterfaceC2074Ty0 {
    public final InterfaceC0543Ff0 N;

    public C1970Sy0(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.N = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC2074Ty0
    public final void b(Throwable th) {
        this.N.l(th);
    }

    public final String toString() {
        return "InternalCompletionHandler.UserSupplied[" + this.N.getClass().getSimpleName() + '@' + AbstractC6588pV.b(this) + ']';
    }
}
