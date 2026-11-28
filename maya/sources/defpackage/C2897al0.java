package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* renamed from: al0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2897al0 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2897al0(List list, InterfaceC0543Ff0 interfaceC0543Ff0, int i) {
        super(4);
        this.O = i;
        this.P = list;
        this.Q = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        String str;
        int i3;
        boolean z;
        TO to;
        long j;
        int i4;
        int i5;
        long j2;
        long j3;
        int i6;
        TO to2;
        Integer num;
        int i7;
        switch (this.O) {
            case 0:
                TE0 te0 = (TE0) obj;
                int intValue = ((Number) obj2).intValue();
                TO to3 = (TO) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i = (to3.g(te0) ? 4 : 2) | intValue2;
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= to3.e(intValue) ? 32 : 16;
                }
                if ((i & 147) == 146 && to3.F()) {
                    to3.V();
                } else {
                    String str2 = (String) this.P.get(intValue);
                    to3.b0(-337151106);
                    to3.b0(-842158882);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = this.Q;
                    boolean g = to3.g(interfaceC0543Ff0) | to3.g(str2);
                    Object Q = to3.Q();
                    if (g || Q == OO.a) {
                        Q = new C2642Zk0(0, str2, interfaceC0543Ff0);
                        to3.l0(Q);
                    }
                    to3.r(false);
                    float f = 12;
                    float f2 = 4;
                    AbstractC8582xT2.f(str2, (InterfaceC0439Ef0) Q, AbstractC2018Tk0.k, d.h(C9113zb1.b, AbstractC0443Eg0.S0, 0.0f, 2), false, false, new C9169zp1(f, f2, f, f2), to3, 1576320, 48);
                    to3.r(false);
                }
                return C0589Fq2.a;
            case 1:
                TE0 te02 = (TE0) obj;
                int intValue3 = ((Number) obj2).intValue();
                TO to4 = (TO) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i2 = (to4.g(te02) ? 4 : 2) | intValue4;
                } else {
                    i2 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i2 |= to4.e(intValue3) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && to4.F()) {
                    to4.V();
                } else {
                    C3899el0 c3899el0 = (C3899el0) this.P.get(intValue3);
                    to4.b0(-1338765689);
                    NB1 nb1 = c3899el0.c;
                    boolean z2 = nb1 == NB1.P || nb1 == NB1.Q;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    float f3 = AbstractC0443Eg0.S;
                    InterfaceC0216Cb1 p = d.p(c9113zb1, f3);
                    JL1 jl1 = new JL1(0);
                    to4.b0(-2121390583);
                    InterfaceC0543Ff0 interfaceC0543Ff02 = this.Q;
                    boolean g2 = to4.g(interfaceC0543Ff02) | to4.g(c3899el0);
                    Object Q2 = to4.Q();
                    if (g2 || Q2 == OO.a) {
                        Q2 = new B80(6, interfaceC0543Ff02, c3899el0);
                        to4.l0(Q2);
                    }
                    to4.r(false);
                    InterfaceC0216Cb1 e = a.e(p, false, null, jl1, (InterfaceC0439Ef0) Q2, 3);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(6), C7363sb1.b0, to4, 54);
                    int i8 = to4.P;
                    InterfaceC3431ct1 n = to4.n();
                    InterfaceC0216Cb1 h = CP0.h(to4, e);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to4.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to4.f0();
                    if (to4.O) {
                        to4.m(c0995Jo0);
                    } else {
                        to4.o0();
                    }
                    YQ2.c(to4, JO.f, a);
                    YQ2.c(to4, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i8))) {
                        AbstractC4244g8.n(i8, to4, i8, c6060nO);
                    }
                    YQ2.c(to4, JO.d, h);
                    int i9 = 0;
                    while (true) {
                        String str3 = c3899el0.b;
                        if (i9 < str3.length()) {
                            int codePointAt = str3.codePointAt(i9);
                            if (Character.isLetterOrDigit(codePointAt)) {
                                str = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                            } else {
                                i9 += Character.charCount(codePointAt);
                            }
                        } else {
                            str = "?";
                        }
                    }
                    List list = C0651Gg0.H;
                    int size = list.size();
                    AbstractC4331gT2.b(str, ((ZK) list.get(size <= 0 ? 0 : Math.floorMod(c3899el0.a.hashCode(), size))).a, AbstractC4331gT2.d(c3899el0.c), EnumC1290Mk0.S, null, c3899el0.c, to4, 3072, 16);
                    AbstractC2020Tk2.b(c3899el0.b, d.q(c9113zb1, f3), C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0547Fg0.M, to4, 48, 1575984, 55288);
                    AbstractC2020Tk2.b(c3899el0.d, null, z2 ? C0651Gg0.q : C0651Gg0.k, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0547Fg0.U, to4, 0, 1575984, 55290);
                    to4.r(true);
                    to4.r(false);
                }
                return C0589Fq2.a;
            case 2:
                TE0 te03 = (TE0) obj;
                int intValue5 = ((Number) obj2).intValue();
                TO to5 = (TO) obj3;
                int intValue6 = ((Number) obj4).intValue();
                if ((intValue6 & 6) == 0) {
                    i3 = (to5.g(te03) ? 4 : 2) | intValue6;
                } else {
                    i3 = intValue6;
                }
                if ((intValue6 & 48) == 0) {
                    i3 |= to5.e(intValue5) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC4232g5 abstractC4232g5 = (AbstractC4232g5) this.P.get(intValue5);
                    to5.b0(1800666883);
                    boolean z3 = abstractC4232g5 instanceof C3981f5;
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    if (z3) {
                        to5.b0(1800679406);
                        C3981f5 c3981f5 = (C3981f5) abstractC4232g5;
                        String upperCase = c3981f5.a.toUpperCase(Locale.ROOT);
                        C6655pl2 B = C1779Rc1.B();
                        if (c3981f5.c) {
                            C1589Ph.a.a();
                            j = C1589Ph.c().o;
                        } else {
                            C1589Ph.a.a();
                            j = C1589Ph.c().q;
                        }
                        to = to5;
                        AbstractC2020Tk2.b(upperCase, androidx.compose.foundation.layout.a.q(c9113zb12, 0.0f, X51.b, 0.0f, 0.0f, 13), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 48, 0, 65528);
                        to.r(false);
                        z = false;
                    } else {
                        z = false;
                        to = to5;
                        if (abstractC4232g5 instanceof C3730e5) {
                            to.b0(-357545442);
                            InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
                            to.b0(-357545169);
                            InterfaceC0543Ff0 interfaceC0543Ff03 = this.Q;
                            boolean g3 = to.g(interfaceC0543Ff03) | to.g(abstractC4232g5);
                            Object Q3 = to.Q();
                            if (g3 || Q3 == OO.a) {
                                Q3 = new B80(23, interfaceC0543Ff03, (C3730e5) abstractC4232g5);
                                to.l0(Q3);
                            }
                            to.r(false);
                            HR2.b(d, (InterfaceC0439Ef0) Q3, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-795545586, to, new I4((C3730e5) abstractC4232g5, 16)), to, 12582918, 124);
                            to.r(false);
                        } else {
                            to.b0(1802117031);
                            to.r(false);
                        }
                    }
                    to.r(z);
                }
                return C0589Fq2.a;
            case 3:
                TE0 te04 = (TE0) obj;
                int intValue7 = ((Number) obj2).intValue();
                TO to6 = (TO) obj3;
                int intValue8 = ((Number) obj4).intValue();
                if ((intValue8 & 6) == 0) {
                    i4 = (to6.g(te04) ? 4 : 2) | intValue8;
                } else {
                    i4 = intValue8;
                }
                if ((intValue8 & 48) == 0) {
                    i4 |= to6.e(intValue7) ? 32 : 16;
                }
                if ((i4 & 147) == 146 && to6.F()) {
                    to6.V();
                } else {
                    C7571tR c7571tR = (C7571tR) this.P.get(intValue7);
                    to6.b0(-236226729);
                    WR0.j(c7571tR, this.Q, to6, 8);
                    to6.r(false);
                }
                return C0589Fq2.a;
            case 4:
                Object obj5 = (TE0) obj;
                int intValue9 = ((Number) obj2).intValue();
                TO to7 = (TO) obj3;
                int intValue10 = ((Number) obj4).intValue();
                if ((intValue10 & 6) == 0) {
                    i5 = (to7.g(obj5) ? 4 : 2) | intValue10;
                } else {
                    i5 = intValue10;
                }
                if ((intValue10 & 48) == 0) {
                    i5 |= to7.e(intValue9) ? 32 : 16;
                }
                if ((i5 & 147) == 146 && to7.F()) {
                    to7.V();
                } else {
                    String str4 = (String) this.P.get(intValue9);
                    to7.b0(776725081);
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    InterfaceC0216Cb1 d2 = d.d(c9113zb13, 1.0f);
                    to7.b0(-1776056872);
                    InterfaceC0543Ff0 interfaceC0543Ff04 = this.Q;
                    boolean g4 = to7.g(interfaceC0543Ff04) | to7.g(str4);
                    Object Q4 = to7.Q();
                    if (g4 || Q4 == OO.a) {
                        Q4 = new C2642Zk0(3, str4, interfaceC0543Ff04);
                        to7.l0(Q4);
                    }
                    to7.r(false);
                    float f4 = 12;
                    InterfaceC0216Cb1 n2 = androidx.compose.foundation.layout.a.n(a.e(d2, false, null, null, (InterfaceC0439Ef0) Q4, 7), 4, f4);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to7, 48);
                    int i10 = to7.P;
                    InterfaceC3431ct1 n3 = to7.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to7, n2);
                    KO.f.getClass();
                    InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
                    if (!(to7.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to7.f0();
                    if (to7.O) {
                        to7.m(interfaceC0439Ef0);
                    } else {
                        to7.o0();
                    }
                    YQ2.c(to7, JO.f, b);
                    YQ2.c(to7, JO.e, n3);
                    C6060nO c6060nO2 = JO.g;
                    if (to7.O || !TX2.b(to7.Q(), Integer.valueOf(i10))) {
                        AbstractC4244g8.n(i10, to7, i10, c6060nO2);
                    }
                    YQ2.c(to7, JO.d, h2);
                    C1854Rv0 P = M03.P();
                    if (JZ2.i()) {
                        j2 = AbstractC2772aG.e();
                    } else {
                        C1589Ph.a.a();
                        j2 = C1589Ph.c().q;
                    }
                    AbstractC0699Gs0.a(P, null, d.l(c9113zb13, 20), j2, to7, 432, 0);
                    AbstractC8216w03.a(to7, d.p(c9113zb13, f4));
                    C6655pl2 M = JZ2.i() ? C7562tO2.M(16.0f, C3370ce0.W, 0.0f) : C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    if (JZ2.i()) {
                        j3 = AbstractC2772aG.d();
                    } else {
                        C1589Ph.a.a();
                        j3 = C1589Ph.c().p;
                    }
                    AbstractC2020Tk2.b(str4, null, j3, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, M, to7, 0, 3120, 55290);
                    to7.r(true);
                    to7.r(false);
                }
                return C0589Fq2.a;
            case 5:
                TE0 te05 = (TE0) obj;
                int intValue11 = ((Number) obj2).intValue();
                TO to8 = (TO) obj3;
                int intValue12 = ((Number) obj4).intValue();
                if ((intValue12 & 6) == 0) {
                    i6 = (to8.g(te05) ? 4 : 2) | intValue12;
                } else {
                    i6 = intValue12;
                }
                if ((intValue12 & 48) == 0) {
                    i6 |= to8.e(intValue11) ? 32 : 16;
                }
                if ((i6 & 147) == 146 && to8.F()) {
                    to8.V();
                } else {
                    UJ0 uj0 = (UJ0) this.P.get(intValue11);
                    to8.b0(-621103141);
                    C9113zb1 c9113zb14 = C9113zb1.b;
                    float f5 = 6;
                    float f6 = 10;
                    InterfaceC0216Cb1 n4 = androidx.compose.foundation.layout.a.n(a.e(LZ2.f(d.d(c9113zb14, 1.0f), AbstractC6304oM1.b(f5)), false, null, null, new VZ1(4, this.Q, uj0), 7), f5, f6);
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to8, 48);
                    int i11 = to8.P;
                    InterfaceC3431ct1 n5 = to8.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to8, n4);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to8.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to8.f0();
                    if (to8.O) {
                        to8.m(c0995Jo02);
                    } else {
                        to8.o0();
                    }
                    YQ2.c(to8, JO.f, b2);
                    YQ2.c(to8, JO.e, n5);
                    C6060nO c6060nO3 = JO.g;
                    if (to8.O || !TX2.b(to8.Q(), Integer.valueOf(i11))) {
                        AbstractC4244g8.n(i11, to8, i11, c6060nO3);
                    }
                    YQ2.c(to8, JO.d, h3);
                    long j4 = uj0.i;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(j4);
                    String j5 = AbstractC3830eU.j(AbstractC1564Pa2.U(String.valueOf(calendar.get(11)), 2, '0'), ":", AbstractC1564Pa2.U(String.valueOf(calendar.get(12)), 2, '0'));
                    C6655pl2 c6655pl2 = AbstractC1280Mh2.C;
                    AbstractC2020Tk2.b(j5, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to8, 0, 0, 65534);
                    AbstractC8216w03.a(to8, d.p(c9113zb14, f6));
                    String str5 = uj0.f;
                    C1727Qp1 c1727Qp1 = (TX2.b(str5, "done") && (num = uj0.g) != null && num.intValue() == 0) ? new C1727Qp1("✓", new ZK(AbstractC1280Mh2.h)) : TX2.b(str5, "done") ? new C1727Qp1("✗", new ZK(AbstractC1280Mh2.i)) : TX2.b(str5, "stopped") ? new C1727Qp1("■", new ZK(AbstractC1280Mh2.j)) : new C1727Qp1("?", new ZK(AbstractC1280Mh2.e));
                    AbstractC2020Tk2.b((String) c1727Qp1.N, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.D, ((ZK) c1727Qp1.O).a, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to8, 0, 0, 65534);
                    float f7 = 8;
                    AbstractC8216w03.a(to8, d.p(c9113zb14, f7));
                    String str6 = (String) SK.M(uj0.d);
                    if (str6 == null) {
                        str6 = "";
                    }
                    C6655pl2 c6655pl22 = AbstractC1280Mh2.x;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(str6, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c6655pl22, to8, 0, 3120, 55292);
                    to8.b0(1781324550);
                    Long l = uj0.h;
                    if (l == null) {
                        to2 = to8;
                    } else {
                        long longValue = l.longValue();
                        AbstractC8216w03.a(to8, d.p(c9113zb14, f7));
                        to2 = to8;
                        AbstractC2020Tk2.b(IZ2.d(longValue), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to2, 0, 0, 65534);
                    }
                    TO to9 = to2;
                    to9.r(false);
                    AbstractC8216w03.a(to9, d.p(c9113zb14, f5));
                    AbstractC0699Gs0.a(M03.l0(), null, d.l(c9113zb14, 16), AbstractC1280Mh2.e, to9, 432, 0);
                    to9.r(true);
                    AbstractC5426kr.a(a.b(d.f(d.d(c9113zb14, 1.0f), 1), AbstractC1280Mh2.c, PO2.a), to9, 0);
                    to9.r(false);
                }
                return C0589Fq2.a;
            default:
                Object obj6 = (TE0) obj;
                int intValue13 = ((Number) obj2).intValue();
                TO to10 = (TO) obj3;
                int intValue14 = ((Number) obj4).intValue();
                if ((intValue14 & 6) == 0) {
                    i7 = (to10.g(obj6) ? 4 : 2) | intValue14;
                } else {
                    i7 = intValue14;
                }
                if ((intValue14 & 48) == 0) {
                    i7 |= to10.e(intValue13) ? 32 : 16;
                }
                if ((i7 & 147) == 146 && to10.F()) {
                    to10.V();
                } else {
                    String str7 = (String) this.P.get(intValue13);
                    to10.b0(-979685050);
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    C1589Ph.a.a();
                    long j6 = C1589Ph.c().p;
                    InterfaceC0216Cb1 d3 = d.d(C9113zb1.b, 1.0f);
                    to10.b0(661143496);
                    InterfaceC0543Ff0 interfaceC0543Ff05 = this.Q;
                    boolean g5 = to10.g(interfaceC0543Ff05) | to10.g(str7);
                    Object Q5 = to10.Q();
                    if (g5 || Q5 == OO.a) {
                        Q5 = new C2642Zk0(5, str7, interfaceC0543Ff05);
                        to10.l0(Q5);
                    }
                    to10.r(false);
                    AbstractC2020Tk2.b(str7, androidx.compose.foundation.layout.a.o(a.e(d3, false, null, null, (InterfaceC0439Ef0) Q5, 7), 0.0f, 10, 1), j6, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to10, 0, 0, 65528);
                    to10.r(false);
                }
                return C0589Fq2.a;
        }
    }
}
