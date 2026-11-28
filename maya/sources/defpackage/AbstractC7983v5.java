package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: v5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7983v5 {
    public static final Set a = AbstractC7835uU1.h("wait", "find_tool", "run_tool", "go_to_sleep", "done");
    public static final List b = TK.m(new C1727Qp1(Collections.singletonList("research"), EnumC7733u5.RESEARCH), new C1727Qp1(TK.m("stock", "crypto", "forex", "market_", "portfolio", "watchlist", "price_alert", "holding"), EnumC7733u5.MONEY), new C1727Qp1(Collections.singletonList("delegate_task"), EnumC7733u5.HELPER), new C1727Qp1(Collections.singletonList("mission"), EnumC7733u5.MISSION), new C1727Qp1(TK.m("generate_image", "edit_photo", "quote_image", "draw_on_whiteboard", "poster"), EnumC7733u5.IMAGES), new C1727Qp1(TK.m("website", "huntercode"), EnumC7733u5.WEBSITE), new C1727Qp1(TK.m("github", "gitlab", "code", "coding", "termux", "project", "n8n", "linear_"), EnumC7733u5.CODING), new C1727Qp1(Collections.singletonList("reel"), EnumC7733u5.REELS), new C1727Qp1(TK.m("marketing", "content", "social", "post_", "story", "video_script", "lead", "seo", "kpi"), EnumC7733u5.CREATIVE), new C1727Qp1(TK.m("analysis", "analyze", "stats"), EnumC7733u5.ANALYSIS), new C1727Qp1(TK.m("email", "report", "drive_", "notion", "document", "todoist", "file"), EnumC7733u5.OFFICE), new C1727Qp1(TK.m("song", "music", "spotify", "youtube", "media_", "now_playing", "commentary"), EnumC7733u5.MUSIC), new C1727Qp1(TK.m("whatsapp", "sms", "telegram", "message", "call", "share_"), EnumC7733u5.MESSAGES), new C1727Qp1(TK.m("guard", "sos", "lock", "face", "voice", "enroll", "whose_", "watchman"), EnumC7733u5.GUARD), new C1727Qp1(TK.m("navigate", "map", "location", "nearby", "travel"), EnumC7733u5.TRAVEL), new C1727Qp1(TK.m("camera", "photo", "record_video", "screenshot", "look_"), EnumC7733u5.LOOK), new C1727Qp1(TK.m("tap_", "swipe", "type_text", "scroll", "open_app", "macro", "screen", "agent_task", "guide_task", "undo_last_step"), EnumC7733u5.PHONE), new C1727Qp1(TK.m("search", "read_url", "read_page", "news", "find_", "translate"), EnumC7733u5.SEARCH), new C1727Qp1(TK.m("whiteboard", "study", "quiz"), EnumC7733u5.STUDY), new C1727Qp1(TK.m("memory", "remember", "recall", "note", "fact", "episodes", "procedure"), EnumC7733u5.MEMORY), new C1727Qp1(TK.m("weather", "forecast"), EnumC7733u5.FORECAST), new C1727Qp1(TK.m("reminder", "alarm", "timer", "trigger", "schedule", "backup"), EnumC7733u5.BACKGROUND), new C1727Qp1(TK.m("smart_home", "my_pc", "pc_"), EnumC7733u5.HOME_PC), new C1727Qp1(TK.m("review", "rate_", "support_summary", "verify"), EnumC7733u5.REVIEW), new C1727Qp1(Collections.singletonList("skill"), EnumC7733u5.SKILL));

    public static EnumC7733u5 a(String str) {
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0 || a.contains(lowerCase)) {
            return null;
        }
        for (C1727Qp1 c1727Qp1 : b) {
            List list = (List) c1727Qp1.N;
            EnumC7733u5 enumC7733u5 = (EnumC7733u5) c1727Qp1.O;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC1564Pa2.x(lowerCase, (String) it.next(), false)) {
                        return enumC7733u5;
                    }
                }
            }
        }
        return EnumC7733u5.WORKING;
    }
}
