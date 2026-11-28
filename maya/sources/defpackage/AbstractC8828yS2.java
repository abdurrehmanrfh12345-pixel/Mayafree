package defpackage;

/* renamed from: yS2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8828yS2 {
    public static final boolean a(C7581tT1 c7581tT1) {
        C6332oT1 i = c7581tT1.i();
        return !i.N.containsKey(C8581xT1.i);
    }

    public static final boolean b(C7581tT1 c7581tT1) {
        return c7581tT1.c.f0 == HD0.O;
    }

    public static String c(int i, C1548Ow2 c1548Ow2) {
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            return null;
        }
        int i2 = c1548Ow2.a;
        if (C == 1) {
            switch (AbstractC8195vw.C(i2)) {
                case 0:
                    return "Hunter TTS ki key galat hai ya band kar di gayi hai — abhi Gemini ki awaaz se bol rahi hoon. Settings → Voice engine → Voice me sahi key daalo.";
                case 1:
                    return "Hunter TTS ke minute khatam ho gaye — refill hone tak Gemini ki awaaz se bolungi.";
                case 2:
                case 3:
                case 4:
                    return null;
                case 5:
                case 6:
                    return "Hunter TTS ka server abhi jawab nahi de raha — tab tak Gemini ki awaaz se bol rahi hoon.";
                default:
                    throw new RuntimeException();
            }
        }
        String str = c1548Ow2.b;
        if (C != 2) {
            if (C == 3) {
                switch (AbstractC8195vw.C(i2)) {
                    case 0:
                        return "Gemini TTS ne key reject kar di — Gemini voice se bol rahi hoon.";
                    case 1:
                        return AbstractC1564Pa2.x(str, "daily", false) ? "Gemini TTS ka aaj ka free quota khatam ho gaya (free key pe din ke 10 request) — baaki jawab Gemini voice se bolungi." : "Gemini TTS ki per-minute limit lag gayi (free key pe 3 request har minute) — thodi der Gemini voice se bolungi.";
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                        return null;
                    case 4:
                        return "Gemini TTS ka ye model nahi chala — Gemini voice se bol rahi hoon. Settings → Voice engine → Voice me doosra model chuno.";
                    default:
                        throw new RuntimeException();
                }
            }
            if (C == 4) {
                switch (AbstractC8195vw.C(i2)) {
                    case 0:
                        return "OpenRouter ne voice ke liye key reject kar di — Gemini voice se bol rahi hoon.";
                    case 1:
                        return "OpenRouter ke credits khatam lag rahe hain, isliye OpenRouter TTS ruk gaya — Gemini Live voice se bol rahi hoon. openrouter.ai pe credits daalo.";
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                        return null;
                    case 4:
                        return "OpenRouter ka ye audio model nahi chala — Gemini voice se bol rahi hoon. Settings → Voice engine → Voice me doosra model chuno.";
                    default:
                        throw new RuntimeException();
                }
            }
            if (C != 5) {
                throw new RuntimeException();
            }
            switch (AbstractC8195vw.C(i2)) {
                case 0:
                    return "Ultra awaaz abhi tumhare plan pe nahi chal rahi — normal awaaz se bol rahi hoon.";
                case 1:
                    return "Ultra awaaz ki aaj ki limit khatam ho gayi — ab normal awaaz se bol rahi hoon. Limit khulte hi wapas aa jayegi.";
                case 2:
                case 3:
                    return null;
                case 4:
                case 5:
                    return "Ultra awaaz me abhi dikkat hai — thodi der normal awaaz se bol rahi hoon.";
                case 6:
                    return "Ultra awaaz tak abhi pahunch nahi pa rahi, internet dekh lo — tab tak normal awaaz se bol rahi hoon.";
                default:
                    throw new RuntimeException();
            }
        }
        if (i2 == 4 || i2 == 3) {
            return null;
        }
        String l0 = AbstractC1564Pa2.l0(str, ' ', str);
        if (l0.equals("key_not_included")) {
            return "Hunter TTS Pro Max ke saath aata hai, aur abhi is phone pe Pro Max nahi hai — isliye Gemini voice se bol rahi hoon.";
        }
        if (l0.equals("key_refused")) {
            return "Is phone ka licence abhi accept nahi hua, isliye Hunter TTS nahi chal raha — Gemini voice se bol rahi hoon.";
        }
        if (l0.equals("key_unreachable") || l0.equals("key_not_asked") || l0.equals("key_ready")) {
            return "Hunter TTS abhi unlock nahi ho paya, server tak baat nahi pahunchi — tab tak Gemini voice se bol rahi hoon.";
        }
        if (l0.equals("key_wrong")) {
            return "Hunter TTS ka voice pack abhi khul nahi raha — tab tak Gemini voice se bol rahi hoon.";
        }
        if (l0.equals("pack_missing") || l0.equals("pack_broken")) {
            return "Hunter TTS ka voice pack poora nahi hai — Settings → Voice engine → Voice me use dobara download karo. Tab tak Gemini voice se bol rahi hoon.";
        }
        if (l0.equals("too_slow") && AbstractC1564Pa2.x(str, "rest_s=", false)) {
            return "Hunter TTS is phone pe thoda atak raha tha, isliye thodi der Gemini voice se bol rahi hoon. Phir se Hunter TTS pe aa jaungi.";
        }
        if (l0.equals("too_slow")) {
            return "Hunter TTS is phone pe aaj bahut atak raha hai, isliye is baat-cheet me ab Gemini voice se bol rahi hoon.";
        }
        if (l0.equals("not_on_this_phone/low_ram")) {
            return "Hunter TTS ko 4 GB ya usse zyada RAM wala phone chahiye, is phone me kam hai — isliye Gemini voice se bol rahi hoon.";
        }
        if (AbstractC2396Xa2.u(l0, "not_on_this_phone", false)) {
            return "Hunter TTS is phone pe available nahi hai — Gemini voice se bol rahi hoon.";
        }
        if (l0.equals("load_failed") || l0.equals("engine_failed")) {
            return "Hunter TTS abhi shuru nahi ho paya — tab tak Gemini voice se bol rahi hoon.";
        }
        return null;
    }
}
