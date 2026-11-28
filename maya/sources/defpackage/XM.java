package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class XM extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public static final XM P = new XM(3, 0);
    public static final XM Q = new XM(3, 1);
    public static final XM R = new XM(3, 2);
    public static final XM S = new XM(3, 3);
    public static final XM T = new XM(3, 4);
    public static final XM U = new XM(3, 5);
    public static final XM V = new XM(3, 6);
    public static final XM W = new XM(3, 7);
    public static final XM X = new XM(3, 8);
    public static final XM Y = new XM(3, 9);
    public static final XM Z = new XM(3, 10);
    public static final XM a0 = new XM(3, 11);
    public static final XM b0 = new XM(3, 12);
    public static final XM c0 = new XM(3, 13);
    public static final XM d0 = new XM(3, 14);
    public static final XM e0 = new XM(3, 15);
    public static final XM f0 = new XM(3, 16);
    public static final XM g0 = new XM(3, 17);
    public static final XM h0 = new XM(3, 18);
    public static final XM i0 = new XM(3, 19);
    public static final XM j0 = new XM(3, 20);
    public static final XM k0 = new XM(3, 21);
    public static final XM l0 = new XM(3, 22);
    public static final XM m0 = new XM(3, 23);
    public static final XM n0 = new XM(3, 24);
    public static final XM o0 = new XM(3, 25);
    public static final XM p0 = new XM(3, 26);
    public static final XM q0 = new XM(3, 27);
    public static final XM r0 = new XM(3, 28);
    public static final XM s0 = new XM(3, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ XM(int i, int i2) {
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
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_next, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g = p13.g(R.string.settings_safety_common_cancel, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    String g2 = p13.g(R.string.settings_safety_capture_open_phone_settings, to3);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_capture_flip, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_lock_try_again, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_done, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_cancel, to7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    String g3 = p13.g(R.string.settings_safety_common_cancel, to8);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    String g4 = p13.g(R.string.settings_safety_common_retry, to9);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to10.F()) {
                    to10.V();
                } else {
                    String g5 = p13.g(R.string.settings_safety_common_cancel, to10);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    String g6 = p13.g(R.string.settings_safety_common_allow, to11);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to11, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 11:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_ffeat_watch_start, to12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 12:
                TO to13 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to13.F()) {
                    to13.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_ffeat_gallery_allow, to13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to14.F()) {
                    to14.V();
                } else {
                    String g7 = p13.g(R.string.settings_safety_common_stop, to14);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g7, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to15.F()) {
                    to15.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_lock_try_again, to15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to15, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 15:
                TO to16 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to16.F()) {
                    to16.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_lock_use_pin, to16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 16:
                TO to17 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to17.F()) {
                    to17.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_lock_open_anyway, to17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to18 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to18.F()) {
                    to18.V();
                } else {
                    String g8 = p13.g(R.string.settings_safety_common_cancel, to18);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g8, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to18, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to19 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to19.F()) {
                    to19.V();
                } else {
                    String g9 = p13.g(R.string.settings_safety_flset_open_a11y, to19);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g9, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to20 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to20.F()) {
                    to20.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_cancel, to20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 20:
                TO to21 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to21.F()) {
                    to21.V();
                } else {
                    C1854Rv0 o = M03.o();
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC0699Gs0.a(o, null, d.l(c9113zb1, 18), 0L, to21, 432, 8);
                    AbstractC2020Tk2.b(AbstractC6454oy.f(c9113zb1, 6, to21, R.string.settings_safety_faces_live_test, to21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to21, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 21:
                TO to22 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to22.F()) {
                    to22.V();
                } else {
                    String g10 = p13.g(R.string.settings_safety_common_remove, to22);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g10, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to22, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 22:
                TO to23 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to23.F()) {
                    to23.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_cancel, to23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to23, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 23:
                TO to24 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to24.F()) {
                    to24.V();
                } else {
                    String g11 = p13.g(R.string.settings_safety_common_delete, to24);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g11, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to24, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to25 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to25.F()) {
                    to25.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_cancel, to25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to25, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 25:
                TO to26 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to26.F()) {
                    to26.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_next, to26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to26, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 26:
                TO to27 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to27.F()) {
                    to27.V();
                } else {
                    String g12 = p13.g(R.string.settings_safety_common_cancel, to27);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g12, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to27, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 27:
                TO to28 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to28.F()) {
                    to28.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_common_cancel, to28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to28, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 28:
                TO to29 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to29.F()) {
                    to29.V();
                } else {
                    String g13 = p13.g(R.string.settings_safety_common_retry, to29);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g13, null, C1589Ph.c().k, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to29, 196608, 0, 131034);
                }
                return C0589Fq2.a;
            default:
                TO to30 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to30.F()) {
                    to30.V();
                } else {
                    String g14 = p13.g(R.string.settings_safety_faces_model_download_now, to30);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g14, null, C1589Ph.c().k, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to30, 196608, 0, 131034);
                }
                return C0589Fq2.a;
        }
    }
}
