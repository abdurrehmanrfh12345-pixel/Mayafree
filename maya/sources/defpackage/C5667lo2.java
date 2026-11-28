package defpackage;

import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: lo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5667lo2 implements InterfaceC8166vo2 {
    public final String a;
    public final List b;
    public final InterfaceC7666to2 c;
    public volatile CB2 e;
    public volatile boolean f;
    public volatile boolean h;
    public volatile boolean i;
    public volatile C3271cF1 k;
    public volatile int l;
    public volatile boolean m;
    public volatile long n;
    public volatile long p;
    public volatile int q;
    public volatile long r;
    public volatile long s;
    public volatile long t;
    public volatile long u;
    public volatile boolean v;
    public volatile boolean w;
    public final C0868Ii1 d = C5637lh0.b;
    public final AtomicInteger g = new AtomicInteger();
    public final AtomicInteger j = new AtomicInteger();
    public final Object o = new Object();

    public C5667lo2(String str, List list, InterfaceC7666to2 interfaceC7666to2) {
        this.a = str;
        this.b = list;
        this.c = interfaceC7666to2;
    }

    public static final void g(C5667lo2 c5667lo2, CB2 cb2, boolean z) {
        Iterable iterable = c5667lo2.i ? H30.N : c5667lo2.b;
        JSONObject jSONObject = new JSONObject();
        JSONObject k = AT0.k("model", "models/gemini-3.5-transcribe-live");
        k.put("generationConfig", new JSONObject().put("responseModalities", new JSONArray().put("TEXT")));
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        k.put("inputAudioTranscription", jSONObject2.put("languageCodes", jSONArray));
        JSONObject put = jSONObject.put("setup", k);
        File file = W5.a;
        String str = z ? "STT renew connect" : "STT connect";
        String R = SK.R(iterable, ",", null, null, null, 62);
        if (R.length() == 0) {
            R = "auto";
        }
        W5.c(str + " model=models/gemini-3.5-transcribe-live hints=" + ((Object) R));
        ((C3271cF1) cb2).j(put.toString());
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean a() {
        return this.h;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean b(byte[] bArr) {
        CB2 cb2 = this.e;
        if (cb2 == null || !this.h) {
            return false;
        }
        boolean j = ((C3271cF1) cb2).j(new JSONObject().put("realtimeInput", new JSONObject().put("audio", new JSONObject().put("data", Base64.encodeToString(bArr, 2)).put("mimeType", "audio/pcm;rate=16000"))).toString());
        if (j) {
            this.s = SystemClock.elapsedRealtime();
        }
        if (this.p != 0) {
            i();
        }
        return j;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final void c() {
        j(false);
    }

    @Override // defpackage.InterfaceC8166vo2
    public final void close() {
        this.f = true;
        this.h = false;
        synchronized (this.o) {
            h();
        }
        try {
            CB2 cb2 = this.e;
            if (cb2 != null) {
                ((C3271cF1) cb2).c(1000, "client");
            }
        } catch (Throwable unused) {
        }
        this.e = null;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean d() {
        return false;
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
        CB2 cb2 = this.e;
        if (cb2 == null || !this.h) {
            return false;
        }
        this.u = SystemClock.elapsedRealtime();
        return ((C3271cF1) cb2).j("{\"realtimeInput\":{\"audioStreamEnd\":true}}");
    }

    public final void h() {
        C3271cF1 c3271cF1 = this.k;
        if (c3271cF1 != null) {
            try {
                c3271cF1.a();
            } catch (Throwable unused) {
            }
        }
        this.k = null;
        this.l = 0;
        this.m = false;
    }

    public final void i() {
        long j = this.p;
        if (j == 0 || this.f || !this.h) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = j - elapsedRealtime;
        if ((!this.v && elapsedRealtime - this.t >= 1500 && elapsedRealtime - this.u >= 1500) || j2 <= 4000) {
            synchronized (this.o) {
                try {
                    if (this.p != 0 && !this.f) {
                        C3271cF1 c3271cF1 = this.k;
                        if (c3271cF1 == null) {
                            if (this.q >= 3) {
                                return;
                            }
                            this.q++;
                            int incrementAndGet = this.j.incrementAndGet();
                            this.m = false;
                            this.n = elapsedRealtime;
                            this.l = incrementAndGet;
                            C0868Ii1 c0868Ii1 = this.d;
                            OJ1 oj1 = new OJ1();
                            oj1.f("wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent?key=" + this.a);
                            this.k = c0868Ii1.c(oj1.a(), new C8087vV(this, incrementAndGet));
                        } else if (this.m) {
                            k(c3271cF1, elapsedRealtime);
                        }
                    }
                } finally {
                }
            }
        }
    }

    public final void j(boolean z) {
        synchronized (this.o) {
            this.f = false;
            this.h = false;
            this.w = z;
            h();
            CB2 cb2 = this.e;
            if (cb2 != null) {
                try {
                    ((C3271cF1) cb2).a();
                } catch (Throwable unused) {
                }
            }
            this.e = null;
            this.p = 0L;
            this.q = 0;
            this.v = false;
            this.s = 0L;
            this.t = 0L;
            this.u = 0L;
            int incrementAndGet = this.j.incrementAndGet();
            this.g.set(incrementAndGet);
            C0868Ii1 c0868Ii1 = this.d;
            OJ1 oj1 = new OJ1();
            oj1.f("wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent?key=" + this.a);
            this.e = c0868Ii1.c(oj1.a(), new C8087vV(this, incrementAndGet));
        }
    }

    public final void k(CB2 cb2, long j) {
        CB2 cb22 = this.e;
        long j2 = j - this.r;
        this.g.set(this.l);
        this.e = cb2;
        this.k = null;
        this.l = 0;
        this.m = false;
        this.p = 0L;
        this.q = 0;
        this.v = false;
        this.r = j;
        if (cb22 != null) {
            try {
                ((C3271cF1) cb22).c(1000, "renewed");
            } catch (Throwable unused) {
            }
        }
        File file = W5.a;
        StringBuilder f = AbstractC8232w42.f(j - this.n, "STT renewed ms=", " old_age_ms=");
        f.append(j2);
        W5.c(f.toString());
    }
}
