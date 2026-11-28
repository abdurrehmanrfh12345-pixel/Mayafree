package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: rS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7075rS extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7075rS(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        super(3);
        this.O = i;
        this.Q = obj;
        this.P = z;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        String h;
        boolean z2;
        boolean z3;
        Object obj4;
        long j;
        long j2;
        boolean z4 = this.P;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj5 = this.Q;
        Object obj6 = this.S;
        Object obj7 = this.R;
        Object obj8 = this.T;
        switch (this.O) {
            case 0:
                C5826mS c5826mS = (C5826mS) obj;
                TO to = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= to.g(c5826mS) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && to.F()) {
                    to.V();
                } else {
                    String str = (String) ((InterfaceC0959Jf0) obj5).j(to, 0);
                    if (!(!AbstractC2396Xa2.p(str))) {
                        throw new IllegalStateException("Label must not be blank".toString());
                    }
                    AbstractC8825yS.b(str, this.P, c5826mS, (InterfaceC0216Cb1) obj7, (InterfaceC1063Kf0) obj6, (InterfaceC0439Ef0) obj8, to, (intValue << 6) & 896);
                }
                return c0589Fq2;
            case 1:
                int intValue2 = ((Number) obj).intValue();
                int intValue3 = ((Number) obj2).intValue();
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                InterfaceC8641xi1 interfaceC8641xi1 = (InterfaceC8641xi1) obj5;
                if (!booleanValue) {
                    intValue2 = interfaceC8641xi1.e(intValue2);
                }
                if (!booleanValue) {
                    intValue3 = interfaceC8641xi1.e(intValue3);
                }
                if (z4) {
                    C0669Gk2 c0669Gk2 = (C0669Gk2) obj7;
                    long j3 = c0669Gk2.b;
                    int i = C4904il2.c;
                    if (intValue2 != ((int) (j3 >> 32)) || intValue3 != ((int) (j3 & 4294967295L))) {
                        int min = Math.min(intValue2, intValue3);
                        EnumC2438Xl0 enumC2438Xl0 = EnumC2438Xl0.N;
                        C8900yk2 c8900yk2 = (C8900yk2) obj6;
                        if (min >= 0) {
                            int max = Math.max(intValue2, intValue3);
                            C9119zd c9119zd = c0669Gk2.a;
                            if (max <= c9119zd.N.length()) {
                                if (booleanValue || intValue2 == intValue3) {
                                    c8900yk2.u(false);
                                    c8900yk2.r(enumC2438Xl0);
                                } else {
                                    c8900yk2.h(true);
                                }
                                ((C7032rH0) obj8).t.l(new C0669Gk2(c9119zd, JO2.a(intValue2, intValue3), (C4904il2) null));
                                z = true;
                                return Boolean.valueOf(z);
                            }
                        }
                        c8900yk2.u(false);
                        c8900yk2.r(enumC2438Xl0);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 2:
                C7797uL c7797uL = (C7797uL) obj;
                TO to2 = (TO) obj2;
                int intValue4 = ((Number) obj3).intValue();
                if ((intValue4 & 14) == 0) {
                    intValue4 |= to2.g(c7797uL) ? 4 : 2;
                }
                if ((intValue4 & 91) == 18 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC0699Gs0.a((C1854Rv0) obj5, null, d.l(c9113zb1, AbstractC0443Eg0.w1), z4 ? C0651Gg0.n : C0651Gg0.j, to2, 432, 0);
                    AbstractC2020Tk2.b((String) obj7, null, z4 ? C0651Gg0.n : C0651Gg0.i, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, AbstractC0547Fg0.h, to2, 0, 1572864, 65018);
                    AbstractC5833mT2.h((String) obj8, null, false, false, null, null, to2, 0, 62);
                    ((InterfaceC1063Kf0) obj6).i(c7797uL, to2, Integer.valueOf(14 & intValue4));
                }
                return c0589Fq2;
            case 3:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to3, 48);
                    int i2 = to3.P;
                    InterfaceC3431ct1 n = to3.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to3, d);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z5 = to3.a instanceof InterfaceC1693Qh;
                    if (!z5) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo0);
                    } else {
                        to3.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to3, c6060nO, b);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to3, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to3, i2, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to3, c6060nO4, h2);
                    TM0 tm0 = (TM0) obj5;
                    int i3 = tm0.e;
                    C8060vO0 c8060vO0 = (C8060vO0) obj7;
                    int i4 = c8060vO0.a;
                    int i5 = tm0.f;
                    PM0 c = (i5 < 0 || i5 >= i4) ? null : c8060vO0.c(i5);
                    int i6 = tm0.e;
                    String h3 = p13.h(R.string.toolsui_ludo_dice_desc, new Object[]{String.valueOf(i6)}, to3);
                    EA ea = new EA((AS) ((InterfaceC7329sT) obj6), 10);
                    long j4 = tm0.g;
                    boolean z6 = this.P;
                    NM0.b(i3, j4, c, z6, h3, 0.0f, ea, to3, 0);
                    AbstractC8216w03.a(to3, d.p(c9113zb1, 14));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(2), C7363sb1.a0, to3, 6);
                    int i7 = to3.P;
                    InterfaceC3431ct1 n2 = to3.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to3, layoutWeightElement);
                    if (!z5) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo0);
                    } else {
                        to3.o0();
                    }
                    YQ2.c(to3, c6060nO, a);
                    YQ2.c(to3, c6060nO2, n2);
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i7))) {
                        AbstractC4244g8.n(i7, to3, i7, c6060nO3);
                    }
                    YQ2.c(to3, c6060nO4, h4);
                    List list = (List) obj8;
                    int i8 = tm0.d;
                    boolean z7 = tm0.c;
                    int i9 = c8060vO0.e;
                    if (!z7 && c8060vO0.e()) {
                        to3.b0(-304021391);
                        if (i9 == i8) {
                            h = AT0.m(to3, -304020682, R.string.toolsui_ludo_won, to3, false);
                            z3 = false;
                        } else {
                            to3.b0(-304019159);
                            h = p13.h(R.string.toolsui_ludo_lost, new Object[]{AbstractC5967n03.e((ArrayList) list, i9)}, to3);
                            z3 = false;
                            to3.r(false);
                        }
                        to3.r(z3);
                    } else if (!z7) {
                        h = AT0.m(to3, -304016169, R.string.toolsui_ludo_left, to3, false);
                    } else if (z6) {
                        h = AT0.m(to3, -304013797, R.string.toolsui_ludo_roll_now, to3, false);
                    } else if (tm0.h) {
                        to3.b0(-304011056);
                        h = p13.h(R.string.toolsui_ludo_pick_token, new Object[]{String.valueOf(i6)}, to3);
                        to3.r(false);
                    } else {
                        int i10 = c8060vO0.c;
                        if (i10 == i8) {
                            h = AT0.m(to3, -304007591, R.string.toolsui_ludo_moving, to3, false);
                        } else {
                            to3.b0(-304005237);
                            h = p13.h(R.string.toolsui_ludo_her_turn, new Object[]{AbstractC5967n03.e((ArrayList) list, i10)}, to3);
                            to3.r(false);
                        }
                    }
                    AbstractC2020Tk2.b(h, null, (!z7 && c8060vO0.e() && i9 == i8) ? C0651Gg0.n : C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.t, to3, 0, 1572864, 65530);
                    C5807mN0 c5807mN0 = tm0.j;
                    if (c5807mN0 != null && c5807mN0.b.c && c5807mN0.h) {
                        to3.b0(-833911274);
                        AbstractC2020Tk2.b(p13.g(R.string.toolsui_ludo_third_six, to3), null, C0651Gg0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to3, 0, 1572864, 65530);
                        to3.r(false);
                    } else if (c5807mN0 == null || !c5807mN0.b.c) {
                        if (c5807mN0 == null || !(!c5807mN0.e.isEmpty())) {
                            z2 = false;
                            to3.b0(-833477739);
                        } else {
                            to3.b0(-833582488);
                            AbstractC2020Tk2.b(p13.h(R.string.toolsui_ludo_captured, new Object[]{AbstractC5967n03.e((ArrayList) list, c5807mN0.a)}, to3), null, C0651Gg0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to3, 0, 1572864, 65530);
                            z2 = false;
                        }
                        to3.r(z2);
                    } else {
                        to3.b0(-833759095);
                        AbstractC2020Tk2.b(p13.h(R.string.toolsui_ludo_passed, new Object[]{AbstractC5967n03.e((ArrayList) list, c5807mN0.a)}, to3), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to3, 0, 1572864, 65530);
                        to3.r(false);
                    }
                    to3.r(true);
                    to3.r(true);
                }
                return c0589Fq2;
            case 4:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    List list2 = (List) obj5;
                    if (!list2.isEmpty()) {
                        to4.b0(-1372551645);
                        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj7;
                        String f = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? AT0.f(to4, -1568295305, R.string.shell_setup_asking, to4, false) : AT0.f(to4, -1568293094, R.string.shell_setup_allow_all, to4, false);
                        OV0.a(f, new C5982n41(29, (ArrayList) list2, (InterfaceC1367Nd1) obj6), d.d(c9113zb1, 1.0f), M03.q(), !((Boolean) interfaceC1367Nd1.getValue()).booleanValue(), 0L, to4, 384, 32);
                        OV0.c(IB0.h(c9113zb1, X51.b, to4, R.string.shell_common_continue, to4), (InterfaceC0439Ef0) obj8, d.d(c9113zb1, 1.0f), M03.M(), this.P, 0L, to4, 384, 32);
                        if (!z4) {
                            String h5 = IB0.h(c9113zb1, X51.a, to4, R.string.shell_setup_continue_needs_mic, to4);
                            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                            C1589Ph.a.a();
                            AbstractC2020Tk2.b(h5, d.d(c9113zb1, 1.0f), C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I, to4, 48, 0, 65016);
                        }
                        to4.r(false);
                        return c0589Fq2;
                    }
                    to4.b0(-1372869767);
                    OV0.a(p13.g(R.string.shell_common_continue, to4), (InterfaceC0439Ef0) obj8, d.d(c9113zb1, 1.0f), M03.M(), false, 0L, to4, 384, 48);
                    to4.r(false);
                }
                return c0589Fq2;
            default:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to5, 48);
                    int i11 = to5.P;
                    InterfaceC3431ct1 n3 = to5.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to5, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z8 = to5.a instanceof InterfaceC1693Qh;
                    if (!z8) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo02);
                    } else {
                        to5.o0();
                    }
                    C6060nO c6060nO5 = JO.f;
                    YQ2.c(to5, c6060nO5, b2);
                    C6060nO c6060nO6 = JO.e;
                    YQ2.c(to5, c6060nO6, n3);
                    C6060nO c6060nO7 = JO.g;
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i11))) {
                        AbstractC4244g8.n(i11, to5, i11, c6060nO7);
                    }
                    C6060nO c6060nO8 = JO.d;
                    YQ2.c(to5, c6060nO8, h6);
                    InterfaceC0216Cb1 f2 = LZ2.f(d.l(c9113zb1, 36), AbstractC6304oM1.a);
                    if (z4) {
                        C1589Ph.a.a();
                        obj4 = obj5;
                        j = C1589Ph.c().n;
                    } else {
                        obj4 = obj5;
                        C1589Ph.a.a();
                        j = C1589Ph.c().k;
                    }
                    InterfaceC0216Cb1 b3 = a.b(f2, ZK.b(0.14f, j), PO2.a);
                    I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                    int i12 = to5.P;
                    InterfaceC3431ct1 n4 = to5.n();
                    InterfaceC0216Cb1 h7 = CP0.h(to5, b3);
                    if (!z8) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo02);
                    } else {
                        to5.o0();
                    }
                    YQ2.c(to5, c6060nO5, e);
                    YQ2.c(to5, c6060nO6, n4);
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i12))) {
                        AbstractC4244g8.n(i12, to5, i12, c6060nO7);
                    }
                    YQ2.c(to5, c6060nO8, h7);
                    if (z4) {
                        C1589Ph.a.a();
                        j2 = C1589Ph.c().n;
                    } else {
                        C1589Ph.a.a();
                        j2 = C1589Ph.c().k;
                    }
                    AbstractC0699Gs0.a((C1854Rv0) obj7, null, d.l(c9113zb1, 18), j2, to5, 432, 0);
                    to5.r(true);
                    AbstractC8216w03.a(to5, d.p(c9113zb1, X51.c));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to5, 0);
                    int i13 = to5.P;
                    InterfaceC3431ct1 n5 = to5.n();
                    InterfaceC0216Cb1 h8 = CP0.h(to5, layoutWeightElement2);
                    if (!z8) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo02);
                    } else {
                        to5.o0();
                    }
                    YQ2.c(to5, c6060nO5, a2);
                    YQ2.c(to5, c6060nO6, n5);
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i13))) {
                        AbstractC4244g8.n(i13, to5, i13, c6060nO7);
                    }
                    YQ2.c(to5, c6060nO8, h8);
                    C6655pl2 x = C1779Rc1.x();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b((String) obj6, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to5, 0, 0, 65530);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b((String) obj8, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to5, 0, 0, 65530);
                    to5.r(true);
                    AbstractC8216w03.a(to5, d.p(c9113zb1, X51.b));
                    ((InterfaceC0959Jf0) obj4).j(to5, 0);
                    to5.r(true);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7075rS(TM0 tm0, C8060vO0 c8060vO0, boolean z, AS as, ArrayList arrayList) {
        super(3);
        this.O = 3;
        this.Q = tm0;
        this.R = c8060vO0;
        this.P = z;
        this.S = as;
        this.T = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7075rS(ArrayList arrayList, C6614pb1 c6614pb1, boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.O = 4;
        this.Q = arrayList;
        this.T = c6614pb1;
        this.P = z;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7075rS(boolean z, C5802mM c5802mM, C1854Rv0 c1854Rv0, String str, String str2) {
        super(3);
        this.O = 5;
        this.P = z;
        this.Q = c5802mM;
        this.R = c1854Rv0;
        this.S = str;
        this.T = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7075rS(boolean z, C1854Rv0 c1854Rv0, String str, String str2, InterfaceC1063Kf0 interfaceC1063Kf0) {
        super(3);
        this.O = 2;
        this.P = z;
        this.Q = c1854Rv0;
        this.R = str;
        this.T = str2;
        this.S = interfaceC1063Kf0;
    }
}
