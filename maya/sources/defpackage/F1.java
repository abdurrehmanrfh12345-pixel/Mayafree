package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.draw.a;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class F1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public static final F1 P = new F1(3, 0);
    public static final F1 Q = new F1(3, 1);
    public static final F1 R = new F1(3, 2);
    public static final F1 S = new F1(3, 3);
    public static final F1 T = new F1(3, 4);
    public static final F1 U = new F1(3, 5);
    public static final F1 V = new F1(3, 6);
    public static final F1 W = new F1(3, 7);
    public static final F1 X = new F1(3, 8);
    public static final F1 Y = new F1(3, 9);
    public static final F1 Z = new F1(3, 10);
    public static final F1 a0 = new F1(3, 11);
    public static final F1 b0 = new F1(3, 12);
    public static final F1 c0 = new F1(3, 13);
    public static final F1 d0 = new F1(3, 14);
    public static final F1 e0 = new F1(3, 15);
    public static final F1 f0 = new F1(3, 16);
    public static final F1 g0 = new F1(3, 17);
    public static final F1 h0 = new F1(3, 18);
    public static final F1 i0 = new F1(3, 19);
    public static final F1 j0 = new F1(3, 20);
    public static final F1 k0 = new F1(3, 21);
    public static final F1 l0 = new F1(3, 22);
    public static final F1 m0 = new F1(3, 23);
    public static final F1 n0 = new F1(3, 24);
    public static final F1 o0 = new F1(3, 25);
    public static final F1 p0 = new F1(3, 26);
    public static final F1 q0 = new F1(3, 27);
    public static final F1 r0 = new F1(3, 28);
    public static final F1 s0 = new F1(3, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F1(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                K61 k61 = (K61) obj;
                long j = ((JQ) obj3).a;
                int T2 = k61.T(H1.a);
                int i = T2 * 2;
                AbstractC8693xv1 b = ((F61) obj2).b(I03.m(j, i, 0));
                return k61.o(b.N - i, b.O, I30.N, new E1(T2, 0, b));
            case 1:
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) obj;
                TO to = (TO) obj2;
                ((Number) obj3).intValue();
                to.b0(-2126899193);
                long j2 = ((C5405kl2) to.l(AbstractC5655ll2.a)).a;
                C9113zb1 c9113zb1 = C9113zb1.b;
                boolean f = to.f(j2);
                Object Q2 = to.Q();
                if (f || Q2 == OO.a) {
                    Q2 = new C0938Ja(0, j2);
                    to.l0(Q2);
                }
                InterfaceC0216Cb1 k = interfaceC0216Cb1.k(a.b(c9113zb1, (InterfaceC0543Ff0) Q2));
                to.r(false);
                return k;
            case 2:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g = p13.g(R.string.shell_common_contact_support, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 3:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to3, 48);
                    int i2 = to3.P;
                    InterfaceC3431ct1 n = to3.n();
                    InterfaceC0216Cb1 h = CP0.h(to3, c9113zb12);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to3.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo0);
                    } else {
                        to3.o0();
                    }
                    YQ2.c(to3, JO.f, b2);
                    YQ2.c(to3, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to3, i2, c6060nO);
                    }
                    YQ2.c(to3, JO.d, h);
                    C1854Rv0 o = VS2.o();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    float f2 = 18;
                    AbstractC0699Gs0.a(o, null, d.l(c9113zb12, f2), C1589Ph.c().m, to3, 432, 0);
                    String f3 = AbstractC6454oy.f(c9113zb12, X51.b, to3, R.string.a11y_banner_stopped, to3);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    long j3 = C1589Ph.c().p;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(f3, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to3, 0, 0, 65528);
                    C1854Rv0 w = M03.w();
                    c1589Ph.a();
                    AbstractC0699Gs0.a(w, null, d.l(c9113zb12, f2), C1589Ph.c().q, to3, 432, 0);
                    to3.r(true);
                }
                return C0589Fq2.a;
            case 4:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_ok, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 5:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_continue, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 6:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_cancel, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 7:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_adult_turn_on, to7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 8:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_cancel, to8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 9:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_adult_agree, to9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 10:
                TO to10 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to10.F()) {
                    to10.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_cancel, to10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 11:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_adult_confirm, to11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to11, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 12:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_cancel, to12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to13 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to13.F()) {
                    to13.V();
                } else {
                    AS2.d(0, to13);
                    AbstractC8216w03.a(to13, d.f(C9113zb1.b, 24));
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to14 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to14.F()) {
                    to14.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_card_yes, to14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 15:
                TO to15 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to15.F()) {
                    to15.V();
                } else {
                    String g2 = p13.g(R.string.settings_safety_applock_card_later, to15);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to15, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 16:
                TO to16 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to16.F()) {
                    to16.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_open, to16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to17 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to17.F()) {
                    to17.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_open, to17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to18 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to18.F()) {
                    to18.V();
                } else {
                    String g3 = p13.g(R.string.settings_safety_applock_forgot, to18);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to18, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to19 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to19.F()) {
                    to19.V();
                } else {
                    String g4 = p13.g(R.string.settings_safety_common_cancel, to19);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 20:
                TO to20 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to20.F()) {
                    to20.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_use_maya_pin, to20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 21:
                TO to21 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to21.F()) {
                    to21.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_upgrade, to21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to21, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 22:
                TO to22 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to22.F()) {
                    to22.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_turn_on, to22), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to22, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 23:
                TO to23 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to23.F()) {
                    to23.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_start, to23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to23, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to24 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to24.F()) {
                    to24.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_ok, to24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to24, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 25:
                TO to25 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to25.F()) {
                    to25.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_cancel, to25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to25, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 26:
                TO to26 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to26.F()) {
                    to26.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_lock_now, to26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to26, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 27:
                TO to27 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to27.F()) {
                    to27.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_change_pin, to27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to27, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 28:
                TO to28 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to28.F()) {
                    to28.V();
                } else {
                    String g5 = p13.g(R.string.settings_safety_applock_done_protected, to28);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to28, 0, 0, 65530);
                    String g6 = AT0.g(C9113zb1.b, 8, to28, R.string.settings_safety_applock_done_not, to28);
                    C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to28, 0, 0, 65530);
                }
                return C0589Fq2.a;
            default:
                TO to29 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to29.F()) {
                    to29.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_allow_mic, to29), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to29, 0, 0, 131070);
                }
                return C0589Fq2.a;
        }
    }
}
