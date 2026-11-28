package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: xm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8658xm2 {
    public static final Set a = AbstractC7835uU1.h("open_app_by_name", "open_app", "type_text", "fill_form", "press_keys", "youtube", "settings_toggle", "instagram", "facebook", "tap_element", "tap_text", "tap_coordinates", "scroll_screen", "scroll_to", "swipe_screen", "go_back", "go_home", "read_screen_elements", "whatsapp_send_message", "whatsapp_read_messages", "whatsapp_write_message", "play_youtube", "play_music", "search_youtube", "deep_research", "write_video_script", "run_mission", "guide_task", "analyze_stock", "scan_watchlist", "review_portfolio", "generate_image", "edit_photo", "reel_editor", "generate_quote_image", "post_photo_to_social", "post_story", "draw_on_whiteboard", "save_script_to_notes", "send_report", "send_email", "write_email", "start_screen_share", "record_screen", "export_backup", "github_clone_repo", "github_agent_edit", "github_explain_repo", "github_push_changes", "github_share_repo", "termux_run", "termux_run_in_ubuntu", "termux_setup_recipe", "termux_install_package", "termux_status", "create_content", "publish_content", "draft_review_reply", "send_lead_message");
    public static final List b = TK.m("whatsapp_", "youtube_", "instagram_", "facebook_", "agent_", "browser_", "screen_", "macro_", "study_", "office_", "document_");
    public static final Set c = AbstractC7835uU1.h("mission_status", "agent_status", "backup_status", "marketing_status", "business_profile");
    public static final Set d = AbstractC7835uU1.h("business_profile", "marketing_plan", "create_content", "content_calendar", "publish_content", "marketing_status", "cancel_marketing", "seo_audit", "keyword_research", "competitor_research", "trend_research", "manage_leads", "lead_followup", "send_lead_message", "message_template", "draft_review_reply", "kpi_log", "generate_n8n_workflow", "send_webhook");
    public static final List e = TK.m("search", "web", "url", "news", "weather", "location", "place", "nearby", "stock", "crypto", "forex", "market", "price", "watchlist", "portfolio", "github", "gitlab", "notion", "todoist", "linear", "telegram", "drive", "email", "mail", "translate", "sync", "pc", "spotify", "image", "upload", "download", "analytics", "skill", "update");
    public static final List f = TK.m("ask_my_pc", "control_my_pc", "call_my_pc", "duet_call_pc", "read_");
    public static final List g = TK.m("get_", "set_", "list_", "read_", "toggle_", "remember_", "recall_", "find_tool", "run_tool", "add_", "remove_", "clear_", "check_");

    public static String a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (d.contains(lowerCase)) {
            return "marketing";
        }
        if (AbstractC2396Xa2.u(lowerCase, "whatsapp", false) || AbstractC2396Xa2.u(lowerCase, "telegram", false) || AbstractC1564Pa2.x(lowerCase, "message", false) || AbstractC1564Pa2.x(lowerCase, "email", false) || AbstractC1564Pa2.x(lowerCase, "sms", false)) {
            return "messaging";
        }
        if (AbstractC2396Xa2.u(lowerCase, "play_", false) || AbstractC1564Pa2.x(lowerCase, "youtube", false) || AbstractC1564Pa2.x(lowerCase, "music", false) || AbstractC1564Pa2.x(lowerCase, "video", false)) {
            return "media";
        }
        if (AbstractC2396Xa2.u(lowerCase, "tap_", false) || AbstractC2396Xa2.u(lowerCase, "scroll", false) || AbstractC2396Xa2.u(lowerCase, "swipe", false) || AbstractC2396Xa2.u(lowerCase, "type_", false) || AbstractC1564Pa2.x(lowerCase, "screen", false) || AbstractC2396Xa2.u(lowerCase, "open_app", false)) {
            return "automation";
        }
        if (AbstractC1564Pa2.x(lowerCase, "market", false) || AbstractC1564Pa2.x(lowerCase, "stock", false) || AbstractC1564Pa2.x(lowerCase, "crypto", false) || AbstractC1564Pa2.x(lowerCase, "watchlist", false) || AbstractC1564Pa2.x(lowerCase, "portfolio", false)) {
            return "trading";
        }
        String str2 = "research";
        if (!AbstractC1564Pa2.x(lowerCase, "research", false) && !AbstractC1564Pa2.x(lowerCase, "search", false) && !AbstractC1564Pa2.x(lowerCase, "url", false)) {
            str2 = "memory";
            if (!AbstractC1564Pa2.x(lowerCase, "memory", false) && !AbstractC1564Pa2.x(lowerCase, "remember", false) && !AbstractC1564Pa2.x(lowerCase, "recall", false)) {
                return (AbstractC1564Pa2.x(lowerCase, "call", false) || AbstractC1564Pa2.x(lowerCase, "contact", false) || AbstractC1564Pa2.x(lowerCase, "phone", false)) ? "phone" : "device";
            }
        }
        return str2;
    }

    public static int b(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (c.contains(lowerCase)) {
            return 1;
        }
        if (a.contains(lowerCase)) {
            return 3;
        }
        List list = b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC2396Xa2.u(lowerCase, (String) it.next(), false)) {
                    return 3;
                }
            }
        }
        List list2 = f;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (AbstractC2396Xa2.u(lowerCase, (String) it2.next(), false)) {
                    return 2;
                }
            }
        }
        Set t0 = SK.t0(AbstractC1564Pa2.d0(lowerCase, new char[]{'_'}, 0, 6));
        List<String> list3 = e;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            for (String str2 : list3) {
                if (!t0.contains(str2)) {
                    if (t0.contains(str2 + "s")) {
                    }
                }
                return 2;
            }
        }
        List list4 = g;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                if (AbstractC2396Xa2.u(lowerCase, (String) it3.next(), false)) {
                    return 1;
                }
            }
        }
        return 2;
    }
}
