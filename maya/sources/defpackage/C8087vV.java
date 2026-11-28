package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: vV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8087vV extends AbstractC8582xT2 {
    public final /* synthetic */ int a = 0;
    public final int b;
    public boolean c;
    public final /* synthetic */ InterfaceC8166vo2 d;

    public C8087vV(int i, C8337wV c8337wV) {
        this.b = i;
        this.d = c8337wV;
    }

    @Override // defpackage.AbstractC8582xT2
    public final void i(CB2 cb2, int i, String str) {
        switch (this.a) {
            case 0:
                p(i, str, 0);
                return;
            default:
                q(i, str, 0);
                return;
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void j(CB2 cb2, int i, String str) {
        switch (this.a) {
            case 0:
                ((C3271cF1) cb2).c(1000, null);
                p(i, str, 0);
                return;
            default:
                ((C3271cF1) cb2).c(1000, null);
                q(i, str, 0);
                return;
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void k(CB2 cb2, Throwable th, JK1 jk1) {
        switch (this.a) {
            case 0:
                String message = th.getMessage();
                if (message == null) {
                    message = "failure";
                }
                p(0, message, jk1 != null ? jk1.Q : 0);
                return;
            default:
                String message2 = th.getMessage();
                if (message2 == null) {
                    message2 = "failure";
                }
                q(0, message2, jk1 != null ? jk1.Q : 0);
                return;
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void l(C3271cF1 c3271cF1, C2677Zt c2677Zt) {
        switch (this.a) {
            case 0:
                if (o()) {
                    C8337wV.g((C8337wV) this.d, c2677Zt.p());
                    return;
                }
                return;
            default:
                r(c3271cF1, c2677Zt.p());
                return;
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void m(C3271cF1 c3271cF1, String str) {
        switch (this.a) {
            case 0:
                if (o()) {
                    C8337wV.g((C8337wV) this.d, str);
                    return;
                }
                return;
            default:
                r(c3271cF1, str);
                return;
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void n(CB2 cb2) {
        switch (this.a) {
            case 0:
                if (o()) {
                    ((C8337wV) this.d).h = true;
                    ((C8337wV) this.d).i = System.currentTimeMillis();
                    C8337wV c8337wV = (C8337wV) this.d;
                    int i = this.b;
                    ScheduledExecutorService scheduledExecutorService = c8337wV.j;
                    if (scheduledExecutorService != null) {
                        scheduledExecutorService.shutdownNow();
                    }
                    c8337wV.j = null;
                    ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC2720a3(4));
                    c8337wV.j = newSingleThreadScheduledExecutor;
                    newSingleThreadScheduledExecutor.scheduleAtFixedRate(new RunnableC0594Fs(i, c8337wV, cb2), 4000L, 4000L, TimeUnit.MILLISECONDS);
                    W5.c("STT ready (deepgram)");
                    ((C8337wV) this.d).b.a();
                    return;
                }
                return;
            default:
                int i2 = ((C5667lo2) this.d).g.get();
                int i3 = this.b;
                boolean z = i3 == i2;
                C5667lo2 c5667lo2 = (C5667lo2) this.d;
                if (z) {
                    C5667lo2.g(c5667lo2, cb2, false);
                    return;
                } else {
                    if (i3 == c5667lo2.l) {
                        C5667lo2.g(c5667lo2, cb2, true);
                        return;
                    }
                    return;
                }
        }
    }

    public boolean o() {
        return this.b == ((C8337wV) this.d).g.get();
    }

    public void p(int i, String str, int i2) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (o()) {
            C8337wV c8337wV = (C8337wV) this.d;
            boolean z = c8337wV.h;
            c8337wV.h = false;
            c8337wV.e = null;
            ScheduledExecutorService scheduledExecutorService = c8337wV.j;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
            c8337wV.j = null;
            if (c8337wV.f) {
                return;
            }
            int a = AbstractC3110bb2.a(str, i2, z);
            File file = W5.a;
            StringBuilder p = AbstractC5894mj.p(i, i2, "STT lost (deepgram) code=", " http=", " cause=");
            p.append(AbstractC2628Zg2.D(a));
            p.append(" reason=");
            p.append(str);
            W5.c(p.toString());
            InterfaceC7666to2 interfaceC7666to2 = c8337wV.b;
            if (AbstractC2396Xa2.p(str)) {
                str = AbstractC4244g8.j("close ", i);
            }
            interfaceC7666to2.j(a, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(int i, String str, int i2) {
        char c;
        if (this.c) {
            return;
        }
        this.c = true;
        int i3 = ((C5667lo2) this.d).g.get();
        int i4 = this.b;
        if (!(i4 == i3)) {
            if (i4 == ((C5667lo2) this.d).l) {
                C5667lo2 c5667lo2 = (C5667lo2) this.d;
                synchronized (c5667lo2.o) {
                    c5667lo2.k = null;
                    c5667lo2.l = 0;
                    c5667lo2.m = false;
                }
                File file = W5.a;
                String p0 = AbstractC1564Pa2.p0(80, str);
                int i5 = c5667lo2.q;
                StringBuilder l = AbstractC8195vw.l("STT renew failed code=", i, " reason=", p0, " tries=");
                l.append(i5);
                W5.c(l.toString());
                return;
            }
            return;
        }
        C5667lo2 c5667lo22 = (C5667lo2) this.d;
        c5667lo22.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - c5667lo22.r;
        long j2 = elapsedRealtime - (c5667lo22.s != 0 ? c5667lo22.s : c5667lo22.r);
        synchronized (c5667lo22.o) {
            if (i4 != c5667lo22.g.get()) {
                return;
            }
            boolean z = c5667lo22.h;
            c5667lo22.h = false;
            c5667lo22.e = null;
            c5667lo22.h();
            if (c5667lo22.f) {
                return;
            }
            if (z) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                if (AbstractC1564Pa2.x(lowerCase, "goaway", false) || AbstractC1564Pa2.x(lowerCase, "go away", false)) {
                    c = 3;
                } else if ((AbstractC1564Pa2.x(lowerCase, "operation was aborted", false) || AbstractC1564Pa2.x(lowerCase, "client inactivity", false)) && j2 >= 45000) {
                    c = 2;
                }
                if (c == 1) {
                    File file2 = W5.a;
                    StringBuilder q = AbstractC5894mj.q("STT recycled kind=", i, c == 2 ? "idle" : "goaway", " code=", " age_ms=");
                    q.append(j);
                    q.append(" idle_ms=");
                    q.append(j2);
                    q.append(" - reconnecting quietly");
                    W5.c(q.toString());
                    c5667lo22.j(true);
                    return;
                }
                List list = AbstractC3110bb2.a;
                int a = AbstractC3110bb2.a(str, i2, z || c5667lo22.w);
                if (a != 2 || c5667lo22.i || !(!c5667lo22.b.isEmpty())) {
                    File file3 = W5.a;
                    StringBuilder p = AbstractC5894mj.p(i, i2, "STT lost code=", " http=", " cause=");
                    p.append(AbstractC2628Zg2.D(a));
                    p.append(" reason=");
                    p.append(str);
                    W5.c(p.toString());
                    c5667lo22.c.j(a, AbstractC2396Xa2.p(str) ? AbstractC4244g8.j("close ", i) : str);
                    return;
                }
                c5667lo22.i = true;
                File file4 = W5.a;
                W5.c("STT handshake refused (close " + i + " " + str + ") — retrying without language hints");
                c5667lo22.j(false);
                return;
            }
            c = 1;
            if (c == 1) {
            }
        }
    }

    public void r(C3271cF1 c3271cF1, String str) {
        Object rk1;
        String optString;
        String optString2;
        long j;
        String obj;
        int i = ((C5667lo2) this.d).g.get();
        int i2 = this.b;
        if (!(i2 == i)) {
            if (i2 == ((C5667lo2) this.d).l) {
                C5667lo2 c5667lo2 = (C5667lo2) this.d;
                c5667lo2.getClass();
                try {
                    rk1 = Boolean.valueOf(new JSONObject(str).has("setupComplete"));
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj2 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj2;
                }
                if (((Boolean) rk1).booleanValue()) {
                    synchronized (c5667lo2.o) {
                        if (c5667lo2.k != c3271cF1) {
                            return;
                        }
                        c5667lo2.m = true;
                        c5667lo2.i();
                        return;
                    }
                }
                return;
            }
            return;
        }
        C5667lo2 c5667lo22 = (C5667lo2) this.d;
        c5667lo22.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("setupComplete")) {
                c5667lo22.h = true;
                c5667lo22.r = SystemClock.elapsedRealtime();
                W5.c("STT ready");
                c5667lo22.c.a();
                return;
            }
            if (jSONObject.has("goAway") && c5667lo22.p == 0) {
                JSONObject optJSONObject = jSONObject.optJSONObject("goAway");
                String optString3 = optJSONObject != null ? optJSONObject.optString("timeLeft") : null;
                Double j2 = (optString3 == null || (obj = AbstractC1564Pa2.s0(optString3).toString()) == null) ? null : AbstractC2188Va2.j(AbstractC1564Pa2.Z(obj, "s"));
                if (j2 != null && j2.doubleValue() > 0.0d) {
                    j = (long) (j2.doubleValue() * 1000);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    c5667lo22.q = 0;
                    c5667lo22.p = elapsedRealtime + j;
                    File file = W5.a;
                    W5.c("STT goAway time_left_ms=" + j + " age_ms=" + (elapsedRealtime - c5667lo22.r));
                }
                j = 20000;
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                c5667lo22.q = 0;
                c5667lo22.p = elapsedRealtime2 + j;
                File file2 = W5.a;
                W5.c("STT goAway time_left_ms=" + j + " age_ms=" + (elapsedRealtime2 - c5667lo22.r));
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("voiceActivity");
            String optString4 = optJSONObject2 != null ? optJSONObject2.optString("type") : null;
            if (TX2.b(optString4, "ACTIVITY_START")) {
                c5667lo22.v = true;
            } else if (TX2.b(optString4, "ACTIVITY_END")) {
                c5667lo22.v = false;
            }
            JSONObject optJSONObject3 = jSONObject.optJSONObject("serverContent");
            if (optJSONObject3 != null) {
                JSONObject optJSONObject4 = optJSONObject3.optJSONObject("interimInputTranscription");
                if (optJSONObject4 != null && (optString2 = optJSONObject4.optString("text")) != null) {
                    if (!(!AbstractC2396Xa2.p(optString2))) {
                        optString2 = null;
                    }
                    if (optString2 != null) {
                        c5667lo22.t = SystemClock.elapsedRealtime();
                        c5667lo22.c.d(optString2);
                    }
                }
                JSONObject optJSONObject5 = optJSONObject3.optJSONObject("inputTranscription");
                if (optJSONObject5 != null && (optString = optJSONObject5.optString("text")) != null) {
                    String str2 = AbstractC2396Xa2.p(optString) ^ true ? optString : null;
                    if (str2 != null) {
                        c5667lo22.t = SystemClock.elapsedRealtime();
                        c5667lo22.c.h(str2);
                    }
                }
            }
            if (c5667lo22.p != 0) {
                c5667lo22.i();
            }
        } catch (Exception unused) {
        }
    }

    public C8087vV(C5667lo2 c5667lo2, int i) {
        this.d = c5667lo2;
        this.b = i;
    }
}
