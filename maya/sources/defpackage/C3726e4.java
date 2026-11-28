package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.animation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.google.crypto.tink.subtle.Base64;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: e4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3726e4 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3726e4(int i, Object obj, Object obj2) {
        super(3);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        TO to;
        boolean z;
        String str;
        C6060nO c6060nO;
        long j;
        TO to2;
        TO to3 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
            to3.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C2525Yh g = AbstractC3385ci.g(8);
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(g, c2553Yo, to3, 54);
            int i = to3.P;
            InterfaceC3431ct1 n = to3.n();
            InterfaceC0216Cb1 h = CP0.h(to3, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z2 = to3.a instanceof InterfaceC1693Qh;
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to3.f0();
            if (to3.O) {
                to3.m(c0995Jo0);
            } else {
                to3.o0();
            }
            C6060nO c6060nO2 = JO.f;
            YQ2.c(to3, c6060nO2, b);
            C6060nO c6060nO3 = JO.e;
            YQ2.c(to3, c6060nO3, n);
            C6060nO c6060nO4 = JO.g;
            if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to3, i, c6060nO4);
            }
            C6060nO c6060nO5 = JO.d;
            YQ2.c(to3, c6060nO5, h);
            RL1 rl1 = (RL1) this.P;
            if (rl1 != null) {
                to3.b0(1457142493);
                String str2 = rl1.b;
                boolean p = AbstractC2396Xa2.p(str2);
                String str3 = rl1.a;
                String str4 = p ? str3 : str2;
                int i2 = 0;
                while (true) {
                    if (i2 >= str4.length()) {
                        str = "?";
                        break;
                    }
                    int codePointAt = str4.codePointAt(i2);
                    if (Character.isLetterOrDigit(codePointAt)) {
                        str = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                        break;
                    }
                    i2 += Character.charCount(codePointAt);
                }
                DK0 dk0 = (DK0) this.Q;
                if (dk0.d) {
                    c6060nO = c6060nO5;
                    j = C0651Gg0.u;
                } else {
                    List list = C0651Gg0.H;
                    int size = list.size();
                    c6060nO = c6060nO5;
                    j = ((ZK) list.get(size <= 0 ? 0 : Math.floorMod(str3.hashCode(), size))).a;
                }
                boolean z3 = dk0.c;
                String str5 = str4;
                C6060nO c6060nO6 = c6060nO;
                AbstractC4331gT2.b(str, j, z3 ? C0651Gg0.n : C0651Gg0.h, EnumC1290Mk0.R, null, null, to3, 3072, 48);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to3, 0);
                int i3 = to3.P;
                InterfaceC3431ct1 n2 = to3.n();
                InterfaceC0216Cb1 h2 = CP0.h(to3, layoutWeightElement);
                if (!z2) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to3.f0();
                if (to3.O) {
                    to3.m(c0995Jo0);
                } else {
                    to3.o0();
                }
                YQ2.c(to3, c6060nO2, a);
                YQ2.c(to3, c6060nO3, n2);
                if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i3))) {
                    AbstractC4244g8.n(i3, to3, i3, c6060nO4);
                }
                YQ2.c(to3, c6060nO6, h2);
                to3.b0(-937403277);
                String h3 = dk0.d ? p13.h(R.string.toolsui_proom_you, new Object[]{str5}, to3) : str5;
                to3.r(false);
                AbstractC2020Tk2.b(h3, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0547Fg0.N, to3, 0, 1575984, 55290);
                to3.b0(-937395898);
                if (z3) {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_plobby_host, to3), null, C0651Gg0.n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.U, to3, 0, 1575936, 57338);
                    to2 = to3;
                } else {
                    to2 = to3;
                }
                AbstractC8232w42.k(to2, false, true, false);
                z = true;
                to = to2;
            } else {
                to3.b0(1457823377);
                AbstractC2020Tk2.b(p13.g(R.string.toolsui_plobby_seat_empty, to3), d.h(d.d(c9113zb1, 1.0f), 40, 0.0f, 2), C0651Gg0.k, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 1, 0, null, AbstractC0547Fg0.M, to3, 48, 1575936, 56824);
                to = to3;
                to.r(false);
                z = true;
            }
            to.r(z);
        }
        return C0589Fq2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        boolean z;
        int i;
        boolean z2;
        C7797uL c7797uL = (C7797uL) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(c7797uL) ? 4 : 2;
        }
        int i2 = intValue;
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z3 = to.a instanceof InterfaceC1693Qh;
            if (!z3) {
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
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, a);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            Y8 y8 = (Y8) this.P;
            String str = y8.d;
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            int ordinal = y8.b.ordinal();
            if (ordinal != 0) {
                z = true;
                if (ordinal == 1) {
                    i = R.string.toolsui_market_kind_watchlist;
                } else {
                    if (ordinal != 2) {
                        throw new RuntimeException();
                    }
                    i = R.string.toolsui_market_kind_portfolio;
                }
            } else {
                z = true;
                i = R.string.toolsui_market_kind_stock;
            }
            String g = p13.g(i, to);
            to.b0(-409593660);
            String str2 = y8.e;
            switch (str2.hashCode()) {
                case -1281977283:
                    z2 = false;
                    if (str2.equals("failed")) {
                        str2 = AT0.f(to, -2138590223, R.string.toolsui_market_status_failed, to, false);
                        break;
                    }
                    to.b0(-2138585150);
                    to.r(z2);
                    break;
                case 3089282:
                    z2 = false;
                    if (str2.equals("done")) {
                        str2 = AT0.f(to, -2138593169, R.string.toolsui_market_status_done, to, false);
                        break;
                    }
                    to.b0(-2138585150);
                    to.r(z2);
                    break;
                case 476588369:
                    z2 = false;
                    if (str2.equals("cancelled")) {
                        str2 = AT0.f(to, -2138587122, R.string.toolsui_code_st_cancelled, to, false);
                        break;
                    }
                    to.b0(-2138585150);
                    to.r(z2);
                    break;
                case 1550783935:
                    if (str2.equals("running")) {
                        z2 = false;
                        str2 = AT0.f(to, -2138596142, R.string.toolsui_market_status_running, to, false);
                        break;
                    }
                default:
                    z2 = false;
                    to.b0(-2138585150);
                    to.r(z2);
                    break;
            }
            to.r(z2);
            Long l = y8.j;
            List m = TK.m(g, str2, l != null ? AbstractC3830eU.i(l.longValue(), new SimpleDateFormat("HH:mm", Locale.getDefault())) : "");
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : m) {
                if (AbstractC2396Xa2.p((String) obj4) ^ z) {
                    arrayList.add(obj4);
                }
            }
            String R = SK.R(arrayList, " · ", null, null, null, 62);
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(R, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
            to.r(true);
            C1854Rv0 w = M03.w();
            c1589Ph.a();
            AbstractC0699Gs0.a(w, null, d.l(c9113zb1, 18), C1589Ph.c().q, to, 432, 0);
            to.r(true);
            a.b(c7797uL, TX2.b((String) ((InterfaceC1367Nd1) this.Q).getValue(), y8.a), null, null, null, null, AbstractC1416Np2.o(618475791, to, new C6569pQ0(y8, 1)), to, (i2 & 14) | 1572864);
        }
        return C0589Fq2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            for (C5908mm1 c5908mm1 : ((C6408om1) this.P).f) {
                String str = c5908mm1.a;
                to.b0(-2092036881);
                Object obj4 = (InterfaceC0543Ff0) this.Q;
                boolean g = to.g(obj4) | to.g(c5908mm1);
                Object Q = to.Q();
                if (g || Q == OO.a) {
                    Q = new C5982n41(10, obj4, c5908mm1);
                    to.l0(Q);
                }
                to.r(false);
                OV0.c(str, (InterfaceC0439Ef0) Q, null, null, false, 0L, to, 0, 60);
            }
        }
        return C0589Fq2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        boolean z;
        String str;
        C6658pm1 c6658pm1;
        TO to;
        boolean z2;
        TO to2 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
            to2.V();
        } else {
            AbstractC3312cP2.a(p13.g(R.string.settings_core_oss_back_about, to2), (InterfaceC0439Ef0) this.Q, to2, 0);
            C9113zb1 c9113zb1 = C9113zb1.b;
            String g = AT0.g(c9113zb1, X51.c, to2, R.string.settings_core_oss_title, to2);
            C6655pl2 E = C1779Rc1.E();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            C9113zb1 c9113zb12 = c9113zb1;
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E, to2, 0, 0, 65530);
            String g2 = p13.g(R.string.settings_core_oss_sub, to2);
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, androidx.compose.foundation.layout.a.q(c9113zb12, 0.0f, X51.a, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 48, 0, 65528);
            TO to3 = to2;
            to3.b0(689270025);
            Iterator it = AbstractC6908qm1.d.iterator();
            while (it.hasNext()) {
                C6658pm1 c6658pm12 = (C6658pm1) it.next();
                C9113zb1 c9113zb13 = c9113zb12;
                AbstractC8216w03.a(to3, d.f(c9113zb13, X51.f));
                to3.b0(-1099067935);
                List list = c6658pm12.c;
                if (list == AbstractC6908qm1.a) {
                    z = false;
                    str = AT0.f(to3, -480635804, R.string.settings_core_oss_section_voice, to3, false);
                } else {
                    z = false;
                    if (list == AbstractC6908qm1.c) {
                        str = AT0.f(to3, -480632249, R.string.settings_core_oss_section_software, to3, false);
                    } else {
                        to3.b0(-480629743);
                        to3.r(false);
                        str = c6658pm12.a;
                    }
                }
                to3.r(z);
                String upperCase = str.toUpperCase(Locale.ROOT);
                C6655pl2 B = C1779Rc1.B();
                C1589Ph c1589Ph2 = C1589Ph.a;
                c1589Ph2.a();
                C9113zb1 c9113zb14 = c9113zb13;
                TO to4 = to3;
                AbstractC2020Tk2.b(upperCase, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to4, 0, 0, 65530);
                to4.b0(689277054);
                String str2 = c6658pm12.b;
                if (str2 == null) {
                    to = to4;
                    c6658pm1 = c6658pm12;
                    z2 = false;
                } else {
                    C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                    c1589Ph2.a();
                    c6658pm1 = c6658pm12;
                    AbstractC2020Tk2.b(str2, androidx.compose.foundation.layout.a.q(c9113zb14, 0.0f, X51.b, 0.0f, 0.0f, 13), C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to4, 48, 0, 65528);
                    to = to4;
                    z2 = false;
                }
                to.r(z2);
                to.b0(689284182);
                for (C6408om1 c6408om1 : c6658pm1.c) {
                    C9113zb1 c9113zb15 = c9113zb14;
                    AbstractC8216w03.a(to, d.f(c9113zb15, X51.c));
                    to.b0(689288259);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.P;
                    boolean g3 = to.g(interfaceC1367Nd1);
                    Object Q = to.Q();
                    if (g3 || Q == OO.a) {
                        Q = new TR0(interfaceC1367Nd1, 10);
                        to.l0(Q);
                    }
                    to.r(z2);
                    AbstractC3312cP2.d(c6408om1, (InterfaceC0543Ff0) Q, to, 8);
                    c9113zb14 = c9113zb15;
                }
                to.r(z2);
                to3 = to;
                c9113zb12 = c9113zb14;
            }
            TO to5 = to3;
            to5.r(false);
            AbstractC8216w03.a(to5, d.f(c9113zb12, X51.f));
        }
        return C0589Fq2.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC5833mT2.h(p13.h(R.string.toolsui_proom_draw_them, new Object[]{(String) this.P}, to), null, false, true, AbstractC0547Fg0.a0, null, to, 27648, 38);
            InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(10), C7363sb1.X, to, 6);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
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
            YQ2.c(to, JO.d, h);
            String g = p13.g(R.string.toolsui_proom_draw_accept, to);
            AS as = (AS) ((InterfaceC7329sT) this.Q);
            EA ea = new EA(as, 13);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC5833mT2.r(g, ea, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), null, AbstractC2018Tk0.r, false, to, 24576, 40);
            String g2 = p13.g(R.string.toolsui_proom_draw_decline, to);
            EA ea2 = new EA(as, 14);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC5833mT2.r(g2, ea2, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), null, null, false, to, 0, 56);
            to.r(true);
        }
        return C0589Fq2.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        ((Number) obj3).intValue();
        to.b0(759876635);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.e((InterfaceC0439Ef0) this.Q);
            to.l0(Q);
        }
        J92 j92 = (J92) Q;
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = new C1569Pc(new C7891ui1(((C7891ui1) j92.getValue()).a), AbstractC7577tS1.b, new C7891ui1(AbstractC7577tS1.c), 8);
            to.l0(Q2);
        }
        C1569Pc c1569Pc = (C1569Pc) Q2;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        boolean i = to.i(c1569Pc);
        Object Q3 = to.Q();
        if (i || Q3 == c0767Hj0) {
            Q3 = new C7327sS1(j92, c1569Pc, null);
            to.l0(Q3);
        }
        AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q3, c0589Fq2);
        C6620pd c6620pd = c1569Pc.c;
        boolean g = to.g(c6620pd);
        Object Q4 = to.Q();
        if (g || Q4 == c0767Hj0) {
            Q4 = new C8179vs(c6620pd, 7);
            to.l0(Q4);
        }
        InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) ((InterfaceC0543Ff0) this.P).l((InterfaceC0439Ef0) Q4);
        to.r(false);
        return interfaceC0216Cb1;
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C6655pl2 z = C1779Rc1.z();
            C1589Ph.a.a();
            AbstractC2020Tk2.b((String) this.P, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z, to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(C9113zb1.b, X51.c));
            ((InterfaceC0959Jf0) this.Q).j(to, 0);
        }
        return C0589Fq2.a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            to.b0(-351464907);
            Object obj4 = (InterfaceC0543Ff0) this.P;
            boolean g = to.g(obj4);
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
            boolean g2 = g | to.g(interfaceC1367Nd1);
            Object Q = to.Q();
            if (g2 || Q == OO.a) {
                Q = new C8996z80((BU0) obj4, interfaceC1367Nd1, 6);
                to.l0(Q);
            }
            to.r(false);
            RX2.c((InterfaceC0439Ef0) Q, d.d(C9113zb1.b, 1.0f), false, null, null, null, null, null, null, RN.f, to, 805306416, 508);
        }
        return C0589Fq2.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        TO to;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        TO to2 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
            to2.V();
        } else {
            to2.b0(417980526);
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.P;
            if (((List) interfaceC1367Nd12.getValue()).isEmpty()) {
                String g = p13.g(R.string.settings_safety_skills_none, to2);
                C1589Ph.a.a();
                to = to2;
                interfaceC1367Nd1 = interfaceC1367Nd12;
                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
            } else {
                to = to2;
                interfaceC1367Nd1 = interfaceC1367Nd12;
            }
            TO to3 = to;
            to3.r(false);
            int i = 0;
            for (Object obj4 : (List) interfaceC1367Nd1.getValue()) {
                int i2 = i + 1;
                if (i < 0) {
                    TK.s();
                    throw null;
                }
                C6965r02 c6965r02 = (C6965r02) obj4;
                to3.b0(417989953);
                if (i > 0) {
                    AbstractC5106jZ2.g(null, to3, 0);
                }
                to3.r(false);
                B02 b02 = (B02) this.Q;
                InterfaceC1367Nd1 interfaceC1367Nd13 = interfaceC1367Nd1;
                LZ2.c(c6965r02, new C8036vI0(b02, c6965r02, interfaceC1367Nd13, 29), new GR0(b02, c6965r02, interfaceC1367Nd13, 27), to3, 0);
                i = i2;
            }
        }
        return C0589Fq2.a;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        int i = 3;
        int i2 = 2;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC5833mT2.g(p13.g(R.string.toolsui_snakes_players, to), null, 0L, to, 0);
            List m = TK.m(2, 3, 4);
            ArrayList arrayList = new ArrayList(UK.t(m, 10));
            Iterator it = m.iterator();
            while (it.hasNext()) {
                arrayList.add(new C3649dl0(String.valueOf(((Number) it.next()).intValue()), null));
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) this.P;
            AbstractC5833mT2.c(arrayList, m.indexOf(Integer.valueOf(c2663Zp1.h())), new C3807eO0(m, c2663Zp1, 1), null, AbstractC0547Fg0.n, to, 24584, 8);
            InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            AbstractC6617pc0.a(d, AbstractC3385ci.h(12), AbstractC3385ci.g(4), 0, 0, null, AbstractC1416Np2.o(-509727498, to, new C4384gh(i, c2663Zp1)), to, 1573302, 56);
            AbstractC5833mT2.h(p13.g(R.string.toolsui_snakes_players_note, to), null, false, false, null, null, to, 0, 62);
            String g = p13.g(R.string.toolsui_snakes_start, to);
            to.b0(-2007553747);
            boolean g2 = to.g(c2663Zp1);
            Object Q = to.Q();
            if (g2 || Q == OO.a) {
                Q = new C3962f02(i2, c2663Zp1);
                to.l0(Q);
            }
            to.r(false);
            AbstractC5833mT2.q(g, (InterfaceC0439Ef0) Q, null, null, false, to, 0, 28);
            C8728y32 c8728y32 = (C8728y32) this.Q;
            int i3 = c8728y32.h.a;
            if (i3 > 0) {
                AbstractC5833mT2.h(p13.h(R.string.toolsui_snakes_record, new Object[]{String.valueOf(i3), String.valueOf(c8728y32.h.b)}, to), null, false, false, null, null, to, 0, 62);
            }
        }
        return C0589Fq2.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            J92 j92 = (J92) this.P;
            A42 a42 = ((C8728y32) j92.getValue()).c;
            if (!((C8728y32) j92.getValue()).a) {
                to.b0(1543217490);
                AbstractC5833mT2.p(null, to, 0);
                to.r(false);
            } else if (a42 == null) {
                to.b0(1543218719);
                AbstractC4716i03.d((C8728y32) j92.getValue(), (GU0) ((InterfaceC0439Ef0) this.Q), to, 8);
                to.r(false);
            } else {
                to.b0(1543220152);
                AbstractC4716i03.c((C8728y32) j92.getValue(), a42, to, 72);
                to.r(false);
            }
        }
        return C0589Fq2.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        String h;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            if (((Boolean) ((InterfaceC1367Nd1) this.Q).getValue()).booleanValue()) {
                h = AT0.f(to, 1652021432, R.string.settings_safety_sos_show_less, to, false);
            } else {
                to.b0(1652024146);
                h = p13.h(R.string.settings_safety_sos_show_all, new Object[]{String.valueOf(((C6986r52) this.P).size())}, to);
                to.r(false);
            }
            C1589Ph.a.a();
            AbstractC2020Tk2.b(h, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131066);
        }
        return C0589Fq2.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        C7494t72 c7494t72 = (C7494t72) obj;
        int intValue = ((Number) obj2).intValue();
        int intValue2 = ((Number) obj3).intValue();
        AbstractC0223Cd0 abstractC0223Cd0 = c7494t72.f;
        C3370ce0 c3370ce0 = c7494t72.c;
        if (c3370ce0 == null) {
            c3370ce0 = C3370ce0.R;
        }
        C2510Yd0 c2510Yd0 = c7494t72.d;
        C2510Yd0 c2510Yd02 = new C2510Yd0(c2510Yd0 != null ? c2510Yd0.a : 0);
        C2614Zd0 c2614Zd0 = c7494t72.e;
        ((Spannable) this.P).setSpan(new C0535Fd0((Typeface) ((InterfaceC1167Lf0) this.Q).q(abstractC0223Cd0, c3370ce0, c2510Yd02, new C2614Zd0(c2614Zd0 != null ? c2614Zd0.a : 1)), 1), intValue, intValue2, 33);
        return C0589Fq2.a;
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 17) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC3376cf2.d((C5802mM) ((InterfaceC0959Jf0) this.P), (InterfaceC0959Jf0) this.Q, to, 0);
        }
        return C0589Fq2.a;
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C2524Yg2 c2524Yg2 = ((Y40) ((Z40) this.P)).b;
            String str = c2524Yg2.b;
            int length = str.length();
            int i = c2524Yg2.d;
            if (i < length) {
                if (i < 0) {
                    i = 0;
                }
                str = AbstractC1564Pa2.u0(str.substring(0, i)).toString();
            }
            HJ2.e(str, (C6655pl2) this.Q, to, 0);
        }
        return C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC0216Cb1 b;
        int i;
        long j;
        long a;
        int i2;
        int i3;
        int i4;
        Integer num;
        int i5 = 18;
        C0767Hj0 c0767Hj0 = OO.a;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj4 = this.P;
        Object obj5 = this.Q;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    NU2.a((IW1) obj4, to, 8);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 16));
                    AbstractC5106jZ2.i(AbstractC7542tJ2.e(), p13.g(R.string.settings_core_adv_decision_log_title, to), p13.g(R.string.settings_core_adv_decision_log_sub, to), (InterfaceC0439Ef0) obj5, null, 0L, "page.decision_log", to, 1572864);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 24));
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                ((Number) obj3).intValue();
                EnumC7733u5 enumC7733u5 = (EnumC7733u5) obj4;
                if (enumC7733u5 != null) {
                    if (JZ2.i()) {
                        b = JZ2.g(c9113zb1, EnumC6528pG.Q, 999);
                    } else {
                        InterfaceC0216Cb1 f = LZ2.f(c9113zb1, AbstractC6304oM1.a());
                        C1589Ph.a.a();
                        b = androidx.compose.foundation.a.b(f, C1589Ph.c().i, PO2.a);
                    }
                    float f2 = 4;
                    InterfaceC0216Cb1 p = androidx.compose.foundation.layout.a.p(b, 6, f2, 16, f2);
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
                    int i6 = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, p);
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
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to2, i6, c6060nO);
                    }
                    YQ2.c(to2, JO.d, h);
                    C3419cq1 c3419cq1 = AbstractC4983j5.a;
                    EnumC4655hm a2 = AbstractC4983j5.a((Context) obj5);
                    if (a2 == null) {
                        a2 = enumC7733u5.N;
                    }
                    AbstractC8324wR2.c(a2, 40, true, null, to2, 432);
                    AbstractC8216w03.a(to2, d.p(c9113zb1, 8));
                    switch (enumC7733u5.ordinal()) {
                        case 0:
                            i = R.string.shell_agents_role_research;
                            break;
                        case 1:
                            i = R.string.shell_agents_role_search;
                            break;
                        case 2:
                            i = R.string.shell_agents_role_money;
                            break;
                        case 3:
                            i = R.string.shell_agents_role_images;
                            break;
                        case 4:
                            i = R.string.shell_agents_role_website;
                            break;
                        case 5:
                            i = R.string.shell_agents_role_coding;
                            break;
                        case 6:
                            i = R.string.shell_agents_role_office;
                            break;
                        case 7:
                            i = R.string.shell_agents_role_music;
                            break;
                        case 8:
                            i = R.string.shell_agents_role_reels;
                            break;
                        case 9:
                            i = R.string.shell_agents_role_messages;
                            break;
                        case 10:
                            i = R.string.shell_agents_role_guard;
                            break;
                        case 11:
                            i = R.string.shell_agents_role_travel;
                            break;
                        case 12:
                            i = R.string.shell_agents_role_phone;
                            break;
                        case TYPE_UINT32_VALUE:
                            i = R.string.shell_agents_role_mission;
                            break;
                        case TYPE_ENUM_VALUE:
                            i = R.string.shell_agents_role_helper;
                            break;
                        case 15:
                            i = R.string.shell_agents_role_study;
                            break;
                        case 16:
                            i = R.string.shell_agents_role_memory;
                            break;
                        case TYPE_SINT32_VALUE:
                            i = R.string.shell_agents_role_analysis;
                            break;
                        case TYPE_SINT64_VALUE:
                            i = R.string.shell_agents_role_creative;
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            i = R.string.shell_agents_role_forecast;
                            break;
                        case 20:
                            i = R.string.shell_agents_role_background;
                            break;
                        case 21:
                            i = R.string.shell_agents_role_look;
                            break;
                        case 22:
                            i = R.string.shell_agents_role_home_pc;
                            break;
                        case 23:
                            i = R.string.shell_agents_role_review;
                            break;
                        case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                            i = R.string.shell_agents_role_skill;
                            break;
                        case 25:
                            i = R.string.shell_agents_role_working;
                            break;
                        default:
                            throw new RuntimeException();
                    }
                    String j2 = AbstractC5894mj.j(p13.g(i, to2), "…");
                    C6655pl2 M = C7562tO2.M(13.0f, C3370ce0.V, 0.0f);
                    if (JZ2.i()) {
                        j = AbstractC2772aG.d();
                    } else {
                        C1589Ph.a.a();
                        j = C1589Ph.c().p;
                    }
                    AbstractC2020Tk2.b(j2, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, M, to2, 0, 3072, 57338);
                    to2.r(true);
                }
                return c0589Fq2;
            case 2:
                K61 k61 = (K61) obj;
                AbstractC8693xv1 b3 = ((F61) obj2).b(((JQ) obj3).a);
                if (k61.u()) {
                    if (!((Boolean) ((InterfaceC0543Ff0) obj4).l(((C1620Po2) obj5).d.getValue())).booleanValue()) {
                        a = 0;
                        return k61.o((int) (a >> 32), (int) (a & 4294967295L), I30.N, new C2189Vb(b3, 1));
                    }
                }
                a = OX2.a(b3.N, b3.O);
                return k61.o((int) (a >> 32), (int) (a & 4294967295L), I30.N, new C2189Vb(b3, 1));
            case 3:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj4;
                    boolean z = ((Integer) interfaceC1367Nd1.getValue()) == null;
                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                    C1589Ph.a.a();
                    AbstractC6028nG.c(new C4885ih((C6315oP0) obj5, 3), d.d(c9113zb1, 1.0f), z, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to3, 14), null, null, null, null, AbstractC1416Np2.o(1015847286, to3, new C1689Qg(interfaceC1367Nd1, 3)), to3, 805306416, 488);
                    AbstractC5106jZ2.a(AT0.g(c9113zb1, 12, to3, R.string.settings_safety_backup_restore_callout, to3), null, EnumC2685Zv.N, to3, 384, 2);
                }
                return c0589Fq2;
            case 4:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to4, 48);
                    int i7 = to4.P;
                    InterfaceC3431ct1 n2 = to4.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to4, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to4.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to4.f0();
                    if (to4.O) {
                        to4.m(c0995Jo02);
                    } else {
                        to4.o0();
                    }
                    YQ2.c(to4, JO.f, b4);
                    YQ2.c(to4, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i7))) {
                        AbstractC4244g8.n(i7, to4, i7, c6060nO2);
                    }
                    YQ2.c(to4, JO.d, h2);
                    C8765yD c8765yD = (C8765yD) obj4;
                    AbstractC0699Gs0.a(M03.t(), null, d.l(c9113zb1, 20), GZ2.w(c8765yD.b), to4, 432, 0);
                    AbstractC8216w03.a(to4, d.p(c9113zb1, 10));
                    AbstractC2020Tk2.b(p13.h(R.string.toolsui_chess_coach_line, new Object[]{GZ2.x(c8765yD.b, to4), (String) obj5}, to4), null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to4, 0, 1572864, 65530);
                    to4.r(true);
                }
                return c0589Fq2;
            case 5:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && to5.F()) {
                    to5.V();
                } else {
                    Object Q = to5.Q();
                    if (Q == c0767Hj0) {
                        Q = new C7325sS();
                        to5.l0(Q);
                    }
                    C7325sS c7325sS = (C7325sS) Q;
                    c7325sS.a.clear();
                    ((InterfaceC0543Ff0) obj4).l(c7325sS);
                    c7325sS.a((C5826mS) obj5, to5, 0);
                }
                return c0589Fq2;
            case 6:
                OA1 oa1 = (OA1) obj;
                OA1 oa12 = (OA1) obj2;
                long j3 = ((C7891ui1) obj3).a;
                G00 g00 = (G00) obj4;
                if (((Boolean) g00.d0.l(oa1)).booleanValue()) {
                    if (!g00.i0) {
                        if (g00.g0 == null) {
                            i2 = 0;
                            g00.g0 = AbstractC5607lZ2.a(Reader.READ_DONE, 0, 6);
                        } else {
                            i2 = 0;
                        }
                        g00.i0 = true;
                        KX2.d(g00.E0(), null, i2, new F00(g00, null), 3);
                    }
                    HR2.c((E7) obj5, oa1);
                    long h3 = C7891ui1.h(oa12.c, j3);
                    InterfaceC5262kC interfaceC5262kC = g00.g0;
                    if (interfaceC5262kC != null) {
                        interfaceC5262kC.o(new C5213k00(h3));
                    }
                }
                return c0589Fq2;
            case 7:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    String g = p13.g(R.string.settings_safety_flset_intro, to6);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to6, 0, 0, 65530);
                    float f3 = 10;
                    AbstractC5106jZ2.a(AT0.g(c9113zb1, f3, to6, R.string.settings_safety_flset_copy_warning, to6), null, EnumC2685Zv.O, to6, 384, 2);
                    if (((Boolean) ((InterfaceC1367Nd1) obj4).getValue()).booleanValue()) {
                        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj5;
                        if (((EnumC2211Vg1) interfaceC1367Nd12.getValue()) != null) {
                            int ordinal = ((EnumC2211Vg1) AbstractC4244g8.r(c9113zb1, f3, to6, interfaceC1367Nd12)).ordinal();
                            if (ordinal == 0) {
                                i3 = R.string.settings_safety_flset_need_owner;
                            } else if (ordinal == 1) {
                                i3 = R.string.settings_safety_flset_need_model;
                            } else if (ordinal == 2) {
                                i3 = R.string.settings_safety_flset_need_engine;
                            } else {
                                if (ordinal != 3) {
                                    throw new RuntimeException();
                                }
                                i3 = R.string.settings_safety_flset_need_screen_lock;
                            }
                            AbstractC5106jZ2.a(p13.g(i3, to6), null, EnumC2685Zv.P, to6, 384, 2);
                        }
                    }
                }
                return c0589Fq2;
            case 8:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    C2663Zp1 c2663Zp1 = (C2663Zp1) obj4;
                    AbstractC5106jZ2.j(M03.P(), p13.g(R.string.settings_safety_flset_who_tried, to7), (InterfaceC0439Ef0) obj5, null, p13.g(R.string.settings_safety_flset_who_tried_sub, to7), c2663Zp1.h() > 0 ? String.valueOf(c2663Zp1.h()) : null, 0L, false, "page.face_attempts", to7, 113246208, 72);
                }
                return c0589Fq2;
            case 9:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    String g2 = p13.g(R.string.settings_safety_faces_model_title, to8);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to8, 0, 0, 65530);
                    float f4 = 6;
                    AbstractC8216w03.a(to8, d.f(c9113zb1, f4));
                    U80 u80 = (U80) ((J92) obj4).getValue();
                    if (u80 instanceof Q80) {
                        to8.b0(-1607891111);
                        Q80 q80 = (Q80) u80;
                        long j4 = 1000000;
                        String h4 = p13.h(R.string.settings_safety_faces_model_downloading, new Object[]{String.valueOf(q80.a / j4), String.valueOf(q80.b / j4)}, to8);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(h4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to8, 0, 0, 65530);
                        AbstractC8216w03.a(to8, d.f(c9113zb1, f4));
                        C7992v70 c7992v70 = new C7992v70((Q80) u80, 1);
                        InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                        c1589Ph.a();
                        AbstractC7517tD1.b(c7992v70, d, C1589Ph.c().k, 0L, 0, 0.0f, null, to8, 48, 120);
                        RX2.c(C3309cP.n0, null, false, null, null, null, null, null, null, AbstractC3552dN.b, to8, 805306374, 510);
                        to8.r(false);
                    } else {
                        Context context = (Context) obj5;
                        if (u80 instanceof R80) {
                            to8.b0(-1606967125);
                            int C = AbstractC8195vw.C(((R80) u80).a);
                            if (C == 0) {
                                i4 = R.string.settings_safety_faces_fail_unreachable;
                            } else if (C == 1) {
                                i4 = R.string.settings_safety_faces_fail_server;
                            } else if (C == 2) {
                                i4 = R.string.settings_safety_faces_fail_no_space;
                            } else if (C == 3) {
                                i4 = R.string.settings_safety_faces_fail_corrupt;
                            } else if (C == 4) {
                                i4 = R.string.settings_safety_faces_fail_not_allowed;
                            } else {
                                if (C != 5) {
                                    throw new RuntimeException();
                                }
                                i4 = R.string.settings_safety_faces_fail_cancelled;
                            }
                            String g3 = p13.g(i4, to8);
                            c1589Ph.a();
                            AbstractC2020Tk2.b(g3, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to8, 0, 0, 65530);
                            RX2.c(new E0(context, 23), null, false, null, null, null, null, null, null, AbstractC3552dN.c, to8, 805306368, 510);
                            to8.r(false);
                        } else {
                            to8.b0(-1606569271);
                            String h5 = p13.h(R.string.settings_safety_faces_model_once, new Object[]{String.valueOf(Y80.d / 1000000)}, to8);
                            c1589Ph.a();
                            AbstractC2020Tk2.b(h5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to8, 0, 0, 65530);
                            RX2.c(new E0(context, 24), null, false, null, null, null, null, null, null, AbstractC3552dN.d, to8, 805306368, 510);
                            to8.r(false);
                        }
                    }
                }
                return c0589Fq2;
            case 10:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    C8803yM1 b5 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to9, 48);
                    int i8 = to9.P;
                    InterfaceC3431ct1 n3 = to9.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to9, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    boolean z2 = to9.a instanceof InterfaceC1693Qh;
                    if (!z2) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to9.f0();
                    if (to9.O) {
                        to9.m(c0995Jo03);
                    } else {
                        to9.o0();
                    }
                    C6060nO c6060nO3 = JO.f;
                    YQ2.c(to9, c6060nO3, b5);
                    C6060nO c6060nO4 = JO.e;
                    YQ2.c(to9, c6060nO4, n3);
                    C6060nO c6060nO5 = JO.g;
                    if (to9.O || !TX2.b(to9.Q(), Integer.valueOf(i8))) {
                        AbstractC4244g8.n(i8, to9, i8, c6060nO5);
                    }
                    C6060nO c6060nO6 = JO.d;
                    YQ2.c(to9, c6060nO6, h6);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to9, 0);
                    int i9 = to9.P;
                    InterfaceC3431ct1 n4 = to9.n();
                    InterfaceC0216Cb1 h7 = CP0.h(to9, layoutWeightElement);
                    if (!z2) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to9.f0();
                    if (to9.O) {
                        to9.m(c0995Jo03);
                    } else {
                        to9.o0();
                    }
                    YQ2.c(to9, c6060nO3, a3);
                    YQ2.c(to9, c6060nO4, n4);
                    if (to9.O || !TX2.b(to9.Q(), Integer.valueOf(i9))) {
                        AbstractC4244g8.n(i9, to9, i9, c6060nO5);
                    }
                    YQ2.c(to9, c6060nO6, h7);
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_play_switch, to9), null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.G, to9, 0, 1572864, 65530);
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_play_switch_sub, to9), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.O, to9, 0, 1572864, 65530);
                    to9.r(true);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj4;
                    androidx.compose.material3.a.a(((Boolean) interfaceC1367Nd13.getValue()).booleanValue(), new C80(4, (C0204By1) obj5, interfaceC1367Nd13), null, null, false, AbstractC8082vT2.o(to9), null, to9, 0, 92);
                    to9.r(true);
                }
                return c0589Fq2;
            case 11:
                c cVar = (c) obj;
                TO to10 = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to10.g(cVar) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to10.F()) {
                    to10.V();
                } else {
                    float b6 = cVar.b();
                    InterfaceC0216Cb1 e = FY2.e(d.d(c9113zb1, 1.0f), FY2.d(0, to10, 0, 1));
                    C7547tL a4 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to10, 0);
                    int i10 = to10.P;
                    InterfaceC3431ct1 n5 = to10.n();
                    InterfaceC0216Cb1 h8 = CP0.h(to10, e);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo04 = JO.b;
                    boolean z3 = to10.a instanceof InterfaceC1693Qh;
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to10.f0();
                    if (to10.O) {
                        to10.m(c0995Jo04);
                    } else {
                        to10.o0();
                    }
                    C6060nO c6060nO7 = JO.f;
                    YQ2.c(to10, c6060nO7, a4);
                    C6060nO c6060nO8 = JO.e;
                    YQ2.c(to10, c6060nO8, n5);
                    C6060nO c6060nO9 = JO.g;
                    if (to10.O || !TX2.b(to10.Q(), Integer.valueOf(i10))) {
                        AbstractC4244g8.n(i10, to10, i10, c6060nO9);
                    }
                    C6060nO c6060nO10 = JO.d;
                    YQ2.c(to10, c6060nO10, h8);
                    InterfaceC0216Cb1 h9 = d.h(d.d(c9113zb1, 1.0f), b6, 0.0f, 2);
                    float f5 = AbstractC0443Eg0.b;
                    InterfaceC0216Cb1 p2 = androidx.compose.foundation.layout.a.p(h9, f5, AbstractC0443Eg0.a, f5, 22);
                    C7547tL a5 = AbstractC7047rL.a(AbstractC3385ci.g(14), (O8) obj4, to10, 6);
                    int i11 = to10.P;
                    InterfaceC3431ct1 n6 = to10.n();
                    InterfaceC0216Cb1 h10 = CP0.h(to10, p2);
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to10.f0();
                    if (to10.O) {
                        to10.m(c0995Jo04);
                    } else {
                        to10.o0();
                    }
                    YQ2.c(to10, c6060nO7, a5);
                    YQ2.c(to10, c6060nO8, n6);
                    if (to10.O || !TX2.b(to10.Q(), Integer.valueOf(i11))) {
                        AbstractC4244g8.n(i11, to10, i11, c6060nO9);
                    }
                    YQ2.c(to10, c6060nO10, h10);
                    ((InterfaceC1063Kf0) obj5).i(C7797uL.a, to10, 6);
                    to10.r(true);
                    to10.r(true);
                }
                return c0589Fq2;
            case 12:
                TO to11 = (TO) obj2;
                ((Number) obj3).intValue();
                to11.b0(-353972293);
                InterfaceC0195Bw0 a6 = ((InterfaceC0091Aw0) obj4).a((C7121rd1) obj5, to11);
                boolean g4 = to11.g(a6);
                Object Q2 = to11.Q();
                if (g4 || Q2 == c0767Hj0) {
                    Q2 = new C0299Cw0(a6);
                    to11.l0(Q2);
                }
                C0299Cw0 c0299Cw0 = (C0299Cw0) Q2;
                to11.r(false);
                return c0299Cw0;
            case TYPE_UINT32_VALUE:
                return c(obj, obj2, obj3);
            case TYPE_ENUM_VALUE:
                return e(obj, obj2, obj3);
            case 15:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    InterfaceC0216Cb1 q = androidx.compose.foundation.layout.a.q(d.d(c9113zb1, 1.0f), 0.0f, 0.0f, 0.0f, X51.a, 7);
                    C7547tL a7 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to12, 0);
                    int i12 = to12.P;
                    InterfaceC3431ct1 n7 = to12.n();
                    InterfaceC0216Cb1 h11 = CP0.h(to12, q);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo05 = JO.b;
                    if (!(to12.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to12.f0();
                    if (to12.O) {
                        to12.m(c0995Jo05);
                    } else {
                        to12.o0();
                    }
                    YQ2.c(to12, JO.f, a7);
                    YQ2.c(to12, JO.e, n7);
                    C6060nO c6060nO11 = JO.g;
                    if (to12.O || !TX2.b(to12.Q(), Integer.valueOf(i12))) {
                        AbstractC4244g8.n(i12, to12, i12, c6060nO11);
                    }
                    YQ2.c(to12, JO.d, h11);
                    String g5 = p13.g(R.string.toolsui_images_intro, to12);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to12, 0, 0, 65530);
                    DateTimeFormatter dateTimeFormatter = AbstractC8375we1.a;
                    AbstractC1019Ju0 abstractC1019Ju0 = (AbstractC1019Ju0) ((InterfaceC1367Nd1) obj4).getValue();
                    if (TX2.b(abstractC1019Ju0, C0603Fu0.a)) {
                        num = Integer.valueOf(R.string.toolsui_images_needs_session);
                    } else if (TX2.b(abstractC1019Ju0, C0915Iu0.a)) {
                        num = Integer.valueOf(R.string.toolsui_images_unreachable);
                    } else if (TX2.b(abstractC1019Ju0, C0811Hu0.a)) {
                        num = Integer.valueOf(R.string.toolsui_images_refused);
                    } else {
                        if (!((abstractC1019Ju0 instanceof C0499Eu0 ? true : TX2.b(abstractC1019Ju0, C0707Gu0.a)) || abstractC1019Ju0 == null)) {
                            throw new RuntimeException();
                        }
                        num = null;
                    }
                    to12.b0(228773481);
                    if (num != null) {
                        String g6 = AT0.g(c9113zb1, X51.b, to12, num.intValue(), to12);
                        C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(g6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to12, 0, 0, 65530);
                        to12.b0(-1933232777);
                        Object Q3 = to12.Q();
                        if (Q3 == c0767Hj0) {
                            Q3 = new C4635hh(i5, (C2663Zp1) obj5);
                            to12.l0(Q3);
                        }
                        to12.r(false);
                        RX2.c((InterfaceC0439Ef0) Q3, null, false, null, null, null, null, null, null, AN.a, to12, 805306374, 510);
                    }
                    to12.r(false);
                    to12.r(true);
                }
                return c0589Fq2;
            case 16:
                return f(obj, obj2, obj3);
            case TYPE_SINT32_VALUE:
                return h(obj, obj2, obj3);
            case TYPE_SINT64_VALUE:
                return k(obj, obj2, obj3);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return m(obj, obj2, obj3);
            case 20:
                return n(obj, obj2, obj3);
            case 21:
                return o(obj, obj2, obj3);
            case 22:
                return p(obj, obj2, obj3);
            case 23:
                return r(obj, obj2, obj3);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return s(obj, obj2, obj3);
            case 25:
                return t(obj, obj2, obj3);
            case 26:
                return u(obj, obj2, obj3);
            case 27:
                return v(obj, obj2, obj3);
            case 28:
                return w(obj, obj2, obj3);
            default:
                TO to13 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to13.F()) {
                    to13.V();
                } else {
                    Context context2 = (Context) obj5;
                    C3134bh2 c3134bh2 = (C3134bh2) obj4;
                    AbstractC1073Kh2.o(c3134bh2, new C9138zh2(context2, c3134bh2, 0), new C9138zh2(context2, c3134bh2, 1), to13, 8);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3726e4(InterfaceC0439Ef0 interfaceC0439Ef0, Object obj, int i) {
        super(3);
        this.O = i;
        this.Q = interfaceC0439Ef0;
        this.P = obj;
    }
}
