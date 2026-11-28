package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* renamed from: mN, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5806mN extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public static final C5806mN P = new C5806mN(2, 0);
    public static final C5806mN Q = new C5806mN(2, 1);
    public static final C5806mN R = new C5806mN(2, 2);
    public static final C5806mN S = new C5806mN(2, 3);
    public static final C5806mN T = new C5806mN(2, 4);
    public static final C5806mN U = new C5806mN(2, 5);
    public static final C5806mN V = new C5806mN(2, 6);
    public static final C5806mN W = new C5806mN(2, 7);
    public static final C5806mN X = new C5806mN(2, 8);
    public static final C5806mN Y = new C5806mN(2, 9);
    public static final C5806mN Z = new C5806mN(2, 10);
    public static final C5806mN a0 = new C5806mN(2, 11);
    public static final C5806mN b0 = new C5806mN(2, 12);
    public static final C5806mN c0 = new C5806mN(2, 13);
    public static final C5806mN d0 = new C5806mN(2, 14);
    public static final C5806mN e0 = new C5806mN(2, 15);
    public static final C5806mN f0 = new C5806mN(2, 16);
    public static final C5806mN g0 = new C5806mN(2, 17);
    public static final C5806mN h0 = new C5806mN(2, 18);
    public static final C5806mN i0 = new C5806mN(2, 19);
    public static final C5806mN j0 = new C5806mN(2, 20);
    public static final C5806mN k0 = new C5806mN(2, 21);
    public static final C5806mN l0 = new C5806mN(2, 22);
    public static final C5806mN m0 = new C5806mN(2, 23);
    public static final C5806mN n0 = new C5806mN(2, 24);
    public static final C5806mN o0 = new C5806mN(2, 25);
    public static final C5806mN p0 = new C5806mN(2, 26);
    public static final C5806mN q0 = new C5806mN(2, 27);
    public static final C5806mN r0 = new C5806mN(2, 28);
    public static final C5806mN s0 = new C5806mN(2, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5806mN(int i, int i2) {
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
                    LR2.b(48, to, null, true);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C1854Rv0 j02 = M03.j0();
                    String g = p13.g(R.string.toolsui_market_refresh, to2);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(j02, g, d.l(C9113zb1.b, 16), C1589Ph.c().q, to2, 384, 0);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    C1854Rv0 y = M03.y();
                    String g2 = p13.g(R.string.toolsui_market_cancel_alert, to3);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(y, g2, d.l(C9113zb1.b, 16), C1589Ph.c().q, to3, 384, 0);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    C1854Rv0 y2 = M03.y();
                    String g3 = p13.g(R.string.toolsui_market_remove_position, to4);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(y2, g3, d.l(C9113zb1.b, 14), C1589Ph.c().q, to4, 384, 0);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_topic, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_business_name, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_edit_business, to7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_filter_all, to8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_page_address, to9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_rivals_label, to10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_delete_body, to11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to11, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 11:
                TO to12 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to12.F()) {
                    to12.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_new_business, to12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 12:
                TO to13 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to13.F()) {
                    to13.V();
                } else {
                    RX2.c(C8429ws.i0, null, false, null, null, null, null, null, null, AbstractC7055rN.b, to13, 805306374, 510);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to14.F()) {
                    to14.V();
                } else {
                    InterfaceC0216Cb1 l = d.l(C9113zb1.b, 8);
                    C1589Ph.a.a();
                    AbstractC5426kr.a(a.b(l, C1589Ph.c().m, AbstractC6304oM1.a), to14, 0);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to15.F()) {
                    to15.V();
                } else {
                    C1854Rv0 f = M03.f("update");
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(f, null, null, C1589Ph.c().k, to15, 48, 4);
                }
                return C0589Fq2.a;
            case 15:
                TO to16 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to16.F()) {
                    to16.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_app_update_ready_body, to16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to16, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 16:
                TO to17 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to17.F()) {
                    to17.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_app_forget_title, to17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to18 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to18.F()) {
                    to18.V();
                } else {
                    C1854Rv0 Y2 = M03.Y();
                    String g4 = p13.g(R.string.shell_common_menu, to18);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(Y2, g4, null, C1589Ph.c().p, to18, 0, 4);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to19 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to19.F()) {
                    to19.V();
                } else {
                    C1854Rv0 l2 = M03.l();
                    String g5 = p13.g(R.string.shell_common_back, to19);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(l2, g5, null, C1589Ph.c().p, to19, 0, 4);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to20 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to20.F()) {
                    to20.V();
                } else {
                    String g6 = p13.g(R.string.toolsui_home_edit_device, to20);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 20:
                TO to21 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to21.F()) {
                    to21.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_home_name_hint, to21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to21, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 21:
                TO to22 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to22.F()) {
                    to22.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_home_room_hint, to22), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to22, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 22:
                TO to23 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to23.F()) {
                    to23.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_home_label, to23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to23, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 23:
                TO to24 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to24.F()) {
                    to24.V();
                } else {
                    C1854Rv0 k = M03.k();
                    String g7 = p13.g(R.string.shell_comp_input_attach, to24);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(k, g7, d.l(C9113zb1.b, 20), C1589Ph.c().q, to24, 384, 0);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to25 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to25.F()) {
                    to25.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_rules_delete_title, to25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to25, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 25:
                TO to26 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to26.F()) {
                    to26.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_rules_placeholder, to26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to26, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 26:
                TO to27 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to27.F()) {
                    to27.V();
                }
                return C0589Fq2.a;
            case 27:
                TO to28 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to28.F()) {
                    to28.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_messages_announce_title, to28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to28, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 28:
                TO to29 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to29.F()) {
                    to29.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_messages_search_apps, to29), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to29, 0, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                TO to30 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to30.F()) {
                    to30.V();
                } else {
                    C1313Mq.a.a(null, 0.0f, 0.0f, null, 0L, to30, 196608, 31);
                }
                return C0589Fq2.a;
        }
    }
}
