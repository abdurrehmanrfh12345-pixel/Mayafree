package defpackage;

/* loaded from: classes.dex */
public final class IG0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IG0(C1461Ob c1461Ob, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(2);
        this.P = c1461Ob;
        this.Q = interfaceC0439Ef0;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
                    KO.f.getClass();
                    InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
                    if (!(to.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(interfaceC0439Ef0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, JO.f, b);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    to.b0(-1139314974);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
                    boolean g = to.g(interfaceC1367Nd1);
                    Object obj3 = this.P;
                    boolean g2 = g | to.g(obj3);
                    Object Q = to.Q();
                    if (g2 || Q == OO.a) {
                        Q = new C3985f6((QG0) obj3, interfaceC1367Nd1, 7);
                        to.l0(Q);
                    }
                    to.r(false);
                    RX2.c((InterfaceC0439Ef0) Q, null, false, null, null, null, null, null, null, AbstractC1416Np2.o(1971345783, to, new C1689Qg(interfaceC1367Nd1, 11)), to, 805306368, 510);
                    RX2.c(this.Q, null, false, null, null, null, null, null, null, AbstractC5306kN.i, to, 805306368, 510);
                    to.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to2, 0);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, c9113zb12);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, b2);
                    YQ2.c(to2, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO2);
                    }
                    YQ2.c(to2, JO.d, h2);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                    RX2.c(this.P, null, !WR0.b(interfaceC1367Nd12), null, null, null, null, null, null, AbstractC6806qN.z, to2, 805306368, 506);
                    RX2.c(this.Q, null, !((Boolean) interfaceC1367Nd12.getValue()).booleanValue(), null, null, null, null, null, null, AbstractC6806qN.A, to2, 805306368, 506);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IG0(InterfaceC1367Nd1 interfaceC1367Nd1, QG0 qg0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(2);
        this.R = interfaceC1367Nd1;
        this.P = qg0;
        this.Q = interfaceC0439Ef0;
    }
}
