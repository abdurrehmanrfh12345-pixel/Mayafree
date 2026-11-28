package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class KZ2 {
    public static final long a(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static ArrayList b(String str) {
        Object rk1;
        JSONArray optJSONArray;
        Object rk12;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("runs")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(optJSONArray.length());
        HashSet hashSet = new HashSet();
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                try {
                    rk12 = c(optJSONObject);
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                if (rk12 instanceof RK1) {
                    rk12 = null;
                }
                UJ0 uj0 = (UJ0) rk12;
                if (uj0 != null) {
                    long j = uj0.a;
                    long j2 = j;
                    while (!hashSet.add(Long.valueOf(j2))) {
                        j2++;
                    }
                    if (j2 != j) {
                        uj0 = UJ0.a(uj0, j2, null, 0, 4094);
                    }
                    arrayList.add(uj0);
                }
            }
        }
        return arrayList;
    }

    public static UJ0 c(JSONObject jSONObject) {
        C8954yy0 c8954yy0;
        Long l;
        Integer num;
        String str;
        String str2;
        List list;
        JSONArray jSONArray;
        C8954yy0 c8954yy02;
        String str3;
        C0653Gg2 c0653Gg2;
        String str4;
        JSONArray jSONArray2 = jSONObject.getJSONArray("lines");
        JSONArray optJSONArray = jSONObject.optJSONArray("files");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        JSONArray jSONArray3 = jSONObject.getJSONArray("command");
        long j = jSONObject.getLong("id");
        String optString = jSONObject.optString("place");
        String optString2 = jSONObject.optString("prompt");
        C9204zy0 v = BU2.v(0, jSONArray3.length());
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        C8954yy0 it = v.iterator();
        while (it.P) {
            arrayList.add(jSONArray3.optString(it.a()));
        }
        String optString3 = jSONObject.optString("kind");
        String optString4 = jSONObject.optString("status");
        Integer valueOf = jSONObject.isNull("exit") ? null : Integer.valueOf(jSONObject.optInt("exit"));
        Long valueOf2 = jSONObject.isNull("took") ? null : Long.valueOf(jSONObject.optLong("took"));
        long optLong = jSONObject.optLong("start");
        C9204zy0 v2 = BU2.v(0, jSONArray2.length());
        ArrayList arrayList2 = new ArrayList(UK.t(v2, 10));
        C8954yy0 it2 = v2.iterator();
        while (it2.P) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(it2.a());
            String optString5 = jSONObject2.optString("t");
            JSONArray jSONArray4 = jSONArray2;
            JSONArray optJSONArray2 = jSONObject2.optJSONArray("s");
            if (optJSONArray2 == null) {
                list = H30.N;
                str = optString3;
                l = valueOf2;
                str2 = optString4;
                num = valueOf;
                c8954yy0 = it2;
            } else {
                c8954yy0 = it2;
                l = valueOf2;
                C9204zy0 v3 = BU2.v(0, optJSONArray2.length());
                ArrayList arrayList3 = new ArrayList();
                C8954yy0 it3 = v3.iterator();
                num = valueOf;
                while (it3.P) {
                    JSONArray optJSONArray3 = optJSONArray2.optJSONArray(it3.a());
                    if (optJSONArray3 == null) {
                        jSONArray = optJSONArray2;
                        str4 = optString3;
                        str3 = optString4;
                        c8954yy02 = it3;
                        c0653Gg2 = null;
                    } else {
                        jSONArray = optJSONArray2;
                        c8954yy02 = it3;
                        str3 = optString4;
                        int l2 = BU2.l(optJSONArray3.optInt(0), 0, optString5.length());
                        int l3 = BU2.l(optJSONArray3.optInt(1), l2, optString5.length());
                        str4 = optString3;
                        int optInt = optJSONArray3.optInt(2);
                        int optInt2 = optJSONArray3.optInt(3);
                        int optInt3 = optJSONArray3.optInt(4);
                        c0653Gg2 = new C0653Gg2(l2, l3, new C0757Hg2(optInt, optInt2, (optInt3 & 1) != 0, (optInt3 & 2) != 0, (optInt3 & 4) != 0, (optInt3 & 8) != 0, (optInt3 & 16) != 0));
                    }
                    if (c0653Gg2 != null) {
                        arrayList3.add(c0653Gg2);
                    }
                    optJSONArray2 = jSONArray;
                    it3 = c8954yy02;
                    optString4 = str3;
                    optString3 = str4;
                }
                str = optString3;
                str2 = optString4;
                list = arrayList3;
            }
            arrayList2.add(new C0341Dg2(jSONObject2.optLong("a"), optString5, list));
            jSONArray2 = jSONArray4;
            it2 = c8954yy0;
            valueOf2 = l;
            valueOf = num;
            optString4 = str2;
            optString3 = str;
        }
        String str5 = optString3;
        Long l4 = valueOf2;
        String str6 = optString4;
        Integer num2 = valueOf;
        C9204zy0 v4 = BU2.v(0, optJSONArray.length());
        ArrayList arrayList4 = new ArrayList();
        C8954yy0 it4 = v4.iterator();
        while (it4.P) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(it4.a());
            if (optJSONObject != null) {
                arrayList4.add(optJSONObject);
            }
        }
        ArrayList arrayList5 = new ArrayList(UK.t(arrayList4, 10));
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            JSONObject jSONObject3 = (JSONObject) it5.next();
            arrayList5.add(new TJ0(jSONObject3.optString("path"), jSONObject3.optString("content")));
        }
        return new UJ0(j, optString, optString2, arrayList, str5, str6, num2, l4, optLong, arrayList2, arrayList5, jSONObject.optInt("cut"));
    }

    public static String d(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(e((UJ0) it.next()));
        }
        return new JSONObject().put("v", 1).put("runs", jSONArray).toString();
    }

    public static JSONObject e(UJ0 uj0) {
        JSONObject put = new JSONObject().put("id", uj0.a).put("place", uj0.b).put("prompt", uj0.c).put("command", new JSONArray((Collection) uj0.d)).put("kind", uj0.e).put("status", uj0.f);
        Object obj = uj0.g;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        JSONObject put2 = put.put("exit", obj);
        Object obj2 = uj0.h;
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        JSONObject put3 = put2.put("took", obj2).put("start", uj0.i).put("cut", uj0.l);
        JSONArray jSONArray = new JSONArray();
        for (C0341Dg2 c0341Dg2 : uj0.j) {
            JSONObject put4 = new JSONObject().put("t", c0341Dg2.a).put("a", c0341Dg2.c);
            List<C0653Gg2> list = c0341Dg2.b;
            if (!list.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                for (C0653Gg2 c0653Gg2 : list) {
                    JSONArray put5 = new JSONArray().put(c0653Gg2.a).put(c0653Gg2.b);
                    C0757Hg2 c0757Hg2 = c0653Gg2.c;
                    JSONArray put6 = put5.put(c0757Hg2.a).put(c0757Hg2.b);
                    int i = 0;
                    int i2 = (c0757Hg2.d ? 2 : 0) | (c0757Hg2.c ? 1 : 0) | (c0757Hg2.e ? 4 : 0) | (c0757Hg2.f ? 8 : 0);
                    if (c0757Hg2.g) {
                        i = 16;
                    }
                    jSONArray2.put(put6.put(i2 | i));
                }
                put4.put("s", jSONArray2);
            }
            jSONArray.put(put4);
        }
        JSONObject put7 = put3.put("lines", jSONArray);
        JSONArray jSONArray3 = new JSONArray();
        for (TJ0 tj0 : uj0.k) {
            jSONArray3.put(new JSONObject().put("path", tj0.a).put("content", tj0.b));
        }
        return put7.put("files", jSONArray3);
    }

    public static final long f(long j) {
        if (j != 9205357640488583168L) {
            return HO2.a(Float.intBitsToFloat((int) (j >> 32)) / 2.0f, Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f);
        }
        throw new IllegalStateException("Size is unspecified");
    }

    public static List g(int i, int i2, int i3, int i4, float f) {
        if (i2 >= i) {
            int i5 = -i4;
            return Collections.singletonList(new C7777uG(h(f, i4, i5), h(f, i4, i2 + i4), i5, i + i4));
        }
        int i6 = -i4;
        int i7 = i3 + 4;
        int i8 = i - i3;
        return TK.m(new C7777uG(h(f, i4, i6), h(f, i4, i3), i6, i3), new C7777uG(h(f, i4, i3), h(f, i4, i7), i3, i8), new C7777uG(h(f, i4, i7), h(f, i4, i2 + i4), i8, i + i4));
    }

    public static final int h(float f, int i, int i2) {
        return AbstractC4078fT0.e((i2 + i) * f);
    }
}
