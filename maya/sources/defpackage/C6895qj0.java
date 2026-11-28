package defpackage;

import android.content.Context;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: qj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6895qj0 implements InterfaceC6659pm2 {
    public static final C5744m71 d;
    public final Context a;
    public final C0868Ii1 b;
    public final List c;

    static {
        Pattern pattern = C5744m71.d;
        d = AbstractC7583tU.c("application/json");
    }

    public C6895qj0(Context context) {
        this.a = context;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(15L, timeUnit);
        this.b = AbstractC8195vw.d(c0764Hi1, 25L, timeUnit, c0764Hi1);
        this.c = TK.m("gitlab_list_projects", "gitlab_read_file", "gitlab_write_file", "gitlab_list_issues", "gitlab_create_issue");
    }

    public static OJ1 d(String str, String str2) {
        OJ1 g = AbstractC4244g8.g(str);
        g.c.p("Authorization", "Bearer ".concat(str2));
        return g;
    }

    public static String f(String str) {
        return AbstractC2396Xa2.s(URLEncoder.encode(str, "UTF-8"), "+", "%20", false);
    }

    public static String i(String str) {
        String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '/');
        return AbstractC2292Wa2.l(t0) != null ? t0 : f(t0);
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("gitlab_list_projects"), C0573Fm2.a("gitlab_read_file"), C0573Fm2.a("gitlab_write_file"), C0573Fm2.a("gitlab_list_issues"), C0573Fm2.a("gitlab_create_issue"));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C6395oj0 c6395oj0;
        int i;
        C6895qj0 c6895qj0;
        String str2;
        JSONObject jSONObject2;
        String str3;
        if (cs instanceof C6395oj0) {
            c6395oj0 = (C6395oj0) cs;
            int i2 = c6395oj0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6395oj0.V = i2 - Integer.MIN_VALUE;
                Object obj = c6395oj0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6395oj0.V;
                if (i != 0) {
                    LX2.c(obj);
                    WP k = WP.c.k(this.a);
                    c6395oj0.Q = this;
                    c6395oj0.R = str;
                    c6395oj0.S = jSONObject;
                    c6395oj0.V = 1;
                    obj = k.a("gitlab", c6395oj0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6895qj0 = this;
                    str2 = str;
                    jSONObject2 = jSONObject;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    JSONObject jSONObject3 = c6395oj0.S;
                    String str4 = c6395oj0.R;
                    C6895qj0 c6895qj02 = c6395oj0.Q;
                    LX2.c(obj);
                    str2 = str4;
                    jSONObject2 = jSONObject3;
                    c6895qj0 = c6895qj02;
                }
                str3 = (String) obj;
                if (str3 != null) {
                    return AbstractC8195vw.s("success", "message", "GitLab connect nahi hai. Settings → Connectors se token daal do.", false);
                }
                LV lv = AbstractC7349sY.b;
                C6645pj0 c6645pj0 = new C6645pj0(str2, c6895qj0, str3, jSONObject2, null);
                c6395oj0.Q = null;
                c6395oj0.R = null;
                c6395oj0.S = null;
                c6395oj0.V = 2;
                obj = KX2.h(lv, c6645pj0, c6395oj0);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c6395oj0 = new C6395oj0(this, cs);
        Object obj2 = c6395oj0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6395oj0.V;
        if (i != 0) {
        }
        str3 = (String) obj2;
        if (str3 != null) {
        }
    }

    public final String e(String str, String str2) {
        String optString;
        JSONObject g = g("https://gitlab.com/api/v4/projects/".concat(i(str2)), str);
        if (g == null || (optString = g.optString("default_branch")) == null || !(!AbstractC2396Xa2.p(optString))) {
            return null;
        }
        return optString;
    }

    public final JSONObject g(String str, String str2) {
        Object rk1;
        YE1 ye1;
        try {
            JK1 f = this.b.b(d(str, str2).a()).f();
            try {
                rk1 = (f.c() && (ye1 = f.T) != null) ? new JSONObject(ye1.y()) : null;
                PZ2.s(f, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(f, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            rk1 = new RK1(th3);
        }
        return (JSONObject) (rk1 instanceof RK1 ? null : rk1);
    }

    public final JSONArray h(String str, String str2) {
        Object rk1;
        YE1 ye1;
        try {
            JK1 f = this.b.b(d(str, str2).a()).f();
            try {
                rk1 = (f.c() && (ye1 = f.T) != null) ? new JSONArray(ye1.y()) : null;
                PZ2.s(f, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(f, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            rk1 = new RK1(th3);
        }
        return (JSONArray) (rk1 instanceof RK1 ? null : rk1);
    }

    public final JSONObject j(String str, String str2, String str3, JSONObject jSONObject) {
        Object rk1;
        YE1 ye1;
        try {
            OJ1 d2 = d(str2, str3);
            String jSONObject2 = jSONObject.toString();
            C5744m71 c5744m71 = d;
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
            byte[] bytes = jSONObject2.getBytes(charset);
            int length = bytes.length;
            AbstractC1013Js2.c(bytes.length, 0, length);
            d2.d(str, new RJ1(c5744m71, length, bytes, 0));
            JK1 f = this.b.b(d2.a()).f();
            try {
                rk1 = (f.c() && (ye1 = f.T) != null) ? new JSONObject(ye1.y()) : null;
                PZ2.s(f, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(f, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            rk1 = new RK1(th3);
        }
        return (JSONObject) (rk1 instanceof RK1 ? null : rk1);
    }
}
