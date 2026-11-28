package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class HE1 {
    public static final Object[] a = new Object[0];

    public static C5186jt2 a(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        LinkedHashMap linkedHashMap;
        JSONObject jSONObject3 = new JSONObject(str);
        int i = 0;
        if (jSONObject3.optInt("schema", 0) < 3) {
            throw new IllegalArgumentException("not a v3 memory file".toString());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        JSONObject optJSONObject = jSONObject3.optJSONObject("card");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject2 = optJSONObject.optJSONObject(next);
                if (optJSONObject2 != null) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray optJSONArray = optJSONObject2.optJSONArray("history");
                    if (optJSONArray != null) {
                        int length = optJSONArray.length();
                        int i2 = i;
                        while (i2 < length) {
                            JSONObject optJSONObject3 = optJSONArray.optJSONObject(i2);
                            if (optJSONObject3 == null) {
                                jSONObject2 = jSONObject3;
                                linkedHashMap = linkedHashMap2;
                                jSONObject = optJSONObject;
                            } else {
                                jSONObject = optJSONObject;
                                jSONObject2 = jSONObject3;
                                linkedHashMap = linkedHashMap2;
                                arrayList.add(new WC1(optJSONObject3.optString("value"), optJSONObject3.optString("source"), optJSONObject3.optLong("at")));
                            }
                            i2++;
                            optJSONObject = jSONObject;
                            jSONObject3 = jSONObject2;
                            linkedHashMap2 = linkedHashMap;
                        }
                    }
                    JSONObject jSONObject4 = jSONObject3;
                    LinkedHashMap linkedHashMap3 = linkedHashMap2;
                    JSONObject jSONObject5 = optJSONObject;
                    String optString = optJSONObject2.optString("value");
                    if (optString.length() > 0) {
                        linkedHashMap3.put(next, new VC1(next, optString, optJSONObject2.optString("source"), optJSONObject2.optString("ref"), optJSONObject2.optLong("at"), arrayList));
                        linkedHashMap2 = linkedHashMap3;
                        optJSONObject = jSONObject5;
                        jSONObject3 = jSONObject4;
                    } else {
                        optJSONObject = jSONObject5;
                        jSONObject3 = jSONObject4;
                        linkedHashMap2 = linkedHashMap3;
                    }
                    i = 0;
                }
            }
        }
        JSONObject jSONObject6 = jSONObject3;
        LinkedHashMap linkedHashMap4 = linkedHashMap2;
        ArrayList arrayList2 = new ArrayList();
        JSONArray optJSONArray2 = jSONObject6.optJSONArray("docs");
        if (optJSONArray2 != null) {
            int length2 = optJSONArray2.length();
            for (int i3 = 0; i3 < length2; i3++) {
                JSONObject optJSONObject4 = optJSONArray2.optJSONObject(i3);
                if (optJSONObject4 != null) {
                    arrayList2.add(new C4686ht2(optJSONObject4.optLong("id"), optJSONObject4.optString("name"), optJSONObject4.optString("mime"), optJSONObject4.optString("file"), optJSONObject4.optLong("addedAt"), optJSONObject4.optInt("chars"), optJSONObject4.optString("about"), optJSONObject4.optInt("fields")));
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        JSONArray optJSONArray3 = jSONObject6.optJSONArray("chunks");
        if (optJSONArray3 != null) {
            int length3 = optJSONArray3.length();
            for (int i4 = 0; i4 < length3; i4++) {
                JSONObject optJSONObject5 = optJSONArray3.optJSONObject(i4);
                if (optJSONObject5 != null) {
                    arrayList3.add(new C4435gt2(optJSONObject5.optInt("ord"), optJSONObject5.optLong("id"), optJSONObject5.optLong("docId"), optJSONObject5.optString("text")));
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        JSONArray optJSONArray4 = jSONObject6.optJSONArray("episodes");
        if (optJSONArray4 != null) {
            int length4 = optJSONArray4.length();
            for (int i5 = 0; i5 < length4; i5++) {
                JSONObject optJSONObject6 = optJSONArray4.optJSONObject(i5);
                if (optJSONObject6 != null) {
                    arrayList4.add(new C4935it2(optJSONObject6.optLong("id"), optJSONObject6.optLong("at"), optJSONObject6.optString("summary")));
                }
            }
        }
        JSONObject optJSONObject7 = jSONObject6.optJSONObject("epoch");
        return new C5186jt2(new UC1(linkedHashMap4), arrayList2, arrayList3, arrayList4, optJSONObject7 != null ? new ED1(optJSONObject7.optLong("builtAt"), optJSONObject7.optString("cardHead"), optJSONObject7.optString("docsHead"), b("docIds", optJSONObject7), b("baseIds", optJSONObject7)) : null, jSONObject6.optLong("reconciledAt"));
    }

    public static final List b(String str, JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return H30.N;
        }
        C9204zy0 v = BU2.v(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        Iterator it = v.iterator();
        while (((C8954yy0) it).P) {
            arrayList.add(Long.valueOf(optJSONArray.optLong(((AbstractC7704ty0) it).a())));
        }
        return arrayList;
    }

    public static String c(C5186jt2 c5186jt2, long j) {
        JSONObject put = new JSONObject().put("schema", 3).put("savedAt", j).put("reconciledAt", c5186jt2.f);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : c5186jt2.a.a.entrySet()) {
            String str = (String) entry.getKey();
            VC1 vc1 = (VC1) entry.getValue();
            JSONArray jSONArray = new JSONArray();
            for (WC1 wc1 : vc1.f) {
                jSONArray.put(new JSONObject().put("value", wc1.a).put("source", wc1.b).put("at", wc1.c));
            }
            jSONObject.put(str, new JSONObject().put("value", vc1.b).put("source", vc1.c).put("ref", vc1.d).put("at", vc1.e).put("history", jSONArray));
        }
        put.put("card", jSONObject);
        JSONArray jSONArray2 = new JSONArray();
        for (C4686ht2 c4686ht2 : c5186jt2.b) {
            jSONArray2.put(new JSONObject().put("id", c4686ht2.a).put("name", c4686ht2.b).put("mime", c4686ht2.c).put("file", c4686ht2.d).put("addedAt", c4686ht2.e).put("chars", c4686ht2.f).put("about", c4686ht2.g).put("fields", c4686ht2.h));
        }
        put.put("docs", jSONArray2);
        JSONArray jSONArray3 = new JSONArray();
        for (C4435gt2 c4435gt2 : c5186jt2.c) {
            jSONArray3.put(new JSONObject().put("id", c4435gt2.a).put("docId", c4435gt2.b).put("ord", c4435gt2.c).put("text", c4435gt2.d));
        }
        put.put("chunks", jSONArray3);
        JSONArray jSONArray4 = new JSONArray();
        for (C4935it2 c4935it2 : c5186jt2.d) {
            jSONArray4.put(new JSONObject().put("id", c4935it2.a).put("at", c4935it2.b).put("summary", c4935it2.c));
        }
        put.put("episodes", jSONArray4);
        ED1 ed1 = c5186jt2.e;
        if (ed1 != null) {
            JSONObject put2 = new JSONObject().put("builtAt", ed1.a).put("cardHead", ed1.b).put("docsHead", ed1.c);
            JSONArray jSONArray5 = new JSONArray();
            Iterator it = ed1.d.iterator();
            while (it.hasNext()) {
                jSONArray5.put(((Number) it.next()).longValue());
            }
            JSONObject put3 = put2.put("docIds", jSONArray5);
            JSONArray jSONArray6 = new JSONArray();
            Iterator it2 = ed1.e.iterator();
            while (it2.hasNext()) {
                jSONArray6.put(((Number) it2.next()).longValue());
            }
            put.put("epoch", put3.put("baseIds", jSONArray6));
        }
        return put.toString();
    }

    public static final Object[] d(Collection collection) {
        int size = collection.size();
        Object[] objArr = a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArr2 = new Object[size];
        int i = 0;
        while (true) {
            int i2 = i + 1;
            objArr2[i] = it.next();
            if (i2 >= objArr2.length) {
                if (!it.hasNext()) {
                    return objArr2;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArr2 = Arrays.copyOf(objArr2, i3);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArr2, i2);
            }
            i = i2;
        }
    }

    public static final Object[] e(Collection collection, Object[] objArr) {
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Object[] objArr2 = size <= objArr.length ? objArr : (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
        while (true) {
            int i2 = i + 1;
            objArr2[i] = it.next();
            if (i2 >= objArr2.length) {
                if (!it.hasNext()) {
                    return objArr2;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArr2 = Arrays.copyOf(objArr2, i3);
            } else if (!it.hasNext()) {
                if (objArr2 != objArr) {
                    return Arrays.copyOf(objArr2, i2);
                }
                objArr[i2] = null;
                return objArr;
            }
            i = i2;
        }
    }
}
