package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import java.io.File;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class IW1 {
    public static final C7259sB1 A;
    public static final C7259sB1 A0;
    public static final C7259sB1 B;
    public static final C7259sB1 B0;
    public static final C7259sB1 C;
    public static final C7259sB1 C0;
    public static final C7259sB1 D;
    public static final C7259sB1 D0;
    public static final C7259sB1 E;
    public static final C7259sB1 E0;
    public static final C7259sB1 F;
    public static final C7259sB1 F0;
    public static final C7259sB1 G;
    public static final C7259sB1 G0;
    public static final C7259sB1 H;
    public static final C7259sB1 H0;
    public static final C7259sB1 I;
    public static final C7259sB1 I0;
    public static final C7259sB1 J;
    public static final C7259sB1 J0;
    public static final C7259sB1 K;
    public static final C7259sB1 K0;
    public static final C7259sB1 L;
    public static final C7259sB1 L0;
    public static final C7259sB1 M;
    public static final C7259sB1 M0;
    public static final C7259sB1 N;
    public static final String N0;
    public static final C7259sB1 O;
    public static final C6534pH1 O0;
    public static final C7259sB1 P;
    public static final String P0;
    public static final C7259sB1 Q;
    public static final List Q0;
    public static final C7259sB1 R;
    public static final List R0;
    public static final C7259sB1 S;
    public static final List S0;
    public static final C7259sB1 T;
    public static final List T0;
    public static final C7259sB1 U;
    public static final List U0;
    public static final C7259sB1 V;
    public static volatile IW1 V0;
    public static final C7259sB1 W;
    public static final C7259sB1 X;
    public static final C7259sB1 Y;
    public static final C7259sB1 Z;
    public static final C7259sB1 a0;
    public static final C7259sB1 b0;
    public static final C7259sB1 c0;
    public static final C7259sB1 d0;
    public static final C7259sB1 e0;
    public static final C7259sB1 f0;
    public static final C7259sB1 g0;
    public static final C7259sB1 h0;
    public static final C7009rB1 i;
    public static final C7259sB1 i0;
    public static final C7259sB1 j;
    public static final C7259sB1 j0;
    public static final C7259sB1 k;
    public static final C7259sB1 k0;
    public static final C7259sB1 l;
    public static final C7259sB1 l0;
    public static final C7259sB1 m;
    public static final C7259sB1 m0;
    public static final C7259sB1 n;
    public static final C7259sB1 n0;
    public static final C7259sB1 o;
    public static final C7259sB1 o0;
    public static final C7259sB1 p;
    public static final C7259sB1 p0;
    public static final C7259sB1 q;
    public static final C7259sB1 q0;
    public static final C7259sB1 r;
    public static final C7259sB1 r0;
    public static final C7259sB1 s;
    public static final C7259sB1 s0;
    public static final C7259sB1 t;
    public static final C7259sB1 t0;
    public static final C7259sB1 u;
    public static final C7259sB1 u0;
    public static final C7259sB1 v;
    public static final C7259sB1 v0;
    public static final C7259sB1 w;
    public static final C7259sB1 w0;
    public static final C7259sB1 x;
    public static final C7259sB1 x0;
    public static final C7259sB1 y;
    public static final C7259sB1 y0;
    public static final C7259sB1 z;
    public static final C7259sB1 z0;
    public final Context a;
    public volatile boolean d;
    public final C6490p61 f;
    public static final UU1 g = new Object();
    public static final int h = 8;
    public final C0021Ae2 b = new C0021Ae2(new C5776mF1(this, 8));
    public final Set c = Collections.synchronizedSet(new HashSet());
    public final AS e = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));

    /* JADX WARN: Type inference failed for: r0v0, types: [UU1, java.lang.Object] */
    static {
        C5435kt0 c5435kt0 = new C5435kt0(11);
        C5690lu1 c5690lu1 = C5690lu1.m0;
        LV lv = AbstractC7349sY.b;
        C2192Vb2 a = AbstractC5565lP0.a();
        lv.getClass();
        i = new C7009rB1(c5435kt0, c5690lu1, AbstractC5815mP0.a(AbstractC6588pV.c(lv, a)));
        j = new C7259sB1("voice");
        k = new C7259sB1("model");
        l = new C7259sB1("coding_model");
        m = new C7259sB1("user_name");
        n = new C7259sB1("user_phone");
        o = new C7259sB1("user_gender");
        p = new C7259sB1("call_announce_enabled");
        q = new C7259sB1("call_sim_slot");
        r = new C7259sB1("youtube_channel");
        s = new C7259sB1("default_persona");
        t = new C7259sB1("girlfriend_mode");
        u = new C7259sB1("adult_birth_year");
        v = new C7259sB1("adult_age_ok");
        w = new C7259sB1("adult_terms_version");
        x = new C7259sB1("adult_ack_at");
        y = new C7259sB1("adult_rated_ack");
        z = new C7259sB1("r_rated_mode");
        A = new C7259sB1("memory_auto_save");
        B = new C7259sB1("persona_switch_delay");
        C = new C7259sB1("audio_media_mode");
        D = new C7259sB1("media_mode_all_v1");
        E = new C7259sB1("gf_default_new_install_v1");
        F = new C7259sB1("earpiece_mode");
        G = new C7259sB1("start_on_boot");
        H = new C7259sB1("echo_guard");
        I = new C7259sB1("awareness");
        J = new C7259sB1("awareness_sensitivity");
        K = new C7259sB1("awareness_follow_up_sec");
        L = new C7259sB1("awareness_owner_only");
        M = new C7259sB1("awareness_mute_media");
        N = new C7259sB1("awareness_jit_context");
        O = new C7259sB1("awareness_cloud_transcript");
        P = new C7259sB1("awareness_interjections");
        Q = new C7259sB1("emotive_mode");
        R = new C7259sB1("affective_dialog_insider");
        S = new C7259sB1("voice_engine_test");
        T = new C7259sB1("assistant_name");
        U = new C7259sB1("default_music_app");
        V = new C7259sB1("favorite_song");
        W = new C7259sB1("favorite_song_at");
        X = new C7259sB1("floating_orb_enabled");
        Y = new C7259sB1("friday_voice");
        Z = new C7259sB1("venom_voice");
        a0 = new C7259sB1("jarvis_voice");
        b0 = new C7259sB1("price_android");
        c0 = new C7259sB1("price_promax_monthly");
        d0 = new C7259sB1("price_promax_quarterly");
        e0 = new C7259sB1("price_promax_lifetime");
        f0 = new C7259sB1("price_buy_url");
        g0 = new C7259sB1("orb_style");
        h0 = new C7259sB1("avatar_character");
        i0 = new C7259sB1("wallpaper_character");
        j0 = new C7259sB1("overlay_character");
        k0 = new C7259sB1("orb_theme");
        l0 = new C7259sB1("orb_size_dp");
        m0 = new C7259sB1("orb_hud_main");
        n0 = new C7259sB1("orb_hud_core");
        o0 = new C7259sB1("orb_hud_rays_pct");
        p0 = new C7259sB1("orb_hud_ring");
        q0 = new C7259sB1("character_size_dp");
        r0 = new C7259sB1("home_uses_orb");
        s0 = new C7259sB1("avatar_on_low_ram");
        t0 = new C7259sB1("overlay_on_low_ram");
        u0 = new C7259sB1("edge_glow_enabled");
        v0 = new C7259sB1("language");
        w0 = new C7259sB1("country_code");
        x0 = new C7259sB1("vision_model");
        y0 = new C7259sB1("realistic_typing_enabled");
        z0 = new C7259sB1("realistic_typing_apps");
        A0 = new C7259sB1("typing_speed");
        B0 = new C7259sB1("coding_realistic_enabled");
        C0 = new C7259sB1("streak_count");
        D0 = new C7259sB1("last_open_day");
        E0 = new C7259sB1("license_key");
        F0 = new C7259sB1("license_last_verified");
        G0 = new C7259sB1("free_usage_date");
        H0 = new C7259sB1("free_usage_ms");
        I0 = new C7259sB1("session_envelope");
        J0 = new C7259sB1("session_cached_at");
        K0 = new C7259sB1("session_cached_elapsed");
        L0 = new C7259sB1("proof_envelope");
        M0 = new C7259sB1("proof_cached_at");
        N0 = SK.R(TK.m("com.google.android.keep", "com.google.android.apps.docs.editors.docs", "com.samsung.android.app.notes", "com.termux", "net.gsantner.markor", "com.foxdebug.acode", "org.jotdown.jota"), ",", null, null, null, 62);
        O0 = new C6534pH1("AIza[0-9A-Za-z_-]{35}|AQ\\.[0-9A-Za-z_.-]{20,}");
        YJ0 yj0 = YJ0.FAST;
        P0 = "models/gemini-3.1-flash-live-preview";
        Q0 = TK.m(new C1727Qp1("gemini-3.8-flash", "3.8 Flash"), new C1727Qp1("gemini-3.7-flash", "3.7 Flash"), new C1727Qp1("gemini-3.6-flash", "3.6 Flash"), new C1727Qp1("gemini-3.5-flash-lite", "3.5 Flash Lite"), new C1727Qp1("gemini-3.1-flash-lite", "3.1 Flash Lite"), new C1727Qp1("gemini-2.5-flash-lite", "2.5 Flash Lite"));
        R0 = TK.m(new C1727Qp1("youtube_music", "YT Music"), new C1727Qp1("spotify", "Spotify"), new C1727Qp1("youtube", "YouTube"));
        S0 = TK.m(new DT("91", "🇮🇳 India (+91)"), new DT("977", "🇳🇵 Nepal (+977)"), new DT("880", "🇧🇩 Bangladesh (+880)"), new DT("92", "🇵🇰 Pakistan (+92)"), new DT("94", "🇱🇰 Sri Lanka (+94)"), new DT("975", "🇧🇹 Bhutan (+975)"), new DT("960", "🇲🇻 Maldives (+960)"), new DT("93", "🇦🇫 Afghanistan (+93)"), new DT("971", "🇦🇪 UAE (+971)"), new DT("966", "🇸🇦 Saudi Arabia (+966)"), new DT("1", "🇺🇸 USA/Canada (+1)"), new DT("44", "🇬🇧 UK (+44)"));
        T0 = TK.m(new C7266sD0(80, "hinglish", "Hinglish (Hindi + English) — default", (String) null, "Hinglish", "Latin", false), new C7266sD0(80, "hi", "हिन्दी (Hindi)", "hi-IN", "Hindi", "Devanagari", false), new C7266sD0(64, "bho", "भोजपुरी (Bhojpuri)", (String) null, "Bhojpuri", "Devanagari", true), new C7266sD0(64, "bgc", "हरियाणवी (Haryanvi)", (String) null, "Haryanvi", "Devanagari", true), new C7266sD0(64, "raj", "राजस्थानी / मारवाड़ी (Rajasthani)", (String) null, "Rajasthani", "Devanagari", true), new C7266sD0(80, "en", "English (India)", "en-IN", "English", "Latin", false), new C7266sD0(80, "pa", "ਪੰਜਾਬੀ (Punjabi)", "pa", "Punjabi", "Gurmukhi", false), new C7266sD0(80, "bn", "বাংলা (Bengali)", "bn-IN", "Bengali", "Bengali", false), new C7266sD0(80, "bn_bd", "বাংলা — বাংলাদেশ (Bangla, Bangladesh)", "bn-BD", "Bengali (Bangladesh)", "Bengali", false), new C7266sD0(80, "as", "অসমীয়া (Assamese)", "as", "Assamese", "Bengali", false), new C7266sD0(80, "ne", "नेपाली (Nepali)", "ne-NP", "Nepali", "Devanagari", false), new C7266sD0(80, "ta", "தமிழ் (Tamil)", "ta-IN", "Tamil", "Tamil", false), new C7266sD0(80, "te", "తెలుగు (Telugu)", "te-IN", "Telugu", "Telugu", false), new C7266sD0(80, "mr", "मराठी (Marathi)", "mr-IN", "Marathi", "Devanagari", false), new C7266sD0(80, "gu", "ગુજરાતી (Gujarati)", "gu-IN", "Gujarati", "Gujarati", false), new C7266sD0(80, "kn", "ಕನ್ನಡ (Kannada)", "kn-IN", "Kannada", "Kannada", false), new C7266sD0(80, "ml", "മലയാളം (Malayalam)", "ml-IN", "Malayalam", "Malayalam", false), new C7266sD0(80, "or", "ଓଡ଼ିଆ (Odia)", "or-IN", "Odia", "Odia", false), new C7266sD0(80, "fa", "فارسی (Persian)", "fa-IR", "Persian", "Arabic", false), new C7266sD0(80, "fa_af", "دری (Dari — Afghanistan)", "fa-AF", "Dari", "Arabic", false), new C7266sD0("ur", "اردو (Urdu)", (String) null, "Urdu", "Arabic", "ur-PK", true));
        U0 = TK.m(new C1727Qp1("male", "Male"), new C1727Qp1("female", "Female"));
    }

    public IW1(Context context) {
        this.a = context;
        this.f = new C6490p61(((FU) UU1.a(g, context).O).c(), this, 2);
    }

    public static final String c(String str, JSONObject jSONObject) {
        return AbstractC1564Pa2.s0(jSONObject.optString(str, "")).toString();
    }

    public final void A() {
        String E2 = E("gemini_api_key");
        if (E2 == null) {
            E2 = "";
        }
        if (E2.length() == 0) {
            return;
        }
        m().edit().putString("gemini_api_key_hint", AbstractC1564Pa2.q0(4, E2)).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object B(CS cs) {
        C6340oV1 c6340oV1;
        int i2;
        String str;
        if (cs instanceof C6340oV1) {
            c6340oV1 = (C6340oV1) cs;
            int i3 = c6340oV1.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6340oV1.S = i3 - Integer.MIN_VALUE;
                Object obj = c6340oV1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c6340oV1.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    InterfaceC1047Kb0 c = ((FU) UU1.a(g, this.a).O).c();
                    c6340oV1.S = 1;
                    obj = AbstractC7070rQ2.i(c, c6340oV1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                C0224Cd1 c0224Cd1 = (C0224Cd1) obj;
                Integer num = (Integer) c0224Cd1.c(b0);
                int intValue = num == null ? num.intValue() : 0;
                Integer num2 = (Integer) c0224Cd1.c(c0);
                int intValue2 = num2 == null ? num2.intValue() : 0;
                Integer num3 = (Integer) c0224Cd1.c(d0);
                int intValue3 = num3 == null ? num3.intValue() : 0;
                str = (String) c0224Cd1.c(f0);
                if (str == null) {
                    str = "https://getmaya.online/android";
                }
                String str2 = str;
                Integer num4 = (Integer) c0224Cd1.c(e0);
                return new VU1(intValue, intValue2, intValue3, num4 == null ? num4.intValue() : 0, str2);
            }
        }
        c6340oV1 = new C6340oV1(this, cs);
        Object obj2 = c6340oV1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c6340oV1.S;
        if (i2 != 0) {
        }
        C0224Cd1 c0224Cd12 = (C0224Cd1) obj2;
        Integer num5 = (Integer) c0224Cd12.c(b0);
        if (num5 == null) {
        }
        Integer num22 = (Integer) c0224Cd12.c(c0);
        if (num22 == null) {
        }
        Integer num32 = (Integer) c0224Cd12.c(d0);
        if (num32 == null) {
        }
        str = (String) c0224Cd12.c(f0);
        if (str == null) {
        }
        String str22 = str;
        Integer num42 = (Integer) c0224Cd12.c(e0);
        return new VU1(intValue, intValue2, intValue3, num42 == null ? num42.intValue() : 0, str22);
    }

    public final void C() {
        if (this.d) {
            return;
        }
        KX2.d(this.e, null, 0, new C6590pV1(this, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, SG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(CS cs) {
        C6840qV1 c6840qV1;
        int i2;
        SG1 sg1;
        if (cs instanceof C6840qV1) {
            c6840qV1 = (C6840qV1) cs;
            int i3 = c6840qV1.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6840qV1.T = i3 - Integer.MIN_VALUE;
                Object obj = c6840qV1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c6840qV1.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    long epochDay = LocalDate.now().toEpochDay();
                    ?? obj2 = new Object();
                    obj2.N = 1;
                    C2258Vs0 a = UU1.a(g, this.a);
                    C7089rV1 c7089rV1 = new C7089rV1(obj2, epochDay, null);
                    c6840qV1.Q = obj2;
                    c6840qV1.T = 1;
                    if (DT2.c(a, c7089rV1, c6840qV1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    sg1 = obj2;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sg1 = c6840qV1.Q;
                    LX2.c(obj);
                }
                return new Integer(sg1.N);
            }
        }
        c6840qV1 = new C6840qV1(this, cs);
        Object obj3 = c6840qV1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c6840qV1.T;
        if (i2 != 0) {
        }
        return new Integer(sg1.N);
    }

    public final String E(String str) {
        try {
            return m().getString(str, null);
        } catch (Exception e) {
            W(str, e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r6v2, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(int i2, int i3, CS cs) {
        C7339sV1 c7339sV1;
        int i4;
        if (cs instanceof C7339sV1) {
            c7339sV1 = (C7339sV1) cs;
            int i5 = c7339sV1.S;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c7339sV1.S = i5 - Integer.MIN_VALUE;
                Object obj = c7339sV1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i4 = c7339sV1.S;
                if (i4 != 0) {
                    LX2.c(obj);
                    UU1 uu1 = g;
                    uu1.getClass();
                    if (1900 > i2 || i2 > i3 || i3 - i2 < 18) {
                        return Boolean.FALSE;
                    }
                    C2258Vs0 a = UU1.a(uu1, this.a);
                    ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                    c7339sV1.S = 1;
                    if (DT2.c(a, abstractC8122vd2, c7339sV1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return Boolean.TRUE;
            }
        }
        c7339sV1 = new C7339sV1(this, cs);
        Object obj2 = c7339sV1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i4 = c7339sV1.S;
        if (i4 != 0) {
        }
        return Boolean.TRUE;
    }

    public final boolean G(String str, String str2) {
        boolean commit = m().edit().putString("agentic_llm_key_wrapped", str).putString("agentic_llm_key_hint", str2).remove("agentic_llm_api_key").commit();
        if (commit) {
            B7.d.a();
        }
        return commit;
    }

    public final void H(String str) {
        SharedPreferences.Editor edit = m().edit();
        g.getClass();
        edit.putString("gemini_api_key", UU1.h(str)).apply();
        C();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I(String str, CS cs) {
        C8339wV1 c8339wV1;
        int i2;
        IW1 iw1;
        if (cs instanceof C8339wV1) {
            c8339wV1 = (C8339wV1) cs;
            int i3 = c8339wV1.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8339wV1.T = i3 - Integer.MIN_VALUE;
                Object obj = c8339wV1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c8339wV1.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    C2258Vs0 a = UU1.a(g, this.a);
                    C8589xV1 c8589xV1 = new C8589xV1(str, null);
                    c8339wV1.Q = this;
                    c8339wV1.T = 1;
                    if (DT2.c(a, c8589xV1, c8339wV1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    iw1 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iw1 = c8339wV1.Q;
                    LX2.c(obj);
                }
                iw1.C();
                return C0589Fq2.a;
            }
        }
        c8339wV1 = new C8339wV1(this, cs);
        Object obj2 = c8339wV1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c8339wV1.T;
        if (i2 != 0) {
        }
        iw1.C();
        return C0589Fq2.a;
    }

    public final Object J(boolean z2, CS cs) {
        return DT2.c(UU1.a(g, this.a), new QV1(z2, null), cs);
    }

    public final Object K(boolean z2, CS cs) {
        return DT2.c(UU1.a(g, this.a), new UV1(z2, null), cs);
    }

    public final Object L(EnumC4457gz0 enumC4457gz0, CS cs) {
        return DT2.c(UU1.a(g, this.a), new VV1(enumC4457gz0, null), cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object M(String str, CS cs) {
        WV1 wv1;
        int i2;
        IW1 iw1;
        if (cs instanceof WV1) {
            wv1 = (WV1) cs;
            int i3 = wv1.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wv1.U = i3 - Integer.MIN_VALUE;
                Object obj = wv1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = wv1.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    C2258Vs0 a = UU1.a(g, this.a);
                    XV1 xv1 = new XV1(str, null);
                    wv1.Q = this;
                    wv1.R = str;
                    wv1.U = 1;
                    obj = DT2.c(a, xv1, wv1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    iw1 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = wv1.R;
                    iw1 = wv1.Q;
                    LX2.c(obj);
                }
                Object obj2 = C6425oq2.a;
                Context context = iw1.a;
                synchronized (C6425oq2.a) {
                    try {
                        C6425oq2.g(context).edit().putString("conversation_language", str).apply();
                    } catch (Throwable unused) {
                    }
                    C6425oq2.c = true;
                    C6425oq2.b = true;
                    M92 m92 = C6425oq2.d;
                    Object obj3 = C6425oq2.a;
                    EnumC5425kq2 h2 = C6425oq2.h(C6425oq2.a(context), str);
                    m92.getClass();
                    m92.j(null, h2);
                }
                return obj;
            }
        }
        wv1 = new WV1(this, cs);
        Object obj4 = wv1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = wv1.U;
        if (i2 != 0) {
        }
        Object obj22 = C6425oq2.a;
        Context context2 = iw1.a;
        synchronized (C6425oq2.a) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(8:5|6|(1:(1:9)(2:18|19))(2:20|(1:22)(1:23))|10|11|12|13|14))|24|6|(0)(0)|10|11|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object N(String str, long j2, CS cs) {
        YV1 yv1;
        int i2;
        IW1 iw1;
        if (cs instanceof YV1) {
            yv1 = (YV1) cs;
            int i3 = yv1.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                yv1.V = i3 - Integer.MIN_VALUE;
                Object obj = yv1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = yv1.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    C2258Vs0 a = UU1.a(g, this.a);
                    ZV1 zv1 = new ZV1(str, j2, null);
                    yv1.Q = this;
                    yv1.R = str;
                    yv1.S = j2;
                    yv1.V = 1;
                    if (DT2.c(a, zv1, yv1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    iw1 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j2 = yv1.S;
                    str = yv1.R;
                    iw1 = yv1.Q;
                    LX2.c(obj);
                }
                List list = AX1.a;
                AX1.a(iw1.a, "license_key", str);
                Context context = iw1.a;
                Long l2 = new Long(j2);
                SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences("maya_settings_shadow", 0).edit();
                edit.putLong("license_last_verified", l2.longValue());
                edit.apply();
                return C0589Fq2.a;
            }
        }
        yv1 = new YV1(this, cs);
        Object obj2 = yv1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = yv1.V;
        if (i2 != 0) {
        }
        List list2 = AX1.a;
        AX1.a(iw1.a, "license_key", str);
        Context context2 = iw1.a;
        Long l22 = new Long(j2);
        SharedPreferences.Editor edit2 = context2.getApplicationContext().getSharedPreferences("maya_settings_shadow", 0).edit();
        edit2.putLong("license_last_verified", l22.longValue());
        edit2.apply();
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O(boolean z2, CS cs) {
        C2838aW1 c2838aW1;
        int i2;
        IW1 iw1;
        if (cs instanceof C2838aW1) {
            c2838aW1 = (C2838aW1) cs;
            int i3 = c2838aW1.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2838aW1.U = i3 - Integer.MIN_VALUE;
                Object obj = c2838aW1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c2838aW1.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    C2258Vs0 a = UU1.a(g, this.a);
                    C3089bW1 c3089bW1 = new C3089bW1(z2, null);
                    c2838aW1.Q = this;
                    c2838aW1.R = z2;
                    c2838aW1.U = 1;
                    if (DT2.c(a, c3089bW1, c2838aW1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    iw1 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z2 = c2838aW1.R;
                    iw1 = c2838aW1.Q;
                    LX2.c(obj);
                }
                Z71 l2 = Z71.r.l(iw1.a);
                l2.k = z2;
                l2.l = false;
                l2.o = 0;
                return C0589Fq2.a;
            }
        }
        c2838aW1 = new C2838aW1(this, cs);
        Object obj2 = c2838aW1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c2838aW1.U;
        if (i2 != 0) {
        }
        Z71 l22 = Z71.r.l(iw1.a);
        l22.k = z2;
        l22.l = false;
        l22.o = 0;
        return C0589Fq2.a;
    }

    public final Object P(boolean z2, CS cs) {
        return DT2.c(UU1.a(g, this.a), new C5093jW1(z2, null), cs);
    }

    public final Object Q(boolean z2, CS cs) {
        return DT2.c(UU1.a(g, this.a), new C7343sW1(z2, null), cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object R(String str, CS cs) {
        C7843uW1 c7843uW1;
        int i2;
        String i3;
        IW1 iw1;
        if (cs instanceof C7843uW1) {
            c7843uW1 = (C7843uW1) cs;
            int i4 = c7843uW1.U;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c7843uW1.U = i4 - Integer.MIN_VALUE;
                Object obj = c7843uW1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7843uW1.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    UU1 uu1 = g;
                    uu1.getClass();
                    i3 = UU1.i(str);
                    C2258Vs0 a = UU1.a(uu1, this.a);
                    C8093vW1 c8093vW1 = new C8093vW1(i3, null);
                    c7843uW1.Q = this;
                    c7843uW1.R = i3;
                    c7843uW1.U = 1;
                    if (DT2.c(a, c8093vW1, c7843uW1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    iw1 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c7843uW1.R;
                    iw1 = c7843uW1.Q;
                    LX2.c(obj);
                }
                List list = AX1.a;
                AX1.a(iw1.a, "user_gender", i3);
                return C0589Fq2.a;
            }
        }
        c7843uW1 = new C7843uW1(this, cs);
        Object obj2 = c7843uW1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7843uW1.U;
        if (i2 != 0) {
        }
        List list2 = AX1.a;
        AX1.a(iw1.a, "user_gender", i3);
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object S(String str, CS cs) {
        C8343wW1 c8343wW1;
        int i2;
        String str2;
        IW1 iw1;
        if (cs instanceof C8343wW1) {
            c8343wW1 = (C8343wW1) cs;
            int i3 = c8343wW1.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8343wW1.U = i3 - Integer.MIN_VALUE;
                Object obj = c8343wW1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c8343wW1.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    AbstractC8932ys2 a = AbstractC9182zs2.a(str, GD1.a("ownerMode"));
                    if (a instanceof C8432ws2) {
                        str2 = ((C8432ws2) a).a;
                    } else {
                        if (!a.equals(C8682xs2.a)) {
                            throw new RuntimeException();
                        }
                        str2 = "";
                    }
                    C2258Vs0 a2 = UU1.a(g, this.a);
                    C8593xW1 c8593xW1 = new C8593xW1(str2, null);
                    c8343wW1.Q = this;
                    c8343wW1.R = str2;
                    c8343wW1.U = 1;
                    if (DT2.c(a2, c8593xW1, c8343wW1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    iw1 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = c8343wW1.R;
                    iw1 = c8343wW1.Q;
                    LX2.c(obj);
                }
                List list = AX1.a;
                AX1.a(iw1.a, "user_name", str2);
                iw1.C();
                return C0589Fq2.a;
            }
        }
        c8343wW1 = new C8343wW1(this, cs);
        Object obj2 = c8343wW1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c8343wW1.U;
        if (i2 != 0) {
        }
        List list2 = AX1.a;
        AX1.a(iw1.a, "user_name", str2);
        iw1.C();
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object T(String str, CS cs) {
        C8843yW1 c8843yW1;
        int i2;
        String p02;
        IW1 iw1;
        if (cs instanceof C8843yW1) {
            c8843yW1 = (C8843yW1) cs;
            int i3 = c8843yW1.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8843yW1.U = i3 - Integer.MIN_VALUE;
                Object obj = c8843yW1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c8843yW1.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    p02 = AbstractC1564Pa2.p0(24, AbstractC1564Pa2.s0(str).toString());
                    C2258Vs0 a = UU1.a(g, this.a);
                    C9093zW1 c9093zW1 = new C9093zW1(p02, null);
                    c8843yW1.Q = this;
                    c8843yW1.R = p02;
                    c8843yW1.U = 1;
                    if (DT2.c(a, c9093zW1, c8843yW1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    iw1 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p02 = c8843yW1.R;
                    iw1 = c8843yW1.Q;
                    LX2.c(obj);
                }
                List list = AX1.a;
                AX1.a(iw1.a, "user_phone", p02);
                return C0589Fq2.a;
            }
        }
        c8843yW1 = new C8843yW1(this, cs);
        Object obj2 = c8843yW1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c8843yW1.U;
        if (i2 != 0) {
        }
        List list2 = AX1.a;
        AX1.a(iw1.a, "user_phone", p02);
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object U(String str, CS cs) {
        DW1 dw1;
        int i2;
        IW1 iw1;
        if (cs instanceof DW1) {
            dw1 = (DW1) cs;
            int i3 = dw1.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dw1.T = i3 - Integer.MIN_VALUE;
                Object obj = dw1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = dw1.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    C2258Vs0 a = UU1.a(g, this.a);
                    EW1 ew1 = new EW1(str, null);
                    dw1.Q = this;
                    dw1.T = 1;
                    if (DT2.c(a, ew1, dw1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    iw1 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iw1 = dw1.Q;
                    LX2.c(obj);
                }
                iw1.C();
                return C0589Fq2.a;
            }
        }
        dw1 = new DW1(this, cs);
        Object obj2 = dw1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = dw1.T;
        if (i2 != 0) {
        }
        iw1.C();
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object V(CS cs) {
        FW1 fw1;
        int i2;
        if (cs instanceof FW1) {
            fw1 = (FW1) cs;
            int i3 = fw1.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fw1.S = i3 - Integer.MIN_VALUE;
                Object obj = fw1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = fw1.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    InterfaceC1047Kb0 c = ((FU) UU1.a(g, this.a).O).c();
                    fw1.S = 1;
                    obj = AbstractC7070rQ2.i(c, fw1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                Boolean bool = (Boolean) ((C0224Cd1) obj).c(Q);
                return Boolean.valueOf(bool == null ? bool.booleanValue() : false);
            }
        }
        fw1 = new FW1(this, cs);
        Object obj2 = fw1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = fw1.S;
        if (i2 != 0) {
        }
        Boolean bool2 = (Boolean) ((C0224Cd1) obj2).c(Q);
        return Boolean.valueOf(bool2 == null ? bool2.booleanValue() : false);
    }

    public final void W(String str, Exception exc) {
        if (this.c.add(str)) {
            try {
                File file = W5.a;
                String p02 = AbstractC1564Pa2.p0(24, str);
                String simpleName = exc.getClass().getSimpleName();
                String message = exc.getMessage();
                W5.c("SETTINGS secure value unreadable key=" + p02 + " " + simpleName + ": " + (message != null ? AbstractC1564Pa2.p0(60, message) : null));
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x009e, code lost:
    
        if (r11 == r9) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j2, long j3, CS cs) {
        WU1 wu1;
        int i2;
        int i3;
        IW1 iw1;
        long j4;
        long j5;
        boolean b;
        if (cs instanceof WU1) {
            wu1 = (WU1) cs;
            int i4 = wu1.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                wu1.V = i4 - Integer.MIN_VALUE;
                Object obj = wu1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = wu1.V;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                i3 = 1;
                UU1 uu1 = g;
                if (i2 != 0) {
                    LX2.c(obj);
                    InterfaceC1047Kb0 c = ((FU) UU1.a(uu1, this.a).O).c();
                    wu1.Q = this;
                    wu1.R = j2;
                    wu1.S = j3;
                    wu1.V = 1;
                    obj = AbstractC7070rQ2.i(c, wu1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    iw1 = this;
                    j4 = j3;
                    j5 = j2;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j4 = wu1.S;
                    j5 = wu1.R;
                    iw1 = wu1.Q;
                    LX2.c(obj);
                }
                C0224Cd1 c0224Cd1 = (C0224Cd1) obj;
                b = TX2.b(c0224Cd1.c(E), Boolean.TRUE);
                boolean z2 = c0224Cd1.c(t) == null;
                if (!b) {
                    if (!z2) {
                        if (j5 > 0 && j4 > 0) {
                        }
                    }
                    i3 = 2;
                    if (i3 == 3) {
                        return c0589Fq2;
                    }
                    C2258Vs0 a = UU1.a(uu1, iw1.a);
                    XU1 xu1 = new XU1(i3, null);
                    wu1.Q = null;
                    wu1.V = 2;
                    return DT2.c(a, xu1, wu1) == enumC7579tT ? enumC7579tT : c0589Fq2;
                }
                i3 = 3;
                if (i3 == 3) {
                }
            }
        }
        wu1 = new WU1(this, cs);
        Object obj2 = wu1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = wu1.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        i3 = 1;
        UU1 uu12 = g;
        if (i2 != 0) {
        }
        C0224Cd1 c0224Cd12 = (C0224Cd1) obj2;
        b = TX2.b(c0224Cd12.c(E), Boolean.TRUE);
        if (c0224Cd12.c(t) == null) {
        }
        if (!b) {
        }
        i3 = 3;
        if (i3 == 3) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0189 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:14:0x0030, B:15:0x0183, B:17:0x0189), top: B:13:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0175 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #1 {all -> 0x0049, blocks: (B:28:0x0044, B:29:0x0169, B:31:0x0175, B:37:0x0051, B:38:0x0150, B:40:0x015c), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x015c A[Catch: all -> 0x0049, TryCatch #1 {all -> 0x0049, blocks: (B:28:0x0044, B:29:0x0169, B:31:0x0175, B:37:0x0051, B:38:0x0150, B:40:0x015c), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v21, types: [IW1] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(JSONObject jSONObject, CS cs) {
        YU1 yu1;
        ?? r3;
        IW1 iw1;
        IW1 iw12;
        String c;
        String c2;
        try {
            if (cs instanceof YU1) {
                yu1 = (YU1) cs;
                int i2 = yu1.U;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    yu1.U = i2 - Integer.MIN_VALUE;
                    Object obj = yu1.S;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    r3 = yu1.U;
                    if (r3 != 0) {
                        LX2.c(obj);
                        this.d = true;
                        try {
                            String c3 = c("geminiKey", jSONObject);
                            if (c3.length() > 0) {
                                H(c3);
                            }
                            String c4 = c("fallbackGeminiKey", jSONObject);
                            if (c4.length() > 0) {
                                SharedPreferences.Editor edit = m().edit();
                                g.getClass();
                                edit.putString("gemini_api_key_issued", UU1.h(c4)).apply();
                            }
                            String c5 = c("youtubeKey", jSONObject);
                            if (c5.length() > 0) {
                                SharedPreferences.Editor edit2 = m().edit();
                                g.getClass();
                                edit2.putString("youtube_api_key", UU1.h(c5)).apply();
                                C();
                            }
                            String c6 = c("groqKey", jSONObject);
                            if (c6.length() > 0) {
                                m().edit().putString("groq_api_key", AbstractC1564Pa2.s0(c6).toString()).apply();
                                C();
                            }
                            String c7 = c("openrouterKey", jSONObject);
                            if (c7.length() > 0) {
                                m().edit().putString("openrouter_api_key", AbstractC1564Pa2.s0(c7).toString()).apply();
                                C();
                            }
                            String c8 = c("mapsKey", jSONObject);
                            if (c8.length() > 0) {
                                m().edit().putString("maps_api_key", AbstractC1564Pa2.s0(c8).toString()).apply();
                                C();
                            }
                            String c9 = c("userName", jSONObject);
                            if (c9.length() > 0) {
                                yu1.Q = this;
                                yu1.R = jSONObject;
                                yu1.U = 1;
                                if (S(c9, yu1) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                            iw12 = this;
                        } catch (Throwable th) {
                            th = th;
                            iw1 = this;
                            iw1.d = false;
                            throw th;
                        }
                    } else {
                        if (r3 != 1) {
                            if (r3 != 2) {
                                if (r3 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                jSONObject = yu1.R;
                                iw1 = yu1.Q;
                                try {
                                    LX2.c(obj);
                                    if (jSONObject.has("opsEnabled")) {
                                        CP k2 = CP.T.k(iw1.a);
                                        ((SharedPreferences) k2.O).edit().putBoolean("server_enabled", jSONObject.optBoolean("opsEnabled", true)).apply();
                                    }
                                    iw1.d = false;
                                    return C0589Fq2.a;
                                } catch (Throwable th2) {
                                    th = th2;
                                    iw1.d = false;
                                    throw th;
                                }
                            }
                            jSONObject = yu1.R;
                            IW1 iw13 = yu1.Q;
                            LX2.c(obj);
                            r3 = iw13;
                            c2 = c("youtubeChannel", jSONObject);
                            if (c2.length() > 0) {
                                yu1.Q = r3;
                                yu1.R = jSONObject;
                                yu1.U = 3;
                                if (r3.U(c2, yu1) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                            iw1 = r3;
                            if (jSONObject.has("opsEnabled")) {
                            }
                            iw1.d = false;
                            return C0589Fq2.a;
                        }
                        jSONObject = yu1.R;
                        IW1 iw14 = yu1.Q;
                        LX2.c(obj);
                        iw12 = iw14;
                    }
                    c = c("assistantName", jSONObject);
                    r3 = iw12;
                    if (c.length() > 0) {
                        yu1.Q = iw12;
                        yu1.R = jSONObject;
                        yu1.U = 2;
                        Object I2 = iw12.I(c, yu1);
                        r3 = iw12;
                        if (I2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    c2 = c("youtubeChannel", jSONObject);
                    if (c2.length() > 0) {
                    }
                    iw1 = r3;
                    if (jSONObject.has("opsEnabled")) {
                    }
                    iw1.d = false;
                    return C0589Fq2.a;
                }
            }
            if (r3 != 0) {
            }
            c = c("assistantName", jSONObject);
            r3 = iw12;
            if (c.length() > 0) {
            }
            c2 = c("youtubeChannel", jSONObject);
            if (c2.length() > 0) {
            }
            iw1 = r3;
            if (jSONObject.has("opsEnabled")) {
            }
            iw1.d = false;
            return C0589Fq2.a;
        } catch (Throwable th3) {
            th = th3;
            iw1 = r3;
        }
        yu1 = new YU1(this, cs);
        Object obj2 = yu1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        r3 = yu1.U;
    }

    public final ArrayList d() {
        List j2 = j();
        ArrayList arrayList = new ArrayList();
        for (Object obj : j2) {
            if (!TX2.b(((C5188ju0) obj).c, "pollinations")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        Set set = C4363gb2.h;
        List o2 = q() ? o() : Collections.singletonList(new C4363gb2((String) null, "Gemini (default)", "", "", "", "gemini", 65));
        C1543Ov1 c1543Ov1 = C1543Ov1.a;
        long currentTimeMillis = System.currentTimeMillis();
        Context context = this.a;
        C4363gb2 c4363gb2 = null;
        if (OR2.f(context)) {
            if (C1543Ov1.d == null) {
                C1543Ov1.d = context.getApplicationContext();
            }
            if (!C1543Ov1.h().f(currentTimeMillis)) {
                c4363gb2 = new C4363gb2("maya-agentic-plan", "MAYA Agentic Plan", "", "", "deepseek-flash", "maya", 64);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : o2) {
            if (!((C4363gb2) obj).c()) {
                arrayList.add(obj);
            }
        }
        return c4363gb2 != null ? SK.d0(arrayList, Collections.singletonList(c4363gb2)) : arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        C3085bV1 c3085bV1;
        int i2;
        if (cs instanceof C3085bV1) {
            c3085bV1 = (C3085bV1) cs;
            int i3 = c3085bV1.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3085bV1.S = i3 - Integer.MIN_VALUE;
                Object obj = c3085bV1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c3085bV1.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    InterfaceC1047Kb0 c = ((FU) UU1.a(g, this.a).O).c();
                    c3085bV1.S = 1;
                    obj = AbstractC7070rQ2.i(c, c3085bV1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                Long l2 = (Long) ((C0224Cd1) obj).c(W);
                return new Long(l2 == null ? l2.longValue() : 0L);
            }
        }
        c3085bV1 = new C3085bV1(this, cs);
        Object obj2 = c3085bV1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c3085bV1.S;
        if (i2 != 0) {
        }
        Long l22 = (Long) ((C0224Cd1) obj2).c(W);
        return new Long(l22 == null ? l22.longValue() : 0L);
    }

    public final String g() {
        String E2 = E("gemini_api_key");
        if (E2 == null) {
            E2 = "";
        }
        g.getClass();
        String h2 = UU1.h(E2);
        if (h2.length() > 0) {
            return h2;
        }
        String E3 = E("gemini_api_key_issued");
        if (E3 == null) {
            E3 = "";
        }
        String h3 = UU1.h(E3);
        return (h3.length() <= 0 || !v()) ? "" : h3;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(CS cs) {
        C3586dV1 c3586dV1;
        int i2;
        String str;
        if (cs instanceof C3586dV1) {
            c3586dV1 = (C3586dV1) cs;
            int i3 = c3586dV1.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3586dV1.S = i3 - Integer.MIN_VALUE;
                Object obj = c3586dV1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c3586dV1.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    c3586dV1.S = 1;
                    obj = AbstractC7070rQ2.i(new C4987j6(((FU) UU1.a(g, this.a).O).c(), 11), c3586dV1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                str = (String) c1727Qp1.N;
                long longValue = ((Number) c1727Qp1.O).longValue();
                if (!TX2.b(str, LocalDate.now().toString())) {
                    longValue = 0;
                }
                return new Long(BU2.f(600000 - longValue, 0L));
            }
        }
        c3586dV1 = new C3586dV1(this, cs);
        Object obj2 = c3586dV1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c3586dV1.S;
        if (i2 != 0) {
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) obj2;
        str = (String) c1727Qp12.N;
        long longValue2 = ((Number) c1727Qp12.O).longValue();
        if (!TX2.b(str, LocalDate.now().toString())) {
        }
        return new Long(BU2.f(600000 - longValue2, 0L));
    }

    public final String i() {
        String E2 = E("groq_api_key");
        String obj = E2 != null ? AbstractC1564Pa2.s0(E2).toString() : null;
        return obj == null ? "" : obj;
    }

    public final List j() {
        String E2 = E("image_providers_json");
        if (E2 == null) {
            E2 = "";
        }
        H30 h30 = H30.N;
        try {
            if (AbstractC2396Xa2.p(E2)) {
                return h30;
            }
            JSONArray jSONArray = new JSONArray(E2);
            C9204zy0 v2 = BU2.v(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(UK.t(v2, 10));
            C8954yy0 it = v2.iterator();
            while (it.P) {
                JSONObject jSONObject = jSONArray.getJSONObject(it.a());
                arrayList.add(new C5188ju0(jSONObject.optString("id", UUID.randomUUID().toString()), jSONObject.optString("tag"), jSONObject.optString("kind", "openai"), jSONObject.optString("baseUrl"), jSONObject.optString("apiKey"), jSONObject.optString("model"), jSONObject.optBoolean("enabled", true)));
            }
            return arrayList;
        } catch (Exception unused) {
            return h30;
        }
    }

    public final Object k(CS cs) {
        return AbstractC7070rQ2.i(new C4987j6(((FU) UU1.a(g, this.a).O).c(), 12), cs);
    }

    public final String l() {
        String E2 = E("openrouter_api_key");
        String obj = E2 != null ? AbstractC1564Pa2.s0(E2).toString() : null;
        return obj == null ? "" : obj;
    }

    public final SharedPreferences m() {
        return (SharedPreferences) this.b.getValue();
    }

    public final Object n(DS ds) {
        return AbstractC7070rQ2.i(new C4987j6(((FU) UU1.a(g, this.a).O).c(), 14), ds);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [H30] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    public final List o() {
        Set set = C4363gb2.h;
        String E2 = E("subagent_keys_json");
        if (E2 == null) {
            E2 = "";
        }
        boolean p2 = AbstractC2396Xa2.p(E2);
        ?? r3 = H30.N;
        if (!p2) {
            try {
                JSONArray jSONArray = new JSONArray(E2);
                r3 = new ArrayList(jSONArray.length());
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    if (optJSONObject != null) {
                        try {
                            r3.add(AbstractC6209nz0.c(optJSONObject));
                        } catch (Exception unused) {
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        }
        if (!r3.isEmpty()) {
            return r3;
        }
        C5040jJ0 c5040jJ0 = new C5040jJ0();
        String i3 = i();
        String str = AbstractC2396Xa2.p(i3) ^ true ? i3 : null;
        if (str != null) {
            c5040jJ0.add(new C4363gb2((String) null, "Groq", "https://api.groq.com/openai/v1", str, "openai/gpt-oss-120b", (String) null, 97));
        }
        String l2 = l();
        String str2 = AbstractC2396Xa2.p(l2) ^ true ? l2 : null;
        if (str2 != null) {
            c5040jJ0.add(new C4363gb2((String) null, "OpenRouter", "https://openrouter.ai/api/v1", str2, "meta-llama/llama-3.3-70b-instruct", (String) null, 97));
        }
        c5040jJ0.add(new C4363gb2((String) null, "Gemini (default)", "", "", "", "gemini", 65));
        return AbstractC4716i03.e(c5040jJ0);
    }

    public final EnumC5114jb2 p() {
        Object obj;
        C0779Hm0 c0779Hm0 = EnumC5114jb2.O;
        String E2 = E("subagent_spread");
        c0779Hm0.getClass();
        Iterator it = EnumC5114jb2.S.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((EnumC5114jb2) obj).N, E2)) {
                break;
            }
        }
        EnumC5114jb2 enumC5114jb2 = (EnumC5114jb2) obj;
        return enumC5114jb2 == null ? EnumC5114jb2.P : enumC5114jb2;
    }

    public final boolean q() {
        try {
            return m().getBoolean("subagent_use_custom", false);
        } catch (Exception e) {
            W("subagent_use_custom", e);
            return false;
        }
    }

    public final String r() {
        String E2 = E("gemini_api_key");
        return E2 == null ? "" : E2;
    }

    public final boolean s() {
        String E2 = E("agentic_llm_key_wrapped");
        if (E2 == null) {
            E2 = "";
        }
        if (E2.length() <= 0) {
            String E3 = E("agentic_llm_api_key");
            if ((E3 != null ? E3 : "").length() <= 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean t() {
        String E2 = E("gemini_api_key");
        if (E2 == null) {
            E2 = "";
        }
        if (E2.length() <= 0) {
            String E3 = E("gemini_api_key_hint");
            if ((E3 != null ? E3 : "").length() <= 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean u() {
        String E2 = E("gemini_api_key_issued");
        if (E2 == null) {
            E2 = "";
        }
        g.getClass();
        return UU1.h(E2).length() > 0 && !v();
    }

    public final boolean v() {
        long j2;
        long j3;
        C1727Qp1 c1727Qp1;
        int[] iArr = C0723Gy0.a;
        long a = C0723Gy0.a(this.a);
        if (a == 0) {
            c1727Qp1 = new C1727Qp1(0L, 0L);
        } else {
            try {
                j2 = m().getLong("attested_contact_at", 0L);
            } catch (Exception e) {
                W("attested_contact_at", e);
                j2 = 0;
            }
            if (j2 == 0) {
                c1727Qp1 = new C1727Qp1(0L, 0L);
            } else {
                Long valueOf = Long.valueOf(j2 ^ a);
                try {
                    j3 = m().getLong("attested_contact_elapsed", 0L);
                } catch (Exception e2) {
                    W("attested_contact_elapsed", e2);
                    j3 = 0;
                }
                c1727Qp1 = new C1727Qp1(valueOf, Long.valueOf(a ^ j3));
            }
        }
        long longValue = ((Number) c1727Qp1.N).longValue();
        long longValue2 = ((Number) c1727Qp1.O).longValue();
        if (longValue <= 0) {
            x();
            return true;
        }
        SecureRandom secureRandom = AbstractC5036jI0.a;
        long currentTimeMillis = System.currentTimeMillis();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (longValue <= 0 || longValue > 120000 + currentTimeMillis) {
            return false;
        }
        long j4 = elapsedRealtime - longValue2;
        return Math.max((j4 > 0L ? 1 : (j4 == 0L ? 0 : -1)) >= 0 ? longValue + j4 : Long.MIN_VALUE, currentTimeMillis) < 604800000 + longValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(CS cs) {
        C5089jV1 c5089jV1;
        int i2;
        if (cs instanceof C5089jV1) {
            c5089jV1 = (C5089jV1) cs;
            int i3 = c5089jV1.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5089jV1.S = i3 - Integer.MIN_VALUE;
                Object obj = c5089jV1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c5089jV1.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    InterfaceC1047Kb0 c = ((FU) UU1.a(g, this.a).O).c();
                    c5089jV1.S = 1;
                    obj = AbstractC7070rQ2.i(c, c5089jV1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                String str = (String) ((C0224Cd1) obj).c(v0);
                return str != null ? "hinglish" : str;
            }
        }
        c5089jV1 = new C5089jV1(this, cs);
        Object obj2 = c5089jV1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c5089jV1.S;
        if (i2 != 0) {
        }
        String str2 = (String) ((C0224Cd1) obj2).c(v0);
        if (str2 != null) {
        }
    }

    public final void x() {
        int[] iArr = C0723Gy0.a;
        long a = C0723Gy0.a(this.a);
        if (a == 0) {
            return;
        }
        m().edit().putLong("attested_contact_at", System.currentTimeMillis() ^ a).putLong("attested_contact_elapsed", a ^ SystemClock.elapsedRealtime()).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(CS cs) {
        C5340kV1 c5340kV1;
        int i2;
        IW1 iw1;
        Integer num;
        if (cs instanceof C5340kV1) {
            c5340kV1 = (C5340kV1) cs;
            int i3 = c5340kV1.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5340kV1.T = i3 - Integer.MIN_VALUE;
                Object obj = c5340kV1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c5340kV1.T;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                UU1 uu1 = g;
                if (i2 != 0) {
                    LX2.c(obj);
                    InterfaceC1047Kb0 c = ((FU) UU1.a(uu1, this.a).O).c();
                    c5340kV1.Q = this;
                    c5340kV1.T = 1;
                    obj = AbstractC7070rQ2.i(c, c5340kV1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    iw1 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iw1 = c5340kV1.Q;
                    LX2.c(obj);
                }
                C0224Cd1 c0224Cd1 = (C0224Cd1) obj;
                num = (Integer) c0224Cd1.c(u);
                if ((num == null ? num.intValue() : 0) > 0) {
                    return c0589Fq2;
                }
                Long l2 = (Long) c0224Cd1.c(x);
                boolean z2 = (l2 != null ? l2.longValue() : 0L) > 0;
                C2258Vs0 a = UU1.a(uu1, iw1.a);
                C5590lV1 c5590lV1 = new C5590lV1(z2, null);
                c5340kV1.Q = null;
                c5340kV1.T = 2;
                return DT2.c(a, c5590lV1, c5340kV1) == enumC7579tT ? enumC7579tT : c0589Fq2;
            }
        }
        c5340kV1 = new C5340kV1(this, cs);
        Object obj2 = c5340kV1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c5340kV1.T;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        UU1 uu12 = g;
        if (i2 != 0) {
        }
        C0224Cd1 c0224Cd12 = (C0224Cd1) obj2;
        num = (Integer) c0224Cd12.c(u);
        if ((num == null ? num.intValue() : 0) > 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r2v3, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(CS cs) {
        C5840mV1 c5840mV1;
        Object obj;
        int i2;
        IW1 iw1;
        if (cs instanceof C5840mV1) {
            c5840mV1 = (C5840mV1) cs;
            int i3 = c5840mV1.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5840mV1.T = i3 - Integer.MIN_VALUE;
                obj = c5840mV1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c5840mV1.T;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                UU1 uu1 = g;
                if (i2 != 0) {
                    LX2.c(obj);
                    InterfaceC1047Kb0 c = ((FU) UU1.a(uu1, this.a).O).c();
                    c5840mV1.Q = this;
                    c5840mV1.T = 1;
                    obj = AbstractC7070rQ2.i(c, c5840mV1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    iw1 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iw1 = c5840mV1.Q;
                    LX2.c(obj);
                }
                if (!TX2.b(((C0224Cd1) obj).c(D), Boolean.TRUE)) {
                    return c0589Fq2;
                }
                C2258Vs0 a = UU1.a(uu1, iw1.a);
                ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                c5840mV1.Q = null;
                c5840mV1.T = 2;
                return DT2.c(a, abstractC8122vd2, c5840mV1) == enumC7579tT ? enumC7579tT : c0589Fq2;
            }
        }
        c5840mV1 = new C5840mV1(this, cs);
        obj = c5840mV1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c5840mV1.T;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        UU1 uu12 = g;
        if (i2 != 0) {
        }
        if (!TX2.b(((C0224Cd1) obj).c(D), Boolean.TRUE)) {
        }
    }
}
