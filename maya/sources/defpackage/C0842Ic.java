package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.compose.ui.viewinterop.a;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Map;

/* renamed from: Ic, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0842Ic extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public static final C0842Ic P = new C0842Ic(2, 0);
    public static final C0842Ic Q = new C0842Ic(2, 1);
    public static final C0842Ic R = new C0842Ic(2, 2);
    public static final C0842Ic S = new C0842Ic(2, 3);
    public static final C0842Ic T = new C0842Ic(2, 4);
    public static final C0842Ic U = new C0842Ic(2, 5);
    public static final C0842Ic V = new C0842Ic(2, 6);
    public static final C0842Ic W = new C0842Ic(2, 7);
    public static final C0842Ic X = new C0842Ic(2, 8);
    public static final C0842Ic Y = new C0842Ic(2, 9);
    public static final C0842Ic Z = new C0842Ic(2, 10);
    public static final C0842Ic a0 = new C0842Ic(2, 11);
    public static final C0842Ic b0 = new C0842Ic(2, 12);
    public static final C0842Ic c0 = new C0842Ic(2, 13);
    public static final C0842Ic d0 = new C0842Ic(2, 14);
    public static final C0842Ic e0 = new C0842Ic(2, 15);
    public static final C0842Ic f0 = new C0842Ic(2, 16);
    public static final C0842Ic g0 = new C0842Ic(2, 17);
    public static final C0842Ic h0 = new C0842Ic(2, 18);
    public static final C0842Ic i0 = new C0842Ic(2, 19);
    public static final C0842Ic j0 = new C0842Ic(2, 20);
    public static final C0842Ic k0 = new C0842Ic(2, 21);
    public static final C0842Ic l0 = new C0842Ic(2, 22);
    public static final C0842Ic m0 = new C0842Ic(2, 23);
    public static final C0842Ic n0 = new C0842Ic(2, 24);
    public static final C0842Ic o0 = new C0842Ic(2, 25);
    public static final C0842Ic p0 = new C0842Ic(2, 26);
    public static final C0842Ic q0 = new C0842Ic(2, 27);
    public static final C0842Ic r0 = new C0842Ic(2, 28);
    public static final C0842Ic s0 = new C0842Ic(2, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0842Ic(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                a.c((UD0) obj).setUpdateBlock((InterfaceC0543Ff0) obj2);
                return c0589Fq2;
            case 1:
                a.c((UD0) obj).setReleaseBlock((InterfaceC0543Ff0) obj2);
                return c0589Fq2;
            case 2:
                a.c((UD0) obj).setModifier((InterfaceC0216Cb1) obj2);
                return c0589Fq2;
            case 3:
                a.c((UD0) obj).setDensity((PW) obj2);
                return c0589Fq2;
            case 4:
                a.c((UD0) obj).setLifecycleOwner((InterfaceC9036zI0) obj2);
                return c0589Fq2;
            case 5:
                a.c((UD0) obj).setSavedStateRegistryOwner((InterfaceC7057rN1) obj2);
                return c0589Fq2;
            case 6:
                C6445ov2 c = a.c((UD0) obj);
                int ordinal = ((HD0) obj2).ordinal();
                if (ordinal == 0) {
                    i = 0;
                } else {
                    if (ordinal != 1) {
                        throw new RuntimeException();
                    }
                    i = 1;
                }
                c.setLayoutDirection(i);
                return c0589Fq2;
            case 7:
                long j = ((C0411Dy0) obj).a;
                long j2 = ((C0411Dy0) obj2).a;
                Map map = AbstractC2168Uv2.a;
                return AbstractC4833iT2.o(0.0f, 400.0f, new C0411Dy0(OX2.a(1, 1)), 1);
            case 8:
                O40 o40 = (O40) obj2;
                return Boolean.valueOf(((O40) obj) == o40 && o40 == O40.P);
            case 9:
                return Integer.valueOf(Math.round((1 + (((HD0) obj2) != HD0.N ? (-1.0f) * (-1) : -1.0f)) * (((Number) obj).intValue() / 2.0f)));
            case 10:
                String str = (String) obj;
                InterfaceC5079jT interfaceC5079jT = (InterfaceC5079jT) obj2;
                if (str.length() == 0) {
                    return interfaceC5079jT.toString();
                }
                return str + ", " + interfaceC5079jT;
            case 11:
                String str2 = (String) obj;
                InterfaceC0008Ab1 interfaceC0008Ab1 = (InterfaceC0008Ab1) obj2;
                if (str2.length() == 0) {
                    return interfaceC0008Ab1.toString();
                }
                return str2 + ", " + interfaceC0008Ab1;
            case 12:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_adult_birth_year_hint, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_adult_rated_title, to2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131070);
                }
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 e = FY2.e(d.h(c9113zb1, 0.0f, 440, 1), FY2.d(0, to3, 0, 1));
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to3, 0);
                    int i2 = to3.P;
                    InterfaceC3431ct1 n = to3.n();
                    InterfaceC0216Cb1 h = CP0.h(to3, e);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to3.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo0);
                    } else {
                        to3.o0();
                    }
                    YQ2.c(to3, JO.f, a);
                    YQ2.c(to3, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to3, i2, c6060nO);
                    }
                    YQ2.c(to3, JO.d, h);
                    String g = p13.g(R.string.settings_core_adult_rated_intro, to3);
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to3, 0, 0, 65530);
                    float f = 14;
                    String g2 = AT0.g(c9113zb1, f, to3, R.string.settings_core_adult_what_changes, to3);
                    C6655pl2 I2 = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to3, 0, 0, 65530);
                    float f2 = 6;
                    AbstractC5325kR2.g(0, to3, AT0.g(c9113zb1, f2, to3, R.string.settings_core_adult_changes_open, to3));
                    AbstractC5325kR2.g(0, to3, p13.g(R.string.settings_core_adult_changes_swear, to3));
                    AbstractC5325kR2.g(0, to3, p13.g(R.string.settings_core_adult_changes_no_lecture, to3));
                    String g3 = AT0.g(c9113zb1, f, to3, R.string.settings_core_adult_what_stays, to3);
                    C6655pl2 I3 = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to3, 0, 0, 65530);
                    AbstractC5325kR2.g(0, to3, AT0.g(c9113zb1, f2, to3, R.string.settings_core_adult_stays_never_starts, to3));
                    AbstractC5325kR2.g(0, to3, p13.g(R.string.settings_core_adult_stays_normal_phrase, to3));
                    AbstractC5325kR2.g(0, to3, p13.h(R.string.settings_core_adult_stays_minors, new Object[]{"18"}, to3));
                    AbstractC5325kR2.g(0, to3, p13.g(R.string.settings_core_adult_stays_no_pretend, to3));
                    AbstractC8216w03.a(to3, d.f(c9113zb1, f));
                    AbstractC5106jZ2.a(p13.g(R.string.settings_core_adult_speaker_warning, to3), null, EnumC2685Zv.O, to3, 384, 2);
                    to3.r(true);
                }
                return c0589Fq2;
            case 15:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_adult_confirm_title, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return c0589Fq2;
            case 16:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_adult_blocked_title, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_adult_terms_title, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_adult_age_title, to7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_adult_birth_year, to8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131070);
                }
                return c0589Fq2;
            case 20:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b("com.google.android.keep, com.termux…", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 6, 0, 131070);
                }
                return c0589Fq2;
            case 21:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to10.F()) {
                    to10.V();
                }
                return c0589Fq2;
            case 22:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to11.F()) {
                    to11.V();
                }
                return c0589Fq2;
            case 23:
                TO to12 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to12.F()) {
                    to12.V();
                } else {
                    AbstractC2020Tk2.b("Understand what they wrote and answer it properly, using what you know about me. Keep it short, warm and natural, in the language they wrote in. If it needs my decision, or you are not sure, say I will reply myself soon.", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 6, 0, 131070);
                }
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to13 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to13.F()) {
                    to13.V();
                } else {
                    AbstractC2020Tk2.b("Abhi busy hoon, thodi der me reply karta hoon.", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 6, 0, 131070);
                }
                return c0589Fq2;
            case 25:
                TO to14 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to14.F()) {
                    to14.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_autoreply_allow_hint, to14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131070);
                }
                return c0589Fq2;
            case 26:
                TO to15 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to15.F()) {
                    to15.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_autoreply_block_hint, to15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to15, 0, 0, 131070);
                }
                return c0589Fq2;
            case 27:
                TO to16 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to16.F()) {
                    to16.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_autoreply_confirm_title, to16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 0, 0, 131070);
                }
                return c0589Fq2;
            case 28:
                TO to17 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to17.F()) {
                    to17.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_autoreply_confirm_body, to17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to17, 0, 0, 131070);
                }
                return c0589Fq2;
            default:
                TO to18 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to18.F()) {
                    to18.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_home_box_pw, to18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to18, 0, 0, 131070);
                }
                return c0589Fq2;
        }
    }
}
