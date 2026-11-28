package defpackage;

import android.content.Context;
import android.provider.Settings;
import com.getmaya.android.MayaApplication;
import java.io.File;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* renamed from: Yw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2586Yw0 {
    public static final C5744m71 a;
    public static final C0021Ae2 b;
    public static volatile String c;
    public static volatile long d;
    public static volatile String e;
    public static volatile String f;
    public static volatile String g;
    public static volatile long h;
    public static final Object i;
    public static final C0021Ae2 j;
    public static volatile String k;
    public static volatile long l;
    public static volatile AbstractC8848yX2 m;
    public static volatile C0611Fw0 n;
    public static volatile long o;
    public static volatile long p;

    static {
        Pattern pattern = C5744m71.d;
        a = AbstractC7583tU.c("application/json");
        b = new C0021Ae2(C0995Jo0.b0);
        e = "";
        g = "";
        i = new Object();
        j = new C0021Ae2(C0995Jo0.c0);
        k = "";
        m = new C1338Mw0("no ticket");
        p = 60000L;
    }

    public static boolean a() {
        return YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==").length() > 0;
    }

    public static String b(Context context) {
        Object rk1;
        try {
            rk1 = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str = (String) rk1;
        return str == null ? "" : str;
    }

    public static C0868Ii1 c() {
        return (C0868Ii1) b.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x01e7, code lost:
    
        r0 = r3.optString("error");
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(Context context, String str, long j2, boolean z) {
        String str2;
        Object rk1;
        AbstractC8848yX2 c1234Lw0;
        String b2 = b(context);
        if (b2.length() == 0 || b2.equals("unknown")) {
            m = new C1234Lw0("bad_device", "");
            return null;
        }
        int[] iArr = C1099Ko0.a;
        if (!C1099Ko0.b(str.concat("/v1/ticket"))) {
            m = new C1234Lw0("unentitled", "");
            return null;
        }
        long j3 = q13.S;
        if (j3 > 0) {
            long currentTimeMillis = System.currentTimeMillis() - j3;
            if (currentTimeMillis >= 0 && currentTimeMillis <= 240000) {
                str2 = q13.R;
                if (str2.length() != 0) {
                    m = new C1338Mw0("no lease yet");
                    return null;
                }
                String l2 = l(context, b2, str2, z);
                OJ1 oj1 = new OJ1();
                oj1.f(str.concat("/v1/ticket"));
                String valueOf = String.valueOf(System.currentTimeMillis() / 1000.0d);
                for (Map.Entry entry : CP0.f(new C1727Qp1("X-Ops-Device", b2), new C1727Qp1("X-Ops-Ts", valueOf), new C1727Qp1("X-Ops-Sig", e(valueOf, l2.getBytes(GC.a)))).entrySet()) {
                    oj1.c((String) entry.getKey(), (String) entry.getValue());
                }
                C5744m71 c5744m71 = a;
                Charset charset = GC.a;
                if (c5744m71 != null) {
                    Charset a2 = c5744m71.a(null);
                    if (a2 == null) {
                        Pattern pattern = C5744m71.d;
                        c5744m71 = AbstractC8195vw.c(c5744m71, "; charset=utf-8");
                    } else {
                        charset = a2;
                    }
                }
                byte[] bytes = l2.getBytes(charset);
                int length = bytes.length;
                AbstractC1013Js2.c(bytes.length, 0, length);
                oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
                try {
                    JK1 f2 = c().b(oj1.a()).f();
                    try {
                        n = new C0611Fw0(f2.Q, System.nanoTime());
                        YE1 ye1 = f2.T;
                        String y = ye1 != null ? ye1.y() : null;
                        if (y == null) {
                            y = "";
                        }
                        try {
                            rk1 = new JSONObject(y);
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        JSONObject jSONObject = (JSONObject) rk1;
                        if (f2.c() && jSONObject != null) {
                            String optString = jSONObject.optString("ticket");
                            if (optString.length() == 0) {
                                m = new C1338Mw0("no ticket in reply");
                                PZ2.s(f2, null);
                                return null;
                            }
                            c = optString;
                            d = j2 + jSONObject.optLong("expires_in_ms", 0L);
                            e = jSONObject.optString("tier", "free");
                            String optString2 = jSONObject.optString("voice_key");
                            if (optString2.length() <= 0) {
                                optString2 = null;
                            }
                            if (optString2 != null) {
                                g = optString2;
                                h = j2;
                            }
                            JSONObject optJSONObject = jSONObject.optJSONObject("live");
                            if (optJSONObject != null) {
                                String optString3 = optJSONObject.optString("token");
                                if (optString3.length() > 0) {
                                    f = optString3;
                                    optJSONObject.optLong("expires_at", 0L);
                                }
                            }
                            File file = W5.a;
                            W5.c("RELAY ticket ok tier=" + e + " ttl_ms=" + jSONObject.optLong("expires_in_ms", 0L) + " live=" + (f != null ? 1 : 0));
                            PZ2.s(f2, null);
                            return optString;
                        }
                        String str3 = null;
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (str3.length() == 0) {
                            c1234Lw0 = new C1338Mw0("HTTP " + f2.Q);
                        } else {
                            String optString4 = jSONObject != null ? jSONObject.optString("reason") : null;
                            if (optString4 == null) {
                                optString4 = "";
                            }
                            c1234Lw0 = new C1234Lw0(str3, optString4);
                        }
                        m = c1234Lw0;
                        if (!f2.c()) {
                            g = "";
                            h = 0L;
                        }
                        File file2 = W5.a;
                        int i2 = f2.Q;
                        if (str3.length() == 0) {
                            str3 = "-";
                        }
                        W5.c("RELAY ticket-denied code=" + i2 + " err=" + ((Object) str3));
                        PZ2.s(f2, null);
                        return null;
                    } finally {
                    }
                } catch (Exception e2) {
                    String message = e2.getMessage();
                    if (message == null) {
                        message = e2.getClass().getSimpleName();
                    }
                    m = new C1338Mw0(message);
                    return null;
                }
            }
        }
        str2 = "";
        if (str2.length() != 0) {
        }
    }

    public static String e(String str, byte[] bArr) {
        Object rk1;
        String g2 = YO2.g("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
        if (g2.length() == 0) {
            return "";
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            Charset charset = GC.a;
            mac.init(new SecretKeySpec(g2.getBytes(charset), "HmacSHA256"));
            mac.update(str.getBytes(charset));
            mac.update((byte) 46);
            mac.update(bArr);
            rk1 = AbstractC6140ni.y(mac.doFinal(), "", null, null, C7652tl0.s0, 30);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (String) (rk1 instanceof RK1 ? "" : rk1);
    }

    public static AI1 f(String str, String str2, String str3, boolean z) {
        AI1 e2;
        String g2 = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        if (g2.length() == 0) {
            return new C7537tI1("no_relay");
        }
        Context context = MayaApplication.N;
        Context context2 = MayaApplication.N;
        if (context2 == null) {
            return new C7537tI1("no_context");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("prompt", DI1.b(str));
        jSONObject.put("aspect", str2);
        if (DI1.c.e(str3)) {
            jSONObject.put("request_id", str3);
        }
        if (z) {
            jSONObject.put("premium", true);
        }
        String jSONObject2 = jSONObject.toString();
        long currentTimeMillis = System.currentTimeMillis();
        AbstractC9098zX2 n2 = n(context2, g2, "/v1/image", jSONObject2, (C0868Ii1) j.getValue());
        if (n2 instanceof C1650Pw0) {
            AbstractC7348sX2 i2 = i(((C1650Pw0) n2).b);
            if (i2 instanceof C0819Hw0) {
                e2 = new C8537xI1(((C0819Hw0) i2).a, 0);
            } else if (i2.equals(C0715Gw0.a)) {
                e2 = new C7537tI1("no_lease");
            } else {
                if (!(i2 instanceof C0923Iw0)) {
                    throw new RuntimeException();
                }
                e2 = new C9037zI1(((C0923Iw0) i2).a, 0);
            }
        } else if (n2 instanceof C1546Ow0) {
            C1546Ow0 c1546Ow0 = (C1546Ow0) n2;
            e2 = c1546Ow0.c ? new C6788qI1("reply too big") : new C9037zI1(c1546Ow0.b, 0);
        } else {
            if (!(n2 instanceof C1442Nw0)) {
                throw new RuntimeException();
            }
            C1442Nw0 c1442Nw0 = (C1442Nw0) n2;
            e2 = DI1.e(c1442Nw0.b, new String(c1442Nw0.c, GC.a));
        }
        File file = W5.a;
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        int i3 = 1 ^ (str3.length() == 0 ? 1 : 0);
        String str4 = z ? "premium=1 " : "";
        W5.c("RELAY image ms=" + currentTimeMillis2 + " rid=" + i3 + " " + str4 + h(e2));
        return e2;
    }

    public static AbstractC7098rX2 g(String str) {
        Object rk1;
        AbstractC7098rX2 c4788iI1;
        boolean e2 = DI1.b.e(str);
        AbstractC7098rX2 abstractC7098rX2 = C4035fI1.a;
        if (!e2) {
            return abstractC7098rX2;
        }
        String g2 = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        if (g2.length() == 0) {
            return new C4286gI1("no_relay");
        }
        Context context = MayaApplication.N;
        Context context2 = MayaApplication.N;
        if (context2 == null) {
            return new C4286gI1("no_context");
        }
        AbstractC9098zX2 n2 = n(context2, g2, "/v1/image/file/".concat(str), null, (C0868Ii1) j.getValue());
        if (n2 instanceof C1650Pw0) {
            AbstractC7348sX2 i2 = i(((C1650Pw0) n2).b);
            if (i2 instanceof C0819Hw0) {
                return new C4537hI1(((C0819Hw0) i2).a, 0);
            }
            if (i2.equals(C0715Gw0.a)) {
                return new C4286gI1("no_lease");
            }
            if (i2 instanceof C0923Iw0) {
                return new C4788iI1(((C0923Iw0) i2).a, 0);
            }
            throw new RuntimeException();
        }
        if (n2 instanceof C1546Ow0) {
            return new C4788iI1(((C1546Ow0) n2).b, 0);
        }
        if (!(n2 instanceof C1442Nw0)) {
            throw new RuntimeException();
        }
        C1442Nw0 c1442Nw0 = (C1442Nw0) n2;
        int i3 = c1442Nw0.b;
        byte[] bArr = c1442Nw0.c;
        String str2 = c1442Nw0.d;
        if (200 <= i3 && i3 < 300) {
            if (bArr.length >= 2048) {
                AbstractC2396Xa2.p(AbstractC1564Pa2.s0(AbstractC1564Pa2.l0(str2, ';', str2)).toString());
                c4788iI1 = new C3784eI1(bArr);
            } else {
                c4788iI1 = new C4788iI1(AbstractC5894mj.i("short body (", bArr.length, " bytes)"), i3);
            }
            return c4788iI1;
        }
        try {
            rk1 = new JSONObject(new String(bArr, GC.a)).optString("error");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = "";
        }
        String obj = AbstractC1564Pa2.s0((String) rk1).toString();
        if (!TX2.b(obj, "not_found") && (i3 != 404 || obj.length() != 0)) {
            abstractC7098rX2 = obj.length() == 0 ? new C4788iI1(AbstractC4244g8.j("http ", i3), i3) : new C4537hI1(AbstractC1564Pa2.p0(40, obj), i3);
        }
        return abstractC7098rX2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0046, code lost:
    
        if (r1 == null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String h(AI1 ai1) {
        String str;
        String str2;
        if (ai1 instanceof C8037vI1) {
            C8037vI1 c8037vI1 = (C8037vI1) ai1;
            int length = c8037vI1.a.length;
            int i2 = (c8037vI1.d.length() == 0 ? 1 : 0) ^ 1;
            BI1 bi1 = c8037vI1.c;
            if (bi1 != null) {
                str2 = "day=" + bi1.a + "/" + bi1.b + " week=" + bi1.c + "/" + bi1.d;
            }
            str2 = "quota=-";
            StringBuilder sb = new StringBuilder("ok aspect=");
            AbstractC6454oy.h(length, c8037vI1.b, " bytes=", " id=", sb);
            sb.append(i2);
            sb.append(" again=");
            sb.append(c8037vI1.f ? 1 : 0);
            sb.append(" ");
            sb.append(str2);
            return sb.toString();
        }
        if (ai1 instanceof C8787yI1) {
            return "tier_required tier=" + ((C8787yI1) ai1).a;
        }
        if (ai1 instanceof C7037rI1) {
            C7037rI1 c7037rI1 = (C7037rI1) ai1;
            return "limit_daily " + c7037rI1.b + "/" + c7037rI1.c + " resets_at=" + c7037rI1.a;
        }
        if (ai1 instanceof C7287sI1) {
            C7287sI1 c7287sI1 = (C7287sI1) ai1;
            return "limit_weekly " + c7287sI1.b + "/" + c7287sI1.c + " resets_at=" + c7287sI1.a;
        }
        if (ai1.equals(C6538pI1.a)) {
            return "busy";
        }
        if (ai1.equals(C7787uI1.a)) {
            return "off";
        }
        if (ai1.equals(C6288oI1.a)) {
            return "budget";
        }
        if (ai1 instanceof C8287wI1) {
            C8287wI1 c8287wI1 = (C8287wI1) ai1;
            int i3 = c8287wI1.b;
            if (i3 > 0) {
                StringBuilder h2 = AbstractC1815Rl1.h(" premium_offer=", i3, "/");
                h2.append(c8287wI1.c);
                str = h2.toString();
            } else {
                str = "";
            }
            return AbstractC6454oy.g(new StringBuilder("refused why="), c8287wI1.a, str);
        }
        if (ai1 instanceof C6788qI1) {
            return "failed " + ((C6788qI1) ai1).a;
        }
        if (ai1 instanceof C6038nI1) {
            return "bad_image " + ((C6038nI1) ai1).a;
        }
        if (ai1 instanceof C9037zI1) {
            return "unreachable ".concat(AbstractC1564Pa2.p0(60, ((C9037zI1) ai1).a));
        }
        if (ai1 instanceof C8537xI1) {
            return "rejected " + ((C8537xI1) ai1).a;
        }
        if (!(ai1 instanceof C7537tI1)) {
            throw new RuntimeException();
        }
        return "not_configured " + ((C7537tI1) ai1).a;
    }

    public static AbstractC7348sX2 i(AbstractC8848yX2 abstractC8848yX2) {
        if (abstractC8848yX2 instanceof C1234Lw0) {
            return new C0819Hw0(((C1234Lw0) abstractC8848yX2).a);
        }
        if (!(abstractC8848yX2 instanceof C1338Mw0)) {
            return new C0923Iw0("no ticket");
        }
        C1338Mw0 c1338Mw0 = (C1338Mw0) abstractC8848yX2;
        return TX2.b(c1338Mw0.a, "no lease yet") ? C0715Gw0.a : new C0923Iw0(c1338Mw0.a);
    }

    public static Map j(long j2, String str, String str2) {
        String valueOf = String.valueOf(j2 / 1000.0d);
        return CP0.f(new C1727Qp1("X-Ops-Device", str), new C1727Qp1("X-Ops-Ts", valueOf), new C1727Qp1("X-Ops-Sig", e(valueOf, str2.getBytes(GC.a))));
    }

    public static AX2 k(String str, String str2, C2893ak0 c2893ak0) {
        Object rk1;
        Object rk12;
        String g2 = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        if (g2.length() == 0) {
            return C1858Rw0.b;
        }
        Context context = MayaApplication.N;
        Context context2 = MayaApplication.N;
        if (context2 == null) {
            return C1858Rw0.b;
        }
        int i2 = 0;
        while (i2 < 2) {
            int i3 = i2 + 1;
            String m2 = m(context2, g2);
            if (m2 == null) {
                AbstractC8848yX2 abstractC8848yX2 = m;
                if (!(abstractC8848yX2 instanceof C1234Lw0)) {
                    return abstractC8848yX2 instanceof C1338Mw0 ? new C2170Uw0(((C1338Mw0) abstractC8848yX2).a) : new C2170Uw0("no ticket");
                }
                C1234Lw0 c1234Lw0 = (C1234Lw0) abstractC8848yX2;
                return new C1962Sw0(c1234Lw0.a, c1234Lw0.b);
            }
            JSONObject k2 = AT0.k("model", str);
            k2.put("body", new JSONObject(str2));
            String jSONObject = k2.toString();
            OJ1 oj1 = new OJ1();
            oj1.f(g2.concat("/v1/generate/stream"));
            oj1.c.p("Authorization", "Bearer ".concat(m2));
            C5744m71 c5744m71 = a;
            Charset charset = GC.a;
            if (c5744m71 != null) {
                Charset a2 = c5744m71.a(null);
                if (a2 == null) {
                    Pattern pattern = C5744m71.d;
                    c5744m71 = AbstractC8195vw.c(c5744m71, "; charset=utf-8");
                } else {
                    charset = a2;
                }
            }
            byte[] bytes = jSONObject.getBytes(charset);
            int length = bytes.length;
            AbstractC1013Js2.c(bytes.length, 0, length);
            oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
            try {
                TE1 b2 = c().b(oj1.a());
                c2893ak0.l(b2);
                JK1 f2 = b2.f();
                if (f2.c()) {
                    return new C2066Tw0(f2);
                }
                String d2 = f2.S.d("X-Maya-Relay");
                if (d2 == null) {
                    d2 = null;
                }
                boolean b3 = TX2.b(d2, "1");
                YE1 ye1 = f2.T;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                int i4 = f2.Q;
                f2.close();
                if (!b3) {
                    return new C1754Qw0(i4, y);
                }
                try {
                    rk1 = new JSONObject(y).optString("error");
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = "";
                }
                String str3 = (String) rk1;
                try {
                    rk12 = new JSONObject(y).optString("reason");
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                if (rk12 instanceof RK1) {
                    rk12 = "";
                }
                String str4 = (String) rk12;
                if (!TX2.b(str3, "ticket_expired")) {
                    if (TX2.b(str3, "model_denied")) {
                        return new C1754Qw0(i4, y);
                    }
                    if (str3.length() == 0) {
                        str3 = "refused";
                    }
                    return new C1962Sw0(str3, str4);
                }
                synchronized (i) {
                    c = null;
                    d = 0L;
                }
                i2 = i3;
            } catch (Exception e2) {
                String message = e2.getMessage();
                if (message == null) {
                    message = e2.getClass().getSimpleName();
                }
                return new C2170Uw0(message);
            }
        }
        return new C2170Uw0("ticket_expired");
    }

    public static String l(Context context, String str, String str2, boolean z) {
        JSONObject r = AbstractC8195vw.r("device_id", str, "app_version", "5.2.67");
        int[] iArr = C0723Gy0.a;
        String d2 = C0723Gy0.d(context);
        if (d2 == null) {
            d2 = "";
        }
        r.put("signature_hash", d2);
        r.put("tamper", C0723Gy0.c);
        r.put("nonce", AbstractC5036jI0.a());
        r.put("lease_proof", str2);
        r.put("want_live", false);
        if (z) {
            r.put("want_voice_key", true);
        }
        return r.toString();
    }

    public static String m(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        String str2 = c;
        if (str2 != null && currentTimeMillis < d - 15000) {
            return str2;
        }
        synchronized (i) {
            String str3 = c;
            long currentTimeMillis2 = System.currentTimeMillis();
            if (str3 != null && currentTimeMillis2 < d - 15000) {
                return str3;
            }
            if (currentTimeMillis2 < o) {
                return null;
            }
            long j2 = q13.S;
            String str4 = "";
            if (j2 > 0) {
                long currentTimeMillis3 = System.currentTimeMillis() - j2;
                if (currentTimeMillis3 >= 0 && currentTimeMillis3 <= 240000) {
                    str4 = q13.R;
                }
            }
            if (str4.length() == 0) {
                m = new C1338Mw0("no lease yet");
                return null;
            }
            String d2 = d(context, str, currentTimeMillis2, false);
            if (d2 == null) {
                o = currentTimeMillis2 + p;
                p = BU2.i(p * 2, 600000L);
            } else {
                o = 0L;
                p = 60000L;
            }
            return d2;
        }
    }

    public static AbstractC9098zX2 n(Context context, String str, String str2, String str3, C0868Ii1 c0868Ii1) {
        Object rk1;
        int i2 = 0;
        while (i2 < 2) {
            int i3 = i2 + 1;
            String m2 = m(context, str);
            if (m2 == null) {
                return new C1650Pw0(m);
            }
            OJ1 oj1 = new OJ1();
            oj1.f(str + str2);
            oj1.c.p("Authorization", "Bearer ".concat(m2));
            if (str3 != null) {
                C5744m71 c5744m71 = a;
                Charset charset = GC.a;
                if (c5744m71 != null) {
                    Charset a2 = c5744m71.a(null);
                    if (a2 == null) {
                        Pattern pattern = C5744m71.d;
                        c5744m71 = AbstractC8195vw.c(c5744m71, "; charset=utf-8");
                    } else {
                        charset = a2;
                    }
                }
                byte[] bytes = str3.getBytes(charset);
                int length = bytes.length;
                AbstractC1013Js2.c(bytes.length, 0, length);
                oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
            } else {
                oj1.b();
            }
            try {
                JK1 f2 = c0868Ii1.b(oj1.a()).f();
                try {
                    int i4 = f2.Q;
                    YE1 ye1 = f2.T;
                    byte[] d2 = ye1 != null ? ye1.d() : new byte[0];
                    String d3 = f2.S.d("Content-Type");
                    if (d3 == null) {
                        d3 = null;
                    }
                    if (d3 == null) {
                        d3 = "";
                    }
                    C1442Nw0 c1442Nw0 = new C1442Nw0(i4, d3, d2);
                    PZ2.s(f2, null);
                    if ((200 > i4 || i4 >= 300) && d2.length < 4096) {
                        List list = DI1.a;
                        try {
                            rk1 = new JSONObject(new String(d2, GC.a)).optString("error");
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = "";
                        }
                        if (TX2.b(AbstractC1564Pa2.s0((String) rk1).toString(), "ticket_expired")) {
                            synchronized (i) {
                                c = null;
                                d = 0L;
                            }
                            i2 = i3;
                        }
                    }
                    return c1442Nw0;
                } finally {
                }
            } catch (Exception e2) {
                File file = W5.a;
                W5.c("RELAY " + str2 + " unreachable " + e2.getClass().getSimpleName());
                String message = e2.getMessage();
                if (message == null) {
                    message = e2.getClass().getSimpleName();
                }
                return new C1546Ow0(message, false);
            } catch (OutOfMemoryError unused) {
                return new C1546Ow0("reply too big", true);
            }
        }
        return new C1546Ow0("ticket_expired", false);
    }

    public static AbstractC2482Xw0 o(int i2, long j2) {
        int i3;
        AbstractC2482Xw0 c2274Vw0;
        long j3 = (i2 & 2) != 0 ? 0L : j2;
        if (!a()) {
            return new C2274Vw0(0, 6, "MX-7741", null);
        }
        Context context = MayaApplication.N;
        Context context2 = MayaApplication.N;
        if (context2 == null) {
            return new C2274Vw0(0, 6, "MX-7741", null);
        }
        String g2 = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        if (g2.length() == 0) {
            return new C2274Vw0(0, 6, "MX-7741", null);
        }
        String str = g;
        long j4 = h;
        synchronized (i) {
            g = "";
            h = 0L;
        }
        long nanoTime = System.nanoTime();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Thread thread = new Thread(new RunnableC3221c3(countDownLatch, context2, g2, 15));
        thread.setDaemon(true);
        thread.setName("relay-voice-key");
        thread.start();
        try {
            countDownLatch.await(50000L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
        }
        String str2 = g;
        if (str2.length() > 0) {
            c2274Vw0 = new C2378Ww0(str2);
        } else {
            AbstractC8848yX2 abstractC8848yX2 = m;
            boolean z = str.length() > 0;
            long currentTimeMillis = System.currentTimeMillis();
            boolean z2 = abstractC8848yX2 instanceof C1234Lw0;
            if (j3 > 0 && z && !z2 && j4 > 0) {
                long j5 = currentTimeMillis - j4;
                if (j5 >= 0 && j5 <= j3) {
                    synchronized (i) {
                        g = str;
                        h = j4;
                    }
                    W5.c("RELAY voice-key reused within grace (no answer this time)");
                    return new C2378Ww0(str);
                }
            }
            if (z2) {
                C1234Lw0 c1234Lw0 = (C1234Lw0) abstractC8848yX2;
                c2274Vw0 = new C2274Vw0(0, 4, TX2.b(c1234Lw0.a, "no_key") ? "MX-7743" : "MX-7742", c1234Lw0.a);
            } else {
                C0611Fw0 c0611Fw0 = n;
                if (c0611Fw0 != null) {
                    if (c0611Fw0.a - nanoTime < 0) {
                        c0611Fw0 = null;
                    }
                    if (c0611Fw0 != null) {
                        i3 = c0611Fw0.b;
                        c2274Vw0 = new C2274Vw0(i3, 2, "MX-7741", null);
                    }
                }
                i3 = 0;
                c2274Vw0 = new C2274Vw0(i3, 2, "MX-7741", null);
            }
        }
        return c2274Vw0;
    }

    public static void p() {
        if (a()) {
            Context context = MayaApplication.N;
            Context context2 = MayaApplication.N;
            if (context2 == null) {
                return;
            }
            long j2 = q13.S;
            String str = "";
            if (j2 > 0) {
                long currentTimeMillis = System.currentTimeMillis() - j2;
                if (currentTimeMillis >= 0 && currentTimeMillis <= 240000) {
                    str = q13.R;
                }
            }
            if (str.length() == 0) {
                return;
            }
            Thread thread = new Thread(new RunnableC2971b3(context2, 3));
            thread.setDaemon(true);
            thread.setName("relay-warm");
            thread.start();
        }
    }
}
