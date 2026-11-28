package defpackage;

import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: La0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1147La0 {
    public final String a;
    public final C0868Ii1 b;

    public C1147La0(String str) {
        this.a = str;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(20L, timeUnit);
        this.b = AbstractC8195vw.d(c0764Hi1, 120L, timeUnit, c0764Hi1);
    }

    public final AbstractC0523Fa0 a(String str, boolean z) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        Iterator it = AbstractC3532dI.a.iterator();
        String str2 = "Jawab nahi mil paya — thodi der baad try karo.";
        while (it.hasNext()) {
            AbstractC6829qS2 b = C9136zh0.a.b((String) it.next(), str, this.a, this.b);
            if (b instanceof C8386wh0) {
                C8386wh0 c8386wh0 = (C8386wh0) b;
                return new C0315Da0(AbstractC8848yX2.c(c8386wh0.a, c8386wh0.b));
            }
            if (b instanceof C8636xh0) {
                str2 = "Request failed.";
            } else if (b instanceof C8886yh0) {
                C8886yh0 c8886yh0 = (C8886yh0) b;
                String str3 = c8886yh0.b;
                int i = c8886yh0.a;
                if (200 > i || i >= 300) {
                    if (z && i == 400) {
                        String lowerCase = str3.toLowerCase(Locale.ROOT);
                        if (AbstractC1564Pa2.x(lowerCase, "mime", false) || AbstractC1564Pa2.x(lowerCase, "unsupported", false) || AbstractC1564Pa2.x(lowerCase, "not supported", false) || AbstractC1564Pa2.x(lowerCase, "unable to process input image", false)) {
                            return new C0315Da0("MEDIA_REJECTED");
                        }
                    }
                    str2 = AbstractC5894mj.i("Request failed (HTTP ", i, ").");
                } else {
                    String str4 = "";
                    try {
                        JSONArray optJSONArray = new JSONObject(str3).optJSONArray("candidates");
                        JSONArray optJSONArray2 = (optJSONArray == null || (optJSONObject = optJSONArray.optJSONObject(0)) == null || (optJSONObject2 = optJSONObject.optJSONObject("content")) == null) ? null : optJSONObject2.optJSONArray("parts");
                        StringBuilder sb = new StringBuilder();
                        int length = optJSONArray2 != null ? optJSONArray2.length() : 0;
                        for (int i2 = 0; i2 < length; i2++) {
                            JSONObject optJSONObject3 = optJSONArray2.optJSONObject(i2);
                            String optString = optJSONObject3 != null ? optJSONObject3.optString("text") : null;
                            if (optString == null) {
                                optString = "";
                            }
                            sb.append(optString);
                        }
                        str4 = sb.toString();
                    } catch (Exception unused) {
                    }
                    if (!AbstractC2396Xa2.p(str4)) {
                        return new C0419Ea0(AbstractC1564Pa2.s0(str4).toString());
                    }
                    str2 = "Model ne khaali jawab diya.";
                }
            } else {
                continue;
            }
        }
        return new C0315Da0(str2);
    }
}
