package defpackage;

import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Li0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1179Li0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C1282Mi0 T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1179Li0(String str, C1282Mi0 c1282Mi0, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = c1282Mi0;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1179Li0) r((CS) obj2, (C0659Gi0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1179Li0 c1179Li0 = new C1179Li0(this.S, this.T, this.U, cs);
        c1179Li0.R = obj;
        return c1179Li0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x07ff, code lost:
    
        if (defpackage.AbstractC1564Pa2.x(r13.toLowerCase(java.util.Locale.ROOT), r1, false) != false) goto L262;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0065. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0888  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x08a5  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        String str2;
        String optString;
        Object rk1;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        JSONArray jSONArray;
        String str11;
        String str12;
        int i;
        String str13;
        String str14;
        List list;
        C8890yi0 c8890yi0;
        ArrayList arrayList;
        String str15;
        int i2;
        Iterator it;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        JSONArray jSONArray2;
        int i3;
        Object obj2;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONArray jSONArray3;
        int i4;
        String str22;
        String str23;
        String str24;
        JSONObject optJSONObject3;
        String str25 = "title";
        String str26 = "message";
        LX2.c(obj);
        C0659Gi0 c0659Gi0 = (C0659Gi0) this.R;
        String str27 = this.S;
        int hashCode = str27.hashCode();
        String str28 = "\n";
        String str29 = "full_name";
        String str30 = "/";
        String str31 = "path";
        String str32 = "number";
        JSONObject jSONObject = this.U;
        C1282Mi0 c1282Mi0 = this.T;
        switch (hashCode) {
            case -2122094664:
                str = "message";
                str2 = "success";
                if (str27.equals("github_write_file")) {
                    c1282Mi0.getClass();
                    String g = C0659Gi0.g(c0659Gi0, jSONObject);
                    String optString2 = jSONObject.optString(str31);
                    String optString3 = jSONObject.optString("branch");
                    String optString4 = jSONObject.optString("content");
                    if (AbstractC2396Xa2.p(optString2)) {
                        JSONObject s = AbstractC8195vw.s(str2, str, "File ka path batao — kaunsi file likhni hai?", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s;
                        }
                        s.put("_reason", "needs_input");
                        return s;
                    }
                    JSONObject e = C0659Gi0.e(c0659Gi0, C1282Mi0.g(g, optString2, optString3));
                    String str33 = (e == null || (optString = e.optString("sha")) == null || !(AbstractC2396Xa2.p(optString) ^ true) || optString.equals("null")) ? null : optString;
                    if (optString4.length() != 0 || str33 == null) {
                        String optString5 = jSONObject.optString(str);
                        if (AbstractC2396Xa2.p(optString5)) {
                            optString5 = AbstractC1815Rl1.g(str33 == null ? "Add " : "Update ", optString2, " via Maya");
                        }
                        return AbstractC8195vw.s(str2, str, AbstractC6454oy.g(AbstractC8232w42.h(g, str30, optString2, " ", str33 == null ? "ban gayi" : "update ho gayi"), " — ", C1282Mi0.f(C1282Mi0.e(c0659Gi0, g, optString2, optString4, str33, optString3, optString5))), true);
                    }
                    JSONObject s2 = AbstractC8195vw.s(str2, str, AT0.i("'", g, str30, optString2, "' pehle se hai aur call me 'content' khaali aaya — isko khaali karke overwrite nahi karungi. Poora naya content bhejo (multi-line ho to run_tool me text_arg='content' + text), ya thoda badalna ho to github_edit_file."), false);
                    if (AbstractC2396Xa2.p("needs_input")) {
                        return s2;
                    }
                    s2.put("_reason", "needs_input");
                    return s2;
                }
                return AbstractC8195vw.s(str2, str, "Unknown tool: ".concat(str27), false);
            case -1775809227:
                str = "message";
                str2 = "success";
                if (str27.equals("github_edit_file")) {
                    c1282Mi0.getClass();
                    String g2 = C0659Gi0.g(c0659Gi0, jSONObject);
                    String optString6 = jSONObject.optString("path");
                    String optString7 = jSONObject.optString("branch");
                    String j = AbstractC3830eU.j(g2, "/", optString6);
                    JSONObject e2 = C0659Gi0.e(c0659Gi0, C1282Mi0.g(g2, optString6, optString7));
                    if (e2 == null) {
                        return AbstractC8195vw.s(str2, str, AbstractC1815Rl1.g("'", j, "' abhi hai hi nahi — edit kis cheez me karun? Nayi file banani hai to github_write_file use karo."), false);
                    }
                    String optString8 = e2.optString("sha");
                    String str34 = (optString8 == null || !(AbstractC2396Xa2.p(optString8) ^ true) || optString8.equals("null")) ? null : optString8;
                    String optString9 = e2.optString("content");
                    if (optString9 == null) {
                        optString9 = "";
                    }
                    if (AbstractC2396Xa2.p(optString9)) {
                        str3 = null;
                    } else {
                        try {
                            rk1 = new String(Base64.getMimeDecoder().decode(optString9), GC.a);
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        str3 = (String) rk1;
                    }
                    if (str3 == null) {
                        return AbstractC8195vw.s(str2, str, AbstractC1815Rl1.g("'", j, "' padhi nahi ja rahi — binary ya bahut badi ho sakti hai."), false);
                    }
                    PN2 e3 = C7562tO2.e(str3, jSONObject.optString("old_text"), jSONObject.optString("new_text"), jSONObject.optBoolean("replace_all", false));
                    if (e3 instanceof C8972z20) {
                        return AbstractC8195vw.s(str2, str, AbstractC1815Rl1.g("Jo text tumne diya wo '", optString6, "' me mila hi nahi — file dobara padho aur bilkul waise hi quote karo jaise likha hai (spacing samet)."), false);
                    }
                    if (e3 instanceof C8472x20) {
                        return AbstractC8195vw.s(str2, str, AbstractC5894mj.m(AbstractC8232w42.g("Ye snippet '", optString6, "' me "), ((C8472x20) e3).c, " jagah hai, isliye maine kuch nahi badla — galat jagah badal deti to pata bhi nahi chalta. Aage-peeche ki do line aur quote karo, ya replace_all=true bolo."), false);
                    }
                    if (e3 instanceof A20) {
                        return AbstractC8195vw.s(str2, str, "old_text aur new_text bilkul same hain — badalne ko kuch hai hi nahi.", false);
                    }
                    if (!(e3 instanceof C8722y20)) {
                        throw new RuntimeException();
                    }
                    C8722y20 c8722y20 = (C8722y20) e3;
                    String optString10 = jSONObject.optString(str);
                    JSONObject e4 = C1282Mi0.e(c0659Gi0, g2, optString6, c8722y20.c, str34, optString7, AbstractC2396Xa2.p(optString10) ? AbstractC1815Rl1.g("Update ", optString6, " via Maya") : optString10);
                    int C = AbstractC8195vw.C(c8722y20.f);
                    if (C == 0) {
                        str4 = "";
                    } else if (C == 1) {
                        str4 = " (spacing thodi alag thi, file ke hisaab se adjust kar di)";
                    } else {
                        if (C != 2) {
                            throw new RuntimeException();
                        }
                        str4 = " (tumhare snippet me newline escape ho gaye the, maine theek kiye)";
                    }
                    int i5 = c8722y20.d;
                    String i6 = i5 > 1 ? AbstractC5894mj.i(", ", i5, " jagah") : "";
                    String f = C1282Mi0.f(e4);
                    List e0 = AbstractC1564Pa2.e0(AbstractC2396Xa2.s(c8722y20.c, "\r\n", str28, false), new String[]{str28});
                    int i7 = c8722y20.e;
                    int i8 = i7 - 3;
                    int i9 = i8 < 0 ? 0 : i8;
                    int i10 = i7 + 1;
                    int size = e0.size() - 1;
                    if (i10 > size) {
                        i10 = size;
                    }
                    String R = i9 > i10 ? "" : SK.R(new C8704xy0(i9, i10, 1), "\n", null, null, new C1457Oa(12, e0), 30);
                    StringBuilder sb = new StringBuilder();
                    sb.append(j);
                    sb.append(" me line ");
                    sb.append(i7);
                    sb.append(" pe badlaav ho gaya");
                    sb.append(i6);
                    AbstractC3637di0.o(sb, str4, " — ", f, "\n\n");
                    sb.append(R);
                    return AbstractC8195vw.s(str2, str, sb.toString(), true);
                }
                return AbstractC8195vw.s(str2, str, "Unknown tool: ".concat(str27), false);
            case -1652335924:
                if (!str27.equals("github_read_issue")) {
                    str2 = "success";
                    str = "message";
                    return AbstractC8195vw.s(str2, str, "Unknown tool: ".concat(str27), false);
                }
                c1282Mi0.getClass();
                String g3 = C0659Gi0.g(c0659Gi0, jSONObject);
                int optInt = jSONObject.optInt("number");
                JSONObject d = C0659Gi0.d(c0659Gi0, "/repos/" + g3 + "/issues/" + optInt, g3 + "#" + optInt);
                String h = C1282Mi0.h(d);
                StringBuilder sb2 = new StringBuilder();
                String optString11 = d.optString("title");
                String optString12 = d.optString("state");
                StringBuilder l = AbstractC8195vw.l("#", optInt, " ", optString11, " (");
                l.append(optString12);
                l.append(")");
                sb2.append(l.toString());
                if (!AbstractC2396Xa2.p(h)) {
                    sb2.append("\nLabels: ".concat(h));
                }
                String str35 = "user";
                C0555Fi0.s("user", d);
                sb2.append(str28.concat(""));
                JSONObject optJSONObject4 = d.optJSONObject("user");
                if (optJSONObject4 != null) {
                    str6 = optJSONObject4.optString("login");
                    str5 = " (";
                } else {
                    str5 = " (";
                    str6 = null;
                }
                String str36 = " ";
                String str37 = str28;
                String str38 = "created_at";
                sb2.append("Khola: " + str6 + " — " + C0555Fi0.e(C0555Fi0.s("created_at", d)));
                String s3 = C0555Fi0.s("body", d);
                if (s3 != null) {
                    sb2.append("\n\n" + C0555Fi0.f(s3, 1800, "…(aur bhi hai)"));
                }
                if (d.optInt("comments") > 0) {
                    JSONArray a = C0659Gi0.a(c0659Gi0, AbstractC8195vw.j("/repos/", g3, "/issues/", optInt, "/comments?per_page=10"), IB0.g(optInt, g3, "#", " comments"));
                    sb2.append("\n\nBaat-cheet:");
                    int length = a.length();
                    int i11 = 0;
                    while (i11 < length) {
                        JSONObject optJSONObject5 = a.optJSONObject(i11);
                        if (optJSONObject5 == null) {
                            str9 = str37;
                            str7 = str38;
                            str10 = str36;
                            i = 1;
                            jSONArray = a;
                            str11 = str35;
                            str12 = str5;
                        } else {
                            JSONObject optJSONObject6 = optJSONObject5.optJSONObject(str35);
                            if (optJSONObject6 != null) {
                                str8 = optJSONObject6.optString("login");
                                str7 = str38;
                            } else {
                                str7 = str38;
                                str8 = null;
                            }
                            String e5 = C0555Fi0.e(C0555Fi0.s(str7, optJSONObject5));
                            str9 = str37;
                            str10 = str36;
                            String f2 = C0555Fi0.f(AbstractC2396Xa2.s(optJSONObject5.optString("body"), str9, str10, false), 300, "…(aur bhi hai)");
                            jSONArray = a;
                            str11 = str35;
                            str12 = str5;
                            StringBuilder o = AbstractC8195vw.o("\n— ", str8, str12, e5, "): ");
                            o.append(f2);
                            sb2.append(o.toString());
                            i = 1;
                        }
                        i11 += i;
                        str5 = str12;
                        str36 = str10;
                        a = jSONArray;
                        str35 = str11;
                        str38 = str7;
                        str37 = str9;
                    }
                }
                sb2.append(str37 + d.optString("html_url"));
                String sb3 = sb2.toString();
                if (sb3.length() > 4000) {
                    String p0 = AbstractC1564Pa2.p0(4000, sb3);
                    int P = AbstractC1564Pa2.P(p0, '\n', 0, 6);
                    if (P > 2000) {
                        p0 = AbstractC1564Pa2.p0(P, p0);
                    }
                    sb3 = p0.concat("\n…(aur bhi hai)");
                }
                return AbstractC8195vw.s("success", "message", sb3, true);
            case -1023231703:
                if (str27.equals("github_read_file")) {
                    c1282Mi0.getClass();
                    String g4 = C0659Gi0.g(c0659Gi0, jSONObject);
                    String optString13 = jSONObject.optString(str31);
                    String optString14 = jSONObject.optString("ref");
                    String j2 = AbstractC3830eU.j(g4, str30, optString13);
                    String h2 = C0659Gi0.h(c0659Gi0, C1282Mi0.g(g4, optString13, optString14), j2);
                    for (int i12 = 0; i12 < h2.length(); i12++) {
                        if (h2.charAt(i12) == 0) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString13, "' binary file lag rahi hai — text nahi hai."), false);
                        }
                    }
                    List e02 = AbstractC1564Pa2.e0(AbstractC2396Xa2.s(h2, "\r\n", str28, false), new String[]{str28});
                    int optInt2 = jSONObject.optInt("from_line", 1);
                    if (optInt2 < 1) {
                        optInt2 = 1;
                    }
                    int l2 = (BU2.l(jSONObject.optInt("max_lines", 400), 1, 900) + optInt2) - 1;
                    int size2 = e02.size();
                    if (l2 > size2) {
                        l2 = size2;
                    }
                    if (optInt2 > e02.size()) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.m(AbstractC5894mj.q("'", e02.size(), optString13, "' me sirf ", " line hain, line "), optInt2, " hai hi nahi."), false);
                    }
                    String R2 = SK.R(new C8704xy0(optInt2, l2, 1), "\n", null, null, new C1457Oa(13, e02), 30);
                    String concat = AbstractC2396Xa2.p(optString14) ^ true ? " @".concat(optString14) : "";
                    String str39 = j2 + concat + " — " + e02.size() + " lines";
                    if (l2 < e02.size()) {
                        int i13 = l2 + 1;
                        str13 = AbstractC5894mj.m(AbstractC5894mj.p(i13, e02.size(), "\n…(line ", " se ", " tak baaki hai — from_line="), i13, " bolo)");
                    } else {
                        str13 = "";
                    }
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(str39);
                    sb4.append(", dikha rahi hoon ");
                    sb4.append(optInt2);
                    sb4.append("-");
                    sb4.append(l2);
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(":\n\n", R2, str13, sb4), true);
                }
                str = "message";
                str2 = "success";
                return AbstractC8195vw.s(str2, str, "Unknown tool: ".concat(str27), false);
            case -779241924:
                if (str27.equals("github_list_repos")) {
                    c1282Mi0.getClass();
                    String lowerCase = AbstractC1564Pa2.s0(jSONObject.optString("query")).toString().toLowerCase(Locale.ROOT);
                    int l3 = BU2.l(jSONObject.optInt("limit", 20), 1, 60);
                    c0659Gi0.getClass();
                    ArrayList arrayList2 = new ArrayList(2);
                    C8890yi0 c8890yi02 = c0659Gi0.a;
                    c8890yi02.getClass();
                    C4640hi0 e6 = C8890yi0.e("/user/repos?sort=pushed&per_page=50&affiliation=owner,collaborator");
                    if (e6 != null) {
                        list = Collections.singletonList(e6);
                        str14 = "message";
                    } else {
                        ArrayList arrayList3 = new ArrayList(2);
                        String concat2 = AbstractC2396Xa2.u("/user/repos?sort=pushed&per_page=50&affiliation=owner,collaborator", "http", false) ? "/user/repos?sort=pushed&per_page=50&affiliation=owner,collaborator" : "https://api.github.com".concat("/user/repos?sort=pushed&per_page=50&affiliation=owner,collaborator");
                        int i14 = 0;
                        for (int i15 = 2; concat2 != null && i14 < i15; i15 = 2) {
                            OJ1 g5 = AbstractC4244g8.g(concat2);
                            g5.c = c8890yi02.d("application/vnd.github+json").f();
                            g5.b();
                            AbstractC5391ki0 a2 = C8890yi0.a(g5.a());
                            arrayList3.add(a2);
                            if (a2 instanceof C5140ji0) {
                                String str40 = ((C5140ji0) a2).b;
                                if (str40 != null) {
                                    Iterator it2 = AbstractC1564Pa2.e0(str40, new String[]{","}).iterator();
                                    while (it2.hasNext()) {
                                        String str41 = (String) it2.next();
                                        c8890yi0 = c8890yi02;
                                        if (AbstractC1564Pa2.x(str41, "rel=\"next\"", false)) {
                                            Iterator it3 = it2;
                                            arrayList = arrayList3;
                                            int K = AbstractC1564Pa2.K(str41, '<', 0, false, 6);
                                            int i16 = K + 1;
                                            str15 = str26;
                                            int K2 = AbstractC1564Pa2.K(str41, '>', i16, false, 4);
                                            if (K < 0 || K2 <= K) {
                                                it2 = it3;
                                                c8890yi02 = c8890yi0;
                                                arrayList3 = arrayList;
                                                str26 = str15;
                                            } else {
                                                concat2 = str41.substring(i16, K2);
                                                i2 = 1;
                                                i14 += i2;
                                                c8890yi02 = c8890yi0;
                                                arrayList3 = arrayList;
                                                str26 = str15;
                                            }
                                        } else {
                                            c8890yi02 = c8890yi0;
                                        }
                                    }
                                }
                                str15 = str26;
                                c8890yi0 = c8890yi02;
                                arrayList = arrayList3;
                                i2 = 1;
                                concat2 = null;
                                i14 += i2;
                                c8890yi02 = c8890yi0;
                                arrayList3 = arrayList;
                                str26 = str15;
                            }
                        }
                        str14 = str26;
                        list = arrayList3;
                    }
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList2.add(new JSONArray(C0659Gi0.b((AbstractC5391ki0) it4.next(), "repos")));
                    }
                    ArrayList arrayList4 = new ArrayList(l3);
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        JSONArray jSONArray4 = (JSONArray) it5.next();
                        int length2 = jSONArray4.length();
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length2) {
                                it = it5;
                            } else {
                                JSONObject optJSONObject7 = jSONArray4.optJSONObject(i17);
                                if (optJSONObject7 == null) {
                                    it = it5;
                                } else {
                                    String optString15 = optJSONObject7.optString(str29);
                                    if (lowerCase.length() > 0) {
                                        it = it5;
                                        break;
                                    } else {
                                        it = it5;
                                    }
                                    ArrayList arrayList5 = new ArrayList(3);
                                    arrayList5.add(optJSONObject7.optBoolean("private") ? "private" : "public");
                                    String s4 = C0555Fi0.s("language", optJSONObject7);
                                    if (s4 != null) {
                                        arrayList5.add(s4);
                                    }
                                    String e7 = C0555Fi0.e(C0555Fi0.s("pushed_at", optJSONObject7));
                                    if (!(!AbstractC2396Xa2.p(e7))) {
                                        e7 = null;
                                    }
                                    if (e7 != null) {
                                        arrayList5.add(e7);
                                    }
                                    arrayList4.add(optString15 + " (" + SK.R(arrayList5, ", ", null, null, null, 62) + ")");
                                    if (arrayList4.size() >= l3) {
                                    }
                                }
                                i17++;
                                it5 = it;
                            }
                        }
                        if (arrayList4.size() >= l3) {
                            if (arrayList4.isEmpty()) {
                                return AbstractC8195vw.s("success", str14, "Repos:\n".concat(SK.R(arrayList4, "\n", null, null, null, 62)), true);
                            }
                            return AbstractC8195vw.s("success", str14, lowerCase.length() == 0 ? "Koi repo nahi mila." : AbstractC1815Rl1.g("'", jSONObject.optString("query"), "' se koi repo match nahi hua."), false);
                        }
                        it5 = it;
                    }
                    if (arrayList4.isEmpty()) {
                    }
                }
                str = "message";
                str2 = "success";
                return AbstractC8195vw.s(str2, str, "Unknown tool: ".concat(str27), false);
            case 69712180:
                if (str27.equals("github_delete_file")) {
                    c1282Mi0.getClass();
                    String g6 = C0659Gi0.g(c0659Gi0, jSONObject);
                    String optString16 = jSONObject.optString(str31);
                    String optString17 = jSONObject.optString("branch");
                    JSONObject e8 = C0659Gi0.e(c0659Gi0, C1282Mi0.g(g6, optString16, optString17));
                    if (e8 == null) {
                        return AbstractC8195vw.s("success", "message", AT0.i("'", g6, str30, optString16, "' pehle se hi nahi hai — delete karne ko kuch nahi."), false);
                    }
                    String optString18 = e8.optString("sha");
                    if (optString18 == null || !(!AbstractC2396Xa2.p(optString18)) || optString18.equals("null")) {
                        optString18 = null;
                    }
                    if (optString18 == null) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString16, "' ka sha nahi mila — folder to nahi hai ye?"), false);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    String optString19 = jSONObject.optString("message");
                    if (AbstractC2396Xa2.p(optString19)) {
                        optString19 = AbstractC1815Rl1.g("Delete ", optString16, " via Maya");
                    }
                    jSONObject2.put("message", optString19);
                    jSONObject2.put("sha", optString18);
                    if (!AbstractC2396Xa2.p(optString17)) {
                        jSONObject2.put("branch", optString17);
                    }
                    C5744m71 c5744m71 = C8890yi0.b;
                    StringBuilder h3 = AbstractC8232w42.h(g6, str30, optString16, " delete ho gayi — ", C1282Mi0.f(new JSONObject(C0659Gi0.b(c0659Gi0.a.g("DELETE", AbstractC3830eU.k("/repos/", g6, "/contents/", q13.s(optString16)), jSONObject2.toString()), AbstractC3830eU.j(g6, str30, optString16)))));
                    h3.append(". History me abhi bhi hai, wapas chahiye to nikal sakte hain.");
                    return AbstractC8195vw.s("success", "message", h3.toString(), true);
                }
                str = "message";
                str2 = "success";
                return AbstractC8195vw.s(str2, str, "Unknown tool: ".concat(str27), false);
            case 165017266:
                if (str27.equals("github_create_issue")) {
                    c1282Mi0.getClass();
                    String g7 = C0659Gi0.g(c0659Gi0, jSONObject);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("title", jSONObject.optString("title"));
                    String optString20 = jSONObject.optString("body");
                    if (!(!AbstractC2396Xa2.p(optString20))) {
                        optString20 = null;
                    }
                    if (optString20 != null) {
                        jSONObject3.put("body", optString20);
                    }
                    String optString21 = jSONObject.optString("labels");
                    if (!(!AbstractC2396Xa2.p(optString21))) {
                        optString21 = null;
                    }
                    if (optString21 != null) {
                        JSONArray jSONArray5 = new JSONArray();
                        List e03 = AbstractC1564Pa2.e0(optString21, new String[]{","});
                        ArrayList arrayList6 = new ArrayList(UK.t(e03, 10));
                        Iterator it6 = e03.iterator();
                        while (it6.hasNext()) {
                            AbstractC8195vw.w((String) it6.next(), arrayList6);
                        }
                        ArrayList arrayList7 = new ArrayList();
                        Iterator it7 = arrayList6.iterator();
                        while (it7.hasNext()) {
                            Object next = it7.next();
                            if (((String) next).length() > 0) {
                                arrayList7.add(next);
                            }
                        }
                        Iterator it8 = arrayList7.iterator();
                        while (it8.hasNext()) {
                            jSONArray5.put((String) it8.next());
                        }
                        jSONObject3.put("labels", jSONArray5);
                    }
                    JSONObject f3 = c0659Gi0.f(AbstractC1815Rl1.g("/repos/", g7, "/issues"), g7 + " ka issue", jSONObject3);
                    return AbstractC8195vw.s("success", "message", AT0.d(f3.optInt("number"), "Issue #", " ban gaya\n", f3.optString("html_url")), true);
                }
                str = "message";
                str2 = "success";
                return AbstractC8195vw.s(str2, str, "Unknown tool: ".concat(str27), false);
            case 652216264:
                if (str27.equals("github_search_code")) {
                    c1282Mi0.getClass();
                    String optString22 = jSONObject.optString("query");
                    String optString23 = jSONObject.optString("repo");
                    String optString24 = jSONObject.optString("language");
                    if (!AbstractC2396Xa2.p(optString23)) {
                        C5744m71 c5744m712 = C8890yi0.b;
                        str16 = AbstractC5894mj.s("repo:", q13.y(optString23, c0659Gi0.b));
                    } else if (!AbstractC2396Xa2.p(c0659Gi0.b)) {
                        str16 = "user:" + c0659Gi0.b;
                    } else {
                        str16 = "";
                    }
                    List m = TK.m(optString22, str16, AbstractC2396Xa2.p(optString24) ? "" : "language:".concat(optString24));
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj3 : m) {
                        if (!AbstractC2396Xa2.p((String) obj3)) {
                            arrayList8.add(obj3);
                        }
                    }
                    String R3 = SK.R(arrayList8, " ", null, null, null, 62);
                    C5744m71 c5744m713 = C8890yi0.b;
                    String g8 = AbstractC1815Rl1.g("/search/code?q=", q13.r(R3), "&per_page=15");
                    c0659Gi0.getClass();
                    JSONObject jSONObject4 = new JSONObject(C0659Gi0.b(c0659Gi0.a.c(g8, "application/vnd.github.text-match+json"), "'" + optString22 + "'"));
                    JSONArray optJSONArray = jSONObject4.optJSONArray("items");
                    if (optJSONArray == null || optJSONArray.length() == 0) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString22, "' kahin nahi mila."), false);
                    }
                    StringBuilder sb5 = new StringBuilder(AbstractC8195vw.j("'", optString22, "' — ", jSONObject4.optInt("total_count"), " jagah mila:\n"));
                    int length3 = optJSONArray.length();
                    int i18 = 0;
                    while (i18 < length3) {
                        JSONObject optJSONObject8 = optJSONArray.optJSONObject(i18);
                        if (optJSONObject8 == null) {
                            str17 = str29;
                            jSONArray2 = optJSONArray;
                            i3 = length3;
                            str18 = str31;
                            str21 = str28;
                            str20 = str30;
                        } else {
                            JSONObject optJSONObject9 = optJSONObject8.optJSONObject("repository");
                            str17 = str29;
                            if (optJSONObject9 != null) {
                                str19 = optJSONObject9.optString(str17);
                                str18 = str31;
                            } else {
                                str18 = str31;
                                str19 = null;
                            }
                            str20 = str30;
                            str21 = str28;
                            sb5.append(str21 + AbstractC3830eU.j(str19, str20, optJSONObject8.optString(str18)));
                            JSONArray optJSONArray2 = optJSONObject8.optJSONArray("text_matches");
                            String optString25 = (optJSONArray2 == null || (optJSONObject2 = optJSONArray2.optJSONObject(0)) == null) ? null : optJSONObject2.optString("fragment");
                            if (optString25 == null) {
                                optString25 = "";
                            }
                            jSONArray2 = optJSONArray;
                            C2394Xa0 c2394Xa0 = new C2394Xa0(XT1.f(new C0893Io2(AbstractC1564Pa2.R(optString25), C0551Fh0.T), C0551Fh0.U));
                            while (true) {
                                if (c2394Xa0.hasNext()) {
                                    Object next2 = c2394Xa0.next();
                                    i3 = length3;
                                    if (AbstractC1564Pa2.x((String) next2, AbstractC1564Pa2.s0(optString22).toString(), true)) {
                                        obj2 = next2;
                                    } else {
                                        length3 = i3;
                                    }
                                } else {
                                    i3 = length3;
                                    obj2 = null;
                                }
                            }
                            String str42 = (String) obj2;
                            if (str42 == null) {
                                String optString26 = (optJSONArray2 == null || (optJSONObject = optJSONArray2.optJSONObject(0)) == null) ? null : optJSONObject.optString("fragment");
                                if (optString26 == null) {
                                    optString26 = "";
                                }
                                C0893Io2 R4 = AbstractC1564Pa2.R(optString26);
                                Iterator it9 = R4.a.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        String obj4 = AbstractC1564Pa2.s0((String) R4.b.l(it9.next())).toString();
                                        if (obj4.length() > 0) {
                                            str42 = obj4;
                                        }
                                    } else {
                                        str42 = null;
                                    }
                                }
                            }
                            if (str42 != null && !AbstractC2396Xa2.p(str42)) {
                                sb5.append("\n    ".concat(AbstractC1564Pa2.p0(140, str42)));
                            }
                        }
                        i18++;
                        optJSONArray = jSONArray2;
                        str29 = str17;
                        str30 = str20;
                        str28 = str21;
                        str31 = str18;
                        length3 = i3;
                    }
                    String sb6 = sb5.toString();
                    if (sb6.length() > 3500) {
                        String p02 = AbstractC1564Pa2.p0(3500, sb6);
                        int P2 = AbstractC1564Pa2.P(p02, '\n', 0, 6);
                        if (P2 > 1750) {
                            p02 = AbstractC1564Pa2.p0(P2, p02);
                        }
                        sb6 = p02.concat("\n…(aur bhi hai)");
                    }
                    return AbstractC8195vw.s("success", "message", sb6, true);
                }
                str = "message";
                str2 = "success";
                return AbstractC8195vw.s(str2, str, "Unknown tool: ".concat(str27), false);
            case 1368665887:
                if (str27.equals("github_list_issues")) {
                    c1282Mi0.getClass();
                    String g9 = C0659Gi0.g(c0659Gi0, jSONObject);
                    String optString27 = jSONObject.optString("state");
                    if (AbstractC2396Xa2.p(optString27)) {
                        optString27 = "open";
                    }
                    String optString28 = jSONObject.optString("label");
                    String optString29 = jSONObject.optString("assignee");
                    StringBuilder sb7 = new StringBuilder(AT0.i("/repos/", g9, "/issues?state=", optString27, "&per_page=30"));
                    if (!AbstractC2396Xa2.p(optString28)) {
                        C5744m71 c5744m714 = C8890yi0.b;
                        sb7.append("&labels=".concat(q13.r(optString28)));
                    }
                    if (!AbstractC2396Xa2.p(optString29)) {
                        C5744m71 c5744m715 = C8890yi0.b;
                        sb7.append("&assignee=".concat(q13.r(optString29)));
                    }
                    JSONArray a3 = C0659Gi0.a(c0659Gi0, sb7.toString(), g9 + " ke issues");
                    ArrayList arrayList9 = new ArrayList();
                    int length4 = a3.length();
                    int i19 = 0;
                    while (i19 < length4) {
                        JSONObject optJSONObject10 = a3.optJSONObject(i19);
                        if (optJSONObject10 == null || optJSONObject10.has("pull_request")) {
                            jSONArray3 = a3;
                            str22 = str25;
                            i4 = length4;
                            str23 = str32;
                        } else {
                            String h4 = C1282Mi0.h(optJSONObject10);
                            JSONArray optJSONArray3 = optJSONObject10.optJSONArray("assignees");
                            jSONArray3 = a3;
                            String optString30 = (optJSONArray3 == null || (optJSONObject3 = optJSONArray3.optJSONObject(0)) == null) ? null : optJSONObject3.optString("login");
                            int optInt3 = optJSONObject10.optInt(str32);
                            i4 = length4;
                            String optString31 = optJSONObject10.optString(str25);
                            if (!AbstractC2396Xa2.p(h4)) {
                                str23 = str32;
                                str22 = str25;
                                str24 = AbstractC1815Rl1.g(" [", h4, "]");
                            } else {
                                str22 = str25;
                                str23 = str32;
                                str24 = "";
                            }
                            String concat3 = (optString30 == null || AbstractC2396Xa2.p(optString30)) ? "" : " → ".concat(optString30);
                            String e9 = C0555Fi0.e(C0555Fi0.s("updated_at", optJSONObject10));
                            StringBuilder l4 = AbstractC8195vw.l("#", optInt3, " ", optString31, str24);
                            l4.append(concat3);
                            l4.append(" — ");
                            l4.append(e9);
                            arrayList9.add(l4.toString());
                        }
                        i19++;
                        a3 = jSONArray3;
                        length4 = i4;
                        str32 = str23;
                        str25 = str22;
                    }
                    if (arrayList9.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(g9, " me koi ", optString27, " issue nahi hai."), true);
                    }
                    String j3 = AbstractC3830eU.j(g9, " issues:\n", SK.R(arrayList9, "\n", null, null, null, 62));
                    if (j3.length() > 2500) {
                        String p03 = AbstractC1564Pa2.p0(2500, j3);
                        int P3 = AbstractC1564Pa2.P(p03, '\n', 0, 6);
                        if (P3 > 1250) {
                            p03 = AbstractC1564Pa2.p0(P3, p03);
                        }
                        j3 = p03.concat("\n…(aur bhi hai)");
                    }
                    return AbstractC8195vw.s("success", "message", j3, true);
                }
                str = "message";
                str2 = "success";
                return AbstractC8195vw.s(str2, str, "Unknown tool: ".concat(str27), false);
            case 1698385270:
                if (str27.equals("github_close_issue")) {
                    c1282Mi0.getClass();
                    String g10 = C0659Gi0.g(c0659Gi0, jSONObject);
                    int optInt4 = jSONObject.optInt("number");
                    boolean optBoolean = jSONObject.optBoolean("reopen", false);
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("state", optBoolean ? "open" : "closed");
                    if (!optBoolean) {
                        String optString32 = jSONObject.optString("reason");
                        if (AbstractC2396Xa2.p(optString32)) {
                            optString32 = "completed";
                        }
                        jSONObject5.put("state_reason", optString32);
                    }
                    JSONObject jSONObject6 = new JSONObject(C0659Gi0.b(c0659Gi0.a.g("PATCH", "/repos/" + g10 + "/issues/" + optInt4, jSONObject5.toString()), AbstractC4244g8.k(g10, optInt4, "#")));
                    String str43 = optBoolean ? "phir se khol diya" : "band kar diya";
                    String optString33 = jSONObject6.optString("title");
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(g10);
                    sb8.append("#");
                    sb8.append(optInt4);
                    sb8.append(" ");
                    sb8.append(optString33);
                    return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb8, " — ", str43), true);
                }
                str = "message";
                str2 = "success";
                return AbstractC8195vw.s(str2, str, "Unknown tool: ".concat(str27), false);
            case 1889033117:
                if (str27.equals("github_comment_issue")) {
                    c1282Mi0.getClass();
                    String g11 = C0659Gi0.g(c0659Gi0, jSONObject);
                    int optInt5 = jSONObject.optInt("number");
                    return AbstractC8195vw.s("success", "message", AbstractC3637di0.l(g11, optInt5, "#", " pe comment daal diya\n", c0659Gi0.f(AbstractC8195vw.j("/repos/", g11, "/issues/", optInt5, "/comments"), AbstractC4244g8.k(g11, optInt5, "#"), new JSONObject().put("body", jSONObject.optString("body"))).optString("html_url")), true);
                }
                str = "message";
                str2 = "success";
                return AbstractC8195vw.s(str2, str, "Unknown tool: ".concat(str27), false);
            default:
                str = "message";
                str2 = "success";
                return AbstractC8195vw.s(str2, str, "Unknown tool: ".concat(str27), false);
        }
    }
}
