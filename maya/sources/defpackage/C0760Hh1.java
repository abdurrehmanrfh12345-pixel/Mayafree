package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Hh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0760Hh1 implements InterfaceC6659pm2 {
    public static final C5744m71 d;
    public final Context a;
    public final C0868Ii1 b;
    public final List c;

    static {
        Pattern pattern = C5744m71.d;
        d = AbstractC7583tU.c("application/json");
    }

    public C0760Hh1(Context context) {
        this.a = context;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(15L, timeUnit);
        this.b = AbstractC8195vw.d(c0764Hi1, 25L, timeUnit, c0764Hi1);
        this.c = TK.m("notion_search", "notion_read_page", "notion_create_page", "notion_append_text");
    }

    public static OJ1 d(String str, String str2) {
        OJ1 g = AbstractC4244g8.g(str);
        g.c.p("Authorization", "Bearer ".concat(str2));
        g.c.p("Notion-Version", "2022-06-28");
        g.c.p("Content-Type", "application/json");
        return g;
    }

    public static JSONObject e(C6510pB1 c6510pB1, String str) {
        Object rk1;
        String str2;
        int l = c6510pB1.l();
        Integer num = (Integer) c6510pB1.O;
        int intValue = num != null ? num.intValue() : 0;
        try {
            String str3 = (String) c6510pB1.P;
            if (str3 == null) {
                str3 = "";
            }
            rk1 = new JSONObject(str3).optString("message");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str4 = (String) rk1;
        String k = q13.k(2, l, str, intValue, str4 == null ? "" : str4, false, 32);
        switch (AbstractC8195vw.C(l)) {
            case 0:
                str2 = "unreachable";
                break;
            case 1:
            case 2:
                str2 = "unauthorized";
                break;
            case 3:
                str2 = "not_found";
                break;
            case 4:
                str2 = "rate_limited";
                break;
            case 5:
            case 7:
                str2 = "error";
                break;
            case 6:
                str2 = "server_down";
                break;
            default:
                throw new RuntimeException();
        }
        JSONObject s = AbstractC8195vw.s("success", "message", k, false);
        if (!AbstractC2396Xa2.p(str2)) {
            s.put("_reason", str2);
        }
        return s;
    }

    public static String f(JSONArray jSONArray) {
        if (jSONArray == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            String optString = optJSONObject != null ? optJSONObject.optString("plain_text") : null;
            if (optString == null) {
                optString = "";
            }
            sb.append(optString);
        }
        return sb.toString();
    }

    public static JSONArray g(String str) {
        List e0 = AbstractC1564Pa2.e0(AbstractC1564Pa2.s0(str).toString(), new String[]{"\n\n"});
        ArrayList arrayList = new ArrayList();
        for (Object obj : e0) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            JSONObject r = AbstractC8195vw.r("object", "block", "type", "paragraph");
            r.put("paragraph", new JSONObject().put("rich_text", new JSONArray().put(j(AbstractC1564Pa2.s0(str2).toString()))));
            jSONArray.put(r);
        }
        if (jSONArray.length() == 0) {
            JSONObject r2 = AbstractC8195vw.r("object", "block", "type", "paragraph");
            r2.put("paragraph", new JSONObject().put("rich_text", new JSONArray().put(j(AbstractC1564Pa2.s0(str).toString()))));
            jSONArray.put(r2);
        }
        return jSONArray;
    }

    public static JSONObject h(C6510pB1 c6510pB1) {
        Object rk1;
        try {
            String str = (String) c6510pB1.P;
            if (str == null) {
                str = "";
            }
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        return (JSONObject) rk1;
    }

    public static JSONObject j(String str) {
        JSONObject k = AT0.k("type", "text");
        k.put("text", new JSONObject().put("content", AbstractC1564Pa2.p0(1990, str)));
        return k;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("notion_search"), C0573Fm2.a("notion_read_page"), C0573Fm2.a("notion_create_page"), C0573Fm2.a("notion_append_text"));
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
        C0552Fh1 c0552Fh1;
        int i;
        C0760Hh1 c0760Hh1;
        String str2;
        JSONObject jSONObject2;
        String str3;
        if (cs instanceof C0552Fh1) {
            c0552Fh1 = (C0552Fh1) cs;
            int i2 = c0552Fh1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0552Fh1.V = i2 - Integer.MIN_VALUE;
                Object obj = c0552Fh1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0552Fh1.V;
                if (i != 0) {
                    LX2.c(obj);
                    WP k = WP.c.k(this.a);
                    c0552Fh1.Q = this;
                    c0552Fh1.R = str;
                    c0552Fh1.S = jSONObject;
                    c0552Fh1.V = 1;
                    obj = k.a("notion", c0552Fh1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0760Hh1 = this;
                    str2 = str;
                    jSONObject2 = jSONObject;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    JSONObject jSONObject3 = c0552Fh1.S;
                    String str4 = c0552Fh1.R;
                    C0760Hh1 c0760Hh12 = c0552Fh1.Q;
                    LX2.c(obj);
                    str2 = str4;
                    jSONObject2 = jSONObject3;
                    c0760Hh1 = c0760Hh12;
                }
                str3 = (String) obj;
                if (str3 != null) {
                    return AbstractC8195vw.s("success", "message", "Notion connect nahi hai. Settings → Connectors se Notion link kar do.", false);
                }
                LV lv = AbstractC7349sY.b;
                C0656Gh1 c0656Gh1 = new C0656Gh1(str2, c0760Hh1, str3, jSONObject2, null);
                c0552Fh1.Q = null;
                c0552Fh1.R = null;
                c0552Fh1.S = null;
                c0552Fh1.V = 2;
                obj = KX2.h(lv, c0656Gh1, c0552Fh1);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c0552Fh1 = new C0552Fh1(this, cs);
        Object obj2 = c0552Fh1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0552Fh1.V;
        if (i != 0) {
        }
        str3 = (String) obj2;
        if (str3 != null) {
        }
    }

    public final C6510pB1 i(String str, String str2, String str3, JSONObject jSONObject) {
        OJ1 d2 = d(str2, str3);
        String jSONObject2 = jSONObject.toString();
        Charset charset = GC.a;
        C5744m71 c5744m71 = d;
        if (c5744m71 != null) {
            Charset a = c5744m71.a(null);
            if (a == null) {
                Pattern pattern = C5744m71.d;
                c5744m71 = AbstractC8195vw.c(c5744m71, "; charset=utf-8");
            } else {
                charset = a;
            }
        }
        byte[] bytes = jSONObject2.getBytes(charset);
        int length = bytes.length;
        AbstractC1013Js2.c(bytes.length, 0, length);
        d2.d(str, new RJ1(c5744m71, length, bytes, 0));
        return AbstractC4586hU2.b(this.b, d2.a());
    }
}
