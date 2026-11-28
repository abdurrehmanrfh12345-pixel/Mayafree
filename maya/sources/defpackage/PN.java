package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class PN extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public static final PN P = new PN(3, 0);
    public static final PN Q = new PN(3, 1);
    public static final PN R = new PN(3, 2);
    public static final PN S = new PN(3, 3);
    public static final PN T = new PN(3, 4);
    public static final PN U = new PN(3, 5);
    public static final PN V = new PN(3, 6);
    public static final PN W = new PN(3, 7);
    public static final PN X = new PN(3, 8);
    public static final PN Y = new PN(3, 9);
    public static final PN Z = new PN(3, 10);
    public static final PN a0 = new PN(3, 11);
    public static final PN b0 = new PN(3, 12);
    public static final PN c0 = new PN(3, 13);
    public static final PN d0 = new PN(3, 14);
    public static final PN e0 = new PN(3, 15);
    public static final PN f0 = new PN(3, 16);
    public static final PN g0 = new PN(3, 17);
    public static final PN h0 = new PN(3, 18);
    public static final PN i0 = new PN(3, 19);
    public static final PN j0 = new PN(3, 20);
    public static final PN k0 = new PN(3, 21);
    public static final PN l0 = new PN(3, 22);
    public static final PN m0 = new PN(3, 23);
    public static final PN n0 = new PN(3, 24);
    public static final PN o0 = new PN(3, 25);
    public static final PN p0 = new PN(3, 26);
    public static final PN q0 = new PN(3, 27);
    public static final PN r0 = new PN(3, 28);
    public static final PN s0 = new PN(3, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PN(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j;
        long j2;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    String g = p13.g(R.string.settings_safety_common_retry, to);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g2 = p13.g(R.string.toolsui_common_cancel, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_close, to3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_selfie_done, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_selfie_retry, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_close, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_capture_allow_camera, to7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    String g3 = p13.g(R.string.settings_safety_capture_open_phone_settings, to8);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    String g4 = p13.g(R.string.toolsui_common_cancel, to9);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to10.F()) {
                    to10.V();
                } else {
                    String g5 = p13.g(R.string.settings_safety_common_retry, to10);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_search_retry, to11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to11, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 11:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    String g6 = p13.g(R.string.settings_core_search_ask_footer, to12);
                    C6655pl2 M = JZ2.i() ? C7562tO2.M(13.0f, C3370ce0.U, 0.0f) : C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    if (JZ2.i()) {
                        j = AbstractC2772aG.a();
                    } else {
                        C1589Ph.a.a();
                        j = C1589Ph.c().k;
                    }
                    AbstractC2020Tk2.b(g6, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, M, to12, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 12:
                TO to13 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to13.F()) {
                    to13.V();
                } else {
                    String g7 = p13.g(R.string.settings_core_search_clear_recent, to13);
                    if (JZ2.i()) {
                        j2 = AbstractC2772aG.a();
                    } else {
                        C1589Ph.a.a();
                        j2 = C1589Ph.c().k;
                    }
                    AbstractC2020Tk2.b(g7, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to14.F()) {
                    to14.V();
                } else {
                    C1854Rv0 Z2 = M03.Z();
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC0699Gs0.a(Z2, null, d.l(c9113zb1, 18), 0L, to14, 432, 8);
                    AbstractC2020Tk2.b(AbstractC6454oy.f(c9113zb1, 8, to14, R.string.settings_core_search_ask_maya, to14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to15.F()) {
                    to15.V();
                } else {
                    String g8 = p13.g(R.string.settings_core_personal_key_get, to15);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g8, null, C1589Ph.c().l, 0L, null, C3370ce0.S, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to15, 196608, 0, 131034);
                }
                return C0589Fq2.a;
            case 15:
                TO to16 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to16.F()) {
                    to16.V();
                } else {
                    String g9 = p13.g(R.string.settings_core_personal_key_guide, to16);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g9, null, C1589Ph.c().l, 0L, null, C3370ce0.S, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 196608, 0, 131034);
                }
                return C0589Fq2.a;
            case 16:
                TO to17 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to17.F()) {
                    to17.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_maya_secret_open, to17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to18 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to18.F()) {
                    to18.V();
                } else {
                    String g10 = p13.g(R.string.shell_setup_already_added, to18);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g10, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I, to18, 0, 0, 65018);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to19 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to19.F()) {
                    to19.V();
                } else {
                    String g11 = p13.g(R.string.shell_setup_skip, to19);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g11, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I2, to19, 0, 0, 65018);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to20 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to20.F()) {
                    to20.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_open, to20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 20:
                TO to21 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to21.F()) {
                    to21.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_sites_publish, to21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to21, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 21:
                TO to22 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to22.F()) {
                    to22.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_cancel, to22), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to22, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 22:
                TO to23 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to23.F()) {
                    to23.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_cancel, to23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to23, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 23:
                TO to24 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to24.F()) {
                    to24.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_sites_add_time, to24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to24, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to25 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to25.F()) {
                    to25.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_open, to25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to25, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 25:
                TO to26 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to26.F()) {
                    to26.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_sites_entries_btn, to26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to26, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 26:
                TO to27 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to27.F()) {
                    to27.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_sites_copy_link, to27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to27, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 27:
                TO to28 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to28.F()) {
                    to28.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_close, to28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to28, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 28:
                TO to29 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to29.F()) {
                    to29.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_back, to29), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to29, 0, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                TO to30 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to30.F()) {
                    to30.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_try_again, to30), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to30, 0, 0, 131070);
                }
                return C0589Fq2.a;
        }
    }
}
