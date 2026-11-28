package defpackage;

import android.util.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ia0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0835Ia0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1147La0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ byte[] T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0835Ia0(C1147La0 c1147La0, String str, byte[] bArr, String str2, CS cs) {
        super(2, cs);
        this.R = c1147La0;
        this.S = str;
        this.T = bArr;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0835Ia0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0835Ia0(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1147La0 c1147La0 = this.R;
        if (AbstractC2396Xa2.p(c1147La0.a)) {
            return new C0315Da0("Gemini API key missing — add it in Settings > Advanced.");
        }
        JSONArray put = new JSONArray().put(new JSONObject().put("inline_data", new JSONObject().put("mime_type", this.S).put("data", Base64.encodeToString(this.T, 2)))).put(new JSONObject().put("text", this.U));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", put)));
        jSONObject.put("generationConfig", new JSONObject().put("maxOutputTokens", 8192).put("temperature", 0));
        return c1147La0.a(jSONObject.toString(), false);
    }
}
