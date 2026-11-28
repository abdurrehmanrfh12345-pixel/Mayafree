package defpackage;

import android.util.Base64;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Dh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0343Dh0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0447Eh0 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0343Dh0(C0447Eh0 c0447Eh0, String str, CS cs) {
        super(2, cs);
        this.R = c0447Eh0;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0343Dh0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0343Dh0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object c3996f82;
        JK1 f;
        String y;
        Object c3745e82;
        LX2.c(obj);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("model", "gemini-3.1-flash-tts-preview");
        jSONObject.put("input", this.S);
        jSONObject.put("response_format", new JSONObject().put("type", "audio"));
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject3 = new JSONObject();
        C0447Eh0 c0447Eh0 = this.R;
        jSONObject.put("generation_config", jSONObject2.put("speech_config", jSONArray.put(jSONObject3.put("voice", c0447Eh0.b))));
        String jSONObject4 = jSONObject.toString();
        OJ1 g = AbstractC4244g8.g("https://generativelanguage.googleapis.com/v1beta/interactions");
        g.c.a("x-goog-api-key", c0447Eh0.a);
        C5744m71 c5744m71 = C0447Eh0.c;
        Charset charset = GC.a;
        if (c5744m71 != null) {
            Charset a = c5744m71.a(null);
            if (a == null) {
                Pattern pattern = C5744m71.d;
                c5744m71 = AbstractC8195vw.c(c5744m71, "; charset=utf-8");
            } else {
                charset = a;
            }
        }
        byte[] bytes = jSONObject4.getBytes(charset);
        int length = bytes.length;
        AbstractC1013Js2.c(bytes.length, 0, length);
        g.d("POST", new RJ1(c5744m71, length, bytes, 0));
        try {
            f = C5637lh0.b.b(g.a()).f();
            try {
                YE1 ye1 = f.T;
                y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
            } finally {
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "request failed";
            }
            c3996f82 = new C3996f82(message);
        }
        if (!f.c()) {
            int i = f.Q;
            if (i == 429 || i == 402) {
                c3745e82 = new C3745e82("http " + i, y);
            } else {
                c3745e82 = new C3996f82("http " + i);
            }
            PZ2.s(f, null);
            return c3745e82;
        }
        JSONObject jSONObject5 = new JSONObject(y);
        String c = AbstractC7578tS2.c(jSONObject5);
        if (c == null) {
            C3996f82 c3996f822 = new C3996f82("no audio in reply");
            PZ2.s(f, null);
            return c3996f822;
        }
        byte[] decode = Base64.decode(c, 0);
        if (decode.length == 0) {
            C3996f82 c3996f823 = new C3996f82("empty audio");
            PZ2.s(f, null);
            return c3996f823;
        }
        c3996f82 = new C3495d82(decode, AbstractC7578tS2.e(jSONObject5));
        PZ2.s(f, null);
        return c3996f82;
    }
}
