package defpackage;

/* renamed from: y82, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8748y82 implements CS, InterfaceC7829uT {
    public final CS N;
    public final InterfaceC5580lT O;

    public C8748y82(CS cs, InterfaceC5580lT interfaceC5580lT) {
        this.N = cs;
        this.O = interfaceC5580lT;
    }

    @Override // defpackage.InterfaceC7829uT
    public final InterfaceC7829uT e() {
        CS cs = this.N;
        if (cs instanceof InterfaceC7829uT) {
            return (InterfaceC7829uT) cs;
        }
        return null;
    }

    @Override // defpackage.CS
    public final InterfaceC5580lT h() {
        return this.O;
    }

    @Override // defpackage.CS
    public final void k(Object obj) {
        this.N.k(obj);
    }
}
