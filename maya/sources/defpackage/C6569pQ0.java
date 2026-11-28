package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: pQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6569pQ0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Y8 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6569pQ0(Y8 y8, int i) {
        super(3);
        this.O = i;
        this.P = y8;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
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
                    YQ2.c(to, JO.f, b);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC7517tD1.a(d.l(c9113zb1, 16), C1589Ph.c().k, 2, 0L, 0, to, 390, 24);
                    AbstractC8216w03.a(to, d.p(c9113zb1, X51.c));
                    Y8 y8 = this.P;
                    String str = y8.d;
                    C6655pl2 z = C1779Rc1.z();
                    c1589Ph.a();
                    AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z, to, 0, 0, 65530);
                    to.r(true);
                    AbstractC8216w03.a(to, d.f(c9113zb1, X51.b));
                    List<C2744a9> list = y8.g;
                    String valueOf = String.valueOf(list.size());
                    int size = y8.f.size();
                    int size2 = list.size();
                    if (size < size2) {
                        size = size2;
                    }
                    String h2 = p13.h(R.string.toolsui_market_angles, new Object[]{valueOf, String.valueOf(size)}, to);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    C9113zb1 c9113zb12 = c9113zb1;
                    AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                    for (C2744a9 c2744a9 : list) {
                        C9113zb1 c9113zb13 = c9113zb12;
                        AbstractC8216w03.a(to, d.f(c9113zb13, X51.b));
                        String str2 = c2744a9.a;
                        C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph c1589Ph2 = C1589Ph.a;
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
                        String p0 = AbstractC1564Pa2.p0(160, c2744a9.b);
                        C6655pl2 D = C1779Rc1.D();
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(p0, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to, 0, 0, 65530);
                        c9113zb12 = c9113zb13;
                    }
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                ((Number) obj3).intValue();
                InterfaceC0216Cb1 q = a.q(C9113zb1.b, 0.0f, X51.c, 0.0f, 0.0f, 13);
                C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                int i2 = to2.P;
                InterfaceC3431ct1 n2 = to2.n();
                InterfaceC0216Cb1 h3 = CP0.h(to2, q);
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
                YQ2.c(to2, JO.f, a);
                YQ2.c(to2, JO.e, n2);
                C6060nO c6060nO2 = JO.g;
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                    AbstractC4244g8.n(i2, to2, i2, c6060nO2);
                }
                YQ2.c(to2, JO.d, h3);
                C8499x9.k(0, to2, this.P.h);
                to2.r(true);
                return C0589Fq2.a;
        }
    }
}
