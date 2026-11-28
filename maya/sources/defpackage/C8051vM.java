package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Iterator;

/* renamed from: vM, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8051vM extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public static final C8051vM P = new C8051vM(3, 0);
    public static final C8051vM Q = new C8051vM(3, 1);
    public static final C8051vM R = new C8051vM(3, 2);
    public static final C8051vM S = new C8051vM(3, 3);
    public static final C8051vM T = new C8051vM(3, 4);
    public static final C8051vM U = new C8051vM(3, 5);
    public static final C8051vM V = new C8051vM(3, 6);
    public static final C8051vM W = new C8051vM(3, 7);
    public static final C8051vM X = new C8051vM(3, 8);
    public static final C8051vM Y = new C8051vM(3, 9);
    public static final C8051vM Z = new C8051vM(3, 10);
    public static final C8051vM a0 = new C8051vM(3, 11);
    public static final C8051vM b0 = new C8051vM(3, 12);
    public static final C8051vM c0 = new C8051vM(3, 13);
    public static final C8051vM d0 = new C8051vM(3, 14);
    public static final C8051vM e0 = new C8051vM(3, 15);
    public static final C8051vM f0 = new C8051vM(3, 16);
    public static final C8051vM g0 = new C8051vM(3, 17);
    public static final C8051vM h0 = new C8051vM(3, 18);
    public static final C8051vM i0 = new C8051vM(3, 19);
    public static final C8051vM j0 = new C8051vM(3, 20);
    public static final C8051vM k0 = new C8051vM(3, 21);
    public static final C8051vM l0 = new C8051vM(3, 22);
    public static final C8051vM m0 = new C8051vM(3, 23);
    public static final C8051vM n0 = new C8051vM(3, 24);
    public static final C8051vM o0 = new C8051vM(3, 25);
    public static final C8051vM p0 = new C8051vM(3, 26);
    public static final C8051vM q0 = new C8051vM(3, 27);
    public static final C8051vM r0 = new C8051vM(3, 28);
    public static final C8051vM s0 = new C8051vM(3, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8051vM(int i, int i2) {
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
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_next, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g = p13.g(R.string.shell_assistant_nudge_skip, to2);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_autoreply_turn_on, to3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_cancel, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    String g2 = p13.g(R.string.settings_voice_awareness_dump, to5);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to5, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    String g3 = p13.g(R.string.settings_safety_backup_share, to6);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    Iterator it = TK.m(p13.g(R.string.settings_core_battery_line_guardian, to7), p13.g(R.string.settings_core_battery_line_screen, to7), p13.g(R.string.settings_core_battery_line_orb, to7), p13.g(R.string.settings_core_battery_line_wake, to7)).iterator();
                    while (it.hasNext()) {
                        String s = AbstractC5894mj.s("•  ", (String) it.next());
                        C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(s, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to7, 0, 0, 65530);
                        AbstractC8216w03.a(to7, d.f(C9113zb1.b, 6));
                    }
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    String g4 = p13.g(R.string.toolsui_home_open_settings, to8);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    String g5 = p13.g(R.string.toolsui_home_allow, to9);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to10.F()) {
                    to10.V();
                } else {
                    String g6 = p13.g(R.string.toolsui_home_turn_on, to10);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    String g7 = p13.g(R.string.toolsui_home_search_again, to11);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g7, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to11, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 11:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    String g8 = p13.g(R.string.toolsui_common_back, to12);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g8, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 12:
                TO to13 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to13.F()) {
                    to13.V();
                } else {
                    String g9 = p13.g(R.string.toolsui_common_close, to13);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g9, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to14.F()) {
                    to14.V();
                } else {
                    String g10 = p13.g(R.string.toolsui_common_ok, to14);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g10, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to15.F()) {
                    to15.V();
                } else {
                    String g11 = p13.g(R.string.toolsui_common_save, to15);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g11, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to15, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 15:
                TO to16 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to16.F()) {
                    to16.V();
                } else {
                    String g12 = p13.g(R.string.toolsui_common_cancel, to16);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g12, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 16:
                TO to17 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to17.F()) {
                    to17.V();
                } else {
                    String g13 = p13.g(R.string.toolsui_home_set_pw, to17);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g13, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to18 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to18.F()) {
                    to18.V();
                } else {
                    String g14 = p13.g(R.string.toolsui_home_send_id, to18);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g14, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to18, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to19 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to19.F()) {
                    to19.V();
                } else {
                    String g15 = p13.g(R.string.toolsui_common_close, to19);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g15, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to20 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to20.F()) {
                    to20.V();
                } else {
                    String g16 = p13.g(R.string.toolsui_home_copy_id, to20);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g16, null, C1589Ph.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 20:
                TO to21 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to21.F()) {
                    to21.V();
                } else {
                    String g17 = p13.g(R.string.toolsui_common_cancel, to21);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g17, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to21, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 21:
                TO to22 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to22.F()) {
                    to22.V();
                } else {
                    String g18 = p13.g(R.string.toolsui_common_add, to22);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g18, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to22, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 22:
                TO to23 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to23.F()) {
                    to23.V();
                } else {
                    String g19 = p13.g(R.string.toolsui_common_cancel, to23);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g19, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to23, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 23:
                TO to24 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to24.F()) {
                    to24.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_browser_edit_cancel, to24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to24, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to25 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to25.F()) {
                    to25.V();
                } else {
                    String g20 = p13.g(R.string.toolsui_browser_yes_clear, to25);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g20, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to25, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 25:
                TO to26 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to26.F()) {
                    to26.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_browser_edit_cancel, to26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to26, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 26:
                TO to27 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to27.F()) {
                    to27.V();
                }
                return C0589Fq2.a;
            case 27:
                TO to28 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to28.F()) {
                    to28.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 q = a.q(d.d(c9113zb1, 1.0f), 0.0f, 40, 0.0f, 0.0f, 13);
                    I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                    int i = to28.P;
                    InterfaceC3431ct1 n = to28.n();
                    InterfaceC0216Cb1 h = CP0.h(to28, q);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z = to28.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to28.f0();
                    if (to28.O) {
                        to28.m(c0995Jo0);
                    } else {
                        to28.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to28, c6060nO, e);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to28, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to28.O || !TX2.b(to28.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to28, i, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to28, c6060nO4, h);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to28, 48);
                    int i2 = to28.P;
                    InterfaceC3431ct1 n2 = to28.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to28, c9113zb1);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to28.f0();
                    if (to28.O) {
                        to28.m(c0995Jo0);
                    } else {
                        to28.o0();
                    }
                    YQ2.c(to28, c6060nO, a);
                    YQ2.c(to28, c6060nO2, n2);
                    if (to28.O || !TX2.b(to28.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to28, i2, c6060nO3);
                    }
                    YQ2.c(to28, c6060nO4, h2);
                    C1854Rv0 p = M03.p();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC0699Gs0.a(p, null, d.l(c9113zb1, 28), C1589Ph.c().r, to28, 432, 0);
                    String g21 = AT0.g(c9113zb1, X51.c, to28, R.string.shell_chat_empty, to28);
                    C6655pl2 I3 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g21, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I3, to28, 0, 0, 65018);
                    to28.r(true);
                    to28.r(true);
                }
                return C0589Fq2.a;
            case 28:
                TO to29 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to29.F()) {
                    to29.V();
                } else {
                    String g22 = p13.g(R.string.shell_chat_clear_confirm, to29);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g22, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to29, 0, 0, 131066);
                }
                return C0589Fq2.a;
            default:
                TO to30 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to30.F()) {
                    to30.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_common_cancel, to30), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to30, 0, 0, 131070);
                }
                return C0589Fq2.a;
        }
    }
}
