package defpackage;

import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class TM extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public static final TM P = new TM(2, 0);
    public static final TM Q = new TM(2, 1);
    public static final TM R = new TM(2, 2);
    public static final TM S = new TM(2, 3);
    public static final TM T = new TM(2, 4);
    public static final TM U = new TM(2, 5);
    public static final TM V = new TM(2, 6);
    public static final TM W = new TM(2, 7);
    public static final TM X = new TM(2, 8);
    public static final TM Y = new TM(2, 9);
    public static final TM Z = new TM(2, 10);
    public static final TM a0 = new TM(2, 11);
    public static final TM b0 = new TM(2, 12);
    public static final TM c0 = new TM(2, 13);
    public static final TM d0 = new TM(2, 14);
    public static final TM e0 = new TM(2, 15);
    public static final TM f0 = new TM(2, 16);
    public static final TM g0 = new TM(2, 17);
    public static final TM h0 = new TM(2, 18);
    public static final TM i0 = new TM(2, 19);
    public static final TM j0 = new TM(2, 20);
    public static final TM k0 = new TM(2, 21);
    public static final TM l0 = new TM(2, 22);
    public static final TM m0 = new TM(2, 23);
    public static final TM n0 = new TM(2, 24);
    public static final TM o0 = new TM(2, 25);
    public static final TM p0 = new TM(2, 26);
    public static final TM q0 = new TM(2, 27);
    public static final TM r0 = new TM(2, 28);
    public static final TM s0 = new TM(2, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TM(int i, int i2) {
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
                    C1854Rv0 b = MN2.b();
                    String g = p13.g(R.string.settings_safety_common_edit, to);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(b, g, null, C1589Ph.c().q, to, 0, 4);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C1854Rv0 p02 = M03.p0();
                    String g2 = p13.g(R.string.settings_safety_docs_share, to2);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(p02, g2, null, C1589Ph.c().q, to2, 0, 4);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    C1854Rv0 E = M03.E();
                    String g3 = p13.g(R.string.settings_safety_common_delete, to3);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(E, g3, null, C1589Ph.c().k, to3, 0, 4);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_docs_rename_title, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_docs_delete_title, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_email_address_placeholder, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_email_password_placeholder, to7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_email_signature_placeholder, to8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_attempts_clear_title, to9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_attempts_clear_body, to10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to11.F()) {
                    to11.V();
                } else {
                    C1854Rv0 E2 = M03.E();
                    String g4 = p13.g(R.string.settings_safety_common_delete, to11);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(E2, g4, null, C1589Ph.c().q, to11, 0, 4);
                }
                return C0589Fq2.a;
            case 11:
                TO to12 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to12.F()) {
                    to12.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_flset_picker_title, to12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 12:
                TO to13 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to13.F()) {
                    to13.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_search, to13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to14.F()) {
                    to14.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_faces_consent_body, to14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to15.F()) {
                    to15.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_faces_wipe_title, to15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to15, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 15:
                TO to16 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to16.F()) {
                    to16.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_faces_wipe_body, to16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 16:
                TO to17 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to17.F()) {
                    to17.V();
                } else {
                    C1854Rv0 j02 = M03.j0();
                    String g5 = p13.g(R.string.settings_safety_faces_rescan, to17);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(j02, g5, null, C1589Ph.c().q, to17, 0, 4);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to18 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to18.F()) {
                    to18.V();
                } else {
                    C1854Rv0 E3 = M03.E();
                    String g6 = p13.g(R.string.settings_safety_common_remove, to18);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(E3, g6, null, C1589Ph.c().q, to18, 0, 4);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to19 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to19.F()) {
                    to19.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_faces_add_person, to19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to20 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to20.F()) {
                    to20.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_faces_name, to20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 20:
                TO to21 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to21.F()) {
                    to21.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_faces_consent_title, to21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to21, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 21:
                TO to22 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to22.F()) {
                    to22.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_play_remove, to22), null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.G, to22, 0, 1572864, 65530);
                }
                return C0589Fq2.a;
            case 22:
                TO to23 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to23.F()) {
                    to23.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_play_block, to23), null, C0651Gg0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.G, to23, 0, 1572864, 65530);
                }
                return C0589Fq2.a;
            case 23:
                TO to24 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to24.F()) {
                    to24.V();
                } else {
                    AbstractC2020Tk2.b("Download the voice pack now?", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to24, 6, 0, 131070);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to25 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to25.F()) {
                    to25.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_voice_images_name_hint, to25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to25, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 25:
                TO to26 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to26.F()) {
                    to26.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_voice_common_base_url_hint, to26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to26, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 26:
                TO to27 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to27.F()) {
                    to27.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_setup_key_placeholder, to27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to27, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 27:
                TO to28 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to28.F()) {
                    to28.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_leads_add_note, to28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to28, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 28:
                TO to29 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to29.F()) {
                    to29.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_leads_new, to29), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to29, 0, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                TO to30 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to30.F()) {
                    to30.V();
                } else {
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b("MAYAA-XXXX-XXXX-XXXX", null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to30, 6, 0, 131066);
                }
                return C0589Fq2.a;
        }
    }
}
