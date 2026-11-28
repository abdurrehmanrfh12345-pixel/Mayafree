package defpackage;

/* loaded from: classes2.dex */
public class PO1 extends M implements InterfaceC7829uT {
    public final CS Q;

    public PO1(CS cs, InterfaceC5580lT interfaceC5580lT) {
        super(interfaceC5580lT, true);
        this.Q = cs;
    }

    @Override // defpackage.InterfaceC7829uT
    public final InterfaceC7829uT e() {
        CS cs = this.Q;
        if (cs instanceof InterfaceC7829uT) {
            return (InterfaceC7829uT) cs;
        }
        return null;
    }

    @Override // defpackage.C5004jA0
    public final boolean e0() {
        return true;
    }

    @Override // defpackage.C5004jA0
    public void u(Object obj) {
        AbstractC5042jJ2.d(UX2.b(this.Q), AbstractC6966r03.b(obj), null);
    }

    @Override // defpackage.C5004jA0
    public void w(Object obj) {
        this.Q.k(AbstractC6966r03.b(obj));
    }
}
