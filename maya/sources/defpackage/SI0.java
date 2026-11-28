package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class SI0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ TI0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SI0(String str, TI0 ti0, String str2, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = ti0;
        this.T = str2;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((SI0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new SI0(this.R, this.S, this.T, this.U, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        JSONObject optJSONObject;
        LX2.c(obj);
        String str = this.R;
        int hashCode = str.hashCode();
        String str2 = this.T;
        TI0 ti0 = this.S;
        int i = 0;
        if (hashCode != -1640931664) {
            if (hashCode != -1599633389) {
                if (hashCode == 2098920495 && str.equals("linear_list_teams")) {
                    C5744m71 c5744m71 = TI0.d;
                    ti0.getClass();
                    JSONObject d = ti0.d(str2, "{ teams(first: 20) { nodes { id name key } } }", null);
                    if (d == null) {
                        return AbstractC8195vw.s("success", "message", "Linear teams nahi mili.", false);
                    }
                    JSONObject optJSONObject2 = d.optJSONObject("teams");
                    r5 = optJSONObject2 != null ? optJSONObject2.optJSONArray("nodes") : null;
                    if (r5 == null || r5.length() == 0) {
                        return AbstractC8195vw.s("success", "message", "Koi team nahi mili.", false);
                    }
                    C5040jJ0 c5040jJ0 = new C5040jJ0();
                    int length = r5.length();
                    while (i < length) {
                        JSONObject optJSONObject3 = r5.optJSONObject(i);
                        if (optJSONObject3 != null) {
                            c5040jJ0.add(AbstractC3830eU.l(optJSONObject3.optString("name"), " (", optJSONObject3.optString("key"), ") — id: ", optJSONObject3.optString("id")));
                        }
                        i++;
                    }
                    return AbstractC8195vw.s("success", "message", "Linear teams:\n".concat(SK.R(AbstractC4716i03.e(c5040jJ0), "\n", null, null, null, 62)), true);
                }
            } else if (str.equals("linear_my_issues")) {
                C5744m71 c5744m712 = TI0.d;
                ti0.getClass();
                JSONObject d2 = ti0.d(str2, "{ viewer { assignedIssues(first: 30, filter: { completedAt: { null: true } }) {\n    nodes { identifier title state { name } } } } }", null);
                if (d2 == null) {
                    return AbstractC8195vw.s("success", "message", "Linear se issues nahi mile — API key check karo.", false);
                }
                JSONObject optJSONObject4 = d2.optJSONObject("viewer");
                JSONArray optJSONArray = (optJSONObject4 == null || (optJSONObject = optJSONObject4.optJSONObject("assignedIssues")) == null) ? null : optJSONObject.optJSONArray("nodes");
                if (optJSONArray == null || optJSONArray.length() == 0) {
                    return AbstractC8195vw.s("success", "message", "Linear pe tumhare naam koi pending issue nahi hai 🎉", true);
                }
                C5040jJ0 c5040jJ02 = new C5040jJ0();
                int length2 = optJSONArray.length();
                while (i < length2) {
                    JSONObject optJSONObject5 = optJSONArray.optJSONObject(i);
                    if (optJSONObject5 != null) {
                        String optString = optJSONObject5.optString("identifier");
                        String optString2 = optJSONObject5.optString("title");
                        JSONObject optJSONObject6 = optJSONObject5.optJSONObject("state");
                        c5040jJ02.add(AbstractC3830eU.l(optString, " ", optString2, " — ", optJSONObject6 != null ? optJSONObject6.optString("name") : r5));
                    }
                    i++;
                    r5 = null;
                }
                return AbstractC8195vw.s("success", "message", "Linear issues:\n".concat(SK.R(AbstractC4716i03.e(c5040jJ02), "\n", null, null, null, 62)), true);
            }
        } else if (str.equals("linear_create_issue")) {
            JSONObject jSONObject = this.U;
            String string = jSONObject.getString("team_id");
            String string2 = jSONObject.getString("title");
            String optString3 = jSONObject.optString("body");
            C5744m71 c5744m713 = TI0.d;
            ti0.getClass();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject r = AbstractC8195vw.r("teamId", string, "title", string2);
            if (!AbstractC2396Xa2.p(optString3)) {
                r.put("description", optString3);
            }
            JSONObject d3 = ti0.d(str2, "mutation Create($input: IssueCreateInput!) {\n  issueCreate(input: $input) { success issue { identifier url } }\n}", jSONObject2.put("input", r));
            if (d3 == null) {
                return AbstractC8195vw.s("success", "message", "Issue nahi bana — team id sahi hai?", false);
            }
            JSONObject optJSONObject7 = d3.optJSONObject("issueCreate");
            JSONObject optJSONObject8 = optJSONObject7 != null ? optJSONObject7.optJSONObject("issue") : null;
            return optJSONObject8 == null ? AbstractC8195vw.s("success", "message", "Issue nahi bana.", false) : AbstractC8195vw.s("success", "message", AbstractC3830eU.k("Issue ", optJSONObject8.optString("identifier"), " ban gaya ✅\n", optJSONObject8.optString("url")), true);
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }
}
