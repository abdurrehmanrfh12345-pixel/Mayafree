package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class SN extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public static final SN P = new SN(2, 0);
    public static final SN Q = new SN(2, 1);
    public static final SN R = new SN(2, 2);
    public static final SN S = new SN(2, 3);
    public static final SN T = new SN(2, 4);
    public static final SN U = new SN(2, 5);
    public static final SN V = new SN(2, 6);
    public static final SN W = new SN(2, 7);
    public static final SN X = new SN(2, 8);
    public static final SN Y = new SN(2, 9);
    public static final SN Z = new SN(2, 10);
    public static final SN a0 = new SN(2, 11);
    public static final SN b0 = new SN(2, 12);
    public static final SN c0 = new SN(2, 13);
    public static final SN d0 = new SN(2, 14);
    public static final SN e0 = new SN(2, 15);
    public static final SN f0 = new SN(2, 16);
    public static final SN g0 = new SN(2, 17);
    public static final SN h0 = new SN(2, 18);
    public static final SN i0 = new SN(2, 19);
    public static final SN j0 = new SN(2, 20);
    public static final SN k0 = new SN(2, 21);
    public static final SN l0 = new SN(2, 22);
    public static final SN m0 = new SN(2, 23);
    public static final SN n0 = new SN(2, 24);
    public static final SN o0 = new SN(2, 25);
    public static final SN p0 = new SN(2, 26);
    public static final SN q0 = new SN(2, 27);
    public static final SN r0 = new SN(2, 28);
    public static final SN s0 = new SN(2, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SN(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_personal_phone_hint, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_personal_music_song_hint, to2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC2020Tk2.b("@yourchannel", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 6, 0, 131070);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_maya_name_hint, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_sites_address, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_sites_offline_q, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    C1854Rv0 C = M03.C();
                    String g = p13.g(R.string.toolsui_sites_copy_link, to7);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(C, g, d.l(C9113zb1.b, 18), C1589Ph.c().p, to7, 384, 0);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    C1854Rv0 p02 = M03.p0();
                    String g2 = p13.g(R.string.toolsui_sites_share_link, to8);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(p02, g2, d.l(C9113zb1.b, 18), C1589Ph.c().p, to8, 384, 0);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    C1854Rv0 E = M03.E();
                    String g3 = p13.g(R.string.toolsui_sites_take_offline, to9);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(E, g3, d.l(C9113zb1.b, 18), C1589Ph.c().k, to9, 384, 0);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_sites_delete_entries_q, to10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to11.F()) {
                    to11.V();
                } else {
                    String g4 = p13.g(R.string.toolsui_sites_checking_plan, to11);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to11, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 11:
                TO to12 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to12.F()) {
                    to12.V();
                } else {
                    String g5 = p13.g(R.string.toolsui_sites_licence_needed, to12);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to12, 0, 0, 65530);
                    String g6 = AT0.g(C9113zb1.b, 4, to12, R.string.toolsui_sites_licence_body, to12);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to12, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 12:
                TO to13 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to13.F()) {
                    to13.V();
                } else {
                    LR2.b(48, to13, null, true);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to14.F()) {
                    to14.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_social_handle_placeholder, to14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to15.F()) {
                    to15.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_social_tone_placeholder, to15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to15, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 15:
                TO to16 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to16.F()) {
                    to16.V();
                } else {
                    AbstractC2020Tk2.b("08:00", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 6, 0, 131070);
                }
                return C0589Fq2.a;
            case 16:
                TO to17 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to17.F()) {
                    to17.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_sos_priority_label, to17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to18 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to18.F()) {
                    to18.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_sos_name_placeholder, to18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to18, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to19 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to19.F()) {
                    to19.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_sos_phone_placeholder, to19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to20 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to20.F()) {
                    to20.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_voice_subagents_delete_title, to20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 20:
                TO to21 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to21.F()) {
                    to21.V();
                } else {
                    C1854Rv0 b = MN2.b();
                    String g7 = p13.g(R.string.settings_voice_subagents_edit_provider, to21);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(b, g7, d.l(C9113zb1.b, 18), C1589Ph.c().p, to21, 384, 0);
                }
                return C0589Fq2.a;
            case 21:
                TO to22 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to22.F()) {
                    to22.V();
                } else {
                    C1854Rv0 E2 = M03.E();
                    String g8 = p13.g(R.string.settings_voice_subagents_delete_provider, to22);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(E2, g8, d.l(C9113zb1.b, 18), C1589Ph.c().k, to22, 384, 0);
                }
                return C0589Fq2.a;
            case 22:
                TO to23 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to23.F()) {
                    to23.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_voice_subagents_tag_hint, to23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to23, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 23:
                TO to24 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to24.F()) {
                    to24.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_voice_common_base_url_hint, to24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to24, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to25 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to25.F()) {
                    to25.V();
                }
                return C0589Fq2.a;
            case 25:
                TO to26 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to26.F()) {
                    to26.V();
                } else {
                    MJ2.a(0.0f, 0, 7, 0L, to26, null);
                }
                return C0589Fq2.a;
            case 26:
                TO to27 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to27.F()) {
                    to27.V();
                } else {
                    MJ2.a(0.0f, 0, 7, 0L, to27, null);
                }
                return C0589Fq2.a;
            case 27:
                TO to28 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to28.F()) {
                    to28.V();
                } else {
                    MJ2.a(0.0f, 0, 7, 0L, to28, null);
                }
                return C0589Fq2.a;
            case 28:
                TO to29 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to29.F()) {
                    to29.V();
                } else {
                    String g9 = p13.g(R.string.shell_agents_pick_auto, to29);
                    C6655pl2 M = C7562tO2.M(16.0f, C3370ce0.W, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g9, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, M, to29, 0, 0, 65530);
                }
                return C0589Fq2.a;
            default:
                TO to30 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to30.F()) {
                    to30.V();
                } else {
                    AbstractC2020Tk2.b("https://api.example.com/v1", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to30, 6, 0, 131070);
                }
                return C0589Fq2.a;
        }
    }
}
