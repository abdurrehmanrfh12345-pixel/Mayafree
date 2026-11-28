package defpackage;

/* loaded from: classes.dex */
public final class A80 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ A80(AbstractC5016jD0 abstractC5016jD0, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(2);
        this.O = i;
        this.P = (InterfaceC0543Ff0) abstractC5016jD0;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    to.b0(770342548);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = this.P;
                    boolean g = to.g(interfaceC0543Ff0);
                    Object Q = to.Q();
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                    if (g || Q == OO.a) {
                        Q = new C8996z80((L80) interfaceC0543Ff0, interfaceC1367Nd1, 0);
                        to.l0(Q);
                    }
                    to.r(false);
                    RX2.c((InterfaceC0439Ef0) Q, null, false, null, null, null, null, null, null, AbstractC1416Np2.o(423794622, to, new C1689Qg(interfaceC1367Nd1, 7)), to, 805306368, 510);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
                    boolean z = !AbstractC2396Xa2.p((String) interfaceC1367Nd12.getValue());
                    to2.b0(-1489359389);
                    InterfaceC0543Ff0 interfaceC0543Ff02 = this.P;
                    boolean g2 = to2.g(interfaceC0543Ff02);
                    Object Q2 = to2.Q();
                    if (g2 || Q2 == OO.a) {
                        Q2 = new C8996z80((P2) interfaceC0543Ff02, interfaceC1367Nd12, 3);
                        to2.l0(Q2);
                    }
                    to2.r(false);
                    RX2.c((InterfaceC0439Ef0) Q2, null, z, null, null, null, null, null, null, AbstractC6806qN.g, to2, 805306368, 506);
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    to3.b0(2089414073);
                    InterfaceC0543Ff0 interfaceC0543Ff03 = this.P;
                    boolean g3 = to3.g(interfaceC0543Ff03);
                    Object Q3 = to3.Q();
                    if (g3 || Q3 == OO.a) {
                        Q3 = new C8996z80((C5480l4) interfaceC0543Ff03, this.Q, 4);
                        to3.l0(Q3);
                    }
                    to3.r(false);
                    RX2.c((InterfaceC0439Ef0) Q3, null, false, null, null, null, null, null, null, AbstractC7555tN.p, to3, 805306368, 510);
                }
                return C0589Fq2.a;
        }
    }
}
