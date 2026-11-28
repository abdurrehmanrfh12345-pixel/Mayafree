package defpackage;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ja0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0939Ja0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1147La0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0939Ja0(C1147La0 c1147La0, String str, String str2, String str3, String str4, CS cs) {
        super(2, cs);
        this.R = c1147La0;
        this.S = str;
        this.T = str2;
        this.U = str3;
        this.V = str4;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0939Ja0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0939Ja0(this.R, this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1147La0 c1147La0 = this.R;
        if (AbstractC2396Xa2.p(c1147La0.a)) {
            return new C0315Da0("Gemini API key missing — add it in Settings > Advanced.");
        }
        String str = this.S;
        if (AbstractC2396Xa2.p(str)) {
            return new C0315Da0("Bhejne ke liye kuch likha hi nahi hai.");
        }
        StringBuilder sb = new StringBuilder("RECIPIENT LANGUAGE: ");
        sb.append(this.T);
        sb.append("\nOWNER LANGUAGE: ");
        sb.append(this.U);
        sb.append('\n');
        String str2 = this.V;
        if (!AbstractC2396Xa2.p(str2)) {
            sb.append("\nThe conversation so far (oldest first):\n");
            sb.append(str2);
            sb.append('\n');
        }
        String k = AbstractC5894mj.k("\nThe owner wants to say this:\n", str, "\n\nAnswer with the two labelled lines and nothing else.", sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("system_instruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", "You are a translation engine for a message the owner is about to send to another person. You are NOT a chat assistant: never greet, never comment, never answer the owner, never add anything they did not say.\n\nReply with exactly these two labelled lines:\n\nREPLY: <the owner's message, written in the RECIPIENT LANGUAGE>\nBACK: <what REPLY literally says, written in the OWNER LANGUAGE>\n\nRules:\n- Write REPLY in the owner's own voice, first person, as if they typed it themselves. Never write about them in the third person.\n- Keep their meaning, tone and level of politeness. Do not make a blunt message formal or a warm one flat. Do not add greetings or sign-offs they did not say.\n- Names, numbers, dates, times, amounts and places must survive exactly.\n- BACK must be produced by translating REPLY back. It is the owner's ONLY way to check a message they cannot read, so it must never be a copy of what they typed — if REPLY drifted, BACK has to show that.\n- Use the conversation so far to resolve a short reply (\"haan, theek hai\") into something that answers what was actually asked.\n- No markdown, no code fences, no quotes around the values, and no lines outside those two labels."))));
        JSONArray jSONArray = new JSONArray();
        JSONObject k2 = AT0.k("role", "user");
        k2.put("parts", new JSONArray().put(new JSONObject().put("text", k)));
        jSONObject.put("contents", jSONArray.put(k2));
        JSONArray jSONArray2 = new JSONArray();
        Iterator it = TK.m("HARM_CATEGORY_HARASSMENT", "HARM_CATEGORY_HATE_SPEECH", "HARM_CATEGORY_SEXUALLY_EXPLICIT", "HARM_CATEGORY_DANGEROUS_CONTENT").iterator();
        while (it.hasNext()) {
            jSONArray2.put(new JSONObject().put("category", (String) it.next()).put("threshold", "BLOCK_ONLY_HIGH"));
        }
        jSONObject.put("safetySettings", jSONArray2);
        jSONObject.put("generationConfig", new JSONObject().put("temperature", 0.2d).put("maxOutputTokens", 2048));
        return c1147La0.a(jSONObject.toString(), false);
    }
}
