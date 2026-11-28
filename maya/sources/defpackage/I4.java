package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* loaded from: classes.dex */
public final class I4 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I4(Object obj, int i) {
        super(3);
        this.O = i;
        this.P = obj;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C7571tR c7571tR = (C7571tR) this.P;
            String j = AbstractC3830eU.j(WR0.q(c7571tR.d, to), " · ", p13.g(WR0.o(c7571tR.c), to));
            C6655pl2 B = C1779Rc1.B();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j2 = C1589Ph.c().q;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(j, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65528);
            WR0.n(c7571tR.n, to, 0);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.a));
            String b2 = c7571tR.b();
            C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(b2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, I, to, 0, 3120, 55290);
            long j3 = c7571tR.o;
            if (j3 > 0) {
                String i2 = AbstractC3830eU.i(j3, WR0.d);
                C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                AbstractC2020Tk2.b(i2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
            }
        }
        return C0589Fq2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        String format;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 f = LZ2.f(a.e(d.d(c9113zb1, 1.0f), 1.0f), AbstractC6304oM1.b(14));
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 b = androidx.compose.foundation.a.b(f, C1589Ph.c().i, PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b);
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
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            to.b0(-1614678466);
            Context applicationContext = ((Context) to.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            C1193Ll2 c1193Ll2 = C1193Ll2.a;
            AbstractC2054Tt0 abstractC2054Tt0 = (AbstractC2054Tt0) this.P;
            AbstractC1608Pl2 abstractC1608Pl2 = (AbstractC1608Pl2) AbstractC6217o03.k(c1193Ll2, abstractC2054Tt0.b(), 384, new C8125ve1(null, abstractC2054Tt0, applicationContext), to, 4486).getValue();
            to.r(false);
            AbstractC8375we1.g(abstractC1608Pl2, true, to, 48);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.b));
            String c = abstractC2054Tt0.c();
            if (AbstractC2396Xa2.p(c)) {
                c = " ";
            }
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(c, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, I, to, 0, 3120, 55290);
            long a = abstractC2054Tt0.a();
            if (a <= 0) {
                format = "";
            } else {
                format = AbstractC8375we1.a.format(Instant.ofEpochMilli(a).atZone(ZoneId.systemDefault()));
            }
            C6655pl2 D = C1779Rc1.D();
            c1589Ph.a();
            AbstractC2020Tk2.b(format, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to, 0, 0, 65530);
        }
        return C0589Fq2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        String f;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C3299cM1 c3299cM1 = (C3299cM1) this.P;
            AbstractC5833mT2.h(YS2.f(c3299cM1.b, to), null, false, true, AbstractC0547Fg0.t, null, to, 27648, 38);
            to.b0(1870296795);
            for (RL1 rl1 : c3299cM1.c) {
                String str = rl1.b;
                AbstractC5833mT2.h(AbstractC2396Xa2.p(str) ? rl1.a : str, null, false, true, null, null, to, 3072, 54);
            }
            to.r(false);
            int ordinal = c3299cM1.h.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    f = AT0.f(to, 1870306535, R.string.toolsui_play_room_over, to, false);
                } else if (ordinal == 2) {
                    f = AT0.f(to, 1870309674, R.string.toolsui_play_room_aborted, to, false);
                } else if (ordinal != 3) {
                    throw AbstractC5894mj.e(1870034552, to, false);
                }
                AbstractC5833mT2.h(f, null, false, false, null, null, to, 0, 62);
            }
            f = AT0.f(to, 1870303371, R.string.toolsui_proom_unknown_game, to, false);
            AbstractC5833mT2.h(f, null, false, false, null, null, to, 0, 62);
        }
        return C0589Fq2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) obj;
        TO to = (TO) obj2;
        ((Number) obj3).intValue();
        to.b0(-1914520728);
        PW pw = (PW) to.l(AbstractC3560dP.f);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g(new C0411Dy0(0L), C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        C8827yS1 c8827yS1 = (C8827yS1) this.P;
        boolean i = to.i(c8827yS1);
        Object Q2 = to.Q();
        if (i || Q2 == c0767Hj0) {
            Q2 = new C5982n41(25, c8827yS1, interfaceC1367Nd1);
            to.l0(Q2);
        }
        InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q2;
        boolean g = to.g(pw);
        Object Q3 = to.Q();
        if (g || Q3 == c0767Hj0) {
            Q3 = new BS1(pw, interfaceC1367Nd1, 1);
            to.l0(Q3);
        }
        C7119rd c7119rd = AbstractC7577tS1.a;
        InterfaceC0216Cb1 a = CP0.a(interfaceC0216Cb1, new C3726e4(interfaceC0439Ef0, (InterfaceC0543Ff0) Q3, 19));
        to.r(false);
        return a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        C7797uL c7797uL = (C7797uL) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(c7797uL) ? 4 : 2;
        }
        if ((intValue & 91) == 18 && to.F()) {
            to.V();
        } else {
            AbstractC6603pY2.a(c7797uL, (C4006fB0) this.P, "wizard", to, (intValue & 14) | 384);
        }
        return C0589Fq2.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC2020Tk2.b(TX2.b(((U51) this.P).a, "expired") ? AT0.f(to, -171631758, R.string.toolsui_sites_renew, to, false) : AT0.f(to, -171629520, R.string.toolsui_sites_get, to, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
        }
        return C0589Fq2.a;
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC2020Tk2.b(((FI) this.P).j.length() > 0 ? AT0.f(to, -535693552, R.string.toolsui_sites_update, to, false) : AT0.f(to, -535691023, R.string.toolsui_sites_publish, to, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
        }
        return C0589Fq2.a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC5833mT2.q(p13.g(R.string.toolsui_snakes_play_again, to), new C5776mF1((A42) this.P, 14), null, M03.l0(), false, to, 0, 20);
        }
        return C0589Fq2.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC2020Tk2.b(p13.g(((C4363gb2) this.P) != null ? R.string.settings_voice_common_save : R.string.settings_voice_common_add, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
        }
        return C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        String g;
        String str;
        String h;
        int i2 = 3;
        Object obj4 = OO.a;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj5 = this.P;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC7966v03.c((IW1) obj5, to, 8);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 24));
                }
                return c0589Fq2;
            case 1:
                AbstractC8693xv1 b = ((F61) obj2).b(((JQ) obj3).a);
                return ((K61) obj).o(b.N, b.O, I30.N, new C1(12, b, (C3822eS) obj5));
            case 2:
                return new A1(obj3, (C4181ft) obj5, (NR1) obj, 8);
            case 3:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC8324wR2.b((EnumC7733u5) obj5, to2, 0);
                }
                return c0589Fq2;
            case 4:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    C8515xD c8515xD = (C8515xD) ((AbstractC8856yZ2) obj5);
                    String valueOf = String.valueOf(c8515xD.a);
                    int i3 = c8515xD.b;
                    AbstractC5833mT2.h(p13.h(R.string.toolsui_chess_analysing, new Object[]{valueOf, String.valueOf(i3)}, to3), null, false, true, AbstractC0547Fg0.a0, null, to3, 27648, 38);
                    AbstractC5833mT2.k(i3 == 0 ? 0.0f : c8515xD.a / i3, 0, 6, 0L, to3, null);
                    AbstractC5833mT2.r(p13.g(R.string.toolsui_chess_stop, to3), C8429ws.b0, null, M03.s0(), AbstractC2018Tk0.s, false, to3, 24624, 36);
                }
                return c0589Fq2;
            case 5:
                TO to4 = (TO) obj2;
                ((Number) obj3).intValue();
                AbstractC6532pH abstractC6532pH = (AbstractC6532pH) obj5;
                boolean b2 = TX2.b(abstractC6532pH, C6282oH.a);
                if (b2) {
                    g = AT0.f(to4, -1705642997, R.string.toolsui_chess_right, to4, false);
                } else {
                    to4.b0(-1705641369);
                    Map map = AbstractC8032vH0.a;
                    C6032nH c6032nH = abstractC6532pH instanceof C6032nH ? (C6032nH) abstractC6532pH : null;
                    int i4 = c6032nH != null ? c6032nH.a : 0;
                    switch (i4 == 0 ? -1 : AbstractC7782uH0.a[AbstractC8195vw.C(i4)]) {
                        case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                        case 1:
                            i = R.string.toolsui_chess_wrong_illegal;
                            break;
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 2:
                            i = R.string.toolsui_chess_wrong_piece;
                            break;
                        case 3:
                            i = R.string.toolsui_chess_wrong_move;
                            break;
                        case 4:
                            i = R.string.toolsui_chess_wrong_check;
                            break;
                        case 5:
                            i = R.string.toolsui_chess_wrong_mate;
                            break;
                        case 6:
                            i = R.string.toolsui_chess_wrong_stalemate;
                            break;
                        case 7:
                            i = R.string.toolsui_chess_wrong_attacked;
                            break;
                        case 8:
                            i = R.string.toolsui_chess_wrong_square;
                            break;
                        case 9:
                            i = R.string.toolsui_chess_wrong_kind;
                            break;
                    }
                    g = p13.g(i, to4);
                    to4.r(false);
                }
                C6054nM1 b3 = AbstractC6304oM1.b(AbstractC0443Eg0.t1);
                InterfaceC0216Cb1 m = a.m(BX2.c(AbstractC0443Eg0.u1, b2 ? C0651Gg0.A : C0651Gg0.y, androidx.compose.foundation.a.b(LZ2.f(d.d(c9113zb1, 1.0f), b3), C0651Gg0.b, PO2.a), b3), 12);
                C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to4, 48);
                int i5 = to4.P;
                InterfaceC3431ct1 n = to4.n();
                InterfaceC0216Cb1 h2 = CP0.h(to4, m);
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
                YQ2.c(to4, JO.f, b4);
                YQ2.c(to4, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to4, i5, c6060nO);
                }
                YQ2.c(to4, JO.d, h2);
                AbstractC0699Gs0.a(b2 ? M03.q() : AbstractC7606tZ2.b(), null, null, b2 ? C0651Gg0.A : C0651Gg0.z, to4, 48, 4);
                AbstractC8216w03.a(to4, d.p(c9113zb1, 10));
                AbstractC2020Tk2.b(g, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to4, 0, 1572864, 65530);
                to4.r(true);
                return c0589Fq2;
            case 6:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC8582xT2.b(p13.h(R.string.toolsui_chess_level_auto, new Object[]{String.valueOf(((C5770mE) obj5).a)}, to5), (C6655pl2) to5.l(AbstractC2020Tk2.a), ((ZK) to5.l(AbstractC6072nR.a)).a, null, 0, 0L, to5, 0, 56);
                }
                return c0589Fq2;
            case 7:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    int i6 = 0;
                    for (Object obj6 : C6782qH.a) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            TK.s();
                            throw null;
                        }
                        C4280gH c4280gH = (C4280gH) obj6;
                        boolean contains = ((CD) obj5).p.g.contains(c4280gH.a);
                        to6.b0(-306732205);
                        boolean g2 = to6.g(c4280gH);
                        Object Q = to6.Q();
                        if (g2 || Q == obj4) {
                            Q = new C8461x(c4280gH, 12);
                            to6.l0(Q);
                        }
                        InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
                        to6.r(false);
                        AbstractC8582xT2.e(interfaceC0439Ef0, contains ? C1914Sk0.a(AbstractC2018Tk0.v, C0651Gg0.q, C0651Gg0.s, C0651Gg0.r, null, 120) : AbstractC2018Tk0.t, d.l(c9113zb1, AbstractC0443Eg0.A1), false, false, null, null, null, AbstractC1416Np2.o(1450304528, to6, new C6524pF(contains, i6)), to6, 100663680, 248);
                        i6 = i7;
                    }
                }
                return c0589Fq2;
            case 8:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    InterfaceC0216Cb1 m2 = a.m(c9113zb12, 16);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to7, 0);
                    int i8 = to7.P;
                    InterfaceC3431ct1 n2 = to7.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to7, m2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z = to7.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to7.f0();
                    if (to7.O) {
                        to7.m(c0995Jo02);
                    } else {
                        to7.o0();
                    }
                    C6060nO c6060nO2 = JO.f;
                    YQ2.c(to7, c6060nO2, a);
                    C6060nO c6060nO3 = JO.e;
                    YQ2.c(to7, c6060nO3, n2);
                    C6060nO c6060nO4 = JO.g;
                    if (to7.O || !TX2.b(to7.Q(), Integer.valueOf(i8))) {
                        AbstractC4244g8.n(i8, to7, i8, c6060nO4);
                    }
                    C6060nO c6060nO5 = JO.d;
                    YQ2.c(to7, c6060nO5, h3);
                    C8803yM1 b5 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to7, 48);
                    int i9 = to7.P;
                    InterfaceC3431ct1 n3 = to7.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to7, c9113zb12);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to7.f0();
                    if (to7.O) {
                        to7.m(c0995Jo02);
                    } else {
                        to7.o0();
                    }
                    YQ2.c(to7, c6060nO2, b5);
                    YQ2.c(to7, c6060nO3, n3);
                    if (to7.O || !TX2.b(to7.Q(), Integer.valueOf(i9))) {
                        AbstractC4244g8.n(i9, to7, i9, c6060nO4);
                    }
                    YQ2.c(to7, c6060nO5, h4);
                    T5 t5 = (T5) obj5;
                    AbstractC0699Gs0.a(AX2.a(), null, d.l(c9113zb12, 18), XZ2.b(t5.c), to7, 432, 0);
                    AbstractC8216w03.a(to7, d.l(c9113zb12, 8));
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(t5.a, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to7, 0, 0, 65530);
                    to7.r(true);
                    to7.b0(-1923366304);
                    if (!AbstractC2396Xa2.p(t5.d)) {
                        AbstractC8216w03.a(to7, d.f(c9113zb12, 6));
                        c1589Ph.a();
                        AbstractC2020Tk2.b(t5.d, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to7, 0, 0, 65530);
                    }
                    to7.r(false);
                    AbstractC8216w03.a(to7, d.f(c9113zb12, 4));
                    int i10 = t5.c;
                    int C = AbstractC8195vw.C(i10);
                    Integer valueOf2 = C != 0 ? C != 1 ? C != 3 ? C != 4 ? C != 5 ? null : Integer.valueOf(R.string.toolsui_code_st_cancelled) : Integer.valueOf(R.string.toolsui_code_st_failed) : Integer.valueOf(R.string.toolsui_code_st_finished) : Integer.valueOf(R.string.toolsui_code_st_running) : Integer.valueOf(R.string.toolsui_code_st_planning);
                    to7.b0(-1923353229);
                    String g3 = valueOf2 == null ? null : p13.g(valueOf2.intValue(), to7);
                    to7.r(false);
                    if (g3 == null) {
                        switch (i10) {
                            case 1:
                                g3 = "PLANNING";
                                break;
                            case 2:
                                g3 = "RUNNING";
                                break;
                            case 3:
                                g3 = "WAITING_CONFIRM";
                                break;
                            case 4:
                                g3 = "DONE";
                                break;
                            case 5:
                                g3 = "FAILED";
                                break;
                            case 6:
                                g3 = "CANCELLED";
                                break;
                            default:
                                throw null;
                        }
                    }
                    AbstractC2020Tk2.b(g3, null, XZ2.b(i10), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to7, 0, 0, 65530);
                    to7.b0(-1923342835);
                    List list = t5.b;
                    if (!list.isEmpty()) {
                        AbstractC8216w03.a(to7, d.f(c9113zb12, 10));
                        for (C8233w5 c8233w5 : SK.l0(list, 8)) {
                            String n4 = AbstractC8232w42.n(c8233w5.c);
                            int hashCode = n4.hashCode();
                            if (hashCode == -2026200673) {
                                if (n4.equals("RUNNING")) {
                                    str = "[>]";
                                }
                                str = "[ ]";
                            } else if (hashCode != 2104194) {
                                if (hashCode == 2066319421 && n4.equals("FAILED")) {
                                    str = "[!]";
                                }
                                str = "[ ]";
                            } else {
                                if (n4.equals("DONE")) {
                                    str = "[x]";
                                }
                                str = "[ ]";
                            }
                            StringBuilder i11 = AbstractC1815Rl1.i(str, "  ");
                            i11.append(c8233w5.b);
                            String sb = i11.toString();
                            C1589Ph.a.a();
                            AbstractC2020Tk2.b(sb, a.q(c9113zb12, 0.0f, 0.0f, 0.0f, 2, 7), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to7, 48, 0, 65528);
                        }
                    }
                    to7.r(false);
                    to7.r(true);
                }
                return c0589Fq2;
            case 9:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    String str2 = ((JP) obj5).b;
                    C6655pl2 C2 = C1779Rc1.C();
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(str2, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C2, to8, 0, 0, 65530);
                    String g4 = AT0.g(c9113zb1, X51.a, to8, R.string.shell_conn_code_copied, to8);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to8, 0, 0, 65530);
                }
                return c0589Fq2;
            case 10:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    C5879mf0 c5879mf0 = (C5879mf0) obj5;
                    String str3 = c5879mf0.a;
                    String str4 = c5879mf0.b;
                    if (AbstractC2396Xa2.p(str4)) {
                        str4 = c5879mf0.a;
                    }
                    AbstractC7574tR2.g(str3, str4, p13.g(R.string.toolsui_play_request_out, to9), C0651Gg0.h, 0L, to9, 0);
                }
                return c0589Fq2;
            case 11:
                InterfaceC6426or interfaceC6426or = (InterfaceC6426or) obj;
                TO to10 = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to10.g(interfaceC6426or) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to10.F()) {
                    to10.V();
                } else {
                    AbstractC0808Ht1.a((EnumC1463Ob1) obj5, interfaceC6426or.a(), to10, 0);
                }
                return c0589Fq2;
            case 12:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(((C5188ju0) obj5) != null ? R.string.settings_voice_common_save : R.string.settings_voice_common_add, to11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to11, 0, 0, 131070);
                }
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    AbstractC2020Tk2.b(p13.h(R.string.toolsui_leads_next_stage, new Object[]{p13.g(SG0.f((ZF0) obj5), to12)}, to12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 0, 0, 131070);
                }
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                TO to13 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to13.F()) {
                    to13.V();
                } else {
                    AbstractC5833mT2.g(p13.g(R.string.toolsui_plobby_kicker, to13), null, 0L, to13, 0);
                    EK0 ek0 = (EK0) obj5;
                    AbstractC5833mT2.h(p13.h(R.string.toolsui_plobby_count, new Object[]{String.valueOf(ek0.e), String.valueOf(ek0.c)}, to13), null, false, true, AbstractC0547Fg0.t, null, to13, 27648, 38);
                    if (ek0.f) {
                        h = AT0.f(to13, 503928361, R.string.toolsui_plobby_host_note, to13, false);
                    } else {
                        to13.b0(503930533);
                        String str5 = ek0.g;
                        if (AbstractC2396Xa2.p(str5)) {
                            str5 = "?";
                        }
                        h = p13.h(R.string.toolsui_plobby_wait_host, new Object[]{str5}, to13);
                        to13.r(false);
                    }
                    AbstractC5833mT2.h(h, null, false, false, null, null, to13, 0, 62);
                }
                return c0589Fq2;
            case 15:
                TO to14 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to14.F()) {
                    to14.V();
                } else {
                    String h5 = p13.h(R.string.toolsui_mkt_delete_named, new Object[]{((C8683xt) obj5).b}, to14);
                    C6655pl2 x = C1779Rc1.x();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h5, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to14, 0, 0, 65530);
                }
                return c0589Fq2;
            case 16:
                TO to15 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to15.F()) {
                    to15.V();
                } else {
                    C8803yM1 b6 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to15, 48);
                    int i12 = to15.P;
                    InterfaceC3431ct1 n5 = to15.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to15, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    if (!(to15.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to15.f0();
                    if (to15.O) {
                        to15.m(c0995Jo03);
                    } else {
                        to15.o0();
                    }
                    YQ2.c(to15, JO.f, b6);
                    YQ2.c(to15, JO.e, n5);
                    C6060nO c6060nO6 = JO.g;
                    if (to15.O || !TX2.b(to15.Q(), Integer.valueOf(i12))) {
                        AbstractC4244g8.n(i12, to15, i12, c6060nO6);
                    }
                    YQ2.c(to15, JO.d, h6);
                    C3730e5 c3730e5 = (C3730e5) ((AbstractC4232g5) obj5);
                    String format = WR0.c.format(new Date(c3730e5.a.o));
                    C7571tR c7571tR = c3730e5.a;
                    String q = WR0.q(c7571tR.d, to15);
                    String lowerCase = p13.g(WR0.o(c7571tR.c), to15).toLowerCase(Locale.ROOT);
                    String str6 = c7571tR.m;
                    String s = AbstractC2396Xa2.p(str6) ? "" : AbstractC5894mj.s(" · ", str6);
                    StringBuilder h7 = AbstractC8232w42.h(format, " · ", q, " ", lowerCase);
                    h7.append(s);
                    String sb2 = h7.toString();
                    C6655pl2 B = C1779Rc1.B();
                    C1589Ph c1589Ph3 = C1589Ph.a;
                    c1589Ph3.a();
                    long j = C1589Ph.c().q;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(sb2, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, B, to15, 0, 3120, 55288);
                    WR0.n(c7571tR.n, to15, 0);
                    to15.r(true);
                    AbstractC8216w03.a(to15, d.f(c9113zb1, X51.a));
                    String b7 = c7571tR.b();
                    C6655pl2 I2 = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    c1589Ph3.a();
                    AbstractC2020Tk2.b(b7, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, I2, to15, 0, 3120, 55290);
                    if (!c7571tR.c()) {
                        String g5 = p13.g(R.string.toolsui_mkt_idea_only, to15);
                        C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        c1589Ph3.a();
                        AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to15, 0, 0, 65530);
                    }
                }
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                return c(obj, obj2, obj3);
            case TYPE_SINT64_VALUE:
                TO to16 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to16.F()) {
                    to16.V();
                } else {
                    String f = ((C8970z12) obj5).k ? AT0.f(to16, -468290810, R.string.toolsui_home_set_pw, to16, false) : AT0.f(to16, -468288311, R.string.toolsui_home_change_pw, to16, false);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(f, null, C1589Ph.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to16, 0, 3456, 118778);
                }
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.valueOf(((C8741y7) obj5).u0(((Number) obj2).longValue(), (String) obj, ((Boolean) obj3).booleanValue()));
            case 20:
                return e(obj, obj2, obj3);
            case 21:
                TO to17 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to17.F()) {
                    to17.V();
                } else {
                    to17.b0(1687758366);
                    String str7 = ((C5137jh1) obj5).h;
                    if (AbstractC2396Xa2.p(str7)) {
                        str7 = p13.g(R.string.shell_common_open, to17);
                    }
                    to17.r(false);
                    C6655pl2 B2 = C1779Rc1.B();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(str7, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B2, to17, 0, 0, 65530);
                }
                return c0589Fq2;
            case 22:
                return f(obj, obj2, obj3);
            case 23:
                return h(obj, obj2, obj3);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return k(obj, obj2, obj3);
            case 25:
                return m(obj, obj2, obj3);
            case 26:
                return n(obj, obj2, obj3);
            case 27:
                return o(obj, obj2, obj3);
            case 28:
                return p(obj, obj2, obj3);
            default:
                TO to18 = (TO) obj2;
                ((Number) obj3).intValue();
                to18.b0(-1541271084);
                C3627df2 c3627df2 = (C3627df2) obj5;
                float f2 = c3627df2.b;
                C0793Hp2 c0793Hp2 = AbstractC6381of2.c;
                J92 a2 = AbstractC1881Sc.a(f2, c0793Hp2, null, to18, 0, 12);
                J92 a3 = AbstractC1881Sc.a(c3627df2.a, c0793Hp2, null, to18, 0, 12);
                InterfaceC0216Cb1 s2 = d.s(d.d((InterfaceC0216Cb1) obj, 1.0f), C7363sb1.U);
                boolean g6 = to18.g(a3);
                Object Q2 = to18.Q();
                if (g6 || Q2 == obj4) {
                    Q2 = new DX(a3, i2);
                    to18.l0(Q2);
                }
                InterfaceC0216Cb1 p = d.p(a.i(s2, (InterfaceC0543Ff0) Q2), ((LZ) a2.getValue()).N);
                to18.r(false);
                return p;
        }
    }
}
