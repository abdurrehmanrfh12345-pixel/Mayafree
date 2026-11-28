package defpackage;

import android.util.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Bc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0116Bc1 {
    public final String a;
    public final String b;
    public final C4868ic1 c;
    public final String d;
    public volatile CB2 e;
    public volatile boolean f;
    public volatile boolean g;

    public C0116Bc1(String str, String str2, C4868ic1 c4868ic1, String str3) {
        this.a = str;
        this.b = str2;
        this.c = c4868ic1;
        this.d = str3;
    }

    public static final void a(C0116Bc1 c0116Bc1, String str) {
        String optString;
        JSONArray optJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("setupComplete")) {
                c0116Bc1.g = true;
                c0116Bc1.c.c.h0(Boolean.TRUE);
                return;
            }
            if (jSONObject.has("goAway")) {
                c0116Bc1.c.j = true;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("serverContent");
            if (optJSONObject == null) {
                return;
            }
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("modelTurn");
            if (optJSONObject2 != null && (optJSONArray = optJSONObject2.optJSONArray("parts")) != null) {
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject optJSONObject3 = optJSONArray.optJSONObject(i);
                    if (optJSONObject3 != null && !optJSONObject3.optBoolean("thought")) {
                        JSONObject optJSONObject4 = optJSONObject3.optJSONObject("inlineData");
                        String optString2 = optJSONObject4 != null ? optJSONObject4.optString("data") : null;
                        if (optString2 == null) {
                            optString2 = "";
                        }
                        if (optString2.length() > 0) {
                            C4868ic1 c4868ic1 = c0116Bc1.c;
                            byte[] decode = Base64.decode(optString2, 0);
                            if (!c4868ic1.g) {
                                c4868ic1.m.R.l(decode);
                            }
                            c4868ic1.b.o(C3113bc1.a);
                        }
                    }
                }
            }
            JSONObject optJSONObject5 = optJSONObject.optJSONObject("outputTranscription");
            if (optJSONObject5 != null && (optString = optJSONObject5.optString("text")) != null) {
                String str2 = optString.length() > 0 ? optString : null;
                if (str2 != null) {
                    c0116Bc1.c.b.o(new C3614dc1(str2));
                }
            }
            if (optJSONObject.optBoolean("generationComplete")) {
                c0116Bc1.c.b.o(C3113bc1.c);
            }
            if (optJSONObject.optBoolean("turnComplete")) {
                c0116Bc1.c.b.o(C3113bc1.d);
            }
        } catch (Exception unused) {
        }
    }
}
