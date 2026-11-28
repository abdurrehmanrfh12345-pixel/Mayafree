package defpackage;

import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class VN extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public static final VN P = new VN(3, 0);
    public static final VN Q = new VN(3, 1);
    public static final VN R = new VN(3, 2);
    public static final VN S = new VN(3, 3);
    public static final VN T = new VN(3, 4);
    public static final VN U = new VN(3, 5);
    public static final VN V = new VN(3, 6);
    public static final VN W = new VN(3, 7);
    public static final VN X = new VN(3, 8);
    public static final VN Y = new VN(3, 9);
    public static final VN Z = new VN(3, 10);
    public static final VN a0 = new VN(3, 11);
    public static final VN b0 = new VN(3, 12);
    public static final VN c0 = new VN(3, 13);
    public static final VN d0 = new VN(3, 14);
    public static final VN e0 = new VN(3, 15);
    public static final VN f0 = new VN(3, 16);
    public static final VN g0 = new VN(3, 17);
    public static final VN h0 = new VN(3, 18);
    public static final VN i0 = new VN(3, 19);
    public static final VN j0 = new VN(3, 20);
    public static final VN k0 = new VN(3, 21);
    public static final VN l0 = new VN(3, 22);
    public static final VN m0 = new VN(3, 23);
    public static final VN n0 = new VN(3, 24);
    public static final VN o0 = new VN(3, 25);
    public static final VN p0 = new VN(3, 26);
    public static final VN q0 = new VN(3, 27);
    public static final VN r0 = new VN(3, 28);
    public static final VN s0 = new VN(3, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VN(int i, int i2) {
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
                    String g = p13.g(R.string.toolsui_sites_delete_all_in, to);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_cancel, to2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_sites_see_plan, to3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_ok, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_try_again, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_try_again, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_try_again, to7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC5833mT2.h(p13.g(R.string.toolsui_snakes_title, to8), null, false, true, AbstractC0547Fg0.t, null, to8, 27648, 38);
                    AbstractC5833mT2.h(p13.g(R.string.toolsui_proom_unknown_game, to8), null, false, false, null, null, to8, 0, 62);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_social_time_set, to9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to10.F()) {
                    to10.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_social_scheduled_clear, to10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC5106jZ2.a(p13.g(R.string.settings_safety_social_uses_callout, to11), null, EnumC2685Zv.N, to11, 384, 2);
                }
                return C0589Fq2.a;
            case 11:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    String g2 = p13.g(R.string.settings_safety_sos_from_contacts, to12);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().k, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 196608, 0, 131034);
                }
                return C0589Fq2.a;
            case 12:
                TO to13 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to13.F()) {
                    to13.V();
                } else {
                    String g3 = p13.g(R.string.settings_safety_sos_type_manually, to13);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to14.F()) {
                    to14.V();
                } else {
                    String g4 = p13.g(R.string.settings_safety_common_edit, to14);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to15.F()) {
                    to15.V();
                } else {
                    String g5 = p13.g(R.string.settings_safety_common_remove, to15);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to15, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 15:
                TO to16 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to16.F()) {
                    to16.V();
                } else {
                    String g6 = p13.g(R.string.settings_safety_common_save, to16);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().k, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 196608, 0, 131034);
                }
                return C0589Fq2.a;
            case 16:
                TO to17 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to17.F()) {
                    to17.V();
                } else {
                    String g7 = p13.g(R.string.settings_safety_common_cancel, to17);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g7, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to18 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to18.F()) {
                    to18.V();
                } else {
                    String g8 = p13.g(R.string.settings_safety_sos_pick_from_contacts, to18);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g8, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to18, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to19 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to19.F()) {
                    to19.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_voice_subagents_add, to19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to20 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to20.F()) {
                    to20.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_voice_common_delete, to20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 20:
                TO to21 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to21.F()) {
                    to21.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_voice_common_cancel, to21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to21, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 21:
                TO to22 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to22.F()) {
                    to22.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_voice_common_cancel, to22), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to22, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 22:
                TO to23 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to23.F()) {
                    to23.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_history, to23), a.o(C9113zb1.b, 0.0f, 8, 1), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.D, AbstractC1280Mh2.f, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to23, 48, 0, 65532);
                }
                return C0589Fq2.a;
            case 23:
                TO to24 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to24.F()) {
                    to24.V();
                } else {
                    AbstractC1073Kh2.f(0, to24, p13.g(R.string.toolsui_term_no_log, to24));
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to25 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to25.F()) {
                    to25.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_get_termux, to25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to25, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 25:
                TO to26 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to26.F()) {
                    to26.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_get_cancel, to26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to26, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 26:
                TO to27 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to27.F()) {
                    to27.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_get_cancel, to27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to27, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 27:
                TO to28 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to28.F()) {
                    to28.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_get_retry, to28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to28, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 28:
                TO to29 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to29.F()) {
                    to29.V();
                } else {
                    String g9 = p13.g(R.string.shell_comp_update_website, to29);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g9, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to29, 0, 0, 65530);
                }
                return C0589Fq2.a;
            default:
                TO to30 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to30.F()) {
                    to30.V();
                } else {
                    String g10 = p13.g(R.string.shell_common_cancel, to30);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g10, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to30, 0, 0, 65530);
                }
                return C0589Fq2.a;
        }
    }
}
