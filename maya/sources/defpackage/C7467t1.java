package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: t1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7467t1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ Object P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7467t1(AS as, QP0 qp0, IQ0 iq0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(3);
        this.P = as;
        this.U = qp0;
        this.V = iq0;
        this.Q = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.R = interfaceC1367Nd14;
        this.S = interfaceC1367Nd15;
        this.T = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object obj4;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Iterator it;
        boolean z;
        boolean z2;
        C9113zb1 c9113zb1 = C9113zb1.b;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.Q;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj5 = this.X;
        Object obj6 = this.P;
        Object obj7 = this.U;
        Object obj8 = this.W;
        Object obj9 = this.T;
        Object obj10 = this.V;
        Object obj11 = this.S;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    KQ2.e((EnumC6462p) interfaceC1367Nd13.getValue(), (EnumC3958f) interfaceC1367Nd12.getValue(), to, 0);
                    int ordinal = ((EnumC6462p) AbstractC4244g8.r(c9113zb1, X51.d, to, interfaceC1367Nd13)).ordinal();
                    InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) obj6;
                    InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj11;
                    if (ordinal == 0) {
                        to.b0(523738889);
                        OV0.a(p13.g(R.string.a11y_btn_turn_off_payment, to), new C5968n1((Context) obj10, (InterfaceC1367Nd1) obj9, (AS) interfaceC7329sT, (InterfaceC1367Nd1) obj11, (C2663Zp1) obj8, 0), d.d(c9113zb1, 1.0f), M03.h0(), !KQ2.c(interfaceC1367Nd14), 0L, to, 384, 32);
                        AbstractC5106jZ2.a(AT0.g(c9113zb1, X51.c, to, R.string.a11y_payment_note, to), null, null, to, 0, 6);
                        to.r(false);
                    } else if (ordinal != 1) {
                        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj7;
                        if (ordinal == 2) {
                            to.b0(525481461);
                            OV0.a(p13.g(((Boolean) interfaceC1367Nd15.getValue()).booleanValue() ? R.string.a11y_btn_fix_now : R.string.a11y_btn_open_switch, to), new C6468p1((Context) obj10, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj9, (AS) interfaceC7329sT, (InterfaceC1367Nd1) obj11, (C2663Zp1) obj8, 0), d.d(c9113zb1, 1.0f), M03.j0(), !KQ2.c(interfaceC1367Nd14), 0L, to, 384, 32);
                            if (!((Boolean) interfaceC1367Nd15.getValue()).booleanValue()) {
                                AbstractC5106jZ2.a(AT0.g(c9113zb1, X51.c, to, R.string.a11y_stopped_steps, to), null, EnumC2685Zv.O, to, 384, 2);
                            }
                            to.r(false);
                        } else if (ordinal != 3) {
                            to.b0(526638722);
                            to.r(false);
                        } else {
                            to.b0(524617894);
                            OV0.a(p13.g(R.string.a11y_btn_turn_on, to), new C5968n1((Context) obj10, (InterfaceC1367Nd1) obj9, (AS) interfaceC7329sT, (InterfaceC1367Nd1) obj11, (C2663Zp1) obj8, 1), d.d(c9113zb1, 1.0f), M03.h0(), !KQ2.c(interfaceC1367Nd14), 0L, to, 384, 32);
                            if (!((Boolean) interfaceC1367Nd15.getValue()).booleanValue()) {
                                AbstractC5106jZ2.a(AT0.g(c9113zb1, X51.c, to, R.string.a11y_turn_on_steps, to), null, null, to, 0, 6);
                            }
                            to.r(false);
                        }
                    } else {
                        to.b0(-1922676298);
                        AbstractC5106jZ2.a(p13.g(R.string.a11y_connecting_note, to), null, null, to, 0, 6);
                        to.r(false);
                    }
                    Integer num = (Integer) ((InterfaceC1367Nd1) obj9).getValue();
                    to.b0(-1922673623);
                    if (num != null) {
                        AbstractC5106jZ2.a(AT0.g(c9113zb1, X51.c, to, num.intValue(), to), null, null, to, 0, 6);
                    }
                    int i = 0;
                    to.r(false);
                    float f = X51.f;
                    AbstractC5106jZ2.h(AT0.g(c9113zb1, f, to, R.string.a11y_group_keeps_stopping, to), null, AbstractC1416Np2.o(-891400322, to, new C6718q1((Context) obj10, i)), to, 384);
                    AbstractC5106jZ2.h(AT0.g(c9113zb1, f, to, R.string.a11y_group_one_tap, to), null, AbstractC1416Np2.o(1909792757, to, new C7217s1((Context) obj10, (InterfaceC1367Nd1) obj7, (TG) obj5, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj11, (AS) interfaceC7329sT, (C2663Zp1) obj8)), to, 384);
                    AbstractC8216w03.a(to, d.f(c9113zb1, f));
                }
                return c0589Fq2;
            case 1:
                KX2.d((InterfaceC7329sT) obj6, null, 0, new C8568xQ0((QP0) obj7, (String) obj, (IQ0) obj10, ((Number) obj2).doubleValue(), ((Number) obj3).doubleValue(), this.Q, (InterfaceC1367Nd1) ((J92) obj8), (InterfaceC1367Nd1) ((J92) obj5), this.R, (InterfaceC1367Nd1) obj11, (InterfaceC1367Nd1) obj9, null), 3);
                return c0589Fq2;
            case 2:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    List list = RC0.a;
                    C1727Qp1 c1727Qp1 = (C1727Qp1) obj11;
                    String upperCase = RC0.a(((Number) c1727Qp1.N).longValue(), ((Number) c1727Qp1.O).longValue()).toUpperCase(Locale.ROOT);
                    C6655pl2 B = C1779Rc1.B();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(upperCase, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to2, 0, 0, 65530);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, X51.b));
                    to2.b0(-1892406130);
                    VC0 vc0 = (VC0) obj9;
                    if (!vc0.i.isEmpty()) {
                        to2.b0(-1892403159);
                        List list2 = vc0.i;
                        List<SC0> l0 = SK.l0(list2, 3);
                        ArrayList arrayList = new ArrayList(UK.t(l0, 10));
                        for (SC0 sc0 : l0) {
                            String g = p13.g(AbstractC2111Uh1.e(sc0.c), to2);
                            List list3 = RC0.a;
                            arrayList.add(g + " (" + RC0.a(sc0.f, sc0.g) + ")");
                            obj6 = obj6;
                            interfaceC1367Nd12 = interfaceC1367Nd12;
                        }
                        obj4 = obj6;
                        interfaceC1367Nd1 = interfaceC1367Nd12;
                        to2.r(false);
                        String f2 = p13.f(R.plurals.toolsui_num_straddling, list2.size(), new Object[]{String.valueOf(list2.size()), SK.R(arrayList, "; ", null, null, null, 62)}, to2);
                        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(f2, null, C1589Ph.c().m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
                        AbstractC8216w03.a(to2, d.f(c9113zb1, X51.b));
                    } else {
                        obj4 = obj6;
                        interfaceC1367Nd1 = interfaceC1367Nd12;
                    }
                    to2.r(false);
                    Map map = vc0.c;
                    boolean isEmpty = map.isEmpty();
                    WC0 wc0 = WC0.a;
                    if (isEmpty) {
                        to2.b0(1465558166);
                        String g2 = p13.g(R.string.toolsui_num_nothing, to2);
                        C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                        to2.r(false);
                    } else {
                        to2.b0(1465731022);
                        to2.b0(-1892380669);
                        Iterator it2 = XC0.a0.iterator();
                        while (it2.hasNext()) {
                            XC0 xc0 = (XC0) it2.next();
                            Double d = (Double) map.get(xc0);
                            to2.b0(-1892379133);
                            if (d == null) {
                                it = it2;
                                z = false;
                            } else {
                                double doubleValue = d.doubleValue();
                                Double c = WC0.c(Double.valueOf(doubleValue), (Double) ((VC0) obj8).c.get(xc0));
                                String g3 = p13.g(AbstractC2111Uh1.e(xc0), to2);
                                String d2 = xc0.P ? WC0.d(Double.valueOf(doubleValue)) : WC0.e(Double.valueOf(doubleValue));
                                String str = "";
                                if (c != null) {
                                    double doubleValue2 = c.doubleValue();
                                    it = it2;
                                    String k = AbstractC3830eU.k("  (", doubleValue2 >= 0.0d ? "+" : "", String.format(Locale.ENGLISH, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(doubleValue2)}, 1)), "%)");
                                    if (k != null) {
                                        str = k;
                                    }
                                } else {
                                    it = it2;
                                }
                                z = false;
                                AbstractC2111Uh1.c(g3, d2 + str, to2, 0);
                            }
                            to2.r(z);
                            it2 = it;
                        }
                        to2.r(false);
                        String g4 = p13.g(R.string.toolsui_num_cpl, to2);
                        String d3 = WC0.d(vc0.d);
                        String str2 = (String) obj7;
                        if (TX2.b(d3, "data nahi")) {
                            d3 = str2;
                        }
                        AbstractC2111Uh1.c(g4, d3, to2, 0);
                        String g5 = p13.g(R.string.toolsui_num_cpa, to2);
                        String d4 = WC0.d(vc0.e);
                        if (TX2.b(d4, "data nahi")) {
                            d4 = str2;
                        }
                        AbstractC2111Uh1.c(g5, d4, to2, 0);
                        String g6 = p13.g(R.string.toolsui_num_conv_rate, to2);
                        Double d5 = vc0.f;
                        if (d5 != null) {
                            String concat = String.format(Locale.ENGLISH, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d5.doubleValue() * 100)}, 1)).concat("%");
                            if (concat != null) {
                                str2 = concat;
                            }
                        }
                        AbstractC2111Uh1.c(g6, str2, to2, 0);
                        AbstractC8216w03.a(to2, d.f(c9113zb1, X51.b));
                        String R = SK.R(vc0.h, ", ", null, null, null, 62);
                        if (AbstractC2396Xa2.p(R)) {
                            R = "—";
                        }
                        String h = p13.h(R.string.toolsui_common_source_line, new Object[]{R}, to2);
                        C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(h, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to2, 0, 0, 65530);
                        to2.r(false);
                    }
                    to2.b0(-1892343463);
                    Map map2 = (Map) ((Map) ((J92) obj5).getValue()).get(Long.valueOf(((C8683xt) obj4).a));
                    if (map2 == null) {
                        map2 = I30.N;
                    }
                    for (Map.Entry entry : map2.entrySet()) {
                        XC0 xc02 = (XC0) entry.getKey();
                        String g7 = wc0.g((Double) map.get(xc02), Double.valueOf(((Number) entry.getValue()).doubleValue()));
                        to2.b0(-1892340931);
                        if (g7 == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                            AbstractC2111Uh1.c(p13.h(R.string.toolsui_num_goal, new Object[]{p13.g(AbstractC2111Uh1.e(xc02), to2)}, to2), g7, to2, 0);
                        }
                        to2.r(z2);
                    }
                    to2.r(false);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, X51.c));
                    InterfaceC0216Cb1 b = FY2.b(c9113zb1, FY2.d(0, to2, 0, 1));
                    C7562tO2 c7562tO2 = AbstractC3385ci.a;
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(X51.b), C7363sb1.X, to2, 6);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, b);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, b2);
                    YQ2.c(to2, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO);
                    }
                    YQ2.c(to2, JO.d, h2);
                    String g8 = p13.g(R.string.toolsui_num_add, to2);
                    to2.b0(-296922412);
                    Object Q = to2.Q();
                    if (Q == OO.a) {
                        Q = new A71(interfaceC1367Nd13, 6);
                        to2.l0(Q);
                    }
                    to2.r(false);
                    OV0.a(g8, (InterfaceC0439Ef0) Q, null, null, false, 0L, to2, 48, 60);
                    OV0.c(p13.g(R.string.toolsui_num_ask_read, to2), new C3417cq(11, interfaceC1367Nd1, (Context) obj10), null, null, !map.isEmpty(), 0L, to2, 0, 44);
                    to2.r(true);
                }
                return c0589Fq2;
            default:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                    return c0589Fq2;
                }
                String g9 = p13.g(((List) interfaceC1367Nd13.getValue()) != null ? R.string.settings_safety_screenlock_draw_confirm : ((List) interfaceC1367Nd12.getValue()).isEmpty() ^ true ? R.string.settings_safety_screenlock_draw_replace : R.string.settings_safety_screenlock_draw_first, to3);
                C6655pl2 I4 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(g9, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to3, 0, 0, 65530);
                float f3 = X51.c;
                AbstractC8216w03.a(to3, d.f(c9113zb1, f3));
                AbstractC7102rY2.g(((Number) ((InterfaceC1367Nd1) obj11).getValue()).intValue(), d.d(c9113zb1, 1.0f), new C0858Ig(this.Q, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj7, this.R, (InterfaceC1367Nd1) obj6, (InterfaceC1367Nd1) obj8, (InterfaceC1367Nd1) obj11, (Context) obj10), to3, 48);
                if (!(!((List) interfaceC1367Nd12.getValue()).isEmpty()) && ((List) interfaceC1367Nd13.getValue()) == null) {
                    return c0589Fq2;
                }
                OV0.c(p13.g(((List) AbstractC4244g8.r(c9113zb1, f3, to3, interfaceC1367Nd13)) != null ? R.string.settings_safety_screenlock_start_over : R.string.settings_safety_screenlock_clear_pattern, to3), new C1585Pg(this.Q, (InterfaceC1367Nd1) obj9, this.R, (InterfaceC1367Nd1) obj5, (InterfaceC1367Nd1) obj8, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj11, (Context) obj10), d.d(c9113zb1, 1.0f), null, false, 0L, to3, 384, 56);
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7467t1(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context, InterfaceC1367Nd1 interfaceC1367Nd14, AS as, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd15, TG tg) {
        super(3);
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.V = context;
        this.T = interfaceC1367Nd14;
        this.P = as;
        this.W = c2663Zp1;
        this.U = interfaceC1367Nd15;
        this.X = tg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7467t1(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18) {
        super(3);
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.V = context;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.P = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
        this.X = interfaceC1367Nd18;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7467t1(C1727Qp1 c1727Qp1, VC0 vc0, String str, C8683xt c8683xt, VC0 vc02, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(3);
        this.S = c1727Qp1;
        this.T = vc0;
        this.U = str;
        this.P = c8683xt;
        this.W = vc02;
        this.X = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.V = context;
        this.R = interfaceC1367Nd13;
    }
}
