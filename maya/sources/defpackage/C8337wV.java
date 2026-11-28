package defpackage;

import java.io.File;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: wV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8337wV implements InterfaceC8166vo2 {
    public final String a;
    public final InterfaceC7666to2 b;
    public volatile C3271cF1 e;
    public volatile boolean f;
    public volatile boolean h;
    public volatile long i;
    public ScheduledExecutorService j;
    public final String c = "multi";
    public final C0868Ii1 d = C5637lh0.b;
    public final AtomicInteger g = new AtomicInteger();

    static {
        AbstractC7835uU1.h("bn", "ur", "ne", "ta", "te", "mr", "gu", "kn", "pa", "as");
    }

    public C8337wV(String str, InterfaceC7666to2 interfaceC7666to2) {
        this.a = str;
        this.b = interfaceC7666to2;
    }

    public static final void g(C8337wV c8337wV, String str) {
        JSONArray optJSONArray;
        JSONObject optJSONObject;
        c8337wV.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (TX2.b(jSONObject.optString("type"), "Results")) {
                JSONObject optJSONObject2 = jSONObject.optJSONObject("channel");
                String optString = (optJSONObject2 == null || (optJSONArray = optJSONObject2.optJSONArray("alternatives")) == null || (optJSONObject = optJSONArray.optJSONObject(0)) == null) ? null : optJSONObject.optString("transcript");
                if (optString == null) {
                    optString = "";
                }
                boolean optBoolean = jSONObject.optBoolean("from_finalize");
                boolean z = !AbstractC2396Xa2.p(optString);
                InterfaceC7666to2 interfaceC7666to2 = c8337wV.b;
                if (z) {
                    if (jSONObject.optBoolean("is_final")) {
                        interfaceC7666to2.h(optString);
                    } else {
                        interfaceC7666to2.d(optString);
                    }
                }
                if (optBoolean) {
                    interfaceC7666to2.b();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean a() {
        return this.h;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean b(byte[] bArr) {
        C3271cF1 c3271cF1 = this.e;
        if (c3271cF1 == null || !this.h) {
            return false;
        }
        this.i = System.currentTimeMillis();
        return c3271cF1.i(2, C1779Rc1.F(bArr));
    }

    @Override // defpackage.InterfaceC8166vo2
    public final void c() {
        this.f = false;
        this.h = false;
        C3271cF1 c3271cF1 = this.e;
        if (c3271cF1 != null) {
            try {
                c3271cF1.a();
            } catch (Throwable unused) {
            }
        }
        this.e = null;
        int incrementAndGet = this.g.incrementAndGet();
        OJ1 oj1 = new OJ1();
        oj1.f("wss://api.deepgram.com/v1/listen?model=nova-3&language=" + this.c + "&encoding=linear16&sample_rate=16000&channels=1&interim_results=true&smart_format=true");
        String str = this.a;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ('!' <= charAt && charAt < 127) {
                sb.append(charAt);
            }
        }
        oj1.c.a("Authorization", "Token ".concat(sb.toString()));
        PJ1 a = oj1.a();
        File file = W5.a;
        YK1.d("STT connect deepgram model=nova-3 language=", this.c);
        this.e = this.d.c(a, new C8087vV(incrementAndGet, this));
    }

    @Override // defpackage.InterfaceC8166vo2
    public final void close() {
        this.f = true;
        this.h = false;
        ScheduledExecutorService scheduledExecutorService = this.j;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
        this.j = null;
        try {
            C3271cF1 c3271cF1 = this.e;
            if (c3271cF1 != null) {
                c3271cF1.j(new JSONObject().put("type", "CloseStream").toString());
            }
            C3271cF1 c3271cF12 = this.e;
            if (c3271cF12 != null) {
                c3271cF12.c(1000, "client");
            }
        } catch (Throwable unused) {
        }
        this.e = null;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean d() {
        return true;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean e(String str, C3721e22 c3721e22) {
        return false;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean f(int i) {
        return false;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean flush() {
        C3271cF1 c3271cF1 = this.e;
        if (c3271cF1 != null && this.h) {
            return c3271cF1.j("{\"type\":\"Finalize\"}");
        }
        return false;
    }
}
