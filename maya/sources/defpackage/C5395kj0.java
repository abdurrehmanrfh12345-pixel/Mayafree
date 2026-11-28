package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: kj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5395kj0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C6145nj0 S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5395kj0(C6145nj0 c6145nj0, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = c6145nj0;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5395kj0) r((CS) obj2, (C0659Gi0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5395kj0 c5395kj0 = new C5395kj0(this.S, this.T, cs);
        c5395kj0.R = obj;
        return c5395kj0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0064, code lost:
    
        if (r0 == null) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0425  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        Object rk1;
        String str2;
        String str3;
        Object c2889aj0;
        Object c2889aj02;
        String str4;
        String str5;
        Object rk12;
        String str6;
        Object rk13;
        Object rk14;
        String str7;
        AbstractC5391ki0 g;
        Object rk15;
        String str8;
        AbstractC5391ki0 g2;
        Object rk16;
        LX2.c(obj);
        C0659Gi0 c0659Gi0 = (C0659Gi0) this.R;
        List list = C6145nj0.e;
        C6145nj0 c6145nj0 = this.S;
        JSONObject jSONObject = this.T;
        String h = c6145nj0.h(jSONObject);
        if (h == null) {
            return c6145nj0.g(jSONObject);
        }
        String str9 = "message";
        String optString = jSONObject.optString("message");
        if (AbstractC2396Xa2.p(optString)) {
            optString = "Update via Maya";
        }
        C3891ej0 f = c6145nj0.f();
        C8890yi0 c8890yi0 = c0659Gi0.a;
        String optString2 = jSONObject.optString("branch");
        boolean optBoolean = jSONObject.optBoolean("new_branch", false);
        String str10 = "tree";
        C3390cj0 l = f.l(h);
        if (l == null) {
            c2889aj02 = new C2889aj0(AbstractC1815Rl1.g("'", h, "' abhi clone hi nahi hua hai — pehle github_clone_repo bolo."));
        } else {
            if (optString2 != null) {
                if (!(!AbstractC2396Xa2.p(optString2))) {
                    optString2 = null;
                }
            }
            optString2 = l.b;
            String str11 = optString2;
            C1386Ni0 a = f.a(h);
            if (a.d) {
                c2889aj02 = new C2889aj0(h.concat(" me 4000 se zyada files hain — itni me main pakka nahi bata sakti kya badla aur kya delete hua, aur galat push se repo se files mit sakti hain. Isliye push nahi kar rahi. Ye repo laptop se push karo, ya github_edit_file se sirf wo file badlo jo badalni hai."));
            } else if (a.b()) {
                c2889aj02 = C3140bj0.b;
            } else {
                C5744m71 c5744m71 = C8890yi0.b;
                String k = AbstractC3830eU.k("/repos/", h, "/git/ref/heads/", q13.r(str11));
                String str12 = "application/vnd.github+json";
                str = "";
                String str13 = l.c;
                if (optBoolean) {
                    str2 = str13;
                } else {
                    AbstractC5391ki0 c = c8890yi0.c(k, "application/vnd.github+json");
                    if (c instanceof C5140ji0) {
                        try {
                            JSONObject optJSONObject = new JSONObject(((C5140ji0) c).a).optJSONObject("object");
                            rk1 = optJSONObject != null ? optJSONObject.optString("sha") : null;
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        str2 = (String) rk1;
                        if (str2 == null) {
                            str2 = str;
                        }
                    } else {
                        str3 = "message";
                        if (!(c instanceof C4640hi0) || ((C4640hi0) c).a != 404) {
                            c2889aj0 = new C2889aj0(C3891ej0.e(c, str11));
                            c2889aj02 = c2889aj0;
                            if (c2889aj02 instanceof C3140bj0) {
                                return AbstractC8195vw.s("success", str3, h.concat(" me push karne layak koi badlaav hi nahi hai."), false);
                            }
                            if (c2889aj02 instanceof C2889aj0) {
                                JSONObject i = IB0.i("success", false);
                                i.put(str3, ((C2889aj0) c2889aj02).b);
                                return i;
                            }
                            if (!(c2889aj02 instanceof C2634Zi0)) {
                                throw new RuntimeException();
                            }
                            C2634Zi0 c2634Zi0 = (C2634Zi0) c2889aj02;
                            String str14 = c2634Zi0.b;
                            String p0 = AbstractC1564Pa2.p0(7, str14 == null ? str : str14);
                            StringBuilder sb = new StringBuilder("Push ho gaya — ");
                            AbstractC8195vw.t(c2634Zi0.d, " file, ek hi commit (", p0, ").\n", sb);
                            sb.append(c2634Zi0.c);
                            return AbstractC8195vw.s("success", str3, sb.toString(), true);
                        }
                        c2889aj02 = new C2889aj0(AbstractC1815Rl1.g("'", str11, "' branch remote pe hai hi nahi. Nayi banani hai to new_branch=true ke saath bolo."));
                        if (c2889aj02 instanceof C3140bj0) {
                        }
                    }
                }
                if (optBoolean || !(!AbstractC2396Xa2.p(str2)) || str2.equals(str13)) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = SK.d0(a.b, a.a).iterator();
                    while (true) {
                        String str15 = str11;
                        boolean z = optBoolean;
                        str4 = str9;
                        String str16 = optString;
                        String str17 = str10;
                        String str18 = str12;
                        if (it.hasNext()) {
                            Iterator it2 = it;
                            str8 = (String) it.next();
                            String h2 = f.h(h, str8);
                            if (h2 != null) {
                                String str19 = str13;
                                C1386Ni0 c1386Ni0 = a;
                                g2 = c8890yi0.g("POST", AbstractC1815Rl1.g("/repos/", h, "/git/blobs"), AbstractC8195vw.A("content", h2, "encoding", "utf-8").toString());
                                C5140ji0 c5140ji0 = g2 instanceof C5140ji0 ? (C5140ji0) g2 : null;
                                if (c5140ji0 == null) {
                                    break;
                                }
                                try {
                                    rk16 = new JSONObject(c5140ji0.a).optString("sha");
                                } catch (Throwable th2) {
                                    rk16 = new RK1(th2);
                                }
                                if (rk16 instanceof RK1) {
                                    rk16 = null;
                                }
                                String str20 = (String) rk16;
                                if (str20 == null) {
                                    break;
                                }
                                JSONObject q = AbstractC8195vw.q("path", str8);
                                File k2 = f.k(h, str8);
                                jSONArray.put(q.put("mode", (k2 == null || !k2.canExecute()) ? "100644" : "100755").put("type", "blob").put("sha", str20));
                                it = it2;
                                str11 = str15;
                                optBoolean = z;
                                optString = str16;
                                str10 = str17;
                                str12 = str18;
                                str9 = str4;
                                str13 = str19;
                                a = c1386Ni0;
                            } else {
                                it = it2;
                                str11 = str15;
                                optBoolean = z;
                                optString = str16;
                                str10 = str17;
                                str12 = str18;
                                str9 = str4;
                            }
                        } else {
                            String str21 = str13;
                            C1386Ni0 c1386Ni02 = a;
                            Iterator it3 = c1386Ni02.c.iterator();
                            while (it3.hasNext()) {
                                jSONArray.put(AbstractC8195vw.A("path", (String) it3.next(), "mode", "100644").put("type", "blob").put("sha", JSONObject.NULL));
                            }
                            AbstractC5391ki0 c2 = c8890yi0.c(AbstractC3830eU.k("/repos/", h, "/git/commits/", str21), str18);
                            C5140ji0 c5140ji02 = c2 instanceof C5140ji0 ? (C5140ji0) c2 : null;
                            if (c5140ji02 != null) {
                                try {
                                    str5 = str17;
                                } catch (Throwable th3) {
                                    th = th3;
                                    str5 = str17;
                                }
                                try {
                                    JSONObject optJSONObject2 = new JSONObject(c5140ji02.a).optJSONObject(str5);
                                    rk12 = optJSONObject2 != null ? optJSONObject2.optString("sha") : null;
                                } catch (Throwable th4) {
                                    th = th4;
                                    rk12 = new RK1(th);
                                    if (rk12 instanceof RK1) {
                                    }
                                    str6 = (String) rk12;
                                    if (str6 != null) {
                                    }
                                    str3 = str4;
                                    c2889aj02 = new C2889aj0(C3891ej0.e(c2, "base commit"));
                                    if (c2889aj02 instanceof C3140bj0) {
                                    }
                                }
                                if (rk12 instanceof RK1) {
                                    rk12 = null;
                                }
                                str6 = (String) rk12;
                                if (str6 != null) {
                                    AbstractC5391ki0 g3 = c8890yi0.g("POST", AbstractC1815Rl1.g("/repos/", h, "/git/trees"), new JSONObject().put("base_tree", str6).put(str5, jSONArray).toString());
                                    C5140ji0 c5140ji03 = g3 instanceof C5140ji0 ? (C5140ji0) g3 : null;
                                    if (c5140ji03 != null) {
                                        try {
                                            rk13 = new JSONObject(c5140ji03.a).optString("sha");
                                        } catch (Throwable th5) {
                                            rk13 = new RK1(th5);
                                        }
                                        if (rk13 instanceof RK1) {
                                            rk13 = null;
                                        }
                                        String str22 = (String) rk13;
                                        if (str22 != null) {
                                            str3 = str4;
                                            AbstractC5391ki0 g4 = c8890yi0.g("POST", AbstractC1815Rl1.g("/repos/", h, "/git/commits"), AbstractC8195vw.A(str3, str16, str5, str22).put("parents", new JSONArray().put(str21)).toString());
                                            C5140ji0 c5140ji04 = g4 instanceof C5140ji0 ? (C5140ji0) g4 : null;
                                            if (c5140ji04 != null) {
                                                try {
                                                    rk14 = new JSONObject(c5140ji04.a);
                                                } catch (Throwable th6) {
                                                    rk14 = new RK1(th6);
                                                }
                                                if (rk14 instanceof RK1) {
                                                    rk14 = null;
                                                }
                                                JSONObject jSONObject2 = (JSONObject) rk14;
                                                if (jSONObject2 != null) {
                                                    String optString3 = jSONObject2.optString("sha");
                                                    if (z) {
                                                        str7 = str15;
                                                        g = c8890yi0.g("POST", AbstractC1815Rl1.g("/repos/", h, "/git/refs"), new JSONObject().put("ref", "refs/heads/".concat(str7)).put("sha", optString3).toString());
                                                    } else {
                                                        str7 = str15;
                                                        C5744m71 c5744m712 = C8890yi0.b;
                                                        g = c8890yi0.g("PATCH", AbstractC3830eU.k("/repos/", h, "/git/refs/heads/", q13.r(str7)), new JSONObject().put("sha", optString3).put("force", false).toString());
                                                    }
                                                    if (g instanceof C5140ji0) {
                                                        HashMap hashMap = new HashMap();
                                                        for (String str23 : f.m(l.a).a) {
                                                            try {
                                                                rk15 = AbstractC1250Ma0.i(new File(l.f, str23));
                                                            } catch (Throwable th7) {
                                                                rk15 = new RK1(th7);
                                                            }
                                                            if (rk15 instanceof RK1) {
                                                                rk15 = null;
                                                            }
                                                            byte[] bArr = (byte[]) rk15;
                                                            if (bArr != null) {
                                                                Set set = C3891ej0.b;
                                                                if (FS2.b(bArr)) {
                                                                    hashMap.put(str23, FS2.c(bArr));
                                                                }
                                                            }
                                                        }
                                                        f.o(new C3390cj0(l.a, str7, optString3, l.d, hashMap, l.f));
                                                        String optString4 = jSONObject2.optString("html_url");
                                                        if (AbstractC2396Xa2.p(optString4)) {
                                                            optString4 = AbstractC3830eU.k("https://github.com/", h, "/commit/", optString3);
                                                        }
                                                        c2889aj02 = new C2634Zi0(optString3, c1386Ni02.a(), optString4);
                                                    } else {
                                                        c2889aj0 = new C2889aj0(C3891ej0.e(g, str7));
                                                    }
                                                }
                                            }
                                            c2889aj02 = new C2889aj0(C3891ej0.e(g4, "commit"));
                                        }
                                    }
                                    str3 = str4;
                                    c2889aj02 = new C2889aj0(C3891ej0.e(g3, str5));
                                }
                            }
                            str3 = str4;
                            c2889aj02 = new C2889aj0(C3891ej0.e(c2, "base commit"));
                        }
                    }
                    c2889aj02 = new C2889aj0(C3891ej0.e(g2, str8));
                    str3 = str4;
                } else {
                    c2889aj02 = new C2889aj0(AbstractC1815Rl1.g("Jab se maine clone kiya tab se '", str11, "' aage badh gayi hai (kisi aur ne push kiya hai). Main zabardasti push nahi karungi — uska kaam mit jayega. Ya to dobara clone karke changes phir se karao, ya nayi branch pe push karwa lo."));
                    str3 = "message";
                }
                if (c2889aj02 instanceof C3140bj0) {
                }
            }
        }
        str3 = "message";
        str = "";
        if (c2889aj02 instanceof C3140bj0) {
        }
    }
}
