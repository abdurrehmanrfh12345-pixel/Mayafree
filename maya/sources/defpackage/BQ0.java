package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class BQ0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ double O;
    public final /* synthetic */ double P;
    public final /* synthetic */ double Q;
    public final /* synthetic */ Double R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BQ0(double d, double d2, double d3, Double d4) {
        super(3);
        this.O = d;
        this.P = d2;
        this.Q = d3;
        this.R = d4;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C9113zb1 c9113zb1;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String g = p13.g(R.string.toolsui_market_total_pnl, to);
            C6655pl2 B = C1779Rc1.B();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65530);
            C9113zb1 c9113zb12 = C9113zb1.b;
            AbstractC8216w03.a(to, d.f(c9113zb12, X51.a));
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Z, to, 48);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb12);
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            double d = this.Q;
            AbstractC2020Tk2.b((d >= 0.0d ? "+" : "").concat(AbstractC7098rX2.d(d)), null, AbstractC7966v03.j(d >= 0.0d), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.A(), to, 0, 0, 65530);
            TO to2 = to;
            to2.b0(956490990);
            Double d2 = this.R;
            if (d2 != null) {
                AbstractC8216w03.a(to2, d.p(c9113zb12, X51.b));
                c9113zb1 = c9113zb12;
                AbstractC2020Tk2.b(C8499x9.q(d2.doubleValue()), a.q(c9113zb12, 0.0f, 0.0f, 0.0f, 4, 7), AbstractC7966v03.j(d >= 0.0d), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to2, 48, 0, 65528);
                to2 = to2;
            } else {
                c9113zb1 = c9113zb12;
            }
            to2.r(false);
            to2.r(true);
            AbstractC8216w03.a(to2, d.f(c9113zb1, X51.b));
            String h2 = p13.h(R.string.toolsui_market_invested, new Object[]{AbstractC7098rX2.d(this.O), AbstractC7098rX2.d(this.P)}, to2);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
        }
        return C0589Fq2.a;
    }
}
