package defpackage;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: e13, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3717e13 {
    public static final void a(C8827yS1 c8827yS1, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(605522716);
        if ((i & 6) == 0) {
            i2 = (to.i(c8827yS1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(c5802mM) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && to.F()) {
            to.V();
        } else {
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = new C8575xS();
                to.l0(Q);
            }
            C8575xS c8575xS = (C8575xS) Q;
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new C9075zS(c8575xS, 1);
                to.l0(Q2);
            }
            U03.b(c8575xS, (InterfaceC0439Ef0) Q2, new C6916qo1(14, c8575xS, c8827yS1), null, false, c5802mM, to, ((i2 << 12) & 458752) | 54, 24);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(c8827yS1, c5802mM, i, 17);
        }
    }

    public static final void b(C8900yk2 c8900yk2, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(-1985516685);
        if ((i & 6) == 0) {
            i2 = (to.i(c8900yk2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(c5802mM) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && to.F()) {
            to.V();
        } else {
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = new C8575xS();
                to.l0(Q);
            }
            C8575xS c8575xS = (C8575xS) Q;
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new C9075zS(c8575xS, 0);
                to.l0(Q2);
            }
            U03.b(c8575xS, (InterfaceC0439Ef0) Q2, new C6401ok2(1, c8900yk2, c8575xS), null, c8900yk2.j(), c5802mM, to, ((i2 << 12) & 458752) | 54, 8);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(c8900yk2, c5802mM, i, 16);
        }
    }

    public static U51 c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("plans");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    int optInt = optJSONObject.optInt("months", 0);
                    int optInt2 = optJSONObject.optInt("price", 0);
                    if (optInt > 0 && optInt2 > 0) {
                        arrayList.add(new E51(optInt, optInt2));
                    }
                }
            }
        }
        if (arrayList.isEmpty() && jSONObject.optInt("price", 0) > 0) {
            int optInt3 = jSONObject.optInt("term_months", 1);
            arrayList.add(new E51(optInt3 >= 1 ? optInt3 : 1, jSONObject.optInt("price")));
        }
        return new U51(jSONObject.optInt("max_sites", 3), jSONObject.optInt("db_mb", 10), jSONObject.optString("state", "none"), jSONObject.optString("buy_url", "https://getmaya.online/sites"), SK.k0(arrayList, new C4528hG0(13)));
    }

    public static String d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }
}
