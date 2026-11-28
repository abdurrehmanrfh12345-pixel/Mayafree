package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class F4 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ Context Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F4(int i, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(3);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = context;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    String g = p13.g(R.string.settings_core_adv_wake_screen_label, to);
                    String g2 = p13.g(R.string.settings_core_adv_wake_screen_label_sub, to);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                    AbstractC5106jZ2.l(g, ((Boolean) interfaceC1367Nd1.getValue()).booleanValue(), new I3(3, interfaceC1367Nd1, this.Q), g2, null, false, "screen_lock.wake_screen", to, 1572864, 48);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g3 = p13.g(R.string.settings_core_hub_battery_title, to2);
                    String g4 = p13.g(R.string.settings_core_battery_master_sub, to2);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
                    AbstractC5106jZ2.l(g3, ((C1825Ro) interfaceC1367Nd12.getValue()).a, new I3(5, interfaceC1367Nd12, this.Q), g4, null, false, "battery.saver", to2, 1572864, 48);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    String g5 = p13.g(R.string.settings_core_battery_wake_label, to3);
                    String g6 = p13.g(R.string.settings_core_battery_wake_sub, to3);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.P;
                    boolean z = ((C1825Ro) interfaceC1367Nd13.getValue()).b;
                    boolean z2 = ((C1825Ro) interfaceC1367Nd13.getValue()).a;
                    Context context = this.Q;
                    AbstractC5106jZ2.l(g5, z, new I3(6, interfaceC1367Nd13, context), g6, null, z2, "battery.wake", to3, 1572864, 16);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    float f = 10;
                    AbstractC5106jZ2.l(AT0.g(c9113zb1, f, to3, R.string.settings_core_battery_screen_label, to3), ((C1825Ro) interfaceC1367Nd13.getValue()).c, new I3(7, interfaceC1367Nd13, context), p13.g(R.string.settings_core_battery_screen_sub, to3), null, ((C1825Ro) interfaceC1367Nd13.getValue()).a, "battery.screen", to3, 1572864, 16);
                    AbstractC5106jZ2.l(AT0.g(c9113zb1, f, to3, R.string.settings_core_battery_guardian_label, to3), ((C1825Ro) interfaceC1367Nd13.getValue()).d, new I3(8, interfaceC1367Nd13, context), p13.g(R.string.settings_core_battery_guardian_sub, to3), null, ((C1825Ro) interfaceC1367Nd13.getValue()).a, "battery.guardian", to3, 1572864, 16);
                    AbstractC5106jZ2.l(AT0.g(c9113zb1, f, to3, R.string.settings_core_battery_character_label, to3), ((C1825Ro) interfaceC1367Nd13.getValue()).e, new I3(9, interfaceC1367Nd13, context), p13.g(R.string.settings_core_battery_character_sub, to3), null, ((C1825Ro) interfaceC1367Nd13.getValue()).a, "battery.character", to3, 1572864, 16);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    String g7 = p13.g(R.string.toolsui_mkt_ask_write, to4);
                    C6655pl2 z3 = C1779Rc1.z();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g7, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z3, to4, 0, 0, 65530);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    float f2 = X51.b;
                    AbstractC8216w03.a(to4, d.f(c9113zb12, f2));
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.P;
                    String str = (String) interfaceC1367Nd14.getValue();
                    C2895ak2 o = AbstractC5106jZ2.o(to4);
                    InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
                    to4.b0(-2049569134);
                    Object Q = to4.Q();
                    if (Q == OO.a) {
                        Q = new E80(interfaceC1367Nd14, 26);
                        to4.l0(Q);
                    }
                    to4.r(false);
                    AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q, d, false, false, null, AbstractC6806qN.a, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to4, 1573296, 12582912, 0, 1966008);
                    String obj4 = AbstractC1564Pa2.s0((String) AbstractC4244g8.r(c9113zb12, f2, to4, interfaceC1367Nd14)).toString();
                    InterfaceC0216Cb1 b = FY2.b(c9113zb12, FY2.d(0, to4, 0, 1));
                    C2525Yh g8 = AbstractC3385ci.g(f2);
                    C2553Yo c2553Yo = C7363sb1.X;
                    C8803yM1 b2 = AbstractC8553xM1.b(g8, c2553Yo, to4, 6);
                    int i = to4.P;
                    InterfaceC3431ct1 n = to4.n();
                    InterfaceC0216Cb1 h = CP0.h(to4, b);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z4 = to4.a instanceof InterfaceC1693Qh;
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to4.f0();
                    if (to4.O) {
                        to4.m(c0995Jo0);
                    } else {
                        to4.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to4, c6060nO, b2);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to4, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to4, i, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to4, c6060nO4, h);
                    String g9 = p13.g(R.string.toolsui_mkt_kind_post, to4);
                    boolean z5 = obj4.length() > 0;
                    Context context2 = this.Q;
                    OV0.c(g9, new C6509pB0(3, context2, obj4), null, null, z5, 0L, to4, 0, 44);
                    OV0.c(p13.g(R.string.toolsui_mkt_kind_reel, to4), new C6509pB0(4, context2, obj4), null, null, obj4.length() > 0, 0L, to4, 0, 44);
                    OV0.c(p13.g(R.string.toolsui_mkt_kind_carousel, to4), new C6509pB0(5, context2, obj4), null, null, obj4.length() > 0, 0L, to4, 0, 44);
                    to4.r(true);
                    AbstractC8216w03.a(to4, d.f(c9113zb12, X51.c));
                    InterfaceC0216Cb1 b3 = FY2.b(c9113zb12, FY2.d(0, to4, 0, 1));
                    C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.g(f2), c2553Yo, to4, 6);
                    int i2 = to4.P;
                    InterfaceC3431ct1 n2 = to4.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to4, b3);
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to4.f0();
                    if (to4.O) {
                        to4.m(c0995Jo0);
                    } else {
                        to4.o0();
                    }
                    YQ2.c(to4, c6060nO, b4);
                    YQ2.c(to4, c6060nO2, n2);
                    if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to4, i2, c6060nO3);
                    }
                    YQ2.c(to4, c6060nO4, h2);
                    OV0.c(p13.g(R.string.toolsui_mkt_cal7, to4), new C6819qQ0(context2, 1), null, null, false, 0L, to4, 0, 60);
                    OV0.c(p13.g(R.string.toolsui_mkt_cal30, to4), new C6819qQ0(context2, 2), null, null, false, 0L, to4, 0, 60);
                    OV0.c(p13.g(R.string.toolsui_mkt_plan, to4), new C6509pB0(6, context2, obj4), null, null, false, 0L, to4, 0, 60);
                    to4.r(true);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    String g10 = p13.g(R.string.toolsui_mkt_personal_label, to5);
                    String g11 = p13.g(R.string.toolsui_mkt_personal_sub, to5);
                    InterfaceC1367Nd1 interfaceC1367Nd15 = this.P;
                    AbstractC5106jZ2.l(g10, ((Boolean) interfaceC1367Nd15.getValue()).booleanValue(), new I3(12, interfaceC1367Nd15, this.Q), g11, null, false, "", to5, 1572864, 48);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    String g12 = p13.g(R.string.toolsui_mkt_competitors, to6);
                    C6655pl2 z6 = C1779Rc1.z();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g12, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z6, to6, 0, 0, 65530);
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    float f3 = X51.b;
                    AbstractC8216w03.a(to6, d.f(c9113zb13, f3));
                    InterfaceC1367Nd1 interfaceC1367Nd16 = this.P;
                    String str2 = (String) interfaceC1367Nd16.getValue();
                    C2895ak2 o2 = AbstractC5106jZ2.o(to6);
                    InterfaceC0216Cb1 d2 = d.d(c9113zb13, 1.0f);
                    to6.b0(-1052857768);
                    boolean g13 = to6.g(interfaceC1367Nd16);
                    Object Q2 = to6.Q();
                    if (g13 || Q2 == OO.a) {
                        Q2 = new TR0(interfaceC1367Nd16, 1);
                        to6.l0(Q2);
                    }
                    to6.r(false);
                    AbstractC6028nG.i(str2, (InterfaceC0543Ff0) Q2, d2, false, false, null, AbstractC6806qN.p, null, null, null, null, null, null, false, null, null, null, false, 0, 0, null, o2, to6, 1573248, 0, 0, 2097080);
                    OV0.c(AT0.g(c9113zb13, f3, to6, R.string.toolsui_mkt_compare, to6), new C3417cq(10, interfaceC1367Nd16, this.Q), null, null, !AbstractC2396Xa2.p((String) interfaceC1367Nd16.getValue()), 0L, to6, 0, 44);
                    String g14 = p13.g(R.string.toolsui_mkt_rivals_note, to6);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g14, a.q(c9113zb13, 0.0f, f3, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to6, 48, 0, 65528);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    String g15 = p13.g(R.string.toolsui_mkt_trends_label, to7);
                    Context context3 = this.Q;
                    String g16 = AbstractC8195vw.g(context3, "maya_marketing", 0, "trends_time", "7:30");
                    String h3 = p13.h(R.string.toolsui_mkt_trends_sub, new Object[]{g16 != null ? g16 : "7:30"}, to7);
                    InterfaceC1367Nd1 interfaceC1367Nd17 = this.P;
                    AbstractC5106jZ2.l(g15, ((Boolean) interfaceC1367Nd17.getValue()).booleanValue(), new I3(13, interfaceC1367Nd17, context3), h3, null, false, "", to7, 1572864, 48);
                    OV0.c(AT0.g(C9113zb1.b, X51.b, to7, R.string.toolsui_mkt_find_ideas, to7), new C6819qQ0(context3, 3), null, null, false, 0L, to7, 0, 60);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    String g17 = p13.g(R.string.toolsui_num_weekly, to8);
                    String g18 = p13.g(R.string.toolsui_num_weekly_sub, to8);
                    InterfaceC1367Nd1 interfaceC1367Nd18 = this.P;
                    AbstractC5106jZ2.l(g17, ((Boolean) interfaceC1367Nd18.getValue()).booleanValue(), new I3(14, interfaceC1367Nd18, this.Q), g18, null, false, "", to8, 1572864, 48);
                }
                return C0589Fq2.a;
            default:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    String g19 = p13.g(R.string.toolsui_num_tuning, to9);
                    C6655pl2 B = C1779Rc1.B();
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g19, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to9, 0, 0, 65530);
                    C9113zb1 c9113zb14 = C9113zb1.b;
                    String g20 = AT0.g(c9113zb14, X51.a, to9, R.string.toolsui_num_tuning_note, to9);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g20, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to9, 0, 0, 65530);
                    String g21 = AT0.g(c9113zb14, X51.b, to9, R.string.toolsui_num_hot_at, to9);
                    InterfaceC1367Nd1 interfaceC1367Nd19 = this.P;
                    String h4 = p13.h(R.string.toolsui_num_points, new Object[]{String.valueOf(((C6327oS0) interfaceC1367Nd19.getValue()).a)}, to9);
                    Context context4 = this.Q;
                    AbstractC2111Uh1.d(g21, h4, new I3(15, interfaceC1367Nd19, context4), to9, 0);
                    AbstractC2111Uh1.d(p13.g(R.string.toolsui_num_alert_drop, to9), AbstractC8195vw.f(((C6327oS0) interfaceC1367Nd19.getValue()).b, "%"), new I3(16, interfaceC1367Nd19, context4), to9, 0);
                    AbstractC2111Uh1.d(p13.g(R.string.toolsui_num_alert_cpl, to9), AbstractC8195vw.f(((C6327oS0) interfaceC1367Nd19.getValue()).c, "%"), new I3(17, interfaceC1367Nd19, context4), to9, 0);
                    if (!TX2.b((C6327oS0) interfaceC1367Nd19.getValue(), AbstractC6577pS0.a)) {
                        RX2.c(new C3417cq(12, interfaceC1367Nd19, context4), null, false, null, null, null, null, null, null, DN.a, to9, 805306368, 510);
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F4(Context context, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(3);
        this.O = 6;
        this.Q = context;
        this.P = interfaceC1367Nd1;
    }
}
