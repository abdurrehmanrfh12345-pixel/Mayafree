package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: p4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6480p4 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6480p4(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, Context context) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = as;
        this.S = context;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C9113zb1 c9113zb1;
        C9113zb1 c9113zb12;
        boolean z;
        boolean z2;
        C9113zb1 c9113zb13;
        float f;
        C9113zb1 c9113zb14;
        int i;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else if (((Boolean) this.P.getValue()).booleanValue()) {
                    C1854Rv0 e = AbstractC9086zU2.e();
                    String g = p13.g(R.string.settings_core_adv_onscreen_title, to);
                    String g2 = p13.g(R.string.settings_core_adv_onscreen_sub, to);
                    AS as = (AS) ((InterfaceC7329sT) this.R);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                    Context context = (Context) this.S;
                    AbstractC5106jZ2.k(e, g, null, g2, 0L, null, false, "behaviour.onscreen", AbstractC1416Np2.o(-2126542904, to, new C4979j4(interfaceC1367Nd1, as, context, this.T)), to, 113246208, 116);
                    C9113zb1 c9113zb15 = C9113zb1.b;
                    float f2 = 16;
                    AbstractC8216w03.a(to, d.f(c9113zb15, f2));
                    AbstractC5106jZ2.k(NU2.d(), p13.g(R.string.settings_core_adv_audio_title, to), null, p13.g(R.string.settings_core_adv_audio_sub, to), 0L, null, false, "behaviour.audio", AbstractC1416Np2.o(-1497362511, to, new C4979j4((InterfaceC1367Nd1) this.U, as, (InterfaceC1367Nd1) this.V, context)), to, 113246208, 116);
                    AbstractC8216w03.a(to, d.f(c9113zb15, f2));
                    AbstractC5106jZ2.k(M03.h0(), p13.g(R.string.settings_core_adv_startup_title, to), null, p13.g(R.string.settings_core_adv_startup_sub, to), 0L, null, false, "behaviour.start_on_boot", AbstractC1416Np2.o(2113374480, to, new C5980n4(0, as, (InterfaceC1367Nd1) this.W, context)), to, 113246208, 116);
                    AbstractC8216w03.a(to, d.f(c9113zb15, f2));
                    AbstractC5106jZ2.k(M03.y0(), p13.g(R.string.toolsui_term_settings_title, to), null, p13.g(R.string.toolsui_term_settings_sub, to), 0L, null, false, "behaviour.terminal", AbstractC1416Np2.o(1429144175, to, new C8225w3(AbstractC6217o03.b(AbstractC1177Lh2.d, to), AbstractC6217o03.b(AbstractC1177Lh2.c, to), as, context, 1)), to, 113246208, 116);
                    AbstractC8216w03.a(to, d.f(c9113zb15, 24));
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else if (((Boolean) this.P.getValue()).booleanValue()) {
                    AbstractC5106jZ2.k(MN2.b(), p13.g(R.string.settings_core_adv_typing_title, to2), null, p13.g(R.string.settings_core_adv_typing_sub, to2), 0L, null, false, "typing.human", AbstractC1416Np2.o(-1433077276, to2, new C7217s1(this.Q, (AS) ((InterfaceC7329sT) this.R), (Context) this.S, this.T, (IW1) this.W, (InterfaceC1367Nd1) this.U, (InterfaceC1367Nd1) this.V)), to2, 113246208, 116);
                    AbstractC8216w03.a(to2, d.f(C9113zb1.b, 24));
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC6028nG.i((String) this.P.getValue(), new R20(this.P, (N20) this.R, this.Q, this.T, (InterfaceC1367Nd1) this.U, (InterfaceC1367Nd1) this.V, (InterfaceC1367Nd1) this.W, (InterfaceC1367Nd1) this.S, 1), d.d(C9113zb1.b, 1.0f), false, false, null, null, VM.c, null, null, null, null, null, false, null, null, null, false, 0, 3, null, AbstractC5106jZ2.o(to3), to3, 12583296, 805306368, 0, 1572728);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    String g3 = p13.g(R.string.toolsui_market_add_symbol, to4);
                    C6655pl2 z3 = C1779Rc1.z();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z3, to4, 0, 0, 65530);
                    C9113zb1 c9113zb16 = C9113zb1.b;
                    float f3 = X51.b;
                    AbstractC8216w03.a(to4, d.f(c9113zb16, f3));
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
                    String str = (String) interfaceC1367Nd12.getValue();
                    to4.b0(322995094);
                    Object Q = to4.Q();
                    if (Q == OO.a) {
                        Q = new E80(interfaceC1367Nd12, 17);
                        to4.l0(Q);
                    }
                    to4.r(false);
                    C4316gQ c4316gQ = new C4316gQ(7, this.P, this.Q, this.T, (InterfaceC1367Nd1) this.U, (AS) ((InterfaceC7329sT) this.R), (QP0) this.V, (Context) this.S);
                    c1589Ph.a();
                    N03.a(str, (InterfaceC0543Ff0) Q, c4316gQ, C1589Ph.c().k, false, null, p13.g(R.string.toolsui_market_search_hint, to4), false, 0, false, 0L, 0L, to4, 48, 0, 4016);
                    to4.b0(323014841);
                    if (((Boolean) this.Q.getValue()).booleanValue()) {
                        c9113zb1 = c9113zb16;
                        AbstractC8216w03.a(to4, d.f(c9113zb1, X51.c));
                        c1589Ph.a();
                        AbstractC7517tD1.a(d.l(c9113zb1, 18), C1589Ph.c().k, 2, 0L, 0, to4, 390, 24);
                    } else {
                        c9113zb1 = c9113zb16;
                    }
                    boolean z4 = false;
                    to4.r(false);
                    to4.b0(323022773);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.T;
                    if (!AbstractC2396Xa2.p((String) interfaceC1367Nd13.getValue())) {
                        String str2 = (String) AbstractC4244g8.r(c9113zb1, f3, to4, interfaceC1367Nd13);
                        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        c1589Ph.a();
                        c9113zb12 = c9113zb1;
                        AbstractC2020Tk2.b(str2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to4, 0, 0, 65530);
                        z4 = false;
                    } else {
                        c9113zb12 = c9113zb1;
                    }
                    to4.r(z4);
                    for (C5377ke2 c5377ke2 : (List) ((InterfaceC1367Nd1) this.U).getValue()) {
                        C9113zb1 c9113zb17 = c9113zb12;
                        AbstractC8216w03.a(to4, d.f(c9113zb17, X51.b));
                        InterfaceC0216Cb1 o = a.o(androidx.compose.foundation.a.e(d.d(c9113zb17, 1.0f), false, null, null, new C6468p1((C7818uQ0) ((InterfaceC0959Jf0) this.W), c5377ke2, (Context) this.S, (InterfaceC1367Nd1) this.U, this.P, this.T), 7), 0.0f, X51.a, 1);
                        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to4, 48);
                        int i2 = to4.P;
                        InterfaceC3431ct1 n = to4.n();
                        InterfaceC0216Cb1 h = CP0.h(to4, o);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo0 = JO.b;
                        boolean z5 = to4.a instanceof InterfaceC1693Qh;
                        if (!z5) {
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
                        YQ2.c(to4, c6060nO, b);
                        C6060nO c6060nO2 = JO.e;
                        YQ2.c(to4, c6060nO2, n);
                        C6060nO c6060nO3 = JO.g;
                        if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i2))) {
                            AbstractC4244g8.n(i2, to4, i2, c6060nO3);
                        }
                        C6060nO c6060nO4 = JO.d;
                        YQ2.c(to4, c6060nO4, h);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to4, 0);
                        int i3 = to4.P;
                        InterfaceC3431ct1 n2 = to4.n();
                        InterfaceC0216Cb1 h2 = CP0.h(to4, layoutWeightElement);
                        if (!z5) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to4.f0();
                        if (to4.O) {
                            to4.m(c0995Jo0);
                        } else {
                            to4.o0();
                        }
                        YQ2.c(to4, c6060nO, a);
                        YQ2.c(to4, c6060nO2, n2);
                        if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i3))) {
                            AbstractC4244g8.n(i3, to4, i3, c6060nO3);
                        }
                        YQ2.c(to4, c6060nO4, h2);
                        String str3 = c5377ke2.a;
                        C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(str3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to4, 0, 0, 65530);
                        List m = TK.m(c5377ke2.b, c5377ke2.c);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj4 : m) {
                            if (!AbstractC2396Xa2.p((String) obj4)) {
                                arrayList.add(obj4);
                            }
                        }
                        String R = SK.R(arrayList, " · ", null, null, null, 62);
                        C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph c1589Ph2 = C1589Ph.a;
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(R, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, I3, to4, 0, 3072, 57338);
                        to4.r(true);
                        C1854Rv0 i4 = M03.i();
                        c1589Ph2.a();
                        AbstractC0699Gs0.a(i4, null, d.l(c9113zb17, 18), C1589Ph.c().k, to4, 432, 0);
                        to4.r(true);
                        c9113zb12 = c9113zb17;
                    }
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    String g4 = p13.g(R.string.settings_safety_screenlock_pin_intro, to5);
                    C6655pl2 I4 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to5, 0, 0, 65530);
                    C9113zb1 c9113zb18 = C9113zb1.b;
                    float f4 = X51.c;
                    AbstractC8216w03.a(to5, d.f(c9113zb18, f4));
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.P;
                    String str4 = (String) interfaceC1367Nd14.getValue();
                    C4923iq1 c4923iq1 = new C4923iq1();
                    C6013nC0 c6013nC0 = new C6013nC0(0, null, 8, 0, 123);
                    C2895ak2 o2 = AbstractC5106jZ2.o(to5);
                    InterfaceC0216Cb1 d = d.d(c9113zb18, 1.0f);
                    to5.b0(-1477357758);
                    Object Q2 = to5.Q();
                    if (Q2 == OO.a) {
                        Q2 = new C5726m3(interfaceC1367Nd14, this.Q, 12);
                        to5.l0(Q2);
                    }
                    to5.r(false);
                    AbstractC6028nG.i(str4, (InterfaceC0543Ff0) Q2, d, false, false, null, null, NN.a, null, null, null, null, null, false, c4923iq1, c6013nC0, null, true, 0, 0, null, o2, to5, 12583344, 12779520, 0, 1916792);
                    AbstractC8216w03.a(to5, d.f(c9113zb18, f4));
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to5, 0);
                    int i5 = to5.P;
                    InterfaceC3431ct1 n3 = to5.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to5, c9113zb18);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to5.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo02);
                    } else {
                        to5.o0();
                    }
                    YQ2.c(to5, JO.f, b2);
                    YQ2.c(to5, JO.e, n3);
                    C6060nO c6060nO5 = JO.g;
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to5, i5, c6060nO5);
                    }
                    YQ2.c(to5, JO.d, h3);
                    String g5 = p13.g(R.string.settings_safety_screenlock_save_pin, to5);
                    boolean z6 = ((String) interfaceC1367Nd14.getValue()).length() > 0;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    Context context2 = (Context) this.S;
                    InterfaceC1367Nd1 interfaceC1367Nd15 = this.Q;
                    InterfaceC1367Nd1 interfaceC1367Nd16 = this.T;
                    InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) this.U;
                    InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) this.V;
                    InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) this.W;
                    OV0.a(g5, new C4816iP1(context2, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd18, interfaceC1367Nd19, 0), layoutWeightElement2, null, z6, 0L, to5, 0, 40);
                    to5.b0(-288500893);
                    if (((String) interfaceC1367Nd17.getValue()).length() > 0) {
                        String f5 = AbstractC6454oy.f(c9113zb18, f4, to5, R.string.settings_safety_screenlock_clear_pin, to5);
                        z = false;
                        C4816iP1 c4816iP1 = new C4816iP1(context2, interfaceC1367Nd17, interfaceC1367Nd14, (InterfaceC1367Nd1) this.R, interfaceC1367Nd19, interfaceC1367Nd15, interfaceC1367Nd16, 1);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        z2 = true;
                        OV0.c(f5, c4816iP1, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), null, false, 0L, to5, 0, 56);
                    } else {
                        z = false;
                        z2 = true;
                    }
                    to5.r(z);
                    to5.r(z2);
                }
                return C0589Fq2.a;
            default:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC5106jZ2.b(p13.g(R.string.settings_safety_wagroups_name_label, to6), null, to6, 0, 2);
                    InterfaceC1367Nd1 interfaceC1367Nd110 = this.P;
                    String str5 = (String) interfaceC1367Nd110.getValue();
                    C2895ak2 o3 = AbstractC5106jZ2.o(to6);
                    C9113zb1 c9113zb19 = C9113zb1.b;
                    InterfaceC0216Cb1 d2 = d.d(c9113zb19, 1.0f);
                    to6.b0(127988653);
                    boolean g6 = to6.g(interfaceC1367Nd110);
                    Object Q3 = to6.Q();
                    Object obj5 = OO.a;
                    if (g6 || Q3 == obj5) {
                        Q3 = new C5733m42(interfaceC1367Nd110, 19);
                        to6.l0(Q3);
                    }
                    to6.r(false);
                    AbstractC6028nG.i(str5, (InterfaceC0543Ff0) Q3, d2, false, false, null, null, AbstractC7059rO.e, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o3, to6, 12583296, 12582912, 0, 1965944);
                    float f6 = 14;
                    AbstractC5106jZ2.b(IB0.h(c9113zb19, f6, to6, R.string.settings_safety_wagroups_send_to_label, to6), null, to6, 0, 2);
                    InterfaceC1367Nd1 interfaceC1367Nd111 = this.Q;
                    String str6 = (String) interfaceC1367Nd111.getValue();
                    C2895ak2 o4 = AbstractC5106jZ2.o(to6);
                    InterfaceC0216Cb1 d3 = d.d(c9113zb19, 1.0f);
                    to6.b0(128001774);
                    boolean g7 = to6.g(interfaceC1367Nd111);
                    Object Q4 = to6.Q();
                    if (g7 || Q4 == obj5) {
                        Q4 = new C5733m42(interfaceC1367Nd111, 20);
                        to6.l0(Q4);
                    }
                    to6.r(false);
                    List list = (List) this.U;
                    AbstractC6028nG.i(str6, (InterfaceC0543Ff0) Q4, d3, false, false, null, null, AbstractC1416Np2.o(-627015606, to6, new LD0(2, list)), null, null, null, null, null, false, null, null, null, true, 0, 0, null, o4, to6, 12583296, 12582912, 0, 1965944);
                    to6.b0(128009666);
                    if (!list.isEmpty()) {
                        c9113zb13 = c9113zb19;
                        AbstractC8216w03.a(to6, d.f(c9113zb13, 8));
                        AbstractC6617pc0.a(null, AbstractC3385ci.g(6), null, 0, 0, null, AbstractC1416Np2.o(-1857673324, to6, new C7650tk2(6, list, interfaceC1367Nd111)), to6, 1572912, 61);
                    } else {
                        c9113zb13 = c9113zb19;
                    }
                    to6.r(false);
                    AbstractC8216w03.a(to6, d.f(c9113zb13, f6));
                    AbstractC5106jZ2.b(p13.g(R.string.settings_safety_wagroups_message_label, to6), null, to6, 0, 2);
                    InterfaceC1367Nd1 interfaceC1367Nd112 = this.T;
                    String str7 = (String) interfaceC1367Nd112.getValue();
                    C2895ak2 o5 = AbstractC5106jZ2.o(to6);
                    InterfaceC0216Cb1 d4 = d.d(c9113zb13, 1.0f);
                    to6.b0(128026257);
                    boolean g8 = to6.g(interfaceC1367Nd112);
                    Object Q5 = to6.Q();
                    if (g8 || Q5 == obj5) {
                        Q5 = new C5733m42(interfaceC1367Nd112, 21);
                        to6.l0(Q5);
                    }
                    to6.r(false);
                    C9113zb1 c9113zb110 = c9113zb13;
                    AbstractC6028nG.i(str7, (InterfaceC0543Ff0) Q5, d4, false, false, null, null, AbstractC7059rO.f, null, null, null, null, null, false, null, null, null, false, 0, 5, null, o5, to6, 12583296, 805306368, 0, 1572728);
                    float f7 = 10;
                    AbstractC8216w03.a(to6, d.f(c9113zb110, f7));
                    List list2 = (List) this.V;
                    if (list2.isEmpty()) {
                        to6.b0(-325753830);
                        AbstractC5106jZ2.a(p13.g(R.string.settings_safety_wagroups_no_placeholders, to6), null, EnumC2685Zv.O, to6, 384, 2);
                        to6.r(false);
                        i = 0;
                        c9113zb14 = c9113zb110;
                        f = f7;
                    } else {
                        to6.b0(-325563583);
                        String g9 = p13.g(R.string.settings_safety_wagroups_will_ask, to6);
                        C6655pl2 I5 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        f = f7;
                        AbstractC2020Tk2.b(g9, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I5, to6, 0, 0, 65530);
                        float f8 = 6;
                        c9113zb14 = c9113zb110;
                        AbstractC8216w03.a(to6, d.f(c9113zb14, f8));
                        AbstractC6617pc0.a(null, AbstractC3385ci.g(f8), null, 0, 0, null, AbstractC1416Np2.o(1378634516, to6, new C1903Sh1(1, list2)), to6, 1572912, 61);
                        i = 0;
                        to6.r(false);
                    }
                    AbstractC8216w03.a(to6, d.f(c9113zb14, 16));
                    C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to6, i);
                    int i6 = to6.P;
                    InterfaceC3431ct1 n4 = to6.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to6, c9113zb14);
                    KO.f.getClass();
                    InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
                    if (!(to6.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to6.f0();
                    if (to6.O) {
                        to6.m(interfaceC0439Ef0);
                    } else {
                        to6.o0();
                    }
                    YQ2.c(to6, JO.f, b3);
                    YQ2.c(to6, JO.e, n4);
                    C6060nO c6060nO6 = JO.g;
                    if (to6.O || !TX2.b(to6.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to6, i6, c6060nO6);
                    }
                    YQ2.c(to6, JO.d, h4);
                    String g10 = p13.g(R.string.settings_safety_wagroups_save_format, to6);
                    C1854Rv0 q = M03.q();
                    boolean z7 = !AbstractC2396Xa2.p((String) interfaceC1367Nd110.getValue());
                    InterfaceC1367Nd1 interfaceC1367Nd113 = this.Q;
                    InterfaceC1367Nd1 interfaceC1367Nd114 = this.T;
                    OV0.a(g10, new C1461Ob((C5480l4) ((InterfaceC0543Ff0) this.R), (DJ1) this.S, interfaceC1367Nd110, interfaceC1367Nd113, interfaceC1367Nd114, 25), null, q, (z7 && (AbstractC2396Xa2.p((String) interfaceC1367Nd113.getValue()) ^ true) && (AbstractC2396Xa2.p((String) interfaceC1367Nd114.getValue()) ^ true)) ? 1 : i, 0L, to6, 0, 36);
                    AbstractC8216w03.a(to6, d.p(c9113zb14, f));
                    OV0.c(p13.g(R.string.settings_safety_common_cancel, to6), (InterfaceC0439Ef0) this.W, null, null, false, 0L, to6, 0, 60);
                    to6.r(true);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6480p4(N20 n20, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.R = n20;
        this.Q = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
        this.S = interfaceC1367Nd17;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6480p4(InterfaceC1367Nd1 interfaceC1367Nd1, AS as, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, QP0 qp0, Context context, InterfaceC1367Nd1 interfaceC1367Nd14, C7818uQ0 c7818uQ0) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.R = as;
        this.Q = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.V = qp0;
        this.S = context;
        this.U = interfaceC1367Nd14;
        this.W = c7818uQ0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6480p4(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, AS as, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = as;
        this.S = context;
        this.T = interfaceC1367Nd13;
        this.W = iw1;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6480p4(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, Context context) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.S = context;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
        this.R = interfaceC1367Nd17;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6480p4(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, List list, InterfaceC1367Nd1 interfaceC1367Nd13, List list2, InterfaceC0439Ef0 interfaceC0439Ef0, C5480l4 c5480l4, DJ1 dj1) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.U = list;
        this.T = interfaceC1367Nd13;
        this.V = list2;
        this.W = interfaceC0439Ef0;
        this.R = c5480l4;
        this.S = dj1;
    }
}
