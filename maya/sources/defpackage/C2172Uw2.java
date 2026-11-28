package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.security.crypto.MasterKey;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Uw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2172Uw2 {
    public static volatile long A;
    public static volatile int B;
    public static volatile long C;
    public static volatile String D;
    public static volatile long E;
    public static volatile long F;
    public static volatile long G;
    public static volatile long H;
    public static volatile boolean I;
    public static final Set J;
    public static volatile long K;
    public static final Set L;
    public static volatile boolean M;
    public static volatile InterfaceC0543Ff0 N;
    public static volatile boolean O;
    public static volatile int P;
    public static volatile int Q;
    public static final C2172Uw2 a = new Object();
    public static final Map b;
    public static final Map c;
    public static final Set d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static Context h;
    public static volatile boolean i;
    public static final Object j;
    public static ArrayList k;
    public static ArrayList l;
    public static ArrayList m;
    public static volatile boolean n;
    public static volatile boolean o;
    public static volatile String p;
    public static volatile float q;
    public static volatile String r;
    public static volatile String s;
    public static volatile String t;
    public static volatile float u;
    public static volatile long v;
    public static volatile float w;
    public static volatile String x;
    public static volatile long y;
    public static volatile long z;

    /* JADX WARN: Type inference failed for: r0v0, types: [Uw2, java.lang.Object] */
    static {
        Map f2 = CP0.f(new C1727Qp1("boss", 100), new C1727Qp1("family", 70), new C1727Qp1("friend", 40), new C1727Qp1("guest", 10), new C1727Qp1("blocked", 0));
        b = f2;
        c = CP0.f(new C1727Qp1("owner", "boss"), new C1727Qp1("master", "boss"), new C1727Qp1("admin", "boss"), new C1727Qp1("creator", "boss"), new C1727Qp1("malik", "boss"), new C1727Qp1("family member", "family"), new C1727Qp1("trusted", "family"), new C1727Qp1("deputy", "family"), new C1727Qp1("wife", "family"), new C1727Qp1("husband", "family"), new C1727Qp1("brother", "family"), new C1727Qp1("sister", "family"), new C1727Qp1("bhai", "family"), new C1727Qp1("behen", "family"), new C1727Qp1("papa", "family"), new C1727Qp1("mummy", "family"), new C1727Qp1("mom", "family"), new C1727Qp1("dad", "family"), new C1727Qp1("ghar", "family"), new C1727Qp1("buddy", "friend"), new C1727Qp1("dost", "friend"), new C1727Qp1("yaar", "friend"), new C1727Qp1("stranger", "guest"), new C1727Qp1("visitor", "guest"), new C1727Qp1("unknown", "guest"), new C1727Qp1("ajnabi", "guest"), new C1727Qp1("banned", "blocked"), new C1727Qp1("denied", "blocked"), new C1727Qp1("no access", "blocked"), new C1727Qp1("block", "blocked"));
        d = f2.keySet();
        e = AbstractC7835uU1.h("get_weather", "get_time", "get_current_time", "get_date", "tell_joke", "get_news", "remember_fact", "search_web", "search_stock", "get_stock_quote", "get_stock_history", "play_music", "play_youtube", "youtube_search", "pause_media", "resume_media", "next_track", "previous_track", "now_playing", "get_battery_status", "whose_voice", "list_voices");
        f = AbstractC7835uU1.h("enroll_voice", "set_voice_role", "remove_voice", "arm_guard", "disarm_guard", "set_listen_mode", "factory_reset", "wipe_device", "enroll_face", "forget_face", "unlock_phone");
        g = AbstractC7835uU1.h("make_call", "send_sms", "whatsapp_send_message", "whatsapp_send_file", "whatsapp_send_voice_note", "whatsapp_call", "whatsapp_handle_chat", "whatsapp_stop_handling", "smart_home_control", "look_through_camera", "take_photo", "take_selfie", "record_video", "delete_file", "share_file", "share_text", "create_website", "update_website", "delete_website", "huntercode_task", "huntercode_push_github", "huntercode_deploy", "deploy_website", "unpublish_website", "website_data", "sos_alert", "add_favorite", "remove_favorite", "set_alarm", "set_timer", "type_text", "start_screen_share", "fill_form", "press_keys", "web_fill", "web_click", "web_submit", "instagram", "facebook", "maya_settings", "whose_face", "list_faces", "who_is_in_photo", "photos_of_person", "copy_photos_to_folder", "share_photo_with_everyone_in_it", "look_at_file", "edit_photo", "post_to_social", "reel_editor");
        j = new Object();
        k = new ArrayList();
        l = new ArrayList();
        m = new ArrayList();
        p = "Boss";
        q = 0.4f;
        r = "everyone";
        s = "";
        t = "";
        P = 5;
        x = "";
        D = "";
        Q = 5;
        J = AbstractC7835uU1.h("unlock_phone", "set_touch_guard", "disarm_guard", "arm_guard", "set_listen_mode", "factory_reset", "wipe_device", "enroll_voice", "remove_voice", "set_voice_role", "enroll_face", "forget_face");
        L = AbstractC7835uU1.h("go_to_sleep", "find_tool", "cancel_agent_task", "cancel_mission");
    }

    public static ArrayList A() {
        ArrayList arrayList;
        p();
        synchronized (j) {
            ArrayList arrayList2 = k;
            arrayList = new ArrayList(UK.t(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = (JSONObject) it.next();
                arrayList.add(new C7420sp2(jSONObject.optString("name"), jSONObject.optString("role", "guest"), jSONObject.optString("note", "")));
            }
        }
        return arrayList;
    }

    public static String B() {
        String str = r;
        if (n(str).equals("boss")) {
            return str;
        }
        C7131rg c7131rg = C7131rg.a;
        if (!C7131rg.b.c()) {
            return str;
        }
        Set set = ZL0.a;
        return (C7131rg.b.e() && C7131rg.b.b() == EnumC6882qg.Q) ? "boss" : str;
    }

    public static void C() {
        k = new ArrayList();
        l = new ArrayList();
        C1074Ki g2 = AbstractC4084fU2.g(new File(k(), "profiles.json"), C7686tt2.d0);
        int i2 = g2.b;
        if (i2 == 4) {
            X("GUARDIAN profiles.json unreadable and no backup — enrolment lost, kept as .corrupt");
        } else if (i2 == 2) {
            X("GUARDIAN profiles.json torn — loaded the previous good write");
        }
        String str = g2.a;
        if (str == null) {
            return;
        }
        try {
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("profiles");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
            }
            int length = optJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObject = optJSONArray.getJSONObject(i3);
                k.add(jSONObject);
                l.add(M(jSONObject));
                if (TX2.b(jSONObject.optString("role"), "boss")) {
                    p = jSONObject.optString("name", "Boss");
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void D() {
        float optDouble;
        C1074Ki g2 = AbstractC4084fU2.g(new File(k(), "state.json"), C7686tt2.e0);
        int i2 = g2.b;
        boolean z2 = true;
        if (i2 == 4) {
            ArrayList arrayList = k;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (TX2.b(((JSONObject) it.next()).optString("role"), "boss")) {
                        break;
                    }
                }
            }
            z2 = false;
            n = z2;
            X("GUARDIAN state.json unreadable and no backup — enabled=" + n + " (from enrolment), armed=false");
            return;
        }
        if (i2 == 2) {
            X("GUARDIAN state.json torn — loaded the previous good write");
        }
        String str = g2.a;
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            n = jSONObject.optBoolean("enabled", false);
            o = jSONObject.optBoolean("armed", false);
            p = jSONObject.optString("boss_name", p);
            r = n(jSONObject.optString("listen_mode", "everyone"));
            if (jSONObject.optInt("threshold_epoch", 1) < 3) {
                jSONObject.optDouble("threshold", -1.0d);
                optDouble = 0.4f;
            } else {
                optDouble = (float) jSONObject.optDouble("threshold", 0.4000000059604645d);
            }
            q = optDouble;
        } catch (Exception unused) {
        }
    }

    public static void E() {
        if (!i || I) {
            return;
        }
        I = true;
        Thread thread = new Thread(new RunnableC4695hw(2), "guardian-migrate");
        thread.setDaemon(true);
        thread.setPriority(1);
        thread.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [RK1] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v6, types: [float[]] */
    public static void F() {
        ArrayList arrayList;
        String optString;
        List list;
        ?? rk1;
        Object rk12;
        p();
        H72 h72 = I72.g;
        Context context = h;
        Context context2 = context == null ? null : context;
        if (context == null) {
            context = null;
        }
        I72 h2 = h72.h(context2, H72.j(context));
        if (h2 == null) {
            return;
        }
        synchronized (j) {
            try {
                ArrayList arrayList2 = k;
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!H((JSONObject) next).equals(h2.d)) {
                        arrayList3.add(next);
                    }
                }
                arrayList = new ArrayList(UK.t(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((JSONObject) it2.next()).optString("name"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it3 = arrayList.iterator();
        int i2 = 0;
        while (it3.hasNext()) {
            String str = (String) it3.next();
            p();
            synchronized (j) {
                JSONObject jSONObject = (JSONObject) SK.N(x(str), k);
                optString = jSONObject != null ? jSONObject.optString("id") : null;
            }
            if (optString == null) {
                list = H30.N;
            } else {
                File[] listFiles = i(optString).listFiles();
                List F2 = listFiles != null ? AbstractC6140ni.F(listFiles, new Z52(15)) : null;
                if (F2 == null) {
                    F2 = H30.N;
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = F2.iterator();
                while (it4.hasNext()) {
                    try {
                        byte[] i3 = AbstractC1250Ma0.i((File) it4.next());
                        ByteBuffer order = ByteBuffer.wrap(i3).order(ByteOrder.LITTLE_ENDIAN);
                        int length = i3.length / 2;
                        rk1 = new float[length];
                        for (int i4 = 0; i4 < length; i4++) {
                            rk1[i4] = order.getShort() / 32768.0f;
                        }
                    } catch (Throwable th2) {
                        rk1 = new RK1(th2);
                    }
                    boolean z2 = rk1 instanceof RK1;
                    float[] fArr = rk1;
                    if (z2) {
                        fArr = null;
                    }
                    float[] fArr2 = fArr;
                    if (fArr2 != null) {
                        arrayList4.add(fArr2);
                    }
                }
                list = arrayList4;
            }
            if (list.size() >= 3) {
                ArrayList arrayList5 = new ArrayList();
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    try {
                        rk12 = h2.e((float[]) it5.next());
                    } catch (Throwable th3) {
                        rk12 = new RK1(th3);
                    }
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    float[] fArr3 = (float[]) rk12;
                    if (fArr3 != null) {
                        arrayList5.add(fArr3);
                    }
                }
                if (arrayList5.size() >= 3) {
                    synchronized (j) {
                        int x2 = x(str);
                        if (x2 >= 0) {
                            ArrayList arrayList6 = new ArrayList(C7562tO2.D(arrayList5));
                            a0((JSONObject) k.get(x2), arrayList6);
                            ((JSONObject) k.get(x2)).put("model", h2.d);
                            l.set(x2, arrayList6);
                            N();
                            S();
                            h();
                            i2++;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        if (i2 > 0) {
            X("GUARDIAN moved " + i2 + " profile(s) to " + h2.d);
        }
    }

    public static String G(String str) {
        String H2;
        p();
        synchronized (j) {
            JSONObject jSONObject = (JSONObject) SK.N(x(str), k);
            H2 = jSONObject != null ? H(jSONObject) : null;
        }
        return H2;
    }

    public static String H(JSONObject jSONObject) {
        String optString = jSONObject.optString("model", "");
        return AbstractC2396Xa2.p(optString) ? I72.h.a() : optString;
    }

    public static boolean I() {
        if (!i) {
            return false;
        }
        H72 h72 = I72.g;
        List list = I72.j;
        Context context = h;
        if (context == null) {
            context = null;
        }
        ArrayList e0 = SK.e0(H72.j(context), list);
        if (!e0.isEmpty()) {
            Iterator it = e0.iterator();
            while (it.hasNext()) {
                O72 o72 = (O72) it.next();
                H72 h722 = I72.g;
                Context context2 = h;
                if (context2 == null) {
                    context2 = null;
                }
                if (h722.c(context2, o72) == 1) {
                    return false;
                }
            }
        }
        return true;
    }

    public static String J(String str) {
        if (str == null) {
            str = "";
        }
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        String str2 = (String) c.get(lowerCase);
        if (str2 != null) {
            lowerCase = str2;
        }
        return d.contains(lowerCase) ? lowerCase : "guest";
    }

    public static EnumC2668Zq2 K(String str) {
        Object rk1;
        EnumC2668Zq2 enumC2668Zq2;
        C1964Sw2 j2 = j();
        long currentTimeMillis = System.currentTimeMillis();
        int i2 = currentTimeMillis - G <= 8000 ? Q : 5;
        long j3 = v > 0 ? currentTimeMillis - v : -1L;
        boolean z2 = z();
        boolean z3 = false;
        boolean z4 = z() && t();
        if (z() && I()) {
            z3 = true;
        }
        boolean z5 = j2.d;
        int i3 = j2.e;
        String str2 = j2.b;
        try {
            C7131rg c7131rg = C7131rg.a;
            rk1 = Boolean.valueOf(C7131rg.b.c());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        boolean booleanValue = ((Boolean) rk1).booleanValue();
        if (!z2) {
            enumC2668Zq2 = booleanValue ? EnumC2668Zq2.APP_LOCK_GUARDIAN_OFF : EnumC2668Zq2.GUARDIAN_OFF;
        } else if (!z4) {
            enumC2668Zq2 = EnumC2668Zq2.NO_OWNER_VOICE;
        } else if (z3 || i2 == 4) {
            enumC2668Zq2 = EnumC2668Zq2.NO_RECOGNITION;
        } else {
            enumC2668Zq2 = EnumC2668Zq2.NOT_JUDGED;
            if (i2 != 5 && i2 != 3 && z5 && j3 >= 0 && j3 <= 8000) {
                enumC2668Zq2 = EnumC2668Zq2.NOT_OWNER;
                if (i3 != 3) {
                    if (i3 != 1) {
                        enumC2668Zq2 = EnumC2668Zq2.NOT_SURE;
                    } else if (str2.equals("boss")) {
                        enumC2668Zq2 = EnumC2668Zq2.OWNER;
                    }
                }
            }
        }
        String str3 = enumC2668Zq2.N;
        String lowerCase = AbstractC2628Zg2.o(i2).toLowerCase(Locale.ROOT);
        String str4 = j2.b;
        int i4 = j2.e;
        String format = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(j2.c)}, 1));
        boolean z6 = j2.d;
        String format2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(q)}, 1));
        StringBuilder h2 = AbstractC8232w42.h(str, " why=", str3, " judged=", lowerCase);
        h2.append(" role=");
        h2.append(str4);
        h2.append(" conf=");
        h2.append(AbstractC2628Zg2.z(i4));
        h2.append(" score=");
        h2.append(format);
        h2.append(" fresh=");
        h2.append(z6);
        YK1.f(h2, " age_ms=", j3, " bar=");
        h2.append(format2);
        X(h2.toString());
        return enumC2668Zq2;
    }

    public static C1727Qp1 L(String str) {
        int size;
        p();
        synchronized (j) {
            int x2 = x(str);
            size = x2 < 0 ? 0 : ((List) l.get(x2)).size();
        }
        return new C1727Qp1(Integer.valueOf(size), 10);
    }

    public static ArrayList M(JSONObject jSONObject) {
        JSONArray optJSONArray;
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray2 = jSONObject.optJSONArray("embeddings");
        if (optJSONArray2 != null) {
            int length = optJSONArray2.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONArray optJSONArray3 = optJSONArray2.optJSONArray(i2);
                if (optJSONArray3 != null && optJSONArray3.length() > 0) {
                    int length2 = optJSONArray3.length();
                    float[] fArr = new float[length2];
                    for (int i3 = 0; i3 < length2; i3++) {
                        fArr[i3] = (float) optJSONArray3.getDouble(i3);
                    }
                    arrayList.add(fArr);
                }
            }
        }
        if (arrayList.isEmpty() && (optJSONArray = jSONObject.optJSONArray("embedding")) != null && optJSONArray.length() > 0) {
            int length3 = optJSONArray.length();
            float[] fArr2 = new float[length3];
            for (int i4 = 0; i4 < length3; i4++) {
                fArr2[i4] = (float) optJSONArray.getDouble(i4);
            }
            arrayList.add(fArr2);
        }
        return arrayList;
    }

    public static void N() {
        C9204zy0 k2 = TK.k(l);
        ArrayList arrayList = new ArrayList(UK.t(k2, 10));
        C8954yy0 it = k2.iterator();
        while (it.P) {
            int a2 = it.a();
            QO1 qo1 = null;
            if (i) {
                C2566Yr0 c2566Yr0 = QO1.d;
                Context context = h;
                qo1 = C2566Yr0.q(context != null ? context : null, H((JSONObject) k.get(a2)));
            }
            Iterable iterable = (Iterable) l.get(a2);
            ArrayList arrayList2 = new ArrayList(UK.t(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList2.add(qo1 != null ? qo1.a((float[]) it2.next()) : new float[0]);
            }
            arrayList.add(new ArrayList(arrayList2));
        }
        m = new ArrayList(arrayList);
    }

    public static boolean O() {
        Set t0;
        p();
        synchronized (j) {
            try {
                C9204zy0 k2 = TK.k(k);
                ArrayList arrayList = new ArrayList();
                C8954yy0 it = k2.iterator();
                while (it.P) {
                    Object next = it.next();
                    if (((List) SK.N(((Number) next).intValue(), l)) != null && (!r5.isEmpty())) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(H((JSONObject) k.get(((Number) it2.next()).intValue())));
                }
                t0 = SK.t0(arrayList2);
            } catch (Throwable th) {
                throw th;
            }
        }
        Set<String> set = t0;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            for (String str : set) {
                H72 h72 = I72.g;
                Context context = h;
                if (context == null) {
                    context = null;
                }
                if (H72.e(context, str) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean P(String str) {
        p();
        synchronized (j) {
            try {
                int x2 = x(str);
                if (x2 < 0) {
                    return false;
                }
                String optString = ((JSONObject) k.get(x2)).optString("id");
                if (!AbstractC2396Xa2.p(optString)) {
                    try {
                        AbstractC1250Ma0.f(i(optString));
                    } catch (Throwable unused) {
                    }
                }
                k.remove(x2);
                l.remove(x2);
                if (x2 < m.size()) {
                    m.remove(x2);
                }
                S();
                h();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int Q(String str) {
        if (f.contains(str)) {
            return 100;
        }
        if (e.contains(str)) {
            return 10;
        }
        return g.contains(str) ? 70 : 40;
    }

    public static void R(String str, float[] fArr) {
        String optString;
        Object rk1;
        p();
        if (fArr.length < 8000) {
            return;
        }
        synchronized (j) {
            JSONObject jSONObject = (JSONObject) SK.N(x(str), k);
            optString = jSONObject != null ? jSONObject.optString("id") : null;
        }
        if (optString == null) {
            return;
        }
        try {
            File i2 = i(optString);
            File file = new File(i2, System.currentTimeMillis() + ".pcm");
            ByteBuffer order = ByteBuffer.allocate(fArr.length * 2).order(ByteOrder.LITTLE_ENDIAN);
            for (float f2 : fArr) {
                order.putShort((short) (BU2.k(f2, -1.0f, 1.0f) * 32767.0f));
            }
            AbstractC1250Ma0.n(file, order.array());
            File[] listFiles = i2.listFiles();
            List F2 = listFiles != null ? AbstractC6140ni.F(listFiles, new Z52(16)) : null;
            if (F2 == null) {
                F2 = H30.N;
            }
            if (F2.size() > 12) {
                Iterator it = SK.l0(F2, F2.size() - 12).iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
            }
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a2 = SK1.a(rk1);
        if (a2 != null) {
            X("GUARDIAN clip save failed ".concat(a2.getClass().getSimpleName()));
        }
    }

    public static void S() {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = k.iterator();
            while (it.hasNext()) {
                jSONArray.put((JSONObject) it.next());
            }
            if (AbstractC4084fU2.j(new File(k(), "profiles.json"), new JSONObject().put("profiles", jSONArray).put("updated_at", System.currentTimeMillis()).toString())) {
                return;
            }
            X("GUARDIAN profiles.json write failed — previous file kept");
        } catch (Exception unused) {
        }
    }

    public static void T() {
        try {
            if (AbstractC4084fU2.j(new File(k(), "state.json"), new JSONObject().put("enabled", n).put("armed", o).put("boss_name", p).put("threshold", q).put("threshold_epoch", 3).put("listen_mode", r).toString())) {
                return;
            }
            X("GUARDIAN state.json write failed — previous file kept");
        } catch (Exception unused) {
        }
    }

    public static void U(boolean z2) {
        p();
        n = z2;
        T();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        if (r4.equals("sirf boss") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (r4.equals("everyone") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x009d, code lost:
    
        r2 = "everyone";
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r4.equals("sabki") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if (r4.equals("owner") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r4.equals("mera") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (r4.equals("boss") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r4.equals("sab") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (r4.equals("off") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        if (r4.equals("all") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (r4.equals("me") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        if (r4.equals("") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
    
        if (r4.equals("onlyme") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009a, code lost:
    
        if (r4.equals("normal") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a5, code lost:
    
        if (r4.equals("only me") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0025, code lost:
    
        if (r4.equals("sirf-boss") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String V(String str) {
        p();
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        String str2 = "boss";
        switch (lowerCase.hashCode()) {
            case -1313720692:
                break;
            case -1039745817:
                break;
            case -1012207036:
                break;
            case 0:
                break;
            case 3480:
                break;
            case 96673:
                break;
            case 109935:
                break;
            case 113620:
                break;
            case 3029869:
                break;
            case 3347911:
                break;
            case 106164915:
                break;
            case 109192242:
                break;
            case 281977195:
                break;
            case 1956586179:
                break;
            case 1968591952:
                break;
            default:
                str2 = null;
                break;
        }
        if (str2 == null) {
            return null;
        }
        r = str2;
        T();
        return str2;
    }

    public static void W(C6343oW0 c6343oW0) {
        N = c6343oW0;
    }

    public static void X(String str) {
        try {
            W5.c(str);
        } catch (Throwable unused) {
        }
    }

    public static void Y(String str, C1756Qw2 c1756Qw2, String str2) {
        if (TX2.b(str2, "off") || TX2.b(str2, "no_boss")) {
            return;
        }
        C1964Sw2 j2 = j();
        boolean z2 = c1756Qw2.a;
        String str3 = j2.b;
        int i2 = j2.e;
        String format = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(j2.c)}, 1));
        boolean z3 = j2.d;
        String format2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(q)}, 1));
        String format3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(u())}, 1));
        boolean z4 = o;
        int Q2 = Q(str);
        StringBuilder sb = new StringBuilder("GUARD gate tool=");
        sb.append(str);
        sb.append(" allow=");
        sb.append(z2);
        sb.append(" why=");
        AbstractC3637di0.o(sb, str2, " role=", str3, " conf=");
        sb.append(AbstractC2628Zg2.z(i2));
        sb.append(" score=");
        sb.append(format);
        sb.append(" fresh=");
        sb.append(z3);
        sb.append(" bar=");
        sb.append(format2);
        sb.append(" hold=");
        sb.append(format3);
        sb.append(" armed=");
        sb.append(z4);
        sb.append(" need=");
        sb.append(Q2);
        X(sb.toString());
    }

    public static int Z(String str) {
        Integer num;
        if (TX2.b(str, "unknown") || (num = (Integer) b.get(str)) == null) {
            return 10;
        }
        return num.intValue();
    }

    public static int a(C2172Uw2 c2172Uw2) {
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (c2172Uw2) {
            try {
                if (currentTimeMillis - K >= 3000) {
                    B++;
                    K = currentTimeMillis;
                }
                i2 = B;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public static void a0(JSONObject jSONObject, List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            float[] fArr = (float[]) it.next();
            JSONArray jSONArray2 = new JSONArray();
            for (float f2 : fArr) {
                jSONArray2.put(f2);
            }
            jSONArray.put(jSONArray2);
        }
        jSONObject.put("embeddings", jSONArray);
        jSONObject.remove("embedding");
    }

    public static boolean c(String str, JSONObject jSONObject) {
        if (str.equals("set_touch_guard") && jSONObject != null) {
            C0161Bn2 c0161Bn2 = C0161Bn2.a;
            Boolean valueOf = jSONObject.has("on") ? Boolean.valueOf(jSONObject.optBoolean("on")) : null;
            Boolean valueOf2 = jSONObject.has("god_mode") ? Boolean.valueOf(jSONObject.optBoolean("god_mode")) : null;
            Boolean bool = Boolean.FALSE;
            if (!TX2.b(valueOf, bool) && !TX2.b(valueOf2, bool)) {
                return true;
            }
        }
        return false;
    }

    public static String d() {
        String str = p;
        return AbstractC2396Xa2.p(str) ? "Boss" : str;
    }

    public static boolean e() {
        String obj = AbstractC1564Pa2.s0(x).toString();
        boolean z2 = false;
        if (obj.length() == 0) {
            return false;
        }
        synchronized (j) {
            try {
                ArrayList arrayList = k;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        JSONObject jSONObject = (JSONObject) it.next();
                        if (AbstractC2396Xa2.o(AbstractC1564Pa2.s0(jSONObject.optString("name")).toString(), obj) && TX2.b(jSONObject.optString("role"), "boss")) {
                            z2 = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static String f(int i2, String str) {
        String d2 = d();
        if (AbstractC2628Zg2.a(i2)) {
            return AbstractC1815Rl1.g("[Voice Guardian] Guard mode ON, awaaz ", d2, " ki confirm nahi hui (koi ajnabi nahi). Koi tool mat chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Pehchan nahi paayi.'");
        }
        if (!(!AbstractC2396Xa2.p(str)) || str.equals("Unknown")) {
            str = "Ajnabi";
        }
        return AbstractC6454oy.g(AbstractC8195vw.o("[Voice Guardian — INTRUDER ALERT] Guard mode ON, ", d2, " yahan nahi hai, anjaan aawaz ('", str, "'). Koi tool mat chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: '"), d2, " ka phone hai. Door raho.'");
    }

    public static void g(String str) {
        String optString;
        p();
        synchronized (j) {
            JSONObject jSONObject = (JSONObject) SK.N(x(str), k);
            optString = jSONObject != null ? jSONObject.optString("id") : null;
        }
        if (optString != null && !AbstractC2396Xa2.p(optString)) {
            try {
                AbstractC1250Ma0.f(i(optString));
            } catch (Throwable unused) {
            }
        }
    }

    public static void h() {
        D = "";
        E = 0L;
    }

    public static File i(String str) {
        File k2 = k();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (Character.isLetterOrDigit(charAt) || charAt == '_') {
                sb.append(charAt);
            }
        }
        File file = new File(k2, "clips/".concat(sb.toString()));
        file.mkdirs();
        return file;
    }

    public static C1964Sw2 j() {
        boolean z2 = v > 0 && System.currentTimeMillis() - v < 10000 && H <= v;
        String str = s;
        if (AbstractC2396Xa2.p(str)) {
            str = "Unknown";
        }
        String str2 = str;
        String str3 = t;
        if (AbstractC2396Xa2.p(str3)) {
            str3 = "unknown";
        }
        return new C1964Sw2(str2, str3, u, z2, P, w);
    }

    public static File k() {
        Context context = h;
        if (context == null) {
            context = null;
        }
        File file = new File(context.getFilesDir(), "voice_guardian");
        file.mkdirs();
        return file;
    }

    public static void l() {
        p();
        o = false;
        A = 0L;
        B = 0;
        T();
    }

    public static String m() {
        Object next;
        String str = null;
        if (!i) {
            return null;
        }
        synchronized (j) {
            if (!k.isEmpty()) {
                Iterator it = VS2.n(new C3007bC(3, k)).entrySet().iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int intValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                        do {
                            Object next2 = it.next();
                            int intValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                            if (intValue < intValue2) {
                                next = next2;
                                intValue = intValue2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    str = (String) entry.getKey();
                }
            }
        }
        return str;
    }

    public static String n(String str) {
        String obj;
        String lowerCase = (str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT);
        return TX2.b(lowerCase, "boss") ? true : TX2.b(lowerCase, "trusted") ? "boss" : "everyone";
    }

    public static C1727Qp1 o(String str, String str2, List list, String str3, float f2, String str4) {
        p();
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            obj = "Someone";
        }
        String J2 = J(str2);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!(((float[]) obj2).length == 0)) {
                arrayList.add(obj2);
            }
        }
        List l0 = SK.l0(arrayList, 10);
        synchronized (j) {
            try {
                JSONObject put = new JSONObject().put("id", "vp_" + System.currentTimeMillis()).put("name", obj).put("role", J2).put("threshold", f2).put("model", str3).put("created_at", System.currentTimeMillis()).put("note", str4);
                a0(put, l0);
                int x2 = x(obj);
                if (x2 >= 0) {
                    put.put("id", ((JSONObject) k.get(x2)).optString("id", put.optString("id")));
                    k.set(x2, put);
                    l.set(x2, new ArrayList(l0));
                } else {
                    k.add(put);
                    l.add(new ArrayList(l0));
                }
                if (J2.equals("boss")) {
                    p = obj;
                    T();
                }
                N();
                S();
                h();
            } catch (Throwable th) {
                throw th;
            }
        }
        l0.size();
        return new C1727Qp1(obj, J2);
    }

    public static void p() {
        if (!i) {
            throw new IllegalStateException("VoiceGuardian.init() not called".toString());
        }
    }

    public static String s() {
        if (!z()) {
            return "";
        }
        String d2 = d();
        StringBuilder sb = new StringBuilder("\n\n## VOICE GUARDIAN — Maya ki awaaz-pehchaan security (SABSE UPAR priority)\n");
        ArrayList A2 = A();
        if (!A2.isEmpty()) {
            sb.append("- Enrolled voices: ");
            sb.append(SK.R(A2, ", ", null, null, C7686tt2.c0, 30));
            sb.append(".\n");
        } else {
            sb.append("- Abhi koi voice enrolled nahi hai. " + d2 + " keh sakte hain 'meri awaaz save karlo' — ");
            sb.append("tab `enroll_voice` (role=boss) se main unhe boss ke roop me enroll kar lungi.\n");
        }
        C1964Sw2 j2 = j();
        if (j2.d) {
            String str = j2.a;
            String str2 = j2.b;
            String format = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(j2.c)}, 1));
            StringBuilder o2 = AbstractC8195vw.o("- Abhi bol rahe hain: ", str, " (role=", str2, ", match=");
            o2.append(format);
            o2.append(").\n");
            sb.append(o2.toString());
        }
        if (I()) {
            sb.append("- ⚠️ Voice model abhi phone pe download ho raha hai — tab tak awaaz-pehchaan nahi hogi, sab tools normal chalenge.");
            Context context = h;
            if (context == null) {
                context = null;
            }
            String format2 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_guardian_models", 0);
            if (!TX2.b(sharedPreferences.getString("pending_notice_day", ""), format2)) {
                sharedPreferences.edit().putString("pending_notice_day", format2).apply();
                sb.append(" Pehli baat me " + d2 + " ko ek line me bata do: \"voice model download ho raha hai, thodi der me pehchaan lungi\" — phir dobara zikr mat karo.");
            }
            sb.append("\n");
        }
        AbstractC1815Rl1.k("- Guard/Away mode: ", o ? "ARMED 🔴" : "off", ".\n", sb);
        if (TX2.b(r, "boss")) {
            StringBuilder o3 = AbstractC8195vw.o("- 🎧 LISTEN MODE: SIRF ", d2, " — mic filter ON hai: sirf ", d2, " ki pehchaani hui awaaz tum tak pahunchti hai, baaki sab ki awaaz system pehle hi drop kar deta hai. Isliye beech-beech me lambi chuppi normal hai — us par comment mat karo. ");
            o3.append(d2);
            o3.append(" bole 'sabki suno / normal karo' to `set_listen_mode` mode=everyone.\n");
            sb.append(o3.toString());
        } else {
            AbstractC1815Rl1.k("- Listen mode: everyone (sab sunayi dete hain). ", d2, " bole 'sirf meri suno / doston ki awaaz ignore karo' (jab aas-paas log baat kar rahe hon) to `set_listen_mode` mode=boss — phir doosri awaazein tum tak pahunchengi hi nahi.\n", sb);
        }
        sb.append("- Rules: (1) BOSS ki har baat maano — full control. (2) family = trusted, normal kaam theek, par voice-guardian admin (enroll/role/arm) sirf boss. (3) friend = sirf masti/info (music, youtube, weather, search). (4) guest/unknown = baat karo par phone/message/call wale tools mat chalao, politely boss ko bulane ko kaho. (5) blocked = thanda vyavhaar, kuch mat karo. Jab koi tool permission-gate se block ho (result me '[Voice Guardian]' aaye), result me diye 1-3 shabd hi bolo — koi explanation nahi, kabhi raw system text mat padho. 'Pehchan liya' / 'tum hi ho' / koi match % SIRF `whose_voice` ke result se bolo — bina tool ke kabhi nahi. Voice enroll/role/guard commands sirf BOSS se accept karo.\n- Guardian tools: `enroll_voice` (kisi ki awaaz save/role set karo — abhi jo bol raha hai uski aawaz se), `list_voices`, `remove_voice`, `set_voice_role`, `arm_guard`/`disarm_guard` (away/guard mode on-off), `whose_voice` (abhi kaun bol raha hai).\n");
        if (o) {
            AbstractC1815Rl1.k("- ⚠️ Guard ARMED: ", d2, " ke alawa koi anjaan aawaz sunayi de to ek baar politely warning do. Phone SIRF tab lock hota hai jab wo anjaan aawaz koi sensitive kaam (message/call/device control) karwane ki koshish kare — sirf awaaz sunne par kabhi lock mat karo.\n", sb);
        }
        return sb.toString();
    }

    public static boolean t() {
        boolean z2;
        p();
        synchronized (j) {
            try {
                ArrayList arrayList = k;
                z2 = false;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (TX2.b(((JSONObject) it.next()).optString("role"), "boss")) {
                            z2 = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static float u() {
        float f2 = q;
        return BU2.h(Math.max(f2 - 0.05f, 0.25f), f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x036c A[Catch: all -> 0x0147, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0147, blocks: (B:56:0x00ec, B:59:0x00ff, B:61:0x010d, B:63:0x012d, B:65:0x013f, B:66:0x0150, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:75:0x0189, B:77:0x018f, B:80:0x0193, B:85:0x01c6, B:94:0x01db, B:96:0x0201, B:116:0x021b, B:119:0x0233, B:121:0x024f, B:125:0x025c, B:128:0x02b1, B:135:0x02c1, B:138:0x02e0, B:143:0x02eb, B:144:0x02f0, B:147:0x02f5, B:156:0x034b, B:159:0x036c, B:168:0x027e, B:175:0x0292, B:177:0x02a8), top: B:55:0x00ec }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0273  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1860Rw2 v(float[] fArr) {
        Set<String> t0;
        float f2;
        boolean z2;
        int i2;
        int C2;
        int i3;
        int C3;
        String str;
        int i4;
        HashMap hashMap;
        int i5;
        String str2;
        int i6;
        float[] fArr2;
        List list;
        float[] a2;
        p();
        synchronized (j) {
            try {
                C9204zy0 k2 = TK.k(k);
                ArrayList arrayList = new ArrayList();
                C8954yy0 it = k2.iterator();
                while (it.P) {
                    Object next = it.next();
                    if (!((Collection) l.get(((Number) next).intValue())).isEmpty()) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(H((JSONObject) k.get(((Number) it2.next()).intValue())));
                }
                t0 = SK.t0(arrayList2);
            } catch (Throwable th) {
                throw th;
            }
        }
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        for (String str3 : t0) {
            H72 h72 = I72.g;
            Context context = h;
            if (context == null) {
                context = null;
            }
            I72 e2 = H72.e(context, str3);
            if (e2 != null && (a2 = e2.a(fArr)) != null) {
                C2566Yr0 c2566Yr0 = QO1.d;
                Context context2 = h;
                QO1 q2 = C2566Yr0.q(context2 == null ? null : context2, str3);
                hashMap2.put(str3, a2);
                hashMap3.put(str3, q2);
                hashMap4.put(str3, q2 != null ? q2.a(a2) : new float[0]);
            }
        }
        if (hashMap2.isEmpty()) {
            return new C1860Rw2("Unknown", "unknown", 0.0f, false, null, null, false, 5, 0.0f, 352);
        }
        String str4 = "";
        String str5 = "";
        synchronized (j) {
            try {
                int size = l.size();
                int i7 = -1;
                String str6 = "";
                int i8 = 0;
                int i9 = -1;
                float f3 = -1.0f;
                float f4 = -1.0f;
                while (true) {
                    f2 = 1.0f;
                    if (i8 >= size) {
                        break;
                    }
                    List list2 = (List) l.get(i8);
                    if (!list2.isEmpty()) {
                        String H2 = H((JSONObject) k.get(i8));
                        float[] fArr3 = (float[]) hashMap2.get(H2);
                        if (fArr3 != null) {
                            str2 = str5;
                            QO1 qo1 = (QO1) hashMap3.get(H2);
                            float[] fArr4 = (float[]) hashMap4.get(H2);
                            if (fArr4 == null) {
                                hashMap = hashMap4;
                                i6 = size;
                                fArr2 = new float[0];
                            } else {
                                hashMap = hashMap4;
                                i6 = size;
                                fArr2 = fArr4;
                            }
                            List list3 = (List) SK.N(i8, m);
                            int size2 = list2.size();
                            int i10 = 0;
                            float f5 = -1.0f;
                            while (i10 < size2) {
                                List list4 = list2;
                                float[] fArr5 = (float[]) list2.get(i10);
                                int i11 = size2;
                                int i12 = i9;
                                if (fArr5.length == fArr3.length) {
                                    H72 h722 = I72.g;
                                    float d2 = H72.d(fArr3, fArr5);
                                    float[] fArr6 = list3 != null ? (float[]) SK.N(i10, list3) : null;
                                    if (qo1 == null || fArr6 == null) {
                                        list = list3;
                                    } else {
                                        list = list3;
                                        if (fArr2.length == 2 && fArr6.length == 2) {
                                            d2 = 1.0f / (((float) Math.exp((-(((((d2 - fArr2[0]) / fArr2[1]) + ((d2 - fArr6[0]) / fArr6[1])) * 0.5f) - qo1.b)) / qo1.c)) + 1.0f);
                                        }
                                    }
                                    if (d2 > f5) {
                                        f5 = d2;
                                    }
                                } else {
                                    list = list3;
                                }
                                i10++;
                                size2 = i11;
                                list2 = list4;
                                i9 = i12;
                                list3 = list;
                            }
                            i5 = i9;
                            if (f5 >= 0.0f) {
                                if (f5 > f3) {
                                    str6 = ((JSONObject) k.get(i8)).optString("name", "Someone");
                                    f4 = f3;
                                    i9 = i7;
                                    i7 = i8;
                                    str4 = H2;
                                    f3 = f5;
                                } else if (f5 > f4) {
                                    i9 = i8;
                                    f4 = f5;
                                }
                                i8++;
                                str5 = str2;
                                hashMap4 = hashMap;
                                size = i6;
                            }
                            i9 = i5;
                            i8++;
                            str5 = str2;
                            hashMap4 = hashMap;
                            size = i6;
                        }
                    }
                    hashMap = hashMap4;
                    i5 = i9;
                    str2 = str5;
                    i6 = size;
                    i9 = i5;
                    i8++;
                    str5 = str2;
                    hashMap4 = hashMap;
                    size = i6;
                }
                int i13 = i9;
                String str7 = str5;
                if (i7 < 0) {
                    i4 = 5;
                } else {
                    JSONObject jSONObject = (JSONObject) k.get(i7);
                    float[] fArr7 = (float[]) hashMap2.get(str4);
                    if (hashMap3.get(str4) == null) {
                        f2 = 0.78f;
                    }
                    float f6 = q * f2;
                    float f7 = q;
                    float h2 = BU2.h(Math.max(f7 - 0.05f, 0.25f), f7) * f2;
                    if (f4 >= 0.0f && f3 - f4 < 0.06f) {
                        z2 = false;
                        String optString = jSONObject.optString("name", "Someone");
                        long currentTimeMillis = System.currentTimeMillis();
                        String str8 = D;
                        long j2 = currentTimeMillis - E;
                        int i14 = 3;
                        if (z2) {
                            if (f3 >= f6) {
                                i2 = 1;
                            } else if (f3 >= h2 && !AbstractC2396Xa2.p(str8) && j2 <= 180000 && j2 >= 0 && AbstractC2396Xa2.o(AbstractC1564Pa2.s0(optString).toString(), AbstractC1564Pa2.s0(str8).toString()) && (!AbstractC2396Xa2.p(optString))) {
                                i2 = 2;
                            }
                            C2 = AbstractC8195vw.C(i2);
                            if (C2 == 0) {
                                D = optString;
                                E = currentTimeMillis;
                                return new C1860Rw2(optString, jSONObject.optString("role", "guest"), BU2.e(f3, 0.0f), true, fArr7, str6, false, 1, fArr.length / 16000.0f, 64);
                            }
                            if (C2 == 1) {
                                return new C1860Rw2(optString, jSONObject.optString("role", "guest"), BU2.e(f3, 0.0f), true, fArr7, str6, true, 2, 0.0f, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                            }
                            if (C2 == 2) {
                                float f8 = q;
                                float min = Math.min(0.15f, BU2.h(Math.max(f8 - 0.05f, 0.25f), f8)) * f2;
                                if (z2 && f3 < min) {
                                    i3 = 1;
                                    C3 = AbstractC8195vw.C(i3);
                                    if (C3 != 0) {
                                        if (C3 != 1) {
                                            throw new RuntimeException();
                                        }
                                        i14 = 4;
                                    }
                                    if (!z2 && i13 >= 0) {
                                        String optString2 = jSONObject.optString("role", "guest");
                                        String optString3 = ((JSONObject) k.get(i13)).optString("role", "guest");
                                        str = Z(optString2) > Z(optString3) ? optString2 : optString3;
                                        i4 = i14;
                                        return new C1860Rw2("Unknown", AbstractC2396Xa2.p(str) ? "unknown" : str, BU2.e(f3, 0.0f), false, (float[]) hashMap2.get(str4), str6, false, i4, 0.0f, 320);
                                    }
                                }
                                i3 = 2;
                                C3 = AbstractC8195vw.C(i3);
                                if (C3 != 0) {
                                }
                                if (!z2) {
                                    String optString22 = jSONObject.optString("role", "guest");
                                    String optString32 = ((JSONObject) k.get(i13)).optString("role", "guest");
                                    if (Z(optString22) > Z(optString32)) {
                                    }
                                    i4 = i14;
                                    return new C1860Rw2("Unknown", AbstractC2396Xa2.p(str) ? "unknown" : str, BU2.e(f3, 0.0f), false, (float[]) hashMap2.get(str4), str6, false, i4, 0.0f, 320);
                                }
                            }
                            i4 = i14;
                        }
                        i2 = 3;
                        C2 = AbstractC8195vw.C(i2);
                        if (C2 == 0) {
                        }
                    }
                    z2 = true;
                    String optString4 = jSONObject.optString("name", "Someone");
                    long currentTimeMillis2 = System.currentTimeMillis();
                    String str82 = D;
                    long j22 = currentTimeMillis2 - E;
                    int i142 = 3;
                    if (z2) {
                    }
                    i2 = 3;
                    C2 = AbstractC8195vw.C(i2);
                    if (C2 == 0) {
                    }
                }
                str = str7;
                return new C1860Rw2("Unknown", AbstractC2396Xa2.p(str) ? "unknown" : str, BU2.e(f3, 0.0f), false, (float[]) hashMap2.get(str4), str6, false, i4, 0.0f, 320);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static C1860Rw2 w(byte[] bArr) {
        if (!z() || !t()) {
            return null;
        }
        int length = bArr.length / 2;
        float[] fArr = new float[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            fArr[i2] = ((short) ((bArr[i3 + 1] << 8) | (bArr[i3] & 255))) / 32768.0f;
        }
        C3180bt0 c3180bt0 = C2994b82.d;
        Context context = h;
        if (context == null) {
            context = null;
        }
        float[] fArr2 = (float[]) c3180bt0.p(context).c(fArr).N;
        if (fArr2.length < ((int) 16000.0f)) {
            return null;
        }
        return v(fArr2);
    }

    public static int x(String str) {
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        Iterator it = k.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (AbstractC8195vw.k("name", (JSONObject) it.next()).toLowerCase(Locale.ROOT).equals(lowerCase)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static void y(Context context) {
        if (i) {
            return;
        }
        synchronized (j) {
            if (i) {
                return;
            }
            h = context.getApplicationContext();
            C();
            D();
            i = true;
            N();
            k.size();
        }
    }

    public static boolean z() {
        return i && n;
    }

    public final C1727Qp1 b(String str, String str2, String str3, List list) {
        p();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (true ^ (((float[]) obj).length == 0)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return new C1727Qp1(EnumC1652Pw2.Q, str);
        }
        String obj2 = AbstractC1564Pa2.s0(str).toString();
        if (obj2.length() == 0) {
            obj2 = "Someone";
        }
        String str4 = obj2;
        synchronized (j) {
            int x2 = x(str4);
            if (x2 < 0 || !H((JSONObject) k.get(x2)).equals(str3)) {
                return new C1727Qp1(EnumC1652Pw2.N, (String) o(str4, str2, arrayList, str3, 0.4f, "").N);
            }
            List list2 = (List) l.get(x2);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (!C7562tO2.j((float[]) it.next(), list2)) {
                        X("GUARDIAN add refused — take does not match the saved voice");
                        return new C1727Qp1(EnumC1652Pw2.P, ((JSONObject) k.get(x2)).optString("name", str4));
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(C7562tO2.D(SK.d0(arrayList, list2)));
            a0((JSONObject) k.get(x2), arrayList2);
            ((JSONObject) k.get(x2)).put("model", str3);
            l.set(x2, arrayList2);
            N();
            S();
            h();
            X("GUARDIAN added " + arrayList.size() + " print(s) -> " + arrayList2.size());
            return new C1727Qp1(EnumC1652Pw2.O, ((JSONObject) k.get(x2)).optString("name", str4));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[LOOP:0: B:11:0x0069->B:20:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(long j2, CS cs) {
        C2068Tw2 c2068Tw2;
        C2172Uw2 c2172Uw2;
        EnumC7579tT enumC7579tT;
        int i2;
        Future b2;
        long elapsedRealtime;
        Future future;
        C2172Uw2 c2172Uw22;
        long j3;
        long j4;
        if (cs instanceof C2068Tw2) {
            c2068Tw2 = (C2068Tw2) cs;
            int i3 = c2068Tw2.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2068Tw2.X = i3 - Integer.MIN_VALUE;
                c2172Uw2 = this;
                Object obj = c2068Tw2.V;
                enumC7579tT = EnumC7579tT.N;
                i2 = c2068Tw2.X;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (!z() || !t()) {
                        return Boolean.FALSE;
                    }
                    long j5 = v;
                    R72 r72 = R72.s;
                    if (r72 == null || (b2 = r72.b()) == null) {
                        Q = 4;
                        G = System.currentTimeMillis();
                        return Boolean.FALSE;
                    }
                    elapsedRealtime = SystemClock.elapsedRealtime();
                    future = b2;
                    c2172Uw22 = c2172Uw2;
                    j3 = elapsedRealtime + j2;
                    j4 = j5;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j3 = c2068Tw2.U;
                    elapsedRealtime = c2068Tw2.T;
                    j4 = c2068Tw2.S;
                    future = c2068Tw2.R;
                    c2172Uw22 = c2068Tw2.Q;
                    LX2.c(obj);
                }
                while (!future.isDone() && SystemClock.elapsedRealtime() < j3) {
                    c2068Tw2.Q = c2172Uw22;
                    c2068Tw2.R = future;
                    c2068Tw2.S = j4;
                    c2068Tw2.T = elapsedRealtime;
                    c2068Tw2.U = j3;
                    c2068Tw2.X = 1;
                    if (AbstractC4040fJ2.d(30L, c2068Tw2) != enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                boolean z2 = v <= j4;
                int i4 = z2 ? 1 : future.isDone() ? 2 : 3;
                c2172Uw22.getClass();
                Q = i4;
                G = System.currentTimeMillis();
                StringBuilder n2 = AbstractC8195vw.n("GUARD fresh ", AbstractC2628Zg2.o(i4).toLowerCase(Locale.ROOT), " waited=", SystemClock.elapsedRealtime() - elapsedRealtime);
                n2.append("ms");
                X(n2.toString());
                return Boolean.valueOf(z2);
            }
        }
        c2172Uw2 = this;
        c2068Tw2 = new C2068Tw2(c2172Uw2, cs);
        Object obj2 = c2068Tw2.V;
        enumC7579tT = EnumC7579tT.N;
        i2 = c2068Tw2.X;
        if (i2 != 0) {
        }
        while (!future.isDone()) {
            c2068Tw2.Q = c2172Uw22;
            c2068Tw2.R = future;
            c2068Tw2.S = j4;
            c2068Tw2.T = elapsedRealtime;
            c2068Tw2.U = j3;
            c2068Tw2.X = 1;
            if (AbstractC4040fJ2.d(30L, c2068Tw2) != enumC7579tT) {
            }
        }
        if (v <= j4) {
        }
        if (z2) {
        }
        c2172Uw22.getClass();
        Q = i4;
        G = System.currentTimeMillis();
        StringBuilder n22 = AbstractC8195vw.n("GUARD fresh ", AbstractC2628Zg2.o(i4).toLowerCase(Locale.ROOT), " waited=", SystemClock.elapsedRealtime() - elapsedRealtime);
        n22.append("ms");
        X(n22.toString());
        return Boolean.valueOf(z2);
    }

    public final C1756Qw2 r(String str, JSONObject jSONObject) {
        C1727Qp1 c1727Qp1;
        String str2;
        String g2;
        if (L.contains(str)) {
            return new C1756Qw2(null, true, false);
        }
        if (c(str, jSONObject)) {
            if (z() && t()) {
                Y(str, new C1756Qw2(null, true, false), "arm_only");
            }
            return new C1756Qw2(null, true, false);
        }
        if (!z()) {
            c1727Qp1 = new C1727Qp1(new C1756Qw2(null, true, false), "off");
        } else if (!t()) {
            c1727Qp1 = new C1727Qp1(new C1756Qw2(null, true, false), "no_boss");
        } else if (I()) {
            if (!M) {
                M = true;
                X("GUARDIAN model pending — gate open until it downloads");
            }
            c1727Qp1 = new C1727Qp1(new C1756Qw2(null, true, false), "model_pending");
        } else {
            C1964Sw2 j2 = j();
            boolean z2 = o && SystemClock.elapsedRealtime() < y && j2.e == 4 && e() && (v == z || j2.d) && Q(str) < 100 && !J.contains(str);
            if (z2) {
                str2 = "family";
            } else if (j2.d && !AbstractC2628Zg2.a(j2.e)) {
                str2 = j2.b;
            } else if (o) {
                boolean z3 = j2.d;
                String str3 = j2.b;
                if (z3) {
                    if (AbstractC2396Xa2.p(str3)) {
                        str3 = "unknown";
                    }
                    str2 = str3;
                } else {
                    str2 = "unknown";
                }
            } else {
                c1727Qp1 = new C1727Qp1(new C1756Qw2(null, true, false), "no_evidence");
            }
            int Z = Z(str2);
            int Q2 = Q(str);
            if (Z >= Q2) {
                c1727Qp1 = new C1727Qp1(new C1756Qw2(null, true, false), z2 ? "face" : "trusted");
            } else {
                int i2 = j2.e;
                String format = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(j2.c)}, 1));
                boolean z4 = o;
                StringBuilder o2 = AbstractC8195vw.o("GUARD block tool=", str, " role=", str2, " conf=");
                o2.append(AbstractC2628Zg2.z(i2));
                o2.append(" score=");
                o2.append(format);
                o2.append(" armed=");
                o2.append(z4);
                o2.append(" need=");
                o2.append(Q2);
                o2.append(" have=");
                o2.append(Z);
                X(o2.toString());
                if (!j2.d || AbstractC2628Zg2.a(j2.e)) {
                    if (o && !O && (j2.e == 5 || !O())) {
                        O = true;
                        boolean O2 = O();
                        try {
                            InterfaceC0543Ff0 interfaceC0543Ff0 = N;
                            if (interfaceC0543Ff0 != null) {
                                interfaceC0543Ff0.l(Boolean.valueOf(O2));
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    c1727Qp1 = new C1727Qp1(new C1756Qw2((j2.e == 5 || !O()) ? AbstractC1815Rl1.g("[Voice Guardian] Awaaz-pehchan is phone pe chal nahi rahi, guard mode ON. '", str, "' MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Pehchan band hai — Settings.'") : AT0.i("[Voice Guardian] Awaaz ", d(), " ki confirm nahi hui (guard mode ON). '", str, "' MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Pehchan nahi paayi.'"), false, false), "refused_unsure");
                } else {
                    boolean z5 = o && ((Q(str) >= 70) || (o ? a(this) : B) >= 2);
                    if (!o || z5) {
                        String str4 = j2.a;
                        d();
                        if (!(!AbstractC2396Xa2.p(str4)) || str4.equals("Unknown")) {
                            str4 = "aap";
                        }
                        if (str2.equals("blocked")) {
                            g2 = AT0.i("[Voice Guardian] '", str4, "' BLOCKED hai. '", str, "' bilkul mat chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Nahi.'");
                        } else {
                            String str5 = AbstractC2396Xa2.p(str2) ? "unknown" : str2;
                            StringBuilder sb = new StringBuilder("[Voice Guardian] Is aawaz ('");
                            sb.append(str4);
                            sb.append("', role=");
                            sb.append((Object) str5);
                            sb.append(") ko '");
                            g2 = AbstractC6454oy.g(sb, str, "' ki permission nahi. Tool MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Permission nahi.'");
                        }
                    } else {
                        g2 = AbstractC6454oy.g(AbstractC8195vw.o("[Voice Guardian] Is aawaz ('", j2.a, "', role=", str2, ") ko '"), str, "' ki permission nahi, guard mode ON. Tool MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Nahi. Agli baar lock.'");
                    }
                    c1727Qp1 = new C1727Qp1(new C1756Qw2(g2, false, z5), "refused");
                }
            }
        }
        C1756Qw2 c1756Qw2 = (C1756Qw2) c1727Qp1.N;
        Y(str, c1756Qw2, (String) c1727Qp1.O);
        return c1756Qw2;
    }
}
