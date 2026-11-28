package defpackage;

import java.io.IOException;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class QP extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ YP R;
    public final /* synthetic */ WP S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QP(YP yp, WP wp, CS cs) {
        super(2, cs);
        this.R = yp;
        this.S = wp;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((QP) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new QP(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C2215Vh1 c2215Vh1 = this.R.h;
        if (c2215Vh1 != null) {
            String str = c2215Vh1.a;
            if (!AbstractC2396Xa2.p(str)) {
                String str2 = c2215Vh1.d;
                if (!AbstractC2396Xa2.p(str2)) {
                    Set set = C2319Wh1.a;
                    C7314sP0 c7314sP0 = new C7314sP0();
                    c7314sP0.put("client_id", str);
                    if (!c2215Vh1.e.isEmpty()) {
                        c7314sP0.put("scope", SK.R(c2215Vh1.e, c2215Vh1.f, null, null, null, 62));
                    }
                    String a = C2319Wh1.a(c7314sP0.b());
                    C7363sb1 c7363sb1 = WP.c;
                    KP j = this.S.j(str2, a);
                    JSONObject jSONObject = j != null ? j.b : null;
                    if (jSONObject == null) {
                        return new SK1(new RK1(new IOException("network")));
                    }
                    String optString = jSONObject.optString("device_code");
                    String optString2 = jSONObject.optString("user_code");
                    if (AbstractC2396Xa2.p(optString) || AbstractC2396Xa2.p(optString2)) {
                        return new SK1(new RK1(new IllegalStateException(jSONObject.optString("error", "no device code"))));
                    }
                    String optString3 = jSONObject.optString("verification_uri");
                    if (AbstractC2396Xa2.p(optString3)) {
                        optString3 = "https://github.com/login/device";
                    }
                    return new SK1(new JP(BU2.f(jSONObject.optLong("interval", 5L), 1L), jSONObject.optLong("expires_in", 900L), optString, optString2, optString3));
                }
            }
        }
        return new SK1(new RK1(new IllegalStateException("device flow not configured")));
    }
}
