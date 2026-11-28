package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Bi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0139Bi0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C0451Ei0 T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0139Bi0(String str, C0451Ei0 c0451Ei0, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = c0451Ei0;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0139Bi0) r((CS) obj2, (C0659Gi0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0139Bi0 c0139Bi0 = new C0139Bi0(this.S, this.T, this.U, cs);
        c0139Bi0.R = obj;
        return c0139Bi0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01fd, code lost:
    
        if (r6.equals(r7) == false) goto L49;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0064. Please report as an issue. */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        JSONArray jSONArray;
        String str2;
        String str3;
        String g;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        String str4;
        String str5;
        String str6;
        String str7;
        JSONArray jSONArray2;
        int i;
        String str8;
        String str9;
        String s;
        JSONObject optJSONObject3;
        JSONObject optJSONObject4;
        String str10;
        String sb;
        String str11;
        String str12;
        String str13;
        String sb2;
        String str14;
        Object obj2;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        int i2;
        LX2.c(obj);
        C0659Gi0 c0659Gi0 = (C0659Gi0) this.R;
        String str24 = this.S;
        int hashCode = str24.hashCode();
        String str25 = "status";
        String str26 = ": ";
        String str27 = "name";
        String str28 = " — ";
        String str29 = "commit";
        Object obj3 = "null";
        String str30 = "sha";
        String str31 = ")";
        String str32 = " -";
        JSONObject jSONObject = this.U;
        String str33 = "(+";
        C0451Ei0 c0451Ei0 = this.T;
        String str34 = "deletions";
        switch (hashCode) {
            case 24317972:
                str = "success";
                String str35 = ", ";
                if (str24.equals("github_recent_commits")) {
                    List list = C0451Ei0.d;
                    c0451Ei0.getClass();
                    String g2 = C0659Gi0.g(c0659Gi0, jSONObject);
                    String str36 = " ";
                    StringBuilder sb3 = new StringBuilder("/repos/" + g2 + "/commits?per_page=" + BU2.l(jSONObject.optInt("limit", 10), 1, 30));
                    String optString = jSONObject.optString("branch");
                    if (!(!AbstractC2396Xa2.p(optString))) {
                        optString = null;
                    }
                    if (optString != null) {
                        C5744m71 c5744m71 = C8890yi0.b;
                        sb3.append("&sha=".concat(q13.r(optString)));
                    }
                    String optString2 = jSONObject.optString("path");
                    if (!(!AbstractC2396Xa2.p(optString2))) {
                        optString2 = null;
                    }
                    if (optString2 != null) {
                        C5744m71 c5744m712 = C8890yi0.b;
                        sb3.append("&path=".concat(q13.r(optString2)));
                    }
                    String optString3 = jSONObject.optString("author");
                    if (!(!AbstractC2396Xa2.p(optString3))) {
                        optString3 = null;
                    }
                    if (optString3 != null) {
                        C5744m71 c5744m713 = C8890yi0.b;
                        sb3.append("&author=".concat(q13.r(optString3)));
                    }
                    JSONArray a = C0659Gi0.a(c0659Gi0, sb3.toString(), g2 + " ke commits");
                    if (a.length() == 0) {
                        return AbstractC8195vw.s(str, "message", AbstractC5894mj.j(g2, " pe koi commit nahi mila."), true);
                    }
                    C9204zy0 v = BU2.v(0, a.length());
                    ArrayList arrayList = new ArrayList();
                    C8954yy0 it = v.iterator();
                    while (it.P) {
                        JSONObject optJSONObject5 = a.optJSONObject(it.a());
                        if (optJSONObject5 == null) {
                            jSONArray = a;
                            str3 = str35;
                            g = null;
                            str2 = str36;
                        } else {
                            JSONObject optJSONObject6 = optJSONObject5.optJSONObject(str29);
                            String optString4 = (optJSONObject6 == null || (optJSONObject2 = optJSONObject6.optJSONObject("author")) == null) ? null : optJSONObject2.optString(str27);
                            if (optString4 == null) {
                                optString4 = "";
                            }
                            String s2 = C0555Fi0.s(str30, optJSONObject5);
                            if (s2 == null) {
                                s2 = "";
                            }
                            String p0 = AbstractC1564Pa2.p0(7, s2);
                            String optString5 = optJSONObject6 != null ? optJSONObject6.optString("message") : null;
                            if (optString5 == null) {
                                optString5 = "";
                            }
                            String str37 = (String) XT1.g(AbstractC1564Pa2.R(optString5));
                            if (str37 == null) {
                                str37 = "";
                            }
                            String obj4 = AbstractC1564Pa2.s0(str37).toString();
                            String e = C0555Fi0.e((optJSONObject6 == null || (optJSONObject = optJSONObject6.optJSONObject("author")) == null) ? null : optJSONObject.optString("date"));
                            jSONArray = a;
                            str2 = str36;
                            StringBuilder h = AbstractC8232w42.h(p0, str2, obj4, str28, optString4);
                            str3 = str35;
                            g = AbstractC6454oy.g(h, str3, e);
                        }
                        if (g != null) {
                            arrayList.add(g);
                        }
                        str36 = str2;
                        str35 = str3;
                        a = jSONArray;
                    }
                    return AbstractC8195vw.s(str, "message", AbstractC3830eU.j(g2, " ke latest commits:\n", SK.R(arrayList, "\n", null, null, null, 62)), true);
                }
                return AbstractC8195vw.s(str, "message", "Unknown tool: ".concat(str24), false);
            case 141538724:
                String str38 = "filename";
                String str39 = str31;
                String str40 = "status";
                if (!str24.equals("github_read_commit")) {
                    str = "success";
                    return AbstractC8195vw.s(str, "message", "Unknown tool: ".concat(str24), false);
                }
                List list2 = C0451Ei0.d;
                c0451Ei0.getClass();
                String g3 = C0659Gi0.g(c0659Gi0, jSONObject);
                String optString6 = jSONObject.optString(str30);
                boolean optBoolean = jSONObject.optBoolean("with_code", true);
                C5744m71 c5744m714 = C8890yi0.b;
                JSONObject d = C0659Gi0.d(c0659Gi0, AbstractC3830eU.k("/repos/", g3, "/commits/", q13.r(optString6)), "commit ".concat(optString6));
                JSONObject optJSONObject7 = d.optJSONObject(str29);
                JSONObject optJSONObject8 = d.optJSONObject("stats");
                StringBuilder sb4 = new StringBuilder();
                String s3 = C0555Fi0.s(str30, d);
                if (s3 == null) {
                    s3 = "";
                }
                String p02 = AbstractC1564Pa2.p0(7, s3);
                String optString7 = optJSONObject7 != null ? optJSONObject7.optString("message") : null;
                if (optString7 == null) {
                    optString7 = "";
                }
                String str41 = (String) XT1.g(AbstractC1564Pa2.R(optString7));
                if (str41 == null) {
                    str41 = "";
                }
                sb4.append(p02 + str28 + AbstractC1564Pa2.s0(str41).toString() + "\n");
                sb4.append(((optJSONObject7 == null || (optJSONObject4 = optJSONObject7.optJSONObject("author")) == null) ? null : optJSONObject4.optString(str27)) + ", ");
                sb4.append(C0555Fi0.e((optJSONObject7 == null || (optJSONObject3 = optJSONObject7.optJSONObject("author")) == null) ? null : optJSONObject3.optString("date")) + "\n");
                sb4.append(AbstractC6454oy.e(optJSONObject8 != null ? optJSONObject8.optInt("additions") : 0, optJSONObject8 != null ? optJSONObject8.optInt(str34) : 0, "+", str32, " "));
                JSONArray optJSONArray = d.optJSONArray("files");
                AbstractC8232w42.m("across ", optJSONArray != null ? optJSONArray.length() : 0, " files\n", sb4);
                String optString8 = optJSONObject7 != null ? optJSONObject7.optString("message") : null;
                if (optString8 == null) {
                    str5 = "";
                    str4 = str5;
                } else {
                    str4 = "";
                    str5 = optString8;
                }
                String obj5 = AbstractC1564Pa2.s0(AbstractC1564Pa2.i0(str5, "\n", str4)).toString();
                if (obj5.length() > 0) {
                    AbstractC1815Rl1.k("\n", C0555Fi0.f(obj5, 600, "…(aur bhi hai)"), "\n", sb4);
                }
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            JSONObject optJSONObject9 = optJSONArray.optJSONObject(i3);
                            if (optJSONObject9 == null) {
                                jSONArray2 = optJSONArray;
                                i = length;
                                str8 = str39;
                                str6 = str40;
                                str9 = str33;
                                str7 = str38;
                            } else {
                                str6 = str40;
                                str7 = str38;
                                jSONArray2 = optJSONArray;
                                sb4.append(AT0.i("\n", optJSONObject9.optString(str6), ": ", optJSONObject9.optString(str7), " "));
                                i = length;
                                str8 = str39;
                                str9 = str33;
                                sb4.append(AbstractC6454oy.e(optJSONObject9.optInt("additions"), optJSONObject9.optInt(str34), str9, str32, str8));
                                if (optBoolean && (s = C0555Fi0.s("patch", optJSONObject9)) != null) {
                                    sb4.append("\n" + C0555Fi0.f(s, 1200, "…(patch aur bhi hai)"));
                                }
                                if (sb4.length() > 6000) {
                                    sb4.append("\n…(baaki files chhod di, bahut badi commit hai)");
                                }
                            }
                            i3++;
                            str39 = str8;
                            str33 = str9;
                            str40 = str6;
                            str38 = str7;
                            length = i;
                            optJSONArray = jSONArray2;
                        }
                    }
                }
                return AbstractC8195vw.s("success", "message", sb4.toString(), true);
            case 303794421:
                if (str24.equals("github_list_branches")) {
                    List list3 = C0451Ei0.d;
                    c0451Ei0.getClass();
                    String g4 = C0659Gi0.g(c0659Gi0, jSONObject);
                    String e2 = C0451Ei0.e(c0659Gi0, g4);
                    JSONArray a2 = C0659Gi0.a(c0659Gi0, AbstractC1815Rl1.g("/repos/", g4, "/branches?per_page=50"), g4 + " ki branches");
                    if (a2.length() == 0) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(g4, " pe koi branch nahi mili."), false);
                    }
                    C9204zy0 v2 = BU2.v(0, a2.length());
                    ArrayList arrayList2 = new ArrayList();
                    C8954yy0 it2 = v2.iterator();
                    while (it2.P) {
                        JSONObject optJSONObject10 = a2.optJSONObject(it2.a());
                        if (optJSONObject10 == null) {
                            str10 = str27;
                            sb = null;
                        } else {
                            str10 = str27;
                            String optString9 = optJSONObject10.optString(str10);
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(optString9);
                            if (TX2.b(optString9, e2)) {
                                sb5.append("  (default)");
                            }
                            if (optJSONObject10.optBoolean("protected")) {
                                sb5.append("  (protected)");
                            }
                            sb = sb5.toString();
                        }
                        if (sb != null) {
                            arrayList2.add(sb);
                        }
                        str27 = str10;
                    }
                    return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(g4, " ki branches:\n", SK.R(arrayList2, "\n", null, null, null, 62)), true);
                }
                str = "success";
                return AbstractC8195vw.s(str, "message", "Unknown tool: ".concat(str24), false);
            case 400280023:
                if (str24.equals("github_browse_tree")) {
                    List list4 = C0451Ei0.d;
                    c0451Ei0.getClass();
                    String g5 = C0659Gi0.g(c0659Gi0, jSONObject);
                    String optString10 = jSONObject.optString("path");
                    String optString11 = jSONObject.optString("ref");
                    if (AbstractC2396Xa2.p(optString11)) {
                        optString11 = C0451Ei0.e(c0659Gi0, g5);
                    }
                    String str42 = optString11;
                    String i4 = C0451Ei0.i(c0659Gi0, g5, str42, optString10, jSONObject.optBoolean("recursive", false), 200);
                    if (AbstractC2396Xa2.p(i4)) {
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", g5, AbstractC2396Xa2.p(optString10) ? "" : "/".concat(optString10), "' me kuch nahi mila."), false);
                    }
                    StringBuilder h2 = AbstractC8232w42.h(g5, AbstractC2396Xa2.p(optString10) ? "" : "/".concat(optString10), " @", str42, ":\n");
                    h2.append(i4);
                    return AbstractC8195vw.s("success", "message", h2.toString(), true);
                }
                str = "success";
                return AbstractC8195vw.s(str, "message", "Unknown tool: ".concat(str24), false);
            case 520659164:
                if (str24.equals("github_find_repo")) {
                    List list5 = C0451Ei0.d;
                    c0451Ei0.getClass();
                    String optString12 = jSONObject.optString("query");
                    String optString13 = jSONObject.optString("language");
                    String j = AbstractC2396Xa2.p(optString13) ? optString12 : AbstractC3830eU.j(optString12, " language:", optString13);
                    C5744m71 c5744m715 = C8890yi0.b;
                    JSONArray optJSONArray2 = C0659Gi0.d(c0659Gi0, AbstractC1815Rl1.g("/search/repositories?q=", q13.r(j), "&per_page=10&sort=stars"), "'" + optString12 + "'").optJSONArray("items");
                    if (optJSONArray2 == null || optJSONArray2.length() == 0) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString12, "' se koi repo nahi mila."), false);
                    }
                    C9204zy0 v3 = BU2.v(0, optJSONArray2.length());
                    ArrayList arrayList3 = new ArrayList();
                    C8954yy0 it3 = v3.iterator();
                    while (it3.P) {
                        JSONObject optJSONObject11 = optJSONArray2.optJSONObject(it3.a());
                        if (optJSONObject11 == null) {
                            str13 = str28;
                            sb2 = null;
                        } else {
                            String optString14 = optJSONObject11.optString("full_name");
                            int optInt = optJSONObject11.optInt("stargazers_count");
                            String optString15 = optJSONObject11.optString("language");
                            if (optString15 == null || !(!AbstractC2396Xa2.p(optString15)) || optString15.equals(obj3)) {
                                optString15 = null;
                            }
                            if (optString15 == null || (str11 = ", ".concat(optString15)) == null) {
                                str11 = "";
                            }
                            String optString16 = optJSONObject11.optString("description");
                            if (optString16 == null || !(!AbstractC2396Xa2.p(optString16)) || optString16.equals(obj3)) {
                                optString16 = null;
                            }
                            if (optString16 == null || (str12 = "\n    ".concat(AbstractC1564Pa2.p0(110, optString16))) == null) {
                                str12 = "";
                            }
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(optString14);
                            str13 = str28;
                            sb6.append(str13);
                            sb6.append(optInt);
                            sb6.append(" stars");
                            sb6.append(str11);
                            sb6.append(str12);
                            sb2 = sb6.toString();
                        }
                        if (sb2 != null) {
                            arrayList3.add(sb2);
                        }
                        str28 = str13;
                    }
                    return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", optString12, "' ke liye:\n", SK.R(arrayList3, "\n", null, null, null, 62)), true);
                }
                str = "success";
                return AbstractC8195vw.s(str, "message", "Unknown tool: ".concat(str24), false);
            case 661022794:
                if (str24.equals("github_repo_overview")) {
                    List list6 = C0451Ei0.d;
                    c0451Ei0.getClass();
                    return AbstractC8195vw.s("success", "message", C0451Ei0.g(c0659Gi0, C0659Gi0.g(c0659Gi0, jSONObject), false), true);
                }
                str = "success";
                return AbstractC8195vw.s(str, "message", "Unknown tool: ".concat(str24), false);
            case 1458380998:
                if (str24.equals("github_compare_branches")) {
                    List list7 = C0451Ei0.d;
                    c0451Ei0.getClass();
                    String g6 = C0659Gi0.g(c0659Gi0, jSONObject);
                    String optString17 = jSONObject.optString("base");
                    String optString18 = jSONObject.optString("head");
                    C5744m71 c5744m716 = C8890yi0.b;
                    String r = q13.r(optString17);
                    String str43 = "additions";
                    String r2 = q13.r(optString18);
                    String str44 = " ";
                    StringBuilder o = AbstractC8195vw.o("/repos/", g6, "/compare/", r, "...");
                    o.append(r2);
                    JSONObject d2 = C0659Gi0.d(c0659Gi0, o.toString(), optString17 + "..." + optString18);
                    int optInt2 = d2.optInt("ahead_by");
                    int optInt3 = d2.optInt("behind_by");
                    JSONArray optJSONArray3 = d2.optJSONArray("files");
                    StringBuilder h3 = AbstractC8232w42.h(g6, ": ", optString18, ", ", optString17);
                    h3.append(" se ");
                    h3.append(optInt2);
                    h3.append(" commit aage");
                    StringBuilder sb7 = new StringBuilder(h3.toString());
                    if (optInt3 > 0) {
                        AbstractC8232w42.m(" aur ", optInt3, " commit peeche", sb7);
                    }
                    sb7.append(".\nStatus: " + d2.optString("status"));
                    if (optInt2 == 0) {
                        return AbstractC8195vw.s("success", "message", ((Object) sb7) + "\n" + optString18 + " me " + optString17 + " ke muqable kuch naya nahi hai.", true);
                    }
                    if (optJSONArray3 != null && optJSONArray3.length() > 0) {
                        sb7.append("\n\n" + optJSONArray3.length() + " file badli:");
                        int length2 = optJSONArray3.length();
                        if (length2 > 30) {
                            length2 = 30;
                        }
                        int i5 = 0;
                        while (i5 < length2) {
                            JSONObject optJSONObject12 = optJSONArray3.optJSONObject(i5);
                            if (optJSONObject12 == null) {
                                str21 = str32;
                                str18 = str34;
                                str17 = str43;
                                str16 = str44;
                                i2 = 1;
                                str19 = str26;
                                str20 = str31;
                                str22 = str25;
                                str23 = str33;
                            } else {
                                str16 = str44;
                                sb7.append(AT0.i("\n", optJSONObject12.optString(str25), str26, optJSONObject12.optString("filename"), str16));
                                str17 = str43;
                                str18 = str34;
                                str19 = str26;
                                str20 = str31;
                                str21 = str32;
                                str22 = str25;
                                str23 = str33;
                                sb7.append(AbstractC6454oy.e(optJSONObject12.optInt(str17), optJSONObject12.optInt(str18), str23, str21, str20));
                                i2 = 1;
                            }
                            i5 += i2;
                            str33 = str23;
                            str43 = str17;
                            str32 = str21;
                            str44 = str16;
                            str25 = str22;
                            str31 = str20;
                            str26 = str19;
                            str34 = str18;
                        }
                    }
                    String str45 = str44;
                    JSONArray optJSONArray4 = d2.optJSONArray("commits");
                    if (optJSONArray4 != null && optJSONArray4.length() > 0) {
                        sb7.append("\n\nCommits:");
                        int length3 = optJSONArray4.length();
                        if (length3 > 15) {
                            length3 = 15;
                        }
                        int i6 = 0;
                        while (i6 < length3) {
                            JSONObject optJSONObject13 = optJSONArray4.optJSONObject(i6);
                            if (optJSONObject13 == null) {
                                str15 = str29;
                                obj2 = obj3;
                                str14 = str30;
                            } else {
                                str14 = str30;
                                String optString19 = optJSONObject13.optString(str14);
                                if (optString19 != null && (!AbstractC2396Xa2.p(optString19))) {
                                    obj2 = obj3;
                                    break;
                                } else {
                                    obj2 = obj3;
                                }
                                optString19 = null;
                                if (optString19 == null) {
                                    optString19 = "";
                                }
                                String p03 = AbstractC1564Pa2.p0(7, optString19);
                                str15 = str29;
                                JSONObject optJSONObject14 = optJSONObject13.optJSONObject(str15);
                                String optString20 = optJSONObject14 != null ? optJSONObject14.optString("message") : null;
                                if (optString20 == null) {
                                    optString20 = "";
                                }
                                String str46 = (String) XT1.g(AbstractC1564Pa2.R(optString20));
                                if (str46 == null) {
                                    str46 = "";
                                }
                                sb7.append("\n" + p03 + str45 + AbstractC1564Pa2.s0(str46).toString());
                            }
                            i6++;
                            obj3 = obj2;
                            str30 = str14;
                            str29 = str15;
                        }
                    }
                    String sb8 = sb7.toString();
                    if (sb8.length() > 3500) {
                        String p04 = AbstractC1564Pa2.p0(3500, sb8);
                        int P = AbstractC1564Pa2.P(p04, '\n', 0, 6);
                        if (P > 1750) {
                            p04 = AbstractC1564Pa2.p0(P, p04);
                        }
                        sb8 = p04.concat("\n…(aur bhi hai)");
                    }
                    return AbstractC8195vw.s("success", "message", sb8, true);
                }
                str = "success";
                return AbstractC8195vw.s(str, "message", "Unknown tool: ".concat(str24), false);
            default:
                str = "success";
                return AbstractC8195vw.s(str, "message", "Unknown tool: ".concat(str24), false);
        }
    }
}
