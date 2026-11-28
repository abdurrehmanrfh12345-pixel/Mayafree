package defpackage;

import androidx.compose.ui.graphics.a;

/* renamed from: hk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4650hk2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ J92 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ C6655pl2 R;
    public final /* synthetic */ InterfaceC0959Jf0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4650hk2(C1412No2 c1412No2, long j, C6655pl2 c6655pl2, InterfaceC0959Jf0 interfaceC0959Jf0, int i) {
        super(2);
        this.O = i;
        this.P = c1412No2;
        this.Q = j;
        this.R = c6655pl2;
        this.S = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    J92 j92 = this.P;
                    boolean g = to.g(j92);
                    Object Q = to.Q();
                    if (g || Q == OO.a) {
                        Q = new DX((C1412No2) j92, 8);
                        to.l0(Q);
                    }
                    InterfaceC0216Cb1 a = a.a(c9113zb1, (InterfaceC0543Ff0) Q);
                    I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, a);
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
                    YQ2.c(to, JO.f, e);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    AbstractC5401kk2.b(this.Q, this.R, this.S, to, 0);
                    to.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    J92 j922 = this.P;
                    boolean g2 = to2.g(j922);
                    Object Q2 = to2.Q();
                    if (g2 || Q2 == OO.a) {
                        Q2 = new DX((C1412No2) j922, 9);
                        to2.l0(Q2);
                    }
                    InterfaceC0216Cb1 a2 = a.a(c9113zb12, (InterfaceC0543Ff0) Q2);
                    I61 e2 = AbstractC5426kr.e(C7363sb1.O, false);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, a2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, e2);
                    YQ2.c(to2, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO2);
                    }
                    YQ2.c(to2, JO.d, h2);
                    AbstractC5401kk2.b(this.Q, this.R, this.S, to2, 0);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }
}
