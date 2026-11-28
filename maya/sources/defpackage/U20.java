package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class U20 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC7329sT S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ J92 X;
    public final /* synthetic */ J92 Y;
    public final /* synthetic */ J92 Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U20(K20 k20, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, N20 n20, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, L20 l20, InterfaceC1367Nd1 interfaceC1367Nd19, AS as, Context context) {
        super(3);
        this.W = k20;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.b0 = n20;
        this.R = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.X = interfaceC1367Nd16;
        this.Y = interfaceC1367Nd17;
        this.Z = interfaceC1367Nd18;
        this.c0 = l20;
        this.a0 = interfaceC1367Nd19;
        this.S = as;
        this.V = context;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String str;
        boolean z;
        String m;
        String e;
        boolean z2;
        String h;
        Object obj4;
        String str2;
        String str3;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
        InterfaceC7329sT interfaceC7329sT = this.S;
        C9113zb1 c9113zb1 = C9113zb1.b;
        Object obj5 = this.a0;
        Object obj6 = this.W;
        J92 j92 = this.Z;
        Object obj7 = this.b0;
        J92 j922 = this.Y;
        J92 j923 = this.X;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC5106jZ2.b(p13.g(R.string.settings_safety_email_address_label, to), null, to, 0, 2);
                    AbstractC6028nG.i((String) this.P.getValue(), new Q20(this.P, this.Q, (N20) obj7, this.R, this.T, this.U, (InterfaceC1367Nd1) j923, (InterfaceC1367Nd1) j922, (InterfaceC1367Nd1) j92, 0), d.d(c9113zb1, 1.0f), false, false, null, null, VM.a, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to), to, 12583296, 12582912, 0, 1965944);
                    float f = 14;
                    AbstractC5106jZ2.b(AT0.g(c9113zb1, f, to, R.string.settings_safety_email_password_label, to), null, to, 0, 2);
                    AbstractC6028nG.i((String) interfaceC1367Nd1.getValue(), new Q20(this.T, this.Q, (N20) obj7, this.R, this.P, this.U, (InterfaceC1367Nd1) j923, (InterfaceC1367Nd1) j922, (InterfaceC1367Nd1) j92, 1), d.d(c9113zb1, 1.0f), false, false, null, null, VM.b, null, null, null, null, null, false, new C4923iq1(), null, null, true, 0, 0, null, AbstractC5106jZ2.o(to), to, 12583296, 12582912, 0, 1949560);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 8));
                    K20 k20 = (K20) obj6;
                    if (k20 == null || (str = k20.c) == null || !(!AbstractC2396Xa2.p(str))) {
                        str = null;
                    }
                    to.b0(1516992115);
                    if (str == null) {
                        str = p13.g(R.string.settings_safety_email_password_hint, to);
                    }
                    String str4 = str;
                    to.r(false);
                    EnumC2685Zv enumC2685Zv = EnumC2685Zv.N;
                    AbstractC5106jZ2.a(str4, null, enumC2685Zv, to, 384, 2);
                    AbstractC5106jZ2.b(AT0.g(c9113zb1, f, to, R.string.settings_safety_email_sender_label, to), null, to, 0, 2);
                    AbstractC6028nG.i((String) interfaceC1367Nd12.getValue(), new R20(this.U, (N20) obj7, this.R, this.P, this.T, (InterfaceC1367Nd1) j923, (InterfaceC1367Nd1) j922, (InterfaceC1367Nd1) j92, 0), d.d(c9113zb1, 1.0f), false, false, null, null, AbstractC1416Np2.o(147635815, to, new K((L20) this.c0, 14)), null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to), to, 12583296, 12582912, 0, 1965944);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 16));
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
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
                    YQ2.c(to, JO.d, h2);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj5;
                    if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                        z = false;
                        m = AT0.m(to, -1396286042, R.string.settings_safety_email_checking, to, false);
                    } else {
                        z = false;
                        m = AT0.m(to, -1396283453, R.string.settings_safety_email_check, to, false);
                    }
                    C1854Rv0 q = M03.q();
                    boolean booleanValue = ((Boolean) interfaceC1367Nd13.getValue()).booleanValue();
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.P;
                    InterfaceC1367Nd1 interfaceC1367Nd15 = this.T;
                    if (!booleanValue && (!AbstractC2396Xa2.p((String) interfaceC1367Nd14.getValue())) && (!AbstractC2396Xa2.p((String) interfaceC1367Nd15.getValue()))) {
                        z = true;
                    }
                    AS as = (AS) interfaceC7329sT;
                    InterfaceC1367Nd1 interfaceC1367Nd16 = this.Q;
                    N20 n20 = (N20) obj7;
                    InterfaceC1367Nd1 interfaceC1367Nd17 = this.R;
                    InterfaceC1367Nd1 interfaceC1367Nd18 = this.U;
                    InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) j923;
                    InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) j922;
                    InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) j92;
                    OV0.a(m, new T20(as, n20, interfaceC1367Nd13, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd18, interfaceC1367Nd19, interfaceC1367Nd110, interfaceC1367Nd111, this.V), layoutWeightElement, q, z, 0L, to, 0, 32);
                    float f2 = 10;
                    AbstractC8216w03.a(to, d.p(c9113zb1, f2));
                    OV0.b(0, 0L, to, new C1585Pg(n20, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd18, interfaceC1367Nd19, interfaceC1367Nd110, interfaceC1367Nd111, interfaceC1367Nd16, 3), M03.E(), null, p13.g(R.string.settings_safety_email_remove_account, to), false);
                    to.r(true);
                    C1727Qp1 c1727Qp1 = (C1727Qp1) this.Q.getValue();
                    if (c1727Qp1 != null) {
                        boolean booleanValue2 = ((Boolean) c1727Qp1.N).booleanValue();
                        String str5 = (String) c1727Qp1.O;
                        AbstractC8216w03.a(to, d.f(c9113zb1, f2));
                        AbstractC5106jZ2.a(str5, null, booleanValue2 ? enumC2685Zv : EnumC2685Zv.P, to, 0, 2);
                    }
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd112 = this.P;
                    C8499x9.h((Map) interfaceC1367Nd112.getValue(), to2, 8);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, X51.c));
                    C2553Yo c2553Yo = C7363sb1.Y;
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to2, 48);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to2, d);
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
                    YQ2.c(to2, JO.f, b2);
                    YQ2.c(to2, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO2);
                    }
                    YQ2.c(to2, JO.d, h3);
                    to2.b0(92440209);
                    String str6 = "^NSEI";
                    U42 u42 = (U42) ((Map) interfaceC1367Nd112.getValue()).get("^NSEI");
                    if (u42 == null) {
                        u42 = (U42) SK.L(((Map) interfaceC1367Nd112.getValue()).values());
                    }
                    if (u42 != null && (str3 = u42.a) != null) {
                        str6 = str3;
                    }
                    Long l = u42 != null ? u42.i : null;
                    to2.b0(-1088258192);
                    ZoneId zoneId = RP0.a;
                    int e2 = RP0.e(str6);
                    to2.b0(1440420882);
                    if (e2 == 3) {
                        h = p13.g(R.string.toolsui_market_crypto_247, to2);
                        to2.r(false);
                        to2.r(false);
                        z2 = false;
                    } else {
                        to2.r(false);
                        int C = AbstractC8195vw.C(e2);
                        if (C == 0) {
                            to2.b0(1440425411);
                            to2.r(false);
                            e = AbstractC2628Zg2.e(e2);
                        } else if (C == 1) {
                            e = AT0.f(to2, 1440427918, R.string.toolsui_market_venue_us, to2, false);
                        } else if (C == 2) {
                            e = AT0.f(to2, 1440430258, R.string.toolsui_market_venue_crypto, to2, false);
                        } else {
                            if (C != 3) {
                                throw AbstractC5894mj.e(1438875998, to2, false);
                            }
                            e = AT0.f(to2, 1440432689, R.string.toolsui_market_venue_forex, to2, false);
                        }
                        int C2 = AbstractC8195vw.C(RP0.a(str6, l, System.currentTimeMillis()));
                        if (C2 == 0) {
                            z2 = false;
                            to2.b0(1440437264);
                            h = p13.h(R.string.toolsui_market_open, new Object[]{e}, to2);
                            to2.r(false);
                        } else if (C2 == 1) {
                            z2 = false;
                            to2.b0(1440439794);
                            h = p13.h(R.string.toolsui_market_closed, new Object[]{e}, to2);
                            to2.r(false);
                        } else {
                            if (C2 != 2) {
                                throw AbstractC5894mj.e(1438875998, to2, false);
                            }
                            to2.b0(1440442353);
                            h = p13.h(R.string.toolsui_market_stale, new Object[]{e}, to2);
                            z2 = false;
                            to2.r(false);
                        }
                        to2.r(z2);
                    }
                    to2.r(z2);
                    to2.b0(92443726);
                    InterfaceC1367Nd1 interfaceC1367Nd113 = this.Q;
                    if (((Number) interfaceC1367Nd113.getValue()).longValue() > 0) {
                        obj4 = obj7;
                        str2 = AbstractC5894mj.s(" · ", p13.h(R.string.toolsui_market_updated, new Object[]{AbstractC3830eU.i(((Number) interfaceC1367Nd113.getValue()).longValue(), new SimpleDateFormat("HH:mm", Locale.getDefault()))}, to2));
                    } else {
                        obj4 = obj7;
                        str2 = "";
                    }
                    to2.r(false);
                    String str7 = h + str2;
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    long j = C1589Ph.c().q;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(str7, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65528);
                    InterfaceC1367Nd1 interfaceC1367Nd114 = this.R;
                    if (((Boolean) interfaceC1367Nd114.getValue()).booleanValue()) {
                        to2.b0(-1428926402);
                        c1589Ph.a();
                        AbstractC7517tD1.a(d.l(c9113zb1, 14), C1589Ph.c().q, 2, 0L, 0, to2, 390, 24);
                        to2.r(false);
                    } else {
                        to2.b0(-1428693623);
                        LU2.a(new C1585Pg((AS) interfaceC7329sT, (QP0) obj6, interfaceC1367Nd114, (InterfaceC1367Nd1) j923, (InterfaceC1367Nd1) j922, interfaceC1367Nd112, this.T, interfaceC1367Nd113), d.l(c9113zb1, 28), false, null, null, AbstractC6306oN.a, to2, 196656, 28);
                        to2.r(false);
                    }
                    to2.r(true);
                    float f3 = X51.d;
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f3));
                    EnumC2308We2 enumC2308We2 = (EnumC2308We2) interfaceC1367Nd12.getValue();
                    to2.b0(-638978701);
                    Object Q = to2.Q();
                    if (Q == OO.a) {
                        Q = new E80(interfaceC1367Nd12, 19);
                        to2.l0(Q);
                    }
                    to2.r(false);
                    C8499x9.l(enumC2308We2, (InterfaceC0543Ff0) Q, to2, 48);
                    int ordinal = ((EnumC2308We2) AbstractC4244g8.r(c9113zb1, f3, to2, interfaceC1367Nd12)).ordinal();
                    if (ordinal == 0) {
                        to2.b0(-638974081);
                        List list = (List) j923.getValue();
                        Map map = (Map) interfaceC1367Nd1.getValue();
                        List list2 = (List) j92.getValue();
                        AS as2 = (AS) interfaceC7329sT;
                        InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) j923;
                        InterfaceC1367Nd1 interfaceC1367Nd116 = (InterfaceC1367Nd1) j922;
                        IQ0 iq0 = (IQ0) obj5;
                        QP0 qp0 = (QP0) obj6;
                        InterfaceC1367Nd1 interfaceC1367Nd117 = this.R;
                        InterfaceC1367Nd1 interfaceC1367Nd118 = this.P;
                        InterfaceC1367Nd1 interfaceC1367Nd119 = this.T;
                        InterfaceC1367Nd1 interfaceC1367Nd120 = this.Q;
                        C7818uQ0 c7818uQ0 = new C7818uQ0(as2, qp0, iq0, interfaceC1367Nd117, interfaceC1367Nd115, interfaceC1367Nd116, interfaceC1367Nd118, interfaceC1367Nd119, interfaceC1367Nd120);
                        C8318wQ0 c8318wQ0 = new C8318wQ0(iq0, as2, qp0, interfaceC1367Nd117, interfaceC1367Nd115, interfaceC1367Nd116, interfaceC1367Nd118, interfaceC1367Nd119, interfaceC1367Nd120, 0);
                        Context context = this.V;
                        C8499x9.n(list, map, list2, qp0, c7818uQ0, c8318wQ0, new C4523hF(1, iq0, context), new C80(15, iq0, context), to2, 4680);
                        to2.r(false);
                    } else if (ordinal == 1) {
                        to2.b0(-638937974);
                        List list3 = (List) j922.getValue();
                        Map map2 = (Map) interfaceC1367Nd1.getValue();
                        AS as3 = (AS) interfaceC7329sT;
                        InterfaceC1367Nd1 interfaceC1367Nd121 = (InterfaceC1367Nd1) j923;
                        InterfaceC1367Nd1 interfaceC1367Nd122 = (InterfaceC1367Nd1) j922;
                        QP0 qp02 = (QP0) obj6;
                        IQ0 iq02 = (IQ0) obj5;
                        InterfaceC1367Nd1 interfaceC1367Nd123 = this.R;
                        InterfaceC1367Nd1 interfaceC1367Nd124 = this.P;
                        InterfaceC1367Nd1 interfaceC1367Nd125 = this.T;
                        InterfaceC1367Nd1 interfaceC1367Nd126 = this.Q;
                        C8499x9.j(list3, map2, new C7467t1(as3, qp02, iq02, interfaceC1367Nd123, interfaceC1367Nd121, interfaceC1367Nd122, interfaceC1367Nd124, interfaceC1367Nd125, interfaceC1367Nd126), new C8318wQ0(iq02, as3, qp02, interfaceC1367Nd123, interfaceC1367Nd121, interfaceC1367Nd122, interfaceC1367Nd124, interfaceC1367Nd125, interfaceC1367Nd126, 1), to2, 72);
                        to2.r(false);
                    } else if (ordinal != 2) {
                        to2.b0(1668617275);
                        to2.r(false);
                    } else {
                        to2.b0(-638916879);
                        C8499x9.g((Y8) ((J92) obj4).getValue(), (List) ((J92) this.c0).getValue(), !((List) j923.getValue()).isEmpty(), !((List) j922.getValue()).isEmpty(), to2, 72);
                        to2.r(false);
                    }
                    AbstractC8216w03.a(to2, d.f(c9113zb1, X51.g));
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U20(QP0 qp0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, AS as, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, IQ0 iq0, Context context, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110) {
        super(3);
        this.W = qp0;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.S = as;
        this.X = interfaceC1367Nd14;
        this.Y = interfaceC1367Nd15;
        this.T = interfaceC1367Nd16;
        this.U = interfaceC1367Nd17;
        this.Z = interfaceC1367Nd18;
        this.a0 = iq0;
        this.V = context;
        this.b0 = interfaceC1367Nd19;
        this.c0 = interfaceC1367Nd110;
    }
}
