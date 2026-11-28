package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: ze, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9123ze extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9123ze(String str, CS cs) {
        super(2, cs);
        this.R = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9123ze) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C9123ze(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        IW1.g.getClass();
        String h = UU1.h(this.R);
        if (AbstractC2396Xa2.p(h)) {
            return new C7623te("The key field is empty.", true);
        }
        if (!UU1.f(h)) {
            return new C7623te("That doesn't look like an API key — it has spaces or line breaks in it. Paste just the key itself (it starts with AIza or AQ.).", true);
        }
        C0764Hi1 a = C5637lh0.b.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        a.b(15L, timeUnit);
        C0868Ii1 d = AbstractC8195vw.d(a, 20L, timeUnit, a);
        OJ1 g = AbstractC4244g8.g("https://generativelanguage.googleapis.com/v1beta/models?pageSize=1");
        g.c.p("x-goog-api-key", h);
        g.b();
        try {
            JK1 f = d.b(g.a()).f();
            try {
                YE1 ye1 = f.T;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                if (f.c()) {
                    try {
                        JSONArray optJSONArray = new JSONObject(y).optJSONArray("models");
                        rk1 = Integer.valueOf(optJSONArray != null ? optJSONArray.length() : 0);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = 0;
                    }
                    C8373we c8373we = new C8373we(((Number) rk1).intValue());
                    PZ2.s(f, null);
                    return c8373we;
                }
                String f2 = C3841eW2.f(y);
                boolean p = AbstractC2396Xa2.p(f2);
                int i = f.Q;
                if (p) {
                    f2 = "HTTP " + i;
                }
                Object c7623te = (i == 400 || i == 401) ? new C7623te(f2, false) : i != 403 ? new C8623xe(i, f2) : new C8123ve(f2);
                PZ2.s(f, null);
                return c7623te;
            } finally {
            }
        } catch (IOException e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            return new C7873ue(message);
        } catch (Exception e2) {
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = e2.getClass().getSimpleName();
            }
            return new C8623xe(0, message2);
        }
    }
}
