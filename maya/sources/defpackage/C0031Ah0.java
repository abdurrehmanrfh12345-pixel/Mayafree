package defpackage;

import java.nio.charset.Charset;
import java.util.Base64;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ah0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0031Ah0 implements InterfaceC7206ry2 {
    public static final C5744m71 i;
    public final String a;
    public final String b;
    public final String c;
    public final C0868Ii1 d;
    public final String e;
    public final int f;
    public String g;
    public String h;

    static {
        Pattern pattern = C5744m71.d;
        i = AbstractC7583tU.c("application/json; charset=utf-8");
    }

    public C0031Ah0(String str, String str2, String str3, String str4) {
        EnumC0135Bh0 enumC0135Bh0;
        C0868Ii1 c0868Ii1 = C5637lh0.b;
        this.a = str;
        this.b = str2;
        this.c = "Aoede";
        this.d = c0868Ii1;
        this.e = "gemini-tts";
        EnumC0135Bh0[] values = EnumC0135Bh0.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                enumC0135Bh0 = null;
                break;
            }
            enumC0135Bh0 = values[i2];
            if (TX2.b(enumC0135Bh0.N, str2)) {
                break;
            } else {
                i2++;
            }
        }
        this.f = enumC0135Bh0 != null ? enumC0135Bh0.P : false ? 0 : 240;
        Set set = AbstractC0239Ch0.a;
        this.g = AbstractC0239Ch0.a.contains(str3) ? this.c : str3;
        this.h = str4;
    }

    @Override // defpackage.InterfaceC7206ry2
    public final C1548Ow2 a(String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        C1548Ow2 d = d(str, interfaceC0543Ff0, interfaceC0543Ff02);
        if (d != null && d.a == 5 && AbstractC2396Xa2.u(d.b, "http 400", false) && this.h.length() > 0) {
            this.h = "";
            d = d(str, interfaceC0543Ff0, interfaceC0543Ff02);
        }
        if (d == null || d.a != 5 || !AbstractC2396Xa2.u(d.b, "http 400", false)) {
            return d;
        }
        String str2 = this.g;
        String str3 = this.c;
        if (TX2.b(str2, str3)) {
            return d;
        }
        this.g = str3;
        return d(str, interfaceC0543Ff0, interfaceC0543Ff02);
    }

    @Override // defpackage.InterfaceC7206ry2
    public final void b() {
    }

    @Override // defpackage.InterfaceC7206ry2
    public final int c() {
        return this.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1548Ow2 d(String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        InterfaceC5434kt w;
        Object rk1;
        JSONObject jSONObject;
        Object rk12;
        OJ1 oj1 = new OJ1();
        Set set = AbstractC0239Ch0.a;
        oj1.f("https://generativelanguage.googleapis.com/v1beta/models/" + this.b + ":streamGenerateContent?alt=sse");
        oj1.c.p("x-goog-api-key", this.a);
        String str2 = this.g;
        String str3 = this.h;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("contents", new JSONArray().put(new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", str)))));
        JSONObject put = new JSONObject().put("voiceConfig", new JSONObject().put("prebuiltVoiceConfig", new JSONObject().put("voiceName", str2)));
        if (!AbstractC2396Xa2.p(str3)) {
            put.put("languageCode", str3);
        }
        jSONObject2.put("generationConfig", new JSONObject().put("responseModalities", new JSONArray().put("AUDIO")).put("speechConfig", put));
        String jSONObject3 = jSONObject2.toString();
        Charset charset = GC.a;
        C5744m71 c5744m71 = i;
        if (c5744m71 != null) {
            Charset a = c5744m71.a(null);
            if (a == null) {
                Pattern pattern = C5744m71.d;
                c5744m71 = AbstractC8195vw.c(c5744m71, "; charset=utf-8");
            } else {
                charset = a;
            }
        }
        byte[] bytes = jSONObject3.getBytes(charset);
        int length = bytes.length;
        AbstractC1013Js2.c(bytes.length, 0, length);
        oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
        TE1 b = this.d.b(oj1.a());
        interfaceC0543Ff0.l(b);
        JK1 f = b.f();
        try {
            boolean c = f.c();
            YE1 ye1 = f.T;
            if (!c) {
                int i2 = f.Q;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                C1548Ow2 c2 = AbstractC0239Ch0.c(i2, y);
                PZ2.s(f, null);
                return c2;
            }
            if (ye1 != null && (w = ye1.w()) != null) {
                C1116Ks1 c1116Ks1 = new C1116Ks1(interfaceC0543Ff02);
                Base64.Decoder decoder = Base64.getDecoder();
                while (true) {
                    String S = w.S();
                    if (S == null) {
                        c1116Ks1.e();
                        PZ2.s(f, null);
                        return null;
                    }
                    Set set2 = AbstractC0239Ch0.a;
                    if (AbstractC2396Xa2.u(S, "data:", false)) {
                        String obj = AbstractC1564Pa2.s0(S.substring(5)).toString();
                        if (obj.length() != 0 && !obj.equals("[DONE]")) {
                            try {
                                rk1 = new JSONObject(obj);
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            if (rk1 instanceof RK1) {
                                rk1 = null;
                            }
                            jSONObject = (JSONObject) rk1;
                            if (jSONObject == null) {
                                Iterator it = AbstractC0239Ch0.a(jSONObject).iterator();
                                while (it.hasNext()) {
                                    try {
                                        rk12 = decoder.decode((String) it.next());
                                    } catch (Throwable th2) {
                                        rk12 = new RK1(th2);
                                    }
                                    if (rk12 instanceof RK1) {
                                        rk12 = null;
                                    }
                                    byte[] bArr = (byte[]) rk12;
                                    if (bArr != null) {
                                        c1116Ks1.d(bArr.length, bArr);
                                    }
                                }
                            }
                        }
                    }
                    jSONObject = null;
                    if (jSONObject == null) {
                    }
                }
            }
            C1548Ow2 c1548Ow2 = new C1548Ow2(6, "no body");
            PZ2.s(f, null);
            return c1548Ow2;
        } finally {
        }
    }

    @Override // defpackage.InterfaceC7206ry2
    public final String getName() {
        return this.e;
    }
}
