package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;

/* renamed from: ll0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5653ll0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ C1854Rv0 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5653ll0(C1854Rv0 c1854Rv0, long j, String str, String str2) {
        super(3);
        this.P = c1854Rv0;
        this.Q = j;
        this.R = str;
        this.S = str2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                InterfaceC9053zM1 interfaceC9053zM1 = (InterfaceC9053zM1) obj;
                TO to = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to.g(interfaceC9053zM1) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to.F()) {
                    to.V();
                } else {
                    long j = ((ZK) to.l(AbstractC6072nR.a)).a;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC0699Gs0.a(this.P, null, d.l(c9113zb1, AbstractC0443Eg0.n1), j, to, 432, 0);
                    AbstractC8216w03.a(to, d.p(c9113zb1, 14));
                    InterfaceC0216Cb1 a = interfaceC9053zM1.a(true);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(2), C7363sb1.a0, to, 6);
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
                    YQ2.c(to, JO.f, a2);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    AbstractC2020Tk2.b(this.R, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, (C6655pl2) to.l(AbstractC2020Tk2.a), to, 0, 0, 65530);
                    to.b0(-1628627729);
                    String str = this.S;
                    if (str != null && !AbstractC2396Xa2.p(str)) {
                        AbstractC2020Tk2.b(str, null, this.Q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to, 0, 1572864, 65530);
                    }
                    to.r(false);
                    to.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to2, 48);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, c9113zb12);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z = to2.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    C6060nO c6060nO2 = JO.f;
                    YQ2.c(to2, c6060nO2, b);
                    C6060nO c6060nO3 = JO.e;
                    YQ2.c(to2, c6060nO3, n2);
                    C6060nO c6060nO4 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO4);
                    }
                    C6060nO c6060nO5 = JO.d;
                    YQ2.c(to2, c6060nO5, h2);
                    AbstractC5106jZ2.c(this.P, this.Q, 40, to2, 384, 0);
                    AbstractC8216w03.a(to2, d.p(c9113zb12, X51.c));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i3 = to2.P;
                    InterfaceC3431ct1 n3 = to2.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to2, layoutWeightElement);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO2, a3);
                    YQ2.c(to2, c6060nO3, n3);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to2, i3, c6060nO4);
                    }
                    YQ2.c(to2, c6060nO5, h3);
                    C6655pl2 z2 = C1779Rc1.z();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(this.R, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z2, to2, 0, 0, 65530);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(this.S, a.q(c9113zb12, 0.0f, 2, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 48, 0, 65528);
                    to2.r(true);
                    AbstractC8216w03.a(to2, d.p(c9113zb12, X51.b));
                    C1854Rv0 w = M03.w();
                    c1589Ph.a();
                    AbstractC0699Gs0.a(w, null, d.l(c9113zb12, 20), C1589Ph.c().r, to2, 432, 0);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5653ll0(C1854Rv0 c1854Rv0, String str, String str2, long j) {
        super(3);
        this.P = c1854Rv0;
        this.R = str;
        this.S = str2;
        this.Q = j;
    }
}
