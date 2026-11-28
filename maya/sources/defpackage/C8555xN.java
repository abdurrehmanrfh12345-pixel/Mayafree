package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* renamed from: xN, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8555xN extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public static final C8555xN P = new C8555xN(2, 0);
    public static final C8555xN Q = new C8555xN(2, 1);
    public static final C8555xN R = new C8555xN(2, 2);
    public static final C8555xN S = new C8555xN(2, 3);
    public static final C8555xN T = new C8555xN(2, 4);
    public static final C8555xN U = new C8555xN(2, 5);
    public static final C8555xN V = new C8555xN(2, 6);
    public static final C8555xN W = new C8555xN(2, 7);
    public static final C8555xN X = new C8555xN(2, 8);
    public static final C8555xN Y = new C8555xN(2, 9);
    public static final C8555xN Z = new C8555xN(2, 10);
    public static final C8555xN a0 = new C8555xN(2, 11);
    public static final C8555xN b0 = new C8555xN(2, 12);
    public static final C8555xN c0 = new C8555xN(2, 13);
    public static final C8555xN d0 = new C8555xN(2, 14);
    public static final C8555xN e0 = new C8555xN(2, 15);
    public static final C8555xN f0 = new C8555xN(2, 16);
    public static final C8555xN g0 = new C8555xN(2, 17);
    public static final C8555xN h0 = new C8555xN(2, 18);
    public static final C8555xN i0 = new C8555xN(2, 19);
    public static final C8555xN j0 = new C8555xN(2, 20);
    public static final C8555xN k0 = new C8555xN(2, 21);
    public static final C8555xN l0 = new C8555xN(2, 22);
    public static final C8555xN m0 = new C8555xN(2, 23);
    public static final C8555xN n0 = new C8555xN(2, 24);
    public static final C8555xN o0 = new C8555xN(2, 25);
    public static final C8555xN p0 = new C8555xN(2, 26);
    public static final C8555xN q0 = new C8555xN(2, 27);
    public static final C8555xN r0 = new C8555xN(2, 28);
    public static final C8555xN s0 = new C8555xN(2, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8555xN(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    C1313Mq.a.a(null, 0.0f, 0.0f, null, 0L, to, 196608, 31);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to2.F()) {
                    to2.V();
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_num_source_req, to3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_num_channel, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_pc_email, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_pc_password, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_pc_code6, to7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_new_password, to8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_pc_ask_hint, to9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    AbstractC3940ev1.j(6, to10, "0");
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_play_report_note, to11), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to11, 0, 1572864, 65530);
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
                    C1313Mq.a.a(null, 0.0f, 0.0f, null, C0651Gg0.h, to13, 196608, 15);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to14.F()) {
                    to14.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_rec_code, to14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to15.F()) {
                    to15.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_rec_new_account_password, to15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to15, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 15:
                TO to16 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to16.F()) {
                    to16.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_rec_email, to16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 16:
                TO to17 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to17.F()) {
                    to17.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_rec_password, to17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to18 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to18.F()) {
                    to18.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_applock_rec_email, to18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to18, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to19 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to19.F()) {
                    to19.V();
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to20 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to20.F()) {
                    to20.V();
                }
                return C0589Fq2.a;
            case 20:
                TO to21 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to21.F()) {
                    to21.V();
                }
                return C0589Fq2.a;
            case 21:
                TO to22 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to22.F()) {
                    to22.V();
                }
                return C0589Fq2.a;
            case 22:
                TO to23 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to23.F()) {
                    to23.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_screenlock_pin_placeholder, to23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to23, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 23:
                TO to24 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to24.F()) {
                    to24.V();
                } else {
                    AbstractC0699Gs0.a(M03.y(), p13.g(R.string.settings_core_search_clear, to24), d.l(C9113zb1.b, 20), 0L, to24, 384, 8);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to25 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to25.F()) {
                    to25.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_search_hint, to25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to25, 0, 3072, 122878);
                }
                return C0589Fq2.a;
            case 25:
                TO to26 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to26.F()) {
                    to26.V();
                } else {
                    AbstractC0699Gs0.a(IY2.e(), null, d.l(C9113zb1.b, 20), 0L, to26, 432, 8);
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
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_personal_name_reserved, to28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to28, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 28:
                TO to29 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to29.F()) {
                    to29.V();
                } else {
                    AbstractC2020Tk2.b("{name} abhi drive kar rahe hain, isliye call nahi utha paye. Free hote hi call back karenge. - Maya (auto reply)", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to29, 6, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                TO to30 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to30.F()) {
                    to30.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_personal_name_hint, to30), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to30, 0, 0, 131070);
                }
                return C0589Fq2.a;
        }
    }
}
