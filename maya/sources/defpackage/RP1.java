package defpackage;

import java.io.Serializable;

/* loaded from: classes.dex */
public final /* synthetic */ class RP1 implements InterfaceC0543Ff0, InterfaceC1686Qf0, Serializable {
    public final Object N;

    public RP1(C2199Vd1 c2199Vd1) {
        this.N = c2199Vd1;
    }

    @Override // defpackage.InterfaceC1686Qf0
    public final int b() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RP1)) {
            return false;
        }
        RP1 rp1 = (RP1) obj;
        rp1.getClass();
        return TX2.b(this.N, rp1.N) && C2199Vd1.class.equals(C2199Vd1.class);
    }

    public final int hashCode() {
        Object obj = this.N;
        return ((((((((((C2199Vd1.class.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31) + 96417) * 31) + 1636195860) * 31) + 1237) * 31) + 1) * 31) + 4;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        ((C2199Vd1) this.N).c((TP1) obj);
        return C0589Fq2.a;
    }

    public final String toString() {
        AbstractC5784mH1.a.getClass();
        return C6034nH1.a(this);
    }
}
