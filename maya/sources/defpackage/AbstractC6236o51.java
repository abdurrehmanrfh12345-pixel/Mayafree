package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: o51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6236o51 {
    public static final List a;
    public static final List b;
    public static final Set c;
    public static final Set d;
    public static final List e;
    public static final List f;
    public static final Set g;
    public static final Set h;
    public static final Set i;
    public static final Set j;
    public static final Set k;
    public static final Set l;
    public static final Set m;
    public static final List n;
    public static final List o;
    public static final List p;

    static {
        List m2 = TK.m("voice", "awaaz", "aawaz", "awaz", "aawaaz", "avaaz", "aavaz", "aavaaz", "speaking voice", "bolne ki awaaz");
        X41 x41 = X41.b;
        C4234g51 c4234g51 = new C4234g51("voice", "Maya ki awaaz (voice)", m2, 2, x41, 2, "settings_voice_engine", 128);
        C4234g51 c4234g512 = new C4234g51("language", "baat-cheet ki bhasha (language)", TK.m("language", "bhasha", "bhaasha", "zuban", "zubaan", "lang", "conversation language"), 2, x41, 2, "settings_maya", 128);
        C4234g51 c4234g513 = new C4234g51("default_persona", "har baar shuru hone wala persona", TK.m("default persona", "persona", "starting persona", "default character"), 2, x41, 2, "settings_maya", 128);
        C4234g51 c4234g514 = new C4234g51("assistant_name", "assistant ka naam", TK.m("assistant name", "assistant ka naam", "tumhara naam", "tera naam", "maya ka naam", "aapka naam", "your name"), 3, x41, 2, "settings_maya", 128);
        C4234g51 c4234g515 = new C4234g51("call_announce", "call aane pe naam batana", TK.m("call announce", "call announcement", "call announcer", "caller name", "call batana", "call aane pe batana"), 1, x41, 1, "settings_maya", 128);
        C4234g51 c4234g516 = new C4234g51("call_speaker", "call uthane pe loudspeaker", TK.m("call speaker", "loudspeaker", "speaker pe call", "call loudspeaker"), 1, x41, 1, "settings_maya", 128);
        C4234g51 c4234g517 = new C4234g51("memory_auto_save", "baaton se khud yaad rakhna (memory auto-save)", TK.m("memory auto save", "auto save", "memory autosave", "khud yaad rakhna", "apne aap yaad rakhna", "memory save"), 1, new C2730a51(false), 1, "settings_maya", 128);
        C4234g51 c4234g518 = new C4234g51("auto_update", "update khud download karna", TK.m("auto update", "auto download", "update download", "automatic update"), 1, x41, 1, "settings_maya", 128);
        C4234g51 c4234g519 = new C4234g51("floating_orb", "doosre apps ke upar orb", TK.m("floating orb", "orb", "bubble", "floating bubble", "overlay"), 1, x41, 1, "settings_behaviour", 128);
        C4234g51 c4234g5110 = new C4234g51("edge_glow", "screen ke kinare ki glow", TK.m("edge glow", "glow", "border light", "neon frame", "edge light"), 1, x41, 1, "settings_behaviour", 128);
        C4234g51 c4234g5111 = new C4234g51("echo_guard", "bolte waqt mic band (echo guard)", TK.m("echo guard", "echo"), 1, x41, 2, "settings_behaviour", 128);
        C4234g51 c4234g5112 = new C4234g51("recording_mode", "screen recording mode (media pe awaaz)", TK.m("recording mode", "screen recording mode", "media mode", "recording"), 1, x41, 2, "settings_behaviour", 128);
        C4234g51 c4234g5113 = new C4234g51("start_on_boot", "phone restart pe khud chalu hona", TK.m("start on boot", "boot", "restart pe chalu", "phone on hone pe"), 1, x41, 3, "settings_behaviour", 128);
        C4234g51 c4234g5114 = new C4234g51("realistic_typing", "insaan jaisi typing", TK.m("realistic typing", "human typing", "insaan jaisi typing", "typing effect", "slow typing effect"), 1, x41, 1, "settings_typing", 128);
        C4234g51 c4234g5115 = new C4234g51("typing_speed", "typing ki speed", TK.m("typing speed", "type speed", "typing ki speed"), 2, x41, 1, "settings_typing", 128);
        C4234g51 c4234g5116 = new C4234g51("battery_saver", "battery saver", TK.m("battery saver", "battery save", "power saver", "battery bachao", "battery saving"), 1, x41, 1, "settings_battery", Boolean.TRUE);
        C4234g51 c4234g5117 = new C4234g51("battery_saver_wake_word", "battery saver me bhi 'Hey Maya' sunna", TK.m("battery saver wake word", "saver wake word", "battery saver me hey maya", "keep hey maya"), 1, new C2730a51(true), 1, "settings_battery", 128);
        C4234g51 c4234g5118 = new C4234g51("theme", "app ka theme / rang", TK.m("theme", "colour", "color", "rang", "palette", "dark mode", "light mode"), 2, x41, 1, "settings_theme", 128);
        C4234g51 c4234g5119 = new C4234g51("text_size", "app me text ka size", TK.m("text size", "font size", "text bada", "text chhota", "akshar", "letters size"), 2, x41, 1, "settings_theme", 128);
        C4234g51 c4234g5120 = new C4234g51("user_name", "user ka naam", TK.m("user name", "mera naam", "my name", "meri naam"), 3, new Y41("set_user_name"), 0, "settings_personal", 160);
        C4234g51 c4234g5121 = new C4234g51("driving_mode", "driving mode", TK.m("driving mode", "driving", "gaadi mode"), 1, new Y41("set_driving_mode"), 0, "settings_maya", 160);
        C4234g51 c4234g5122 = new C4234g51("touch_guard", "touch guard / god mode", TK.m("touch guard", "god mode"), 1, new Y41("set_touch_guard"), 0, "settings_touch_guard", 160);
        C4234g51 c4234g5123 = new C4234g51("listen_mode", "sirf boss ki awaaz sunna", TK.m("listen mode", "sirf meri suno", "owner only", "sabki suno"), 2, new Y41("set_listen_mode"), 0, "settings_guardian", 160);
        C4234g51 c4234g5124 = new C4234g51("country_code", "country code", TK.m("country code", "dial code", "desh ka code"), 2, new Y41("set_country_code"), 0, "settings_sos", 160);
        C4234g51 c4234g5125 = new C4234g51("music", "favourite gaana / music app", TK.m("favourite song", "favorite song", "music app", "default music", "pasandida gaana"), 3, new Y41("set_music_preferences"), 0, "settings_maya", 160);
        C4234g51 c4234g5126 = new C4234g51("message_alerts", "message aane pe batana", TK.m("message alerts", "message alert", "message batana", "notification alerts"), 1, new Y41("set_message_alerts"), 0, "settings_autoreply", 160);
        C4234g51 c4234g5127 = new C4234g51("call_sim", "call kis SIM se", TK.m("call sim", "sim", "sim card"), 2, new Y41("set_call_sim"), 0, (String) null, 224);
        C4234g51 c4234g5128 = new C4234g51("whatsapp_autoreply", "WhatsApp auto-reply", TK.m("auto reply", "autoreply", "whatsapp auto reply"), 3, new Y41("set_whatsapp_autoreply"), 0, "settings_autoreply", 160);
        C4234g51 c4234g5129 = new C4234g51("volume", "phone ka volume", TK.m("volume", "dheere bolo", "awaaz kam", "awaaz tez", "loud"), 2, new Y41("set_volume"), 0, (String) null, 224);
        C4234g51 c4234g5130 = new C4234g51("persona_now", "abhi persona badalna", TK.m("switch persona", "persona badlo", "venom ko bulao", "friday ko bulao", "jarvis ko bulao"), 2, new Y41("switch_persona"), 0, (String) null, 224);
        C4234g51 c4234g5131 = new C4234g51("reels_auto_scroll", "reels auto scroll", TK.m("reels auto scroll", "auto scroll", "reels"), 1, new Y41("instagram_reels"), 0, "settings_maya", 160);
        C4234g51 c4234g5132 = new C4234g51("daily_story", "roz ki story / auto post", TK.m("daily story", "auto post", "autopost"), 1, new Y41("set_daily_story"), 0, "settings_social", 160);
        List m3 = TK.m("girlfriend mode", "girlfriend", "gf mode", "romantic", "intimacy", "intense", "adult", "18 plus", "r rated", "secret settings", "nakhre", "jealous");
        X41 x412 = X41.c;
        a = TK.m(c4234g51, c4234g512, c4234g513, c4234g514, c4234g515, c4234g516, c4234g517, c4234g518, c4234g519, c4234g5110, c4234g5111, c4234g5112, c4234g5113, c4234g5114, c4234g5115, c4234g5116, c4234g5117, c4234g5118, c4234g5119, c4234g5120, c4234g5121, c4234g5122, c4234g5123, c4234g5124, c4234g5125, c4234g5126, c4234g5127, c4234g5128, c4234g5129, c4234g5130, c4234g5131, c4234g5132, new C4234g51("girlfriend_mode", "girlfriend mode / Secret settings", m3, 1, x412, 0, "settings_secret", 160), new C4234g51("user_gender", "user ka gender", TK.m("gender", "ladka hu", "ladki hu", "male", "female"), 2, x412, 0, "settings_personal", 160), new C4234g51("conversation_mode", "Maya Soul / conversation mode", TK.m("conversation mode", "maya soul", "more emotions", "emotion mode"), 1, x412, 0, "settings_voice_engine", 160), new C4234g51("voice_engine", "voice engine / Advanced Agentic", TK.m("voice engine", "agentic", "advanced agentic", "engine", "stt", "kaan", "deepgram", "hunter stt", "tts"), 2, x412, 0, "settings_voice_engine", 160), new C4234g51("api_keys", "API keys", TK.m("api key", "gemini key", "key", "keys", "token"), 3, x412, 0, "settings_personal", 160), new C4234g51("image_providers", "image providers", TK.m("image provider", "image providers", "image key", "photo provider"), 2, x412, 0, "settings_optional", 160), new C4234g51("face_lock", "face lock / app lock", TK.m("face lock", "app lock", "chehra lock", "face unlock"), 1, x412, 0, "settings_face_lock", 160), new C4234g51("screen_lock", "pattern / PIN se phone kholna", TK.m("pattern", "pin", "password", "screen lock", "unlock pattern", "lock credentials"), 3, x412, 0, "settings_lock_credentials", 160), new C4234g51("voice_guardian", "Voice Guardian", TK.m("voice guardian", "guardian", "guard mode", "awaaz pehchan"), 1, x412, 0, "settings_guardian", 160), new C4234g51("sos_contacts", "SOS contacts", TK.m("sos", "sos contacts", "emergency contacts"), 3, x412, 0, "settings_sos", 160), new C4234g51("wake_word", "'Hey Maya' wake word", TK.m("wake word", "hey maya", "hotword", "wakeword"), 1, new Z41("'Hey Maya' hamesha on rehta hai, iska alag switch nahi hai. Band sirf tab hota hai jab Battery saver on ho aur usme 'Hey Maya sunte raho' (battery_saver_wake_word) off ho."), 0, "settings_battery", 160), new C4234g51("proactive", "khud se baat shuru karna (proactive)", TK.m("proactive", "khud se baat", "check in"), 1, new Z41("Proactive Maya ab sabke liye band hai aur iska switch hata diya gaya hai."), 0, (String) null, 224), new C4234g51("earpiece_mode", "earpiece mode", TK.m("earpiece", "earpiece mode", "kaan wala speaker"), 1, new Z41("Earpiece mode ab app me nahi hai — awaaz speaker pe hi aati hai (headset lagao to usme)."), 0, (String) null, 224), new C4234g51("incognito", "incognito memory", TK.m("incognito", "kuch yaad mat rakhna"), 1, new Z41("Incognito ab app me nahi hai. Khud se yaad rakhna band karna ho to memory_auto_save off karo."), 0, (String) null, 224), new C4234g51("call_ringtone", "call pe ringtone", TK.m("ringtone", "call ringtone"), 1, new Z41("Call aane pe ringtone hamesha bajti hai, Maya ki announcement ke level pe — ye fixed hai."), 0, (String) null, 224), new C4234g51("auto_start", "band karne ke baad 'Hey Maya' wapas", TK.m("auto start", "autostart"), 1, new Z41("Auto start hamesha on hai: notification ka 'Band karo' Maya ko poori tarah band karta hai."), 0, (String) null, 224));
        b = TK.m("sleep_timer", "sleep timer", "idle sleep", "auto sleep", "standby timer", "sone ka time", "so jane ka time");
        c = AbstractC7835uU1.h("on", "true", "yes", "haan", "han", "chalu", "chaalu", "enable", "enabled", "start", "1", "lagao", "laga", "jalao", "activate", "active");
        d = AbstractC7835uU1.h("off", "false", "no", "nahi", "nahin", "mat", "band", "bandh", "disable", "disabled", "stop", "0", "hatao", "hata", "bujhao", "deactivate", "inactive");
        e = TK.m("chalu karo", "on karo", "on kar do");
        f = TK.m("band karo", "band kar do", "off karo");
        g = AbstractC7835uU1.h("list", "all", "list all", "show all");
        h = AbstractC7835uU1.h("get", "read", "show", "check", "status", "current", "view");
        i = AbstractC7835uU1.h("set", "change", "update", "switch", "toggle", "edit", "modify", "save");
        j = AbstractC7835uU1.h("open", "show page", "page", "open page", "goto", "go to", "navigate", "open settings", "open screen", "open setting", "open settings page");
        k = AbstractC7835uU1.h("male", "man", "boy", "ladka", "ladke", "ladaka", "ladake", "mard", "mardana", "aadmi", "aadami", "purush", "masculine", "gents");
        l = AbstractC7835uU1.h("female", "woman", "girl", "ladki", "ladaki", "ladakee", "aurat", "mahila", "feminine", "lady", "ladies");
        m = AbstractC7835uU1.h("next", "another", "other", "different", "new", "change", "changed", "random", "any", "else", "agli", "agla", "dusri", "doosri", "doosaree", "dusra", "doosra", "doosara", "alag", "nayi", "nai", "naya", "naee", "badal", "badlo", "badalo", "badlna", "badalna");
        n = TK.m("koi aur", "koi bhi", "kuch aur", "aur koi", "koee aur");
        o = TK.m(AbstractC4068fQ2.i(AbstractC7835uU1.h("sweet", "meethi", "mithi", "meethee", "pyaari", "pyari", "pyara", "pyaara", "cute", "komal", "naram", "gentle", "kyoot"), TK.m("Gentle", "Warm", "Soft", "Friendly", "Smooth")), AbstractC4068fQ2.i(AbstractC7835uU1.h("soft", "dheemi", "dheema", "halki", "halka", "patli", "patla"), TK.m("Gentle", "Soft", "Breathy", "Smooth")), AbstractC4068fQ2.i(AbstractC7835uU1.h("bhaari", "bhari", "bharee", "moti", "mota", "deep", "gehri", "gehra", "heavy", "mature", "badi", "bass"), TK.m("Mature", "Gravelly", "Firm", "Knowledgeable")), AbstractC4068fQ2.i(AbstractC7835uU1.h("young", "youthful", "bachchi", "bachi", "bachcha", "chhoti", "choti", "kid", "child", "teen"), TK.m("Youthful", "Bright", "Lively", "Excitable")), AbstractC4068fQ2.i(AbstractC7835uU1.h("energetic", "khush", "happy", "upbeat", "masti", "lively", "josh", "excited"), TK.m("Upbeat", "Lively", "Excitable", "Bright")), AbstractC4068fQ2.i(AbstractC7835uU1.h("serious", "strict", "professional", "firm", "sakht", "formal"), TK.m("Firm", "Informative", "Even")), AbstractC4068fQ2.i(AbstractC7835uU1.h("calm", "shaant", "shant", "relaxed", "chill", "easy", "aaram"), TK.m("Easy-going", "Even", "Smooth", "Casual")), AbstractC4068fQ2.i(AbstractC7835uU1.h("warm", "friendly", "dostana"), TK.m("Warm", "Friendly")), AbstractC4068fQ2.i(AbstractC7835uU1.h("clear", "saaf"), AbstractC4716i03.g("Clear")));
        p = TK.m(new C3231c51("settings_maya", "Settings → Maya", TK.m("maya settings", "maya page", "assistant settings", "language settings")), new C3231c51("settings_personal", "Settings → Personal", TK.m("personal", "profile", "personal settings", "gemini key", "api key")), new C3231c51("settings_secret", "Settings → Secret", TK.m("secret", "secret settings", "girlfriend", "romantic")), new C3231c51("settings_appearance", "Settings → Appearance", TK.m("appearance", "look", "character", "avatar", "wallpaper character")), new C3231c51("settings_behaviour", "Settings → Behaviour", TK.m("behaviour", "behavior", "echo guard", "recording mode", "start on boot")), new C3231c51("settings_typing", "Settings → Typing", TK.m("typing", "typing settings")), new C3231c51("settings_theme", "Settings → Theme", TK.m("theme", "rang", "colour", "color", "font", "text size")), new C3231c51("settings_battery", "Settings → Battery saver", TK.m("battery saver", "battery", "power saver")), new C3231c51("settings_voice_engine", "Settings → Voice engine", TK.m("voice engine", "engine", "agentic", "advanced agentic", "maya soul", "voice settings", "awaaz settings")), new C3231c51("settings_guardian", "Settings → Voice Guardian", TK.m("voice guardian", "guardian", "awaaz pehchan")), new C3231c51("settings_face_lock", "Settings → Face lock", TK.m("face lock", "app lock")), new C3231c51("settings_faces", "Settings → Faces", TK.m("faces", "chehre", "chehra", "face")), new C3231c51("settings_sos", "Settings → SOS", TK.m("sos", "emergency")), new C3231c51("settings_touch_guard", "Settings → Touch Guard", TK.m("touch guard", "god mode")), new C3231c51("permissions", "Settings → Permissions", TK.m("permissions", "permission", "anumati")), new C3231c51("settings_accessibility", "Settings → Accessibility", AbstractC4716i03.g("accessibility")), new C3231c51("settings_backup", "Settings → Backup", AbstractC4716i03.g("backup")), new C3231c51("settings_connectors", "Settings → Connectors", TK.m("connectors", "connector", "accounts")), new C3231c51("settings_skills", "Settings → Skills", TK.m("skills", "skill")), new C3231c51("settings_email", "Settings → Email", TK.m("email", "mail")), new C3231c51("settings_whatsapp_groups", "Settings → WhatsApp groups & reports", TK.m("whatsapp groups", "reports", "report", "groups")), new C3231c51("settings_autoreply", "Settings → Messages & WhatsApp", TK.m("messages", "message", "auto reply", "message alerts")), new C3231c51("event_triggers", "Settings → Event triggers", TK.m("event triggers", "events", "triggers")), new C3231c51("settings_social", "Settings → Social", TK.m("social", "instagram", "facebook", "auto post")), new C3231c51("settings_optional", "Settings → Optional keys", TK.m("optional", "optional keys", "image providers", "search keys")), new C3231c51("settings_subagents", "Settings → Sub-agents", TK.m("sub agents", "subagents", "helper models")), new C3231c51("settings_screen_lock", "Settings → Screen lock", TK.m("screen lock", "lock screen")), new C3231c51("settings_lock_credentials", "Settings → Unlock pattern/PIN", TK.m("pattern", "pin", "unlock pattern")), new C3231c51("advanced", "Settings → Advanced", AbstractC4716i03.g("advanced")), new C3231c51("about", "About", TK.m("about", "version")), new C3231c51("privacy", "Privacy policy", TK.m("privacy", "privacy policy")), new C3231c51("license", "Licence / plan", TK.m("license", "licence", "plan", "upgrade", "subscription")), new C3231c51("notices", "Notices", TK.m("notices", "notice", "notifications")), new C3231c51("settings", "Settings", TK.m("settings", "setting", "settings page")), new C3231c51("home", "Home", TK.m("home", "home screen")), new C3231c51("chat", "Chat", TK.m("chat", "chats", "baatein")), new C3231c51("yaadein", "Yaadein (memories)", TK.m("memories", "memory", "yaadein", "yaadon")), new C3231c51("my_pictures", "Meri photos", TK.m("my pictures", "meri photos", "pictures", "photos", "images")), new C3231c51("documents", "Documents", TK.m("documents", "document", "docs")), new C3231c51("code_projects", "Code projects", TK.m("code", "projects", "websites")), new C3231c51("maya_rules", "Maya ke rules", TK.m("rules", "niyam")), new C3231c51("pc_hub", "PC", TK.m("pc", "computer", "laptop")), new C3231c51("markets", "Markets", TK.m("markets", "market", "stocks")), new C3231c51("marketing", "Marketing", TK.m("marketing", "business")), new C3231c51("vibes", "Vibes", TK.m("vibes", "vibe")));
    }

    public static C4234g51 a(String str) {
        Object obj;
        String c2 = c(str);
        C4234g51 c4234g51 = null;
        if (c2.length() == 0) {
            return null;
        }
        List<C4234g51> list = a;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(c(((C4234g51) obj).a), c2)) {
                break;
            }
        }
        C4234g51 c4234g512 = (C4234g51) obj;
        if (c4234g512 != null) {
            return c4234g512;
        }
        int i2 = 0;
        for (C4234g51 c4234g513 : list) {
            List singletonList = Collections.singletonList(c(c4234g513.a));
            List list2 = c4234g513.c;
            ArrayList arrayList = new ArrayList(UK.t(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(c((String) it2.next()));
            }
            Iterator it3 = SK.d0(arrayList, singletonList).iterator();
            while (it3.hasNext()) {
                String str2 = (String) it3.next();
                if (str2.length() > i2 && e(c2, str2)) {
                    i2 = str2.length();
                    c4234g51 = c4234g513;
                }
            }
        }
        return c4234g51;
    }

    public static C3231c51 b(String str) {
        Object obj;
        String str2;
        String c2 = c(str);
        Object obj2 = null;
        if (c2.length() == 0) {
            return null;
        }
        List<C3231c51> list = p;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(c(((C3231c51) obj).a), c2)) {
                break;
            }
        }
        C3231c51 c3231c51 = (C3231c51) obj;
        if (c3231c51 != null) {
            return c3231c51;
        }
        int i2 = 0;
        C3231c51 c3231c512 = null;
        for (C3231c51 c3231c513 : list) {
            List list2 = c3231c513.c;
            ArrayList arrayList = new ArrayList(UK.t(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(c((String) it2.next()));
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                String str3 = (String) it3.next();
                if (str3.length() > i2 && e(c2, str3)) {
                    i2 = str3.length();
                    c3231c512 = c3231c513;
                }
            }
        }
        if (c3231c512 != null) {
            return c3231c512;
        }
        C4234g51 a2 = a(str);
        if (a2 == null || (str2 = a2.g) == null) {
            return null;
        }
        Iterator it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next = it4.next();
            if (TX2.b(((C3231c51) next).a, str2)) {
                obj2 = next;
                break;
            }
        }
        return (C3231c51) obj2;
    }

    public static String c(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z = true;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(charAt)) {
                sb.append(charAt);
                z = false;
            } else if (!z) {
                sb.append(' ');
                z = true;
            }
        }
        return AbstractC4244g8.l(sb);
    }

    public static ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : a) {
            C4234g51 c4234g51 = (C4234g51) obj;
            if (TX2.b(c4234g51.e, X41.b) || (c4234g51.e instanceof C2730a51)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static boolean e(String str, String str2) {
        if (str2.length() <= 0) {
            return false;
        }
        String g2 = AbstractC1815Rl1.g(" ", str, " ");
        StringBuilder sb = new StringBuilder(" ");
        sb.append(str2);
        sb.append(" ");
        return AbstractC1564Pa2.x(g2, sb.toString(), false);
    }

    public static C2981b51 f(String str, List list) {
        if (list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (TX2.b(((C2981b51) it.next()).a, str)) {
                break;
            }
            i2++;
        }
        return (C2981b51) list.get((i2 + 1) % list.size());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2981b51 g(String str, List list, List list2) {
        C2981b51 c2981b51;
        Iterator it = list2.iterator();
        do {
            c2981b51 = null;
            if (!it.hasNext()) {
                break;
            }
            String c2 = c((String) it.next());
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                C2981b51 c2981b512 = (C2981b51) next;
                if (!TX2.b(c2981b512.a, str)) {
                    List list3 = c2981b512.b;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            if (TX2.b(c((String) it3.next()), c2)) {
                                c2981b51 = next;
                                break;
                            }
                        }
                    }
                }
            }
            c2981b51 = c2981b51;
        } while (c2981b51 == null);
        return c2981b51;
    }

    public static Boolean h(String str) {
        boolean z;
        boolean z2 = false;
        if (str == null) {
            str = "";
        }
        String c2 = c(str);
        if (c2.length() == 0) {
            return null;
        }
        Set t0 = SK.t0(AbstractC1564Pa2.d0(c2, new char[]{' '}, 0, 6));
        boolean z3 = t0 instanceof Collection;
        if (!z3 || !t0.isEmpty()) {
            Iterator it = t0.iterator();
            while (it.hasNext()) {
                if (c.contains((String) it.next())) {
                    break;
                }
            }
        }
        List list = e;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (e(c2, (String) it2.next())) {
                    z = true;
                }
            }
        }
        z = false;
        if (!z3 || !t0.isEmpty()) {
            Iterator it3 = t0.iterator();
            while (it3.hasNext()) {
                if (d.contains((String) it3.next())) {
                    break;
                }
            }
        }
        List list2 = f;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                if (e(c2, (String) it4.next())) {
                    z2 = true;
                }
            }
        }
        if (z && !z2) {
            return Boolean.TRUE;
        }
        if (!z2 || z) {
            return null;
        }
        return Boolean.FALSE;
    }

    public static C5736m51 i(String str) {
        Object obj;
        Map map = AbstractC5749m82.a;
        if (str == null) {
            str = "";
        }
        Set t0 = SK.t0(AbstractC1564Pa2.d0(c(AbstractC5749m82.e(str)), new char[]{' '}, 0, 6));
        Iterator it = o.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Set set = (Set) ((C1727Qp1) obj).N;
            Set set2 = t0;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    if (set.contains((String) it2.next())) {
                        break loop0;
                    }
                }
            }
        }
        C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
        if (c1727Qp1 != null) {
            return new C5736m51((List) c1727Qp1.O);
        }
        return null;
    }
}
