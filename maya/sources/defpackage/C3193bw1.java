package defpackage;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: bw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3193bw1 {
    public static final C5744m71 i;
    public final int a;
    public final String b;
    public final Integer c;
    public final InterfaceC1024Jv1 d;
    public final String e;
    public final InterfaceC0439Ef0 f;
    public volatile String g;
    public volatile boolean h;

    static {
        Pattern pattern = C5744m71.d;
        i = AbstractC7583tU.c("application/json");
    }

    public C3193bw1(int i2, String str, Integer num, int i3) {
        i2 = (i3 & 1) != 0 ? 2 : i2;
        num = (i3 & 4) != 0 ? null : num;
        C1543Ov1 c1543Ov1 = C1543Ov1.a;
        String f = C1543Ov1.f();
        C6864qb1 c6864qb1 = C6864qb1.k0;
        this.a = i2;
        this.b = str;
        this.c = num;
        this.d = c1543Ov1;
        this.e = f;
        this.f = c6864qb1;
    }

    public static String c(AbstractC6829qS2 abstractC6829qS2) {
        long j;
        if (abstractC6829qS2 instanceof C2167Uv1) {
            j = ((C2167Uv1) abstractC6829qS2).a;
        } else {
            if (!(abstractC6829qS2 instanceof C2271Vv1)) {
                return "";
            }
            j = ((C2271Vv1) abstractC6829qS2).a;
        }
        return AT0.e(j, " until ");
    }

    public final String a(String str, String str2) {
        return b(new JSONArray().put(new JSONObject().put("role", "system").put("content", str)).put(new JSONObject().put("role", "user").put("content", str2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v46 */
    public final String b(JSONArray jSONArray) {
        String g;
        String str;
        String str2;
        String str3;
        String str4;
        ?? r3;
        boolean z = false;
        this.h = false;
        if (this.e.length() == 0) {
            this.g = "plan refused: plan_not_configured (no relay in this build)";
            return null;
        }
        String j = AbstractC5894mj.j(this.e, "/chat/completions");
        String str5 = this.b;
        String s = str5 != null ? AS2.s(str5) : null;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i2 < 4) {
            AbstractC6329oS2 e = ((C1543Ov1) this.d).e();
            if (!(e instanceof C1231Lv1)) {
                if (!(e instanceof C1128Kv1)) {
                    throw new RuntimeException();
                }
                AbstractC6829qS2 abstractC6829qS2 = ((C1128Kv1) e).a;
                if (abstractC6829qS2 instanceof C2687Zv1) {
                    g = AbstractC1815Rl1.g("plan token exception: could not reach the relay (", AbstractC1564Pa2.p0(40, ((C2687Zv1) abstractC6829qS2).b), ")");
                } else if (abstractC6829qS2 instanceof C1959Sv1) {
                    int i3 = ((C1959Sv1) abstractC6829qS2).a;
                    g = AbstractC5894mj.i("plan busy (rate limit), retry after ", i3 < 3 ? 3 : i3, " s");
                } else {
                    g = AbstractC1815Rl1.g("plan refused: ", abstractC6829qS2.d(), c(abstractC6829qS2));
                }
                this.g = g;
                return null;
            }
            String str6 = ((C1231Lv1) e).a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("model", "deepseek-flash");
            jSONObject.put("stream", z);
            String str7 = s;
            jSONObject.put("temperature", 0.6d);
            Integer num = this.c;
            if (num != null) {
                jSONObject.put("max_tokens", num.intValue());
            }
            jSONObject.put("messages", jSONArray);
            String jSONObject2 = jSONObject.toString();
            OJ1 g2 = AbstractC4244g8.g(j);
            g2.c.p("Authorization", AbstractC5894mj.s("Bearer ", str6));
            g2.c.p("Content-Type", "application/json");
            g2.c.p("X-Maya-Purpose", AbstractC1815Rl1.c(this.a));
            if (str7 != null) {
                str = str7;
                g2.c.p("X-Maya-Task", str);
            } else {
                str = str7;
            }
            C5744m71 c5744m71 = i;
            Charset charset = GC.a;
            if (c5744m71 != null) {
                Charset a = c5744m71.a(null);
                str2 = str;
                if (a == null) {
                    Pattern pattern = C5744m71.d;
                    c5744m71 = AbstractC8195vw.c(c5744m71, "; charset=utf-8");
                } else {
                    charset = a;
                }
            } else {
                str2 = str;
            }
            byte[] bytes = jSONObject2.getBytes(charset);
            int length = bytes.length;
            String str8 = str2;
            String str9 = j;
            int i4 = i2;
            AbstractC1013Js2.c(bytes.length, 0, length);
            g2.d("POST", new RJ1(c5744m71, length, bytes, 0));
            try {
                try {
                    JK1 f = ((C0868Ii1) this.f.a()).b(g2.a()).f();
                    try {
                        YE1 ye1 = f.T;
                        String y = ye1 != null ? ye1.y() : null;
                        String str10 = "";
                        String str11 = y == null ? "" : y;
                        if (f.c()) {
                            InterfaceC1024Jv1 interfaceC1024Jv1 = this.d;
                            String d = f.S.d("X-Maya-Plan-Daily-Pct");
                            if (d == null) {
                                d = null;
                            }
                            Double p = AS2.p(d);
                            String d2 = f.S.d("X-Maya-Plan-Weekly-Pct");
                            if (d2 == null) {
                                d2 = null;
                            }
                            ((C1543Ov1) interfaceC1024Jv1).d(p, AS2.p(d2));
                            JSONObject jSONObject3 = new JSONObject(str11).getJSONArray("choices").getJSONObject(0);
                            this.h = TX2.b(jSONObject3.optString("finish_reason"), "length");
                            JSONObject optJSONObject = jSONObject3.optJSONObject("message");
                            String optString = optJSONObject != null ? optJSONObject.optString("content") : null;
                            if (optString != null) {
                                str10 = optString;
                            }
                            String obj = AbstractC1564Pa2.s0(str10).toString();
                            if (obj.length() != 0) {
                                this.g = null;
                                PZ2.s(f, null);
                                return obj;
                            }
                            try {
                                this.g = "empty content";
                                PZ2.s(f, null);
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    PZ2.s(f, th2);
                                    throw th3;
                                }
                            }
                        }
                        int i5 = f.Q;
                        String d3 = f.S.d("X-Maya-Relay");
                        if (d3 == null) {
                            d3 = null;
                        }
                        AbstractC8828yS2 i6 = AS2.i(str11, i5, TX2.b(d3, "1"));
                        if (i6 == null) {
                            this.g = "HTTP " + f.Q + ": " + AbstractC1564Pa2.p0(120, str11);
                            PZ2.s(f, null);
                            return null;
                        }
                        if (i6.equals(C6198nw1.a)) {
                            if (z2) {
                                this.g = "plan refused: a freshly minted bearer was refused too";
                                PZ2.s(f, null);
                                return null;
                            }
                            ((C1543Ov1) this.d).g(str6);
                            r3 = 0;
                            z2 = true;
                        } else if (i6 instanceof C6698pw1) {
                            if (z3) {
                                int i7 = ((C6698pw1) i6).a;
                                this.g = "plan busy (rate limit), retry after " + (i7 < 3 ? 3 : i7) + " s";
                                PZ2.s(f, null);
                                return null;
                            }
                            Thread.sleep(BU2.l(((C6698pw1) i6).a, 1, 8) * 1000);
                            r3 = 0;
                            z3 = true;
                        } else {
                            if (i6 instanceof C6448ow1) {
                                AbstractC6829qS2 abstractC6829qS22 = ((C6448ow1) i6).b;
                                if (abstractC6829qS22 != null) {
                                    ((C1543Ov1) this.d).m(abstractC6829qS22);
                                }
                                if (AbstractC2942aw1.a[((C6448ow1) i6).a.ordinal()] == 1) {
                                    str4 = "plan " + ((C6448ow1) i6).c + ": HTTP " + f.Q;
                                } else {
                                    str4 = "plan refused: " + ((C6448ow1) i6).c + c(((C6448ow1) i6).b);
                                }
                                this.g = str4;
                                PZ2.s(f, null);
                                return null;
                            }
                            r3 = 0;
                        }
                        try {
                            PZ2.s(f, r3);
                            i2 = i4 + 1;
                            z = false;
                            j = str9;
                            s = str8;
                        } catch (InterruptedException unused) {
                            str3 = r3;
                            Thread.currentThread().interrupt();
                            this.g = "exception: interrupted";
                            return str3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Exception e2) {
                    String message = e2.getMessage();
                    if (message == null) {
                        message = e2.getClass().getSimpleName();
                    }
                    this.g = "exception: ".concat(message);
                    return null;
                }
            } catch (InterruptedException unused2) {
                str3 = null;
            }
        }
        if (this.g != null) {
            return null;
        }
        this.g = "plan refused: gave up after 4 tries";
        return null;
    }
}
