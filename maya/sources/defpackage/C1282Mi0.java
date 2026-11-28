package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Mi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1282Mi0 extends AbstractC1075Ki0 {
    public final List b;

    public C1282Mi0(Context context) {
        super(context);
        this.b = TK.m("github_list_repos", "github_read_file", "github_write_file", "github_edit_file", "github_delete_file", "github_search_code", "github_list_issues", "github_read_issue", "github_create_issue", "github_comment_issue", "github_close_issue");
    }

    public static JSONObject e(C0659Gi0 c0659Gi0, String str, String str2, String str3, String str4, String str5, String str6) {
        JSONObject k = AT0.k("message", str6);
        k.put("content", Base64.getEncoder().encodeToString(str3.getBytes(GC.a)));
        if (str4 != null) {
            k.put("sha", str4);
        }
        if (!AbstractC2396Xa2.p(str5)) {
            k.put("branch", str5);
        }
        C5744m71 c5744m71 = C8890yi0.b;
        String k2 = AbstractC3830eU.k("/repos/", str, "/contents/", q13.s(str2));
        String str7 = str + "/" + str2;
        c0659Gi0.getClass();
        return new JSONObject(C0659Gi0.b(c0659Gi0.a.g("PUT", k2, k.toString()), str7));
    }

    public static String f(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("commit");
        if (optJSONObject == null) {
            return "commit ho gaya";
        }
        String optString = optJSONObject.optString("html_url");
        String str = null;
        if (optString == null || !(!AbstractC2396Xa2.p(optString)) || optString.equals("null")) {
            optString = null;
        }
        String optString2 = optJSONObject.optString("sha");
        if (optString2 != null && (!AbstractC2396Xa2.p(optString2)) && !optString2.equals("null")) {
            str = optString2;
        }
        if (str == null) {
            str = "";
        }
        return AbstractC1815Rl1.g("commit ", AbstractC1564Pa2.p0(7, str), optString != null ? "\n".concat(optString) : "");
    }

    public static String g(String str, String str2, String str3) {
        C5744m71 c5744m71 = C8890yi0.b;
        return AT0.i("/repos/", str, "/contents/", q13.s(str2), AbstractC2396Xa2.p(str3) ^ true ? "?ref=".concat(q13.r(str3)) : "");
    }

    public static String h(JSONObject jSONObject) {
        String optString;
        JSONArray optJSONArray = jSONObject.optJSONArray("labels");
        if (optJSONArray == null) {
            return "";
        }
        C9204zy0 v = BU2.v(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList();
        C8954yy0 it = v.iterator();
        while (it.P) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
            String str = null;
            if (optJSONObject != null && (optString = optJSONObject.optString("name")) != null && (!AbstractC2396Xa2.p(optString))) {
                str = optString;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        return SK.R(arrayList, ", ", null, null, null, 62);
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("github_list_repos"), C0573Fm2.a("github_read_file"), C0573Fm2.a("github_write_file"), C0573Fm2.a("github_edit_file"), C0573Fm2.a("github_delete_file"), C0573Fm2.a("github_search_code"), C0573Fm2.a("github_list_issues"), C0573Fm2.a("github_read_issue"), C0573Fm2.a("github_create_issue"), C0573Fm2.a("github_comment_issue"), C0573Fm2.a("github_close_issue"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        return d(new C1179Li0(str, this, jSONObject, null), cs);
    }
}
