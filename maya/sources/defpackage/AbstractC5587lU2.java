package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: lU2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5587lU2 {
    public static C1854Rv0 a;

    public static boolean a(int i, String str, byte[] bArr) {
        if (str.length() + i > bArr.length) {
            return false;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if ((bArr[i + i2] & 255) != str.charAt(i2)) {
                return false;
            }
        }
        return true;
    }

    public static final void b(Context context) {
        Map map;
        if (context.getDatabasePath("androidx.work.workdb").exists()) {
            C7363sb1 m = C7363sb1.m();
            String[] strArr = NE2.a;
            m.getClass();
            File databasePath = context.getDatabasePath("androidx.work.workdb");
            File file = new File(C1573Pd.a.a(context), "androidx.work.workdb");
            String[] strArr2 = NE2.a;
            int e = CP0.e(strArr2.length);
            if (e < 16) {
                e = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(e);
            for (String str : strArr2) {
                linkedHashMap.put(new File(databasePath.getPath() + str), new File(file.getPath() + str));
            }
            C1727Qp1 c1727Qp1 = new C1727Qp1(databasePath, file);
            boolean isEmpty = linkedHashMap.isEmpty();
            Object obj = c1727Qp1.O;
            Object obj2 = c1727Qp1.N;
            if (isEmpty) {
                map = Collections.singletonMap(obj2, obj);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                linkedHashMap2.put(obj2, obj);
                map = linkedHashMap2;
            }
            for (Map.Entry entry : map.entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        C7363sb1 m2 = C7363sb1.m();
                        String[] strArr3 = NE2.a;
                        file3.toString();
                        m2.getClass();
                    }
                    if (file2.renameTo(file3)) {
                        file2.toString();
                        file3.toString();
                    } else {
                        file2.toString();
                        file3.toString();
                    }
                    C7363sb1 m3 = C7363sb1.m();
                    String[] strArr4 = NE2.a;
                    m3.getClass();
                }
            }
        }
    }

    public static C6772qE1 c(String str) {
        Double j;
        long j2 = 60000;
        if (AbstractC2396Xa2.p(str)) {
            return new C6772qE1(60000L, false);
        }
        C3577dT0 a2 = YV2.a(Pattern.compile("retryDelay\"\\s*:\\s*\"(\\d+(?:\\.\\d+)?)s").matcher(str), 0, str);
        Long l = null;
        if (a2 != null && (j = AbstractC2188Va2.j((String) ((C3076bT0) a2.a()).get(1))) != null) {
            l = Long.valueOf((long) (j.doubleValue() * 1000));
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        boolean z = AbstractC1564Pa2.x(lowerCase, "perday", false) || AbstractC1564Pa2.x(lowerCase, "per day", false) || AbstractC1564Pa2.x(lowerCase, "daily", false);
        if (l != null && !z) {
            j2 = BU2.m(l.longValue(), 5000L, 300000L);
        } else if (z) {
            j2 = 3600000;
        }
        return new C6772qE1(j2, z);
    }

    public static String d(String str) {
        Object rk1;
        JSONArray optJSONArray;
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("error");
            rk1 = null;
            if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("details")) != null) {
                C9204zy0 v = BU2.v(0, optJSONArray.length());
                ArrayList arrayList = new ArrayList();
                Iterator it = v.iterator();
                while (((C8954yy0) it).P) {
                    JSONObject optJSONObject2 = optJSONArray.optJSONObject(((AbstractC7704ty0) it).a());
                    JSONArray optJSONArray2 = optJSONObject2 != null ? optJSONObject2.optJSONArray("violations") : null;
                    if (optJSONArray2 != null) {
                        arrayList.add(optJSONArray2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    JSONArray jSONArray = (JSONArray) it2.next();
                    C9204zy0 v2 = BU2.v(0, jSONArray.length());
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = v2.iterator();
                    while (((C8954yy0) it3).P) {
                        JSONObject optJSONObject3 = jSONArray.optJSONObject(((AbstractC7704ty0) it3).a());
                        if (optJSONObject3 != null) {
                            arrayList3.add(optJSONObject3);
                        }
                    }
                    YK.w(arrayList3, arrayList2);
                }
                Iterator it4 = arrayList2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    String optString = ((JSONObject) it4.next()).optString("quotaId");
                    if (optString.length() == 0) {
                        optString = null;
                    }
                    if (optString != null) {
                        rk1 = optString;
                        break;
                    }
                }
            }
            if (rk1 == null) {
                rk1 = "";
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (String) (rk1 instanceof RK1 ? "" : rk1);
    }
}
