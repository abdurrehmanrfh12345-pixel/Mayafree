package defpackage;

/* loaded from: classes.dex */
public final class L00 extends AbstractC0112Bb1 implements OD0 {
    public C6027nF2 a0;
    public InterfaceC0959Jf0 b0;
    public EnumC2135Un1 c0;
    public boolean d0;

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        this.d0 = false;
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        AbstractC8693xv1 b = f61.b(j);
        if (!k61.u() || !this.d0) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) this.b0.j(new C0411Dy0(OX2.a(b.N, b.O)), new JQ(j));
            this.a0.B((C8064vP0) c1727Qp1.N, c1727Qp1.O);
        }
        this.d0 = k61.u() || this.d0;
        return k61.o(b.N, b.O, I30.N, new A1(k61, this, b, 18));
    }
}
