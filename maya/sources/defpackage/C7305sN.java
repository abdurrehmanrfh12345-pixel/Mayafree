package defpackage;

import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* renamed from: sN, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7305sN extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public static final C7305sN P = new C7305sN(3, 0);
    public static final C7305sN Q = new C7305sN(3, 1);
    public static final C7305sN R = new C7305sN(3, 2);
    public static final C7305sN S = new C7305sN(3, 3);
    public static final C7305sN T = new C7305sN(3, 4);
    public static final C7305sN U = new C7305sN(3, 5);
    public static final C7305sN V = new C7305sN(3, 6);
    public static final C7305sN W = new C7305sN(3, 7);
    public static final C7305sN X = new C7305sN(3, 8);
    public static final C7305sN Y = new C7305sN(3, 9);
    public static final C7305sN Z = new C7305sN(3, 10);
    public static final C7305sN a0 = new C7305sN(3, 11);
    public static final C7305sN b0 = new C7305sN(3, 12);
    public static final C7305sN c0 = new C7305sN(3, 13);
    public static final C7305sN d0 = new C7305sN(3, 14);
    public static final C7305sN e0 = new C7305sN(3, 15);
    public static final C7305sN f0 = new C7305sN(3, 16);
    public static final C7305sN g0 = new C7305sN(3, 17);
    public static final C7305sN h0 = new C7305sN(3, 18);
    public static final C7305sN i0 = new C7305sN(3, 19);
    public static final C7305sN j0 = new C7305sN(3, 20);
    public static final C7305sN k0 = new C7305sN(3, 21);
    public static final C7305sN l0 = new C7305sN(3, 22);
    public static final C7305sN m0 = new C7305sN(3, 23);
    public static final C7305sN n0 = new C7305sN(3, 24);
    public static final C7305sN o0 = new C7305sN(3, 25);
    public static final C7305sN p0 = new C7305sN(3, 26);
    public static final C7305sN q0 = new C7305sN(3, 27);
    public static final C7305sN r0 = new C7305sN(3, 28);
    public static final C7305sN s0 = new C7305sN(3, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7305sN(int i, int i2) {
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
                    String g = p13.g(R.string.toolsui_common_cancel, to);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g2 = p13.g(R.string.toolsui_common_save, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    String s = AbstractC5894mj.s(" + ", p13.g(R.string.toolsui_home_add_id, to3));
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(s, null, C1589Ph.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    String g3 = p13.g(R.string.toolsui_common_cancel, to4);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_add, to5), null, ZK.d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 384, 0, 131066);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    String g4 = p13.g(R.string.toolsui_common_edit, to6);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    String g5 = p13.g(R.string.toolsui_home_channels, to7);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to7, 0, 3456, 118778);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    String g6 = p13.g(R.string.toolsui_home_identify, to8);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to8, 0, 3456, 118778);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    String g7 = p13.g(R.string.toolsui_home_forget, to9);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g7, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to9, 0, 3456, 118778);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to10.F()) {
                    to10.V();
                } else {
                    String g8 = p13.g(R.string.toolsui_common_share, to10);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g8, null, C1589Ph.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to10, 0, 3456, 118778);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    String g9 = p13.g(R.string.toolsui_home_label, to11);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g9, null, C1589Ph.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to11, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 11:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    String g10 = p13.g(R.string.shell_rules_intro, to12);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g10, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, UO2.e(19), 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to12, 0, 6, 64506);
                }
                return C0589Fq2.a;
            case 12:
                TO to13 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to13.F()) {
                    to13.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_rules_add, to13), null, 0L, 0L, null, C3370ce0.T, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 196608, 0, 131038);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to14.F()) {
                    to14.V();
                } else {
                    String g11 = p13.g(R.string.shell_rules_empty, to14);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g11, a.q(C9113zb1.b, 0.0f, 8, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to14, 48, 0, 65528);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to15.F()) {
                    to15.V();
                } else {
                    String g12 = p13.g(R.string.shell_rules_footer, to15);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g12, a.q(C9113zb1.b, 0.0f, 4, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, UO2.e(17), 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to15, 48, 6, 64504);
                }
                return C0589Fq2.a;
            case 15:
                TO to16 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to16.F()) {
                    to16.V();
                } else {
                    String g13 = p13.g(R.string.shell_common_delete, to16);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g13, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 16:
                TO to17 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to17.F()) {
                    to17.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_common_cancel, to17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to18 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to18.F()) {
                    to18.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_common_cancel, to18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to18, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to19 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to19.F()) {
                    to19.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_done, to19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to20 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to20.F()) {
                    to20.V();
                } else {
                    String g14 = p13.g(R.string.toolsui_images_refresh, to20);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g14, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 20:
                TO to21 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to21.F()) {
                    to21.V();
                } else {
                    R03.a(p13.g(R.string.toolsui_images_loading, to21), null, null, to21, 0);
                }
                return C0589Fq2.a;
            case 21:
                TO to22 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to22.F()) {
                    to22.V();
                } else {
                    R03.a(p13.g(R.string.toolsui_images_empty, to22), null, null, to22, 0);
                }
                return C0589Fq2.a;
            case 22:
                TO to23 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to23.F()) {
                    to23.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_images_download, to23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to23, 0, 3072, 122878);
                }
                return C0589Fq2.a;
            case 23:
                TO to24 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to24.F()) {
                    to24.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_images_share, to24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to24, 0, 3072, 122878);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to25 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to25.F()) {
                    to25.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_images_close, to25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to25, 0, 3072, 122878);
                }
                return C0589Fq2.a;
            case 25:
                TO to26 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to26.F()) {
                    to26.V();
                } else {
                    String g15 = p13.g(R.string.shell_notices_clear_all, to26);
                    C6655pl2 B = C1779Rc1.B();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g15, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to26, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 26:
                TO to27 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to27.F()) {
                    to27.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_num_reset, to27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to27, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 27:
                TO to28 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to28.F()) {
                    to28.V();
                } else {
                    String g16 = p13.g(R.string.toolsui_common_remove, to28);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g16, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to28, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 28:
                TO to29 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to29.F()) {
                    to29.V();
                } else {
                    C6655pl2 x = C1779Rc1.x();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b("-", null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to29, 6, 0, 65530);
                }
                return C0589Fq2.a;
            default:
                TO to30 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to30.F()) {
                    to30.V();
                } else {
                    C6655pl2 x2 = C1779Rc1.x();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b("+", null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x2, to30, 6, 0, 65530);
                }
                return C0589Fq2.a;
        }
    }
}
