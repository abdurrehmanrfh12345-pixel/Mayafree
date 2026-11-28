package defpackage;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Gh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0656Gh1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C0760Hh1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0656Gh1(String str, C0760Hh1 c0760Hh1, String str2, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c0760Hh1;
        this.T = str2;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0656Gh1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0656Gh1(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        JSONObject s;
        int i;
        String str;
        String str2;
        String str3;
        LX2.c(obj);
        String str4 = this.R;
        int hashCode = str4.hashCode();
        String str5 = this.T;
        C0760Hh1 c0760Hh1 = this.S;
        String str6 = "title";
        String str7 = "type";
        String str8 = "properties";
        JSONObject jSONObject = this.U;
        switch (hashCode) {
            case -1436297464:
                if (str4.equals("notion_create_page")) {
                    String string = jSONObject.getString("parent_page_id");
                    String string2 = jSONObject.getString(str6);
                    String optString = jSONObject.optString("content");
                    C5744m71 c5744m71 = C0760Hh1.d;
                    c0760Hh1.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("parent", new JSONObject().put("page_id", AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(string).toString(), '\"')));
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(str6, new JSONObject().put(str6, new JSONArray().put(C0760Hh1.j(string2))));
                    jSONObject2.put(str8, jSONObject3);
                    if (!AbstractC2396Xa2.p(optString)) {
                        jSONObject2.put("children", C0760Hh1.g(optString));
                    }
                    C6510pB1 i2 = c0760Hh1.i("POST", "https://api.notion.com/v1/pages", str5, jSONObject2);
                    if (i2.n()) {
                        JSONObject h = C0760Hh1.h(i2);
                        String optString2 = h != null ? h.optString("url") : null;
                        s = AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", string2, "' page ban gaya ✅\n", optString2 == null ? "" : optString2), true);
                    } else {
                        s = C0760Hh1.e(i2, string2);
                    }
                    return s;
                }
                break;
            case -1002816466:
                if (str4.equals("notion_read_page")) {
                    String string3 = jSONObject.getString("page_id");
                    C5744m71 c5744m712 = C0760Hh1.d;
                    c0760Hh1.getClass();
                    C6510pB1 b = AbstractC4586hU2.b(c0760Hh1.b, C0760Hh1.d("https://api.notion.com/v1/blocks/" + AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(string3).toString(), '\"') + "/children?page_size=100", str5).a());
                    if (!b.n()) {
                        return C0760Hh1.e(b, string3);
                    }
                    JSONObject h2 = C0760Hh1.h(b);
                    if (h2 == null) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Notion ka jawab samajh nahi aaya.", false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s2;
                        }
                        s2.put("_reason", "error");
                        return s2;
                    }
                    JSONArray optJSONArray = h2.optJSONArray("results");
                    if (optJSONArray == null) {
                        optJSONArray = new JSONArray();
                    }
                    C5040jJ0 c5040jJ0 = new C5040jJ0();
                    int length = optJSONArray.length();
                    int i3 = 0;
                    while (i3 < length) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i3);
                        if (optJSONObject == null) {
                            i = 1;
                        } else {
                            JSONObject optJSONObject2 = optJSONObject.optJSONObject(optJSONObject.optString(str7));
                            String f = optJSONObject2 == null ? "" : C0760Hh1.f(optJSONObject2.optJSONArray("rich_text"));
                            i = 1;
                            if (!AbstractC2396Xa2.p(f)) {
                                c5040jJ0.add(f);
                            }
                        }
                        i3 += i;
                    }
                    C5040jJ0 e = AbstractC4716i03.e(c5040jJ0);
                    return e.isEmpty() ? AbstractC8195vw.s("success", "message", "Page khali hai.", true) : AbstractC8195vw.s("success", "message", SK.R(e, "\n", null, null, null, 62), true);
                }
                break;
            case -739528494:
                if (str4.equals("notion_search")) {
                    String optString3 = jSONObject.optString("query");
                    C5744m71 c5744m713 = C0760Hh1.d;
                    c0760Hh1.getClass();
                    JSONObject jSONObject4 = new JSONObject();
                    if (!AbstractC2396Xa2.p(optString3)) {
                        jSONObject4.put("query", optString3);
                    }
                    jSONObject4.put("filter", AbstractC8195vw.r("property", "object", "value", "page"));
                    jSONObject4.put("page_size", 25);
                    C6510pB1 i4 = c0760Hh1.i("POST", "https://api.notion.com/v1/search", str5, jSONObject4);
                    if (!i4.n()) {
                        return C0760Hh1.e(i4, optString3);
                    }
                    JSONObject h3 = C0760Hh1.h(i4);
                    if (h3 == null) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Notion ka jawab samajh nahi aaya.", false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s3;
                        }
                        s3.put("_reason", "error");
                        return s3;
                    }
                    JSONArray optJSONArray2 = h3.optJSONArray("results");
                    if (optJSONArray2 == null || optJSONArray2.length() == 0) {
                        JSONObject s4 = AbstractC8195vw.s("success", "message", "Kuch nahi mila. Notion me page kholo → ••• → Connections → Maya wala integration add karo, tabhi main use dekh paungi.", false);
                        if (AbstractC2396Xa2.p("nothing_to_do")) {
                            return s4;
                        }
                        s4.put("_reason", "nothing_to_do");
                        return s4;
                    }
                    C5040jJ0 c5040jJ02 = new C5040jJ0();
                    int length2 = optJSONArray2.length();
                    int i5 = 0;
                    while (i5 < length2) {
                        JSONObject optJSONObject3 = optJSONArray2.optJSONObject(i5);
                        if (optJSONObject3 == null) {
                            str3 = str6;
                            str2 = str7;
                            str = str8;
                        } else {
                            str = str8;
                            JSONObject optJSONObject4 = optJSONObject3.optJSONObject(str);
                            String str9 = "(untitled)";
                            if (optJSONObject4 != null) {
                                Iterator<String> keys = optJSONObject4.keys();
                                while (keys.hasNext()) {
                                    JSONObject optJSONObject5 = optJSONObject4.optJSONObject(keys.next());
                                    if (optJSONObject5 == null) {
                                        str3 = str6;
                                        str2 = str7;
                                    } else {
                                        str2 = str7;
                                        str3 = str6;
                                        if (TX2.b(optJSONObject5.optString(str2), str3)) {
                                            String f2 = C0760Hh1.f(optJSONObject5.optJSONArray(str3));
                                            if (!AbstractC2396Xa2.p(f2)) {
                                                str9 = f2;
                                                c5040jJ02.add(str9 + " — id: " + optJSONObject3.optString("id"));
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    str7 = str2;
                                    str6 = str3;
                                }
                            }
                            str3 = str6;
                            str2 = str7;
                            c5040jJ02.add(str9 + " — id: " + optJSONObject3.optString("id"));
                        }
                        i5++;
                        str8 = str;
                        str7 = str2;
                        str6 = str3;
                    }
                    return AbstractC8195vw.s("success", "message", "Notion pages:\n".concat(SK.R(AbstractC4716i03.e(c5040jJ02), "\n", null, null, null, 62)), true);
                }
                break;
            case 1466216008:
                if (str4.equals("notion_append_text")) {
                    String string4 = jSONObject.getString("page_id");
                    String string5 = jSONObject.getString("text");
                    C5744m71 c5744m714 = C0760Hh1.d;
                    c0760Hh1.getClass();
                    C6510pB1 i6 = c0760Hh1.i("PATCH", AbstractC1815Rl1.g("https://api.notion.com/v1/blocks/", AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(string4).toString(), '\"'), "/children"), str5, new JSONObject().put("children", C0760Hh1.g(string5)));
                    return !i6.n() ? C0760Hh1.e(i6, string4) : AbstractC8195vw.s("success", "message", "Page me add kar diya ✅", true);
                }
                break;
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
    }
}
