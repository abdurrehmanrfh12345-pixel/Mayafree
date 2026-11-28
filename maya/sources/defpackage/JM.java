package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class JM extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public static final JM P = new JM(3, 0);
    public static final JM Q = new JM(3, 1);
    public static final JM R = new JM(3, 2);
    public static final JM S = new JM(3, 3);
    public static final JM T = new JM(3, 4);
    public static final JM U = new JM(3, 5);
    public static final JM V = new JM(3, 6);
    public static final JM W = new JM(3, 7);
    public static final JM X = new JM(3, 8);
    public static final JM Y = new JM(3, 9);
    public static final JM Z = new JM(3, 10);
    public static final JM a0 = new JM(3, 11);
    public static final JM b0 = new JM(3, 12);
    public static final JM c0 = new JM(3, 13);
    public static final JM d0 = new JM(3, 14);
    public static final JM e0 = new JM(3, 15);
    public static final JM f0 = new JM(3, 16);
    public static final JM g0 = new JM(3, 17);
    public static final JM h0 = new JM(3, 18);
    public static final JM i0 = new JM(3, 19);
    public static final JM j0 = new JM(3, 20);
    public static final JM k0 = new JM(3, 21);
    public static final JM l0 = new JM(3, 22);
    public static final JM m0 = new JM(3, 23);
    public static final JM n0 = new JM(3, 24);
    public static final JM o0 = new JM(3, 25);
    public static final JM p0 = new JM(3, 26);
    public static final JM q0 = new JM(3, 27);
    public static final JM r0 = new JM(3, 28);
    public static final JM s0 = new JM(3, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ JM(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C1854Rv0 l = M03.l();
                    long j = C0651Gg0.i;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC0699Gs0.a(l, null, d.l(c9113zb1, 18), j, to, 432, 0);
                    AbstractC2020Tk2.b(AbstractC6454oy.f(c9113zb1, 6, to, R.string.toolsui_chess_back_lessons, to), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.Z, to, 0, 1572864, 65530);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    InterfaceC0216Cb1 m = a.m(c9113zb12, 20);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, m);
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
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to2, i, c6060nO);
                    }
                    YQ2.c(to2, JO.d, h);
                    String g = p13.g(R.string.toolsui_code_chat_empty_title, to2);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to2, 0, 0, 65530);
                    String g2 = AT0.g(c9113zb12, 6, to2, R.string.toolsui_code_chat_empty_body, to2);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                    to2.r(true);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    InterfaceC0216Cb1 q = a.q(d.d(c9113zb13, 1.0f), 0.0f, 40, 0.0f, 0.0f, 13);
                    I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                    int i2 = to3.P;
                    InterfaceC3431ct1 n2 = to3.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to3, q);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z = to3.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo02);
                    } else {
                        to3.o0();
                    }
                    C6060nO c6060nO2 = JO.f;
                    YQ2.c(to3, c6060nO2, e);
                    C6060nO c6060nO3 = JO.e;
                    YQ2.c(to3, c6060nO3, n2);
                    C6060nO c6060nO4 = JO.g;
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to3, i2, c6060nO4);
                    }
                    C6060nO c6060nO5 = JO.d;
                    YQ2.c(to3, c6060nO5, h2);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to3, 48);
                    int i3 = to3.P;
                    InterfaceC3431ct1 n3 = to3.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to3, c9113zb13);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo02);
                    } else {
                        to3.o0();
                    }
                    YQ2.c(to3, c6060nO2, a2);
                    YQ2.c(to3, c6060nO3, n3);
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to3, i3, c6060nO4);
                    }
                    YQ2.c(to3, c6060nO5, h3);
                    C1854Rv0 z2 = M03.z();
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC0699Gs0.a(z2, null, d.l(c9113zb13, 28), C1589Ph.c().r, to3, 432, 0);
                    String g3 = AT0.g(c9113zb13, X51.c, to3, R.string.toolsui_code_chat_hint, to3);
                    C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I, to3, 0, 0, 65018);
                    to3.r(true);
                    to3.r(true);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_delete, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_cancel, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_open, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_code_export, to7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_code_change_folder, to8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_code_reset, to9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to10.F()) {
                    to10.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_save, to10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_cancel, to11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to11, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 11:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    String g4 = p13.g(R.string.settings_safety_common_cancel, to12);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 12:
                TO to13 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to13.F()) {
                    to13.V();
                } else {
                    String g5 = p13.g(R.string.settings_safety_contacts_allow_access, to13);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().k, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 196608, 0, 131034);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to14.F()) {
                    to14.V();
                } else {
                    String g6 = p13.g(R.string.settings_safety_contacts_use_system, to14);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to15.F()) {
                    to15.V();
                } else {
                    String g7 = p13.g(R.string.settings_safety_contacts_use_system_instead, to15);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g7, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to15, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 15:
                ((Number) obj3).intValue();
                return C0589Fq2.a;
            case 16:
                TO to16 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to16.F()) {
                    to16.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_save, to16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to17 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to17.F()) {
                    to17.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_cancel, to17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to18 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to18.F()) {
                    to18.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_delete, to18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to18, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to19 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to19.F()) {
                    to19.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_cancel, to19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 20:
                TO to20 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to20.F()) {
                    to20.V();
                } else {
                    String g8 = p13.g(R.string.settings_safety_attempts_empty_title, to20);
                    C6655pl2 z3 = C1779Rc1.z();
                    C1589Ph c1589Ph3 = C1589Ph.a;
                    c1589Ph3.a();
                    AbstractC2020Tk2.b(g8, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z3, to20, 0, 0, 65530);
                    String g9 = p13.g(R.string.settings_safety_attempts_empty_body, to20);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph3.a();
                    AbstractC2020Tk2.b(g9, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to20, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 21:
                TO to21 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to21.F()) {
                    to21.V();
                } else {
                    String g10 = p13.g(R.string.settings_safety_attempts_delete_all, to21);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g10, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to21, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 22:
                TO to22 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to22.F()) {
                    to22.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_close, to22), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to22, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 23:
                TO to23 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to23.F()) {
                    to23.V();
                } else {
                    String g11 = p13.g(R.string.settings_safety_common_delete, to23);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g11, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to23, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to24 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to24.F()) {
                    to24.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_cancel, to24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to24, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 25:
                TO to25 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to25.F()) {
                    to25.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_capture_allow_camera, to25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to25, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 26:
                TO to26 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to26.F()) {
                    to26.V();
                } else {
                    String g12 = p13.g(R.string.settings_safety_capture_download, to26);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g12, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to26, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 27:
                TO to27 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to27.F()) {
                    to27.V();
                } else {
                    String g13 = p13.g(R.string.settings_safety_common_cancel, to27);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g13, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to27, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 28:
                TO to28 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to28.F()) {
                    to28.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_faces_consent_agree, to28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to28, 0, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                TO to29 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to29.F()) {
                    to29.V();
                } else {
                    String g14 = p13.g(R.string.settings_safety_common_cancel, to29);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g14, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to29, 0, 0, 131066);
                }
                return C0589Fq2.a;
        }
    }
}
