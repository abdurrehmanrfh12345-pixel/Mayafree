package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class RY extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4526hF2 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RY(C4526hF2 c4526hF2, String str, CS cs) {
        super(2, cs);
        this.R = c4526hF2;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((RY) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new RY(this.R, this.S, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f0, code lost:
    
        if (r3.length() == 0) goto L29;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C8886yh0 c8886yh0;
        int i;
        String str;
        LX2.c(obj);
        C4526hF2 c4526hF2 = this.R;
        if (AbstractC2396Xa2.p((String) c4526hF2.O)) {
            C5744m71 c5744m71 = C2586Yw0.a;
            if (!C2586Yw0.a()) {
                return null;
            }
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject k = AT0.k("role", "user");
        k.put("parts", new JSONArray().put(new JSONObject().put("text", this.S)));
        jSONObject.put("contents", jSONArray.put(k));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("temperature", 0.5d);
        jSONObject2.put("maxOutputTokens", 8192);
        jSONObject.put("generationConfig", jSONObject2);
        String jSONObject3 = jSONObject.toString();
        Iterator it = ((List) c4526hF2.P).iterator();
        while (it.hasNext()) {
            AbstractC6829qS2 b = C9136zh0.a.b((String) it.next(), jSONObject3, (String) c4526hF2.O, (C0868Ii1) c4526hF2.Q);
            if (b instanceof C8386wh0) {
                String str2 = ((C8386wh0) b).a;
                return null;
            }
            if (!(b instanceof C8636xh0) && (b instanceof C8886yh0) && 200 <= (i = (c8886yh0 = (C8886yh0) b).a) && i < 300) {
                try {
                    JSONArray jSONArray2 = new JSONObject(c8886yh0.b).getJSONArray("candidates").getJSONObject(0).getJSONObject("content").getJSONArray("parts");
                    StringBuilder sb = new StringBuilder();
                    int length = jSONArray2.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        sb.append(jSONArray2.getJSONObject(i2).optString("text"));
                    }
                    str = AbstractC1564Pa2.s0(sb.toString()).toString();
                } catch (Exception unused) {
                }
            }
        }
        return null;
        str = null;
        if (str != null) {
            return str;
        }
    }
}
