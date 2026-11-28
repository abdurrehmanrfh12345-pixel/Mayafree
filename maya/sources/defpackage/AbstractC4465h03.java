package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: h03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4465h03 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [H30] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean a(ArrayList arrayList) {
        ?? r0;
        long j;
        if (arrayList.size() < 2) {
            return true;
        }
        if (arrayList.size() == 0 || arrayList.size() == 1) {
            r0 = H30.N;
        } else {
            r0 = new ArrayList();
            Object obj = arrayList.get(0);
            int l = TK.l(arrayList);
            int i = 0;
            while (i < l) {
                i++;
                Object obj2 = arrayList.get(i);
                C7581tT1 c7581tT1 = (C7581tT1) obj2;
                C7581tT1 c7581tT12 = (C7581tT1) obj;
                r0.add(new C7891ui1(HO2.a(Math.abs(C7891ui1.e(c7581tT12.e().c()) - C7891ui1.e(c7581tT1.e().c())), Math.abs(C7891ui1.f(c7581tT12.e().c()) - C7891ui1.f(c7581tT1.e().c())))));
                obj = obj2;
            }
        }
        if (r0.size() == 1) {
            j = ((C7891ui1) SK.K(r0)).a;
        } else {
            if (r0.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object K = SK.K(r0);
            int l2 = TK.l(r0);
            if (1 <= l2) {
                int i2 = 1;
                while (true) {
                    K = new C7891ui1(C7891ui1.i(((C7891ui1) K).a, ((C7891ui1) r0.get(i2)).a));
                    if (i2 == l2) {
                        break;
                    }
                    i2++;
                }
            }
            j = ((C7891ui1) K).a;
        }
        return C7891ui1.f(j) < C7891ui1.e(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static QM0 b(String str) {
        Object rk1;
        C8060vO0 c8060vO0;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        C3557dO0 c3557dO0 = null;
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || !jSONObject.has("stats")) {
            return null;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("stats");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        int optInt = optJSONObject.optInt("played", 0);
        if (optInt < 0) {
            optInt = 0;
        }
        int optInt2 = optJSONObject.optInt("won", 0);
        if (optInt2 < 0) {
            optInt2 = 0;
        }
        C8310wO0 c8310wO0 = new C8310wO0(optInt, optInt2);
        JSONObject optJSONObject2 = jSONObject.optJSONObject("current");
        if (optJSONObject2 != null) {
            int optInt3 = optJSONObject2.optInt("players", 0);
            JSONArray optJSONArray = optJSONObject2.optJSONArray("tokens");
            if (optJSONArray != null) {
                C9204zy0 v = BU2.v(0, optJSONArray.length());
                ArrayList arrayList = new ArrayList(UK.t(v, 10));
                C8954yy0 it = v.iterator();
                while (true) {
                    if (it.P) {
                        JSONArray optJSONArray2 = optJSONArray.optJSONArray(it.a());
                        if (optJSONArray2 == null) {
                            break;
                        }
                        int length = optJSONArray2.length();
                        int[] iArr = new int[length];
                        for (int i = 0; i < length; i++) {
                            iArr[i] = optJSONArray2.optInt(i, -99);
                        }
                        arrayList.add(iArr);
                    } else {
                        Set set = C8060vO0.g;
                        int optInt4 = optJSONObject2.optInt("turn", 0);
                        int optInt5 = optJSONObject2.optInt("sixes", 0);
                        int optInt6 = optJSONObject2.optInt("winner", -1);
                        M30 m30 = M30.N;
                        if (2 <= optInt3 && optInt3 < 5 && arrayList.size() == optInt3 && optInt4 >= 0 && optInt4 < optInt3 && optInt5 >= 0 && optInt5 < 3) {
                            if (!arrayList.isEmpty()) {
                                Iterator it2 = arrayList.iterator();
                                loop2: while (it2.hasNext()) {
                                    int[] iArr2 = (int[]) it2.next();
                                    if (iArr2.length != 4) {
                                        break;
                                    }
                                    for (int i2 : iArr2) {
                                        if (i2 < -1 || i2 > 56) {
                                            break loop2;
                                        }
                                    }
                                }
                            }
                            if (-1 <= optInt6 && optInt6 < optInt3) {
                                int[][] iArr3 = new int[optInt3];
                                for (int i3 = 0; i3 < optInt3; i3++) {
                                    int[] iArr4 = (int[]) arrayList.get(i3);
                                    iArr3[i3] = Arrays.copyOf(iArr4, iArr4.length);
                                }
                                c8060vO0 = new C8060vO0(optInt3, iArr3, optInt4, optInt5, optInt6, m30);
                                if (c8060vO0 != null) {
                                    int optInt7 = optJSONObject2.optInt("human", 0);
                                    Integer valueOf = Integer.valueOf(optInt7);
                                    if (optInt7 < 0 || optInt7 >= optInt3) {
                                        valueOf = null;
                                    }
                                    if (valueOf != null) {
                                        int intValue = valueOf.intValue();
                                        int optInt8 = optJSONObject2.optInt("roll", 0);
                                        Integer valueOf2 = Integer.valueOf(optInt8);
                                        if (optInt8 < 0 || optInt8 >= 7) {
                                            valueOf2 = null;
                                        }
                                        int intValue2 = (c8060vO0.c != intValue || c8060vO0.e()) ? 0 : valueOf2 != null ? valueOf2.intValue() : 0;
                                        long optLong = optJSONObject2.optLong("seed", 0L);
                                        int optInt9 = optJSONObject2.optInt("passes", 0);
                                        c3557dO0 = new C3557dO0(c8060vO0, intValue, intValue2, optLong, optInt9 < 0 ? 0 : optInt9, optJSONObject2.optLong("startedAt", 0L));
                                    }
                                }
                            }
                        }
                        c8060vO0 = null;
                        if (c8060vO0 != null) {
                        }
                    }
                }
            }
            return new QM0(c8310wO0, c3557dO0);
        }
        c3557dO0 = null;
        return new QM0(c8310wO0, c3557dO0);
    }

    public static String c(QM0 qm0) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        JSONObject jSONObject2 = new JSONObject();
        C8310wO0 c8310wO0 = qm0.a;
        jSONObject.put("stats", jSONObject2.put("played", c8310wO0.a).put("won", c8310wO0.b));
        C3557dO0 c3557dO0 = qm0.b;
        if (c3557dO0 != null) {
            JSONObject jSONObject3 = new JSONObject();
            C8060vO0 c8060vO0 = c3557dO0.a;
            jSONObject3.put("players", c8060vO0.a);
            jSONObject3.put("human", c3557dO0.b);
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < c8060vO0.a; i++) {
                int[] iArr = c8060vO0.b[i];
                jSONArray.put(new JSONArray((Collection) AbstractC6140ni.J(Arrays.copyOf(iArr, iArr.length))));
            }
            jSONObject3.put("tokens", jSONArray);
            jSONObject3.put("turn", c8060vO0.c);
            jSONObject3.put("sixes", c8060vO0.d);
            jSONObject3.put("winner", c8060vO0.e);
            jSONObject3.put("roll", c3557dO0.c);
            jSONObject3.put("seed", c3557dO0.d);
            jSONObject3.put("passes", c3557dO0.e);
            jSONObject3.put("startedAt", c3557dO0.f);
            jSONObject.put("current", jSONObject3);
        }
        return jSONObject.toString();
    }
}
