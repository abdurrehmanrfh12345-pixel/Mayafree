package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class CQ0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ InterfaceC0543Ff0 O;
    public final /* synthetic */ C8660xn0 P;
    public final /* synthetic */ U42 Q;
    public final /* synthetic */ Double R;
    public final /* synthetic */ double S;
    public final /* synthetic */ Double T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CQ0(C8318wQ0 c8318wQ0, C8660xn0 c8660xn0, U42 u42, Double d, double d2, Double d3) {
        super(3);
        this.O = c8318wQ0;
        this.P = c8660xn0;
        this.Q = u42;
        this.R = d;
        this.S = d2;
        this.T = d3;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String concat;
        long j;
        TO to;
        TO to2 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
            to2.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to2, 48);
            int i = to2.P;
            InterfaceC3431ct1 n = to2.n();
            InterfaceC0216Cb1 h = CP0.h(to2, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to2.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to2.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to2, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to2, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to2, i, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to2, c6060nO4, h);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C7547tL a = AbstractC7047rL.a(c3841eW2, C7363sb1.a0, to2, 0);
            int i2 = to2.P;
            InterfaceC3431ct1 n2 = to2.n();
            InterfaceC0216Cb1 h2 = CP0.h(to2, layoutWeightElement);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to2.o0();
            }
            YQ2.c(to2, c6060nO, a);
            YQ2.c(to2, c6060nO2, n2);
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to2, i2, c6060nO3);
            }
            YQ2.c(to2, c6060nO4, h2);
            C8660xn0 c8660xn0 = this.P;
            String str = c8660xn0.a;
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
            String d = AbstractC7098rX2.d(c8660xn0.c);
            String d2 = AbstractC7098rX2.d(c8660xn0.d);
            to2.b0(-639933832);
            U42 u42 = this.Q;
            String h3 = u42 == null ? null : p13.h(R.string.toolsui_market_ltp, new Object[]{AbstractC7098rX2.d(u42.d)}, to2);
            to2.r(false);
            to2.b0(-639933833);
            if (h3 == null) {
                h3 = p13.g(R.string.toolsui_market_no_price, to2);
            }
            to2.r(false);
            StringBuilder sb = new StringBuilder();
            sb.append(d);
            sb.append(" @ ");
            sb.append(d2);
            String g = AbstractC6454oy.g(sb, " · ", h3);
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
            to2.r(true);
            C7547tL a2 = AbstractC7047rL.a(c3841eW2, C7363sb1.c0, to2, 48);
            int i3 = to2.P;
            InterfaceC3431ct1 n3 = to2.n();
            InterfaceC0216Cb1 h4 = CP0.h(to2, c9113zb1);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to2.o0();
            }
            YQ2.c(to2, c6060nO, a2);
            YQ2.c(to2, c6060nO2, n3);
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to2, i3, c6060nO3);
            }
            YQ2.c(to2, c6060nO4, h4);
            Double d3 = this.R;
            if (d3 == null) {
                concat = "—";
            } else {
                concat = (d3.doubleValue() >= 0.0d ? "+" : "").concat(AbstractC7098rX2.d(d3.doubleValue()));
            }
            String str2 = concat;
            C6655pl2 I3 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            if (d3 == null) {
                c1589Ph.a();
                j = C1589Ph.c().q;
            } else {
                j = AbstractC7966v03.j(d3.doubleValue() >= 0.0d);
            }
            AbstractC2020Tk2.b(str2, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to2, 0, 0, 65530);
            double d4 = this.S;
            Double d5 = this.T;
            Double b2 = AbstractC7098rX2.b(d4, d5 != null ? d5.doubleValue() : d4);
            to2.b0(-639904396);
            if (b2 == null) {
                to = to2;
            } else {
                double doubleValue = b2.doubleValue();
                AbstractC2020Tk2.b(C8499x9.q(doubleValue), null, AbstractC7966v03.j(doubleValue >= 0.0d), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                to = to2;
            }
            to.r(false);
            to.r(true);
            to.b0(1041594015);
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.O;
            boolean g2 = to.g(interfaceC0543Ff0) | to.g(c8660xn0);
            Object Q = to.Q();
            if (g2 || Q == OO.a) {
                Q = new B80(18, (C8318wQ0) interfaceC0543Ff0, c8660xn0);
                to.l0(Q);
            }
            to.r(false);
            LU2.a((InterfaceC0439Ef0) Q, d.l(c9113zb1, 28), false, null, null, AbstractC6306oN.d, to, 196656, 28);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}
