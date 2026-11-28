package defpackage;

import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class YE2 {
    public static final Map a = CP0.f(new C1727Qp1("unlock_phone", new UE2(6457, 16382)), new C1727Qp1("whatsapp_send_message", new UE2(3741, 13227)), new C1727Qp1("tap_text", new UE2(3163, 6038)), new C1727Qp1("youtube_search_and_play", new UE2(3156, 11258)), new C1727Qp1("play_song", new UE2(2932, 7760)), new C1727Qp1("type_text", new UE2(2777, 6177)), new C1727Qp1("play_favorite_song", new UE2(2634, 7661)), new C1727Qp1("whatsapp_write_message", new UE2(2307, 8713)), new C1727Qp1("search_web", new UE2(1874, 4927)), new C1727Qp1("tap_element", new UE2(1489, 3824)), new C1727Qp1("open_app", new UE2(1413, 5518)), new C1727Qp1("termux_run", new UE2(1413, 10635)), new C1727Qp1("open_app_by_name", new UE2(1382, 5571)), new C1727Qp1("open_settings", new UE2(1350, 4133)), new C1727Qp1("whatsapp_read_messages", new UE2(1028, 12144)), new C1727Qp1("scroll_screen", new UE2(885, 5166)), new C1727Qp1("look_through_camera", new UE2(813, 4287)), new C1727Qp1("media_play_pause", new UE2(662, 3642)), new C1727Qp1("read_screen_elements", new UE2(564, 3616)), new C1727Qp1("find_contact", new UE2(277, 3201)), new C1727Qp1("make_call", new UE2(253, 3232)), new C1727Qp1("read_screen_text", new UE2(126, 3043)), new C1727Qp1("set_torch", new UE2(121, 3046)), new C1727Qp1("start_screen_share", new UE2(59, 3032)), new C1727Qp1("set_touch_guard", new UE2(54, 3047)), new C1727Qp1("read_notifications", new UE2(47, 3028)), new C1727Qp1("lock_device", new UE2(43, 3042)), new C1727Qp1("set_user_name", new UE2(41, 1736)), new C1727Qp1("run_mission", new UE2(33, 3035)), new C1727Qp1("update_website", new UE2(26, 1765)), new C1727Qp1("remember_fact", new UE2(23, 3020)), new C1727Qp1("get_current_time", new UE2(21, 3023)), new C1727Qp1("go_home", new UE2(20, 3029)), new C1727Qp1("get_battery_status", new UE2(18, 3022)), new C1727Qp1("draw_on_whiteboard", new UE2(16, 2534)), new C1727Qp1("recall_memory", new UE2(14, 2843)), new C1727Qp1("coding_status", new UE2(12, 3005)), new C1727Qp1("switch_persona", new UE2(12, 3020)), new C1727Qp1("go_back", new UE2(11, 850)), new C1727Qp1("use_skill", new UE2(11, 3018)));
    public static final Set b = AbstractC7835uU1.h("wait", "wait_for_screen_text", "whose_voice", "go_to_sleep", "find_tool", "run_tool", "coding_status", "mission_status", "agent_status", "termux_status");
    public static final Map c = CP0.f(new C1727Qp1(VE2.N, TK.m(new WE2("Ek sec, WhatsApp khol rahi hu.", "एक सेक। व्हाट्सऐप खोल रही हूँ।"), new WE2("Haan, abhi karti hu.", "हाँ अभी करती हूँ।"), new WE2("Ruko zara, message likh rahi hu.", "रुको ज़रा। मैसेज लिख रही हूँ।"), new WE2("Ek second, WhatsApp pe dekhti hu.", "एक सेकंड। व्हाट्सऐप पे देखती हूँ।"))), new C1727Qp1(VE2.O, TK.m(new WE2("Ek sec, dekhti hu.", "एक सेक। देखती हूँ।"), new WE2("Ruko zara, padh rahi hu.", "रुको ज़रा। पढ़ रही हूँ।"), new WE2("Haan, abhi dekhti hu.", "हाँ अभी देखती हूँ।"))), new C1727Qp1(VE2.P, TK.m(new WE2("Ek sec, YouTube pe dhoondh rahi hu.", "एक सेक। यूट्यूब पे ढूँढ रही हूँ।"), new WE2("Haan, YouTube khol rahi hu.", "हाँ यूट्यूब खोल रही हूँ।"), new WE2("Ruko zara, laga rahi hu.", "रुको ज़रा। लगा रही हूँ।"))), new C1727Qp1(VE2.Q, TK.m(new WE2("Haan, gaana laga rahi hu.", "हाँ गाना लगा रही हूँ।"), new WE2("Ek sec, gaana dhoondh rahi hu.", "एक सेक। गाना ढूँढ रही हूँ।"), new WE2("Ruko zara, lagati hu.", "रुको ज़रा। लगाती हूँ।"))), new C1727Qp1(VE2.R, TK.m(new WE2("Ek sec, khol rahi hu.", "एक सेक। खोल रही हूँ।"), new WE2("Haan, abhi kholti hu.", "हाँ अभी खोलती हूँ।"), new WE2("Ruko zara, kholti hu.", "रुको ज़रा। खोलती हूँ।"))), new C1727Qp1(VE2.S, TK.m(new WE2("Ek sec, likh rahi hu.", "एक सेक। लिख रही हूँ।"), new WE2("Haan, type karti hu.", "हाँ टाइप करती हूँ।"), new WE2("Ruko zara, likhti hu.", "रुको ज़रा। लिखती हूँ।"))), new C1727Qp1(VE2.T, TK.m(new WE2("Ek sec.", "एक सेक।"), new WE2("Haan, ruko zara.", "हाँ रुको ज़रा।"), new WE2("Bas ek second.", "बस एक सेकंड।"))), new C1727Qp1(VE2.U, TK.m(new WE2("Ek sec, phone unlock kar rahi hu.", "एक सेक। फ़ोन अनलॉक कर रही हूँ।"), new WE2("Ruko zara, phone khol rahi hu.", "रुको ज़रा। फ़ोन खोल रही हूँ।"))), new C1727Qp1(VE2.V, TK.m(new WE2("Ek sec, dekhti hu.", "एक सेक। देखती हूँ।"), new WE2("Ruko, dhoondh rahi hu.", "रुको। ढूँढ रही हूँ।"), new WE2("Haan, pata karti hu.", "हाँ पता करती हूँ।"))), new C1727Qp1(VE2.W, TK.m(new WE2("Ek sec, chala rahi hu.", "एक सेक। चला रही हूँ।"), new WE2("Haan, terminal pe karti hu.", "हाँ टर्मिनल पे करती हूँ।"), new WE2("Ruko zara, karti hu.", "रुको ज़रा। करती हूँ।"))), new C1727Qp1(VE2.X, TK.m(new WE2("Ek sec.", "एक सेक।"), new WE2("Haan, abhi karti hu.", "हाँ अभी करती हूँ।"), new WE2("Ruko zara, dekhti hu.", "रुको ज़रा। देखती हूँ।"), new WE2("Bas ek second.", "बस एक सेकंड।"))));

    public static C3874ef a(XE2 xe2) {
        int i;
        Object obj;
        Iterator it = xe2.a.iterator();
        while (true) {
            i = 3;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
            if (!b.contains(lowerCase)) {
                UE2 ue2 = (UE2) a.get(lowerCase);
                if (ue2 != null) {
                    if (ue2.a >= 1300 || ue2.b >= 10000) {
                        break;
                    }
                } else if (AbstractC8658xm2.b(lowerCase) == 3) {
                    break;
                }
            }
        }
        String str = (String) obj;
        if (str == null) {
            return new C3874ef(2, (String) null, (VE2) null);
        }
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        VE2 ve2 = (lowerCase2.equals("whatsapp_read_messages") || lowerCase2.equals("read_notifications")) ? VE2.O : (AbstractC2396Xa2.u(lowerCase2, "whatsapp_", false) || AbstractC2396Xa2.u(lowerCase2, "telegram_", false) || lowerCase2.equals("send_sms")) ? VE2.N : (AbstractC2396Xa2.u(lowerCase2, "youtube", false) || AbstractC1564Pa2.x(lowerCase2, "youtube", false)) ? VE2.P : (AbstractC2396Xa2.u(lowerCase2, "play_", false) || AbstractC1564Pa2.x(lowerCase2, "music", false) || AbstractC1564Pa2.x(lowerCase2, "spotify", false) || AbstractC1564Pa2.x(lowerCase2, "song", false)) ? VE2.Q : (AbstractC2396Xa2.u(lowerCase2, "open_app", false) || lowerCase2.equals("open_settings")) ? VE2.R : (lowerCase2.equals("type_text") || lowerCase2.equals("fill_form")) ? VE2.S : (AbstractC2396Xa2.u(lowerCase2, "tap_", false) || AbstractC2396Xa2.u(lowerCase2, "scroll", false) || AbstractC2396Xa2.u(lowerCase2, "swipe", false)) ? VE2.T : lowerCase2.equals("unlock_phone") ? VE2.U : (lowerCase2.equals("search_web") || AbstractC1564Pa2.x(lowerCase2, "research", false) || AbstractC1564Pa2.x(lowerCase2, "search", false)) ? VE2.V : AbstractC2396Xa2.u(lowerCase2, "termux_", false) ? VE2.W : VE2.X;
        if (!xe2.j) {
            if (!xe2.c) {
                i = 4;
            } else if (xe2.b) {
                i = 5;
            } else if (xe2.d) {
                i = 6;
            } else if (xe2.e) {
                i = 7;
            } else {
                long j = xe2.f;
                if (0 <= j && j < 1500) {
                    i = 8;
                } else if (xe2.g) {
                    i = 9;
                } else {
                    long j2 = xe2.h;
                    if (0 > j2 || j2 >= 20000) {
                        long j3 = xe2.i;
                        i = (0 > j3 || j3 >= 8000) ? 1 : 11;
                    } else {
                        i = 10;
                    }
                }
            }
        }
        return new C3874ef(i, str, ve2);
    }
}
