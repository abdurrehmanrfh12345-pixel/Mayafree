package defpackage;

import java.util.ArrayList;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ch0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0239Ch0 {
    public static final Set a = AbstractC7835uU1.h("Pulcherrima", "Gacrux");

    public static ArrayList a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("candidates");
        if (optJSONArray == null) {
            return arrayList;
        }
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
            JSONArray optJSONArray2 = (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("content")) == null) ? null : optJSONObject.optJSONArray("parts");
            if (optJSONArray2 != null) {
                int length2 = optJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject optJSONObject3 = optJSONArray2.optJSONObject(i2);
                    if (optJSONObject3 != null) {
                        JSONObject optJSONObject4 = optJSONObject3.optJSONObject("inlineData");
                        if (optJSONObject4 == null) {
                            optJSONObject4 = optJSONObject3.optJSONObject("inline_data");
                        }
                        if (optJSONObject4 != null) {
                            String optString = optJSONObject4.optString("data");
                            if (optString.length() <= 0) {
                                optString = null;
                            }
                            if (optString != null) {
                                arrayList.add(optString);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static String b(String str) {
        Object rk1;
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("error");
            String optString = optJSONObject != null ? optJSONObject.optString("message") : null;
            if (optString == null) {
                optString = "";
            }
            rk1 = AbstractC1564Pa2.p0(120, optString);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (String) (rk1 instanceof RK1 ? "" : rk1);
    }

    public static C1548Ow2 c(int i, String str) {
        C1548Ow2 c1548Ow2;
        if (i == 429) {
            C6772qE1 c = AbstractC5587lU2.c(str);
            return new C1548Ow2(BU2.f(c.a, 20000L), 2, c.b ? "the free daily limit of this speech model is used up" : "the per-minute limit, clears shortly");
        }
        if (i == 401 || i == 403) {
            return new C1548Ow2(600000L, 1, AbstractC4244g8.j("http ", i));
        }
        if (i == 400 || i == 404) {
            c1548Ow2 = new C1548Ow2(600000L, 5, AT0.d(i, "http ", " ", b(str)));
        } else {
            if (i >= 500) {
                return new C1548Ow2(20000L, 6, AbstractC4244g8.j("http ", i));
            }
            c1548Ow2 = new C1548Ow2(5, AT0.d(i, "http ", " ", b(str)));
        }
        return c1548Ow2;
    }
}
