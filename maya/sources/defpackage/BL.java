package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class BL implements InterfaceC5580lT, Serializable {
    public final InterfaceC5580lT N;
    public final InterfaceC5079jT O;

    public BL(InterfaceC5580lT interfaceC5580lT, InterfaceC5079jT interfaceC5079jT) {
        this.N = interfaceC5580lT;
        this.O = interfaceC5079jT;
    }

    @Override // defpackage.InterfaceC5580lT
    public final Object D(Object obj, InterfaceC0959Jf0 interfaceC0959Jf0) {
        return interfaceC0959Jf0.j(this.N.D(obj, interfaceC0959Jf0), this.O);
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5580lT I(InterfaceC5580lT interfaceC5580lT) {
        return AbstractC6588pV.c(this, interfaceC5580lT);
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5079jT P(InterfaceC5330kT interfaceC5330kT) {
        BL bl = this;
        while (true) {
            InterfaceC5079jT P = bl.O.P(interfaceC5330kT);
            if (P != null) {
                return P;
            }
            InterfaceC5580lT interfaceC5580lT = bl.N;
            if (!(interfaceC5580lT instanceof BL)) {
                return interfaceC5580lT.P(interfaceC5330kT);
            }
            bl = (BL) interfaceC5580lT;
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (!(obj instanceof BL)) {
                return false;
            }
            BL bl = (BL) obj;
            bl.getClass();
            int i = 2;
            BL bl2 = bl;
            int i2 = 2;
            while (true) {
                InterfaceC5580lT interfaceC5580lT = bl2.N;
                bl2 = interfaceC5580lT instanceof BL ? (BL) interfaceC5580lT : null;
                if (bl2 == null) {
                    break;
                }
                i2++;
            }
            BL bl3 = this;
            while (true) {
                InterfaceC5580lT interfaceC5580lT2 = bl3.N;
                bl3 = interfaceC5580lT2 instanceof BL ? (BL) interfaceC5580lT2 : null;
                if (bl3 == null) {
                    break;
                }
                i++;
            }
            if (i2 != i) {
                return false;
            }
            BL bl4 = this;
            while (true) {
                InterfaceC5079jT interfaceC5079jT = bl4.O;
                if (!TX2.b(bl.P(interfaceC5079jT.getKey()), interfaceC5079jT)) {
                    z = false;
                    break;
                }
                InterfaceC5580lT interfaceC5580lT3 = bl4.N;
                if (!(interfaceC5580lT3 instanceof BL)) {
                    InterfaceC5079jT interfaceC5079jT2 = (InterfaceC5079jT) interfaceC5580lT3;
                    z = TX2.b(bl.P(interfaceC5079jT2.getKey()), interfaceC5079jT2);
                    break;
                }
                bl4 = (BL) interfaceC5580lT3;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5580lT f0(InterfaceC5330kT interfaceC5330kT) {
        InterfaceC5079jT interfaceC5079jT = this.O;
        InterfaceC5079jT P = interfaceC5079jT.P(interfaceC5330kT);
        InterfaceC5580lT interfaceC5580lT = this.N;
        if (P != null) {
            return interfaceC5580lT;
        }
        InterfaceC5580lT f0 = interfaceC5580lT.f0(interfaceC5330kT);
        return f0 == interfaceC5580lT ? this : f0 == F30.N ? interfaceC5079jT : new BL(f0, interfaceC5079jT);
    }

    public final int hashCode() {
        return this.O.hashCode() + this.N.hashCode();
    }

    public final String toString() {
        return AT0.j(new StringBuilder("["), (String) D("", C0842Ic.Z), ']');
    }
}
