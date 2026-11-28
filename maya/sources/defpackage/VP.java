package defpackage;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class VP extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ WP S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VP(String str, WP wp, String str2, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = wp;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((VP) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new VP(this.R, this.S, this.T, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:178:0x02a9, code lost:
    
        if (r0 != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r2 != null) goto L29;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x001a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014a  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        RK1 rk1;
        JSONObject optJSONObject;
        String optString;
        JK1 f;
        RK1 rk12;
        JSONObject optJSONObject2;
        String optString2;
        String optString3;
        Object rk13;
        JK1 f2;
        String str;
        Object rk14;
        JSONObject jSONObject;
        JSONObject optJSONObject3;
        JSONObject optJSONObject4;
        YE1 ye1;
        JSONObject optJSONObject5;
        JSONObject optJSONObject6;
        JSONObject optJSONObject7;
        LX2.c(obj);
        String str2 = this.R;
        int hashCode = str2.hashCode();
        EG eg = EG.l0;
        String str3 = this.T;
        WP wp = this.S;
        switch (hashCode) {
            case -1360467711:
                if (!str2.equals("telegram")) {
                    return null;
                }
                String g = AbstractC1815Rl1.g("https://api.telegram.org/bot", str3, "/getMe");
                C7363sb1 c7363sb1 = WP.c;
                wp.getClass();
                try {
                    C0868Ii1 c0868Ii1 = wp.b;
                    OJ1 oj1 = new OJ1();
                    oj1.f(g);
                    f = c0868Ii1.b(oj1.a()).f();
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                try {
                    YE1 ye12 = f.T;
                    if (ye12 != null) {
                        JSONObject jSONObject2 = new JSONObject(ye12.y());
                        boolean optBoolean = jSONObject2.optBoolean("ok");
                        rk12 = jSONObject2;
                        break;
                    }
                    rk12 = null;
                    PZ2.s(f, null);
                    rk1 = rk12;
                    boolean z = rk1 instanceof RK1;
                    Object obj2 = rk1;
                    if (z) {
                        obj2 = null;
                    }
                    JSONObject jSONObject3 = (JSONObject) obj2;
                    if (jSONObject3 == null || (optJSONObject = jSONObject3.optJSONObject("result")) == null || (optString = optJSONObject.optString("username")) == null) {
                        return null;
                    }
                    if (!(!AbstractC2396Xa2.p(optString))) {
                        optString = null;
                    }
                    if (optString != null) {
                        return "@".concat(optString);
                    }
                    return null;
                } finally {
                    try {
                        throw th;
                    } finally {
                        PZ2.s(f, th);
                    }
                }
            case -1250311805:
                if (!str2.equals("gdrive")) {
                    return null;
                }
                C7363sb1 c7363sb12 = WP.c;
                JSONObject h = wp.h("https://www.googleapis.com/drive/v3/about?fields=user", str3, eg);
                if (h == null || (optJSONObject2 = h.optJSONObject("user")) == null) {
                    return null;
                }
                optString2 = optJSONObject2.optString("emailAddress");
                if (AbstractC2396Xa2.p(optString2)) {
                    optString2 = optJSONObject2.optString("displayName");
                }
                if (optString2 == null || !(!AbstractC2396Xa2.p(optString2))) {
                    return null;
                }
                return optString2;
            case -1245635613:
                if (!str2.equals("github")) {
                    return null;
                }
                C7363sb1 c7363sb13 = WP.c;
                JSONObject h2 = wp.h("https://api.github.com/user", str3, eg);
                if (h2 == null || (optString3 = h2.optString("login")) == null || !(!AbstractC2396Xa2.p(optString3))) {
                    return null;
                }
                return optString3;
            case -1245632389:
                if (!str2.equals("gitlab")) {
                    return null;
                }
                C7363sb1 c7363sb14 = WP.c;
                JSONObject h3 = wp.h("https://gitlab.com/api/v4/user", str3, eg);
                if (h3 == null || (optString3 = h3.optString("username")) == null || !(!AbstractC2396Xa2.p(optString3))) {
                    return null;
                }
                return optString3;
            case -1150156156:
                if (!str2.equals("todoist")) {
                    return null;
                }
                C7363sb1 c7363sb15 = WP.c;
                wp.getClass();
                try {
                    OJ1 oj12 = new OJ1();
                    oj12.f("https://api.todoist.com/rest/v2/projects");
                    oj12.c.p("Authorization", "Bearer " + str3);
                    f2 = wp.b.b(oj12.a()).f();
                } catch (Throwable th2) {
                    rk13 = new RK1(th2);
                }
                try {
                    boolean c = f2.c();
                    PZ2.s(f2, null);
                    rk13 = Boolean.valueOf(c);
                    Object obj3 = Boolean.FALSE;
                    if (rk13 instanceof RK1) {
                        rk13 = obj3;
                    }
                    if (((Boolean) rk13).booleanValue()) {
                        return "Todoist";
                    }
                    return null;
                } finally {
                }
            case -1102672091:
                if (!str2.equals("linear")) {
                    return null;
                }
                C7363sb1 c7363sb16 = WP.c;
                wp.getClass();
                try {
                    String jSONObject4 = new JSONObject().put("query", "{ viewer { name email } }").toString();
                    C5744m71 c5744m71 = WP.e;
                    Charset charset = GC.a;
                    if (c5744m71 != null) {
                        Charset a = c5744m71.a(null);
                        if (a == null) {
                            Pattern pattern = C5744m71.d;
                            c5744m71 = AbstractC7583tU.d(c5744m71 + "; charset=utf-8");
                        } else {
                            charset = a;
                        }
                    }
                    byte[] bytes = jSONObject4.getBytes(charset);
                    int length = bytes.length;
                    str = "name";
                    try {
                        AbstractC1013Js2.c(bytes.length, 0, length);
                        RJ1 rj1 = new RJ1(c5744m71, length, bytes, 0);
                        OJ1 oj13 = new OJ1();
                        oj13.f("https://api.linear.app/graphql");
                        oj13.c.p("Authorization", str3);
                        oj13.c.p("Content-Type", "application/json");
                        oj13.d("POST", rj1);
                        JK1 f3 = wp.b.b(oj13.a()).f();
                        try {
                            rk14 = (f3.c() && (ye1 = f3.T) != null) ? new JSONObject(ye1.y()) : null;
                            PZ2.s(f3, null);
                        } finally {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        rk14 = new RK1(th);
                        if (rk14 instanceof RK1) {
                        }
                        jSONObject = (JSONObject) rk14;
                        return jSONObject != null ? null : null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str = "name";
                }
                if (rk14 instanceof RK1) {
                    rk14 = null;
                }
                jSONObject = (JSONObject) rk14;
                if (jSONObject != null || (optJSONObject3 = jSONObject.optJSONObject("data")) == null || (optJSONObject4 = optJSONObject3.optJSONObject("viewer")) == null) {
                    return null;
                }
                optString2 = optJSONObject4.optString("email");
                if (AbstractC2396Xa2.p(optString2)) {
                    optString2 = optJSONObject4.optString(str);
                }
                if (optString2 == null || !(!AbstractC2396Xa2.p(optString2))) {
                    return null;
                }
                return optString2;
            case -1039689643:
                if (!str2.equals("notion")) {
                    return null;
                }
                EG eg2 = EG.m0;
                C7363sb1 c7363sb17 = WP.c;
                JSONObject h4 = wp.h("https://api.notion.com/v1/users/me", str3, eg2);
                if (h4 != null && (optJSONObject5 = h4.optJSONObject("bot")) != null && (optJSONObject6 = optJSONObject5.optJSONObject("owner")) != null && (optJSONObject7 = optJSONObject6.optJSONObject("user")) != null && (optString2 = optJSONObject7.optString("name")) != null) {
                    if (!(!AbstractC2396Xa2.p(optString2))) {
                        optString2 = null;
                        break;
                    }
                }
                if (h4 == null || (optString2 = h4.optString("name")) == null || !(!AbstractC2396Xa2.p(optString2))) {
                    optString2 = null;
                }
                if (optString2 == null) {
                    if (h4 != null) {
                        return "Notion workspace";
                    }
                    return null;
                }
                return optString2;
            case -819957305:
                if (!str2.equals("vercel")) {
                    return null;
                }
                C7363sb1 c7363sb18 = WP.c;
                if (wp.h("https://api.vercel.com/v9/projects?limit=1", str3, eg) != null) {
                    return "Vercel";
                }
                return null;
            default:
                return null;
        }
    }
}
