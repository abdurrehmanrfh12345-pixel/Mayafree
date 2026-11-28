package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* renamed from: s3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7225s3 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7225s3(InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(2);
        this.O = i;
        this.P = interfaceC1367Nd1;
    }

    private final Object c(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            C2525Yh g = AbstractC3385ci.g(8);
            C9113zb1 c9113zb1 = C9113zb1.b;
            C7547tL a = AbstractC7047rL.a(g, C7363sb1.a0, to, 6);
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
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            String g2 = p13.g(R.string.toolsui_home_label_note, to);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
            String str = (String) interfaceC1367Nd1.getValue();
            to.b0(-131969067);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = new TR0(interfaceC1367Nd1, 2);
                to.l0(Q);
            }
            to.r(false);
            AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q, null, false, false, null, AbstractC7555tN.r, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to), to, 1572912, 12582912, 0, 1966012);
            to.r(true);
        }
        return C0589Fq2.a;
    }

    private final Object e(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            C7238s60.a.a(0, to, null, ((Boolean) this.P.getValue()).booleanValue());
        }
        return C0589Fq2.a;
    }

    private final Object f(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
            if (((C5856mZ1) interfaceC1367Nd1.getValue()) != null) {
                to.b0(1367006551);
                Object Q = to.Q();
                if (Q == OO.a) {
                    Q = new C6348oX1(interfaceC1367Nd1, 3);
                    to.l0(Q);
                }
                to.r(false);
                AbstractC6028nG.g((InterfaceC0439Ef0) Q, null, false, null, null, null, null, null, null, WN.v, to, 805306374, 510);
            }
        }
        return C0589Fq2.a;
    }

    private final Object h(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            C5856mZ1 c5856mZ1 = (C5856mZ1) this.P.getValue();
            String str = c5856mZ1 != null ? c5856mZ1.a : null;
            to.b0(1366779272);
            if (str == null) {
                str = p13.g(R.string.toolsui_sites_entries_btn, to);
            }
            to.r(false);
            AbstractC2020Tk2.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
        }
        return C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        String str;
        long j;
        int i;
        int i2;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                    int i3 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z = to.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to, c6060nO, a);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to, i3, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to, c6060nO4, h);
                    String g = p13.g(R.string.settings_core_adult_last_check, to);
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 14));
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                    int i4 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO, b);
                    YQ2.c(to, c6060nO2, n2);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to, i4, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h2);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                    boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
                    to.b0(1468595433);
                    Object Q = to.Q();
                    if (Q == OO.a) {
                        Q = new C6975r3(interfaceC1367Nd1, 0);
                        to.l0(Q);
                    }
                    to.r(false);
                    c1589Ph.a();
                    AbstractC4013fD.a(booleanValue, (InterfaceC0543Ff0) Q, null, false, AbstractC7606tZ2.a(C1589Ph.c().k, to), null, to, 48);
                    AbstractC8216w03.a(to, d.p(c9113zb1, 6));
                    String h3 = p13.h(R.string.settings_core_adult_tick, new Object[]{"18"}, to);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
                    to.r(true);
                    to.r(true);
                }
                return C0589Fq2.a;
            case 1:
                this.P.setValue(new C0269Co2(W81.c((C0099Ay0) obj, (C0099Ay0) obj2)));
                return C0589Fq2.a;
            case 2:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    to2.b0(-668667647);
                    Object Q2 = to2.Q();
                    if (Q2 == OO.a) {
                        Q2 = new r(this.P, 19);
                        to2.l0(Q2);
                    }
                    to2.r(false);
                    RX2.c((InterfaceC0439Ef0) Q2, null, false, null, null, null, null, null, null, AbstractC8801yM.f, to2, 805306374, 510);
                }
                return C0589Fq2.a;
            case 3:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    C6668pp c6668pp = (C6668pp) this.P.getValue();
                    to3.b0(1932711423);
                    if (c6668pp == null) {
                        str = null;
                    } else {
                        to3.b0(1932711855);
                        str = c6668pp.b;
                        if (AbstractC2396Xa2.p(str)) {
                            str = p13.g(R.string.toolsui_home_maya_device, to3);
                        }
                        to3.r(false);
                    }
                    to3.r(false);
                    to3.b0(1932711245);
                    if (str == null) {
                        str = p13.g(R.string.toolsui_home_bt_title, to3);
                    }
                    to3.r(false);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 4:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    to4.b0(-1817246094);
                    Object Q3 = to4.Q();
                    if (Q3 == OO.a) {
                        Q3 = new r(this.P, 26);
                        to4.l0(Q3);
                    }
                    to4.r(false);
                    RX2.c((InterfaceC0439Ef0) Q3, null, false, null, null, null, null, null, null, FM.b, to4, 805306374, 510);
                }
                return C0589Fq2.a;
            case 5:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    to5.b0(-1817222316);
                    Object Q4 = to5.Q();
                    if (Q4 == OO.a) {
                        Q4 = new r(this.P, 28);
                        to5.l0(Q4);
                    }
                    to5.r(false);
                    RX2.c((InterfaceC0439Ef0) Q4, null, false, null, null, null, null, null, null, FM.e, to5, 805306374, 510);
                }
                return C0589Fq2.a;
            case 6:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    to6.b0(-1524174401);
                    Object Q5 = to6.Q();
                    if (Q5 == OO.a) {
                        Q5 = new HA(this.P, 13);
                        to6.l0(Q5);
                    }
                    to6.r(false);
                    RX2.c((InterfaceC0439Ef0) Q5, null, false, null, null, null, null, null, null, IM.c, to6, 805306374, 510);
                }
                return C0589Fq2.a;
            case 7:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    String g2 = p13.g(R.string.toolsui_code_tab_live, to7);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
                    String j2 = AbstractC5894mj.j(g2, ((Boolean) interfaceC1367Nd12.getValue()).booleanValue() ? "  ●" : "");
                    C6655pl2 x = C1779Rc1.x();
                    if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                        C1589Ph.a.a();
                        j = C1589Ph.c().k;
                    } else {
                        C1589Ph.a.a();
                        j = C1589Ph.c().p;
                    }
                    AbstractC2020Tk2.b(j2, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to7, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 8:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    to8.b0(1577124211);
                    Object Q6 = to8.Q();
                    if (Q6 == OO.a) {
                        Q6 = new XH(this.P, 2);
                        to8.l0(Q6);
                    }
                    to8.r(false);
                    AbstractC6028nG.g((InterfaceC0439Ef0) Q6, null, false, null, null, null, null, null, null, MM.h, to8, 805306374, 510);
                }
                return C0589Fq2.a;
            case 9:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to9, 0);
                    int i5 = to9.P;
                    InterfaceC3431ct1 n3 = to9.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to9, c9113zb12);
                    KO.f.getClass();
                    InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
                    if (!(to9.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to9.f0();
                    if (to9.O) {
                        to9.m(interfaceC0439Ef0);
                    } else {
                        to9.o0();
                    }
                    YQ2.c(to9, JO.f, a2);
                    YQ2.c(to9, JO.e, n3);
                    C6060nO c6060nO5 = JO.g;
                    if (to9.O || !TX2.b(to9.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to9, i5, c6060nO5);
                    }
                    YQ2.c(to9, JO.d, h4);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.P;
                    String str2 = (String) interfaceC1367Nd13.getValue();
                    C2895ak2 o = AbstractC5106jZ2.o(to9);
                    InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
                    to9.b0(1814760652);
                    boolean g3 = to9.g(interfaceC1367Nd13);
                    Object Q7 = to9.Q();
                    if (g3 || Q7 == OO.a) {
                        Q7 = new C6975r3(interfaceC1367Nd13, 20);
                        to9.l0(Q7);
                    }
                    to9.r(false);
                    AbstractC6028nG.i(str2, (InterfaceC0543Ff0) Q7, d, false, false, null, null, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to9, 384, 12582912, 0, 1966072);
                    String g4 = AT0.g(c9113zb12, 8, to9, R.string.toolsui_code_rename_note, to9);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to9, 0, 0, 65530);
                    to9.r(true);
                }
                return C0589Fq2.a;
            case 10:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    to10.b0(1577153048);
                    Object Q8 = to10.Q();
                    if (Q8 == OO.a) {
                        Q8 = new XH(this.P, 4);
                        to10.l0(Q8);
                    }
                    to10.r(false);
                    AbstractC6028nG.g((InterfaceC0439Ef0) Q8, null, false, null, null, null, null, null, null, MM.k, to10, 805306374, 510);
                }
                return C0589Fq2.a;
            case 11:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to11.F()) {
                    to11.V();
                } else {
                    to11.b0(-1907053669);
                    Object Q9 = to11.Q();
                    if (Q9 == OO.a) {
                        Q9 = new XH(this.P, 9);
                        to11.l0(Q9);
                    }
                    to11.r(false);
                    AbstractC6028nG.g((InterfaceC0439Ef0) Q9, null, false, null, null, null, null, null, null, UM.e, to11, 805306374, 510);
                }
                return C0589Fq2.a;
            case 12:
                TO to12 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to12.F()) {
                    to12.V();
                } else {
                    to12.b0(-1907021664);
                    Object Q10 = to12.Q();
                    if (Q10 == OO.a) {
                        Q10 = new XH(this.P, 11);
                        to12.l0(Q10);
                    }
                    to12.r(false);
                    AbstractC6028nG.g((InterfaceC0439Ef0) Q10, null, false, null, null, null, null, null, null, UM.h, to12, 805306374, 510);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                this.P.setValue(new C0269Co2(W81.c((C0099Ay0) obj, (C0099Ay0) obj2)));
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to13 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to13.F()) {
                    to13.V();
                } else {
                    to13.b0(1585582255);
                    Object Q11 = to13.Q();
                    if (Q11 == OO.a) {
                        Q11 = new XH(this.P, 15);
                        to13.l0(Q11);
                    }
                    to13.r(false);
                    RX2.c((InterfaceC0439Ef0) Q11, null, false, null, null, null, null, null, null, WM.c, to13, 805306374, 510);
                }
                return C0589Fq2.a;
            case 15:
                TO to14 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to14.F()) {
                    to14.V();
                } else {
                    to14.b0(-1114050438);
                    Object Q12 = to14.Q();
                    if (Q12 == OO.a) {
                        Q12 = new XH(this.P, 17);
                        to14.l0(Q12);
                    }
                    to14.r(false);
                    RX2.c((InterfaceC0439Ef0) Q12, null, false, null, null, null, null, null, null, WM.e, to14, 805306374, 510);
                }
                return C0589Fq2.a;
            case 16:
                TO to15 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to15.F()) {
                    to15.V();
                } else {
                    to15.b0(-664679013);
                    Object Q13 = to15.Q();
                    if (Q13 == OO.a) {
                        Q13 = new XH(this.P, 28);
                        to15.l0(Q13);
                    }
                    to15.r(false);
                    RX2.c((InterfaceC0439Ef0) Q13, null, false, null, null, null, null, null, null, AbstractC3552dN.l, to15, 805306374, 510);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to16 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to16.F()) {
                    to16.V();
                } else {
                    to16.b0(225520571);
                    Object Q14 = to16.Q();
                    if (Q14 == OO.a) {
                        Q14 = new C8750y90(this.P, 1);
                        to16.l0(Q14);
                    }
                    to16.r(false);
                    RX2.c((InterfaceC0439Ef0) Q14, null, false, null, null, null, null, null, null, AbstractC3552dN.n, to16, 805306374, 510);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to17 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to17.F()) {
                    to17.V();
                } else {
                    to17.b0(-664719428);
                    Object Q15 = to17.Q();
                    if (Q15 == OO.a) {
                        Q15 = new C8750y90(this.P, 5);
                        to17.l0(Q15);
                    }
                    to17.r(false);
                    RX2.c((InterfaceC0439Ef0) Q15, null, false, null, null, null, null, null, null, AbstractC3552dN.h, to17, 805306374, 510);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to18 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to18.F()) {
                    to18.V();
                } else {
                    C2525Yh g5 = AbstractC3385ci.g(8);
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    C7547tL a3 = AbstractC7047rL.a(g5, C7363sb1.a0, to18, 6);
                    int i6 = to18.P;
                    InterfaceC3431ct1 n4 = to18.n();
                    InterfaceC0216Cb1 h5 = CP0.h(to18, c9113zb13);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to18.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to18.f0();
                    if (to18.O) {
                        to18.m(c0995Jo02);
                    } else {
                        to18.o0();
                    }
                    YQ2.c(to18, JO.f, a3);
                    YQ2.c(to18, JO.e, n4);
                    C6060nO c6060nO6 = JO.g;
                    if (to18.O || !TX2.b(to18.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to18, i6, c6060nO6);
                    }
                    YQ2.c(to18, JO.d, h5);
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.P;
                    String str3 = (String) interfaceC1367Nd14.getValue();
                    to18.b0(-1236196682);
                    Object Q16 = to18.Q();
                    if (Q16 == OO.a) {
                        Q16 = new E80(interfaceC1367Nd14, 5);
                        to18.l0(Q16);
                    }
                    to18.r(false);
                    AbstractC8082vT2.c(str3, (InterfaceC0543Ff0) Q16, p13.g(R.string.toolsui_play_my_name, to18), d.d(c9113zb13, 1.0f), null, 0, null, to18, 3120, 112);
                    AbstractC8082vT2.d(p13.g(R.string.toolsui_play_name_rule, to18), null, false, to18, 0, 6);
                    to18.r(true);
                }
                return C0589Fq2.a;
            case 20:
                TO to19 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to19.F()) {
                    to19.V();
                } else {
                    String str4 = (String) this.P.getValue();
                    int hashCode = str4.hashCode();
                    if (hashCode == -1960875454) {
                        if (str4.equals("pollinations")) {
                            i = R.string.settings_voice_images_token_hint;
                            AbstractC2020Tk2.b(p13.g(i, to19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                        }
                        i = R.string.settings_voice_common_api_key_hint;
                        AbstractC2020Tk2.b(p13.g(i, to19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                    } else if (hashCode != -1249537483) {
                        if (hashCode == -1033557701 && str4.equals("nvidia")) {
                            i = R.string.settings_voice_images_key_nvidia_hint;
                            AbstractC2020Tk2.b(p13.g(i, to19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                        }
                        i = R.string.settings_voice_common_api_key_hint;
                        AbstractC2020Tk2.b(p13.g(i, to19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                    } else {
                        if (str4.equals("gemini")) {
                            i = R.string.settings_voice_images_key_gemini_hint;
                            AbstractC2020Tk2.b(p13.g(i, to19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                        }
                        i = R.string.settings_voice_common_api_key_hint;
                        AbstractC2020Tk2.b(p13.g(i, to19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                    }
                }
                return C0589Fq2.a;
            case 21:
                TO to20 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to20.F()) {
                    to20.V();
                } else {
                    String str5 = (String) this.P.getValue();
                    int hashCode2 = str5.hashCode();
                    if (hashCode2 == -1960875454) {
                        if (str5.equals("pollinations")) {
                            i2 = R.string.settings_voice_images_model_pollinations_hint;
                            AbstractC2020Tk2.b(p13.g(i2, to20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                        }
                        i2 = R.string.settings_voice_images_model_openai_hint;
                        AbstractC2020Tk2.b(p13.g(i2, to20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                    } else if (hashCode2 != -1249537483) {
                        if (hashCode2 == -1033557701 && str5.equals("nvidia")) {
                            i2 = R.string.settings_voice_images_model_nvidia_hint;
                            AbstractC2020Tk2.b(p13.g(i2, to20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                        }
                        i2 = R.string.settings_voice_images_model_openai_hint;
                        AbstractC2020Tk2.b(p13.g(i2, to20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                    } else {
                        if (str5.equals("gemini")) {
                            i2 = R.string.settings_voice_images_model_gemini_hint;
                            AbstractC2020Tk2.b(p13.g(i2, to20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                        }
                        i2 = R.string.settings_voice_images_model_openai_hint;
                        AbstractC2020Tk2.b(p13.g(i2, to20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                    }
                }
                return C0589Fq2.a;
            case 22:
                TO to21 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to21.F()) {
                    to21.V();
                } else {
                    to21.b0(-1315236751);
                    Object Q17 = to21.Q();
                    if (Q17 == OO.a) {
                        Q17 = new ON0(this.P, 9);
                        to21.l0(Q17);
                    }
                    to21.r(false);
                    RX2.c((InterfaceC0439Ef0) Q17, null, false, null, null, null, null, null, null, AbstractC6806qN.e, to21, 805306374, 510);
                }
                return C0589Fq2.a;
            case 23:
                TO to22 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to22.F()) {
                    to22.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd15 = this.P;
                    String str6 = (String) interfaceC1367Nd15.getValue();
                    C2895ak2 o2 = AbstractC5106jZ2.o(to22);
                    to22.b0(-1489368061);
                    Object Q18 = to22.Q();
                    if (Q18 == OO.a) {
                        Q18 = new E80(interfaceC1367Nd15, 29);
                        to22.l0(Q18);
                    }
                    to22.r(false);
                    AbstractC6028nG.i(str6, (InterfaceC0543Ff0) Q18, null, false, false, null, AbstractC6806qN.j, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o2, to22, 1572912, 12582912, 0, 1966012);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return c(obj, obj2);
            case 25:
                TO to23 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to23.F()) {
                    to23.V();
                } else {
                    to23.b0(-1100146321);
                    Object Q19 = to23.Q();
                    if (Q19 == OO.a) {
                        Q19 = new ON0(this.P, 29);
                        to23.l0(Q19);
                    }
                    to23.r(false);
                    RX2.c((InterfaceC0439Ef0) Q19, null, false, null, null, null, null, null, null, AbstractC8055vN.f, to23, 805306374, 510);
                }
                return C0589Fq2.a;
            case 26:
                return e(obj, obj2);
            case 27:
                return f(obj, obj2);
            case 28:
                return h(obj, obj2);
            default:
                TO to24 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to24.F()) {
                    to24.V();
                } else {
                    to24.b0(-1997889830);
                    Object Q20 = to24.Q();
                    if (Q20 == OO.a) {
                        Q20 = new C6348oX1(this.P, 6);
                        to24.l0(Q20);
                    }
                    to24.r(false);
                    AbstractC6028nG.g((InterfaceC0439Ef0) Q20, null, false, null, null, null, null, null, null, WN.k, to24, 805306374, 510);
                }
                return C0589Fq2.a;
        }
    }
}
