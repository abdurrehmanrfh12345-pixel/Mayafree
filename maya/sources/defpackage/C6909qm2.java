package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: qm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6909qm2 {
    public static final C6909qm2 a = new Object();
    public static final List b = TK.m("find_tool", "run_tool", "get_current_time", "go_to_sleep", "search_web", "set_user_name");
    public static final Map c = CP0.f(new C1727Qp1("use_skill", "declPatchUseSkill"), new C1727Qp1("run_mission", "declPatchRunMission"), new C1727Qp1("ask_my_pc", "declPatchAskMyPc"), new C1727Qp1("add_reminder", "declPatchAddReminder"), new C1727Qp1("make_call", "declPatchMakeCall"), new C1727Qp1("create_document", "declPatchCreateDocument"), new C1727Qp1("update_website", "declPatchUpdateWebsite"), new C1727Qp1("read_document", "declPatchReadDocument"), new C1727Qp1("schedule_task", "declPatchScheduleTask"));
    public static volatile Map d;
    public static volatile String e;
    public static volatile Map f;

    /* JADX WARN: Type inference failed for: r0v0, types: [qm2, java.lang.Object] */
    static {
        I30 i30 = I30.N;
        d = i30;
        e = "";
        f = i30;
    }

    public static boolean a() {
        return !d.isEmpty();
    }

    public static boolean b(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        HashMap hashMap = new HashMap(jSONObject.length());
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONObject optJSONObject = jSONObject.optJSONObject(next);
            if (optJSONObject == null || !TX2.b(optJSONObject.optString("name"), next)) {
                return false;
            }
            hashMap.put(next, optJSONObject.toString());
        }
        if (!hashMap.keySet().containsAll(b)) {
            return false;
        }
        HashMap hashMap2 = new HashMap();
        if (jSONObject2 != null) {
            Iterator<String> keys2 = jSONObject2.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                String optString = jSONObject2.optString(next2);
                if (optString.length() <= 0) {
                    optString = null;
                }
                if (optString != null) {
                    hashMap2.put(next2, optString);
                }
            }
        }
        d = hashMap;
        f = hashMap2;
        e = str;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.LinkedHashMap, java.util.HashMap] */
    public static String c(String str, C1727Qp1... c1727Qp1Arr) {
        I30 i30;
        String str2 = (String) f.get(str);
        if (str2 == null) {
            return null;
        }
        if (c1727Qp1Arr.length == 0) {
            return str2;
        }
        int length = c1727Qp1Arr.length;
        if (length == 0) {
            i30 = I30.N;
        } else if (length != 1) {
            ?? linkedHashMap = new LinkedHashMap(CP0.e(c1727Qp1Arr.length));
            CP0.k(linkedHashMap, c1727Qp1Arr);
            i30 = linkedHashMap;
        } else {
            C1727Qp1 c1727Qp1 = c1727Qp1Arr[0];
            i30 = Collections.singletonMap(c1727Qp1.N, c1727Qp1.O);
        }
        return OZ2.a(new C5238k6(i30, 4), str2);
    }
}
