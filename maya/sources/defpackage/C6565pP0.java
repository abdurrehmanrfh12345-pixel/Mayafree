package defpackage;

/* renamed from: pP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6565pP0 implements InterfaceC7251s91 {
    public InterfaceC7251s91[] a;

    @Override // defpackage.InterfaceC7251s91
    public final boolean isSupported(Class cls) {
        for (InterfaceC7251s91 interfaceC7251s91 : this.a) {
            if (interfaceC7251s91.isSupported(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC7251s91
    public final GE1 messageInfoFor(Class cls) {
        for (InterfaceC7251s91 interfaceC7251s91 : this.a) {
            if (interfaceC7251s91.isSupported(cls)) {
                return interfaceC7251s91.messageInfoFor(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
