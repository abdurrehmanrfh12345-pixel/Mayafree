package defpackage;

import android.os.SystemClock;
import java.net.UnknownHostException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class BH1 extends AbstractC8582xT2 {
    public final int a;
    public final /* synthetic */ C3534dI1 b;

    public BH1(C3534dI1 c3534dI1, int i) {
        this.b = c3534dI1;
        this.a = i;
    }

    @Override // defpackage.AbstractC8582xT2
    public final void i(CB2 cb2, int i, String str) {
        boolean o = o();
        C3534dI1 c3534dI1 = this.b;
        if (o) {
            String str2 = "closed code=" + i + " reason=" + AbstractC1564Pa2.p0(40, str);
            c3534dI1.getClass();
            C3534dI1.L(str2);
        }
        c3534dI1.B(this.a, false);
    }

    @Override // defpackage.AbstractC8582xT2
    public final void j(CB2 cb2, int i, String str) {
        try {
            ((C3271cF1) cb2).c(1000, null);
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void k(CB2 cb2, Throwable th, JK1 jk1) {
        String str;
        String str2;
        int i;
        th.getMessage();
        if (o()) {
            XB xb = this.b.j;
            Integer valueOf = jk1 != null ? Integer.valueOf(jk1.Q) : null;
            String str3 = "code=" + valueOf + " " + th.getClass().getSimpleName();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (xb) {
                if (!str3.equals((String) xb.c) || elapsedRealtime - xb.b >= 600000) {
                    if (!str3.equals((String) xb.c) || (i = xb.a) <= 0) {
                        str = "";
                    } else {
                        str = " (+" + i + " like it since the last line)";
                    }
                    xb.c = str3;
                    xb.b = elapsedRealtime;
                    xb.a = 0;
                    str2 = "failure " + str3 + str;
                } else {
                    xb.a++;
                    str2 = null;
                }
            }
            if (str2 != null) {
                this.b.getClass();
                C3534dI1.L(str2);
            }
            Integer valueOf2 = jk1 != null ? Integer.valueOf(jk1.Q) : null;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((valueOf2 == null || valueOf2.intValue() != 401) && (valueOf2 == null || valueOf2.intValue() != 403)) || (this.b.k != 0 && elapsedRealtime2 - this.b.k <= 60000)) {
                this.b.B(this.a, th instanceof UnknownHostException);
                return;
            }
            this.b.k = elapsedRealtime2;
            C3534dI1 c3534dI1 = this.b;
            synchronized (c3534dI1.o) {
                if (this.a != c3534dI1.p) {
                    return;
                }
                c3534dI1.p++;
                c3534dI1.g = null;
                this.b.G(false);
                C3534dI1 c3534dI12 = this.b;
                KX2.d(c3534dI12.e, null, 0, new C8783yH1(c3534dI12, valueOf2, null), 3);
            }
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void m(C3271cF1 c3271cF1, String str) {
        if (o()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                boolean u = AbstractC2396Xa2.u(jSONObject.optString("type"), "voice.", false);
                C3534dI1 c3534dI1 = this.b;
                if (u) {
                    KX2.d(c3534dI1.A, null, 0, new C9033zH1(c3534dI1, jSONObject, null), 3);
                } else {
                    KX2.d(c3534dI1.e, null, 0, new AH1(c3534dI1, jSONObject, null), 3);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void n(CB2 cb2) {
        if (!o()) {
            try {
                ((C3271cF1) cb2).c(1000, "stale");
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        this.b.i = 2000L;
        XB xb = this.b.j;
        synchronized (xb) {
            xb.c = null;
            xb.a = 0;
        }
        this.b.G(true);
        this.b.getClass();
        C3534dI1.L("connected");
    }

    public final boolean o() {
        return this.a == this.b.p;
    }
}
