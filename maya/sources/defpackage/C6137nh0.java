package defpackage;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: nh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6137nh0 extends AbstractC8582xT2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C6137nh0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.AbstractC8582xT2
    public final void i(CB2 cb2, int i, String str) {
        switch (this.a) {
            case 0:
                C6637ph0.a((C6637ph0) this.b, i, str, "CLOSE");
                return;
            default:
                if (o(cb2)) {
                    C6915qo0.b((C6915qo0) this.b);
                    return;
                }
                return;
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void j(CB2 cb2, int i, String str) {
        switch (this.a) {
            case 0:
                ((C3271cF1) cb2).c(i, str);
                return;
            default:
                ((C3271cF1) cb2).c(1000, null);
                if (o(cb2)) {
                    C6915qo0.b((C6915qo0) this.b);
                    return;
                }
                return;
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void k(CB2 cb2, Throwable th, JK1 jk1) {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                String message = th.getMessage();
                if (message == null) {
                    message = "WebSocket failure";
                }
                sb.append(message);
                if (jk1 != null) {
                    sb.append(" (HTTP " + jk1.Q + ")");
                }
                String sb2 = sb.toString();
                C6637ph0 c6637ph0 = (C6637ph0) this.b;
                c6637ph0.getClass();
                C6637ph0.a(c6637ph0, 0, sb2, "FAILURE");
                return;
            default:
                th.getMessage();
                if (o(cb2)) {
                    C6915qo0.b((C6915qo0) this.b);
                    return;
                }
                return;
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public void l(C3271cF1 c3271cF1, C2677Zt c2677Zt) {
        switch (this.a) {
            case 0:
                ((C6637ph0) this.b).p = System.currentTimeMillis();
                C6637ph0.b((C6637ph0) this.b, c2677Zt.p());
                return;
            default:
                return;
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void m(C3271cF1 c3271cF1, String str) {
        boolean z;
        switch (this.a) {
            case 0:
                ((C6637ph0) this.b).p = System.currentTimeMillis();
                C6637ph0.b((C6637ph0) this.b, str);
                return;
            default:
                C6915qo0 c6915qo0 = (C6915qo0) this.b;
                synchronized (c6915qo0.e) {
                    z = c6915qo0.f == c3271cF1;
                }
                if (z) {
                    try {
                        C6915qo0.a((C6915qo0) this.b, str);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
        }
    }

    @Override // defpackage.AbstractC8582xT2
    public final void n(CB2 cb2) {
        Object obj;
        Integer num;
        List<String> q0;
        boolean z;
        switch (this.a) {
            case 0:
                if (((C6637ph0) this.b).I || cb2 != ((C6637ph0) this.b).m) {
                    W5.c("LIVE late-open after close — cancelled");
                    try {
                        ((C3271cF1) cb2).a();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                AbstractC8766yD0.c("t1", "socket-open");
                C6637ph0 c6637ph0 = (C6637ph0) this.b;
                c6637ph0.getClass();
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                C3290cK0 c3290cK0 = AbstractC3541dK0.a;
                YJ0 yj0 = c6637ph0.b;
                jSONObject2.put("model", (AbstractC3541dK0.b.contains(yj0) || (obj = (String) AbstractC3541dK0.a.f.get(yj0)) == null) ? yj0.N : obj);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("responseModalities", new JSONArray().put("AUDIO"));
                if (c6637ph0.b.O && !c6637ph0.c) {
                    jSONObject3.put("enableAffectiveDialog", true);
                }
                String str = c6637ph0.b.T;
                if ((str == null || jSONObject3.put("thinkingConfig", new JSONObject().put("thinkingLevel", str)) == null) && (num = c6637ph0.b.P) != null) {
                    jSONObject3.put("thinkingConfig", new JSONObject().put("thinkingBudget", num.intValue()));
                }
                JSONObject jSONObject4 = new JSONObject();
                JSONObject jSONObject5 = new JSONObject();
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("voiceName", c6637ph0.d);
                jSONObject5.put("prebuiltVoiceConfig", jSONObject6);
                jSONObject4.put("voiceConfig", jSONObject5);
                String str2 = c6637ph0.h;
                if (str2 != null) {
                    if (!(!AbstractC2396Xa2.p(str2))) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        jSONObject4.put("languageCode", str2);
                    }
                }
                jSONObject3.put("speechConfig", jSONObject4);
                jSONObject2.put("generationConfig", jSONObject3);
                jSONObject2.put("inputAudioTranscription", new JSONObject());
                jSONObject2.put("outputAudioTranscription", new JSONObject());
                if (c6637ph0.j) {
                    JSONObject jSONObject7 = new JSONObject();
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("disabled", true);
                    jSONObject7.put("automaticActivityDetection", jSONObject8);
                    jSONObject7.put("activityHandling", "START_OF_ACTIVITY_INTERRUPTS");
                    jSONObject7.put("turnCoverage", "TURN_INCLUDES_ONLY_ACTIVITY");
                    jSONObject2.put("realtimeInputConfig", jSONObject7);
                } else {
                    XJ0 xj0 = c6637ph0.b.S;
                    if (xj0 == null || !(!C6637ph0.U)) {
                        xj0 = null;
                    }
                    boolean z2 = c6637ph0.b.U && !C6637ph0.V;
                    if (xj0 != null || z2) {
                        JSONObject jSONObject9 = new JSONObject();
                        if (xj0 != null) {
                            c6637ph0.F = true;
                            JSONObject jSONObject10 = new JSONObject();
                            jSONObject10.put("endOfSpeechSensitivity", "END_SENSITIVITY_HIGH");
                            jSONObject10.put("silenceDurationMs", 800);
                            jSONObject9.put("automaticActivityDetection", jSONObject10);
                        }
                        if (z2) {
                            c6637ph0.H = true;
                            jSONObject9.put("turnCoverage", "TURN_INCLUDES_AUDIO_ACTIVITY_AND_ALL_VIDEO");
                        }
                        jSONObject2.put("realtimeInputConfig", jSONObject9);
                    }
                }
                JSONObject jSONObject11 = new JSONObject();
                String str3 = c6637ph0.i;
                if (str3 != null) {
                    jSONObject11.put("handle", str3);
                }
                jSONObject2.put("sessionResumption", jSONObject11);
                JSONObject jSONObject12 = new JSONObject();
                jSONObject12.put("slidingWindow", new JSONObject());
                jSONObject2.put("contextWindowCompression", jSONObject12);
                JSONObject jSONObject13 = new JSONObject();
                jSONObject13.put("parts", new JSONArray().put(new JSONObject().put("text", c6637ph0.e.a())));
                jSONObject2.put("systemInstruction", jSONObject13);
                if (c6637ph0.f.length() > 0) {
                    jSONObject2.put("tools", new JSONArray().put(new JSONObject().put("functionDeclarations", c6637ph0.f)));
                }
                jSONObject.put("setup", jSONObject2);
                String jSONObject14 = jSONObject.toString();
                AbstractC8766yD0.c("t2", "setup-sent bytes=" + jSONObject14.length() + " decls=" + c6637ph0.f.length());
                C3271cF1 c3271cF1 = (C3271cF1) cb2;
                c3271cF1.j(jSONObject14);
                c6637ph0.c(jSONObject14.length(), "setup");
                c6637ph0.J = true;
                synchronized (c6637ph0.K) {
                    q0 = SK.q0(c6637ph0.K);
                    c6637ph0.K.clear();
                }
                for (String str4 : q0) {
                    c3271cF1.j(str4);
                    c6637ph0.c(str4.length(), "held");
                }
                return;
            default:
                C6915qo0 c6915qo0 = (C6915qo0) this.b;
                synchronized (c6915qo0.e) {
                    if (c6915qo0.f == cb2) {
                        c6915qo0.j = true;
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (!z) {
                    ((C3271cF1) cb2).c(1000, null);
                    return;
                }
                ((C6915qo0) this.b).l = 1000L;
                C6915qo0 c6915qo02 = (C6915qo0) this.b;
                M92 m92 = c6915qo02.q;
                Boolean valueOf = Boolean.valueOf(c6915qo02.j);
                m92.getClass();
                m92.j(null, valueOf);
                ((C6915qo0) this.b).o();
                return;
        }
    }

    public boolean o(CB2 cb2) {
        boolean z;
        C6915qo0 c6915qo0 = (C6915qo0) this.b;
        synchronized (c6915qo0.e) {
            if (c6915qo0.f == cb2) {
                c6915qo0.f = null;
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            C6915qo0 c6915qo02 = (C6915qo0) this.b;
            c6915qo02.j = false;
            M92 m92 = c6915qo02.q;
            Boolean bool = Boolean.FALSE;
            m92.getClass();
            m92.j(null, bool);
            ((C6915qo0) this.b).g();
            ((C6915qo0) this.b).o.clear();
        }
        return z;
    }
}
