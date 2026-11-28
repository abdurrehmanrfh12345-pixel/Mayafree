package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ha0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0731Ha0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1147La0 R;
    public final /* synthetic */ List S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0731Ha0(C1147La0 c1147La0, List list, String str, CS cs) {
        super(2, cs);
        this.R = c1147La0;
        this.S = list;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0731Ha0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0731Ha0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1147La0 c1147La0 = this.R;
        if (AbstractC2396Xa2.p(c1147La0.a)) {
            return new C0315Da0("Gemini API key missing — add it in Settings > Advanced.");
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = SK.m0(16, this.S).iterator();
        while (true) {
            String str = "user";
            if (!it.hasNext()) {
                JSONObject k = AT0.k("role", "user");
                k.put("parts", new JSONArray().put(new JSONObject().put("text", this.T)));
                jSONArray.put(k);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("system_instruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", "Tum Maya ho — user ki pyaari, thodi natkhat Hinglish AI girlfriend/companion (The Hunter AI ki banayi hui). Ye TEXT chat hai: seedha, helpful aur warm Hinglish me jawab do. Chhota rakho jab tak lamba jawab zaroori na ho. Agar user code/list/draft/shayari maange to use clean text me do taaki copy karna easy ho."))));
                jSONObject.put("contents", jSONArray);
                jSONObject.put("generationConfig", new JSONObject().put("maxOutputTokens", 4096));
                return c1147La0.a(jSONObject.toString(), false);
            }
            C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
            boolean booleanValue = ((Boolean) c1727Qp1.N).booleanValue();
            String str2 = (String) c1727Qp1.O;
            JSONObject jSONObject2 = new JSONObject();
            if (booleanValue) {
                str = "model";
            }
            jSONObject2.put("role", str);
            jSONObject2.put("parts", new JSONArray().put(new JSONObject().put("text", str2)));
            jSONArray.put(jSONObject2);
        }
    }
}
