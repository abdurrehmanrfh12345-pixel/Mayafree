package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: Gl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0671Gl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0671Gl0(int i, InterfaceC0439Ef0 interfaceC0439Ef0, String str) {
        super(2);
        this.O = i;
        this.P = interfaceC0439Ef0;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    RX2.c(this.P, null, false, null, null, null, null, null, null, AbstractC1416Np2.o(728356444, to, new C4996j80(this.Q, 1)), to, 805306368, 510);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    float f = 10;
                    InterfaceC0216Cb1 n = a.n(c9113zb1, 14, f);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
                    int i = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, n);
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
                    YQ2.c(to2, c6060nO2, n2);
                    C6060nO c6060nO3 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to2, i, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to2, c6060nO4, h);
                    C1854Rv0 a = UZ2.a();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC0699Gs0.a(a, null, d.l(c9113zb1, 18), C1589Ph.c().k, to2, 432, 0);
                    AbstractC8216w03.a(to2, d.p(c9113zb1, f));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n3 = to2.n();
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
                    YQ2.c(to2, c6060nO, a2);
                    YQ2.c(to2, c6060nO2, n3);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO3);
                    }
                    YQ2.c(to2, c6060nO4, h2);
                    String h3 = p13.h(R.string.shell_app_free_left, new Object[]{this.Q}, to2);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                    String g = p13.g(R.string.shell_app_free_hint, to2);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                    to2.r(true);
                    AbstractC8216w03.a(to2, d.p(c9113zb1, 8));
                    RX2.c(this.P, null, false, null, null, null, null, null, null, AbstractC7055rN.D, to2, 805306368, 510);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }
}
