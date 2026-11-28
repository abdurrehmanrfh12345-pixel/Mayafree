package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Map;
import java.util.Set;

/* renamed from: Qg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1689Qg extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1689Qg(InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(3);
        this.O = i;
        this.P = interfaceC1367Nd1;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C9169zp1 c9169zp1 = AbstractC5466l02.a;
            AbstractC2020Tk2.b(((Boolean) this.P.getValue()).booleanValue() ? AT0.f(to, 1201793269, R.string.toolsui_sites_deleting, to, false) : AT0.f(to, 1201795735, R.string.toolsui_sites_delete_all, to, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
        }
        return C0589Fq2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C9169zp1 c9169zp1 = AbstractC5466l02.a;
            AbstractC2020Tk2.b(((Boolean) this.P.getValue()).booleanValue() ? AT0.f(to, 135607958, R.string.toolsui_sites_taking_down, to, false) : AT0.f(to, 135610519, R.string.toolsui_sites_take_offline, to, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
        }
        return C0589Fq2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String str = (String) this.P.getValue();
            to.b0(1934006390);
            if (str == null) {
                str = p13.g(R.string.settings_voice_common_pick_preset, to);
            }
            to.r(false);
            AbstractC2020Tk2.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
        }
        return C0589Fq2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else if (((Boolean) this.P.getValue()).booleanValue()) {
            to.b0(1769066833);
            AbstractC7517tD1.a(d.l(C9113zb1.b, 16), ZK.d, 2, 0L, 0, to, 438, 24);
            to.r(false);
        } else {
            to.b0(1769210177);
            AbstractC2020Tk2.b(p13.g(R.string.shell_comp_update_find, to), null, 0L, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 196608, 0, 131038);
            to.r(false);
        }
        return C0589Fq2.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String g = p13.g(((Boolean) this.P.getValue()).booleanValue() ? R.string.settings_voice_enroll_saving : R.string.settings_voice_enroll_save, to);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().k, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 196608, 0, 131034);
        }
        return C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        int i3;
        int i4;
        Object obj4 = OO.a;
        C9113zb1 c9113zb1 = C9113zb1.b;
        int i5 = 0;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    int intValue = ((Number) interfaceC1367Nd1.getValue()).intValue();
                    AbstractC2020Tk2.b(p13.g(intValue != 1 ? intValue != 2 ? R.string.settings_safety_applock_voice_tap : R.string.settings_safety_applock_checking : R.string.settings_safety_applock_voice_listening, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g = p13.g(((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? R.string.settings_voice_awareness_replaying : R.string.settings_voice_awareness_replay, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().k, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 196608, 0, 131034);
                }
                return c0589Fq2;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    Integer num = (Integer) interfaceC1367Nd1.getValue();
                    AbstractC2020Tk2.b((num != null && num.intValue() == R.string.settings_safety_backup_exporting) ? AT0.f(to3, -1628541251, R.string.settings_safety_backup_exporting, to3, false) : AT0.f(to3, -1628539587, R.string.settings_safety_backup_save_file, to3, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                }
                return c0589Fq2;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    Integer num2 = (Integer) interfaceC1367Nd1.getValue();
                    AbstractC2020Tk2.b((num2 != null && num2.intValue() == R.string.settings_safety_backup_restoring) ? AT0.f(to4, -1628443939, R.string.settings_safety_backup_restoring, to4, false) : AT0.f(to4, -1628442273, R.string.settings_safety_backup_choose_file, to4, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return c0589Fq2;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    String f = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? AT0.f(to5, -678324516, R.string.toolsui_common_add, to5, false) : AT0.f(to5, -678322174, R.string.toolsui_common_try_again, to5, false);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(f, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131066);
                }
                return c0589Fq2;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    String g2 = p13.g(R.string.toolsui_carrom_again, to6);
                    to6.b0(1081757144);
                    Object Q = to6.Q();
                    if (Q == obj4) {
                        Q = new HA(interfaceC1367Nd1, 3);
                        to6.l0(Q);
                    }
                    to6.r(false);
                    AbstractC5833mT2.q(g2, (InterfaceC0439Ef0) Q, null, M03.l0(), false, to6, 48, 20);
                }
                return c0589Fq2;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    InterfaceC0216Cb1 f2 = LZ2.f(a.o(d.d(c9113zb1, 1.0f), 0.0f, 3, 1), AbstractC6304oM1.b(14));
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    long j = C1589Ph.c().i;
                    C2366Wt0 c2366Wt0 = PO2.a;
                    InterfaceC0216Cb1 m = a.m(androidx.compose.foundation.a.b(f2, j, c2366Wt0), 12);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to7, 0);
                    int i6 = to7.P;
                    InterfaceC3431ct1 n = to7.n();
                    InterfaceC0216Cb1 h = CP0.h(to7, m);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z = to7.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to7.f0();
                    if (to7.O) {
                        to7.m(c0995Jo0);
                    } else {
                        to7.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to7, c6060nO, a);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to7, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to7.O || !TX2.b(to7.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to7, i6, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to7, c6060nO4, h);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to7, 48);
                    int i7 = to7.P;
                    InterfaceC3431ct1 n2 = to7.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to7, c9113zb1);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to7.f0();
                    if (to7.O) {
                        to7.m(c0995Jo0);
                    } else {
                        to7.o0();
                    }
                    YQ2.c(to7, c6060nO, b);
                    YQ2.c(to7, c6060nO2, n2);
                    if (to7.O || !TX2.b(to7.Q(), Integer.valueOf(i7))) {
                        AbstractC4244g8.n(i7, to7, i7, c6060nO3);
                    }
                    YQ2.c(to7, c6060nO4, h2);
                    float f3 = 6;
                    InterfaceC0216Cb1 f4 = LZ2.f(d.l(c9113zb1, f3), AbstractC6304oM1.a);
                    c1589Ph.a();
                    AbstractC5426kr.a(androidx.compose.foundation.a.b(f4, C1589Ph.c().n, c2366Wt0), to7, 0);
                    String f5 = AbstractC6454oy.f(c9113zb1, X51.b, to7, R.string.toolsui_code_build_running, to7);
                    C6655pl2 D = C1779Rc1.D();
                    c1589Ph.a();
                    AbstractC2020Tk2.b(f5, null, C1589Ph.c().n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to7, 0, 0, 65530);
                    to7.r(true);
                    AbstractC8216w03.a(to7, d.f(c9113zb1, f3));
                    String str = (String) interfaceC1367Nd1.getValue();
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(str, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to7, 0, 0, 65530);
                    to7.r(true);
                }
                return c0589Fq2;
            case 7:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC2020Tk2.b(p13.h(R.string.settings_safety_flset_save_count, new Object[]{String.valueOf(((Set) interfaceC1367Nd1.getValue()).size())}, to8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131070);
                }
                return c0589Fq2;
            case 8:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    for (String str2 : I90.b) {
                        boolean b2 = TX2.b((String) interfaceC1367Nd1.getValue(), str2);
                        to9.b0(-103240403);
                        boolean g3 = to9.g(str2);
                        Object Q2 = to9.Q();
                        if (g3 || Q2 == obj4) {
                            Q2 = new C7250s90(str2, interfaceC1367Nd1, i5);
                            to9.l0(Q2);
                        }
                        InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q2;
                        to9.r(false);
                        C5802mM o = AbstractC1416Np2.o(-478025796, to9, new C4909in(str2, 2));
                        float f6 = AbstractC2186Va0.a;
                        AbstractC6028nG.d(b2, interfaceC0439Ef0, o, null, false, null, null, null, AbstractC2186Va0.a(0L, 0L, ZK.b(0.25f, I90.h(str2)), 0L, to9, 3967), null, null, null, to9, 384, 0, 3832);
                    }
                }
                return c0589Fq2;
            case 9:
                TO to10 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to10.F()) {
                    to10.V();
                } else {
                    String g4 = p13.g(R.string.settings_safety_faces_privacy_title, to10);
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to10, 0, 0, 65530);
                    String g5 = AT0.g(c9113zb1, 4, to10, R.string.settings_safety_faces_privacy_body, to10);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to10, 0, 0, 65530);
                    to10.b0(225399674);
                    Object Q3 = to10.Q();
                    if (Q3 == obj4) {
                        Q3 = new C8750y90(interfaceC1367Nd1, 3);
                        to10.l0(Q3);
                    }
                    to10.r(false);
                    RX2.c((InterfaceC0439Ef0) Q3, null, false, null, null, null, null, null, null, AbstractC3552dN.f, to10, 805306374, 510);
                }
                return c0589Fq2;
            case 10:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? R.string.settings_voice_common_testing : R.string.settings_voice_images_test, to11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to11, 0, 0, 131070);
                }
                return c0589Fq2;
            case 11:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    Map map = SG0.a;
                    String f7 = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? AT0.f(to12, 1974701782, R.string.toolsui_leads_tap_again, to12, false) : AT0.f(to12, 1974704276, R.string.toolsui_common_delete, to12, false);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(f7, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 0, 0, 131066);
                }
                return c0589Fq2;
            case 12:
                TO to13 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to13.F()) {
                    to13.V();
                } else if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                    to13.b0(-956178196);
                    C1589Ph.a.a();
                    AbstractC7517tD1.a(d.l(c9113zb1, 18), C1589Ph.c().p, 2, 0L, 0, to13, 390, 24);
                    to13.r(false);
                } else {
                    to13.b0(-955934226);
                    AbstractC2020Tk2.b(p13.g(R.string.shell_common_retry, to13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to13, 0, 0, 65534);
                    to13.r(false);
                }
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to14.F()) {
                    to14.V();
                } else if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                    to14.b0(-953152379);
                    C1589Ph.a.a();
                    AbstractC7517tD1.a(d.l(c9113zb1, 18), C1589Ph.c().p, 2, 0L, 0, to14, 390, 24);
                    AbstractC2020Tk2.b(AbstractC5894mj.s("  ", p13.g(R.string.shell_common_checking, to14)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to14, 0, 0, 65534);
                    to14.r(false);
                } else {
                    to14.b0(-952809333);
                    AbstractC2020Tk2.b(p13.g(R.string.shell_common_activate, to14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to14, 0, 0, 65534);
                    to14.r(false);
                }
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to15.F()) {
                    to15.V();
                } else {
                    String g6 = p13.g(R.string.toolsui_mkt_no_business, to15);
                    C6655pl2 z2 = C1779Rc1.z();
                    C1589Ph c1589Ph3 = C1589Ph.a;
                    c1589Ph3.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z2, to15, 0, 0, 65530);
                    String g7 = AT0.g(c9113zb1, X51.b, to15, R.string.toolsui_mkt_no_business_body, to15);
                    C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                    c1589Ph3.a();
                    AbstractC2020Tk2.b(g7, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to15, 0, 0, 65530);
                    String g8 = AT0.g(c9113zb1, X51.c, to15, R.string.toolsui_mkt_add_business, to15);
                    to15.b0(-2049645267);
                    Object Q4 = to15.Q();
                    if (Q4 == obj4) {
                        Q4 = new ON0(interfaceC1367Nd1, 6);
                        to15.l0(Q4);
                    }
                    to15.r(false);
                    OV0.a(g8, (InterfaceC0439Ef0) Q4, null, null, false, 0L, to15, 48, 60);
                }
                return c0589Fq2;
            case 15:
                TO to16 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to16.F()) {
                    to16.V();
                } else {
                    AbstractC2020Tk2.b(WR0.b(interfaceC1367Nd1) ? AT0.f(to16, -7349462, R.string.toolsui_mkt_approving, to16, false) : AT0.f(to16, -7346520, R.string.toolsui_mkt_approve, to16, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 0, 0, 131070);
                }
                return c0589Fq2;
            case 16:
                TO to17 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to17.F()) {
                    to17.V();
                } else {
                    if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                        i = 261379572;
                        i2 = R.string.toolsui_pc_done_speaking;
                    } else {
                        i = 261381331;
                        i2 = R.string.toolsui_pc_let_me_speak;
                    }
                    AbstractC2020Tk2.b(AT0.f(to17, i, i2, to17, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131070);
                }
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                TO to18 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to18.F()) {
                    to18.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(TU2.b(interfaceC1367Nd1) ? R.string.settings_safety_applock_checking : R.string.settings_safety_applock_rec_check, to18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to18, 0, 0, 131070);
                }
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                TO to19 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to19.F()) {
                    to19.V();
                } else {
                    if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                        i3 = -1648123073;
                        i4 = R.string.settings_core_personal_key_testing;
                    } else {
                        i3 = -1648120996;
                        i4 = R.string.settings_core_personal_key_test;
                    }
                    AbstractC2020Tk2.b(AT0.f(to19, i3, i4, to19, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                }
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to20 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to20.F()) {
                    to20.V();
                } else {
                    C9169zp1 c9169zp1 = AbstractC5466l02.a;
                    AbstractC2020Tk2.b(((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? AT0.f(to20, 1201723573, R.string.toolsui_common_loading, to20, false) : AT0.f(to20, 1201726550, R.string.toolsui_sites_show_more, to20, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                }
                return c0589Fq2;
            case 20:
                return c(obj, obj2, obj3);
            case 21:
                return e(obj, obj2, obj3);
            case 22:
                TO to21 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to21.F()) {
                    to21.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? R.string.settings_voice_common_testing : R.string.settings_voice_common_test, to21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to21, 0, 0, 131070);
                }
                return c0589Fq2;
            case 23:
                return f(obj, obj2, obj3);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return h(obj, obj2, obj3);
            case 25:
                return k(obj, obj2, obj3);
            default:
                TO to22 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to22.F()) {
                    to22.V();
                } else {
                    AbstractC8216w03.a(to22, d.f(c9113zb1, 4));
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                    int i8 = to22.P;
                    InterfaceC3431ct1 n3 = to22.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to22, d);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to22.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to22.f0();
                    if (to22.O) {
                        to22.m(c0995Jo02);
                    } else {
                        to22.o0();
                    }
                    YQ2.c(to22, JO.f, e);
                    YQ2.c(to22, JO.e, n3);
                    C6060nO c6060nO5 = JO.g;
                    if (to22.O || !TX2.b(to22.Q(), Integer.valueOf(i8))) {
                        AbstractC4244g8.n(i8, to22, i8, c6060nO5);
                    }
                    YQ2.c(to22, JO.d, h3);
                    String g9 = p13.g(R.string.shell_yaad_forget_everything, to22);
                    C1589Ph.a.a();
                    long j2 = C1589Ph.c().o;
                    to22.b0(2037782841);
                    Object Q5 = to22.Q();
                    if (Q5 == obj4) {
                        Q5 = new C2544Yl2(interfaceC1367Nd1, 16);
                        to22.l0(Q5);
                    }
                    to22.r(false);
                    FU2.l(g9, j2, (InterfaceC0439Ef0) Q5, to22, 384);
                    to22.r(true);
                }
                return c0589Fq2;
        }
    }
}
