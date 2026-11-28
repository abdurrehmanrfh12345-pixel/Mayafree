package defpackage;

/* loaded from: classes.dex */
public final class QS extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QS(C5188ju0 c5188ju0, boolean z, boolean z2, C5939mu0 c5939mu0, C6189nu0 c6189nu0, C6189nu0 c6189nu02, InterfaceC0439Ef0 interfaceC0439Ef0, C7738u60 c7738u60, int i) {
        super(2);
        this.T = c5188ju0;
        this.P = z;
        this.Q = z2;
        this.R = c5939mu0;
        this.U = c6189nu0;
        this.V = c6189nu02;
        this.W = interfaceC0439Ef0;
        this.X = c7738u60;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    PS ps = new PS((C7032rH0) this.U, this.R, (C0669Gk2) this.V, (InterfaceC8641xi1) this.W, (PW) this.X, this.S);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, JO.f, ps);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    to.r(true);
                    C7032rH0 c7032rH0 = (C7032rH0) this.U;
                    EnumC2438Xl0 a = c7032rH0.a();
                    EnumC2438Xl0 enumC2438Xl0 = EnumC2438Xl0.N;
                    boolean z = this.P;
                    boolean z2 = a != enumC2438Xl0 && c7032rH0.c() != null && c7032rH0.c().I() && z;
                    C8900yk2 c8900yk2 = (C8900yk2) this.T;
                    AbstractC1417Nq.d(c8900yk2, z2, to, 0);
                    if (c7032rH0.a() == EnumC2438Xl0.P && !this.Q && z) {
                        to.b0(-2032274);
                        AbstractC1417Nq.c(c8900yk2, to, 0);
                        to.r(false);
                    } else {
                        to.b0(-1955394);
                        to.r(false);
                    }
                }
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                AbstractC4590hV2.d((C5188ju0) this.T, this.P, this.Q, (C5939mu0) this.R, (C6189nu0) ((InterfaceC0439Ef0) this.U), (C6189nu0) ((InterfaceC0439Ef0) this.V), (InterfaceC0439Ef0) this.W, (C7738u60) ((InterfaceC0439Ef0) this.X), (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QS(C8900yk2 c8900yk2, C7032rH0 c7032rH0, boolean z, boolean z2, InterfaceC0543Ff0 interfaceC0543Ff0, C0669Gk2 c0669Gk2, InterfaceC8641xi1 interfaceC8641xi1, PW pw, int i) {
        super(2);
        this.T = c8900yk2;
        this.U = c7032rH0;
        this.P = z;
        this.Q = z2;
        this.R = interfaceC0543Ff0;
        this.V = c0669Gk2;
        this.W = interfaceC8641xi1;
        this.X = pw;
        this.S = i;
    }
}
