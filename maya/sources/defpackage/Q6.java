package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public final class Q6 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q6(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, C5802mM c5802mM) {
        super(2);
        this.O = 11;
        this.P = AM1.a;
        this.Q = interfaceC0959Jf0;
        this.R = interfaceC0959Jf02;
        this.S = c5802mM;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i;
        float f;
        C9113zb1 c9113zb1 = C9113zb1.b;
        Object obj3 = OO.a;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj4 = this.S;
        Object obj5 = this.R;
        Object obj6 = this.Q;
        Object obj7 = this.P;
        switch (this.O) {
            case 0:
                int i2 = 3;
                float floatValue = ((Number) obj).floatValue();
                long longValue = ((Number) obj2).longValue();
                InterfaceC0543Ff0 interfaceC0543Ff0 = ((C8741y7) obj7).r;
                String format = String.format(Locale.ROOT, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(floatValue)}, 1));
                X2 x2 = (X2) obj6;
                if (floatValue < x2.a) {
                    i2 = 2;
                } else if (floatValue >= x2.b) {
                    i2 = 1;
                }
                int length = ((String) obj5).length();
                StringBuilder g = AbstractC8232w42.g("ATTEND model p=", format, " would=");
                g.append(AbstractC8195vw.b(i2));
                g.append(" took_ms=");
                g.append(longValue);
                g.append(" chars=");
                g.append(length);
                interfaceC0543Ff0.l(g.toString());
                ((NL) ((ML) obj4)).h0(Float.valueOf(floatValue));
                return c0589Fq2;
            case 1:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    RX2.c(new C6246o8((InterfaceC1367Nd1) obj7, (C6648pk) obj6, (Context) obj5, (InterfaceC1367Nd1) obj4), null, false, null, null, null, null, null, null, AbstractC8801yM.e, to, 805306368, 510);
                }
                return c0589Fq2;
            case 2:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i3 = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, c9113zb1);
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
                    YQ2.c(to2, JO.f, a);
                    YQ2.c(to2, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to2, i3, c6060nO);
                    }
                    YQ2.c(to2, JO.d, h);
                    to2.b0(1081796068);
                    J92 j92 = (J92) obj7;
                    C6758qB c6758qB = ((C0830Hz) j92.getValue()).b;
                    if (c6758qB != null && !c6758qB.b()) {
                        AbstractC5833mT2.h(p13.g(R.string.toolsui_carrom_new_confirm, to2), null, false, false, null, null, to2, 0, 62);
                        AbstractC8216w03.a(to2, d.f(c9113zb1, 10));
                    }
                    to2.r(false);
                    AbstractC3102bZ2.b(((C0830Hz) j92.getValue()).d, (String) obj5, new K8(7, (AS) ((InterfaceC7329sT) obj6), (InterfaceC1367Nd1) obj4), to2, 0);
                    to2.r(true);
                }
                return c0589Fq2;
            case 3:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    RX2.c(new XC((AS) ((InterfaceC7329sT) obj7), (InterfaceC1367Nd1) obj6, (InterfaceC1367Nd1) obj5, (Context) obj4), null, false, null, null, null, null, null, null, IM.b, to3, 805306368, 510);
                }
                return c0589Fq2;
            case 4:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    C6246o8 c6246o8 = new C6246o8(8, (JK) obj7, (FI) obj6, (InterfaceC1367Nd1) obj5, (C2663Zp1) obj4, false);
                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                    C1589Ph.a.a();
                    AbstractC6028nG.c(c6246o8, null, false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to4, 14), null, null, null, null, MM.j, to4, 805306368, 494);
                }
                return c0589Fq2;
            case 5:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    C6246o8 c6246o82 = new C6246o8(12, (C2848aZ) obj7, (File) obj6, (InterfaceC1367Nd1) obj5, (C2663Zp1) obj4, false);
                    C9169zp1 c9169zp12 = AbstractC1429Nt.a;
                    C1589Ph.a.a();
                    AbstractC6028nG.c(c6246o82, null, false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to5, 14), null, null, null, null, UM.g, to5, 805306368, 494);
                }
                return c0589Fq2;
            case 6:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    RX2.c(new V60((AS) ((InterfaceC7329sT) obj7), (InterfaceC1367Nd1) obj6, (Context) obj5, (C2663Zp1) obj4), null, false, null, null, null, null, null, null, WM.d, to6, 805306368, 510);
                }
                return c0589Fq2;
            case 7:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj6;
                    boolean z = (AbstractC2396Xa2.p((String) interfaceC1367Nd1.getValue()) ^ true) && ((Boolean) ((InterfaceC1367Nd1) obj5).getValue()).booleanValue();
                    to7.b0(-644650977);
                    InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) obj7;
                    boolean g2 = to7.g(interfaceC0959Jf0);
                    Object Q = to7.Q();
                    if (g2 || Q == obj3) {
                        Q = new C6508pB(interfaceC0959Jf0, interfaceC1367Nd1, (InterfaceC1367Nd1) obj4, 1);
                        to7.l0(Q);
                    }
                    to7.r(false);
                    RX2.c((InterfaceC0439Ef0) Q, null, z, null, null, null, null, null, null, AbstractC3552dN.s, to7, 805306368, 506);
                }
                return c0589Fq2;
            case 8:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    RX2.c(new C6246o8((C8683xt) obj7, (List) obj6, (C8036vI0) ((InterfaceC0543Ff0) obj5), (List) obj4, 23), null, false, null, null, null, null, null, null, AbstractC6806qN.k, to8, 805306368, 510);
                }
                return c0589Fq2;
            case 9:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    RX2.c(new C6246o8((C5480l4) ((InterfaceC0543Ff0) obj7), (List) obj6, (C7486t52) obj5, (C7486t52) obj4, 24), null, false, null, null, null, null, null, null, AbstractC7555tN.s, to9, 805306368, 510);
                }
                return c0589Fq2;
            case 10:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    RX2.c(new C6246o8((CM1) obj7, (R31) obj6, (C6986r52) obj5, (InterfaceC1367Nd1) obj4, 27), null, false, null, null, null, null, null, null, AbstractC8055vN.e, to10, 805306368, 510);
                }
                return c0589Fq2;
            case 11:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to11.F()) {
                    to11.V();
                } else {
                    InterfaceC0216Cb1 a2 = ((InterfaceC9053zM1) obj7).a(true);
                    if (((InterfaceC0959Jf0) obj6) != null) {
                        f = W81.c;
                        i = 0;
                    } else {
                        i = 0;
                        f = 0;
                    }
                    InterfaceC0216Cb1 q = a.q(a2, f, 0.0f, ((InterfaceC0959Jf0) obj5) != null ? W81.c : i, 0.0f, 10);
                    I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                    int i4 = to11.P;
                    InterfaceC3431ct1 n2 = to11.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to11, q);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to11.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to11.f0();
                    if (to11.O) {
                        to11.m(c0995Jo02);
                    } else {
                        to11.o0();
                    }
                    YQ2.c(to11, JO.f, e);
                    YQ2.c(to11, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to11.O || !TX2.b(to11.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to11, i4, c6060nO2);
                    }
                    YQ2.c(to11, JO.d, h2);
                    ((InterfaceC0959Jf0) obj4).j(to11, 0);
                    to11.r(true);
                }
                return c0589Fq2;
            case 12:
                TO to12 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to12.F()) {
                    to12.V();
                } else {
                    C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to12, 0);
                    int i5 = to12.P;
                    InterfaceC3431ct1 n3 = to12.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to12, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    if (!(to12.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to12.f0();
                    if (to12.O) {
                        to12.m(c0995Jo03);
                    } else {
                        to12.o0();
                    }
                    YQ2.c(to12, JO.f, a3);
                    YQ2.c(to12, JO.e, n3);
                    C6060nO c6060nO3 = JO.g;
                    if (to12.O || !TX2.b(to12.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to12, i5, c6060nO3);
                    }
                    YQ2.c(to12, JO.d, h3);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj6;
                    String str = (String) interfaceC1367Nd12.getValue();
                    C2895ak2 o = AbstractC5106jZ2.o(to12);
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    to12.b0(486383467);
                    Object Q2 = to12.Q();
                    if (Q2 == obj3) {
                        Q2 = new TR0(interfaceC1367Nd12, 6);
                        to12.l0(Q2);
                    }
                    to12.r(false);
                    AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q2, d, false, false, null, null, AbstractC8305wN.d, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to12, 12583344, 12582912, 0, 1965944);
                    AbstractC8216w03.a(to12, d.f(c9113zb1, 8));
                    List list = (List) obj7;
                    if (list.isEmpty()) {
                        to12.b0(-2101610108);
                        String g3 = p13.g(R.string.settings_safety_messages_no_match, to12);
                        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to12, 0, 0, 65530);
                        to12.r(false);
                    } else {
                        to12.b0(-2101336006);
                        TY2.a(d.h(c9113zb1, 0.0f, 360, 1), null, null, false, null, null, null, false, new C8036vI0(list, (Set) obj5, (L7) ((InterfaceC0959Jf0) obj4), 7), to12, 6, 254);
                        to12.r(false);
                    }
                    to12.r(true);
                }
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                TO to13 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to13.F()) {
                    to13.V();
                } else {
                    InterfaceC0216Cb1 e2 = FY2.e(d.h(c9113zb1, 0.0f, 420, 1), FY2.d(0, to13, 0, 1));
                    C7547tL a4 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to13, 0);
                    int i6 = to13.P;
                    InterfaceC3431ct1 n4 = to13.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to13, e2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo04 = JO.b;
                    if (!(to13.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to13.f0();
                    if (to13.O) {
                        to13.m(c0995Jo04);
                    } else {
                        to13.o0();
                    }
                    YQ2.c(to13, JO.f, a4);
                    YQ2.c(to13, JO.e, n4);
                    C6060nO c6060nO4 = JO.g;
                    if (to13.O || !TX2.b(to13.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to13, i6, c6060nO4);
                    }
                    YQ2.c(to13, JO.d, h4);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj6;
                    String str2 = (String) interfaceC1367Nd13.getValue();
                    C2895ak2 o2 = AbstractC5106jZ2.o(to13);
                    InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
                    float f2 = X51.b;
                    InterfaceC0216Cb1 q2 = a.q(d2, 0.0f, 0.0f, 0.0f, f2, 7);
                    to13.b0(-519046335);
                    Object Q3 = to13.Q();
                    if (Q3 == obj3) {
                        Q3 = new TR0(interfaceC1367Nd13, 8);
                        to13.l0(Q3);
                    }
                    to13.r(false);
                    AbstractC6028nG.i(str2, (InterfaceC0543Ff0) Q3, q2, false, false, null, DN.g, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o2, to13, 1573296, 12582912, 0, 1966008);
                    InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj5;
                    String str3 = (String) interfaceC1367Nd14.getValue();
                    C2895ak2 o3 = AbstractC5106jZ2.o(to13);
                    InterfaceC0216Cb1 q3 = a.q(d.d(c9113zb1, 1.0f), 0.0f, 0.0f, 0.0f, f2, 7);
                    to13.b0(-519035166);
                    Object Q4 = to13.Q();
                    if (Q4 == obj3) {
                        Q4 = new TR0(interfaceC1367Nd14, 9);
                        to13.l0(Q4);
                    }
                    to13.r(false);
                    AbstractC6028nG.i(str3, (InterfaceC0543Ff0) Q4, q3, false, false, null, DN.h, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o3, to13, 1573296, 12582912, 0, 1966008);
                    to13.b0(-519025557);
                    int i7 = 0;
                    for (Object obj8 : (InterfaceC2729a50) obj7) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            TK.s();
                            throw null;
                        }
                        List list2 = (List) obj4;
                        AbstractC6028nG.i((String) ((InterfaceC1367Nd1) list2.get(i7)).getValue(), new CG0(list2, i7, 2), a.q(d.d(c9113zb1, 1.0f), 0.0f, 0.0f, 0.0f, X51.b, 7), false, false, null, AbstractC1416Np2.o(34782100, to13, new K((XC0) obj8, 25)), null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to13), to13, 1573248, 12582912, 0, 1966008);
                        i7 = i8;
                    }
                    to13.r(false);
                    to13.r(true);
                }
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                OA1 oa1 = (OA1) obj;
                long j = ((C7891ui1) obj2).a;
                oa1.a();
                AbstractC7102rY2.h((C0692Gq1) obj7, (C6986r52) obj6, (InterfaceC1367Nd1) obj5, (InterfaceC1367Nd1) obj4, oa1.c);
                return c0589Fq2;
            case 15:
                TO to14 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to14.F()) {
                    to14.V();
                } else {
                    AbstractC8466x03.a(ES1.a.a((DS1) obj7), AbstractC1416Np2.o(935424596, to14, new L7((InterfaceC0216Cb1) obj6, (C8827yS1) obj5, (C5802mM) ((InterfaceC0959Jf0) obj4), 18)), to14, 56);
                }
                return c0589Fq2;
            case 16:
                TO to15 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to15.F()) {
                    to15.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj7;
                    boolean booleanValue = ((Boolean) interfaceC1367Nd15.getValue()).booleanValue();
                    to15.b0(1816335831);
                    Object Q5 = to15.Q();
                    if (Q5 == obj3) {
                        Q5 = new C5733m42(interfaceC1367Nd15, 10);
                        to15.l0(Q5);
                    }
                    to15.r(false);
                    B60.a(booleanValue, (InterfaceC0543Ff0) Q5, null, AbstractC1416Np2.o(1466449420, to15, new C8097vX1((InterfaceC1367Nd1) obj6, interfaceC1367Nd15, (AS) ((InterfaceC7329sT) obj5), (IW1) obj4)), to15, 3120);
                }
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                TO to16 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to16.F()) {
                    to16.V();
                } else {
                    C7547tL a5 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to16, 0);
                    int i9 = to16.P;
                    InterfaceC3431ct1 n5 = to16.n();
                    InterfaceC0216Cb1 h5 = CP0.h(to16, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo05 = JO.b;
                    if (!(to16.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to16.f0();
                    if (to16.O) {
                        to16.m(c0995Jo05);
                    } else {
                        to16.o0();
                    }
                    YQ2.c(to16, JO.f, a5);
                    YQ2.c(to16, JO.e, n5);
                    C6060nO c6060nO5 = JO.g;
                    if (to16.O || !TX2.b(to16.Q(), Integer.valueOf(i9))) {
                        AbstractC4244g8.n(i9, to16, i9, c6060nO5);
                    }
                    YQ2.c(to16, JO.d, h5);
                    if (((List) obj7).isEmpty()) {
                        to16.b0(-222719414);
                        String g4 = p13.g(R.string.settings_voice_picker_empty, to16);
                        C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to16, 0, 0, 65530);
                        to16.r(false);
                    } else {
                        to16.b0(-222437593);
                        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj6;
                        String str4 = (String) interfaceC1367Nd16.getValue();
                        C2895ak2 o4 = AbstractC5106jZ2.o(to16);
                        InterfaceC0216Cb1 d3 = d.d(c9113zb1, 1.0f);
                        to16.b0(1378300587);
                        Object Q6 = to16.Q();
                        if (Q6 == obj3) {
                            Q6 = new C5733m42(interfaceC1367Nd16, 15);
                            to16.l0(Q6);
                        }
                        to16.r(false);
                        AbstractC6028nG.i(str4, (InterfaceC0543Ff0) Q6, d3, false, false, null, null, AbstractC6310oO.e, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o4, to16, 12583344, 12582912, 0, 1965944);
                        AbstractC8216w03.a(to16, d.f(c9113zb1, 8));
                        TY2.a(d.h(c9113zb1, 0.0f, 320, 1), null, null, false, null, null, null, false, new C3148bl0((List) obj5, (InterfaceC0543Ff0) obj4, 4), to16, 6, 254);
                        to16.r(false);
                    }
                    to16.r(true);
                }
                return c0589Fq2;
            default:
                int intValue = ((Number) obj).intValue();
                long longValue2 = ((Number) obj2).longValue();
                if (intValue == 21589) {
                    if (longValue2 < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    byte readByte = ((InterfaceC5434kt) obj7).readByte();
                    boolean z2 = (readByte & 1) == 1;
                    boolean z3 = (readByte & 2) == 2;
                    boolean z4 = (readByte & 4) == 4;
                    long j2 = z2 ? 5L : 1L;
                    if (z3) {
                        j2 += 4;
                    }
                    if (z4) {
                        j2 += 4;
                    }
                    if (longValue2 < j2) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z2) {
                        ((UG1) obj6).N = Long.valueOf(r11.H() * 1000);
                    }
                    if (z3) {
                        ((UG1) obj5).N = Long.valueOf(r11.H() * 1000);
                    }
                    if (z4) {
                        ((UG1) obj4).N = Long.valueOf(r11.H() * 1000);
                    }
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q6(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(2);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q6(String str, InterfaceC1367Nd1 interfaceC1367Nd1, AS as, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(2);
        this.O = 2;
        this.R = str;
        this.P = interfaceC1367Nd1;
        this.Q = as;
        this.S = interfaceC1367Nd12;
    }
}
