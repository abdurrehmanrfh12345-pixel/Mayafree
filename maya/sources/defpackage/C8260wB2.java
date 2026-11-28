package defpackage;

import java.net.URLEncoder;
import org.json.JSONObject;

/* renamed from: wB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8260wB2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8260wB2(String str, CS cs) {
        super(2, cs);
        this.R = str;
    }

    public static final String x(String str, JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        String optString = optJSONObject != null ? optJSONObject.optString("displayValue") : null;
        return optString == null ? "" : optString;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8260wB2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8260wB2(this.R, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0095 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:5:0x0030, B:10:0x003a, B:12:0x0040, B:15:0x004d, B:19:0x005c, B:23:0x0068, B:25:0x0070, B:27:0x0078, B:29:0x007e, B:33:0x0088, B:35:0x0095, B:36:0x00a5, B:38:0x00be), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00be A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:5:0x0030, B:10:0x003a, B:12:0x0040, B:15:0x004d, B:19:0x005c, B:23:0x0068, B:25:0x0070, B:27:0x0078, B:29:0x007e, B:33:0x0088, B:35:0x0095, B:36:0x00a5, B:38:0x00be), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a4  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Double d;
        Integer num;
        JSONObject optJSONObject;
        LX2.c(obj);
        String s = AbstractC5894mj.s("https://www.googleapis.com/pagespeedonline/v5/runPagespeed?strategy=mobile&category=performance&url=", URLEncoder.encode(this.R, "UTF-8"));
        try {
            C0868Ii1 c0868Ii1 = (C0868Ii1) AB2.c.getValue();
            OJ1 oj1 = new OJ1();
            oj1.f(s);
            JK1 f = c0868Ii1.b(oj1.a()).f();
            try {
                if (!f.c()) {
                    PZ2.s(f, null);
                    return null;
                }
                YE1 ye1 = f.T;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                JSONObject optJSONObject2 = new JSONObject(y).optJSONObject("lighthouseResult");
                if (optJSONObject2 == null) {
                    PZ2.s(f, null);
                    return null;
                }
                JSONObject optJSONObject3 = optJSONObject2.optJSONObject("audits");
                if (optJSONObject3 == null) {
                    PZ2.s(f, null);
                    return null;
                }
                JSONObject optJSONObject4 = optJSONObject2.optJSONObject("categories");
                if (optJSONObject4 != null && (optJSONObject = optJSONObject4.optJSONObject("performance")) != null) {
                    if (!optJSONObject.has("score") || optJSONObject.isNull("score")) {
                        optJSONObject = null;
                    }
                    if (optJSONObject != null) {
                        d = new Double(optJSONObject.optDouble("score"));
                        num = d == null ? new Integer((int) (d.doubleValue() * 100)) : null;
                        C5249k82 c5249k82 = new C5249k82(num, x("largest-contentful-paint", optJSONObject3), x("cumulative-layout-shift", optJSONObject3), x("total-blocking-time", optJSONObject3));
                        if (num == null) {
                            if (!(!AbstractC2396Xa2.p(r0))) {
                                c5249k82 = null;
                            }
                        }
                        PZ2.s(f, null);
                        return c5249k82;
                    }
                }
                d = null;
                if (d == null) {
                }
                C5249k82 c5249k822 = new C5249k82(num, x("largest-contentful-paint", optJSONObject3), x("cumulative-layout-shift", optJSONObject3), x("total-blocking-time", optJSONObject3));
                if (num == null) {
                }
                PZ2.s(f, null);
                return c5249k822;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
