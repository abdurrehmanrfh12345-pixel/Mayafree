package defpackage;

import java.io.File;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ld, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1158Ld {
    public final String a;
    public final int b;
    public final boolean c;
    public final String d;
    public volatile String e;
    public final C0868Ii1 f;

    public /* synthetic */ C1158Ld(int i, int i2, String str, String str2) {
        this((i2 & 4) != 0 ? 2048 : i, str, str2, false);
    }

    public final String a(String str, String str2) {
        return c(str, new JSONArray().put(new JSONObject().put("type", "text").put("text", str2)), this.c);
    }

    public final String b(String str) {
        String str2;
        try {
            d(str);
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("content");
            StringBuilder sb = new StringBuilder();
            if (optJSONArray != null) {
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject != null && TX2.b(optJSONObject.optString("type"), "text")) {
                        sb.append(optJSONObject.optString("text"));
                    }
                }
            }
            String obj = AbstractC1564Pa2.s0(sb.toString()).toString();
            if (obj.length() != 0) {
                return obj;
            }
            String optString = new JSONObject(str).optString("stop_reason");
            if (TX2.b(optString, "refusal")) {
                str2 = "refused by safety filter";
            } else if (AbstractC2396Xa2.p(optString)) {
                str2 = "empty content";
            } else {
                str2 = "empty content (stop=" + optString + ")";
            }
            this.e = str2;
            return null;
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            this.e = "parse failed: ".concat(message);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c(String str, JSONArray jSONArray, boolean z) {
        String message;
        OJ1 oj1;
        C5744m71 c;
        byte[] bytes;
        int length;
        Throwable th;
        String y;
        JSONArray jSONArray2 = jSONArray;
        if (!(!AbstractC2396Xa2.p(this.a))) {
            this.e = "no key";
            return null;
        }
        this.e = null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("model", this.d);
        jSONObject.put("max_tokens", this.b);
        if (z) {
            JSONObject q = AbstractC8195vw.q("type", "enabled");
            int i = this.b / 2;
            if (i < 1024) {
                i = 1024;
            }
            jSONObject.put("thinking", q.put("budget_tokens", i));
        }
        if (!AbstractC2396Xa2.p(str)) {
            JSONArray jSONArray3 = new JSONArray();
            JSONObject r = AbstractC8195vw.r("type", "text", "text", str);
            if (str.length() >= 4000) {
                r.put("cache_control", new JSONObject().put("type", "ephemeral"));
            }
            jSONObject.put("system", jSONArray3.put(r));
        }
        jSONObject.put("messages", new JSONArray().put(new JSONObject().put("role", "user").put("content", jSONArray2)));
        String jSONObject2 = jSONObject.toString();
        try {
            oj1 = new OJ1();
            oj1.f("https://api.anthropic.com/v1/messages");
            oj1.c.p("x-api-key", this.a);
            oj1.c.p("anthropic-version", "2023-06-01");
            oj1.c.p("content-type", "application/json");
            Pattern pattern = C5744m71.d;
            c = AbstractC7583tU.c("application/json");
            Charset charset = GC.a;
            Charset a = c.a(null);
            if (a == null) {
                c = AbstractC7583tU.d(c + "; charset=utf-8");
            } else {
                charset = a;
            }
            bytes = jSONObject2.getBytes(charset);
            length = bytes.length;
        } catch (Exception e) {
            e = e;
            jSONArray2 = null;
        }
        try {
            try {
                AbstractC1013Js2.c(bytes.length, 0, length);
                oj1.d("POST", new RJ1(c, length, bytes, 0));
                JK1 f = this.f.b(oj1.a()).f();
                try {
                    YE1 ye1 = f.T;
                    if (ye1 != null) {
                        try {
                            y = ye1.y();
                        } catch (Throwable th2) {
                            th = th2;
                            jSONArray2 = null;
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
                    if (f.c()) {
                        String b = b(y);
                        PZ2.s(f, null);
                        return b;
                    }
                    if (f.Q == 400 && z && AbstractC1564Pa2.x(y, "thinking", true)) {
                        String c2 = c(str, jSONArray2, false);
                        PZ2.s(f, null);
                        return c2;
                    }
                    this.e = "HTTP " + f.Q + ": " + AbstractC1564Pa2.p0(160, y);
                    AbstractC1564Pa2.p0(200, y);
                    PZ2.s(f, null);
                    return null;
                } catch (Throwable th4) {
                    jSONArray2 = null;
                    th = th4;
                }
            } catch (Exception e2) {
                e = e2;
                message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                this.e = "exception: ".concat(message);
                return jSONArray2;
            }
        } catch (Exception e3) {
            e = e3;
            jSONArray2 = null;
            message = e.getMessage();
            if (message == null) {
            }
            this.e = "exception: ".concat(message);
            return jSONArray2;
        }
    }

    public final void d(String str) {
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("usage");
            if (optJSONObject == null) {
                return;
            }
            int optInt = optJSONObject.optInt("cache_read_input_tokens", 0);
            int optInt2 = optJSONObject.optInt("cache_creation_input_tokens", 0);
            int optInt3 = optJSONObject.optInt("input_tokens", 0);
            if (optInt == 0 && optInt2 == 0) {
                return;
            }
            File file = W5.a;
            W5.c("  CACHE " + this.d + ": read=" + optInt + " written=" + optInt2 + " uncached=" + optInt3);
        } catch (Throwable unused) {
        }
    }

    public C1158Ld(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = AbstractC2396Xa2.p(str2) ? "claude-haiku-4-5" : str2;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(15L, timeUnit);
        this.f = AbstractC8195vw.d(c0764Hi1, 90L, timeUnit, c0764Hi1);
    }
}
