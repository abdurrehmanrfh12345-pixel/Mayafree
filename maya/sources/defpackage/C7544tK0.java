package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: tK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7544tK0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ QG1 P;
    public final /* synthetic */ C7562tO2 Q;
    public final /* synthetic */ StringBuilder R;
    public final /* synthetic */ UG1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ UG1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7544tK0(QG1 qg1, UG1 ug1, String str, StringBuilder sb, C7562tO2 c7562tO2, UG1 ug12) {
        super(2);
        this.P = qg1;
        this.S = ug1;
        this.T = str;
        this.R = sb;
        this.Q = c7562tO2;
        this.U = ug12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        Object rk1;
        JSONObject optJSONObject;
        String optString;
        JSONObject optJSONObject2;
        Object rk12;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        StringBuilder sb = this.R;
        C7562tO2 c7562tO2 = this.Q;
        UG1 ug1 = this.U;
        UG1 ug12 = this.S;
        String str = this.T;
        QG1 qg1 = this.P;
        switch (this.O) {
            case 0:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                C8544xK0 c8544xK0 = C8544xK0.a;
                try {
                    rk1 = new JSONObject(str3);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                JSONObject jSONObject = (JSONObject) rk1;
                if (jSONObject != null) {
                    if (str2.length() == 0) {
                        str2 = jSONObject.optString("type");
                    }
                    if (str2 != null) {
                        switch (str2.hashCode()) {
                            case -1286099654:
                                if (str2.equals("message_stop")) {
                                    qg1.N = true;
                                    break;
                                }
                                break;
                            case -1228685952:
                                if (str2.equals("message_delta") && (optJSONObject = jSONObject.optJSONObject("delta")) != null && (optString = optJSONObject.optString("stop_reason")) != null) {
                                    String str4 = AbstractC2396Xa2.p(optString) ^ true ? optString : null;
                                    if (str4 != null) {
                                        ug1.N = str4;
                                        break;
                                    }
                                }
                                break;
                            case 96784904:
                                if (str2.equals("error")) {
                                    JSONObject optJSONObject3 = jSONObject.optJSONObject("error");
                                    String optString2 = optJSONObject3 != null ? optJSONObject3.optString("message") : null;
                                    ug12.N = AbstractC5894mj.k(str, ": ", AbstractC1564Pa2.p0(160, optString2 != null ? optString2 : "error"), new StringBuilder());
                                    break;
                                }
                                break;
                            case 1521756864:
                                if (str2.equals("content_block_delta") && (optJSONObject2 = jSONObject.optJSONObject("delta")) != null) {
                                    String optString3 = optJSONObject2.optString("type");
                                    if (!TX2.b(optString3, "text_delta")) {
                                        if (TX2.b(optString3, "thinking_delta")) {
                                            String optString4 = optJSONObject2.optString("thinking");
                                            String str5 = optString4.length() > 0 ? optString4 : null;
                                            if (str5 != null) {
                                                c7562tO2.getClass();
                                                C7562tO2.P(str5);
                                                break;
                                            }
                                        }
                                    } else {
                                        String optString5 = optJSONObject2.optString("text");
                                        String str6 = optString5.length() > 0 ? optString5 : null;
                                        if (str6 != null) {
                                            sb.append(str6);
                                            c7562tO2.getClass();
                                            C7562tO2.O(str6);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }
                return c0589Fq2;
            default:
                String str7 = (String) obj2;
                if (TX2.b(AbstractC1564Pa2.s0(str7).toString(), "[DONE]")) {
                    qg1.N = true;
                } else {
                    C8544xK0 c8544xK02 = C8544xK0.a;
                    try {
                        rk12 = new JSONObject(str7);
                    } catch (Throwable th2) {
                        rk12 = new RK1(th2);
                    }
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    JSONObject jSONObject2 = (JSONObject) rk12;
                    if (jSONObject2 != null) {
                        JSONObject optJSONObject4 = jSONObject2.optJSONObject("error");
                        if (optJSONObject4 != null) {
                            ug12.N = AbstractC5894mj.k(str, ": ", AbstractC1564Pa2.p0(160, optJSONObject4.optString("message")), new StringBuilder());
                        } else {
                            JSONArray optJSONArray = jSONObject2.optJSONArray("choices");
                            JSONObject optJSONObject5 = optJSONArray != null ? optJSONArray.optJSONObject(0) : null;
                            if (optJSONObject5 != null) {
                                String optString6 = optJSONObject5.optString("finish_reason");
                                String str8 = (!(AbstractC2396Xa2.p(optString6) ^ true) || optString6.equals("null")) ? null : optString6;
                                if (str8 != null) {
                                    ug1.N = str8;
                                }
                                JSONObject optJSONObject6 = optJSONObject5.optJSONObject("delta");
                                if (optJSONObject6 != null) {
                                    String optString7 = optJSONObject6.optString("reasoning_content");
                                    if (optString7.length() == 0) {
                                        optString7 = optJSONObject6.optString("reasoning");
                                    }
                                    if (optString7.length() > 0 && !optString7.equals("null")) {
                                        c7562tO2.getClass();
                                        C7562tO2.P(optString7);
                                    }
                                    String optString8 = optJSONObject6.optString("content");
                                    if (optString8.length() > 0 && !optString8.equals("null")) {
                                        sb.append(optString8);
                                        c7562tO2.getClass();
                                        C7562tO2.O(optString8);
                                    }
                                }
                            }
                        }
                    }
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7544tK0(QG1 qg1, C7562tO2 c7562tO2, StringBuilder sb, UG1 ug1, String str, UG1 ug12) {
        super(2);
        this.P = qg1;
        this.Q = c7562tO2;
        this.R = sb;
        this.S = ug1;
        this.T = str;
        this.U = ug12;
    }
}
