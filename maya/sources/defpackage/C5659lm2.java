package defpackage;

import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: lm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5659lm2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C5909mm2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5659lm2(String str, C5909mm2 c5909mm2, String str2, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c5909mm2;
        this.T = str2;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5659lm2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5659lm2(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        Object rk1;
        Object rk12;
        LX2.c(obj);
        String str2 = this.R;
        int hashCode = str2.hashCode();
        String str3 = this.T;
        C5909mm2 c5909mm2 = this.S;
        JSONObject jSONObject = this.U;
        if (hashCode == -1271024048) {
            str = "message";
            if (str2.equals("todoist_complete_task")) {
                String string = jSONObject.getString("task_id");
                C5744m71 c5744m71 = C5909mm2.d;
                c5909mm2.getClass();
                OJ1 d = C5909mm2.d("https://api.todoist.com/rest/v2/tasks/" + AbstractC2396Xa2.s(URLEncoder.encode(string, "UTF-8"), "+", "%20", false) + "/close", str3);
                Charset charset = GC.a;
                C5744m71 c5744m712 = C5909mm2.d;
                if (c5744m712 != null) {
                    Charset a = c5744m712.a(null);
                    if (a == null) {
                        Pattern pattern = C5744m71.d;
                        c5744m712 = AbstractC8195vw.c(c5744m712, "; charset=utf-8");
                    } else {
                        charset = a;
                    }
                }
                byte[] bytes = "".getBytes(charset);
                int length = bytes.length;
                AbstractC1013Js2.c(bytes.length, 0, length);
                d.d("POST", new RJ1(c5744m712, length, bytes, 0));
                C6510pB1 b = AbstractC4586hU2.b(c5909mm2.b, d.a());
                return b.n() ? AbstractC8195vw.s("success", str, "Task complete mark kar diya ✅", true) : C5909mm2.e(b, string, true);
            }
        } else if (hashCode == -817596088) {
            str = "message";
            if (str2.equals("todoist_list_tasks")) {
                String optString = jSONObject.optString("filter");
                if (AbstractC2396Xa2.p(optString)) {
                    optString = "today | overdue";
                }
                String str4 = optString;
                C5744m71 c5744m713 = C5909mm2.d;
                c5909mm2.getClass();
                C6510pB1 b2 = AbstractC4586hU2.b(c5909mm2.b, C5909mm2.d("https://api.todoist.com/rest/v2/tasks?filter=".concat(AbstractC2396Xa2.s(URLEncoder.encode(str4, "UTF-8"), "+", "%20", false)), str3).a());
                if (!b2.n()) {
                    return C5909mm2.e(b2, "", false);
                }
                try {
                    String str5 = (String) b2.P;
                    if (str5 == null) {
                        str5 = "";
                    }
                    rk1 = new JSONArray(str5);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                JSONArray jSONArray = (JSONArray) rk1;
                if (jSONArray == null) {
                    JSONObject s = AbstractC8195vw.s("success", str, "Todoist ka jawab samajh nahi aaya.", false);
                    if (AbstractC2396Xa2.p("error")) {
                        return s;
                    }
                    s.put("_reason", "error");
                    return s;
                }
                if (jSONArray.length() == 0) {
                    return AbstractC8195vw.s("success", str, AbstractC1815Rl1.g("'", str4, "' me kuch bhi pending nahi hai 🎉"), true);
                }
                C5040jJ0 c5040jJ0 = new C5040jJ0();
                int length2 = jSONArray.length();
                for (int i = 0; i < length2; i++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        JSONObject optJSONObject2 = optJSONObject.optJSONObject("due");
                        String optString2 = optJSONObject2 != null ? optJSONObject2.optString("string") : null;
                        if (optString2 == null) {
                            optString2 = "";
                        }
                        c5040jJ0.add(AbstractC3830eU.l(optJSONObject.optString("content"), AbstractC2396Xa2.p(optString2) ^ true ? " — ".concat(optString2) : "", " (id: ", optJSONObject.optString("id"), ")"));
                    }
                }
                return AbstractC8195vw.s("success", str, AbstractC3830eU.k("Todoist (", str4, "):\n", SK.R(AbstractC4716i03.e(c5040jJ0), "\n", null, null, null, 62)), true);
            }
        } else {
            if (hashCode == 1229616574 && str2.equals("todoist_add_task")) {
                String string2 = jSONObject.getString("content");
                String optString3 = jSONObject.optString("due");
                String optString4 = jSONObject.optString("priority");
                C5744m71 c5744m714 = C5909mm2.d;
                c5909mm2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("content", string2);
                if (!AbstractC2396Xa2.p(optString3)) {
                    jSONObject2.put("due_string", optString3);
                }
                Integer k = AbstractC2292Wa2.k(10, optString4);
                if (k != null) {
                    int intValue = k.intValue();
                    if (1 > intValue || intValue >= 5) {
                        k = null;
                    }
                    if (k != null) {
                        jSONObject2.put("priority", k.intValue());
                    }
                }
                OJ1 d2 = C5909mm2.d("https://api.todoist.com/rest/v2/tasks", str3);
                String jSONObject3 = jSONObject2.toString();
                Charset charset2 = GC.a;
                C5744m71 c5744m715 = C5909mm2.d;
                if (c5744m715 != null) {
                    Charset a2 = c5744m715.a(null);
                    if (a2 == null) {
                        Pattern pattern2 = C5744m71.d;
                        c5744m715 = AbstractC8195vw.c(c5744m715, "; charset=utf-8");
                    } else {
                        charset2 = a2;
                    }
                }
                byte[] bytes2 = jSONObject3.getBytes(charset2);
                int length3 = bytes2.length;
                AbstractC1013Js2.c(bytes2.length, 0, length3);
                d2.d("POST", new RJ1(c5744m715, length3, bytes2, 0));
                C6510pB1 b3 = AbstractC4586hU2.b(c5909mm2.b, d2.a());
                if (!b3.n()) {
                    return C5909mm2.e(b3, string2, false);
                }
                try {
                    String str6 = (String) b3.P;
                    if (str6 == null) {
                        str6 = "";
                    }
                    rk12 = new JSONObject(str6);
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                Object obj2 = rk12;
                if (obj2 instanceof RK1) {
                    obj2 = null;
                }
                JSONObject jSONObject4 = (JSONObject) obj2;
                if (jSONObject4 == null) {
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Todoist me add kar diya: '", string2, "'"), true);
                }
                JSONObject optJSONObject3 = jSONObject4.optJSONObject("due");
                String optString5 = optJSONObject3 != null ? optJSONObject3.optString("string") : null;
                if (optString5 == null) {
                    optString5 = "";
                }
                return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("Todoist me add kar diya: '", string2, "'", AbstractC2396Xa2.p(optString5) ^ true ? AbstractC1815Rl1.g(" (", optString5, ")") : ""), true);
            }
            str = "message";
        }
        return AbstractC8195vw.s("success", str, "Unknown tool: ".concat(str2), false);
    }
}
