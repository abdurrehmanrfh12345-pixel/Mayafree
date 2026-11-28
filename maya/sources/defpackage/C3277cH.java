package defpackage;

import android.util.Base64;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: cH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3277cH extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3528dH R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3277cH(C3528dH c3528dH, String str, CS cs) {
        super(2, cs);
        this.R = c3528dH;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3277cH) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3277cH(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        AbstractC4247g82 c3996f82;
        JK1 f;
        String y;
        Object c3745e82;
        LX2.c(obj);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("input", new JSONObject().put("text", this.S));
        JSONObject put = new JSONObject().put("languageCode", "hi-IN");
        C3528dH c3528dH = this.R;
        jSONObject.put("voice", put.put("name", c3528dH.b));
        jSONObject.put("audioConfig", new JSONObject().put("audioEncoding", "LINEAR16").put("sampleRateHertz", 24000));
        String jSONObject2 = jSONObject.toString();
        OJ1 oj1 = new OJ1();
        oj1.f("https://texttospeech.googleapis.com/v1/text:synthesize?key=" + c3528dH.a);
        C5744m71 c5744m71 = C3528dH.c;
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
        byte[] bytes = jSONObject2.getBytes(charset);
        int length = bytes.length;
        AbstractC1013Js2.c(bytes.length, 0, length);
        oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
        try {
            f = C5637lh0.b.b(oj1.a()).f();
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
        if (f.c()) {
            String optString = new JSONObject(y).optString("audioContent");
            if (optString.length() == 0) {
                C3996f82 c3996f822 = new C3996f82("no audioContent");
                PZ2.s(f, null);
                return c3996f822;
            }
            byte[] e2 = RZ2.e(Base64.decode(optString, 0));
            c3996f82 = e2.length == 0 ? new C3996f82("empty audio") : new C3495d82(e2, 24000);
            PZ2.s(f, null);
            return c3996f82;
        }
        int i = f.Q;
        if (i == 429 || i == 402) {
            c3745e82 = new C3745e82("http " + i, y);
        } else {
            c3745e82 = new C3996f82("http " + i);
        }
        PZ2.s(f, null);
        return c3745e82;
    }
}
