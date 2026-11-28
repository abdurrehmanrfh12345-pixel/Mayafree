package defpackage;

/* loaded from: classes2.dex */
public final class KF extends AbstractC2286Vz0 implements JF {
    public final LF R;

    public KF(C5004jA0 c5004jA0) {
        this.R = c5004jA0;
    }

    @Override // defpackage.InterfaceC2074Ty0
    public final void b(Throwable th) {
        C5004jA0 c5004jA0 = this.Q;
        if (c5004jA0 == null) {
            c5004jA0 = null;
        }
        ((C5004jA0) this.R).A(c5004jA0);
    }

    @Override // defpackage.JF
    public final boolean d(Throwable th) {
        C5004jA0 c5004jA0 = this.Q;
        if (c5004jA0 == null) {
            c5004jA0 = null;
        }
        return c5004jA0.H(th);
    }

    @Override // defpackage.JF
    public final InterfaceC1974Sz0 getParent() {
        C5004jA0 c5004jA0 = this.Q;
        if (c5004jA0 != null) {
            return c5004jA0;
        }
        return null;
    }
}
