package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: zi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9140zi0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C0035Ai0 T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9140zi0(String str, C0035Ai0 c0035Ai0, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = c0035Ai0;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9140zi0) r((CS) obj2, (C0659Gi0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C9140zi0 c9140zi0 = new C9140zi0(this.S, this.T, this.U, cs);
        c9140zi0.R = obj;
        return c9140zi0;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x008f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r1v52, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r2v5, types: [RK1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String rk1;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        JSONArray jSONArray;
        C8954yy0 c8954yy0;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String g;
        String g2;
        JSONObject optJSONObject;
        String str17;
        int i;
        int i2;
        String str18;
        String str19;
        LX2.c(obj);
        C0659Gi0 c0659Gi0 = (C0659Gi0) this.R;
        String str20 = this.S;
        int hashCode = str20.hashCode();
        String str21 = "filename";
        String str22 = ")";
        String str23 = " → ";
        String str24 = "deletions";
        String str25 = ", ";
        String str26 = " ";
        String str27 = " — ";
        JSONObject jSONObject = this.U;
        C0035Ai0 c0035Ai0 = this.T;
        switch (hashCode) {
            case -1501424986:
                str = "success";
                str2 = "message";
                if (str20.equals("github_actions_log")) {
                    return C0035Ai0.e(c0035Ai0, c0659Gi0, jSONObject);
                }
                return AbstractC8195vw.s(str, str2, AbstractC5894mj.s("Unknown tool: ", str20), false);
            case -957379248:
                str = "success";
                str2 = "message";
                if (str20.equals("github_actions_status")) {
                    return C0035Ai0.f(c0035Ai0, c0659Gi0, jSONObject);
                }
                return AbstractC8195vw.s(str, str2, AbstractC5894mj.s("Unknown tool: ", str20), false);
            case -501622545:
                if (!str20.equals("github_read_pr")) {
                    str2 = "message";
                    str = "success";
                    return AbstractC8195vw.s(str, str2, AbstractC5894mj.s("Unknown tool: ", str20), false);
                }
                Set set = C0035Ai0.c;
                c0035Ai0.getClass();
                String g3 = C0659Gi0.g(c0659Gi0, jSONObject);
                int optInt = jSONObject.optInt("number");
                JSONObject d = C0659Gi0.d(c0659Gi0, "/repos/" + g3 + "/pulls/" + optInt, g3 + "#" + optInt);
                StringBuilder sb = new StringBuilder();
                String optString = d.optString("title");
                String optString2 = d.optString("state");
                StringBuilder l = AbstractC8195vw.l("#", optInt, str26, optString, " (");
                l.append(optString2);
                sb.append(l.toString());
                if (d.optBoolean("draft")) {
                    sb.append(", draft");
                }
                sb.append(")\n");
                JSONObject optJSONObject2 = d.optJSONObject("head");
                if (optJSONObject2 != null) {
                    str4 = optJSONObject2.optString("ref");
                    str3 = "base";
                } else {
                    str3 = "base";
                    str4 = null;
                }
                JSONObject optJSONObject3 = d.optJSONObject(str3);
                sb.append(str4 + str23 + (optJSONObject3 != null ? optJSONObject3.optString("ref") : null));
                JSONObject optJSONObject4 = d.optJSONObject("user");
                sb.append(AT0.i(str27, optJSONObject4 != null ? optJSONObject4.optString("login") : null, str25, C0555Fi0.e(C0555Fi0.s("created_at", d)), "\n"));
                sb.append(d.optInt("commits") + " commits, " + d.optInt("changed_files") + " files, ");
                sb.append(AbstractC6454oy.e(d.optInt("additions"), d.optInt(str24), "+", " -", "\n"));
                sb.append(d.optBoolean("merged") ? "Merge ho chuka hai." : d.isNull("mergeable") ? "GitHub abhi check kar raha hai ki merge ho payega ya nahi." : d.optBoolean("mergeable") ? "Cleanly merge ho jayega." : "Conflict hai — merge nahi hoga jab tak resolve na ho.");
                JSONObject optJSONObject5 = d.optJSONObject("head");
                String g4 = C0035Ai0.g(c0659Gi0, g3, optJSONObject5 != null ? optJSONObject5.optString("sha") : null);
                if (g4 != null) {
                    sb.append("\n".concat(g4));
                }
                String s = C0555Fi0.s("body", d);
                if (s != null) {
                    sb.append("\n\n" + C0555Fi0.f(s, 1200, "…(aur bhi hai)"));
                }
                if (jSONObject.optBoolean("with_files", true)) {
                    try {
                        rk1 = C0659Gi0.a(c0659Gi0, "/repos/" + g3 + "/pulls/" + optInt + "/files?per_page=40", g3 + "#" + optInt + " files");
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    JSONArray jSONArray2 = (JSONArray) (rk1 instanceof RK1 ? null : rk1);
                    if (jSONArray2 != null && jSONArray2.length() > 0) {
                        sb.append("\n\nFiles:");
                        int length = jSONArray2.length();
                        int i3 = 0;
                        while (i3 < length) {
                            JSONObject optJSONObject6 = jSONArray2.optJSONObject(i3);
                            if (optJSONObject6 == null) {
                                str5 = str21;
                                str7 = str22;
                                str6 = str24;
                            } else {
                                str5 = str21;
                                sb.append(AT0.i("\n", optJSONObject6.optString("status"), ": ", optJSONObject6.optString(str5), str26));
                                str6 = str24;
                                str7 = str22;
                                sb.append(AbstractC6454oy.e(optJSONObject6.optInt("additions"), optJSONObject6.optInt(str6), "(+", " -", str7));
                            }
                            i3++;
                            str21 = str5;
                            str24 = str6;
                            str22 = str7;
                        }
                    }
                }
                sb.append("\n" + d.optString("html_url"));
                String sb2 = sb.toString();
                if (sb2.length() > 3500) {
                    String p0 = AbstractC1564Pa2.p0(3500, sb2);
                    int P = AbstractC1564Pa2.P(p0, '\n', 0, 6);
                    if (P > 1750) {
                        p0 = AbstractC1564Pa2.p0(P, p0);
                    }
                    sb2 = p0.concat("\n…(aur bhi hai)");
                }
                return AbstractC8195vw.s("success", "message", sb2, true);
            case -452208532:
                str8 = "message";
                String str28 = "draft";
                String str29 = "base";
                if (str20.equals("github_list_prs")) {
                    Set set2 = C0035Ai0.c;
                    c0035Ai0.getClass();
                    String g5 = C0659Gi0.g(c0659Gi0, jSONObject);
                    String optString3 = jSONObject.optString("state");
                    if (AbstractC2396Xa2.p(optString3)) {
                        optString3 = "open";
                    }
                    JSONArray a = C0659Gi0.a(c0659Gi0, AT0.i("/repos/", g5, "/pulls?state=", optString3, "&per_page=25"), g5 + " ke PR");
                    if (a.length() == 0) {
                        return AbstractC8195vw.s("success", str8, AbstractC2628Zg2.l(g5, " me koi ", optString3, " pull request nahi hai."), true);
                    }
                    C9204zy0 v = BU2.v(0, a.length());
                    ArrayList arrayList = new ArrayList();
                    C8954yy0 it = v.iterator();
                    while (it.P) {
                        JSONObject optJSONObject7 = a.optJSONObject(it.a());
                        if (optJSONObject7 == null) {
                            str9 = str28;
                            jSONArray = a;
                            c8954yy0 = it;
                            str11 = str29;
                            str14 = str23;
                            str16 = str25;
                            str13 = str26;
                            g = null;
                            str15 = str27;
                        } else {
                            String str30 = optJSONObject7.optBoolean(str28) ? " [draft]" : "";
                            int optInt2 = optJSONObject7.optInt("number");
                            str9 = str28;
                            String optString4 = optJSONObject7.optString("title");
                            jSONArray = a;
                            JSONObject optJSONObject8 = optJSONObject7.optJSONObject("head");
                            if (optJSONObject8 != null) {
                                str10 = optJSONObject8.optString("ref");
                                c8954yy0 = it;
                            } else {
                                c8954yy0 = it;
                                str10 = null;
                            }
                            JSONObject optJSONObject9 = optJSONObject7.optJSONObject(str29);
                            if (optJSONObject9 != null) {
                                str12 = optJSONObject9.optString("ref");
                                str11 = str29;
                            } else {
                                str11 = str29;
                                str12 = null;
                            }
                            String e = C0555Fi0.e(C0555Fi0.s("updated_at", optJSONObject7));
                            str13 = str26;
                            StringBuilder l2 = AbstractC8195vw.l("#", optInt2, str13, optString4, str30);
                            str14 = str23;
                            str15 = str27;
                            AbstractC3637di0.o(l2, str15, str10, str14, str12);
                            str16 = str25;
                            g = AbstractC6454oy.g(l2, str16, e);
                        }
                        if (g != null) {
                            arrayList.add(g);
                        }
                        str25 = str16;
                        str26 = str13;
                        str23 = str14;
                        str27 = str15;
                        it = c8954yy0;
                        str28 = str9;
                        str29 = str11;
                        a = jSONArray;
                    }
                    return AbstractC8195vw.s("success", str8, AbstractC3830eU.j(g5, " pull requests:\n", SK.R(arrayList, "\n", null, null, null, 62)), true);
                }
                str = "success";
                str2 = str8;
                return AbstractC8195vw.s(str, str2, AbstractC5894mj.s("Unknown tool: ", str20), false);
            case -222097295:
                str8 = "message";
                if (str20.equals("github_list_releases")) {
                    Set set3 = C0035Ai0.c;
                    c0035Ai0.getClass();
                    String g6 = C0659Gi0.g(c0659Gi0, jSONObject);
                    JSONArray a2 = C0659Gi0.a(c0659Gi0, "/repos/" + g6 + "/releases?per_page=" + BU2.l(jSONObject.optInt("limit", 5), 1, 20), g6 + " ke releases");
                    if (a2.length() == 0) {
                        return AbstractC8195vw.s("success", str8, AbstractC5894mj.j(g6, " pe koi release nahi hai."), true);
                    }
                    C9204zy0 v2 = BU2.v(0, a2.length());
                    ArrayList arrayList2 = new ArrayList();
                    C8954yy0 it2 = v2.iterator();
                    while (it2.P) {
                        JSONObject optJSONObject10 = a2.optJSONObject(it2.a());
                        if (optJSONObject10 == null) {
                            g2 = null;
                        } else {
                            JSONArray optJSONArray = optJSONObject10.optJSONArray("assets");
                            C8954yy0 it3 = BU2.v(0, optJSONArray != null ? optJSONArray.length() : 0).iterator();
                            int i4 = 0;
                            while (it3.P) {
                                i4 += (optJSONArray == null || (optJSONObject = optJSONArray.optJSONObject(it3.a())) == null) ? 0 : optJSONObject.optInt("download_count");
                            }
                            String optString5 = optJSONObject10.optString("tag_name");
                            String s2 = C0555Fi0.s("name", optJSONObject10);
                            if (s2 == null) {
                                s2 = "";
                            }
                            g2 = AbstractC6454oy.g(AbstractC8232w42.h(optString5, str26, s2, str27, C0555Fi0.e(C0555Fi0.s("published_at", optJSONObject10))), optJSONObject10.optBoolean("prerelease") ? " [pre-release]" : "", i4 > 0 ? AbstractC5894mj.i(str25, i4, " downloads") : "");
                        }
                        if (g2 != null) {
                            arrayList2.add(g2);
                        }
                    }
                    return AbstractC8195vw.s("success", str8, AbstractC3830eU.j(g6, " releases:\n", SK.R(arrayList2, "\n", null, null, null, 62)), true);
                }
                str = "success";
                str2 = str8;
                return AbstractC8195vw.s(str, str2, AbstractC5894mj.s("Unknown tool: ", str20), false);
            case -72856216:
                str17 = "message";
                if (str20.equals("github_my_work")) {
                    Set set4 = C0035Ai0.c;
                    c0035Ai0.getClass();
                    if (AbstractC2396Xa2.p(c0659Gi0.b)) {
                        return AbstractC8195vw.s("success", str17, "GitHub username pata nahi chal raha — connector dobara link karo.", false);
                    }
                    StringBuilder sb3 = new StringBuilder();
                    StringBuilder sb4 = new StringBuilder("is:open is:pr review-requested:");
                    String str31 = c0659Gi0.b;
                    sb4.append(str31);
                    ?? j = C0035Ai0.j(c0659Gi0, sb3, "Tumhara review chahiye", sb4.toString());
                    if (C0035Ai0.j(c0659Gi0, sb3, "Tumpe assign", "is:open assignee:" + str31)) {
                        i = 1;
                        i2 = j + 1;
                    } else {
                        i = 1;
                        i2 = j;
                    }
                    int i5 = i2;
                    if (C0035Ai0.j(c0659Gi0, sb3, "Tumhare khud ke PR", "is:open is:pr author:" + str31)) {
                        i5 = i2 + i;
                    }
                    if (i5 == 0) {
                        JSONObject s3 = AbstractC8195vw.s("success", str17, "GitHub se jawab nahi aaya (net ya token ka issue lag raha hai), isliye pending kaam ka pata nahi chala — thodi der baad dobara poochho.", false);
                        if (AbstractC2396Xa2.p("unreachable")) {
                            return s3;
                        }
                        s3.put("_reason", "unreachable");
                        return s3;
                    }
                    if (sb3.length() == 0) {
                        return AbstractC8195vw.s("success", str17, i5 == 3 ? "GitHub pe abhi kuch pending nahi hai — sab clear." : AbstractC5894mj.i("Jo lists mil payi unme kuch pending nahi; ", 3 - i5, " list GitHub se aayi nahi, isliye poora 'sab clear' nahi keh sakti."), true);
                    }
                    String l3 = AbstractC4244g8.l(sb3);
                    if (l3.length() > 2500) {
                        String p02 = AbstractC1564Pa2.p0(2500, l3);
                        int P2 = AbstractC1564Pa2.P(p02, '\n', 0, 6);
                        if (P2 > 1250) {
                            p02 = AbstractC1564Pa2.p0(P2, p02);
                        }
                        l3 = p02.concat("\n…(aur bhi hai)");
                    }
                    return AbstractC8195vw.s("success", str17, l3, true);
                }
                str = "success";
                str2 = str17;
                return AbstractC8195vw.s(str, str2, AbstractC5894mj.s("Unknown tool: ", str20), false);
            case 618697449:
                str17 = "message";
                if (str20.equals("github_create_branch")) {
                    Set set5 = C0035Ai0.c;
                    c0035Ai0.getClass();
                    String g7 = C0659Gi0.g(c0659Gi0, jSONObject);
                    String t0 = AbstractC1564Pa2.t0(AbstractC8195vw.k("name", jSONObject), '/');
                    if (AbstractC2396Xa2.p(t0)) {
                        return AbstractC8195vw.s("success", str17, "Branch ka naam to batao.", false);
                    }
                    String optString6 = jSONObject.optString("from");
                    if (AbstractC2396Xa2.p(optString6)) {
                        optString6 = C0035Ai0.h(c0659Gi0, g7);
                    }
                    C5744m71 c5744m71 = C8890yi0.b;
                    JSONObject optJSONObject11 = C0659Gi0.d(c0659Gi0, AbstractC3830eU.k("/repos/", g7, "/git/ref/heads/", q13.r(optString6)), "branch ".concat(optString6)).optJSONObject("object");
                    String optString7 = optJSONObject11 != null ? optJSONObject11.optString("sha") : null;
                    if (optString7 == null) {
                        return AbstractC8195vw.s("success", str17, AbstractC1815Rl1.g("'", optString6, "' branch ka sha nahi mila."), false);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("ref", "refs/heads/".concat(t0));
                    jSONObject2.put("sha", optString7);
                    c0659Gi0.f(AbstractC1815Rl1.g("/repos/", g7, "/git/refs"), "branch ".concat(t0), jSONObject2);
                    return AbstractC8195vw.s("success", str17, AbstractC5894mj.k("' se (", AbstractC1564Pa2.p0(7, optString7), ").", AbstractC8232w42.h(g7, " pe branch '", t0, "' ban gayi, '", optString6)), true);
                }
                str = "success";
                str2 = str17;
                return AbstractC8195vw.s(str, str2, AbstractC5894mj.s("Unknown tool: ", str20), false);
            case 688993993:
                str17 = "message";
                if (str20.equals("github_create_pr")) {
                    Set set6 = C0035Ai0.c;
                    c0035Ai0.getClass();
                    String g8 = C0659Gi0.g(c0659Gi0, jSONObject);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("title", jSONObject.optString("title"));
                    jSONObject3.put("head", jSONObject.optString("head"));
                    String optString8 = jSONObject.optString("base");
                    if (AbstractC2396Xa2.p(optString8)) {
                        optString8 = C0035Ai0.h(c0659Gi0, g8);
                    }
                    jSONObject3.put("base", optString8);
                    String optString9 = jSONObject.optString("body");
                    if (!(!AbstractC2396Xa2.p(optString9))) {
                        optString9 = null;
                    }
                    if (optString9 != null) {
                        jSONObject3.put("body", optString9);
                    }
                    if (jSONObject.optBoolean("draft", false)) {
                        jSONObject3.put("draft", true);
                    }
                    JSONObject f = c0659Gi0.f(AbstractC1815Rl1.g("/repos/", g8, "/pulls"), g8 + " ka pull request", jSONObject3);
                    return AbstractC8195vw.s("success", str17, AbstractC5894mj.k(jSONObject3.optString("base"), "\n", f.optString("html_url"), AbstractC8195vw.l("Pull request #", f.optInt("number"), " khul gaya — ", jSONObject3.optString("head"), str23)), true);
                }
                str = "success";
                str2 = str17;
                return AbstractC8195vw.s(str, str2, AbstractC5894mj.s("Unknown tool: ", str20), false);
            case 697990602:
                str17 = "message";
                if (str20.equals("github_create_gist")) {
                    Set set7 = C0035Ai0.c;
                    c0035Ai0.getClass();
                    String optString10 = jSONObject.optString(str21);
                    if (AbstractC2396Xa2.p(optString10)) {
                        optString10 = "maya.txt";
                    }
                    JSONObject jSONObject4 = new JSONObject();
                    String optString11 = jSONObject.optString("description");
                    if (AbstractC2396Xa2.p(optString11)) {
                        optString11 = "Maya se bheja gaya";
                    }
                    jSONObject4.put("description", optString11);
                    jSONObject4.put("public", jSONObject.optBoolean("public", false));
                    jSONObject4.put("files", new JSONObject().put(optString10, new JSONObject().put("content", jSONObject.optString("content"))));
                    return AbstractC8195vw.s("success", str17, AbstractC3830eU.k("Gist ban gaya (", jSONObject4.optBoolean("public") ? "public" : "secret", "):\n", c0659Gi0.f("/gists", "gist", jSONObject4).optString("html_url")), true);
                }
                str = "success";
                str2 = str17;
                return AbstractC8195vw.s(str, str2, AbstractC5894mj.s("Unknown tool: ", str20), false);
            case 1995081797:
                if (str20.equals("github_merge_pr")) {
                    Set set8 = C0035Ai0.c;
                    c0035Ai0.getClass();
                    String g9 = C0659Gi0.g(c0659Gi0, jSONObject);
                    int optInt3 = jSONObject.optInt("number");
                    String optString12 = jSONObject.optString("method");
                    if (AbstractC2396Xa2.p(optString12)) {
                        optString12 = "squash";
                    }
                    String lowerCase = optString12.toLowerCase(Locale.ROOT);
                    if (!C0035Ai0.c.contains(lowerCase)) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Merge method '", lowerCase, "' hota hi nahi — merge, squash ya rebase bolo."), false);
                    }
                    String str32 = "github-merge:" + g9 + "#" + optInt3;
                    JSONObject d2 = C0659Gi0.d(c0659Gi0, "/repos/" + g9 + "/pulls/" + optInt3, g9 + "#" + optInt3);
                    if (d2.optBoolean("merged")) {
                        return AbstractC8195vw.s("success", "message", IB0.g(optInt3, g9, "#", " pehle se merge ho chuka hai."), false);
                    }
                    if (!TX2.b(d2.optString("state"), "open")) {
                        return AbstractC8195vw.s("success", "message", IB0.g(optInt3, g9, "#", " band hai, merge nahi ho sakta."), false);
                    }
                    if (!d2.isNull("mergeable") && !d2.optBoolean("mergeable")) {
                        return AbstractC8195vw.s("success", "message", IB0.g(optInt3, g9, "#", " me conflict hai — pehle resolve karna padega, tabhi merge hoga."), false);
                    }
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(AbstractC8195vw.i("#", optInt3, str26, d2.optString("title"), str27));
                    JSONObject optJSONObject12 = d2.optJSONObject("head");
                    if (optJSONObject12 != null) {
                        str19 = optJSONObject12.optString("ref");
                        str18 = "head";
                    } else {
                        str18 = "head";
                        str19 = null;
                    }
                    sb5.append(str19 + " se ");
                    JSONObject optJSONObject13 = d2.optJSONObject("base");
                    sb5.append((optJSONObject13 != null ? optJSONObject13.optString("ref") : null) + " me, ");
                    sb5.append(d2.optInt("commits") + " commits, " + d2.optInt("changed_files") + " files, ");
                    StringBuilder p = AbstractC5894mj.p(d2.optInt("additions"), d2.optInt(str24), "+", " -", str25);
                    p.append(lowerCase);
                    sb5.append(p.toString());
                    String sb6 = sb5.toString();
                    if (!jSONObject.optBoolean("confirmed", false) || !JT1.b(str32, sb6)) {
                        JT1.e(JT1.a, str32, sb6);
                        JSONObject optJSONObject14 = d2.optJSONObject(str18);
                        String g10 = C0035Ai0.g(c0659Gi0, g9, optJSONObject14 != null ? optJSONObject14.optString("sha") : null);
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("CONFIRM_REQUIRED — ye merge hone wala hai:\n", sb6, g10 != null ? "\n".concat(g10) : "", "\n\nUser ko ye padh ke sunao aur haan-na poochho. Haan bole tabhi github_merge_pr ko confirmed=true ke saath dobara call karo."), false);
                    }
                    JSONObject k = AT0.k("merge_method", lowerCase);
                    k.put("commit_title", IB0.g(optInt3, d2.optString("title"), " (#", str22));
                    JSONObject jSONObject5 = new JSONObject(C0659Gi0.b(c0659Gi0.a.g("PUT", "/repos/" + g9 + "/pulls/" + optInt3 + "/merge", k.toString()), IB0.g(optInt3, g9, "#", " merge")));
                    String optString13 = jSONObject5.optString("sha");
                    if (optString13 != null && (!AbstractC2396Xa2.p(optString13)) && !optString13.equals("null")) {
                        r42 = optString13;
                    }
                    String p03 = AbstractC1564Pa2.p0(7, r42 == null ? "" : r42);
                    String optString14 = jSONObject5.optString("message");
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(g9);
                    sb7.append("#");
                    sb7.append(optInt3);
                    sb7.append(" merge ho gaya (");
                    sb7.append(p03);
                    return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb7, ") — ", optString14), true);
                }
                break;
            default:
                str = "success";
                str2 = "message";
                return AbstractC8195vw.s(str, str2, AbstractC5894mj.s("Unknown tool: ", str20), false);
        }
    }
}
