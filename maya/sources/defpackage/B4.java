package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class B4 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ B4(AbstractC5016jD0 abstractC5016jD0, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(3);
        this.O = i;
        this.P = (InterfaceC0439Ef0) abstractC5016jD0;
        this.Q = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    I90.b((KU0) this.P, this.Q, to, 0);
                    AbstractC8216w03.a(to, d.f(C9113zb1.b, 24));
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C7562tO2 c7562tO2 = AbstractC3385ci.a;
                    C8803yM1 b = AbstractC8553xM1.b(c7562tO2, c2553Yo, to2, 48);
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
                    C1854Rv0 a0 = M03.a0();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC0699Gs0.a(a0, null, d.l(c9113zb1, 18), C1589Ph.c().m, to2, 432, 0);
                    float f = X51.b;
                    String f2 = AbstractC6454oy.f(c9113zb1, f, to2, R.string.shell_assistant_nudge_title, to2);
                    C6655pl2 z2 = C1779Rc1.z();
                    c1589Ph.a();
                    long j = C1589Ph.c().p;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(f2, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z2, to2, 0, 0, 65528);
                    to2.r(true);
                    String g = AT0.g(c9113zb1, X51.a, to2, R.string.shell_assistant_nudge_body, to2);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f));
                    C8803yM1 b2 = AbstractC8553xM1.b(c7562tO2, c2553Yo, to2, 48);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, c9113zb1);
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
                    YQ2.c(to2, c6060nO, b2);
                    YQ2.c(to2, c6060nO2, n2);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO3);
                    }
                    YQ2.c(to2, c6060nO4, h2);
                    OV0.a(p13.g(R.string.shell_assistant_nudge_button, to2), this.P, null, null, false, 0L, to2, 0, 60);
                    AbstractC8216w03.a(to2, d.p(c9113zb1, f));
                    RX2.c(this.Q, null, false, null, null, null, null, null, null, AbstractC8551xM.a, to2, 805306368, 510);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }
}
