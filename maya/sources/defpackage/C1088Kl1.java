package defpackage;

import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Kl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1088Kl1 implements InterfaceC3945ew2 {
    public final InterfaceC3694dw2 a;
    public final C6637ph0 b;

    public C1088Kl1(String str, YJ0 yj0, String str2, boolean z, G41 g41, JSONArray jSONArray, InterfaceC3694dw2 interfaceC3694dw2, String str3, String str4, boolean z2, String str5) {
        this.a = interfaceC3694dw2;
        this.b = new C6637ph0(str, yj0, z, str2, g41, jSONArray, new C2258Vs0(this, 9), str3, str4, z2, str5);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void a(byte[] bArr) {
        C3271cF1 c3271cF1;
        byte[] b;
        byte[] bArr2;
        C6637ph0 c6637ph0 = this.b;
        if (c6637ph0.J && (c3271cF1 = c6637ph0.m) != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (c6637ph0.Q || bArr == null) {
                VO1 vo1 = c6637ph0.O;
                long g = c3271cF1.g();
                synchronized (vo1) {
                    b = vo1.b(elapsedRealtime, g);
                }
                bArr2 = b;
            } else {
                c6637ph0.Q = true;
                bArr2 = c6637ph0.O.a(bArr, elapsedRealtime, c3271cF1.g());
            }
            if (bArr2 != null) {
                c6637ph0.e(c3271cF1, bArr2);
            }
            c6637ph0.f(elapsedRealtime);
        }
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void b(byte[] bArr) {
        C6637ph0 c6637ph0 = this.b;
        if (c6637ph0.J) {
            if (!c6637ph0.n) {
                c6637ph0.n = true;
                c6637ph0.o = true;
                c6637ph0.r = System.currentTimeMillis();
                AbstractC8766yD0.c("t3", "first-mic-audio");
            }
            String encodeToString = Base64.encodeToString(bArr, 2);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("audio", AbstractC8195vw.r("data", encodeToString, "mimeType", "audio/pcm;rate=16000"));
            jSONObject.put("realtimeInput", jSONObject2);
            C3271cF1 c3271cF1 = c6637ph0.m;
            if (c3271cF1 == null) {
                return;
            }
            String jSONObject3 = jSONObject.toString();
            c6637ph0.c(jSONObject3.length(), "audio");
            if (c3271cF1.j(jSONObject3)) {
                C6637ph0.d(c3271cF1);
                return;
            }
            C6637ph0.d(c3271cF1);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - c6637ph0.B >= 5000) {
                c6637ph0.B = elapsedRealtime;
                File file = W5.a;
                W5.c("NET audio frame refused (queued=" + c3271cF1.g() + ")");
            }
        }
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void c() {
        C6637ph0 c6637ph0 = this.b;
        c6637ph0.getClass();
        C3678ds2 c3678ds2 = C3678ds2.g;
        synchronized (c3678ds2) {
            c3678ds2.d = false;
            c3678ds2.f = 0L;
            c3678ds2.e = 0L;
        }
        c6637ph0.N = 0;
        long currentTimeMillis = System.currentTimeMillis();
        c6637ph0.p = currentTimeMillis;
        c6637ph0.t = currentTimeMillis;
        c6637ph0.q = 0L;
        c6637ph0.r = 0L;
        c6637ph0.u.set(0);
        c6637ph0.w = false;
        c6637ph0.C = false;
        c6637ph0.B = 0L;
        c6637ph0.x = 0L;
        c6637ph0.y = 0L;
        c6637ph0.z = 0L;
        c6637ph0.D = false;
        c6637ph0.E = false;
        c6637ph0.I = false;
        c6637ph0.F = false;
        c6637ph0.G = false;
        c6637ph0.J = false;
        c6637ph0.L = false;
        c6637ph0.M = "none";
        synchronized (c6637ph0.K) {
            c6637ph0.K.clear();
        }
        int i = AbstractC3481d50.a;
        OJ1 oj1 = new OJ1();
        oj1.f(c6637ph0.S + "?key=" + c6637ph0.a);
        PJ1 a = oj1.a();
        File file = W5.a;
        String j = AbstractC5894mj.j(c6637ph0.k, "-key");
        String name = c6637ph0.b.name();
        c6637ph0.b.getClass();
        AbstractC8452wx2.k(AbstractC8195vw.o("LIVE auth=", j, " profile=", name, " api=v1beta affect="), c6637ph0.b.O && !c6637ph0.c);
        c6637ph0.m = c6637ph0.R.c(a, c6637ph0.T);
        F82 f82 = c6637ph0.s;
        if (f82 != null) {
            f82.g(null);
        }
        c6637ph0.s = KX2.d(c6637ph0.l, null, 0, new C6387oh0(c6637ph0, null), 3);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void close() {
        C6637ph0 c6637ph0 = this.b;
        F82 f82 = c6637ph0.s;
        if (f82 != null) {
            f82.g(null);
        }
        c6637ph0.s = null;
        c6637ph0.r = 0L;
        c6637ph0.I = true;
        if (c6637ph0.J) {
            C3271cF1 c3271cF1 = c6637ph0.m;
            if (c3271cF1 != null) {
                c3271cF1.c(1000, "client closing");
            }
        } else {
            C3271cF1 c3271cF12 = c6637ph0.m;
            if (c3271cF12 != null) {
                c3271cF12.a();
            }
        }
        c6637ph0.m = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.function.IntUnaryOperator, java.lang.Object] */
    @Override // defpackage.InterfaceC3945ew2
    public final void d(String str, String str2, String str3, JSONObject jSONObject) {
        C6637ph0 c6637ph0 = this.b;
        c6637ph0.getClass();
        if (str3 != null) {
            jSONObject.put("scheduling", str3);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject r = AbstractC8195vw.r("id", str, "name", str2);
        r.put("response", jSONObject);
        jSONObject3.put("functionResponses", jSONArray.put(r));
        jSONObject2.put("toolResponse", jSONObject3);
        if (!c6637ph0.G) {
            File file = W5.a;
            IB0.l("LIVE tool-response DROPPED name=", str2, " socket=", c6637ph0.J ? "setup-pending" : "connecting");
            return;
        }
        C3271cF1 c3271cF1 = c6637ph0.m;
        String jSONObject4 = jSONObject2.toString();
        c6637ph0.c(jSONObject4.length(), "tool-response");
        if (c3271cF1 == null || !c3271cF1.j(jSONObject4)) {
            File file2 = W5.a;
            IB0.l("LIVE tool-response REFUSED name=", str2, " socket=", c3271cF1 == null ? "gone" : "dead");
            return;
        }
        c6637ph0.o = true;
        c6637ph0.r = System.currentTimeMillis();
        c6637ph0.u.updateAndGet(new Object());
        c6637ph0.w = false;
        long currentTimeMillis = System.currentTimeMillis();
        c6637ph0.p = currentTimeMillis;
        c6637ph0.x = currentTimeMillis;
        c6637ph0.y = currentTimeMillis;
        AtomicInteger atomicInteger = AbstractC8766yD0.a;
        AbstractC8766yD0.c("t7.5", "tool-response-sent name=".concat(str2));
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void e(byte[] bArr, boolean z) {
        this.b.i(bArr, z);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void f(String str) {
        h(str);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final boolean g(String str, byte[] bArr) {
        e(bArr, false);
        return true;
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void h(String str) {
        this.b.g(str);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void i() {
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void j(String str) {
        C6637ph0 c6637ph0 = this.b;
        c6637ph0.getClass();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject k = AT0.k("role", "user");
        k.put("parts", new JSONArray().put(new JSONObject().put("text", str)));
        jSONObject2.put("turns", jSONArray.put(k));
        jSONObject2.put("turnComplete", false);
        jSONObject.put("clientContent", jSONObject2);
        c6637ph0.h(jSONObject.toString(), "silent-context");
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void k(String str, byte[] bArr) {
        C6637ph0 c6637ph0 = this.b;
        c6637ph0.i(bArr, false);
        if (AbstractC2396Xa2.p(str)) {
            str = "Is photo me kya hai? Describe karo.";
        }
        c6637ph0.g("[USER ne abhi ek PHOTO gallery se bheji hai — wo tumhe frame me dikh rahi hai. Camera kholne ko mat bolo, koi camera tool use mat karo; photo DEKH ke seedha jawab do.] ".concat(str));
    }
}
