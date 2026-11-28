package defpackage;

import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class JS2 {
    public static C1854Rv0 a;

    /* JADX WARN: Removed duplicated region for block: B:102:0x01c0 A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:15:0x0026, B:18:0x0030, B:22:0x003d, B:23:0x0048, B:24:0x005b, B:26:0x0063, B:31:0x0099, B:35:0x0075, B:37:0x00a0, B:38:0x00ae, B:40:0x00b4, B:43:0x00c3, B:48:0x00c7, B:49:0x00e0, B:51:0x00e7, B:55:0x010a, B:59:0x00f9, B:61:0x0111, B:62:0x011f, B:64:0x0125, B:67:0x013f, B:72:0x0143, B:73:0x0156, B:75:0x015c, B:79:0x016f, B:82:0x017c, B:88:0x0180, B:89:0x018e, B:91:0x0194, B:94:0x01a3, B:99:0x01a7, B:100:0x01ba, B:102:0x01c0, B:105:0x01d3, B:106:0x01ec, B:108:0x01f2, B:110:0x021c, B:113:0x0232, B:116:0x024a), top: B:14:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063 A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:15:0x0026, B:18:0x0030, B:22:0x003d, B:23:0x0048, B:24:0x005b, B:26:0x0063, B:31:0x0099, B:35:0x0075, B:37:0x00a0, B:38:0x00ae, B:40:0x00b4, B:43:0x00c3, B:48:0x00c7, B:49:0x00e0, B:51:0x00e7, B:55:0x010a, B:59:0x00f9, B:61:0x0111, B:62:0x011f, B:64:0x0125, B:67:0x013f, B:72:0x0143, B:73:0x0156, B:75:0x015c, B:79:0x016f, B:82:0x017c, B:88:0x0180, B:89:0x018e, B:91:0x0194, B:94:0x01a3, B:99:0x01a7, B:100:0x01ba, B:102:0x01c0, B:105:0x01d3, B:106:0x01ec, B:108:0x01f2, B:110:0x021c, B:113:0x0232, B:116:0x024a), top: B:14:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4 A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:15:0x0026, B:18:0x0030, B:22:0x003d, B:23:0x0048, B:24:0x005b, B:26:0x0063, B:31:0x0099, B:35:0x0075, B:37:0x00a0, B:38:0x00ae, B:40:0x00b4, B:43:0x00c3, B:48:0x00c7, B:49:0x00e0, B:51:0x00e7, B:55:0x010a, B:59:0x00f9, B:61:0x0111, B:62:0x011f, B:64:0x0125, B:67:0x013f, B:72:0x0143, B:73:0x0156, B:75:0x015c, B:79:0x016f, B:82:0x017c, B:88:0x0180, B:89:0x018e, B:91:0x0194, B:94:0x01a3, B:99:0x01a7, B:100:0x01ba, B:102:0x01c0, B:105:0x01d3, B:106:0x01ec, B:108:0x01f2, B:110:0x021c, B:113:0x0232, B:116:0x024a), top: B:14:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7 A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:15:0x0026, B:18:0x0030, B:22:0x003d, B:23:0x0048, B:24:0x005b, B:26:0x0063, B:31:0x0099, B:35:0x0075, B:37:0x00a0, B:38:0x00ae, B:40:0x00b4, B:43:0x00c3, B:48:0x00c7, B:49:0x00e0, B:51:0x00e7, B:55:0x010a, B:59:0x00f9, B:61:0x0111, B:62:0x011f, B:64:0x0125, B:67:0x013f, B:72:0x0143, B:73:0x0156, B:75:0x015c, B:79:0x016f, B:82:0x017c, B:88:0x0180, B:89:0x018e, B:91:0x0194, B:94:0x01a3, B:99:0x01a7, B:100:0x01ba, B:102:0x01c0, B:105:0x01d3, B:106:0x01ec, B:108:0x01f2, B:110:0x021c, B:113:0x0232, B:116:0x024a), top: B:14:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0111 A[EDGE_INSN: B:60:0x0111->B:61:0x0111 BREAK  A[LOOP:2: B:49:0x00e0->B:57:0x010d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125 A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:15:0x0026, B:18:0x0030, B:22:0x003d, B:23:0x0048, B:24:0x005b, B:26:0x0063, B:31:0x0099, B:35:0x0075, B:37:0x00a0, B:38:0x00ae, B:40:0x00b4, B:43:0x00c3, B:48:0x00c7, B:49:0x00e0, B:51:0x00e7, B:55:0x010a, B:59:0x00f9, B:61:0x0111, B:62:0x011f, B:64:0x0125, B:67:0x013f, B:72:0x0143, B:73:0x0156, B:75:0x015c, B:79:0x016f, B:82:0x017c, B:88:0x0180, B:89:0x018e, B:91:0x0194, B:94:0x01a3, B:99:0x01a7, B:100:0x01ba, B:102:0x01c0, B:105:0x01d3, B:106:0x01ec, B:108:0x01f2, B:110:0x021c, B:113:0x0232, B:116:0x024a), top: B:14:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015c A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:15:0x0026, B:18:0x0030, B:22:0x003d, B:23:0x0048, B:24:0x005b, B:26:0x0063, B:31:0x0099, B:35:0x0075, B:37:0x00a0, B:38:0x00ae, B:40:0x00b4, B:43:0x00c3, B:48:0x00c7, B:49:0x00e0, B:51:0x00e7, B:55:0x010a, B:59:0x00f9, B:61:0x0111, B:62:0x011f, B:64:0x0125, B:67:0x013f, B:72:0x0143, B:73:0x0156, B:75:0x015c, B:79:0x016f, B:82:0x017c, B:88:0x0180, B:89:0x018e, B:91:0x0194, B:94:0x01a3, B:99:0x01a7, B:100:0x01ba, B:102:0x01c0, B:105:0x01d3, B:106:0x01ec, B:108:0x01f2, B:110:0x021c, B:113:0x0232, B:116:0x024a), top: B:14:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0194 A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:15:0x0026, B:18:0x0030, B:22:0x003d, B:23:0x0048, B:24:0x005b, B:26:0x0063, B:31:0x0099, B:35:0x0075, B:37:0x00a0, B:38:0x00ae, B:40:0x00b4, B:43:0x00c3, B:48:0x00c7, B:49:0x00e0, B:51:0x00e7, B:55:0x010a, B:59:0x00f9, B:61:0x0111, B:62:0x011f, B:64:0x0125, B:67:0x013f, B:72:0x0143, B:73:0x0156, B:75:0x015c, B:79:0x016f, B:82:0x017c, B:88:0x0180, B:89:0x018e, B:91:0x0194, B:94:0x01a3, B:99:0x01a7, B:100:0x01ba, B:102:0x01c0, B:105:0x01d3, B:106:0x01ec, B:108:0x01f2, B:110:0x021c, B:113:0x0232, B:116:0x024a), top: B:14:0x0026 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0308Cy1 a(String str) {
        Object rk1;
        Object rk12;
        JSONObject optJSONObject;
        C5756mA1 c5756mA1;
        Iterator it;
        Iterator it2;
        boolean z;
        Iterator it3;
        Iterator it4;
        C4628hf0 c4628hf0;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        C5879mf0 c5879mf0 = null;
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || !jSONObject.has("v")) {
            return null;
        }
        try {
            optJSONObject = jSONObject.optJSONObject("me");
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (optJSONObject != null) {
            String optString = optJSONObject.optString("id");
            if (optString.length() == 0) {
                optString = null;
            }
            if (optString != null) {
                c5756mA1 = new C5756mA1(optString, optJSONObject.optString("name"));
                List<JSONObject> d = d(jSONObject.optJSONArray("friends"));
                ArrayList arrayList = new ArrayList();
                for (JSONObject jSONObject2 : d) {
                    String optString2 = jSONObject2.optString("id");
                    if (optString2.length() == 0) {
                        c4628hf0 = null;
                    } else {
                        String optString3 = jSONObject2.optString("name");
                        C2566Yr0 c2566Yr0 = NB1.O;
                        String optString4 = jSONObject2.optString("status");
                        c2566Yr0.getClass();
                        c4628hf0 = new C4628hf0(optString2, optString3, C2566Yr0.y(optString4), jSONObject2.optLong("last_seen", 0L));
                    }
                    if (c4628hf0 != null) {
                        arrayList.add(c4628hf0);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (hashSet.add(((C4628hf0) next).a)) {
                        arrayList2.add(next);
                    }
                }
                List l0 = SK.l0(arrayList2, 250);
                List d2 = d(jSONObject.optJSONArray("requests"));
                ArrayList arrayList3 = new ArrayList();
                it2 = d2.iterator();
                while (true) {
                    z = false;
                    if (it2.hasNext()) {
                        break;
                    }
                    JSONObject jSONObject3 = (JSONObject) it2.next();
                    String optString5 = jSONObject3.optString("id");
                    C5879mf0 c5879mf02 = optString5.length() == 0 ? c5879mf0 : new C5879mf0(optString5, jSONObject3.optString("name"), jSONObject3.optBoolean("out", false));
                    if (c5879mf02 != null) {
                        arrayList3.add(c5879mf02);
                    }
                    c5879mf0 = null;
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    C5879mf0 c5879mf03 = (C5879mf0) next2;
                    if (hashSet2.add(new C1727Qp1(c5879mf03.a, Boolean.valueOf(c5879mf03.c)))) {
                        arrayList4.add(next2);
                    }
                }
                List<JSONObject> d3 = d(jSONObject.optJSONArray("blocked"));
                ArrayList arrayList5 = new ArrayList();
                for (JSONObject jSONObject4 : d3) {
                    String optString6 = jSONObject4.optString("id");
                    if (optString6.length() == 0) {
                        optString6 = null;
                    }
                    C5756mA1 c5756mA12 = optString6 != null ? new C5756mA1(optString6, jSONObject4.optString("name")) : null;
                    if (c5756mA12 != null) {
                        arrayList5.add(c5756mA12);
                    }
                }
                HashSet hashSet3 = new HashSet();
                ArrayList arrayList6 = new ArrayList();
                it4 = arrayList5.iterator();
                while (it4.hasNext()) {
                    Object next3 = it4.next();
                    if (hashSet3.add(((C5756mA1) next3).a)) {
                        arrayList6.add(next3);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (JSONObject jSONObject5 : d(jSONObject.optJSONArray("threads"))) {
                    String optString7 = jSONObject5.optString("peer");
                    if (optString7.length() != 0) {
                        List<JSONObject> d4 = d(jSONObject5.optJSONArray("messages"));
                        ArrayList arrayList7 = new ArrayList(UK.t(d4, 10));
                        for (JSONObject jSONObject6 : d4) {
                            arrayList7.add(new LY(optString7, jSONObject6.optBoolean("me", z), jSONObject6.optString("text"), jSONObject6.optLong("ts", 0L), jSONObject6.optLong("seq", 0L)));
                            z = false;
                        }
                        List m0 = SK.m0(100, arrayList7);
                        z = false;
                        int optInt = jSONObject5.optInt("unread", 0);
                        linkedHashMap.put(optString7, new MY(optInt < 0 ? 0 : optInt, jSONObject5.optLong("read_seq", 0L), optString7, m0));
                        if (linkedHashMap.size() >= 250) {
                            break;
                        }
                    }
                }
                rk12 = new C0308Cy1(c5756mA1, l0, arrayList4, arrayList6, linkedHashMap);
                return (C0308Cy1) (!(rk12 instanceof RK1) ? null : rk12);
            }
        }
        c5756mA1 = null;
        List<JSONObject> d5 = d(jSONObject.optJSONArray("friends"));
        ArrayList arrayList8 = new ArrayList();
        while (r2.hasNext()) {
        }
        HashSet hashSet4 = new HashSet();
        ArrayList arrayList22 = new ArrayList();
        it = arrayList8.iterator();
        while (it.hasNext()) {
        }
        List l02 = SK.l0(arrayList22, 250);
        List d22 = d(jSONObject.optJSONArray("requests"));
        ArrayList arrayList32 = new ArrayList();
        it2 = d22.iterator();
        while (true) {
            z = false;
            if (it2.hasNext()) {
            }
            c5879mf0 = null;
        }
        HashSet hashSet22 = new HashSet();
        ArrayList arrayList42 = new ArrayList();
        it3 = arrayList32.iterator();
        while (it3.hasNext()) {
        }
        List<JSONObject> d32 = d(jSONObject.optJSONArray("blocked"));
        ArrayList arrayList52 = new ArrayList();
        while (r2.hasNext()) {
        }
        HashSet hashSet32 = new HashSet();
        ArrayList arrayList62 = new ArrayList();
        it4 = arrayList52.iterator();
        while (it4.hasNext()) {
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        while (r0.hasNext()) {
        }
        rk12 = new C0308Cy1(c5756mA1, l02, arrayList42, arrayList62, linkedHashMap2);
        return (C0308Cy1) (!(rk12 instanceof RK1) ? null : rk12);
    }

    public static String b(C0308Cy1 c0308Cy1) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        C5756mA1 c5756mA1 = c0308Cy1.a;
        if (c5756mA1 != null) {
            jSONObject.put("me", new JSONObject().put("id", c5756mA1.a).put("name", c5756mA1.b));
        }
        JSONArray jSONArray = new JSONArray();
        for (C4628hf0 c4628hf0 : c0308Cy1.b) {
            jSONArray.put(new JSONObject().put("id", c4628hf0.a).put("name", c4628hf0.b).put("status", c4628hf0.c.N).put("last_seen", c4628hf0.d));
        }
        jSONObject.put("friends", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        for (C5879mf0 c5879mf0 : c0308Cy1.c) {
            jSONArray2.put(new JSONObject().put("id", c5879mf0.a).put("name", c5879mf0.b).put("out", c5879mf0.c));
        }
        jSONObject.put("requests", jSONArray2);
        JSONArray jSONArray3 = new JSONArray();
        for (C5756mA1 c5756mA12 : c0308Cy1.d) {
            jSONArray3.put(new JSONObject().put("id", c5756mA12.a).put("name", c5756mA12.b));
        }
        jSONObject.put("blocked", jSONArray3);
        JSONArray jSONArray4 = new JSONArray();
        for (MY my : c0308Cy1.e.values()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("peer", my.a);
            jSONObject2.put("unread", my.c);
            jSONObject2.put("read_seq", my.d);
            JSONArray jSONArray5 = new JSONArray();
            for (LY ly : my.b) {
                jSONArray5.put(new JSONObject().put("me", ly.b).put("text", ly.c).put("ts", ly.d).put("seq", ly.e));
            }
            jSONObject2.put("messages", jSONArray5);
            jSONArray4.put(jSONObject2);
        }
        jSONObject.put("threads", jSONArray4);
        return jSONObject.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.Map] */
    public static C0308Cy1 c(C0308Cy1 c0308Cy1, String str) {
        Long l;
        LinkedHashMap linkedHashMap;
        Map map = c0308Cy1.e;
        MY my = (MY) map.get(str);
        if (my == null) {
            return c0308Cy1;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : my.b) {
            if (!((LY) obj).b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Long valueOf = Long.valueOf(((LY) it.next()).e);
            while (it.hasNext()) {
                Long valueOf2 = Long.valueOf(((LY) it.next()).e);
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
            l = valueOf;
        } else {
            l = null;
        }
        long j = my.d;
        MY a2 = MY.a(my, null, 0, Math.max(j, l != null ? l.longValue() : j), 3);
        if (map.isEmpty()) {
            linkedHashMap = Collections.singletonMap(str, a2);
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
            linkedHashMap2.put(str, a2);
            linkedHashMap = linkedHashMap2;
        }
        return C0308Cy1.a(c0308Cy1, null, null, null, null, linkedHashMap, 15);
    }

    public static List d(JSONArray jSONArray) {
        if (jSONArray == null) {
            return H30.N;
        }
        C9204zy0 v = BU2.v(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        C8954yy0 it = v.iterator();
        while (it.P) {
            JSONObject optJSONObject = jSONArray.optJSONObject(it.a());
            if (optJSONObject != null) {
                arrayList.add(optJSONObject);
            }
        }
        return arrayList;
    }

    public static final void e(Matrix matrix, float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[12];
        float f11 = fArr[13];
        float f12 = fArr[15];
        fArr[0] = f;
        fArr[1] = f5;
        fArr[2] = f10;
        fArr[3] = f2;
        fArr[4] = f6;
        fArr[5] = f11;
        fArr[6] = f4;
        fArr[7] = f8;
        fArr[8] = f12;
        matrix.setValues(fArr);
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        fArr[4] = f5;
        fArr[5] = f6;
        fArr[6] = f7;
        fArr[7] = f8;
        fArr[8] = f9;
    }

    public static final void f(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        fArr[0] = f;
        fArr[1] = f4;
        fArr[2] = 0.0f;
        fArr[3] = f7;
        fArr[4] = f2;
        fArr[5] = f5;
        fArr[6] = 0.0f;
        fArr[7] = f8;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f3;
        fArr[13] = f6;
        fArr[14] = 0.0f;
        fArr[15] = f9;
    }

    public static C0308Cy1 g(C0308Cy1 c0308Cy1, LY ly) {
        Map map;
        Object obj;
        Map map2 = c0308Cy1.e;
        String str = ly.a;
        MY my = (MY) map2.get(str);
        if (my == null) {
            my = new MY(ly.a);
        }
        MY my2 = my;
        long j = ly.e;
        boolean z = ly.b;
        List<LY> list = my2.b;
        if (j > 0 && (!(list instanceof Collection) || !list.isEmpty())) {
            for (LY ly2 : list) {
                if (ly2.e == j && ly2.b == z) {
                    return c0308Cy1;
                }
            }
        }
        if (!z && j > 0 && j <= my2.d) {
            return c0308Cy1;
        }
        List m0 = SK.m0(100, SK.e0(ly, list));
        int i = my2.c;
        if (!z) {
            i++;
        }
        MY a2 = MY.a(my2, m0, i, 0L, 9);
        if (map2.isEmpty()) {
            map = Collections.singletonMap(str, a2);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
            linkedHashMap.put(str, a2);
            map = linkedHashMap;
        }
        if (map.size() > 250) {
            Collection values = map.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : values) {
                if (!TX2.b(((MY) obj2).a, str)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    LY ly3 = (LY) SK.T(((MY) next).b);
                    long j2 = ly3 != null ? ly3.d : 0L;
                    do {
                        Object next2 = it.next();
                        LY ly4 = (LY) SK.T(((MY) next2).b);
                        long j3 = ly4 != null ? ly4.d : 0L;
                        if (j2 > j3) {
                            next = next2;
                            j2 = j3;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            MY my3 = (MY) obj;
            if (my3 != null) {
                map = CP0.i(my3.a, map);
            }
        }
        return C0308Cy1.a(c0308Cy1, null, null, null, null, map, 15);
    }
}
