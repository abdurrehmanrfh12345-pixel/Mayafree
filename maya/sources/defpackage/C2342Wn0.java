package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Wn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2342Wn0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2909ao0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2342Wn0(C2909ao0 c2909ao0, String str, String str2, CS cs) {
        super(2, cs);
        this.R = c2909ao0;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2342Wn0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2342Wn0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        JSONObject jSONObject;
        LX2.c(obj);
        C5744m71 c5744m71 = C2909ao0.d;
        C2909ao0 c2909ao0 = this.R;
        c2909ao0.getClass();
        String c = SJ2.c(this.S);
        C7164ro0 c7164ro0 = null;
        C8155vm b = c == null ? null : c2909ao0.b(new C6246o8(c2909ao0, c, "/info", this.T, 16));
        if (b != null && (jSONObject = (JSONObject) b.b) != null) {
            String k = AbstractC8195vw.k("id", jSONObject);
            if (!AbstractC2396Xa2.p(k)) {
                JSONArray optJSONArray = jSONObject.optJSONArray("channels");
                C5040jJ0 c5040jJ0 = new C5040jJ0();
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                        if (optJSONObject != null) {
                            c5040jJ0.add(new C8910yn0(optJSONObject.optInt("ch", i + 1), optJSONObject.optInt("gpio", -1), optJSONObject.optString("type", "relay"), optJSONObject.optString("label", ""), optJSONObject.optString("state", "")));
                        }
                    }
                }
                C5040jJ0 e = AbstractC4716i03.e(c5040jJ0);
                JSONObject optJSONObject2 = jSONObject.optJSONObject("cloud");
                String optString = jSONObject.optString("name", k);
                String optString2 = jSONObject.optString("firmware", "");
                String optString3 = jSONObject.optString("model", "esp32");
                boolean optBoolean = optJSONObject2 != null ? optJSONObject2.optBoolean("connected", false) : false;
                int optInt = jSONObject.optInt("v", 0);
                JSONObject optJSONObject3 = jSONObject.optJSONObject("auth");
                boolean optBoolean2 = optJSONObject3 != null ? optJSONObject3.optBoolean("default", false) : false;
                JSONObject optJSONObject4 = jSONObject.optJSONObject("auth");
                c7164ro0 = new C7164ro0(k, optString, optString2, optString3, e, optBoolean, optInt, optBoolean2, optJSONObject4 != null ? optJSONObject4.optBoolean("member", false) : false, AbstractC1564Pa2.s0(jSONObject.optString("ble", "")).toString());
            }
        }
        return c7164ro0;
    }
}
