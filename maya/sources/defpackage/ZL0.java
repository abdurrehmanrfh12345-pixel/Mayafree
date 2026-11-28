package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class ZL0 {
    public static final Set a = AbstractC7835uU1.h("recall_memory", "recall_episodes", "read_page", "my_details", "remember_fact", "remember_document", "set_my_detail", "read_notifications", "whatsapp_read_messages", "whatsapp_handle_chat", "get_whatsapp_autoreply", "support_summary", "call_history", "find_contact", "find_email_address", "list_favorites", "read_document", "open_document", "list_documents", "find_files", "look_at_file", "photos_of_person", "who_is_in_photo", "list_faces", "copy_photos_to_folder", "share_photo_with_everyone_in_it", "edit_photo", "share_file", "whatsapp_send_file", "telegram_send_file", "touch_guard_report", "get_location", "read_clipboard", "read_screen_text", "send_screenshot", "start_screen_share", "list_reminders", "list_scheduled_tasks", "get_portfolio", "review_portfolio", "business_profile", "manage_leads", "lead_followup", "kpi_log", "website_data");
    public static final List b = TK.m("notion_", "todoist_", "linear_", "gitlab_", "github_", "drive_", "termux_");
    public static final Set c = AbstractC7835uU1.h("export_backup", "forget_memory");
    public static final Set d = AbstractC7835uU1.h("go_to_sleep", "find_tool", "cancel_agent_task", "cancel_mission", "cancel_research", "cancel_coding", "cancel_script", "cancel_marketing", "cancel_analysis", "cancel_alarm", "cancel_timer", "cancel_watch", "sos_alert", "cancel_sos", "lock_device", "get_current_time", "get_weather", "play_song", "play_favorite_song", "spotify_play", "youtube_search_and_play", "media_play_pause", "media_next", "media_previous", "media_stop", "set_volume", "adjust_volume");

    public static XL0 a(String str, UL0 ul0) {
        VL0 b2 = b(str);
        if (b2 == VL0.N || !ul0.a) {
            return XL0.OPEN;
        }
        if (!ul0.b) {
            return XL0.UNLOCKED;
        }
        VL0 vl0 = VL0.P;
        XL0 xl0 = XL0.FINGER;
        XL0 xl02 = XL0.UI_RECENT;
        boolean z = ul0.f;
        boolean z2 = ul0.d;
        return b2 == vl0 ? z2 ? xl02 : z ? xl0 : XL0.REFUSED_UI : ul0.c ? XL0.IN_APP : z2 ? xl02 : z ? xl0 : ul0.e ? XL0.VOICE : ul0.g ? XL0.SCHEDULED : XL0.REFUSED;
    }

    public static VL0 b(String str) {
        boolean contains = d.contains(str);
        VL0 vl0 = VL0.N;
        if (contains) {
            return vl0;
        }
        if (c.contains(str)) {
            return VL0.P;
        }
        boolean contains2 = a.contains(str);
        VL0 vl02 = VL0.O;
        if (!contains2) {
            List list = b;
            if ((list instanceof Collection) && list.isEmpty()) {
                return vl0;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC2396Xa2.u(str, (String) it.next(), false)) {
                }
            }
            return vl0;
        }
        return vl02;
    }

    public static WL0 c(boolean z, boolean z2, boolean z3, boolean z4, WL0 wl0) {
        if (z) {
            return (wl0 == null || !wl0.a) ? z4 ? new WL0(true, false, true, "in_app") : !z2 ? new WL0(true, false, false, "unlocked") : z3 ? new WL0(true, false, false, "ui_recent") : new WL0(true, true, false, "locked") : (wl0.b || (!z2 || z3)) ? wl0 : new WL0(true, true, false, "relocked");
        }
        return WL0.e;
    }
}
