package defpackage;

/* renamed from: fk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4148fk2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6655pl2 O;
    public final /* synthetic */ C6655pl2 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ J92 R;
    public final /* synthetic */ InterfaceC0959Jf0 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ J92 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4148fk2(C6655pl2 c6655pl2, C6655pl2 c6655pl22, float f, C1412No2 c1412No2, InterfaceC0959Jf0 interfaceC0959Jf0, boolean z, C1412No2 c1412No22) {
        super(2);
        this.O = c6655pl2;
        this.P = c6655pl22;
        this.Q = f;
        this.R = c1412No2;
        this.S = interfaceC0959Jf0;
        this.T = z;
        this.U = c1412No22;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0716Gw1 c0716Gw1;
        C0196Bw1 c0196Bw1;
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            C6655pl2 c6655pl2 = this.O;
            C7494t72 c7494t72 = c6655pl2.a;
            C6655pl2 c6655pl22 = this.P;
            C7494t72 c7494t722 = c6655pl22.a;
            InterfaceC0981Jk2 interfaceC0981Jk2 = AbstractC7744u72.d;
            InterfaceC0981Jk2 interfaceC0981Jk22 = c7494t72.a;
            InterfaceC0981Jk2 interfaceC0981Jk23 = c7494t722.a;
            boolean z = interfaceC0981Jk22 instanceof C1529Os;
            InterfaceC0981Jk2 interfaceC0981Jk24 = C0877Ik2.a;
            float f = this.Q;
            if (!z && !(interfaceC0981Jk23 instanceof C1529Os)) {
                long h = AbstractC5216k03.h(f, interfaceC0981Jk22.a(), interfaceC0981Jk23.a());
                if (h != 16) {
                    interfaceC0981Jk24 = new C6548pL(h);
                }
            } else if (z && (interfaceC0981Jk23 instanceof C1529Os)) {
                AbstractC1321Ms abstractC1321Ms = (AbstractC1321Ms) AbstractC7744u72.b(((C1529Os) interfaceC0981Jk22).a, ((C1529Os) interfaceC0981Jk23).a, f);
                float k = G03.k(((C1529Os) interfaceC0981Jk22).b, ((C1529Os) interfaceC0981Jk23).b, f);
                if (abstractC1321Ms != null) {
                    if (abstractC1321Ms instanceof L62) {
                        long b = AbstractC5797mK2.b(k, ((L62) abstractC1321Ms).a);
                        if (b != 16) {
                            interfaceC0981Jk24 = new C6548pL(b);
                        }
                    } else {
                        if (!(abstractC1321Ms instanceof AbstractC4099fY1)) {
                            throw new RuntimeException();
                        }
                        interfaceC0981Jk24 = new C1529Os((AbstractC4099fY1) abstractC1321Ms, k);
                    }
                }
            } else {
                interfaceC0981Jk24 = (InterfaceC0981Jk2) AbstractC7744u72.b(interfaceC0981Jk22, interfaceC0981Jk23, f);
            }
            InterfaceC0981Jk2 interfaceC0981Jk25 = interfaceC0981Jk24;
            AbstractC0223Cd0 abstractC0223Cd0 = (AbstractC0223Cd0) AbstractC7744u72.b(c7494t72.f, c7494t722.f, f);
            long c = AbstractC7744u72.c(f, c7494t72.b, c7494t722.b);
            C3370ce0 c3370ce0 = c7494t72.c;
            if (c3370ce0 == null) {
                c3370ce0 = C3370ce0.R;
            }
            C3370ce0 c3370ce02 = c7494t722.c;
            if (c3370ce02 == null) {
                c3370ce02 = C3370ce0.R;
            }
            C3370ce0 c3370ce03 = new C3370ce0(BU2.l(G03.l(f, c3370ce0.N, c3370ce02.N), 1, 1000));
            C2510Yd0 c2510Yd0 = (C2510Yd0) AbstractC7744u72.b(c7494t72.d, c7494t722.d, f);
            C2614Zd0 c2614Zd0 = (C2614Zd0) AbstractC7744u72.b(c7494t72.e, c7494t722.e, f);
            String str = (String) AbstractC7744u72.b(c7494t72.g, c7494t722.g, f);
            long c2 = AbstractC7744u72.c(f, c7494t72.h, c7494t722.h);
            C8663xo c8663xo = c7494t72.i;
            float f2 = c8663xo != null ? c8663xo.a : 0.0f;
            C8663xo c8663xo2 = c7494t722.i;
            float k2 = G03.k(f2, c8663xo2 != null ? c8663xo2.a : 0.0f, f);
            C1085Kk2 c1085Kk2 = C1085Kk2.c;
            C1085Kk2 c1085Kk22 = c7494t72.j;
            if (c1085Kk22 == null) {
                c1085Kk22 = c1085Kk2;
            }
            C1085Kk2 c1085Kk23 = c7494t722.j;
            if (c1085Kk23 != null) {
                c1085Kk2 = c1085Kk23;
            }
            C1085Kk2 c1085Kk24 = new C1085Kk2(G03.k(c1085Kk22.a, c1085Kk2.a, f), G03.k(c1085Kk22.b, c1085Kk2.b, f));
            C8298wL0 c8298wL0 = (C8298wL0) AbstractC7744u72.b(c7494t72.k, c7494t722.k, f);
            long h2 = AbstractC5216k03.h(f, c7494t72.l, c7494t722.l);
            C2224Vj2 c2224Vj2 = (C2224Vj2) AbstractC7744u72.b(c7494t72.m, c7494t722.m, f);
            C4601hY1 c4601hY1 = c7494t72.n;
            if (c4601hY1 == null) {
                c4601hY1 = new C4601hY1();
            }
            C4601hY1 c4601hY12 = c7494t722.n;
            if (c4601hY12 == null) {
                c4601hY12 = new C4601hY1();
            }
            C4601hY1 c4601hY13 = new C4601hY1(G03.k(c4601hY1.c, c4601hY12.c, f), AbstractC5216k03.h(f, c4601hY1.a, c4601hY12.a), HO2.h(f, c4601hY1.b, c4601hY12.b));
            C0716Gw1 c0716Gw12 = c7494t72.o;
            if (c0716Gw12 == null && c7494t722.o == null) {
                c0716Gw1 = null;
            } else {
                if (c0716Gw12 == null) {
                    c0716Gw12 = C0716Gw1.a;
                }
                c0716Gw1 = c0716Gw12;
            }
            C7494t72 c7494t723 = new C7494t72(interfaceC0981Jk25, c, c3370ce03, c2510Yd0, c2614Zd0, abstractC0223Cd0, str, c2, new C8663xo(k2), c1085Kk24, c8298wL0, h2, c2224Vj2, c4601hY13, c0716Gw1, (AbstractC3213c10) AbstractC7744u72.b(c7494t72.p, c7494t722.p, f));
            int i = AbstractC2455Xp1.b;
            C2351Wp1 c2351Wp1 = c6655pl2.b;
            C1496Oj2 c1496Oj2 = new C1496Oj2(c2351Wp1.a);
            C2351Wp1 c2351Wp12 = c6655pl22.b;
            int i2 = ((C1496Oj2) AbstractC7744u72.b(c1496Oj2, new C1496Oj2(c2351Wp12.a), f)).a;
            int i3 = ((C2536Yj2) AbstractC7744u72.b(new C2536Yj2(c2351Wp1.b), new C2536Yj2(c2351Wp12.b), f)).a;
            long c3 = AbstractC7744u72.c(f, c2351Wp1.c, c2351Wp12.c);
            C1189Lk2 c1189Lk2 = c2351Wp1.d;
            if (c1189Lk2 == null) {
                c1189Lk2 = C1189Lk2.c;
            }
            C1189Lk2 c1189Lk22 = c2351Wp12.d;
            if (c1189Lk22 == null) {
                c1189Lk22 = C1189Lk2.c;
            }
            C1189Lk2 c1189Lk23 = new C1189Lk2(AbstractC7744u72.c(f, c1189Lk2.a, c1189Lk22.a), AbstractC7744u72.c(f, c1189Lk2.b, c1189Lk22.b));
            C0196Bw1 c0196Bw12 = c2351Wp1.e;
            C0196Bw1 c0196Bw13 = c2351Wp12.e;
            if (c0196Bw12 == null && c0196Bw13 == null) {
                c0196Bw1 = null;
            } else {
                C0196Bw1 c0196Bw14 = C0196Bw1.c;
                if (c0196Bw12 == null) {
                    c0196Bw12 = c0196Bw14;
                }
                if (c0196Bw13 == null) {
                    c0196Bw13 = c0196Bw14;
                }
                boolean z2 = c0196Bw12.a;
                boolean z3 = c0196Bw13.a;
                if (z2 != z3) {
                    c0196Bw12 = new C0196Bw1(((C7976v30) AbstractC7744u72.b(new C7976v30(c0196Bw12.b), new C7976v30(c0196Bw13.b), f)).a, ((Boolean) AbstractC7744u72.b(Boolean.valueOf(z2), Boolean.valueOf(z3), f)).booleanValue());
                }
                c0196Bw1 = c0196Bw12;
            }
            C6655pl2 c6655pl23 = new C6655pl2(c7494t723, new C2351Wp1(i2, i3, c3, c1189Lk23, c0196Bw1, (LI0) AbstractC7744u72.b(c2351Wp1.f, c2351Wp12.f, f), ((II0) AbstractC7744u72.b(new II0(c2351Wp1.g), new II0(c2351Wp12.g), f)).a, ((C8180vs0) AbstractC7744u72.b(new C8180vs0(c2351Wp1.h), new C8180vs0(c2351Wp12.h), f)).a, (C3901el2) AbstractC7744u72.b(c2351Wp1.i, c2351Wp12.i, f)));
            if (this.T) {
                c6655pl23 = C6655pl2.a(c6655pl23, ((ZK) this.U.getValue()).a, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            }
            AbstractC5401kk2.b(((ZK) this.R.getValue()).a, c6655pl23, this.S, to, 0);
        }
        return C0589Fq2.a;
    }
}
