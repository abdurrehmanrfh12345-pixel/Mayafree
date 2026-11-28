package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: pI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6536pI {
    public static final C8356wZ2 b = new C8356wZ2(23);
    public static final List c = TK.m("api key", "api_key", "apikey", "secret", "password", "passwd", "token", "bearer", "credential", "private key", "sk-", "aiza", "nvapi-");
    public static volatile C6536pI d;
    public final File a;

    public C6536pI(File file) {
        this.a = file;
    }

    public static List a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return H30.N;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("text");
                if (!AbstractC2396Xa2.p(optString)) {
                    arrayList.add(new C6036nI(optJSONObject.optLong("at"), optString, optJSONObject.optString("project")));
                }
            }
        }
        return arrayList;
    }

    public static JSONArray d(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C6036nI c6036nI = (C6036nI) it.next();
            jSONArray.put(new JSONObject().put("at", c6036nI.a).put("text", c6036nI.b).put("project", c6036nI.c));
        }
        return jSONArray;
    }

    public final synchronized C6286oI b() {
        Object rk1;
        if (!this.a.exists()) {
            H30 h30 = H30.N;
            return new C6286oI(h30, h30);
        }
        try {
            JSONObject jSONObject = new JSONObject(AbstractC1250Ma0.k(this.a));
            rk1 = new C6286oI(a(jSONObject.optJSONArray("notes")), a(jSONObject.optJSONArray("edits")));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            H30 h302 = H30.N;
            rk1 = new C6286oI(h302, h302);
        }
        return (C6286oI) rk1;
    }

    public final synchronized boolean c(String str, String str2) {
        boolean z;
        try {
            String replaceAll = Pattern.compile("\\s+").matcher(AbstractC1564Pa2.s0(str).toString()).replaceAll(" ");
            if (replaceAll.length() >= 8 && replaceAll.length() <= 240) {
                String lowerCase = replaceAll.toLowerCase(Locale.ROOT);
                List list = c;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC1564Pa2.x(lowerCase, (String) it.next(), false)) {
                            z = true;
                            break;
                        }
                    }
                }
                z = Pattern.compile("[A-Za-z0-9_\\-]{28,}").matcher(replaceAll).find();
                if (z) {
                    return false;
                }
                C6286oI b2 = b();
                List list2 = b2.a;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC2396Xa2.o(((C6036nI) it2.next()).b, replaceAll)) {
                            return false;
                        }
                    }
                }
                e(C6286oI.b(b2, SK.e0(new C6036nI(System.currentTimeMillis(), replaceAll, str2), b2.a), null, 2));
                return true;
            }
            return false;
        } finally {
        }
    }

    public final synchronized void e(C6286oI c6286oI) {
        try {
            File parentFile = this.a.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file = this.a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("notes", d(SK.m0(60, c6286oI.a)));
            jSONObject.put("edits", d(SK.m0(200, c6286oI.b)));
            AbstractC1250Ma0.o(file, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }
}
