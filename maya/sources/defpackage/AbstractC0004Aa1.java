package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: Aa1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0004Aa1 {
    public static final List a = TK.m("CONFIRM_REQUIRED", "DRAFT_READY");
    public static final Set b = AbstractC7835uU1.h("whatsapp_send_message", "whatsapp_send_file", "whatsapp_delete_message", "whatsapp_send_voice_note", "send_screenshot", "send_report", "share_photo_with_everyone_in_it", "send_email", "write_email", "play_message", "play_invite", "play_answer_invite", "play_move_for_me", "play_find_match", "carrom_play_for_me", "ludo_roll", "ludo_move", "ludo_play_for_me", "snakes_roll", "termux_run", "termux_write_file", "termux_get_app", "install_apk", "github_merge_pr", "send_webhook", "send_lead_message", "drive_share_link", "publish_content", "post_photo_to_social", "post_story", "edit_photo", "reel_editor", "reply_to_voice_note", "send_sms", "make_call", "sos_alert", "whatsapp_send_to_number", "web_submit");

    public static boolean a(String str) {
        if (str == null || AbstractC2396Xa2.p(str)) {
            return false;
        }
        List list = a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC1564Pa2.x(str, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static JSONObject b(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TX2.b(next, "confirmed")) {
                jSONObject2.put(next, jSONObject.opt(next));
            }
        }
        return jSONObject2;
    }
}
