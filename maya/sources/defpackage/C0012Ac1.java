package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ac1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0012Ac1 extends AbstractC8582xT2 {
    public boolean a;
    public final /* synthetic */ YJ0 b;
    public final /* synthetic */ C0116Bc1 c;

    public C0012Ac1(YJ0 yj0, C0116Bc1 c0116Bc1) {
        this.b = yj0;
        this.c = c0116Bc1;
    }

    @Override // defpackage.AbstractC8582xT2
    public final void i(CB2 cb2, int i, String str) {
        o(i, str, 0);
    }

    @Override // defpackage.AbstractC8582xT2
    public final void j(CB2 cb2, int i, String str) {
        ((C3271cF1) cb2).c(1000, null);
        o(i, str, 0);
    }

    @Override // defpackage.AbstractC8582xT2
    public final void k(CB2 cb2, Throwable th, JK1 jk1) {
        String message = th.getMessage();
        if (message == null) {
            message = "failure";
        }
        o(0, message, jk1 != null ? jk1.Q : 0);
    }

    @Override // defpackage.AbstractC8582xT2
    public final void l(C3271cF1 c3271cF1, C2677Zt c2677Zt) {
        C0116Bc1.a(this.c, c2677Zt.p());
    }

    @Override // defpackage.AbstractC8582xT2
    public final void m(C3271cF1 c3271cF1, String str) {
        C0116Bc1.a(this.c, str);
    }

    @Override // defpackage.AbstractC8582xT2
    public final void n(CB2 cb2) {
        String str;
        C3290cK0 c3290cK0 = AbstractC3541dK0.a;
        YJ0 yj0 = this.b;
        String str2 = (AbstractC3541dK0.b.contains(yj0) || (str = (String) AbstractC3541dK0.a.f.get(yj0)) == null) ? yj0.N : str;
        C4868ic1 c4868ic1 = this.c.c;
        String X = AbstractC1564Pa2.X("models/", str2);
        c4868ic1.getClass();
        if (!AbstractC2396Xa2.p(X)) {
            c4868ic1.l = X;
        }
        C0116Bc1 c0116Bc1 = this.c;
        Integer num = this.b.P;
        c0116Bc1.getClass();
        JSONObject jSONObject = new JSONObject();
        JSONObject k = AT0.k("model", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("responseModalities", new JSONArray().put("AUDIO"));
        if (num != null) {
            jSONObject2.put("thinkingConfig", new JSONObject().put("thinkingBudget", num.intValue()));
        }
        jSONObject2.put("speechConfig", new JSONObject().put("voiceConfig", new JSONObject().put("prebuiltVoiceConfig", new JSONObject().put("voiceName", c0116Bc1.b))));
        k.put("generationConfig", jSONObject2);
        k.put("outputAudioTranscription", new JSONObject());
        k.put("systemInstruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", c0116Bc1.d))));
        ((C3271cF1) cb2).j(jSONObject.put("setup", k).toString());
    }

    public final void o(int i, String str, int i2) {
        if (this.a) {
            return;
        }
        this.a = true;
        this.c.g = false;
        this.c.e = null;
        if (this.c.f) {
            return;
        }
        C4868ic1 c4868ic1 = this.c.c;
        C3363cc1 c3363cc1 = new C3363cc1(i, i2, str, c4868ic1.c.d0());
        c4868ic1.k = c3363cc1;
        c4868ic1.i = true;
        c4868ic1.c.h0(Boolean.FALSE);
        c4868ic1.b.o(c3363cc1);
    }
}
