package defpackage;

import android.content.Context;
import java.io.BufferedReader;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ai0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0035Ai0 extends AbstractC1075Ki0 {
    public static final Set c = AbstractC7835uU1.h("merge", "squash", "rebase");
    public static final Set d = AbstractC7835uU1.h("success", "neutral", "skipped");
    public final List b;

    public C0035Ai0(Context context) {
        super(context);
        this.b = TK.m("github_my_work", "github_list_prs", "github_read_pr", "github_create_pr", "github_merge_pr", "github_create_branch", "github_actions_status", "github_actions_log", "github_list_releases", "github_create_gist");
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, java.io.Serializable] */
    public static final JSONObject e(C0035Ai0 c0035Ai0, C0659Gi0 c0659Gi0, JSONObject jSONObject) {
        Object obj;
        Object obj2;
        Object rk1;
        PJ1 a;
        Object rk12;
        JK1 f;
        Throwable th;
        Charset charset;
        Object rk13;
        c0035Ai0.getClass();
        String g = C0659Gi0.g(c0659Gi0, jSONObject);
        int l = BU2.l(jSONObject.optInt("lines", 60), 10, 300);
        String optString = jSONObject.optString("run_id");
        if (!(!AbstractC2396Xa2.p(optString))) {
            optString = null;
        }
        if (optString == null) {
            JSONObject i = i(C0659Gi0.d(c0659Gi0, AbstractC1815Rl1.g("/repos/", g, "/actions/runs?per_page=15"), g + " ke builds").optJSONArray("workflow_runs"));
            optString = i != null ? Long.valueOf(i.optLong("id")).toString() : null;
            if (optString == null) {
                return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(g, " pe koi failed build nahi mili — sab paas hai."), true);
            }
        }
        JSONArray optJSONArray = C0659Gi0.d(c0659Gi0, AT0.i("/repos/", g, "/actions/runs/", optString, "/jobs"), "run " + optString + " ke jobs").optJSONArray("jobs");
        C9204zy0 v = BU2.v(0, optJSONArray != null ? optJSONArray.length() : 0);
        ArrayList arrayList = new ArrayList();
        C8954yy0 it = v.iterator();
        while (it.P) {
            JSONObject optJSONObject = optJSONArray != null ? optJSONArray.optJSONObject(it.a()) : null;
            if (optJSONObject != null) {
                arrayList.add(optJSONObject);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (TX2.b(((JSONObject) obj).optString("conclusion"), "failure")) {
                break;
            }
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject2 == null) {
            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Run ", optString, " me koi failed job nahi mila — ho sakta hai wo cancel hui ho."), false);
        }
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("steps");
        C9204zy0 v2 = BU2.v(0, optJSONArray2 != null ? optJSONArray2.length() : 0);
        ArrayList arrayList2 = new ArrayList();
        C8954yy0 it3 = v2.iterator();
        while (it3.P) {
            int a2 = it3.a();
            JSONArray optJSONArray3 = jSONObject2.optJSONArray("steps");
            JSONObject optJSONObject2 = optJSONArray3 != null ? optJSONArray3.optJSONObject(a2) : null;
            if (optJSONObject2 != null) {
                arrayList2.add(optJSONObject2);
            }
        }
        Iterator it4 = arrayList2.iterator();
        while (true) {
            if (!it4.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it4.next();
            if (TX2.b(((JSONObject) obj2).optString("conclusion"), "failure")) {
                break;
            }
        }
        JSONObject jSONObject3 = (JSONObject) obj2;
        String optString2 = jSONObject3 != null ? jSONObject3.optString("name") : null;
        StringBuilder n = AbstractC8195vw.n("/repos/", g, "/actions/jobs/", jSONObject2.optLong("id"));
        n.append("/logs");
        String sb = n.toString();
        C8890yi0 c8890yi0 = c0659Gi0.a;
        c8890yi0.getClass();
        AbstractC5391ki0 e = C8890yi0.e(sb);
        if (e == null) {
            try {
                C0868Ii1 c0868Ii1 = (C0868Ii1) C8890yi0.d.getValue();
                OJ1 f2 = c8890yi0.f(sb, "application/vnd.github.raw");
                f2.b();
                rk1 = c0868Ii1.b(f2.a()).f();
            } catch (Throwable th2) {
                rk1 = new RK1(th2);
            }
            Throwable a3 = SK1.a(rk1);
            if (a3 == null) {
                JK1 jk1 = (JK1) rk1;
                String d2 = jk1.S.d("Location");
                if (d2 == null) {
                    d2 = null;
                }
                int i2 = jk1.Q;
                boolean z = 200 <= i2 && i2 < 300;
                if (z || d2 != null) {
                    jk1.close();
                    if (z) {
                        OJ1 f3 = c8890yi0.f(sb, "application/vnd.github.raw");
                        f3.b();
                        a = f3.a();
                    } else {
                        OJ1 oj1 = new OJ1();
                        oj1.f(d2);
                        oj1.b();
                        a = oj1.a();
                    }
                    try {
                        C5744m71 c5744m71 = C8890yi0.b;
                        f = q13.a().b(a).f();
                    } catch (Throwable th3) {
                        rk12 = new RK1(th3);
                    }
                    try {
                        if (f.c()) {
                            C3886ei c3886ei = new C3886ei(l);
                            ?? obj3 = new Object();
                            YE1 ye1 = f.T;
                            if (ye1 != null) {
                                KK1 kk1 = ye1.N;
                                if (kk1 == null) {
                                    InterfaceC5434kt w = ye1.w();
                                    C5744m71 m = ye1.m();
                                    if (m == null || (charset = m.a(GC.a)) == null) {
                                        charset = GC.a;
                                    }
                                    kk1 = new KK1(w, charset);
                                    ye1.N = kk1;
                                }
                                PO2.b(new BufferedReader(kk1, 8192), new C8640xi0((Serializable) obj3, c3886ei, l, 0));
                            }
                            th = null;
                            rk12 = new C5140ji0(SK.R(c3886ei, "\n", null, null, null, 62), null);
                        } else {
                            rk12 = C8890yi0.b(f.Q, "", f);
                            th = null;
                        }
                        PZ2.s(f, th);
                        Throwable a4 = SK1.a(rk12);
                        if (a4 != null) {
                            String message = a4.getMessage();
                            rk12 = new C4890ii0(message == null ? "network" : message);
                        }
                        e = (AbstractC5391ki0) rk12;
                    } finally {
                    }
                } else {
                    try {
                        YE1 ye12 = jk1.T;
                        rk13 = ye12 != null ? ye12.y() : null;
                    } catch (Throwable th4) {
                        rk13 = new RK1(th4);
                    }
                    if (rk13 instanceof RK1) {
                        rk13 = null;
                    }
                    String str = (String) rk13;
                    if (str == null) {
                        str = "";
                    }
                    e = C8890yi0.b(i2, str, jk1);
                    jk1.close();
                }
            } else {
                String message2 = a3.getMessage();
                e = new C4890ii0(message2 == null ? "network" : message2);
            }
        }
        String b = C0659Gi0.b(e, "job ka log");
        String optString3 = jSONObject2.optString("name");
        String g2 = optString2 != null ? AbstractC1815Rl1.g(", step: '", optString2, "'") : "";
        if (b.length() > 4000) {
            String p0 = AbstractC1564Pa2.p0(4000, b);
            int P = AbstractC1564Pa2.P(p0, '\n', 0, 6);
            if (P > 2000) {
                p0 = AbstractC1564Pa2.p0(P, p0);
            }
            b = p0.concat("\n…(shuruaat kaat di)");
        }
        StringBuilder h = AbstractC8232w42.h(g, " — job '", optString3, "' fail hui", g2);
        h.append(".\nLog ke aakhri ");
        h.append(l);
        h.append(" line:\n\n");
        h.append(b);
        return AbstractC8195vw.s("success", "message", h.toString(), true);
    }

    public static final JSONObject f(C0035Ai0 c0035Ai0, C0659Gi0 c0659Gi0, JSONObject jSONObject) {
        String h;
        c0035Ai0.getClass();
        String g = C0659Gi0.g(c0659Gi0, jSONObject);
        StringBuilder sb = new StringBuilder("/repos/" + g + "/actions/runs?per_page=" + BU2.l(jSONObject.optInt("limit", 8), 1, 20));
        String optString = jSONObject.optString("branch");
        if (!(!AbstractC2396Xa2.p(optString))) {
            optString = null;
        }
        if (optString != null) {
            C5744m71 c5744m71 = C8890yi0.b;
            sb.append("&branch=".concat(q13.r(optString)));
        }
        JSONArray optJSONArray = C0659Gi0.d(c0659Gi0, sb.toString(), g + " ke builds").optJSONArray("workflow_runs");
        if (optJSONArray == null || optJSONArray.length() == 0) {
            return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(g, " pe koi GitHub Actions run nahi hai."), true);
        }
        C9204zy0 v = BU2.v(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList();
        C8954yy0 it = v.iterator();
        while (it.P) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
            if (optJSONObject == null) {
                h = null;
            } else {
                String j = !TX2.b(optJSONObject.optString("status"), "completed") ? "chal raha hai:" : TX2.b(optJSONObject.optString("conclusion"), "success") ? "PASS:" : TX2.b(optJSONObject.optString("conclusion"), "failure") ? "FAIL:" : AbstractC5894mj.j(optJSONObject.optString("conclusion"), ":");
                String optString2 = optJSONObject.optString("name");
                String optString3 = optJSONObject.optString("head_branch");
                String e = C0555Fi0.e(C0555Fi0.s("created_at", optJSONObject));
                long optLong = optJSONObject.optLong("id");
                StringBuilder h2 = AbstractC8232w42.h(j, " ", optString2, " — ", optString3);
                h2.append(", ");
                h2.append(e);
                h2.append(" (run ");
                h = AbstractC5894mj.h(optLong, ")", h2);
            }
            if (h != null) {
                arrayList.add(h);
            }
        }
        JSONObject i = i(optJSONArray);
        return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(g, " builds:\n", SK.R(arrayList, "\n", null, null, null, 62), i == null ? "" : AbstractC1815Rl1.f(i.optLong("id"), "\n\nSabse nayi failure run ", " hai — log padhne ke liye github_actions_log bolo.")), true);
    }

    public static String g(C0659Gi0 c0659Gi0, String str, String str2) {
        Object rk1;
        JSONArray optJSONArray;
        if (str2 == null || AbstractC2396Xa2.p(str2)) {
            return null;
        }
        try {
            C5744m71 c5744m71 = C8890yi0.b;
            rk1 = C0659Gi0.d(c0659Gi0, "/repos/" + str + "/commits/" + q13.r(str2) + "/check-runs", "checks");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("check_runs")) == null || optJSONArray.length() == 0) {
            return null;
        }
        int length = optJSONArray.length();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i4);
            if (optJSONObject != null) {
                if (!TX2.b(optJSONObject.optString("status"), "completed")) {
                    i3++;
                } else if (d.contains(optJSONObject.optString("conclusion"))) {
                    i++;
                } else {
                    i2++;
                }
            }
        }
        StringBuilder sb = new StringBuilder("Checks: ");
        sb.append(i + " paas");
        if (i2 > 0) {
            AbstractC8232w42.m(", ", i2, " fail", sb);
        }
        if (i3 > 0) {
            AbstractC8232w42.m(", ", i3, " chal rahe hain", sb);
        }
        return sb.toString();
    }

    public static String h(C0659Gi0 c0659Gi0, String str) {
        Object rk1;
        try {
            rk1 = C0659Gi0.d(c0659Gi0, "/repos/" + str, str).optString("default_branch");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str2 = (String) rk1;
        if (str2 != null) {
            String str3 = AbstractC2396Xa2.p(str2) ^ true ? str2 : null;
            if (str3 != null) {
                return str3;
            }
        }
        return "main";
    }

    public static JSONObject i(JSONArray jSONArray) {
        int i = 0;
        int length = jSONArray != null ? jSONArray.length() : 0;
        while (true) {
            if (i >= length) {
                return null;
            }
            JSONObject optJSONObject = jSONArray != null ? jSONArray.optJSONObject(i) : null;
            if (optJSONObject != null && TX2.b(optJSONObject.optString("conclusion"), "failure")) {
                return optJSONObject;
            }
            i++;
        }
    }

    public static boolean j(C0659Gi0 c0659Gi0, StringBuilder sb, String str, String str2) {
        Object rk1;
        JSONArray optJSONArray;
        try {
            C5744m71 c5744m71 = C8890yi0.b;
            rk1 = C0659Gi0.d(c0659Gi0, "/search/issues?q=" + q13.r(str2) + "&per_page=8&sort=updated", str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("items")) == null) {
            return false;
        }
        if (optJSONArray.length() == 0) {
            return true;
        }
        sb.append(str + " (" + jSONObject.optInt("total_count") + "):\n");
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("repository_url");
                String i0 = AbstractC1564Pa2.i0(optString, "/repos/", "");
                if (!AbstractC2396Xa2.p(i0)) {
                    optString = i0;
                }
                sb.append(AbstractC5894mj.n(AbstractC5894mj.q("  ", optJSONObject.optInt("number"), optString, "#", " "), optJSONObject.optString("title"), " — ", C0555Fi0.e(C0555Fi0.s("updated_at", optJSONObject)), "\n"));
            }
        }
        sb.append("\n");
        return true;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("github_my_work"), C0573Fm2.a("github_list_prs"), C0573Fm2.a("github_read_pr"), C0573Fm2.a("github_create_pr"), C0573Fm2.a("github_merge_pr"), C0573Fm2.a("github_create_branch"), C0573Fm2.a("github_actions_status"), C0573Fm2.a("github_actions_log"), C0573Fm2.a("github_list_releases"), C0573Fm2.a("github_create_gist"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        return d(new C9140zi0(str, this, jSONObject, null), cs);
    }
}
