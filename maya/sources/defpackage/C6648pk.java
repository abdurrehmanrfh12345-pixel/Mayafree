package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: pk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6648pk {
    public static final UG b = new UG(20);
    public static volatile C6648pk c;
    public final SharedPreferences a;

    public C6648pk(Context context) {
        this.a = context.getApplicationContext().getSharedPreferences("maya_whatsapp_autoreply", 0);
    }

    public static boolean b(C6648pk c6648pk, String str) {
        Object rk1;
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences = c6648pk.a;
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return false;
        }
        try {
            String string = sharedPreferences.getString("support_noticed", "{}");
            if (string == null) {
                string = "";
            }
            rk1 = new JSONObject(string);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            rk1 = new JSONObject();
        }
        JSONObject jSONObject = (JSONObject) rk1;
        long optLong = jSONObject.optLong(lowerCase, 0L);
        if (1 <= optLong && optLong <= currentTimeMillis && currentTimeMillis - optLong < 3600000) {
            return false;
        }
        jSONObject.put(lowerCase, currentTimeMillis);
        if (jSONObject.length() > 80) {
            Iterator it = SK.l0(SK.k0(XT1.m(XT1.d(jSONObject.keys())), new C6398ok(0, jSONObject)), jSONObject.length() - 80).iterator();
            while (it.hasNext()) {
                jSONObject.remove((String) it.next());
            }
        }
        sharedPreferences.edit().putString("support_noticed", jSONObject.toString()).apply();
        return true;
    }

    public static Set d(String str) {
        if (str == null) {
            str = "";
        }
        List d0 = AbstractC1564Pa2.d0(str, new char[]{'|'}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            AbstractC8195vw.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        return SK.t0(arrayList2);
    }

    public final Set a() {
        return d(this.a.getString("block", null));
    }

    public final C1701Qj c(String str) {
        boolean m = m();
        JSONObject optJSONObject = l().optJSONObject(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT));
        return new C1701Qj(optJSONObject != null ? optJSONObject.optLong("at") : 0L, optJSONObject != null ? optJSONObject.optInt("n") : 0, m ? 0 : this.a.getInt("total_today", 0));
    }

    public final String e() {
        C6534pH1 c6534pH1 = C4145fk.a;
        String obj = AbstractC1564Pa2.s0(h()).toString();
        return (obj.length() == 0 || C4145fk.d(obj).equals(C4145fk.d("Politely say I am busy right now and will reply myself soon. Keep it short, warm and friendly. Reply in the same language they wrote in."))) ? "Understand what they wrote and answer it properly, using what you know about me. Keep it short, warm and natural, in the language they wrote in. If it needs my decision, or you are not sure, say I will reply myself soon." : obj;
    }

    public final boolean f() {
        return this.a.getBoolean("enabled", false);
    }

    public final String g() {
        String str = null;
        String string = this.a.getString("fallback", null);
        if (string != null && (!AbstractC2396Xa2.p(string))) {
            str = string;
        }
        return str == null ? "Abhi busy hoon, thodi der me reply karta hoon." : str;
    }

    public final String h() {
        String string = this.a.getString("instructions", null);
        return string == null ? "" : string;
    }

    public final List i() {
        Object rk1;
        try {
            String string = this.a.getString("log", "[]");
            if (string == null) {
                string = "";
            }
            rk1 = new JSONArray(string);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            rk1 = new JSONArray();
        }
        JSONArray jSONArray = (JSONArray) rk1;
        C9204zy0 v = BU2.v(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = v.iterator();
        while (it.hasNext()) {
            JSONObject optJSONObject = jSONArray.optJSONObject(((AbstractC7704ty0) it).a());
            C5898mk c5898mk = null;
            if (optJSONObject != null) {
                long optLong = optJSONObject.optLong("at");
                String optString = optJSONObject.optString("chat");
                String optString2 = optJSONObject.optString("in");
                String optString3 = optJSONObject.optString("out");
                String optString4 = optJSONObject.optString("skip");
                c5898mk = new C5898mk(optLong, optString, optString2, optString3, optString4.length() > 0 ? optString4 : null, optJSONObject.optString("via"));
            }
            if (c5898mk != null) {
                arrayList.add(c5898mk);
            }
        }
        return SK.k0(arrayList, new C6108na(11));
    }

    public final void j(String str, String str2, String str3, String str4, String str5) {
        Object rk1;
        SharedPreferences sharedPreferences = this.a;
        try {
            String string = sharedPreferences.getString("log", "[]");
            if (string == null) {
                string = "";
            }
            rk1 = new JSONArray(string);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            rk1 = new JSONArray();
        }
        JSONArray jSONArray = (JSONArray) rk1;
        JSONObject put = new JSONObject().put("at", System.currentTimeMillis()).put("chat", AbstractC1564Pa2.p0(60, str)).put("in", AbstractC1564Pa2.p0(160, str2)).put("out", AbstractC1564Pa2.p0(160, str3));
        if (str4 == null) {
            str4 = "";
        }
        jSONArray.put(put.put("skip", str4).put("via", str5));
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int max = Math.max(0, jSONArray.length() - 60); max < length; max++) {
            jSONArray2.put(jSONArray.get(max));
        }
        sharedPreferences.edit().putString("log", jSONArray2.toString()).apply();
    }

    public final JSONObject l() {
        Object rk1;
        try {
            String string = this.a.getString("per_chat", "{}");
            if (string == null) {
                string = "";
            }
            rk1 = new JSONObject(string);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            rk1 = new JSONObject();
        }
        return (JSONObject) rk1;
    }

    public final boolean m() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(6) + (calendar.get(1) * 1000);
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences.getInt("day", 0) == i) {
            return false;
        }
        sharedPreferences.edit().putInt("day", i).putInt("total_today", 0).putString("per_chat", "{}").apply();
        return true;
    }

    public final void n(String str) {
        this.a.edit().putString("instructions", AbstractC1564Pa2.p0(1200, AbstractC1564Pa2.s0(str).toString())).apply();
    }

    public final boolean o() {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences.getBoolean("support_enabled", false) && sharedPreferences.getBoolean("support_granted", false);
    }

    public final EnumC6148nk p() {
        EnumC6148nk enumC6148nk = null;
        String string = this.a.getString("volume", null);
        EnumC6148nk[] values = EnumC6148nk.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            EnumC6148nk enumC6148nk2 = values[i];
            if (TX2.b(enumC6148nk2.N, string)) {
                enumC6148nk = enumC6148nk2;
                break;
            }
            i++;
        }
        return enumC6148nk == null ? EnumC6148nk.Q : enumC6148nk;
    }
}
