package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Bm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0157Bm2 {
    public static final List n;
    public static final C0021Ae2 o;
    public static final Set p;
    public static final Set q;
    public static final ArrayList r;
    public final InterfaceC0543Ff0 a;
    public final InterfaceC0543Ff0 b;
    public final InterfaceC0543Ff0 c;
    public final InterfaceC0439Ef0 d;
    public final InterfaceC0543Ff0 e;
    public final InterfaceC0543Ff0 f;
    public final ArrayList g;
    public final C0021Ae2 j;
    public volatile InterfaceC0439Ef0 h = C5253k92.e0;
    public volatile Set i = M30.N;
    public final C0021Ae2 k = new C0021Ae2(new C9158zm2(this, 0));
    public final C0021Ae2 l = new C0021Ae2(new C9158zm2(this, 1));
    public final C5534lH1 m = new C5534lH1(3);

    static {
        List m = TK.m("find_tool", "run_tool");
        n = m;
        o = new C0021Ae2(C5253k92.d0);
        p = AbstractC7835uU1.h("post_photo_to_social", "publish_content", "send_lead_message", "tap_text", "tap_element", "tap_coordinates", "swipe_screen", "scroll_screen", "scroll_to", "go_home", "go_back", "open_recents", "open_app_by_name", "browser_search", "read_screen_elements", "wait_for_screen_text", "type_text", "fill_form", "press_keys", "settings_toggle", "take_screenshot", "read_screen_text", "whatsapp_send_message", "whatsapp_send_to_number", "whatsapp_read_chat", "whatsapp_call", "whatsapp_send_file", "whatsapp_send_voice_note", "whatsapp_delete_message", "youtube_search_and_play", "youtube", "instagram", "facebook", "web_open", "web_read", "web_fill", "web_click", "web_submit", "instagram_reels", "save_script_to_notes", "send_report");
        q = AbstractC7835uU1.h("send_sms", "send_email", "send_webhook", "add_holding", "remove_holding", "add_reminder", "add_calendar_event", "save_contact", "schedule_task", "todoist_add_task", "todoist_complete_task", "notion_create_page", "notion_append_text", "telegram_send_message", "telegram_send_file", "github_create_issue", "github_create_pr", "gitlab_create_issue", "gitlab_write_file", "linear_create_issue", "drive_upload_file", "drive_share_link", "deep_research", "deploy_website", "unpublish_website", "publish_to_github", "set_git_identity", "create_website", "create_code_project", "create_document", "create_skill", "update_document", "run_mission", "post_to_social", "post_photo_to_social", "media_play_pause", "media_next", "media_previous", "look_through_camera", "whose_face", "enroll_face", "share_photo_with_everyone_in_it", "take_selfie", "smart_home_control", "web_click", "web_submit", "chess_start", "chess_move", "chess_undo", "chess_resign", "chess_lesson", "chess_analyze", "play_move_for_me", "play_invite", "play_answer_invite", "play_message", "play_find_match", "snakes_start", "snakes_roll", "snakes_quit", "ludo_start", "ludo_roll", "ludo_move", "ludo_play_for_me", "ludo_quit", "carrom_start", "carrom_play_for_me", "carrom_resign", "youtube", "press_keys", "instagram", "facebook", "ask_my_pc", "stop_pc_job", "send_file_to_pc");
        List list = AbstractC2232Vl2.a;
        int size = 80 - m.size();
        if (size < 0) {
            size = 0;
        }
        List l0 = SK.l0(AbstractC2232Vl2.a(), size);
        ArrayList arrayList = new ArrayList(UK.t(l0, 10));
        Iterator it = l0.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2128Ul2) it.next()).a);
        }
        r = arrayList;
    }

    public C0157Bm2(List list, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0543Ff0 interfaceC0543Ff03, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff04, InterfaceC0543Ff0 interfaceC0543Ff05) {
        this.a = interfaceC0543Ff0;
        this.b = interfaceC0543Ff02;
        this.c = interfaceC0543Ff03;
        this.d = interfaceC0439Ef0;
        this.e = interfaceC0543Ff04;
        this.f = interfaceC0543Ff05;
        this.g = SK.e0(new WB(new C9158zm2(this, 2), new C9158zm2(this, 3), new C9158zm2(this, 4)), list);
        this.j = new C0021Ae2(new VZ1(12, this, list));
    }

    public static final void a(JSONObject jSONObject, UG1 ug1, String str, String str2, String str3, String str4) {
        jSONObject.put(str3, jSONObject.get(str2));
        jSONObject.remove(str2);
        ((List) ug1.N).remove(str2);
        File file = W5.a;
        StringBuilder o2 = AbstractC8195vw.o("  run_tool: '", str2, "' adopted as '", str3, "' for ");
        o2.append(str);
        o2.append(" (");
        o2.append(str4);
        o2.append(")");
        W5.c(o2.toString());
    }

    public static final ArrayList b(ArrayList arrayList, JSONObject jSONObject) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (AbstractC2396Xa2.p(jSONObject.optString((String) next))) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public static JSONArray d(List list) {
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YK.w(((InterfaceC6659pm2) it.next()).b(), arrayList);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            JSONObject jSONObject = (JSONObject) it2.next();
            String optString = jSONObject.optString("name");
            if (jSONObject.has("_missing")) {
                File file = W5.a;
                YK1.d("TOOLS not in bundle: ", optString);
            } else if (optString.length() > 0 && hashSet.add(optString)) {
                jSONArray.put(jSONObject);
            } else if (optString.length() > 0) {
                File file2 = W5.a;
                AbstractC8195vw.v("TOOL DUPLICATE NAME '", optString, "' — later suite's version is unreachable");
            }
        }
        return jSONArray;
    }

    public final JSONObject c(String str) {
        JSONArray d = d(this.g);
        int length = d.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = d.optJSONObject(i);
            if (optJSONObject != null && TX2.b(optJSONObject.optString("name"), str)) {
                return optJSONObject;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x01dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02f9 A[Catch: Exception -> 0x0313, TRY_LEAVE, TryCatch #6 {Exception -> 0x0313, blocks: (B:90:0x02f1, B:92:0x02f9, B:167:0x02d8), top: B:166:0x02d8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, JSONObject jSONObject, boolean z, CS cs) {
        C0053Am2 c0053Am2;
        int i;
        long elapsedRealtime;
        String str2;
        boolean z2;
        Object l;
        String str3;
        String str4;
        C0157Bm2 c0157Bm2;
        JSONObject jSONObject2;
        boolean booleanValue;
        CharSequence charSequence;
        Object obj;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        char c;
        boolean z3;
        JSONObject jSONObject3;
        boolean z4;
        boolean z5;
        String str5;
        Object l2;
        C0573Fm2 c0573Fm2;
        int i2;
        Object obj2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String b;
        int i3;
        C5534lH1 c5534lH1;
        int i4;
        C0157Bm2 c0157Bm22;
        JSONObject jSONObject4;
        Collection collection;
        String str12;
        String message;
        int i5;
        int L;
        if (cs instanceof C0053Am2) {
            c0053Am2 = (C0053Am2) cs;
            int i6 = c0053Am2.a0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c0053Am2.a0 = i6 - Integer.MIN_VALUE;
                Object obj3 = c0053Am2.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0053Am2.a0;
                if (i != 0) {
                    LX2.c(obj3);
                    C1727Qp1 g = g(str, jSONObject);
                    String str13 = (String) g.N;
                    JSONObject jSONObject5 = (JSONObject) g.O;
                    if (TX2.b(str13, "run_tool")) {
                        File file = W5.a;
                        W5.c("run_tool NO TARGET — keys=[" + XT1.i(XT1.d(jSONObject5.keys()), ",", null, 62) + "]");
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC7316sP2.i(jSONObject5), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    elapsedRealtime = SystemClock.elapsedRealtime();
                    InterfaceC0543Ff0 interfaceC0543Ff02 = this.a;
                    c0053Am2.Q = this;
                    str2 = str;
                    c0053Am2.R = str2;
                    c0053Am2.S = str13;
                    c0053Am2.T = jSONObject5;
                    z2 = z;
                    c0053Am2.U = z2;
                    c0053Am2.W = elapsedRealtime;
                    c0053Am2.a0 = 1;
                    l = interfaceC0543Ff02.l(c0053Am2);
                    if (l == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str3 = str13;
                    str4 = "_reason";
                    c0157Bm2 = this;
                    jSONObject2 = jSONObject5;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                i2 = c0053Am2.X;
                                c0573Fm2 = (C0573Fm2) c0053Am2.Q;
                                LX2.c(obj3);
                                boolean z6 = i2 == 0;
                                c0573Fm2.getClass();
                                return C0573Fm2.b((String) obj3, "unlicensed", z6);
                            }
                            if (i != 4) {
                                if (i != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                str10 = (String) c0053Am2.Q;
                                try {
                                    LX2.c(obj3);
                                    str11 = "success";
                                    str8 = "_reason";
                                    str7 = "message";
                                    charSequence = "needs_input";
                                    str9 = null;
                                    try {
                                        jSONObject4 = (JSONObject) obj3;
                                        AtomicInteger atomicInteger = AbstractC8766yD0.a;
                                        str6 = str11;
                                        try {
                                            AbstractC8766yD0.c("t7", "tool-done name=" + str10 + " ok=" + jSONObject4.optBoolean(str6));
                                        } catch (Exception e) {
                                            e = e;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        str6 = str11;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                }
                                return jSONObject4;
                            }
                            i4 = c0053Am2.X;
                            str3 = c0053Am2.R;
                            c0157Bm22 = (C0157Bm2) c0053Am2.Q;
                            try {
                                LX2.c(obj3);
                                str11 = "success";
                                str8 = "_reason";
                                str7 = "message";
                                charSequence = "needs_input";
                                jSONObject4 = (JSONObject) obj3;
                                if (c0157Bm22.m.d != i4) {
                                    File file2 = W5.a;
                                    W5.c("TOOL " + str3 + " REFIRE — answered from the first call");
                                }
                                str10 = str3;
                                str9 = null;
                                AtomicInteger atomicInteger2 = AbstractC8766yD0.a;
                                str6 = str11;
                                AbstractC8766yD0.c("t7", "tool-done name=" + str10 + " ok=" + jSONObject4.optBoolean(str6));
                            } catch (Exception e4) {
                                e = e4;
                                str10 = str3;
                            }
                            return jSONObject4;
                            str6 = "success";
                            str8 = "_reason";
                            str7 = "message";
                            charSequence = "needs_input";
                            str9 = null;
                            if (e instanceof CancellationException) {
                                throw e;
                            }
                            File file3 = W5.a;
                            String name = e.getClass().getName();
                            String message2 = e.getMessage();
                            StackTraceElement[] stackTrace = e.getStackTrace();
                            if (3 >= stackTrace.length) {
                                collection = AbstractC6140ni.K(stackTrace);
                            } else {
                                ArrayList arrayList = new ArrayList(3);
                                int i7 = 0;
                                for (StackTraceElement stackTraceElement : stackTrace) {
                                    arrayList.add(stackTraceElement);
                                    i7++;
                                    if (i7 == 3) {
                                        break;
                                    }
                                }
                                collection = arrayList;
                            }
                            String R = SK.R(collection, " | ", null, null, null, 62);
                            StringBuilder o2 = AbstractC8195vw.o("TOOL ", str10, " THREW ", name, ": ");
                            o2.append(message2);
                            o2.append(" @ ");
                            o2.append(R);
                            W5.c(o2.toString());
                            if ((e instanceof JSONException) && (message = e.getMessage()) != null) {
                                int L2 = AbstractC1564Pa2.L(message, "No value for ", 0, false, 6);
                                if (L2 >= 0) {
                                    String obj4 = AbstractC1564Pa2.s0(message.substring(L2 + 13)).toString();
                                    int length = obj4.length();
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 >= length) {
                                            break;
                                        }
                                        char charAt = obj4.charAt(i8);
                                        if (!Character.isLetterOrDigit(charAt) && charAt != '_') {
                                            obj4 = obj4.substring(0, i8);
                                            break;
                                        }
                                        i8++;
                                    }
                                    if (obj4.length() != 0) {
                                        str12 = obj4;
                                        if (str12 != null) {
                                            jSONObject4 = AbstractC8195vw.s(str6, str7, AT0.i("'", str10, "' chalane ke liye '", str12, "' chahiye, jo call me nahi aaya. User se poochho ya sahi value ke saath dobara bhejo."), false);
                                            if (!AbstractC2396Xa2.p(charSequence)) {
                                                jSONObject4.put(str8, charSequence);
                                            }
                                        } else {
                                            String str14 = str8;
                                            jSONObject4 = AbstractC8195vw.s(str6, str7, AbstractC3830eU.k("Error in ", str10, ": ", e.getMessage()), false);
                                            if (!AbstractC2396Xa2.p("error")) {
                                                jSONObject4.put(str14, "error");
                                            }
                                        }
                                    }
                                } else {
                                    int L3 = AbstractC1564Pa2.L(message, "[\"", 0, false, 6);
                                    if (L3 >= 0 && AbstractC1564Pa2.x(message, "not found", false) && (L = AbstractC1564Pa2.L(message, "\"]", (i5 = L3 + 2), false, 4)) > i5) {
                                        str12 = message.substring(i5, L);
                                        if (str12 != null) {
                                        }
                                    }
                                }
                                return jSONObject4;
                            }
                            str12 = str9;
                            if (str12 != null) {
                            }
                            return jSONObject4;
                        }
                        z5 = c0053Am2.V;
                        boolean z7 = c0053Am2.U;
                        jSONObject3 = c0053Am2.T;
                        String str15 = c0053Am2.S;
                        String str16 = c0053Am2.R;
                        c0157Bm2 = (C0157Bm2) c0053Am2.Q;
                        LX2.c(obj3);
                        obj = "run_tool";
                        str5 = str15;
                        str4 = "_reason";
                        z4 = z7;
                        charSequence = "needs_input";
                        c = 2;
                        str2 = str16;
                        jSONObject2 = jSONObject3;
                        boolean z8 = z4;
                        z3 = ((Boolean) obj3).booleanValue();
                        z2 = z8;
                        boolean z9 = z5;
                        str3 = str5;
                        booleanValue = z9;
                        Set set = AbstractC4126ff0.a;
                        if ((booleanValue || !z3) && !AbstractC4126ff0.a(str3)) {
                            String str17 = !booleanValue ? "unlicensed" : "lease-stale";
                            File file4 = W5.a;
                            IB0.l("TOOL ", str3, " BLOCKED — ", str17);
                            C0573Fm2 c0573Fm22 = C0573Fm2.a;
                            InterfaceC0543Ff0 interfaceC0543Ff03 = c0157Bm2.b;
                            c0053Am2.Q = c0573Fm22;
                            c0053Am2.R = null;
                            c0053Am2.S = null;
                            c0053Am2.T = null;
                            c0053Am2.X = 0;
                            c0053Am2.a0 = 3;
                            l2 = interfaceC0543Ff03.l(c0053Am2);
                            if (l2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c0573Fm2 = c0573Fm22;
                            obj3 = l2;
                            i2 = 0;
                            if (i2 == 0) {
                            }
                            c0573Fm2.getClass();
                            return C0573Fm2.b((String) obj3, "unlicensed", z6);
                        }
                        Iterator it = c0157Bm2.g.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            if (((InterfaceC6659pm2) obj2).a().contains(str3)) {
                                break;
                            }
                        }
                        InterfaceC6659pm2 interfaceC6659pm2 = (InterfaceC6659pm2) obj2;
                        if (interfaceC6659pm2 == null) {
                            File file5 = W5.a;
                            AbstractC8195vw.v("TOOL ", str3, " UNKNOWN — no suite owns it");
                            AtomicInteger atomicInteger3 = AbstractC8766yD0.a;
                            AbstractC8766yD0.c("find_tool_miss", "name=".concat(str3));
                            C8408wm2 c8408wm2 = (C8408wm2) c0157Bm2.j.getValue();
                            Map map = C8408wm2.b;
                            ArrayList d = c8408wm2.d(5, str3);
                            boolean isEmpty = d.isEmpty();
                            ArrayList arrayList2 = d;
                            if (isEmpty) {
                                arrayList2 = c8408wm2.e(5, str3);
                            }
                            ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(((C7158rm2) it2.next()).a);
                            }
                            return AbstractC8195vw.s("success", "message", arrayList3.isEmpty() ? AbstractC1815Rl1.g("Unknown tool: ", str3, " — find_tool se sahi naam dhoondo.") : AT0.i("Unknown tool: ", str3, ". Shayad inme se koi: ", SK.R(arrayList3, ", ", null, null, null, 62), ". find_tool se confirm karke run_tool dobara chalao."), false);
                        }
                        if (z2 || (TX2.b(str2, obj) && !str3.equals(str2))) {
                            c0157Bm2.e.l(str3);
                        } else if (!n.contains(str3)) {
                            c0157Bm2.f.l(str3);
                        }
                        try {
                        } catch (Exception e5) {
                            e = e5;
                            str6 = "success";
                            str7 = "message";
                            str8 = str4;
                        }
                        if (!q.contains(str3)) {
                            str11 = "success";
                            str7 = "message";
                            str8 = str4;
                            try {
                                c0053Am2.Q = str3;
                                str9 = null;
                            } catch (Exception e6) {
                                e = e6;
                                str6 = str11;
                                str9 = null;
                                str10 = str3;
                                if (e instanceof CancellationException) {
                                }
                            }
                            try {
                                c0053Am2.R = null;
                                c0053Am2.S = null;
                                c0053Am2.T = null;
                                c0053Am2.a0 = 5;
                                obj3 = interfaceC6659pm2.c(str3, jSONObject2, c0053Am2);
                            } catch (Exception e7) {
                                e = e7;
                                str6 = str11;
                                str10 = str3;
                                if (e instanceof CancellationException) {
                                }
                            }
                            if (obj3 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            str10 = str3;
                            jSONObject4 = (JSONObject) obj3;
                            AtomicInteger atomicInteger22 = AbstractC8766yD0.a;
                            str6 = str11;
                            AbstractC8766yD0.c("t7", "tool-done name=" + str10 + " ok=" + jSONObject4.optBoolean(str6));
                            return jSONObject4;
                        }
                        try {
                            b = AbstractC5090jV2.b(str3, jSONObject2);
                            i3 = c0157Bm2.m.d;
                            c5534lH1 = c0157Bm2.m;
                            str11 = "success";
                            str7 = "message";
                            str8 = str4;
                        } catch (Exception e8) {
                            e = e8;
                            str11 = "success";
                            str7 = "message";
                            str8 = str4;
                            str10 = str3;
                            str6 = str11;
                            str9 = null;
                            if (e instanceof CancellationException) {
                            }
                        }
                        try {
                            C8229w4 c8229w4 = new C8229w4(interfaceC6659pm2, str3, jSONObject2, null, 7);
                            c0053Am2.Q = c0157Bm2;
                            c0053Am2.R = str3;
                            c0053Am2.S = null;
                            c0053Am2.T = null;
                            c0053Am2.X = i3;
                            c0053Am2.a0 = 4;
                            obj3 = c5534lH1.b(b, c8229w4, c0053Am2);
                        } catch (Exception e9) {
                            e = e9;
                            str10 = str3;
                            str6 = str11;
                            str9 = null;
                            if (e instanceof CancellationException) {
                            }
                        }
                        if (obj3 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i4 = i3;
                        c0157Bm22 = c0157Bm2;
                        jSONObject4 = (JSONObject) obj3;
                        if (c0157Bm22.m.d != i4) {
                        }
                        str10 = str3;
                        str9 = null;
                        AtomicInteger atomicInteger222 = AbstractC8766yD0.a;
                        str6 = str11;
                        AbstractC8766yD0.c("t7", "tool-done name=" + str10 + " ok=" + jSONObject4.optBoolean(str6));
                        return jSONObject4;
                    }
                    elapsedRealtime = c0053Am2.W;
                    boolean z10 = c0053Am2.U;
                    JSONObject jSONObject6 = c0053Am2.T;
                    String str18 = c0053Am2.S;
                    String str19 = c0053Am2.R;
                    c0157Bm2 = (C0157Bm2) c0053Am2.Q;
                    LX2.c(obj3);
                    l = obj3;
                    str4 = "_reason";
                    z2 = z10;
                    jSONObject2 = jSONObject6;
                    str3 = str18;
                    str2 = str19;
                }
                booleanValue = ((Boolean) l).booleanValue();
                AtomicInteger atomicInteger4 = AbstractC8766yD0.a;
                charSequence = "needs_input";
                obj = "run_tool";
                AbstractC8766yD0.c("t6.5", "license-gate ms=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                interfaceC0543Ff0 = c0157Bm2.c;
                if (interfaceC0543Ff0 == null) {
                    c0053Am2.Q = c0157Bm2;
                    c0053Am2.R = str2;
                    c0053Am2.S = str3;
                    c0053Am2.T = jSONObject2;
                    c0053Am2.U = z2;
                    c0053Am2.V = booleanValue;
                    c = 2;
                    c0053Am2.a0 = 2;
                    Object l3 = interfaceC0543Ff0.l(c0053Am2);
                    if (l3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    jSONObject3 = jSONObject2;
                    z4 = z2;
                    obj3 = l3;
                    String str20 = str3;
                    z5 = booleanValue;
                    str5 = str20;
                    jSONObject2 = jSONObject3;
                    boolean z82 = z4;
                    z3 = ((Boolean) obj3).booleanValue();
                    z2 = z82;
                    boolean z92 = z5;
                    str3 = str5;
                    booleanValue = z92;
                    Set set2 = AbstractC4126ff0.a;
                    if (booleanValue) {
                    }
                    if (!booleanValue) {
                    }
                    File file42 = W5.a;
                    IB0.l("TOOL ", str3, " BLOCKED — ", str17);
                    C0573Fm2 c0573Fm222 = C0573Fm2.a;
                    InterfaceC0543Ff0 interfaceC0543Ff032 = c0157Bm2.b;
                    c0053Am2.Q = c0573Fm222;
                    c0053Am2.R = null;
                    c0053Am2.S = null;
                    c0053Am2.T = null;
                    c0053Am2.X = 0;
                    c0053Am2.a0 = 3;
                    l2 = interfaceC0543Ff032.l(c0053Am2);
                    if (l2 == enumC7579tT) {
                    }
                } else {
                    c = 2;
                    z3 = true;
                    Set set22 = AbstractC4126ff0.a;
                    if (booleanValue) {
                    }
                    if (!booleanValue) {
                    }
                    File file422 = W5.a;
                    IB0.l("TOOL ", str3, " BLOCKED — ", str17);
                    C0573Fm2 c0573Fm2222 = C0573Fm2.a;
                    InterfaceC0543Ff0 interfaceC0543Ff0322 = c0157Bm2.b;
                    c0053Am2.Q = c0573Fm2222;
                    c0053Am2.R = null;
                    c0053Am2.S = null;
                    c0053Am2.T = null;
                    c0053Am2.X = 0;
                    c0053Am2.a0 = 3;
                    l2 = interfaceC0543Ff0322.l(c0053Am2);
                    if (l2 == enumC7579tT) {
                    }
                }
            }
        }
        c0053Am2 = new C0053Am2(this, cs);
        Object obj32 = c0053Am2.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0053Am2.a0;
        if (i != 0) {
        }
        booleanValue = ((Boolean) l).booleanValue();
        AtomicInteger atomicInteger42 = AbstractC8766yD0.a;
        charSequence = "needs_input";
        obj = "run_tool";
        AbstractC8766yD0.c("t6.5", "license-gate ms=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
        interfaceC0543Ff0 = c0157Bm2.c;
        if (interfaceC0543Ff0 == null) {
        }
    }

    public final JSONArray f(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        int i2;
        JSONArray d = d(this.g);
        boolean z3 = z2 && !z;
        if (z3) {
            ArrayList arrayList3 = r;
            arrayList = new ArrayList();
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (AbstractC4126ff0.a((String) next)) {
                    arrayList.add(next);
                }
            }
        } else {
            arrayList = r;
        }
        if (z3) {
            File file = W5.a;
            W5.c("TOOLS free tier declared=" + arrayList.size() + " of=" + r.size());
        }
        Set t0 = SK.t0(arrayList);
        C0261Cm2 c0261Cm2 = C0261Cm2.a;
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (c0261Cm2) {
            try {
                ArrayList arrayList4 = C0261Cm2.c;
                ArrayList arrayList5 = new ArrayList();
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (currentTimeMillis - ((Number) ((C1727Qp1) next2).O).longValue() <= 1800000) {
                        arrayList5.add(next2);
                    }
                }
                arrayList2 = new ArrayList(UK.t(arrayList5, 10));
                Iterator it3 = arrayList5.iterator();
                while (it3.hasNext()) {
                    arrayList2.add((String) ((C1727Qp1) it3.next()).N);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C9204zy0 v = BU2.v(0, d.length());
        ArrayList arrayList6 = new ArrayList();
        C8954yy0 it4 = v.iterator();
        while (true) {
            if (!it4.P) {
                break;
            }
            JSONObject optJSONObject = d.optJSONObject(it4.a());
            String optString = optJSONObject != null ? optJSONObject.optString("name") : null;
            if (optString != null) {
                arrayList6.add(optString);
            }
        }
        Set t02 = SK.t0(arrayList6);
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            Iterator it5 = arrayList.iterator();
            i = 0;
            while (it5.hasNext()) {
                if ((!t02.contains((String) it5.next())) && (i = i + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
        }
        ArrayList d0 = SK.d0(z3 ? H30.N : (List) this.d.a(), arrayList2);
        ArrayList arrayList7 = new ArrayList();
        Iterator it6 = d0.iterator();
        while (it6.hasNext()) {
            Object next3 = it6.next();
            String str = (String) next3;
            if (!t0.contains(str) && !n.contains(str)) {
                arrayList7.add(next3);
            }
        }
        List l0 = SK.l0(SK.E(arrayList7), i + 6);
        JSONArray jSONArray = new JSONArray();
        HashMap hashMap = new HashMap();
        int length = d.length();
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject optJSONObject2 = d.optJSONObject(i3);
            if (optJSONObject2 != null) {
                String optString2 = optJSONObject2.optString("name");
                if (t0.contains(optString2) || l0.contains(optString2)) {
                    hashMap.put(optString2, optJSONObject2);
                } else if (n.contains(optString2)) {
                    hashMap.put(optString2, optJSONObject2);
                }
            }
        }
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            JSONObject jSONObject = (JSONObject) hashMap.get((String) it7.next());
            if (jSONObject != null) {
                jSONArray.put(jSONObject);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj : l0) {
            if (hashMap.get((String) obj) != null) {
                arrayList8.add(obj);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        Iterator it8 = arrayList8.iterator();
        while (it8.hasNext()) {
            Object next4 = it8.next();
            if (arrayList2.contains((String) next4)) {
                arrayList9.add(next4);
            }
        }
        if (!arrayList9.isEmpty()) {
            File file2 = W5.a;
            W5.c("TOOL rescue-declared ".concat(SK.R(arrayList9, ",", null, null, null, 62)));
        }
        Iterator it9 = arrayList8.iterator();
        while (it9.hasNext()) {
            JSONObject jSONObject2 = (JSONObject) hashMap.get((String) it9.next());
            if (jSONObject2 != null) {
                jSONArray.put(jSONObject2);
            }
        }
        if (!arrayList8.isEmpty()) {
            File file3 = W5.a;
            AbstractC8195vw.v("TOOL promoted ", SK.R(arrayList8, ",", null, null, null, 62), " — earned Tier-0 on this device");
        }
        List list = n;
        if ((list instanceof Collection) && list.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it10 = list.iterator();
            i2 = 0;
            while (it10.hasNext()) {
                if (hashMap.get((String) it10.next()) != null && (i2 = i2 + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
        }
        int i4 = 86 - i2;
        if (jSONArray.length() > i4) {
            C9204zy0 v2 = BU2.v(i4, jSONArray.length());
            ArrayList arrayList10 = new ArrayList();
            C8954yy0 it11 = v2.iterator();
            while (it11.P) {
                JSONObject optJSONObject3 = jSONArray.optJSONObject(it11.a());
                String optString3 = optJSONObject3 != null ? optJSONObject3.optString("name") : null;
                if (optString3 != null) {
                    arrayList10.add(optString3);
                }
            }
            File file4 = W5.a;
            W5.c("TOOL BUDGET " + (jSONArray.length() + i2) + "/86 — dropped " + SK.R(arrayList10, ",", null, null, null, 62));
            while (jSONArray.length() > i4) {
                jSONArray.remove(jSONArray.length() - 1);
            }
        }
        Iterator it12 = n.iterator();
        while (it12.hasNext()) {
            JSONObject jSONObject3 = (JSONObject) hashMap.get((String) it12.next());
            if (jSONObject3 != null) {
                jSONArray.put(jSONObject3);
            }
        }
        C9204zy0 v3 = BU2.v(0, jSONArray.length());
        ArrayList arrayList11 = new ArrayList();
        C8954yy0 it13 = v3.iterator();
        while (it13.P) {
            JSONObject optJSONObject4 = jSONArray.optJSONObject(it13.a());
            String optString4 = optJSONObject4 != null ? optJSONObject4.optString("name") : null;
            if (optString4 != null) {
                arrayList11.add(optString4);
            }
        }
        ArrayList arrayList12 = new ArrayList();
        Iterator it14 = arrayList11.iterator();
        while (it14.hasNext()) {
            Object next5 = it14.next();
            if (!AbstractC2396Xa2.p((String) next5)) {
                arrayList12.add(next5);
            }
        }
        this.i = SK.t0(arrayList12);
        ArrayList arrayList13 = this.g;
        ArrayList arrayList14 = new ArrayList();
        Iterator it15 = arrayList13.iterator();
        while (it15.hasNext()) {
            YK.w(((InterfaceC6659pm2) it15.next()).a(), arrayList14);
        }
        Set t03 = SK.t0(arrayList14);
        ArrayList arrayList15 = new ArrayList();
        for (Object obj2 : arrayList) {
            String str2 = (String) obj2;
            if (!hashMap.containsKey(str2) && !t03.contains(str2)) {
                arrayList15.add(obj2);
            }
        }
        if (true ^ arrayList15.isEmpty()) {
            File file5 = W5.a;
            AbstractC8195vw.v("TOOL TIER0 MISSING ", SK.R(arrayList15, ",", null, null, null, 62), " — reachable only via find_tool");
        }
        return jSONArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v13 */
    public final C1727Qp1 g(String str, JSONObject jSONObject) {
        String str2;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        Iterator<String> keys;
        Object next;
        Object obj;
        Object rk1;
        JSONObject jSONObject2 = jSONObject;
        if (!str.equals("run_tool")) {
            return new C1727Qp1(str, jSONObject2);
        }
        Iterator<String> keys2 = jSONObject.keys();
        while (true) {
            if (!keys2.hasNext()) {
                break;
            }
            String next2 = keys2.next();
            if (!TX2.b(AbstractC7316sP2.a(next2), next2)) {
                JSONObject jSONObject3 = new JSONObject();
                Iterator<String> keys3 = jSONObject.keys();
                while (keys3.hasNext()) {
                    String next3 = keys3.next();
                    if (TX2.b(AbstractC7316sP2.a(next3), next3)) {
                        jSONObject3.put(next3, jSONObject2.get(next3));
                    }
                }
                Iterator<String> keys4 = jSONObject.keys();
                while (keys4.hasNext()) {
                    String next4 = keys4.next();
                    String a = AbstractC7316sP2.a(next4);
                    if (!TX2.b(a, next4) && a.length() > 0 && !jSONObject3.has(a)) {
                        jSONObject3.put(a, jSONObject2.get(next4));
                    }
                }
                jSONObject2 = jSONObject3;
            }
        }
        String b = AbstractC7316sP2.b(jSONObject2.optString("tool"));
        String b2 = b.length() == 0 ? AbstractC7316sP2.b(jSONObject2.optString("name")) : b;
        if (b2.length() == 0 || b2.equals("run_tool")) {
            return new C1727Qp1(str, jSONObject2);
        }
        HashSet hashSet = new HashSet(CP0.e(4));
        AbstractC6140ni.I(new String[]{"tool", "args_json", "text_arg", "text"}, hashSet);
        if (b.length() == 0) {
            hashSet.add("name");
        }
        JSONObject jSONObject4 = new JSONObject();
        Iterator<String> keys5 = jSONObject2.keys();
        while (keys5.hasNext()) {
            String next5 = keys5.next();
            if (!hashSet.contains(next5)) {
                jSONObject4.put(next5, jSONObject2.get(next5));
            }
        }
        String k = AbstractC8195vw.k("args_json", jSONObject2);
        if (k.length() > 0 && !k.equals("{}")) {
            try {
                rk1 = new JSONObject(k);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (SK1.a(rk1) != null) {
                try {
                    rk1 = new JSONObject(AbstractC7316sP2.d(k));
                } catch (Throwable th2) {
                    rk1 = new RK1(th2);
                }
            }
            if (SK1.a(rk1) != null) {
                File file = W5.a;
                int length = jSONObject4.length();
                String p0 = AbstractC1564Pa2.p0(160, k);
                StringBuilder q2 = AbstractC5894mj.q("run_tool ARGS UNPARSEABLE for '", length, b2, "' — falling back to ", " sibling arg(s): ");
                q2.append(p0);
                W5.c(q2.toString());
                rk1 = new JSONObject();
            }
            JSONObject jSONObject5 = (JSONObject) rk1;
            Iterator<String> keys6 = jSONObject5.keys();
            while (keys6.hasNext()) {
                String next6 = keys6.next();
                jSONObject4.put(next6, jSONObject5.get(next6));
            }
        }
        String k2 = AbstractC8195vw.k("text_arg", jSONObject2);
        if (k2.length() > 0 && jSONObject2.has("text")) {
            jSONObject4.put(k2, jSONObject2.optString("text"));
        } else if (jSONObject2.has("text") && !jSONObject4.has("text")) {
            jSONObject4.put("text", jSONObject2.get("text"));
        }
        JSONObject c = c(b2);
        boolean z = true;
        if (c != null && (optJSONObject = c.optJSONObject("parameters")) != null && (optJSONObject2 = optJSONObject.optJSONObject("properties")) != null && (keys = optJSONObject2.keys()) != null) {
            Set o2 = XT1.o(XT1.d(keys));
            if (!o2.isEmpty()) {
                JSONArray optJSONArray = optJSONObject.optJSONArray("required");
                C9204zy0 v = BU2.v(0, optJSONArray != null ? optJSONArray.length() : 0);
                ArrayList arrayList = new ArrayList();
                C8954yy0 it = v.iterator();
                while (it.P) {
                    String optString = optJSONArray != null ? optJSONArray.optString(it.a()) : null;
                    if (optString != null) {
                        arrayList.add(optString);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next7 = it2.next();
                    if (!AbstractC2396Xa2.p((String) next7)) {
                        arrayList2.add(next7);
                    }
                }
                UG1 obj2 = new Object();
                List n2 = XT1.n(XT1.f(XT1.d(jSONObject4.keys()), new P71(o2, 3)));
                obj2.N = n2;
                if (!((ArrayList) n2).isEmpty() && !b(arrayList2, jSONObject4).isEmpty()) {
                    for (String str3 : SK.q0((Iterable) obj2.N)) {
                        Iterator it3 = b(arrayList2, jSONObject4).iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it3.next();
                            if (AbstractC2396Xa2.o((String) obj, str3)) {
                                break;
                            }
                        }
                        String str4 = (String) obj;
                        if (str4 != null) {
                            a(jSONObject4, obj2, b2, str3, str4, "same name");
                            obj2 = obj2;
                        }
                    }
                    UG1 ug1 = obj2;
                    for (String str5 : SK.q0((Iterable) ug1.N)) {
                        if (str5.length() >= 3) {
                            ArrayList b3 = b(arrayList2, jSONObject4);
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it4 = b3.iterator();
                            while (it4.hasNext()) {
                                Object next8 = it4.next();
                                Locale locale = Locale.ROOT;
                                String lowerCase = ((String) next8).toLowerCase(locale);
                                String lowerCase2 = str5.toLowerCase(locale);
                                if (AbstractC1564Pa2.x(lowerCase, lowerCase2, false) || AbstractC1564Pa2.x(lowerCase2, lowerCase, false)) {
                                    arrayList3.add(next8);
                                }
                            }
                            Iterator it5 = arrayList3.iterator();
                            if (it5.hasNext()) {
                                next = it5.next();
                                if (it5.hasNext()) {
                                    int abs = Math.abs(((String) next).length() - str5.length());
                                    do {
                                        Object next9 = it5.next();
                                        int abs2 = Math.abs(((String) next9).length() - str5.length());
                                        if (abs > abs2) {
                                            next = next9;
                                            abs = abs2;
                                        }
                                    } while (it5.hasNext());
                                }
                            } else {
                                next = null;
                            }
                            String str6 = (String) next;
                            if (str6 != null) {
                                a(jSONObject4, ug1, b2, str5, str6, "name match");
                            }
                        }
                    }
                    ArrayList b4 = b(arrayList2, jSONObject4);
                    if (b4.size() == 1 && ((List) ug1.N).size() == 1) {
                        String str7 = (String) SK.K((List) ug1.N);
                        String str8 = (String) SK.K(b4);
                        jSONObject4.put(str8, jSONObject4.get(str7));
                        jSONObject4.remove(str7);
                        File file2 = W5.a;
                        AbstractC8195vw.z(AbstractC8195vw.o("  run_tool: '", str7, "' adopted as '", str8, "' for "), b2, " (only candidate)");
                    } else if ((!b4.isEmpty()) && (!((Collection) ug1.N).isEmpty())) {
                        File file3 = W5.a;
                        AbstractC8195vw.z(AbstractC8195vw.o("  run_tool: ", b2, " still missing [", SK.R(b4, ",", null, null, null, 62), "]; unclaimed ["), SK.R((Iterable) ug1.N, ",", null, null, null, 62), "] — too ambiguous to map");
                    }
                }
            }
        }
        File file4 = W5.a;
        String i = XT1.i(XT1.d(jSONObject4.keys()), ",", null, 62);
        if (jSONObject4.length() > 0) {
            str2 = "";
        } else {
            JSONObject c2 = c(b2);
            JSONObject optJSONObject3 = c2 != null ? c2.optJSONObject("parameters") : null;
            if (optJSONObject3 != null) {
                JSONArray optJSONArray2 = optJSONObject3.optJSONArray("required");
                z = (optJSONArray2 != null ? optJSONArray2.length() : 0) > 0;
            }
            str2 = z ? " EMPTY — the target will refuse for a missing arg" : " (none sent, none required)";
        }
        StringBuilder o3 = AbstractC8195vw.o("run_tool -> ", b2, " args=[", i, "]");
        o3.append(str2);
        W5.c(o3.toString());
        return new C1727Qp1(b2, jSONObject4);
    }
}
