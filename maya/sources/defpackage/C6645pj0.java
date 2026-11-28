package defpackage;

import java.util.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: pj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6645pj0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C6895qj0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6645pj0(String str, C6895qj0 c6895qj0, String str2, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c6895qj0;
        this.T = str2;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6645pj0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6645pj0(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        String str;
        String str2;
        LX2.c(obj);
        String str3 = this.R;
        int hashCode = str3.hashCode();
        String str4 = "title";
        String str5 = this.T;
        String str6 = "iid";
        C6895qj0 c6895qj0 = this.S;
        JSONObject jSONObject = this.U;
        switch (hashCode) {
            case -1963384550:
                if (str3.equals("gitlab_create_issue")) {
                    String string = jSONObject.getString("project");
                    String string2 = jSONObject.getString(str4);
                    String optString = jSONObject.optString("body");
                    C5744m71 c5744m71 = C6895qj0.d;
                    c6895qj0.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(str4, string2);
                    if (!AbstractC2396Xa2.p(optString)) {
                        jSONObject2.put("description", optString);
                    }
                    JSONObject j = c6895qj0.j("POST", AbstractC1815Rl1.g("https://gitlab.com/api/v4/projects/", C6895qj0.i(string), "/issues"), str5, jSONObject2);
                    return j == null ? AbstractC8195vw.s("success", "message", "Issue nahi bana — token ko `api` scope chahiye.", false) : AbstractC8195vw.s("success", "message", AT0.d(j.optInt(str6), "Issue #", " ban gaya ✅\n", j.optString("web_url")), true);
                }
                break;
            case -483530815:
                if (str3.equals("gitlab_read_file")) {
                    String string3 = jSONObject.getString("project");
                    String string4 = jSONObject.getString("path");
                    String optString2 = jSONObject.optString("branch");
                    C5744m71 c5744m712 = C6895qj0.d;
                    c6895qj0.getClass();
                    if (AbstractC2396Xa2.p(optString2) && (optString2 = c6895qj0.e(str5, string3)) == null) {
                        optString2 = "main";
                    }
                    String i = C6895qj0.i(string3);
                    String f = C6895qj0.f(string4);
                    String f2 = C6895qj0.f(optString2);
                    StringBuilder o = AbstractC8195vw.o("https://gitlab.com/api/v4/projects/", i, "/repository/files/", f, "?ref=");
                    o.append(f2);
                    JSONObject g = c6895qj0.g(o.toString(), str5);
                    if (g == null) {
                        StringBuilder h = AbstractC8232w42.h(string3, " me '", string4, "' nahi mila (", optString2);
                        h.append(" branch pe).");
                        return AbstractC8195vw.s("success", "message", h.toString(), false);
                    }
                    try {
                        rk1 = new String(Base64.getMimeDecoder().decode(g.optString("content")), GC.a);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    String str7 = (String) (rk1 instanceof RK1 ? null : rk1);
                    return str7 == null ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", string4, "' binary lag rahi hai."), false) : AbstractC8195vw.s("success", "message", AbstractC3830eU.l(string3, "/", string4, ":\n\n", str7), true);
                }
                break;
            case 330176439:
                if (str3.equals("gitlab_list_issues")) {
                    String string5 = jSONObject.getString("project");
                    String optString3 = jSONObject.optString("state");
                    if (AbstractC2396Xa2.p(optString3)) {
                        optString3 = "opened";
                    }
                    C5744m71 c5744m713 = C6895qj0.d;
                    c6895qj0.getClass();
                    JSONArray h2 = c6895qj0.h(AT0.i("https://gitlab.com/api/v4/projects/", C6895qj0.i(string5), "/issues?state=", C6895qj0.f(optString3), "&per_page=30"), str5);
                    if (h2 == null) {
                        return AbstractC8195vw.s("success", "message", string5.concat(" ke issues nahi mile."), false);
                    }
                    if (h2.length() == 0) {
                        return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(string5, " me koi ", optString3, " issue nahi hai."), true);
                    }
                    C5040jJ0 c5040jJ0 = new C5040jJ0();
                    int length = h2.length();
                    int i2 = 0;
                    while (i2 < length) {
                        JSONObject optJSONObject = h2.optJSONObject(i2);
                        if (optJSONObject == null) {
                            str2 = str4;
                            str = str6;
                        } else {
                            str = str6;
                            int optInt = optJSONObject.optInt(str);
                            str2 = str4;
                            String optString4 = optJSONObject.optString(str2);
                            String optString5 = optJSONObject.optString("state");
                            StringBuilder l = AbstractC8195vw.l("#", optInt, " ", optString4, " — ");
                            l.append(optString5);
                            c5040jJ0.add(l.toString());
                        }
                        i2++;
                        str6 = str;
                        str4 = str2;
                    }
                    return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(string5, " issues:\n", SK.R(AbstractC4716i03.e(c5040jJ0), "\n", null, null, null, 62)), true);
                }
                break;
            case 1723730976:
                if (str3.equals("gitlab_write_file")) {
                    String string6 = jSONObject.getString("project");
                    String string7 = jSONObject.getString("path");
                    String string8 = jSONObject.getString("content");
                    String optString6 = jSONObject.optString("message");
                    if (AbstractC2396Xa2.p(optString6)) {
                        optString6 = "Update via Maya";
                    }
                    String optString7 = jSONObject.optString("branch");
                    C5744m71 c5744m714 = C6895qj0.d;
                    c6895qj0.getClass();
                    if (string8.length() == 0) {
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", string7, "' ke liye 'content' khaali aaya — khaali file commit nahi karungi. Poora content bhejo (multi-line ho to run_tool me text_arg='content' + text)."), false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s;
                        }
                        s.put("_reason", "needs_input");
                        return s;
                    }
                    if (AbstractC2396Xa2.p(optString7) && (optString7 = c6895qj0.e(str5, string6)) == null) {
                        optString7 = "main";
                    }
                    String k = AbstractC3830eU.k("https://gitlab.com/api/v4/projects/", C6895qj0.i(string6), "/repository/files/", C6895qj0.f(string7));
                    JSONObject r = AbstractC8195vw.r("branch", optString7, "content", string8);
                    r.put("commit_message", optString6);
                    JSONObject j2 = c6895qj0.j("PUT", k, str5, r);
                    Object j3 = j2 == null ? c6895qj0.j("POST", k, str5, r) : null;
                    if (j2 == null && j3 == null) {
                        return AbstractC8195vw.s("success", "message", "Commit nahi hua — token ko `api` scope chahiye, `read_api` se write nahi hota.", false);
                    }
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(" ✅ (branch ", optString7, ")", AbstractC8232w42.h(string6, "/", string7, " ", j2 != null ? "update ho gaya" : "ban gaya")), true);
                }
                break;
            case 2069525047:
                if (str3.equals("gitlab_list_projects")) {
                    String optString8 = jSONObject.optString("query");
                    C5744m71 c5744m715 = C6895qj0.d;
                    c6895qj0.getClass();
                    JSONArray h3 = c6895qj0.h("https://gitlab.com/api/v4/projects?membership=true&order_by=last_activity_at&per_page=50" + (AbstractC2396Xa2.p(optString8) ^ true ? "&search=".concat(C6895qj0.f(optString8)) : ""), str5);
                    if (h3 == null) {
                        return AbstractC8195vw.s("success", "message", "GitLab se projects nahi mile.", false);
                    }
                    if (h3.length() == 0) {
                        return AbstractC8195vw.s("success", "message", "Koi project nahi mila.", false);
                    }
                    C5040jJ0 c5040jJ02 = new C5040jJ0();
                    int length2 = h3.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        JSONObject optJSONObject2 = h3.optJSONObject(i3);
                        if (optJSONObject2 != null) {
                            c5040jJ02.add(optJSONObject2.optString("path_with_namespace") + " (id: " + optJSONObject2.optInt("id") + ")");
                        }
                    }
                    return AbstractC8195vw.s("success", "message", "GitLab projects:\n".concat(SK.R(AbstractC4716i03.e(c5040jJ02), "\n", null, null, null, 62)), true);
                }
                break;
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str3), false);
    }
}
