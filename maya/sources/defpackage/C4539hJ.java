package defpackage;

import android.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: hJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4539hJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public WP R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C5540lJ U;
    public final /* synthetic */ FI V;
    public final /* synthetic */ String W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4539hJ(C5540lJ c5540lJ, FI fi, String str, boolean z, String str2, CS cs) {
        super(2, cs);
        this.U = c5540lJ;
        this.V = fi;
        this.W = str;
        this.X = z;
        this.Y = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4539hJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4539hJ c4539hJ = new C4539hJ(this.U, this.V, this.W, this.X, this.Y, cs);
        c4539hJ.T = obj;
        return c4539hJ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x0534, code lost:
    
        if ((!defpackage.AbstractC2396Xa2.p(r0)) != false) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x03f0, code lost:
    
        if ((!defpackage.AbstractC2396Xa2.p(r0)) != false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x024b, code lost:
    
        if (r0 != null) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0558 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0132  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object a;
        WP wp;
        String str;
        String str2;
        String str3;
        boolean z;
        Object rk1;
        String str4;
        Object rk12;
        Object pi;
        String str5;
        String str6;
        String str7;
        String str8;
        C8890yi0 c8890yi0;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        Object rk13;
        String str16;
        C5140ji0 c5140ji0;
        Object rk14;
        Object rk15;
        String str17;
        AbstractC5391ki0 g;
        Object rk16;
        String str18;
        Object rk17;
        String str19;
        Object rk18;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C5540lJ c5540lJ = this.U;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.T;
            WP k = WP.c.k(c5540lJ.a);
            this.T = interfaceC7329sT;
            this.R = k;
            this.S = 1;
            a = k.a("github", this);
            if (a == enumC7579tT) {
                return enumC7579tT;
            }
            wp = k;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wp = this.R;
            LX2.c(obj);
            a = obj;
        }
        String str20 = (String) a;
        if (str20 == null) {
            return new YI("GitHub connect nahi hai — Settings → Connectors me GitHub jod do.");
        }
        XP b = wp.a.b("github");
        if (b == null || (str = b.e) == null || !(!AbstractC2396Xa2.p(str))) {
            str = null;
        }
        String str21 = str == null ? "" : str;
        C8890yi0 c8890yi02 = new C8890yi0(str20);
        c5540lJ.getClass();
        WP k2 = WP.c.k(c5540lJ.a);
        String f = k2.f("github", "commit_name");
        if (f == null) {
            f = "";
        }
        String f2 = k2.f("github", "commit_email");
        if (f2 == null) {
            f2 = "";
        }
        TI ti = (AbstractC2396Xa2.p(f) || AbstractC2396Xa2.p(f2)) ? null : new TI(f, f2);
        if (ti == null) {
            AbstractC5391ki0 c = c8890yi02.c("/user", "application/vnd.github+json");
            C5140ji0 c5140ji02 = c instanceof C5140ji0 ? (C5140ji0) c : null;
            if (c5140ji02 != null && (str19 = c5140ji02.a) != null) {
                try {
                    rk18 = new JSONObject(str19);
                } catch (Throwable th) {
                    rk18 = new RK1(th);
                }
                if (rk18 instanceof RK1) {
                    rk18 = null;
                }
                JSONObject jSONObject = (JSONObject) rk18;
                if (jSONObject != null) {
                    String k3 = AbstractC8195vw.k("login", jSONObject);
                    if (!AbstractC2396Xa2.p(k3)) {
                        long optLong = jSONObject.optLong("id");
                        String k4 = AbstractC8195vw.k("email", jSONObject);
                        if (!AbstractC1564Pa2.y(k4, '@')) {
                            k4 = null;
                        }
                        if (k4 == null) {
                            k4 = optLong > 0 ? optLong + "+" + k3 + "@users.noreply.github.com" : k3.concat("@users.noreply.github.com");
                        }
                        String k5 = AbstractC8195vw.k("name", jSONObject);
                        if (!AbstractC2396Xa2.p(k5)) {
                            k3 = k5;
                        }
                        ti = new TI(k3, k4);
                        if (ti != null) {
                            return new Object();
                        }
                        String str22 = ti.a;
                        String str23 = ti.b;
                        c5540lJ.i(str22, str23);
                        StringBuilder sb = new StringBuilder("Commit ke liye naam-email tumne kabhi set nahi kiya tha, to main tumhare GitHub account se le liya: ");
                        sb.append(str22);
                        str2 = AbstractC5894mj.k(" <", str23, ">. Badalna ho to `set_git_identity` bol dena.", sb);
                    }
                }
            }
            ti = null;
            if (ti != null) {
            }
        } else {
            str2 = "";
        }
        FI fi = this.V;
        String str24 = fi.a;
        JK jk = c5540lJ.b;
        LinkedHashMap s = jk.s(str24);
        if (s.isEmpty()) {
            return new YI("Project khaali hai, push karne ko kuch nahi.");
        }
        C5744m71 c5744m71 = C8890yi0.b;
        String str25 = this.W;
        if (AbstractC2396Xa2.p(str25)) {
            str25 = fi.a;
        }
        String y = q13.y(str25, str21);
        AbstractC5391ki0 c2 = c8890yi02.c("/repos/" + y, "application/vnd.github+json");
        String str26 = str2;
        if (c2 instanceof C5140ji0) {
            str3 = "email";
            z = false;
        } else {
            if (c2 instanceof C4890ii0) {
                return new YI("Internet nahi mil raha — push abhi nahi ho payega.");
            }
            str3 = "email";
            JSONObject put = new JSONObject().put("name", AbstractC1564Pa2.j0(y, '/', y)).put("private", this.X).put("description", AbstractC1564Pa2.p0(300, fi.c)).put("auto_init", false);
            String l0 = AbstractC1564Pa2.l0(y, '/', y);
            AbstractC5391ki0 g2 = c8890yi02.g("POST", l0.equalsIgnoreCase(str21) ? "/user/repos" : AbstractC1815Rl1.g("/orgs/", l0, "/repos"), put.toString());
            if (!(g2 instanceof C5140ji0)) {
                return new YI(AbstractC3830eU.k("Repo '", y, "' na mila aur ban bhi nahi paaya — ", C5540lJ.b(c5540lJ, g2)));
            }
            z = true;
        }
        AbstractC5391ki0 c3 = c8890yi02.c("/repos/" + y, "application/vnd.github+json");
        C5140ji0 c5140ji03 = c3 instanceof C5140ji0 ? (C5140ji0) c3 : null;
        if (c5140ji03 != null) {
            try {
                rk1 = new JSONObject(c5140ji03.a).optString("default_branch");
            } catch (Throwable th2) {
                rk1 = new RK1(th2);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            str4 = (String) rk1;
            if (str4 != null) {
                if (!(!AbstractC2396Xa2.p(str4))) {
                    str4 = null;
                }
            }
        }
        str4 = "main";
        String str27 = str4;
        C5744m71 c5744m712 = C8890yi0.b;
        AbstractC5391ki0 c4 = c8890yi02.c(AbstractC3830eU.k("/repos/", y, "/git/ref/heads/", q13.r(str27)), "application/vnd.github+json");
        boolean z2 = c4 instanceof C5140ji0;
        boolean z3 = z;
        SI si = SI.b;
        QI qi = QI.b;
        if (z2) {
            try {
                JSONObject optJSONObject = new JSONObject(((C5140ji0) c4).a).optJSONObject("object");
                rk12 = optJSONObject != null ? optJSONObject.optString("sha") : null;
            } catch (Throwable th3) {
                rk12 = new RK1(th3);
            }
            if (rk12 instanceof RK1) {
                rk12 = null;
            }
            String str28 = (String) rk12;
            if (str28 == null) {
                str28 = "";
            }
            if (!AbstractC2396Xa2.p(str28)) {
                pi = new PI(str28);
            }
            pi = si;
        } else if (c4 instanceof C4890ii0) {
            pi = new Object();
        } else {
            if (!(c4 instanceof C4640hi0)) {
                throw new RuntimeException();
            }
            if (((C4640hi0) c4).a == 409) {
                pi = qi;
            }
            pi = si;
        }
        boolean z4 = pi instanceof PI;
        String str29 = "POST";
        String str30 = "author";
        String str31 = "content";
        String str32 = "message";
        String str33 = fi.b;
        String str34 = ti.b;
        String str35 = ti.a;
        if (!z4) {
            if (!pi.equals(si)) {
                if (pi instanceof RI) {
                    return new YI("Internet nahi mil raha — push abhi nahi ho payega.");
                }
                if (pi.equals(qi)) {
                    Set set = BI.a;
                    String e = BI.e(SK.q0(s.keySet()));
                    if ((e == null && (e = (String) SK.L(s.keySet())) == null) || (str15 = (String) s.get(e)) == null) {
                        str5 = "Maya se: ";
                        str6 = str3;
                        str8 = "sha";
                        c8890yi0 = c8890yi02;
                        str9 = "/repos/";
                        str16 = null;
                        str10 = str35;
                        str11 = y;
                    } else {
                        str6 = str3;
                        JSONObject A = AbstractC8195vw.A("name", str35, str6, str34);
                        JSONObject jSONObject2 = new JSONObject();
                        str10 = str35;
                        StringBuilder sb2 = new StringBuilder("Maya se: ");
                        sb2.append(str33);
                        str5 = "Maya se: ";
                        sb2.append(" (pehli commit)");
                        JSONObject put2 = jSONObject2.put("message", sb2.toString()).put("content", Base64.encodeToString(str15.getBytes(GC.a), 2)).put("branch", str27).put("author", A).put("committer", A);
                        C5744m71 c5744m713 = C8890yi0.b;
                        str9 = "/repos/";
                        str11 = y;
                        c8890yi0 = c8890yi02;
                        AbstractC5391ki0 g3 = c8890yi0.g("PUT", AbstractC3830eU.k(str9, str11, "/contents/", q13.s(e)), put2.toString());
                        C5140ji0 c5140ji04 = g3 instanceof C5140ji0 ? (C5140ji0) g3 : null;
                        if (c5140ji04 != null) {
                            try {
                                JSONObject optJSONObject2 = new JSONObject(c5140ji04.a).optJSONObject("commit");
                                if (optJSONObject2 != null) {
                                    str8 = "sha";
                                    try {
                                        rk13 = optJSONObject2.optString(str8);
                                    } catch (Throwable th4) {
                                        th = th4;
                                        rk13 = new RK1(th);
                                        if (rk13 instanceof RK1) {
                                        }
                                        str16 = (String) rk13;
                                        if (str16 != null) {
                                        }
                                        str16 = null;
                                        if (str16 != null) {
                                        }
                                    }
                                } else {
                                    str8 = "sha";
                                    rk13 = null;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                str8 = "sha";
                            }
                            if (rk13 instanceof RK1) {
                                rk13 = null;
                            }
                            str16 = (String) rk13;
                            if (str16 != null) {
                            }
                        } else {
                            str8 = "sha";
                        }
                        str16 = null;
                    }
                    if (str16 != null) {
                        return new YI(AbstractC1815Rl1.g("'", str11, "' repo bilkul khaali hai aur GitHub ne isme pehli commit banane se mana kar diya. github.com pe is repo me ek README add kar do (ek click lagta hai), phir main push kar dungi."));
                    }
                    str7 = "'";
                    str12 = str27;
                    str13 = "committer";
                }
            }
            str5 = "Maya se: ";
            str6 = str3;
            str7 = "'";
            str8 = "sha";
            c8890yi0 = c8890yi02;
            str9 = "/repos/";
            str10 = str35;
            str11 = y;
            str12 = str27;
            str13 = "committer";
            str14 = null;
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry entry : s.entrySet()) {
                LinkedHashMap linkedHashMap = s;
                String str36 = (String) entry.getKey();
                String str37 = (String) entry.getValue();
                String str38 = str30;
                String g4 = AbstractC1815Rl1.g(str9, str11, "/git/blobs");
                String str39 = str32;
                String str40 = str31;
                String jSONObject3 = new JSONObject().put(str31, str37).put("encoding", "utf-8").toString();
                String str41 = str29;
                AbstractC5391ki0 g5 = c8890yi0.g(str41, g4, jSONObject3);
                C5140ji0 c5140ji05 = g5 instanceof C5140ji0 ? (C5140ji0) g5 : null;
                if (c5140ji05 != null) {
                    try {
                        rk17 = new JSONObject(c5140ji05.a).optString(str8);
                    } catch (Throwable th6) {
                        rk17 = new RK1(th6);
                    }
                    if (rk17 instanceof RK1) {
                        rk17 = null;
                    }
                    String str42 = (String) rk17;
                    if (str42 != null) {
                        jSONArray.put(AbstractC8195vw.A("path", str36, "mode", "100644").put("type", "blob").put(str8, str42));
                        str33 = str33;
                        str30 = str38;
                        str32 = str39;
                        s = linkedHashMap;
                        str29 = str41;
                        str31 = str40;
                    }
                }
                return new YI(AbstractC3830eU.k(str7, str36, "' upload nahi hui — ", C5540lJ.b(c5540lJ, g5)));
            }
            String str43 = str30;
            String str44 = str32;
            LinkedHashMap linkedHashMap2 = s;
            String str45 = str29;
            String str46 = str33;
            JSONObject put3 = new JSONObject().put("tree", jSONArray);
            if (str14 != null) {
                AbstractC5391ki0 c5 = c8890yi0.c(AbstractC3830eU.k(str9, str11, "/git/commits/", str14), "application/vnd.github+json");
                C5140ji0 c5140ji06 = c5 instanceof C5140ji0 ? (C5140ji0) c5 : null;
                if (c5140ji06 != null) {
                    try {
                        JSONObject optJSONObject3 = new JSONObject(c5140ji06.a).optJSONObject("tree");
                        rk16 = optJSONObject3 != null ? optJSONObject3.optString(str8) : null;
                    } catch (Throwable th7) {
                        rk16 = new RK1(th7);
                    }
                    if (rk16 instanceof RK1) {
                        rk16 = null;
                    }
                    str18 = (String) rk16;
                    if (str18 != null) {
                    }
                }
                str18 = null;
                if (str18 != null) {
                    put3.put("base_tree", str18);
                }
            }
            AbstractC5391ki0 g6 = c8890yi0.g(str45, AbstractC1815Rl1.g(str9, str11, "/git/trees"), put3.toString());
            c5140ji0 = !(g6 instanceof C5140ji0) ? (C5140ji0) g6 : null;
            if (c5140ji0 != null) {
                try {
                    rk14 = new JSONObject(c5140ji0.a).optString(str8);
                } catch (Throwable th8) {
                    rk14 = new RK1(th8);
                }
                if (rk14 instanceof RK1) {
                    rk14 = null;
                }
                String str47 = (String) rk14;
                if (str47 != null) {
                    JSONObject A2 = AbstractC8195vw.A("name", str10, str6, str34);
                    JSONObject jSONObject4 = new JSONObject();
                    String str48 = this.Y;
                    if (AbstractC2396Xa2.p(str48)) {
                        str48 = AbstractC5894mj.s(str5, str46);
                    }
                    JSONObject put4 = jSONObject4.put(str44, str48).put("tree", str47).put(str43, A2).put(str13, A2);
                    JSONArray jSONArray2 = new JSONArray();
                    if (str14 != null) {
                        jSONArray2.put(str14);
                    }
                    AbstractC5391ki0 g7 = c8890yi0.g(str45, AbstractC1815Rl1.g(str9, str11, "/git/commits"), put4.put("parents", jSONArray2).toString());
                    C5140ji0 c5140ji07 = g7 instanceof C5140ji0 ? (C5140ji0) g7 : null;
                    if (c5140ji07 != null) {
                        try {
                            rk15 = new JSONObject(c5140ji07.a);
                        } catch (Throwable th9) {
                            rk15 = new RK1(th9);
                        }
                        JSONObject jSONObject5 = (JSONObject) (rk15 instanceof RK1 ? null : rk15);
                        if (jSONObject5 != null) {
                            String optString = jSONObject5.optString(str8);
                            if (str14 == null) {
                                str17 = str12;
                                g = c8890yi0.g(str45, AbstractC1815Rl1.g(str9, str11, "/git/refs"), new JSONObject().put("ref", "refs/heads/".concat(str17)).put(str8, optString).toString());
                            } else {
                                str17 = str12;
                                C5744m71 c5744m714 = C8890yi0.b;
                                g = c8890yi0.g("PATCH", AbstractC3830eU.k(str9, str11, "/git/refs/heads/", q13.r(str17)), new JSONObject().put(str8, optString).put("force", false).toString());
                            }
                            if (!(g instanceof C5140ji0)) {
                                return new YI(AbstractC3830eU.k("Branch '", str17, "' update nahi hui — ", C5540lJ.b(c5540lJ, g)));
                            }
                            String s2 = AbstractC5894mj.s("https://github.com/", str11);
                            jk.r(FI.a(this.V, null, null, null, System.currentTimeMillis(), str11, s2, null, null, null, null, 7743));
                            return new XI(str11, s2, str26, linkedHashMap2.size(), z3);
                        }
                    }
                    return new YI(AbstractC5894mj.s("Commit nahi bana — ", C5540lJ.b(c5540lJ, g7)));
                }
            }
            return new YI(AbstractC5894mj.s("Tree nahi bani — ", C5540lJ.b(c5540lJ, g6)));
        }
        str16 = ((PI) pi).b;
        str5 = "Maya se: ";
        str6 = str3;
        str7 = "'";
        str8 = "sha";
        c8890yi0 = c8890yi02;
        str9 = "/repos/";
        str10 = str35;
        str12 = str27;
        str13 = "committer";
        str11 = y;
        str14 = str16;
        JSONArray jSONArray3 = new JSONArray();
        while (r24.hasNext()) {
        }
        String str432 = str30;
        String str442 = str32;
        LinkedHashMap linkedHashMap22 = s;
        String str452 = str29;
        String str462 = str33;
        JSONObject put32 = new JSONObject().put("tree", jSONArray3);
        if (str14 != null) {
        }
        AbstractC5391ki0 g62 = c8890yi0.g(str452, AbstractC1815Rl1.g(str9, str11, "/git/trees"), put32.toString());
        if (!(g62 instanceof C5140ji0)) {
        }
        if (c5140ji0 != null) {
        }
        return new YI(AbstractC5894mj.s("Tree nahi bani — ", C5540lJ.b(c5540lJ, g62)));
    }
}
