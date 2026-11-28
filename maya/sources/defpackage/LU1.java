package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class LU1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LU1(InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, C5802mM c5802mM, C1854Rv0 c1854Rv0, long j, String str, String str2) {
        super(3);
        this.O = 0;
        this.R = interfaceC0439Ef0;
        this.Q = z;
        this.S = c5802mM;
        this.T = c1854Rv0;
        this.P = j;
        this.U = str;
        this.V = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01dc  */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to;
        C9113zb1 c9113zb1;
        int i;
        C6060nO c6060nO;
        C7482t42 c7482t42;
        C3857ea2 c3857ea2;
        int i2;
        String str;
        boolean z;
        C7482t42 c7482t422;
        C3857ea2 c3857ea22;
        boolean z2;
        boolean z3;
        boolean z4;
        String h;
        Integer num;
        String str2;
        boolean z5;
        C3857ea2 c3857ea23;
        String m;
        C3857ea2 c3857ea24;
        C8728y32 c8728y32;
        boolean z6;
        C3857ea2 c3857ea25;
        boolean z7;
        boolean z8;
        switch (this.O) {
            case 0:
                C7797uL c7797uL = (C7797uL) obj;
                TO to2 = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to2.g(c7797uL) ? 4 : 2;
                }
                int i3 = intValue;
                if ((i3 & 91) == 18 && to2.F()) {
                    to2.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.R;
                    InterfaceC0216Cb1 e = interfaceC0439Ef0 != null ? a.e(c9113zb12, false, null, null, interfaceC0439Ef0, 7) : c9113zb12;
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to2, 48);
                    int i4 = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, e);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z9 = to2.a instanceof InterfaceC1693Qh;
                    if (!z9) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    C6060nO c6060nO2 = JO.f;
                    YQ2.c(to2, c6060nO2, b);
                    C6060nO c6060nO3 = JO.e;
                    YQ2.c(to2, c6060nO3, n);
                    C6060nO c6060nO4 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to2, i4, c6060nO4);
                    }
                    C6060nO c6060nO5 = JO.d;
                    YQ2.c(to2, c6060nO5, h2);
                    AbstractC5106jZ2.c((C1854Rv0) this.T, this.P, 34, to2, 384, 0);
                    AbstractC8216w03.a(to2, d.p(c9113zb12, X51.c));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i5 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to2, layoutWeightElement);
                    if (!z9) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO2, a);
                    YQ2.c(to2, c6060nO3, n2);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to2, i5, c6060nO4);
                    }
                    YQ2.c(to2, c6060nO5, h3);
                    C6655pl2 z10 = C1779Rc1.z();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b((String) this.U, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z10, to2, 0, 0, 65530);
                    to2.b0(-1207241618);
                    String str3 = (String) this.V;
                    if (str3 != null) {
                        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(str3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
                        to = to2;
                    } else {
                        to = to2;
                    }
                    to.r(false);
                    to.r(true);
                    to.b0(-966379044);
                    boolean z11 = this.Q;
                    if (interfaceC0439Ef0 != null) {
                        C1854Rv0 I2 = z11 ? M03.I() : M03.J();
                        c1589Ph.a();
                        c9113zb1 = c9113zb12;
                        AbstractC0699Gs0.a(I2, null, d.l(c9113zb1, 22), C1589Ph.c().q, to, 432, 0);
                    } else {
                        c9113zb1 = c9113zb12;
                    }
                    to.r(false);
                    to.r(true);
                    if (z11) {
                        AbstractC8216w03.a(to, d.f(c9113zb1, X51.d));
                        ((InterfaceC1063Kf0) this.S).i(c7797uL, to, Integer.valueOf(i3 & 14));
                    }
                }
                return C0589Fq2.a;
            case 1:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    InterfaceC0216Cb1 d = d.d(c9113zb13, 1.0f);
                    C2553Yo c2553Yo2 = C7363sb1.Y;
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo2, to3, 48);
                    int i6 = to3.P;
                    InterfaceC3431ct1 n3 = to3.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to3, d);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z12 = to3.a instanceof InterfaceC1693Qh;
                    if (!z12) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo02);
                    } else {
                        to3.o0();
                    }
                    C6060nO c6060nO6 = JO.f;
                    YQ2.c(to3, c6060nO6, b2);
                    C6060nO c6060nO7 = JO.e;
                    YQ2.c(to3, c6060nO7, n3);
                    C6060nO c6060nO8 = JO.g;
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to3, i6, c6060nO8);
                    }
                    C6060nO c6060nO9 = JO.d;
                    YQ2.c(to3, c6060nO9, h4);
                    C3857ea2 c3857ea26 = (C3857ea2) this.R;
                    Integer valueOf = c3857ea26 != null ? Integer.valueOf(c3857ea26.b) : null;
                    boolean z13 = this.Q;
                    C7482t42 c7482t423 = (C7482t42) this.S;
                    if (z13) {
                        Integer num2 = c7482t423.d;
                        if (num2 != null) {
                            i = num2.intValue();
                            if (c3857ea26 != null || (r13 = Integer.valueOf(c3857ea26.b).toString()) == null) {
                                String str4 = "-";
                            }
                            AbstractC7478t32.b(valueOf, this.P, i, z13, p13.h(R.string.toolsui_snakes_dice_desc, new Object[]{str4}, to3), 0.0f, FL1.i0, to3, 1572864);
                            AbstractC8216w03.a(to3, d.p(c9113zb13, 14));
                            if (1.0f > 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(2), C7363sb1.a0, to3, 6);
                            int i7 = to3.P;
                            InterfaceC3431ct1 n4 = to3.n();
                            InterfaceC0216Cb1 h5 = CP0.h(to3, layoutWeightElement2);
                            if (!z12) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to3.f0();
                            if (to3.O) {
                                to3.m(c0995Jo02);
                            } else {
                                to3.o0();
                            }
                            YQ2.c(to3, c6060nO6, a2);
                            YQ2.c(to3, c6060nO7, n4);
                            if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i7))) {
                                c6060nO = c6060nO8;
                                AbstractC4244g8.n(i7, to3, i7, c6060nO);
                            } else {
                                c6060nO = c6060nO8;
                            }
                            YQ2.c(to3, c6060nO9, h5);
                            boolean b3 = c7482t423.b();
                            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.U;
                            J92 j92 = (J92) this.V;
                            if (!b3 || AbstractC2710a03.c(interfaceC1367Nd1) || c7482t423.a()) {
                                c7482t42 = c7482t423;
                                c3857ea2 = c3857ea26;
                                to3.b0(2126174695);
                                to3.r(false);
                                i2 = 6;
                                str = null;
                            } else if (((T32) j92.getValue()).a) {
                                c7482t42 = c7482t423;
                                str = AT0.m(to3, 1731155562, R.string.toolsui_snakes_room_rolling, to3, false);
                                i2 = 6;
                                c3857ea2 = c3857ea26;
                            } else {
                                c7482t42 = c7482t423;
                                boolean z14 = c7482t42.i;
                                c3857ea2 = c3857ea26;
                                if (z14 && c3857ea2 != null && c3857ea2.h && (num = c7482t42.d) != null) {
                                    if (c3857ea2.a == num.intValue()) {
                                        h = AT0.m(to3, 1731159811, R.string.toolsui_snakes_again, to3, false);
                                        str = h;
                                        i2 = 6;
                                    }
                                }
                                if (z14) {
                                    h = AT0.m(to3, 1731162311, R.string.toolsui_snakes_turn_mine, to3, false);
                                } else {
                                    to3.b0(1731164838);
                                    h = p13.h(R.string.toolsui_snakes_room_turn_friend, new Object[]{c7482t42.c(c7482t42.f.c)}, to3);
                                    to3.r(false);
                                }
                                str = h;
                                i2 = 6;
                            }
                            C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.g(i2), c2553Yo2, to3, 54);
                            int i8 = to3.P;
                            InterfaceC3431ct1 n5 = to3.n();
                            InterfaceC0216Cb1 h6 = CP0.h(to3, c9113zb13);
                            if (!z12) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to3.f0();
                            if (to3.O) {
                                to3.m(c0995Jo02);
                            } else {
                                to3.o0();
                            }
                            YQ2.c(to3, c6060nO6, b4);
                            YQ2.c(to3, c6060nO7, n5);
                            if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i8))) {
                                AbstractC4244g8.n(i8, to3, i8, c6060nO);
                            }
                            YQ2.c(to3, c6060nO9, h6);
                            to3.b0(410769813);
                            if (((T32) j92.getValue()).a) {
                                z = false;
                                AbstractC5833mT2.o(null, to3, 0);
                            } else {
                                z = false;
                            }
                            to3.r(z);
                            to3.b0(410771793);
                            if (str == null) {
                                z2 = z;
                                c3857ea22 = c3857ea2;
                                c7482t422 = c7482t42;
                            } else {
                                c7482t422 = c7482t42;
                                c3857ea22 = c3857ea2;
                                AbstractC2020Tk2.b(str, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.t, to3, 0, 1572864, 65530);
                                z2 = false;
                            }
                            to3.r(z2);
                            to3.r(true);
                            to3.b0(1731177752);
                            C3857ea2 c3857ea27 = c3857ea22;
                            if (c3857ea27 == null || AbstractC2710a03.c(interfaceC1367Nd1)) {
                                z3 = z2;
                                z4 = true;
                            } else {
                                AbstractC2020Tk2.b(AbstractC4716i03.f(c3857ea27, (ArrayList) ((List) this.T), to3), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to3, 0, 1572864, 65530);
                                if (TX2.b(SK.T(c7482t422.h), Boolean.TRUE)) {
                                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_snakes_by_maya, to3), null, C0651Gg0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.M, to3, 0, 1572864, 65530);
                                }
                                z3 = false;
                                z4 = true;
                            }
                            AbstractC8232w42.k(to3, z3, z4, z4);
                        }
                        i = 0;
                        if (c3857ea26 != null) {
                        }
                        String str42 = "-";
                        AbstractC7478t32.b(valueOf, this.P, i, z13, p13.h(R.string.toolsui_snakes_dice_desc, new Object[]{str42}, to3), 0.0f, FL1.i0, to3, 1572864);
                        AbstractC8216w03.a(to3, d.p(c9113zb13, 14));
                        if (1.0f > 0.0d) {
                        }
                    } else {
                        if (c3857ea26 != null) {
                            i = c3857ea26.a;
                            if (c3857ea26 != null) {
                            }
                            String str422 = "-";
                            AbstractC7478t32.b(valueOf, this.P, i, z13, p13.h(R.string.toolsui_snakes_dice_desc, new Object[]{str422}, to3), 0.0f, FL1.i0, to3, 1572864);
                            AbstractC8216w03.a(to3, d.p(c9113zb13, 14));
                            if (1.0f > 0.0d) {
                            }
                        }
                        i = 0;
                        if (c3857ea26 != null) {
                        }
                        String str4222 = "-";
                        AbstractC7478t32.b(valueOf, this.P, i, z13, p13.h(R.string.toolsui_snakes_dice_desc, new Object[]{str4222}, to3), 0.0f, FL1.i0, to3, 1572864);
                        AbstractC8216w03.a(to3, d.p(c9113zb13, 14));
                        if (1.0f > 0.0d) {
                        }
                    }
                }
                return C0589Fq2.a;
            default:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    C9113zb1 c9113zb14 = C9113zb1.b;
                    InterfaceC0216Cb1 d2 = d.d(c9113zb14, 1.0f);
                    C8803yM1 b5 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to4, 48);
                    int i9 = to4.P;
                    InterfaceC3431ct1 n6 = to4.n();
                    InterfaceC0216Cb1 h7 = CP0.h(to4, d2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    boolean z15 = to4.a instanceof InterfaceC1693Qh;
                    if (!z15) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to4.f0();
                    if (to4.O) {
                        to4.m(c0995Jo03);
                    } else {
                        to4.o0();
                    }
                    C6060nO c6060nO10 = JO.f;
                    YQ2.c(to4, c6060nO10, b5);
                    C6060nO c6060nO11 = JO.e;
                    YQ2.c(to4, c6060nO11, n6);
                    C6060nO c6060nO12 = JO.g;
                    if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i9))) {
                        AbstractC4244g8.n(i9, to4, i9, c6060nO12);
                    }
                    C6060nO c6060nO13 = JO.d;
                    YQ2.c(to4, c6060nO13, h7);
                    C3857ea2 c3857ea28 = (C3857ea2) this.R;
                    int i10 = c3857ea28 != null ? c3857ea28.a : 0;
                    Integer valueOf2 = c3857ea28 != null ? Integer.valueOf(c3857ea28.b) : null;
                    boolean z16 = this.Q;
                    int i11 = z16 ? 0 : i10;
                    if (c3857ea28 == null || (str2 = Integer.valueOf(c3857ea28.b).toString()) == null) {
                        str2 = "-";
                    }
                    AbstractC7478t32.b(valueOf2, this.P, i11, z16, p13.h(R.string.toolsui_snakes_dice_desc, new Object[]{str2}, to4), 0.0f, FL1.j0, to4, 1572864);
                    AbstractC8216w03.a(to4, d.p(c9113zb14, 14));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement3 = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.g(2), C7363sb1.a0, to4, 6);
                    int i12 = to4.P;
                    InterfaceC3431ct1 n7 = to4.n();
                    InterfaceC0216Cb1 h8 = CP0.h(to4, layoutWeightElement3);
                    if (!z15) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to4.f0();
                    if (to4.O) {
                        to4.m(c0995Jo03);
                    } else {
                        to4.o0();
                    }
                    YQ2.c(to4, c6060nO10, a3);
                    YQ2.c(to4, c6060nO11, n7);
                    if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i12))) {
                        AbstractC4244g8.n(i12, to4, i12, c6060nO12);
                    }
                    YQ2.c(to4, c6060nO13, h8);
                    boolean b6 = ((A42) this.S).b();
                    C8728y32 c8728y322 = (C8728y32) this.T;
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.V;
                    if (b6) {
                        to4.b0(271007282);
                        z5 = false;
                        to4.r(false);
                    } else {
                        z5 = false;
                        if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                            to4.b0(271044978);
                            to4.r(false);
                        } else {
                            c3857ea23 = c3857ea28;
                            m = (c8728y322.a() && c3857ea23 != null && c3857ea23.h && c3857ea23.a == 0) ? AT0.m(to4, 701483096, R.string.toolsui_snakes_again, to4, false) : c8728y322.a() ? AT0.m(to4, 701485596, R.string.toolsui_snakes_turn_mine, to4, false) : AT0.m(to4, 701488091, R.string.toolsui_snakes_turn_her, to4, false);
                            to4.b0(701491015);
                            if (m != null) {
                                z6 = z5;
                                c8728y32 = c8728y322;
                                c3857ea24 = c3857ea23;
                            } else {
                                c3857ea24 = c3857ea23;
                                c8728y32 = c8728y322;
                                AbstractC2020Tk2.b(m, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.t, to4, 0, 1572864, 65530);
                                z6 = false;
                            }
                            to4.r(z6);
                            to4.b0(701493715);
                            c3857ea25 = c3857ea24;
                            if (c3857ea25 != null || ((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                                z7 = z6;
                            } else {
                                AbstractC2020Tk2.b(AbstractC4716i03.f(c3857ea25, (ArrayList) ((List) this.U), to4), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to4, 0, 1572864, 65530);
                                C8728y32 c8728y323 = c8728y32;
                                if (c8728y323.e.contains(Integer.valueOf(c8728y323.d.size() - 1))) {
                                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_snakes_by_maya, to4), null, C0651Gg0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.M, to4, 0, 1572864, 65530);
                                    z7 = false;
                                } else {
                                    z8 = true;
                                    z7 = false;
                                    AbstractC8232w42.k(to4, z7, z8, z8);
                                }
                            }
                            z8 = true;
                            AbstractC8232w42.k(to4, z7, z8, z8);
                        }
                    }
                    m = null;
                    c3857ea23 = c3857ea28;
                    to4.b0(701491015);
                    if (m != null) {
                    }
                    to4.r(z6);
                    to4.b0(701493715);
                    c3857ea25 = c3857ea24;
                    if (c3857ea25 != null) {
                    }
                    z7 = z6;
                    z8 = true;
                    AbstractC8232w42.k(to4, z7, z8, z8);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LU1(C3857ea2 c3857ea2, long j, boolean z, Object obj, Object obj2, Object obj3, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(3);
        this.O = i;
        this.R = c3857ea2;
        this.P = j;
        this.Q = z;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.V = interfaceC1367Nd1;
    }
}
