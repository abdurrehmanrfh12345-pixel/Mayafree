package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ei0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0451Ei0 extends AbstractC1075Ki0 {
    public static final List d = TK.m("app/build.gradle", "build.gradle", "build.gradle.kts", "package.json", "pyproject.toml", "requirements.txt", "Cargo.toml", "go.mod", "pom.xml", "composer.json", "Gemfile");
    public static final List e = TK.m("node_modules/", "/build/", ".gradle/", "vendor/", "dist/", ".git/", "__pycache__/", ".idea/", "Pods/", "target/debug/", "target/release/");
    public final C9114zb2 b;
    public final List c;

    public C0451Ei0(Context context, C9114zb2 c9114zb2) {
        super(context);
        this.b = c9114zb2;
        this.c = TK.m("github_repo_overview", "github_explain_repo", "github_browse_tree", "github_recent_commits", "github_read_commit", "github_compare_branches", "github_list_branches", "github_find_repo");
    }

    public static String e(C0659Gi0 c0659Gi0, String str) {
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

    /* JADX WARN: Removed duplicated region for block: B:25:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String g(C0659Gi0 c0659Gi0, String str, boolean z) {
        Object rk1;
        String R;
        String i;
        Object rk12;
        Object rk13;
        JSONObject d2 = C0659Gi0.d(c0659Gi0, "/repos/" + str, str);
        String optString = d2.optString("default_branch");
        if (AbstractC2396Xa2.p(optString)) {
            optString = "main";
        }
        String str2 = optString;
        StringBuilder sb = new StringBuilder();
        sb.append("Repo: " + d2.optString("full_name"));
        String s = C0555Fi0.s("description", d2);
        if (s != null) {
            sb.append("\nDescription: ".concat(s));
        }
        sb.append("\nVisibility: ".concat(d2.optBoolean("private") ? "private" : "public"));
        String s2 = C0555Fi0.s("language", d2);
        if (s2 != null) {
            sb.append("\nMain language: ".concat(s2));
        }
        sb.append("\nDefault branch: ".concat(str2));
        sb.append(AbstractC6454oy.e(d2.optInt("size"), d2.optInt("stargazers_count"), "\nSize: ", " KB, ", " stars, "));
        sb.append(d2.optInt("open_issues_count") + " open issues");
        sb.append("\nLast push: " + C0555Fi0.e(C0555Fi0.s("pushed_at", d2)));
        String s3 = C0555Fi0.s("homepage", d2);
        if (s3 != null) {
            sb.append("\nHomepage: ".concat(s3));
        }
        try {
            rk1 = C0659Gi0.d(c0659Gi0, "/repos/" + str + "/languages", str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject != null) {
            List m = XT1.m(XT1.d(jSONObject.keys()));
            if (!m.isEmpty()) {
                Iterator it = m.iterator();
                long j = 0;
                while (it.hasNext()) {
                    j += jSONObject.optLong((String) it.next());
                }
                R = SK.R(SK.l0(SK.k0(m, new C6398ok(2, jSONObject)), 5), ", ", null, null, new C1537Ou(jSONObject, BU2.f(j, 1L), 3), 30);
                if (R != null) {
                    sb.append("\nLanguages: ".concat(R));
                }
                i = i(c0659Gi0, str, str2, "", z, !z ? 160 : 40);
                if (!AbstractC2396Xa2.p(i)) {
                    sb.append("\n\n" + (z ? "File tree" : "Top level") + ":\n" + i);
                }
                if (z) {
                    try {
                        rk12 = C0659Gi0.h(c0659Gi0, "/repos/" + str + "/readme", str);
                    } catch (Throwable th2) {
                        rk12 = new RK1(th2);
                    }
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    String str3 = (String) rk12;
                    if (str3 != null) {
                        if (str3.length() > 3000) {
                            String p0 = AbstractC1564Pa2.p0(3000, str3);
                            int P = AbstractC1564Pa2.P(p0, '\n', 0, 6);
                            if (P > 1500) {
                                p0 = AbstractC1564Pa2.p0(P, p0);
                            }
                            str3 = AbstractC3830eU.j(p0, "\n", "…(aur bhi hai)");
                        }
                        sb.append("\n\nREADME:\n" + str3);
                    }
                    Iterator it2 = d.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        String str4 = (String) it2.next();
                        try {
                            C5744m71 c5744m71 = C8890yi0.b;
                            rk13 = C0659Gi0.h(c0659Gi0, "/repos/" + str + "/contents/" + q13.s(str4) + "?ref=" + q13.r(str2), str4);
                        } catch (Throwable th3) {
                            rk13 = new RK1(th3);
                        }
                        if (rk13 instanceof RK1) {
                            rk13 = null;
                        }
                        String str5 = (String) rk13;
                        if (str5 != null) {
                            if (str5.length() > 900) {
                                String p02 = AbstractC1564Pa2.p0(900, str5);
                                int P2 = AbstractC1564Pa2.P(p02, '\n', 0, 6);
                                if (P2 > 450) {
                                    p02 = AbstractC1564Pa2.p0(P2, p02);
                                }
                                str5 = AbstractC3830eU.j(p02, "\n", "…(aur bhi hai)");
                            }
                            sb.append("\n\n" + str4 + ":\n" + str5);
                        }
                    }
                }
                return sb.toString();
            }
        }
        R = null;
        if (R != null) {
        }
        i = i(c0659Gi0, str, str2, "", z, !z ? 160 : 40);
        if (!AbstractC2396Xa2.p(i)) {
        }
        if (z) {
        }
        return sb.toString();
    }

    public static String h(long j) {
        String str;
        if (j < 1024) {
            str = " B";
        } else {
            j /= 1024;
            str = " KB";
        }
        return AbstractC5894mj.g(j, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0196, code lost:
    
        if (defpackage.AbstractC2396Xa2.u(r0, r1.concat("/"), false) != false) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String i(C0659Gi0 c0659Gi0, String str, String str2, String str3, boolean z, int i) {
        Object rk1;
        JSONArray optJSONArray;
        JSONArray jSONArray;
        int i2;
        String str4;
        int i3;
        String concat;
        Object rk12;
        int i4;
        if (!z) {
            if (AbstractC2396Xa2.p(str3)) {
                concat = "";
            } else {
                C5744m71 c5744m71 = C8890yi0.b;
                concat = "/".concat(q13.s(str3));
            }
            try {
                C5744m71 c5744m712 = C8890yi0.b;
                rk12 = C0659Gi0.a(c0659Gi0, "/repos/" + str + "/contents" + concat + "?ref=" + q13.r(str2), str + "/" + str3);
            } catch (Throwable th) {
                rk12 = new RK1(th);
            }
            JSONArray jSONArray2 = (JSONArray) (rk12 instanceof RK1 ? null : rk12);
            if (jSONArray2 == null) {
                return "";
            }
            ArrayList arrayList = new ArrayList(i);
            int length = jSONArray2.length();
            int i5 = 0;
            int i6 = 0;
            while (i5 < length) {
                JSONObject optJSONObject = jSONArray2.optJSONObject(i5);
                if (optJSONObject != null) {
                    if (arrayList.size() < i) {
                        boolean b = TX2.b(optJSONObject.optString("type"), "dir");
                        String optString = optJSONObject.optString("name");
                        arrayList.add(b ? AbstractC5894mj.j(optString, "/") : AbstractC2628Zg2.l(optString, "  (", h(optJSONObject.optLong("size")), ")"));
                    } else {
                        i4 = 1;
                        i6++;
                        i5 += i4;
                    }
                }
                i4 = 1;
                i5 += i4;
            }
            return AbstractC5894mj.j(SK.R(SK.k0(arrayList, AbstractC6467p03.a(C0551Fh0.R, C0551Fh0.S)), "\n", null, null, null, 62), i6 > 0 ? AbstractC5894mj.i("\n…(aur ", i6, ")") : "");
        }
        try {
            rk1 = C0659Gi0.d(c0659Gi0, "/repos/" + str + ("/git/trees/" + str2 + "?recursive=1"), str);
        } catch (Throwable th2) {
            rk1 = new RK1(th2);
        }
        JSONObject jSONObject = (JSONObject) (rk1 instanceof RK1 ? null : rk1);
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("tree")) == null) {
            return "";
        }
        String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str3).toString(), '/');
        ArrayList arrayList2 = new ArrayList(i);
        int length2 = optJSONArray.length();
        int i7 = 0;
        int i8 = 0;
        while (i7 < length2) {
            JSONObject optJSONObject2 = optJSONArray.optJSONObject(i7);
            if (optJSONObject2 == null) {
                jSONArray = optJSONArray;
                str4 = t0;
                i2 = length2;
            } else {
                jSONArray = optJSONArray;
                i2 = length2;
                if (TX2.b(optJSONObject2.optString("type"), "blob")) {
                    String optString2 = optJSONObject2.optString("path");
                    if (t0.length() > 0) {
                        str4 = t0;
                    } else {
                        str4 = t0;
                    }
                    List list = e;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Iterator it2 = it;
                            if (AbstractC1564Pa2.x(optString2, (String) it.next(), false)) {
                                break;
                            }
                            it = it2;
                        }
                    }
                    if (arrayList2.size() < i) {
                        arrayList2.add(optString2 + "  (" + h(optJSONObject2.optLong("size")) + ")");
                        i3 = 1;
                        i7 += i3;
                        optJSONArray = jSONArray;
                        length2 = i2;
                        t0 = str4;
                    } else {
                        i3 = 1;
                        i8++;
                        i7 += i3;
                        optJSONArray = jSONArray;
                        length2 = i2;
                        t0 = str4;
                    }
                } else {
                    str4 = t0;
                }
            }
            i3 = 1;
            i7 += i3;
            optJSONArray = jSONArray;
            length2 = i2;
            t0 = str4;
        }
        if (jSONObject.optBoolean("truncated")) {
            i8++;
        }
        return AbstractC5894mj.j(SK.R(arrayList2, "\n", null, null, null, 62), i8 > 0 ? AbstractC5894mj.i("\n…(aur ", i8, " file)") : "");
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("github_repo_overview"), C0573Fm2.a("github_explain_repo"), C0573Fm2.a("github_browse_tree"), C0573Fm2.a("github_recent_commits"), C0573Fm2.a("github_read_commit"), C0573Fm2.a("github_compare_branches"), C0573Fm2.a("github_list_branches"), C0573Fm2.a("github_find_repo"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        return TX2.b(str, "github_explain_repo") ? f(jSONObject, cs) : d(new C0139Bi0(str, this, jSONObject, null), cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(JSONObject jSONObject, CS cs) {
        C0243Ci0 c0243Ci0;
        int i;
        C0451Ei0 c0451Ei0;
        String str;
        JSONObject jSONObject2;
        String str2;
        if (cs instanceof C0243Ci0) {
            c0243Ci0 = (C0243Ci0) cs;
            int i2 = c0243Ci0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0243Ci0.U = i2 - Integer.MIN_VALUE;
                Object obj = c0243Ci0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0243Ci0.U;
                if (i != 0) {
                    LX2.c(obj);
                    String optString = jSONObject.optString("focus");
                    C0347Di0 c0347Di0 = new C0347Di0(jSONObject, this, null);
                    c0243Ci0.Q = this;
                    c0243Ci0.R = optString;
                    c0243Ci0.U = 1;
                    Object d2 = d(c0347Di0, c0243Ci0);
                    if (d2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0451Ei0 = this;
                    obj = d2;
                    str = optString;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str2 = (String) c0243Ci0.Q;
                        LX2.c(obj);
                        String str3 = (String) obj;
                        return str3 != null ? AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Sub-agent ne jawab nahi diya, to raw jaankari le lo — main khud samjha deti hoon:\n\n", str2), true) : AbstractC8195vw.s("success", "message", AbstractC1564Pa2.s0(str3).toString(), true);
                    }
                    str = c0243Ci0.R;
                    c0451Ei0 = (C0451Ei0) c0243Ci0.Q;
                    LX2.c(obj);
                }
                jSONObject2 = (JSONObject) obj;
                if (jSONObject2.optBoolean("success")) {
                    return jSONObject2;
                }
                String optString2 = jSONObject2.optString("message");
                C9114zb2 c9114zb2 = c0451Ei0.b;
                if (c9114zb2 == null || !c9114zb2.l()) {
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Sub-agent chain abhi available nahi hai, isliye maine sirf padha hai — ye raha, apne shabdon me samjha do:\n\n", optString2), true);
                }
                String h = AbstractC1668Qa2.h("\n            You explain unfamiliar code repositories to a developer who is LISTENING, not\n            reading. Your answer is going to be spoken aloud by a voice assistant.\n\n            Write in Hinglish (Latin script only — never Devanagari), the way an Indian\n            developer explains a codebase to a colleague. Technical terms stay in English.\n\n            Structure, at most 200 words total:\n            - One line: what this project IS.\n            - Stack and how it runs.\n            - The layout: which folders matter and what lives in each.\n            - Where to start reading, naming a real file from the tree.\n            " + (AbstractC2396Xa2.p(str) ? "" : "- Then answer this specifically: ".concat(str)) + "\n\n            Rules:\n            - Use ONLY what is given below. If something is not in there, say you would\n              need to read that file rather than guessing at it.\n            - No bullet characters, no markdown, no headings — this is speech.\n            - No greeting, no sign-off.\n        ");
                c0243Ci0.Q = optString2;
                c0243Ci0.R = null;
                c0243Ci0.U = 2;
                Object q = C9114zb2.q(c0451Ei0.b, h, optString2, c0243Ci0);
                if (q == enumC7579tT) {
                    return enumC7579tT;
                }
                obj = q;
                str2 = optString2;
                String str32 = (String) obj;
                if (str32 != null) {
                }
            }
        }
        c0243Ci0 = new C0243Ci0(this, cs);
        Object obj2 = c0243Ci0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0243Ci0.U;
        if (i != 0) {
        }
        jSONObject2 = (JSONObject) obj2;
        if (jSONObject2.optBoolean("success")) {
        }
    }
}
