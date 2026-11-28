package defpackage;

import java.io.InterruptedIOException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Wl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2335Wl1 implements InterfaceC3374cf0 {
    public static final C5744m71 e;
    public final String a;
    public final String b;
    public final C0868Ii1 c;
    public final C0868Ii1 d;

    static {
        Pattern pattern = C5744m71.d;
        e = AbstractC7583tU.c("application/json");
    }

    public C2335Wl1(String str, String str2, C0868Ii1 c0868Ii1) {
        this.a = str2;
        this.b = AbstractC1564Pa2.Z(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str).toString(), '/'), "/chat/completions");
        C0764Hi1 a = c0868Ii1.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        a.a(10000L, timeUnit);
        this.c = new C0868Ii1(a);
        C0764Hi1 a2 = c0868Ii1.a();
        a2.a(8000L, timeUnit);
        this.d = new C0868Ii1(a2);
    }

    public final String a() {
        YE1 ye1;
        OJ1 oj1 = new OJ1();
        oj1.f(this.b + "/models?max_price=0&supported_parameters=tools");
        IW1.g.getClass();
        String str = this.a;
        if (UU1.f(str)) {
            oj1.c.p("Authorization", "Bearer ".concat(str));
        }
        try {
            JK1 f = this.c.b(oj1.a()).f();
            try {
                String y = (!f.c() || (ye1 = f.T) == null) ? null : ye1.y();
                PZ2.s(f, null);
                return y;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(f, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final EnumC3875ef0 b(String str) {
        C2335Wl1 c2335Wl1 = this;
        IW1.g.getClass();
        String str2 = c2335Wl1.a;
        if (!UU1.f(str2)) {
            return EnumC3875ef0.U;
        }
        ?? r3 = 0;
        int i = 0;
        boolean z = true;
        while (i < 2) {
            OJ1 oj1 = new OJ1();
            oj1.f(c2335Wl1.b + "/chat/completions");
            oj1.c.p("Authorization", "Bearer ".concat(str2));
            oj1.c.p("Content-Type", "application/json");
            oj1.c.p("HTTP-Referer", "https://getmaya.online");
            oj1.c.p("X-Title", "Maya Android");
            JSONObject put = new JSONObject().put("type", "function").put("function", AbstractC8195vw.A("name", "set_torch", "description", "Turn the phone's torch (flashlight) on or off.").put("parameters", AbstractC8195vw.q("type", "object").put("properties", new JSONObject().put("on", AbstractC8195vw.A("type", "boolean", "description", "true = on, false = off"))).put("required", new JSONArray().put("on"))));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("model", str);
            jSONObject.put("max_tokens", 200);
            jSONObject.put("temperature", (int) r3);
            jSONObject.put("messages", new JSONArray().put(new JSONObject().put("role", "system").put("content", "You control a phone through tools. When the user asks for something a tool does, call that tool. Do not answer in words instead.")).put(new JSONObject().put("role", "user").put("content", "Torch on kar do.")));
            jSONObject.put("tools", new JSONArray().put(put));
            if (z) {
                jSONObject.put("reasoning", new JSONObject().put("enabled", (boolean) r3));
            }
            String jSONObject2 = jSONObject.toString();
            Charset charset = GC.a;
            C5744m71 c5744m71 = e;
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
            int i2 = i;
            AbstractC1013Js2.c(bytes.length, (long) r3, length);
            oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
            try {
                JK1 f = this.d.b(oj1.a()).f();
                try {
                    int i3 = f.Q;
                    YE1 ye1 = f.T;
                    String y = ye1 != null ? ye1.y() : null;
                    if (y == null) {
                        y = "";
                    }
                    String p0 = AbstractC1564Pa2.p0(8000, y);
                    PZ2.s(f, null);
                    if (!z || ((i3 != 400 && i3 != 422) || !AbstractC1564Pa2.x(p0, "reasoning", true))) {
                        return AbstractC5825mR2.f(i3, p0);
                    }
                    i = i2 + 1;
                    z = false;
                    c2335Wl1 = this;
                    r3 = 0;
                } finally {
                }
            } catch (InterruptedIOException unused) {
                return EnumC3875ef0.Q;
            } catch (Exception unused2) {
                return EnumC3875ef0.V;
            }
        }
        return EnumC3875ef0.P;
    }
}
