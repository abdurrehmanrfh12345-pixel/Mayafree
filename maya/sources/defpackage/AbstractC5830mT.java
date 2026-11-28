package defpackage;

/* renamed from: mT, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC5830mT extends N implements ES {
    static {
        C7363sb1 c7363sb1 = C7363sb1.f0;
    }

    public AbstractC5830mT() {
        super(C7363sb1.f0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // defpackage.N, defpackage.InterfaceC5580lT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC5079jT P(InterfaceC5330kT interfaceC5330kT) {
        boolean z;
        if (!(interfaceC5330kT instanceof O)) {
            if (C7363sb1.f0 == interfaceC5330kT) {
                return this;
            }
            return null;
        }
        O o = (O) interfaceC5330kT;
        InterfaceC5330kT interfaceC5330kT2 = this.N;
        if (interfaceC5330kT2 != o) {
            o.getClass();
            if (interfaceC5330kT2 != null) {
                z = false;
                if (z) {
                    return null;
                }
                o.getClass();
                throw null;
            }
        } else {
            o.getClass();
        }
        z = true;
        if (z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    @Override // defpackage.N, defpackage.InterfaceC5580lT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC5580lT f0(InterfaceC5330kT interfaceC5330kT) {
        boolean z;
        boolean z2 = interfaceC5330kT instanceof O;
        F30 f30 = F30.N;
        if (z2) {
            O o = (O) interfaceC5330kT;
            InterfaceC5330kT interfaceC5330kT2 = this.N;
            if (interfaceC5330kT2 != o) {
                o.getClass();
                if (interfaceC5330kT2 != null) {
                    z = false;
                    if (z) {
                        o.getClass();
                        throw null;
                    }
                }
            } else {
                o.getClass();
            }
            z = true;
            if (z) {
            }
        } else if (C7363sb1.f0 == interfaceC5330kT) {
            return f30;
        }
        return this;
    }

    public abstract void s0(InterfaceC5580lT interfaceC5580lT, Runnable runnable);

    public void t0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        s0(interfaceC5580lT, runnable);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC6588pV.b(this);
    }

    public boolean u0() {
        return !(this instanceof AbstractC8674xq2);
    }
}
