package defpackage;

/* renamed from: zq2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C9174zq2 extends PO1 {
    public final ThreadLocal R;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C9174zq2(CS cs, InterfaceC5580lT interfaceC5580lT) {
        super(cs, interfaceC5580lT.P(r0) == null ? interfaceC5580lT.I(r0) : interfaceC5580lT);
        C0069Aq2 c0069Aq2 = C0069Aq2.N;
        this.R = new ThreadLocal();
        if (cs.h().P(C7363sb1.f0) instanceof AbstractC5830mT) {
            return;
        }
        Object i = PP2.i(interfaceC5580lT, null);
        PP2.g(interfaceC5580lT, i);
        x0(interfaceC5580lT, i);
    }

    @Override // defpackage.PO1, defpackage.C5004jA0
    public final void w(Object obj) {
        if (this.threadLocalIsSet) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) this.R.get();
            if (c1727Qp1 != null) {
                PP2.g((InterfaceC5580lT) c1727Qp1.N, c1727Qp1.O);
            }
            this.R.remove();
        }
        Object b = AbstractC6966r03.b(obj);
        CS cs = this.Q;
        InterfaceC5580lT h = cs.h();
        Object i = PP2.i(h, null);
        C9174zq2 h2 = i != PP2.a ? AbstractC6209nz0.h(cs, h, i) : null;
        try {
            this.Q.k(b);
        } finally {
            if (h2 == null || h2.w0()) {
                PP2.g(h, i);
            }
        }
    }

    public final boolean w0() {
        boolean z = this.threadLocalIsSet && this.R.get() == null;
        this.R.remove();
        return !z;
    }

    public final void x0(InterfaceC5580lT interfaceC5580lT, Object obj) {
        this.threadLocalIsSet = true;
        this.R.set(new C1727Qp1(interfaceC5580lT, obj));
    }
}
