package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: Zq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2665Zq extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2665Zq(InterfaceC7329sT interfaceC7329sT, C5218k10 c5218k10, C5129jf1 c5129jf1, String str, boolean z) {
        super(2);
        this.O = 2;
        this.P = z;
        this.S = interfaceC7329sT;
        this.Q = c5218k10;
        this.R = str;
        this.T = c5129jf1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        boolean z;
        C6060nO c6060nO;
        String str;
        C9113zb1 c9113zb1;
        ArrayList v;
        C9113zb1 c9113zb12;
        String m;
        C9113zb1 c9113zb13 = C9113zb1.b;
        int i = 11;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj3 = this.S;
        Object obj4 = this.T;
        boolean z2 = this.P;
        Object obj5 = this.R;
        Object obj6 = this.Q;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(10), C7363sb1.a0, to, 6);
                    int i2 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, c9113zb13);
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
                    YQ2.c(to, JO.f, a);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO2 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to, i2, c6060nO2);
                    }
                    YQ2.c(to, JO.d, h);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b((String) obj5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj6;
                    String str2 = (String) interfaceC1367Nd1.getValue();
                    boolean z3 = !z2;
                    C6013nC0 c6013nC0 = AbstractC4925ir.a;
                    C2895ak2 o = AbstractC5106jZ2.o(to);
                    InterfaceC0216Cb1 d = d.d(c9113zb13, 1.0f);
                    to.b0(1581059266);
                    Object Q = to.Q();
                    if (Q == OO.a) {
                        Q = new C6975r3(interfaceC1367Nd1, 10);
                        to.l0(Q);
                    }
                    to.r(false);
                    AbstractC6028nG.i(str2, (InterfaceC0543Ff0) Q, d, z3, false, null, EM.c, null, null, null, null, null, null, false, null, c6013nC0, null, true, 0, 0, null, o, to, 1573296, 12779520, 0, 1933232);
                    to.b0(1581072052);
                    if (z2) {
                        z = false;
                        AbstractC4925ir.e(0, to, p13.g(R.string.toolsui_home_asking_box, to));
                    } else {
                        z = false;
                    }
                    to.r(z);
                    String str3 = (String) obj3;
                    String str4 = (str3 == null || !TX2.b((String) ((InterfaceC1367Nd1) obj4).getValue(), (String) interfaceC1367Nd1.getValue())) ? null : str3;
                    to.b0(1581076472);
                    if (str4 != null) {
                        c1589Ph.a();
                        AbstractC2020Tk2.b(str4, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
                    }
                    to.r(false);
                    to.r(true);
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else if (z2) {
                    C6986r52 c6986r52 = (C6986r52) obj5;
                    if (!c6986r52.isEmpty()) {
                        to2.b0(2071384047);
                        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) obj3;
                        InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj4;
                        boolean g = to2.g(interfaceC0543Ff0) | to2.g(interfaceC0439Ef0);
                        Object Q2 = to2.Q();
                        if (g || Q2 == OO.a) {
                            Q2 = new C6246o8(interfaceC0543Ff0, c6986r52, interfaceC0439Ef0, (InterfaceC1367Nd1) obj6, 9);
                            to2.l0(Q2);
                        }
                        to2.r(false);
                        RX2.c((InterfaceC0439Ef0) Q2, null, false, null, null, null, null, null, null, AbstractC1416Np2.o(329034292, to2, new WQ(c6986r52, 0)), to2, 805306368, 510);
                    }
                }
                return c0589Fq2;
            case 2:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    C5218k10 c5218k10 = (C5218k10) obj6;
                    InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) obj3;
                    if (z2) {
                        to3.b0(1265421629);
                        LU2.a(new C5585lU0(interfaceC7329sT, c5218k10, 1), null, false, null, null, AbstractC7055rN.e, to3, 196608, 30);
                        to3.r(false);
                    } else {
                        to3.b0(1265904361);
                        LU2.a(new YT0(interfaceC7329sT, c5218k10, (C5129jf1) obj4, (String) obj5), null, false, null, null, AbstractC7055rN.f, to3, 196608, 30);
                        to3.r(false);
                    }
                }
                return c0589Fq2;
            case 3:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to4.F()) {
                    to4.V();
                } else {
                    to4.b0(1264683960);
                    R81 r81 = (R81) obj3;
                    InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) obj5;
                    if (interfaceC0959Jf0 != null) {
                        AbstractC8466x03.a(AbstractC4244g8.e(z2 ? r81.b : r81.e, AbstractC6072nR.a), AbstractC1416Np2.o(2035552199, to4, new A8(interfaceC0959Jf0, 10)), to4, 56);
                    }
                    to4.r(false);
                    C4061fP c4061fP = AbstractC6072nR.a;
                    InterfaceC0959Jf0 interfaceC0959Jf02 = (InterfaceC0959Jf0) obj6;
                    AbstractC8466x03.a(AbstractC4244g8.e(z2 ? r81.a : r81.d, c4061fP), AbstractC1416Np2.o(-1728894036, to4, new Q6(interfaceC0959Jf0, interfaceC0959Jf02, (C5802mM) ((InterfaceC0959Jf0) obj4))), to4, 56);
                    if (interfaceC0959Jf02 != null) {
                        AbstractC8466x03.a(AbstractC4244g8.e(z2 ? r81.c : r81.f, c4061fP), AbstractC1416Np2.o(580312062, to4, new A8(interfaceC0959Jf02, i)), to4, 56);
                    }
                }
                return c0589Fq2;
            case 4:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to5.F()) {
                    to5.V();
                } else {
                    C9113zb1 c9113zb14 = C9113zb1.b;
                    InterfaceC0216Cb1 q = a.q(c9113zb14, 16, 0.0f, 24, 0.0f, 10);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to5, 48);
                    int i3 = to5.P;
                    InterfaceC3431ct1 n2 = to5.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to5, q);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z4 = to5.a instanceof InterfaceC1693Qh;
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo02);
                    } else {
                        to5.o0();
                    }
                    C6060nO c6060nO3 = JO.f;
                    YQ2.c(to5, c6060nO3, b);
                    C6060nO c6060nO4 = JO.e;
                    YQ2.c(to5, c6060nO4, n2);
                    C6060nO c6060nO5 = JO.g;
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to5, i3, c6060nO5);
                    }
                    C6060nO c6060nO6 = JO.d;
                    YQ2.c(to5, c6060nO6, h2);
                    to5.b0(-449407448);
                    InterfaceC0959Jf0 interfaceC0959Jf03 = (InterfaceC0959Jf0) obj5;
                    BV bv = (BV) obj3;
                    if (interfaceC0959Jf03 != null) {
                        bv.getClass();
                        to5.b0(1141354218);
                        c6060nO = c6060nO4;
                        InterfaceC1367Nd1 m2 = AbstractC6217o03.m(new ZK(z2 ? bv.a : bv.b), to5);
                        to5.r(false);
                        AbstractC8466x03.a(AbstractC4244g8.e(((ZK) m2.getValue()).a, AbstractC6072nR.a), interfaceC0959Jf03, to5, 8);
                        AbstractC8216w03.a(to5, d.p(c9113zb14, 12));
                    } else {
                        c6060nO = c6060nO4;
                    }
                    to5.r(false);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                    int i4 = to5.P;
                    InterfaceC3431ct1 n3 = to5.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to5, layoutWeightElement);
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo02);
                    } else {
                        to5.o0();
                    }
                    YQ2.c(to5, c6060nO3, e);
                    YQ2.c(to5, c6060nO, n3);
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to5, i4, c6060nO5);
                    }
                    YQ2.c(to5, c6060nO6, h3);
                    bv.getClass();
                    to5.b0(1275109558);
                    InterfaceC1367Nd1 m3 = AbstractC6217o03.m(new ZK(z2 ? bv.c : bv.d), to5);
                    to5.r(false);
                    long j = ((ZK) m3.getValue()).a;
                    C4061fP c4061fP2 = AbstractC6072nR.a;
                    AbstractC8466x03.a(AbstractC4244g8.e(j, c4061fP2), (InterfaceC0959Jf0) obj4, to5, 8);
                    to5.r(true);
                    to5.b0(-449392467);
                    InterfaceC0959Jf0 interfaceC0959Jf04 = (InterfaceC0959Jf0) obj6;
                    if (interfaceC0959Jf04 != null) {
                        AbstractC8216w03.a(to5, d.p(c9113zb14, 12));
                        to5.b0(-561675044);
                        InterfaceC1367Nd1 m4 = AbstractC6217o03.m(new ZK(z2 ? bv.g : bv.h), to5);
                        to5.r(false);
                        AbstractC8466x03.a(AbstractC4244g8.e(((ZK) m4.getValue()).a, c4061fP2), interfaceC0959Jf04, to5, 8);
                    }
                    to5.r(false);
                    to5.r(true);
                }
                return c0589Fq2;
            default:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                    return c0589Fq2;
                }
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to6, 48);
                int i5 = to6.P;
                InterfaceC3431ct1 n4 = to6.n();
                InterfaceC0216Cb1 h4 = CP0.h(to6, c9113zb13);
                KO.f.getClass();
                C0995Jo0 c0995Jo03 = JO.b;
                if (!(to6.a instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to6.f0();
                if (to6.O) {
                    to6.m(c0995Jo03);
                } else {
                    to6.o0();
                }
                YQ2.c(to6, JO.f, b2);
                YQ2.c(to6, JO.e, n4);
                C6060nO c6060nO7 = JO.g;
                if (to6.O || !TX2.b(to6.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to6, i5, c6060nO7);
                }
                YQ2.c(to6, JO.d, h4);
                U51 u51 = (U51) obj5;
                String str5 = u51.a;
                if (TX2.b(str5, "active")) {
                    str = AT0.m(to6, -171720620, R.string.toolsui_sites_plan_on, to6, false);
                } else if (TX2.b(str5, "expired")) {
                    str = AT0.m(to6, -171718057, R.string.toolsui_sites_plan_ended, to6, false);
                } else {
                    to6.b0(-893085064);
                    to6.r(false);
                    str = "Maya Sites";
                }
                C1589Ph c1589Ph2 = C1589Ph.a;
                c1589Ph2.a();
                long j2 = C1589Ph.c().p;
                C6655pl2 x = C1779Rc1.x();
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC2020Tk2.b(str, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to6, 0, 0, 65528);
                LU2.a((InterfaceC0439Ef0) obj4, d.l(c9113zb13, 32), !z2, null, null, AbstractC1416Np2.o(-1342146478, to6, new C3671dr(z2, 10)), to6, 196656, 24);
                to6.r(true);
                AbstractC8216w03.a(to6, d.f(c9113zb13, 4));
                C6534pH1 c6534pH1 = CZ1.a;
                String R = SK.R(u51.b, ", ", null, null, RU1.S, 30);
                String str6 = u51.a;
                boolean b3 = TX2.b(str6, "active");
                int i6 = u51.d;
                int i7 = u51.c;
                C8605xZ1 c8605xZ1 = (C8605xZ1) obj3;
                if (b3) {
                    to6.b0(-564158536);
                    to6.b0(-564157815);
                    c9113zb1 = c9113zb13;
                    long j3 = c8605xZ1.b;
                    String h5 = j3 > 0 ? p13.h(R.string.toolsui_sites_until, new Object[]{AbstractC3830eU.i(j3, new SimpleDateFormat("d MMM yyyy", Locale.ENGLISH))}, to6) : null;
                    to6.r(false);
                    to6.b0(-564154080);
                    List list = c8605xZ1.c;
                    String h6 = list != null ? p13.h(R.string.toolsui_sites_in_use, new Object[]{String.valueOf(list.size()), String.valueOf(i7)}, to6) : null;
                    to6.r(false);
                    v = AbstractC6140ni.v(new String[]{h5, h6, p13.h(R.string.toolsui_sites_db_each, new Object[]{String.valueOf(i6)}, to6)});
                    to6.r(false);
                } else {
                    c9113zb1 = c9113zb13;
                    if (TX2.b(str6, "expired")) {
                        to6.b0(-564145992);
                        to6.b0(-564145172);
                        long j4 = c8605xZ1.b;
                        String h7 = j4 > 0 ? p13.h(R.string.toolsui_sites_ended_on, new Object[]{AbstractC3830eU.i(j4, new SimpleDateFormat("d MMM yyyy", Locale.ENGLISH))}, to6) : null;
                        to6.r(false);
                        v = AbstractC6140ni.v(new String[]{h7, p13.g(R.string.toolsui_sites_paused, to6), R.length() > 0 ? R.concat(".") : null});
                        to6.r(false);
                    } else {
                        to6.b0(-564136656);
                        v = AbstractC6140ni.v(new String[]{p13.h(R.string.toolsui_sites_pitch, new Object[]{String.valueOf(i7), String.valueOf(i6)}, to6), R.length() > 0 ? R.concat(".") : null});
                        to6.r(false);
                    }
                }
                String R2 = SK.R(v, " ", null, null, null, 62);
                c1589Ph2.a();
                AbstractC2020Tk2.b(R2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to6, 0, 0, 65530);
                to6.b0(-564125112);
                if (c8605xZ1.d) {
                    c9113zb12 = c9113zb1;
                    AbstractC8216w03.a(to6, d.f(c9113zb12, 6));
                    String str7 = c8605xZ1.e;
                    if (!AbstractC2396Xa2.p(str7)) {
                        to6.b0(-564121334);
                        m = p13.h(R.string.toolsui_sites_blocked_why, new Object[]{str7}, to6);
                        to6.r(false);
                    } else {
                        m = AT0.m(to6, -564118507, R.string.toolsui_sites_blocked, to6, false);
                    }
                    String str8 = m;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(str8, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to6, 0, 0, 65530);
                } else {
                    c9113zb12 = c9113zb1;
                }
                to6.r(false);
                AbstractC8216w03.a(to6, d.f(c9113zb12, 10));
                if (TX2.b(str6, "active")) {
                    to6.b0(-307601977);
                    AbstractC6028nG.g((InterfaceC0439Ef0) obj6, null, false, null, null, null, null, null, null, WN.o, to6, 805306368, 510);
                    to6.r(false);
                    return c0589Fq2;
                }
                to6.b0(-307467251);
                C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                c1589Ph2.a();
                AbstractC6028nG.c((InterfaceC0439Ef0) obj6, null, false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to6, 14), null, null, null, null, AbstractC1416Np2.o(-329605492, to6, new I4(u51, 25)), to6, 805306368, 494);
                String g2 = AT0.g(c9113zb12, 6, to6, R.string.toolsui_sites_opens_browser, to6);
                c1589Ph2.a();
                AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to6, 0, 0, 65530);
                to6.r(false);
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2665Zq(InterfaceC0959Jf0 interfaceC0959Jf0, Object obj, boolean z, InterfaceC0959Jf0 interfaceC0959Jf02, C5802mM c5802mM, int i) {
        super(2);
        this.O = i;
        this.R = interfaceC0959Jf0;
        this.S = obj;
        this.P = z;
        this.Q = interfaceC0959Jf02;
        this.T = c5802mM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2665Zq(U51 u51, C8605xZ1 c8605xZ1, GR0 gr0, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(2);
        this.O = 5;
        this.R = u51;
        this.S = c8605xZ1;
        this.Q = gr0;
        this.P = z;
        this.T = interfaceC0439Ef0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2665Zq(String str, boolean z, String str2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(2);
        this.O = 0;
        this.R = str;
        this.P = z;
        this.S = str2;
        this.Q = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2665Zq(boolean z, C6986r52 c6986r52, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(2);
        this.O = 1;
        this.P = z;
        this.R = c6986r52;
        this.S = interfaceC0543Ff0;
        this.T = interfaceC0439Ef0;
        this.Q = interfaceC1367Nd1;
    }
}
