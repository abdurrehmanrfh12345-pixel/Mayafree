package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class DM extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public static final DM P = new DM(2, 0);
    public static final DM Q = new DM(2, 1);
    public static final DM R = new DM(2, 2);
    public static final DM S = new DM(2, 3);
    public static final DM T = new DM(2, 4);
    public static final DM U = new DM(2, 5);
    public static final DM V = new DM(2, 6);
    public static final DM W = new DM(2, 7);
    public static final DM X = new DM(2, 8);
    public static final DM Y = new DM(2, 9);
    public static final DM Z = new DM(2, 10);
    public static final DM a0 = new DM(2, 11);
    public static final DM b0 = new DM(2, 12);
    public static final DM c0 = new DM(2, 13);
    public static final DM d0 = new DM(2, 14);
    public static final DM e0 = new DM(2, 15);
    public static final DM f0 = new DM(2, 16);
    public static final DM g0 = new DM(2, 17);
    public static final DM h0 = new DM(2, 18);
    public static final DM i0 = new DM(2, 19);
    public static final DM j0 = new DM(2, 20);
    public static final DM k0 = new DM(2, 21);
    public static final DM l0 = new DM(2, 22);
    public static final DM m0 = new DM(2, 23);
    public static final DM n0 = new DM(2, 24);
    public static final DM o0 = new DM(2, 25);
    public static final DM p0 = new DM(2, 26);
    public static final DM q0 = new DM(2, 27);
    public static final DM r0 = new DM(2, 28);
    public static final DM s0 = new DM(2, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DM(int i, int i2) {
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
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_home_current_pw, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_new_password, to2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_home_new_pw_again, to3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_home_box_pw, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    String g = p13.g(R.string.toolsui_home_add_with_id, to5);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_home_box_id, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b("70:4B:CA:6D:B1:5C", null, ZK.b(0.5f, C1589Ph.c().q), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 6, 0, 131066);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_home_box_pw, to8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_browser_address_hint, to9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_browser_settings, to10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_browser_clear_cookies_confirm, to11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to11, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 11:
                TO to12 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to12.F()) {
                    to12.V();
                } else {
                    LR2.b(48, to12, null, true);
                }
                return C0589Fq2.a;
            case 12:
                TO to13 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to13.F()) {
                    to13.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_chat_clear_title, to13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to14.F()) {
                    to14.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_chat_clear_body, to14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to15.F()) {
                    to15.V();
                } else {
                    LR2.b(48, to15, null, true);
                }
                return C0589Fq2.a;
            case 15:
                TO to16 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to16.F()) {
                    to16.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_code_tab_lists, to16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to16, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 16:
                TO to17 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to17.F()) {
                    to17.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_code_delete_q, to17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to18 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to18.F()) {
                    to18.V();
                } else {
                    C1854Rv0 b = MN2.b();
                    String g2 = p13.g(R.string.toolsui_code_rename_project, to18);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(b, g2, d.l(C9113zb1.b, 18), C1589Ph.c().p, to18, 384, 0);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to19 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to19.F()) {
                    to19.V();
                } else {
                    C1854Rv0 p02 = M03.p0();
                    String g3 = p13.g(R.string.toolsui_code_share_project, to19);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(p02, g3, d.l(C9113zb1.b, 18), C1589Ph.c().p, to19, 384, 0);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to20 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to20.F()) {
                    to20.V();
                } else {
                    C1854Rv0 E = M03.E();
                    String g4 = p13.g(R.string.toolsui_code_delete_project, to20);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(E, g4, d.l(C9113zb1.b, 18), C1589Ph.c().k, to20, 384, 0);
                }
                return C0589Fq2.a;
            case 20:
                TO to21 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to21.F()) {
                    to21.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_code_tab_chat, to21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to21, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 21:
                TO to22 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to22.F()) {
                    to22.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_code_tab_online, to22), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to22, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 22:
                TO to23 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to23.F()) {
                    to23.V();
                } else {
                    C1854Rv0 E2 = M03.E();
                    String g5 = p13.g(R.string.toolsui_code_forget_this, to23);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(E2, g5, d.l(C9113zb1.b, 16), C1589Ph.c().k, to23, 384, 0);
                }
                return C0589Fq2.a;
            case 23:
                TO to24 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to24.F()) {
                    to24.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_code_rename, to24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to24, 0, 0, 131070);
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
                }
                return C0589Fq2.a;
            case 26:
                TO to27 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to27.F()) {
                    to27.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_conn_search, to27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to27, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 27:
                TO to28 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to28.F()) {
                    to28.V();
                } else {
                    C1854Rv0 e = IY2.e();
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(e, null, null, C1589Ph.c().q, to28, 48, 4);
                }
                return C0589Fq2.a;
            case 28:
                TO to29 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to29.F()) {
                    to29.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_conn_paste_token, to29), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to29, 0, 0, 65534);
                }
                return C0589Fq2.a;
            default:
                TO to30 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to30.F()) {
                    to30.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_contacts_search_placeholder, to30), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to30, 0, 0, 131070);
                }
                return C0589Fq2.a;
        }
    }
}
