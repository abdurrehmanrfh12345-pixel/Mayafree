package defpackage;

import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: ph0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6637ph0 {
    public static volatile boolean U;
    public static volatile boolean V;
    public volatile long A;
    public volatile long B;
    public volatile boolean C;
    public volatile boolean D;
    public volatile boolean E;
    public volatile boolean F;
    public volatile boolean G;
    public volatile boolean H;
    public volatile boolean I;
    public volatile boolean J;
    public volatile boolean L;
    public volatile int N;
    public volatile long P;
    public volatile boolean Q;
    public final String a;
    public final YJ0 b;
    public final boolean c;
    public final String d;
    public final InterfaceC0439Ef0 e;
    public final JSONArray f;
    public final C2258Vs0 g;
    public final String h;
    public final String i;
    public final boolean j;
    public final String k;
    public volatile C3271cF1 m;
    public volatile boolean n;
    public volatile boolean o;
    public volatile long p;
    public volatile long q;
    public volatile long r;
    public F82 s;
    public volatile long t;
    public volatile long v;
    public volatile boolean w;
    public volatile long x;
    public volatile long y;
    public volatile long z;
    public final AS l = AbstractC5815mP0.a(AbstractC7349sY.b);
    public final AtomicInteger u = new AtomicInteger(0);
    public final ArrayList K = new ArrayList();
    public volatile String M = "none";
    public final VO1 O = new VO1();
    public final C0868Ii1 R = C5637lh0.b;
    public final String S = "wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent";
    public final C6137nh0 T = new C6137nh0(this, 0);

    public C6637ph0(String str, YJ0 yj0, boolean z, String str2, G41 g41, JSONArray jSONArray, C2258Vs0 c2258Vs0, String str3, String str4, boolean z2, String str5) {
        this.a = str;
        this.b = yj0;
        this.c = z;
        this.d = str2;
        this.e = g41;
        this.f = jSONArray;
        this.g = c2258Vs0;
        this.h = str3;
        this.i = str4;
        this.j = z2;
        this.k = str5;
    }

    public static final void a(C6637ph0 c6637ph0, int i, String str, String str2) {
        String str3;
        long currentTimeMillis = c6637ph0.t != 0 ? System.currentTimeMillis() - c6637ph0.t : 0L;
        boolean z = c6637ph0.I;
        if (z) {
            i = 1000;
        }
        if (z) {
            str = "client closing";
        }
        boolean z2 = c6637ph0.G;
        int e = LZ2.e(i, str, currentTimeMillis, z, z2);
        if (e != 1) {
            File file = W5.a;
            String j = AbstractC5894mj.j(c6637ph0.k, "-key");
            String p0 = AbstractC1564Pa2.p0(200, AbstractC2757aC0.a(str));
            String str4 = c6637ph0.M;
            StringBuilder g = AbstractC8232w42.g("LIVE ", str2, " action=");
            g.append(IB0.r(e));
            g.append(" code=");
            g.append(i);
            g.append(" age_ms=");
            g.append(currentTimeMillis);
            g.append(" auth=");
            g.append(j);
            g.append(" reason=");
            g.append(p0);
            g.append(" sent=");
            g.append(str4);
            W5.c(g.toString());
        }
        if ((c6637ph0.F || c6637ph0.H) && !c6637ph0.G && !z && (e == 6 || i == 1007 || i == 1011)) {
            if (c6637ph0.H) {
                V = true;
                File file2 = W5.a;
                AbstractC8195vw.u("LIVE turn coverage refused on handshake (close ", i, ") — screen frames outside speech are left to the server's default");
            } else {
                U = true;
                File file3 = W5.a;
                AbstractC8195vw.u("LIVE turn-end tuning refused on handshake (close ", i, ") — falling back to the server's own VAD defaults");
            }
        }
        if (!c6637ph0.G && !z && e == 6) {
            C3290cK0 c3290cK0 = AbstractC3541dK0.a;
            YJ0 yj0 = c6637ph0.b;
            ConcurrentHashMap.KeySetView keySetView = AbstractC3541dK0.b;
            if (!keySetView.contains(yj0) && (str3 = (String) AbstractC3541dK0.a.f.get(yj0)) != null && !str3.equals(yj0.N)) {
                keySetView.add(c6637ph0.b);
                File file4 = W5.a;
                AbstractC8195vw.u("LIVE remote model refused on handshake (close ", i, ") — using the built-in one");
            }
        }
        F82 f82 = c6637ph0.s;
        if (f82 != null) {
            f82.g(null);
        }
        c6637ph0.s = null;
        c6637ph0.m = null;
        ((C1088Kl1) c6637ph0.g.O).a.n(i, currentTimeMillis, str, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x014a, code lost:
    
        if (r15.length() > 0) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(C6637ph0 c6637ph0, String str) {
        JSONObject jSONObject;
        JSONArray optJSONArray;
        JSONArray optJSONArray2;
        String optString;
        JSONObject jSONObject2;
        String optString2;
        String optString3;
        c6637ph0.getClass();
        try {
            JSONObject jSONObject3 = new JSONObject(str);
            if (jSONObject3.has("setupComplete")) {
                c6637ph0.G = true;
                AbstractC8766yD0.c("t2.5", "setup-complete");
                ((C1088Kl1) c6637ph0.g.O).a.a();
                return;
            }
            JSONObject optJSONObject = jSONObject3.optJSONObject("sessionResumptionUpdate");
            if (optJSONObject != null) {
                String optString4 = optJSONObject.optString("newHandle");
                if (optJSONObject.optBoolean("resumable") && optString4.length() > 0) {
                    ((C1088Kl1) c6637ph0.g.O).a.f(optString4);
                }
            }
            if (jSONObject3.has("goAway")) {
                JSONObject optJSONObject2 = jSONObject3.optJSONObject("goAway");
                Objects.toString(optJSONObject2);
                c6637ph0.D = true;
                ((C1088Kl1) c6637ph0.g.O).a.g(AbstractC5579lS2.e(optJSONObject2 != null ? optJSONObject2.optString("timeLeft") : null));
            }
            JSONObject optJSONObject3 = jSONObject3.optJSONObject("serverContent");
            if (optJSONObject3 != null) {
                if (c6637ph0.o) {
                    c6637ph0.o = false;
                    c6637ph0.r = 0L;
                    c6637ph0.x = 0L;
                    AbstractC8766yD0.b();
                }
                if (optJSONObject3.optBoolean("interrupted")) {
                    ((C1088Kl1) c6637ph0.g.O).a.j();
                }
                JSONObject optJSONObject4 = optJSONObject3.optJSONObject("outputTranscription");
                if (optJSONObject4 != null && (optString3 = optJSONObject4.optString("text")) != null) {
                    if (optString3.length() <= 0) {
                        optString3 = null;
                    }
                    if (optString3 != null) {
                        c6637ph0.z = System.currentTimeMillis();
                        ((C1088Kl1) c6637ph0.g.O).a.i(optString3);
                    }
                }
                JSONObject optJSONObject5 = optJSONObject3.optJSONObject("inputTranscription");
                if (optJSONObject5 != null && (optString2 = optJSONObject5.optString("text")) != null) {
                    if (optString2.length() <= 0) {
                        optString2 = null;
                    }
                    if (optString2 != null) {
                        if (c6637ph0.r == 0) {
                            c6637ph0.r = System.currentTimeMillis();
                        }
                        if (c6637ph0.x == 0) {
                            c6637ph0.x = System.currentTimeMillis();
                        }
                        c6637ph0.y = System.currentTimeMillis();
                        ((C1088Kl1) c6637ph0.g.O).a.o(optString2);
                    }
                }
                JSONObject optJSONObject6 = optJSONObject3.optJSONObject("modelTurn");
                if (optJSONObject6 != null && (optJSONArray2 = optJSONObject6.optJSONArray("parts")) != null) {
                    int length = optJSONArray2.length();
                    int i = 0;
                    while (i < length) {
                        JSONObject optJSONObject7 = optJSONArray2.optJSONObject(i);
                        if (optJSONObject7 == null) {
                            jSONObject2 = jSONObject3;
                        } else {
                            if (!optJSONObject7.optBoolean("thought")) {
                                optString = optJSONObject7.optString("text");
                            }
                            optString = null;
                            if (optString != null) {
                                jSONObject2 = jSONObject3;
                                c6637ph0.z = System.currentTimeMillis();
                                ((C1088Kl1) c6637ph0.g.O).a.i(optString);
                            } else {
                                jSONObject2 = jSONObject3;
                            }
                            JSONObject optJSONObject8 = optJSONObject7.optJSONObject("inlineData");
                            if (optJSONObject8 != null) {
                                String optString5 = optJSONObject8.optString("data");
                                if (optString5.length() > 0) {
                                    c6637ph0.q = System.currentTimeMillis();
                                    c6637ph0.z = c6637ph0.q;
                                    ((C1088Kl1) c6637ph0.g.O).a.c(Base64.decode(optString5, 0));
                                }
                            }
                        }
                        i++;
                        jSONObject3 = jSONObject2;
                    }
                }
                jSONObject = jSONObject3;
                if (optJSONObject3.optBoolean("turnComplete")) {
                    c6637ph0.r = 0L;
                    c6637ph0.x = 0L;
                    c6637ph0.w = false;
                    AbstractC8766yD0.c("t8", "turn-complete");
                    ((C1088Kl1) c6637ph0.g.O).a.k();
                }
            } else {
                jSONObject = jSONObject3;
            }
            JSONObject optJSONObject9 = jSONObject.optJSONObject("toolCall");
            if (optJSONObject9 == null || (optJSONArray = optJSONObject9.optJSONArray("functionCalls")) == null) {
                return;
            }
            int length2 = optJSONArray.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObject4 = optJSONArray.getJSONObject(i2);
                AtomicInteger atomicInteger = AbstractC8766yD0.a;
                AbstractC8766yD0.c("t6", "tool-call-received name=" + jSONObject4.optString("name"));
                c6637ph0.u.incrementAndGet();
                c6637ph0.v = System.currentTimeMillis();
                c6637ph0.z = c6637ph0.v;
                C2258Vs0 c2258Vs0 = c6637ph0.g;
                String optString6 = jSONObject4.optString("name");
                JSONObject optJSONObject10 = jSONObject4.optJSONObject("args");
                if (optJSONObject10 == null) {
                    optJSONObject10 = new JSONObject();
                }
                ((C1088Kl1) c2258Vs0.O).a.b(optString6, jSONObject4.optString("id"), optJSONObject10);
            }
        } catch (JSONException unused) {
        } catch (Exception e) {
            File file = W5.a;
            String simpleName = e.getClass().getSimpleName();
            String message = e.getMessage();
            AbstractC8195vw.y(AbstractC8195vw.o("LIVE callback threw ", simpleName, ": ", message != null ? AbstractC1564Pa2.p0(160, message) : null, " frame="), AbstractC1564Pa2.p0(80, str).replace('\n', ' '));
        }
    }

    public static void d(CB2 cb2) {
        String e;
        long g = ((C3271cF1) cb2).g();
        C3678ds2 c3678ds2 = C3678ds2.g;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (c3678ds2) {
            try {
                if (g > c3678ds2.e) {
                    c3678ds2.e = g;
                }
                if (c3678ds2.d) {
                    if (g > c3678ds2.b) {
                        c3678ds2.f = 0L;
                        return;
                    }
                    long j = c3678ds2.f;
                    if (j == 0) {
                        c3678ds2.f = elapsedRealtime;
                        return;
                    } else {
                        if (elapsedRealtime - j < c3678ds2.c) {
                            return;
                        }
                        c3678ds2.d = false;
                        c3678ds2.f = 0L;
                        c3678ds2.e = 0L;
                    }
                } else {
                    if (g < c3678ds2.a) {
                        return;
                    }
                    c3678ds2.d = true;
                    c3678ds2.f = 0L;
                }
                String format = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(g / 42667.0d)}, 1));
                File file = W5.a;
                if (c3678ds2.d) {
                    e = "NET uplink SATURATED queued=" + g + " backlog_s=" + format;
                } else {
                    e = AT0.e(g, "NET uplink clear queued=");
                }
                W5.c(e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(int i, String str) {
        this.M = AbstractC4244g8.k(str, i, ":");
    }

    public final void e(C3271cF1 c3271cF1, byte[] bArr) {
        String encodeToString = Base64.encodeToString(bArr, 2);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("video", AbstractC8195vw.r("data", encodeToString, "mimeType", "image/jpeg"));
        jSONObject.put("realtimeInput", jSONObject2);
        String jSONObject3 = jSONObject.toString();
        c(jSONObject3.length(), "video");
        if (c3271cF1.j(jSONObject3)) {
            d(c3271cF1);
        } else {
            this.N++;
        }
    }

    public final void f(long j) {
        UO1 uo1;
        long f;
        if (j - this.P < 30000) {
            return;
        }
        this.P = j;
        VO1 vo1 = this.O;
        synchronized (vo1) {
            int i = vo1.f;
            if (i == 0 && vo1.g == 0 && vo1.h == 0) {
                uo1 = null;
            } else {
                UO1 uo12 = new UO1(i, vo1.g, vo1.h, i > 0 ? vo1.i / i : 0L, vo1.j);
                vo1.f = 0;
                vo1.g = 0;
                vo1.h = 0;
                vo1.i = 0L;
                vo1.j = 0L;
                uo1 = uo12;
            }
        }
        if (uo1 == null) {
            return;
        }
        File file = W5.a;
        int i2 = uo1.a;
        int i3 = uo1.b;
        int i4 = uo1.c;
        long j2 = uo1.d / 1024;
        long j3 = uo1.e;
        VO1 vo12 = this.O;
        synchronized (vo12) {
            f = vo12.c != null ? BU2.f(j - vo12.d, 0L) : 0L;
        }
        StringBuilder p = AbstractC5894mj.p(i2, i3, "SCREEN feed sent=", " replaced=", " queue_waits=");
        p.append(i4);
        p.append(" kb_avg=");
        p.append(j2);
        YK1.f(p, " age_ms_max=", j3, " behind_ms=");
        p.append(f);
        W5.c(p.toString());
    }

    public final void g(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject k = AT0.k("role", "user");
        k.put("parts", new JSONArray().put(new JSONObject().put("text", str)));
        jSONObject2.put("turns", jSONArray.put(k));
        jSONObject2.put("turnComplete", true);
        jSONObject.put("clientContent", jSONObject2);
        h(jSONObject.toString(), "client-text");
    }

    public final void h(String str, String str2) {
        C3271cF1 c3271cF1 = this.m;
        if (c3271cF1 == null) {
            return;
        }
        if (!this.J) {
            synchronized (this.K) {
                if (!this.J) {
                    this.K.add(str);
                    return;
                }
            }
        }
        c(str.length(), str2);
        c3271cF1.j(str);
    }

    public final void i(byte[] bArr, boolean z) {
        C3271cF1 c3271cF1;
        if (this.J && (c3271cF1 = this.m) != null) {
            if (z) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.Q = true;
                byte[] a = this.O.a(bArr, elapsedRealtime, c3271cF1.g());
                if (a != null) {
                    e(c3271cF1, a);
                }
                f(elapsedRealtime);
                return;
            }
            if (z || !C3678ds2.g.d) {
                e(c3271cF1, bArr);
                return;
            }
            this.N++;
            if (this.N % 10 == 1) {
                File file = W5.a;
                AbstractC8195vw.u("NET dropped ", this.N, " screen frames — uplink saturated");
            }
        }
    }
}
