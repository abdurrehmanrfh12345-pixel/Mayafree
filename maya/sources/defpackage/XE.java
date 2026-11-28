package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.text.DateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public final class XE extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XE(InterfaceC1367Nd1 interfaceC1367Nd1, Context context, boolean z, boolean z2) {
        super(3);
        this.R = interfaceC1367Nd1;
        this.S = context;
        this.P = z;
        this.Q = z2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj4 = this.S;
        int i = 18;
        Object obj5 = this.R;
        C9113zb1 c9113zb1 = C9113zb1.b;
        int i2 = 0;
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
                    C1854Rv0 v = M03.v();
                    boolean z = this.Q;
                    boolean z2 = this.P;
                    AbstractC0699Gs0.a(v, null, null, z2 ? C0651Gg0.j : z ? C0651Gg0.n : C0651Gg0.k, to, 48, 4);
                    AbstractC8216w03.a(to, d.p(c9113zb1, 12));
                    InterfaceC0216Cb1 a = interfaceC9053zM1.a(true);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                    int i3 = to.P;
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
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to, i3, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    AbstractC2020Tk2.b(p13.g(z2 ? R.string.toolsui_chess_end_draw : z ? R.string.toolsui_chess_end_win : R.string.toolsui_chess_end_loss, to), null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, (C6655pl2) to.l(AbstractC2020Tk2.a), to, 0, 0, 65530);
                    C5863mb0 c5863mb0 = (C5863mb0) obj5;
                    AbstractC2020Tk2.b(p13.h(R.string.toolsui_chess_game_row, new Object[]{((DateFormat) obj4).format(new Date(c5863mb0.g)), String.valueOf((c5863mb0.c.size() + 1) / 2), String.valueOf(c5863mb0.i)}, to), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.M, to, 0, 1572864, 65530);
                    to.r(true);
                    int i4 = c5863mb0.k - c5863mb0.j;
                    AbstractC2020Tk2.b((i4 >= 0 ? "+" : "") + i4, null, i4 >= 0 ? C0651Gg0.A : C0651Gg0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.N, to, 0, 1572864, 65530);
                    AbstractC8216w03.a(to, d.p(c9113zb1, 8));
                    AbstractC0699Gs0.a(M03.s(), null, d.l(c9113zb1, 20), C0651Gg0.q, to, 432, 0);
                }
                return c0589Fq2;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g = p13.g(R.string.toolsui_market_ask_analysis, to2);
                    C6655pl2 z3 = C1779Rc1.z();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z3, to2, 0, 0, 65530);
                    String g2 = AT0.g(c9113zb1, X51.a, to2, R.string.toolsui_market_ask_note, to2);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
                    float f = X51.c;
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f));
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj5;
                    String str = (String) interfaceC1367Nd1.getValue();
                    to2.b0(1614783556);
                    Object Q = to2.Q();
                    if (Q == OO.a) {
                        Q = new E80(interfaceC1367Nd1, i);
                        to2.l0(Q);
                    }
                    to2.r(false);
                    Context context = (Context) obj4;
                    C3417cq c3417cq = new C3417cq(8, interfaceC1367Nd1, context);
                    c1589Ph.a();
                    N03.a(str, (InterfaceC0543Ff0) Q, c3417cq, C1589Ph.c().k, false, null, p13.g(R.string.toolsui_market_which_stock, to2), false, 0, false, 0L, 0L, to2, 48, 0, 4016);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f));
                    C7562tO2 c7562tO2 = AbstractC3385ci.a;
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(X51.b), C7363sb1.X, to2, 6);
                    int i5 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, c9113zb1);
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
                    YQ2.c(to2, JO.f, b);
                    YQ2.c(to2, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to2, i5, c6060nO2);
                    }
                    YQ2.c(to2, JO.d, h2);
                    OV0.c(p13.g(R.string.toolsui_market_scan_watchlist, to2), new E0(context, 29), null, null, this.P, 0L, to2, 0, 44);
                    OV0.c(p13.g(R.string.toolsui_market_review_portfolio, to2), new C6819qQ0(context, i2), null, null, this.Q, 0L, to2, 0, 44);
                    to2.r(true);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XE(boolean z, boolean z2, C5863mb0 c5863mb0, DateFormat dateFormat) {
        super(3);
        this.P = z;
        this.Q = z2;
        this.R = c5863mb0;
        this.S = dateFormat;
    }
}
