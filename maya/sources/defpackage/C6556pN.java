package defpackage;

import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* renamed from: pN, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6556pN extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public static final C6556pN P = new C6556pN(3, 0);
    public static final C6556pN Q = new C6556pN(3, 1);
    public static final C6556pN R = new C6556pN(3, 2);
    public static final C6556pN S = new C6556pN(3, 3);
    public static final C6556pN T = new C6556pN(3, 4);
    public static final C6556pN U = new C6556pN(3, 5);
    public static final C6556pN V = new C6556pN(3, 6);
    public static final C6556pN W = new C6556pN(3, 7);
    public static final C6556pN X = new C6556pN(3, 8);
    public static final C6556pN Y = new C6556pN(3, 9);
    public static final C6556pN Z = new C6556pN(3, 10);
    public static final C6556pN a0 = new C6556pN(3, 11);
    public static final C6556pN b0 = new C6556pN(3, 12);
    public static final C6556pN c0 = new C6556pN(3, 13);
    public static final C6556pN d0 = new C6556pN(3, 14);
    public static final C6556pN e0 = new C6556pN(3, 15);
    public static final C6556pN f0 = new C6556pN(3, 16);
    public static final C6556pN g0 = new C6556pN(3, 17);
    public static final C6556pN h0 = new C6556pN(3, 18);
    public static final C6556pN i0 = new C6556pN(3, 19);
    public static final C6556pN j0 = new C6556pN(3, 20);
    public static final C6556pN k0 = new C6556pN(3, 21);
    public static final C6556pN l0 = new C6556pN(3, 22);
    public static final C6556pN m0 = new C6556pN(3, 23);
    public static final C6556pN n0 = new C6556pN(3, 24);
    public static final C6556pN o0 = new C6556pN(3, 25);
    public static final C6556pN p0 = new C6556pN(3, 26);
    public static final C6556pN q0 = new C6556pN(3, 27);
    public static final C6556pN r0 = new C6556pN(3, 28);
    public static final C6556pN s0 = new C6556pN(3, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6556pN(int i, int i2) {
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
                    String g = p13.g(R.string.toolsui_common_remove, to);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_copy, to2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    String g2 = p13.g(R.string.toolsui_mkt_use, to3);
                    C6655pl2 x = C1779Rc1.x();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to3, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_share, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_ask_write_it, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_schedule, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_mark_published, to7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_mark_published, to8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_back_to_draft, to9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to10.F()) {
                    to10.V();
                } else {
                    String g3 = p13.g(R.string.toolsui_common_delete, to10);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_close, to11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to11, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 11:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    String g4 = p13.g(R.string.toolsui_common_delete, to12);
                    C6655pl2 x2 = C1779Rc1.x();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x2, to12, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 12:
                TO to13 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to13.F()) {
                    to13.V();
                } else {
                    String g5 = p13.g(R.string.toolsui_common_delete, to13);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to14.F()) {
                    to14.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_cancel, to14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to15.F()) {
                    to15.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_mkt_create, to15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to15, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 15:
                TO to16 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to16.F()) {
                    to16.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_cancel, to16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 16:
                TO to17 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to17.F()) {
                    to17.V();
                } else {
                    String g6 = p13.g(R.string.shell_app_forget_yes, to17);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to18 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to18.F()) {
                    to18.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_app_forget_keep, to18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to18, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to19 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to19.F()) {
                    to19.V();
                } else {
                    String g7 = p13.g(R.string.shell_common_activate, to19);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g7, null, C1589Ph.c().k, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 196608, 0, 131034);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to20 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to20.F()) {
                    to20.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_common_activate_license, to20), null, 0L, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 196608, 0, 131038);
                }
                return C0589Fq2.a;
            case 20:
                TO to21 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to21.F()) {
                    to21.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_common_try_again, to21), null, 0L, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to21, 196608, 0, 131038);
                }
                return C0589Fq2.a;
            case 21:
                TO to22 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to22.F()) {
                    to22.V();
                } else {
                    String g8 = p13.g(R.string.shell_common_contact_support, to22);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g8, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to22, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 22:
                TO to23 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to23.F()) {
                    to23.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_common_install, to23), null, 0L, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to23, 196608, 0, 131038);
                }
                return C0589Fq2.a;
            case 23:
                TO to24 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to24.F()) {
                    to24.V();
                } else {
                    String g9 = p13.g(R.string.shell_common_later, to24);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g9, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to24, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to25 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to25.F()) {
                    to25.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_common_retry, to25), null, 0L, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to25, 196608, 0, 131038);
                }
                return C0589Fq2.a;
            case 25:
                TO to26 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to26.F()) {
                    to26.V();
                } else {
                    String s = AbstractC5894mj.s(" + ", p13.g(R.string.toolsui_home_add_bt, to26));
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(s, null, C1589Ph.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to26, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 26:
                TO to27 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to27.F()) {
                    to27.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 m = a.m(c9113zb1, 20);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to27, 0);
                    int i = to27.P;
                    InterfaceC3431ct1 n = to27.n();
                    InterfaceC0216Cb1 h = CP0.h(to27, m);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to27.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to27.f0();
                    if (to27.O) {
                        to27.m(c0995Jo0);
                    } else {
                        to27.o0();
                    }
                    YQ2.c(to27, JO.f, a);
                    YQ2.c(to27, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to27.O || !TX2.b(to27.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to27, i, c6060nO);
                    }
                    YQ2.c(to27, JO.d, h);
                    String g10 = p13.g(R.string.toolsui_home_empty, to27);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g10, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to27, 0, 0, 65530);
                    String g11 = AT0.g(c9113zb1, 4, to27, R.string.toolsui_home_empty_body, to27);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g11, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to27, 0, 0, 65530);
                    to27.r(true);
                }
                return C0589Fq2.a;
            case 27:
                TO to28 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to28.F()) {
                    to28.V();
                } else {
                    String g12 = p13.g(R.string.toolsui_common_save, to28);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g12, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to28, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 28:
                TO to29 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to29.F()) {
                    to29.V();
                } else {
                    String g13 = p13.g(R.string.toolsui_common_cancel, to29);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g13, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to29, 0, 0, 131066);
                }
                return C0589Fq2.a;
            default:
                TO to30 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to30.F()) {
                    to30.V();
                } else {
                    String g14 = p13.g(R.string.toolsui_common_save, to30);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g14, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to30, 0, 0, 131066);
                }
                return C0589Fq2.a;
        }
    }
}
