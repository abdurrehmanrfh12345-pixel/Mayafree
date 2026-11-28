package defpackage;

import android.util.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ga0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0627Ga0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1147La0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ byte[] U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0627Ga0(C1147La0 c1147La0, String str, String str2, byte[] bArr, String str3, String str4, CS cs) {
        super(2, cs);
        this.R = c1147La0;
        this.S = str;
        this.T = str2;
        this.U = bArr;
        this.V = str3;
        this.W = str4;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0627Ga0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0627Ga0(this.R, this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1147La0 c1147La0 = this.R;
        if (AbstractC2396Xa2.p(c1147La0.a)) {
            return new C0315Da0("Gemini API key missing — add it in Settings > Advanced.");
        }
        JSONArray jSONArray = new JSONArray();
        String str = this.S;
        if (str != null) {
            jSONArray.put(new JSONObject().put("text", AbstractC5894mj.k(this.T, "\" (content below):\n\n", str, new StringBuilder("FILE \""))));
        } else {
            byte[] bArr = this.U;
            if (bArr == null) {
                return new C0315Da0("File is empty.");
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("mime_type", this.W);
            jSONObject2.put("data", Base64.encodeToString(bArr, 2));
            jSONObject.put("inline_data", jSONObject2);
            jSONArray.put(jSONObject);
        }
        String str2 = this.V;
        if (AbstractC2396Xa2.p(str2)) {
            str2 = "Is file ka short, clear summary do.";
        }
        jSONArray.put(new JSONObject().put("text", "Tum Maya ho — user ki pyaari Hinglish AI companion. User ne upar wali file bheji hai aur ye poochha hai: \"" + str2 + "\". Hinglish me friendly aur seedha jawab do. Agar user ne code/list/draft maanga hai to wo hissa clean text me do taaki copy ho sake. Faaltu formality mat karo."));
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("role", "user");
        jSONObject4.put("parts", jSONArray);
        jSONObject3.put("contents", jSONArray2.put(jSONObject4));
        jSONObject3.put("generationConfig", new JSONObject().put("maxOutputTokens", 8192));
        return c1147La0.a(jSONObject3.toString(), false);
    }
}
