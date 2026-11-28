package defpackage;

import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: kK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5295kK0 {
    public volatile String a;
    public final C0868Ii1 b;

    public AbstractC5295kK0() {
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(15L, timeUnit);
        this.b = AbstractC8195vw.d(c0764Hi1, 60L, timeUnit, c0764Hi1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01da  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.nio.charset.Charset, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(AbstractC5295kK0 abstractC5295kK0, JSONArray jSONArray) {
        String message;
        C5744m71 c5744m71;
        JK1 f;
        Throwable th;
        String y;
        int i;
        AbstractC5295kK0 abstractC5295kK02 = abstractC5295kK0;
        String str = "application/json";
        ?? r4 = 0;
        if (!abstractC5295kK0.i()) {
            abstractC5295kK02.a = "no key";
            return null;
        }
        abstractC5295kK02.a = null;
        boolean h = abstractC5295kK0.h();
        int i2 = 0;
        int i3 = 0;
        boolean z = true;
        while (i3 < 3) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("model", abstractC5295kK0.g());
            if (z) {
                jSONObject.put("temperature", 0.6d);
            }
            Integer f2 = abstractC5295kK0.f();
            if (f2 != null) {
                jSONObject.put("max_tokens", f2.intValue());
            }
            if (h) {
                jSONObject.put("reasoning_effort", "medium");
            }
            jSONObject.put("messages", jSONArray);
            String jSONObject2 = jSONObject.toString();
            try {
                OJ1 oj1 = new OJ1();
                oj1.f(abstractC5295kK0.d());
                oj1.c.p("Authorization", "Bearer " + abstractC5295kK0.c());
                oj1.c.p("Content-Type", "application/json");
                for (Map.Entry entry : abstractC5295kK0.e().entrySet()) {
                    oj1.c((String) entry.getKey(), (String) entry.getValue());
                }
                Pattern pattern = C5744m71.d;
                C5744m71 c = AbstractC7583tU.c("application/json");
                Charset charset = GC.a;
                Charset a = c.a(r4);
                if (a == null) {
                    c5744m71 = AbstractC7583tU.d(c + "; charset=utf-8");
                } else {
                    charset = a;
                    c5744m71 = c;
                }
                byte[] bytes = jSONObject2.getBytes(charset);
                int length = bytes.length;
                try {
                    AbstractC1013Js2.c(bytes.length, i2, length);
                    oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
                    abstractC5295kK02 = abstractC5295kK0;
                } catch (Exception e) {
                    e = e;
                    abstractC5295kK02 = abstractC5295kK0;
                }
                try {
                    try {
                        f = abstractC5295kK02.b.b(oj1.a()).f();
                        try {
                            YE1 ye1 = f.T;
                            if (ye1 != null) {
                                try {
                                    y = ye1.y();
                                } catch (Throwable th2) {
                                    th = th2;
                                    str = null;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        PZ2.s(f, th);
                                        throw th3;
                                    }
                                }
                            } else {
                                y = null;
                            }
                            if (y == null) {
                                y = "";
                            }
                        } catch (Throwable th4) {
                            str = null;
                            th = th4;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        abstractC5295kK02.a = "exception: ".concat(message);
                        return str;
                    }
                } catch (Exception e3) {
                    e = e3;
                    str = null;
                    message = e.getMessage();
                    if (message == null) {
                    }
                    abstractC5295kK02.a = "exception: ".concat(message);
                    return str;
                }
            } catch (Exception e4) {
                e = e4;
                str = r4;
            }
            if (f.c()) {
                String obj = AbstractC1564Pa2.s0(new JSONObject(y).getJSONArray("choices").getJSONObject(0).getJSONObject("message").optString("content")).toString();
                if (AbstractC2396Xa2.p(obj)) {
                    obj = null;
                }
                if (obj != null) {
                    PZ2.s(f, null);
                    return obj;
                }
                abstractC5295kK02.a = "empty content";
                str = null;
                PZ2.s(f, null);
                return str;
            }
            if (f.Q != 400 || !z || !AbstractC1564Pa2.x(y, "temperature", true)) {
                if (f.Q == 400 && h) {
                    i = 1;
                    if (AbstractC1564Pa2.x(y, "reasoning", true)) {
                        abstractC5295kK02.a = "HTTP 400 on reasoning_effort — retried without it";
                        h = false;
                    }
                }
                abstractC5295kK02.a = "HTTP " + f.Q + ": " + AbstractC1564Pa2.p0(120, y);
                AbstractC1564Pa2.p0(200, y);
                PZ2.s(f, null);
                return null;
            }
            abstractC5295kK02.a = "HTTP 400 on temperature — retried without it";
            i = 1;
            z = false;
            PZ2.s(f, null);
            i3 += i;
            r4 = 0;
            i2 = 0;
        }
        return r4;
    }

    public final String a(String str, String str2) {
        if (!i()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(j(str));
        jSONArray.put(new JSONObject().put("role", "user").put("content", str2));
        return b(this, jSONArray);
    }

    public abstract String c();

    public abstract String d();

    public Map e() {
        return I30.N;
    }

    public Integer f() {
        return null;
    }

    public abstract String g();

    public boolean h() {
        return false;
    }

    public final boolean i() {
        return !AbstractC2396Xa2.p(c());
    }

    public final JSONObject j(String str) {
        JSONObject q = AbstractC8195vw.q("role", "system");
        return (!AbstractC1564Pa2.x(d(), "openrouter.ai", true) || str.length() < 4000) ? q.put("content", str) : q.put("content", new JSONArray().put(AbstractC8195vw.A("type", "text", "text", str).put("cache_control", new JSONObject().put("type", "ephemeral"))));
    }
}
