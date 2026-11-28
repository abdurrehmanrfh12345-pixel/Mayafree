package defpackage;

import androidx.compose.animation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class EQ0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ U42 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ C4757iA2 R;
    public final /* synthetic */ List S;
    public final /* synthetic */ Double T;
    public final /* synthetic */ QP0 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;
    public final /* synthetic */ InterfaceC0543Ff0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EQ0(boolean z, U42 u42, boolean z2, C4757iA2 c4757iA2, ArrayList arrayList, Double d, QP0 qp0, InterfaceC0439Ef0 interfaceC0439Ef0, C8036vI0 c8036vI0) {
        super(3);
        this.O = z;
        this.P = u42;
        this.Q = z2;
        this.R = c4757iA2;
        this.S = arrayList;
        this.T = d;
        this.U = qp0;
        this.V = interfaceC0439Ef0;
        this.W = c8036vI0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03e5  */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        C9113zb1 c9113zb1;
        String str;
        C9113zb1 c9113zb12;
        String format;
        TO to;
        C7797uL c7797uL = (C7797uL) obj;
        TO to2 = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to2.g(c7797uL) ? 4 : 2;
        }
        int i = intValue;
        if ((i & 91) == 18 && to2.F()) {
            to2.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb13 = C9113zb1.b;
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b = AbstractC8553xM1.b(c7562tO2, c2553Yo, to2, 48);
            int i2 = to2.P;
            InterfaceC3431ct1 n = to2.n();
            InterfaceC0216Cb1 h = CP0.h(to2, c9113zb13);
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
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to2, i2, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to2, c6060nO4, h);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
            int i3 = to2.P;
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
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to2, i3, c6060nO3);
            }
            YQ2.c(to2, c6060nO4, h2);
            C8803yM1 b2 = AbstractC8553xM1.b(c7562tO2, c2553Yo, to2, 48);
            int i4 = to2.P;
            InterfaceC3431ct1 n3 = to2.n();
            InterfaceC0216Cb1 h3 = CP0.h(to2, c9113zb13);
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
            YQ2.c(to2, c6060nO2, n3);
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to2, i4, c6060nO3);
            }
            YQ2.c(to2, c6060nO4, h3);
            C4757iA2 c4757iA2 = this.R;
            String str2 = c4757iA2.a;
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, I, to2, 0, 3072, 57338);
            to2.b0(1115722440);
            List list = this.S;
            if (!list.isEmpty()) {
                c9113zb1 = c9113zb13;
                AbstractC8216w03.a(to2, d.p(c9113zb1, X51.a));
                C1854Rv0 i0 = M03.i0();
                String f = p13.f(R.plurals.toolsui_market_alerts_armed, list.size(), new Object[]{String.valueOf(list.size())}, to2);
                c1589Ph.a();
                AbstractC0699Gs0.a(i0, f, d.l(c9113zb1, 12), C1589Ph.c().q, to2, 384, 0);
            } else {
                c9113zb1 = c9113zb13;
            }
            to2.r(false);
            to2.r(true);
            U42 u42 = this.P;
            if (u42 == null || (str = u42.b) == null) {
                str = c4757iA2.b;
            }
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            C9113zb1 c9113zb14 = c9113zb1;
            AbstractC2020Tk2.b(str, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, I2, to2, 0, 3072, 57338);
            to2.r(true);
            to2.b0(-1695947507);
            boolean z2 = this.Q;
            if (u42 != null) {
                List list2 = u42.j;
                if (list2.size() > 2) {
                    ArrayList arrayList = new ArrayList(UK.t(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Double.valueOf(((C2281Vy) it.next()).e));
                    }
                    c9113zb12 = c9113zb14;
                    AbstractC7966v03.d(arrayList, z2, d.f(d.p(c9113zb12, 72), 30), to2, 392);
                    AbstractC8216w03.a(to2, d.p(c9113zb12, X51.c));
                    to2.r(false);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.c0, to2, 48);
                    int i5 = to2.P;
                    InterfaceC3431ct1 n4 = to2.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to2, c9113zb12);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, a2);
                    YQ2.c(to2, JO.e, n4);
                    C6060nO c6060nO5 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to2, i5, c6060nO5);
                    }
                    YQ2.c(to2, JO.d, h4);
                    if (u42 == null) {
                        format = "—";
                    } else {
                        double d = u42.d;
                        format = (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                    }
                    String str3 = format;
                    C6655pl2 I3 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(str3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to2, 0, 0, 65530);
                    to2.b0(-489251097);
                    Double d2 = this.T;
                    if (d2 != null) {
                        AbstractC2020Tk2.b(C8499x9.q(d2.doubleValue()), null, AbstractC7966v03.j(z2), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                        to = to2;
                    } else {
                        to = to2;
                    }
                    to.r(false);
                    to.r(true);
                    to.r(true);
                    a.b(c7797uL, this.O, null, null, null, null, AbstractC1416Np2.o(1463956249, to, new C2975b4(this.R, this.P, this.U, this.V, (C8036vI0) this.W, 7)), to, (i & 14) | 1572864);
                }
            }
            c9113zb12 = c9113zb14;
            to2.r(false);
            C7547tL a22 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.c0, to2, 48);
            int i52 = to2.P;
            InterfaceC3431ct1 n42 = to2.n();
            InterfaceC0216Cb1 h42 = CP0.h(to2, c9113zb12);
            KO.f.getClass();
            C0995Jo0 c0995Jo022 = JO.b;
            if (z) {
            }
        }
        return C0589Fq2.a;
    }
}
