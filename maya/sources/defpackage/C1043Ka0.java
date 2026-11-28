package defpackage;

import android.util.Base64;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ka0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1043Ka0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1147La0 R;
    public final /* synthetic */ byte[] S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1043Ka0(C1147La0 c1147La0, byte[] bArr, String str, String str2, String str3, String str4, String str5, CS cs) {
        super(2, cs);
        this.R = c1147La0;
        this.S = bArr;
        this.T = str;
        this.U = str2;
        this.V = str3;
        this.W = str4;
        this.X = str5;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1043Ka0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1043Ka0(this.R, this.S, this.T, this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1147La0 c1147La0 = this.R;
        if (AbstractC2396Xa2.p(c1147La0.a)) {
            return new C0315Da0("Gemini API key missing — add it in Settings > Advanced.");
        }
        byte[] bArr = this.S;
        if (bArr.length == 0) {
            return new C0315Da0("Audio khaali hai.");
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("inline_data", new JSONObject().put("mime_type", this.T).put("data", Base64.encodeToString(bArr, 2)));
        jSONArray.put(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        StringBuilder sb = new StringBuilder("Voice note the user received");
        String str = this.U;
        if (!AbstractC2396Xa2.p(str)) {
            AbstractC1815Rl1.k(" (length ", str, ")", sb);
        }
        sb.append(", file \"");
        sb.append(this.V);
        sb.append("\".\nTARGET LANGUAGE: ");
        sb.append(this.W);
        sb.append('\n');
        String str2 = this.X;
        if (!AbstractC2396Xa2.p(str2)) {
            sb.append("\nEarlier notes in what looks like the same conversation (oldest first — use them only to resolve pronouns, names and the subject; ignore them if this note is clearly unrelated):\n");
            sb.append(str2);
            sb.append('\n');
        }
        sb.append("\nAnswer with the four labelled lines and nothing else.");
        jSONArray.put(jSONObject2.put("text", sb.toString()));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("system_instruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", "You are a transcription and translation engine inside a phone assistant. You are NOT a chat assistant: never greet, never address the user, never answer or react to what the speaker said, never add anything of your own.\n\nReply with exactly these four labelled lines:\n\nLANG: <English name of the language actually spoken, or \"unknown\">\nSAME: <\"yes\" if that language is the same as the TARGET LANGUAGE, else \"no\">\nROMAN: <everything that was said, verbatim, written in Latin script>\nTRANSLATION: <the same content in the TARGET LANGUAGE>\n\nRules:\n- TRANSLATION carries the speaker's own meaning, tone and register. Do not summarise it, do not soften it, do not make it polite, do not answer it, do not explain it.\n- Names, numbers, dates, times, amounts and place names must survive exactly as spoken.\n- Speech that mixes two languages is normal: name the main one in LANG and translate the whole thing.\n- ROMAN is Latin script for every language, so the user can check a name or a number themselves.\n- If part of the audio is unclear, write [unclear] at that point. Never guess a word.\n- If SAME is yes, TRANSLATION is simply the cleanly written form of what was said.\n- If there is no speech at all (silence, music, noise), write \"LANG: none\" and leave ROMAN and TRANSLATION empty.\n- No markdown, no code fences, no quotes around the values, and no lines outside those four labels."))));
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("role", "user");
        jSONObject4.put("parts", jSONArray);
        jSONObject3.put("contents", jSONArray2.put(jSONObject4));
        JSONArray jSONArray3 = new JSONArray();
        Iterator it = TK.m("HARM_CATEGORY_HARASSMENT", "HARM_CATEGORY_HATE_SPEECH", "HARM_CATEGORY_SEXUALLY_EXPLICIT", "HARM_CATEGORY_DANGEROUS_CONTENT").iterator();
        while (it.hasNext()) {
            jSONArray3.put(new JSONObject().put("category", (String) it.next()).put("threshold", "BLOCK_ONLY_HIGH"));
        }
        jSONObject3.put("safetySettings", jSONArray3);
        jSONObject3.put("generationConfig", new JSONObject().put("temperature", 0.2d).put("maxOutputTokens", 8192));
        return c1147La0.a(jSONObject3.toString(), true);
    }
}
