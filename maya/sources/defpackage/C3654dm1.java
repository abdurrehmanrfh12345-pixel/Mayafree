package defpackage;

import java.nio.charset.Charset;
import java.util.Base64;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: dm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3654dm1 implements InterfaceC7206ry2 {
    public static final C5744m71 h;
    public static final C0021Ae2 i;
    public final String a;
    public final String b;
    public final C2258Vs0 c;
    public final C0868Ii1 d;
    public final String e;
    public final String f;
    public String g;

    static {
        Pattern pattern = C5744m71.d;
        h = AbstractC7583tU.c("application/json; charset=utf-8");
        i = new C0021Ae2(C6864qb1.X);
    }

    public C3654dm1(String str, String str2, String str3, String str4, C2258Vs0 c2258Vs0) {
        C0868Ii1 c0868Ii1 = (C0868Ii1) i.getValue();
        this.a = str;
        this.b = str3;
        this.c = c2258Vs0;
        this.d = c0868Ii1;
        this.e = "openrouter";
        this.f = AbstractC5894mj.j(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str2).toString(), '/'), "/chat/completions");
        this.g = str4;
    }

    @Override // defpackage.InterfaceC7206ry2
    public final C1548Ow2 a(String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        IW1.g.getClass();
        if (!UU1.f(this.a)) {
            return new C1548Ow2(600000L, 1, "the key is empty or has whitespace in it");
        }
        C1548Ow2 d = d(str, interfaceC0543Ff0, interfaceC0543Ff02);
        if (d == null || d.a != 5 || TX2.b(this.g, "alloy")) {
            return d;
        }
        this.g = "alloy";
        return d(str, interfaceC0543Ff0, interfaceC0543Ff02);
    }

    @Override // defpackage.InterfaceC7206ry2
    public final void b() {
    }

    @Override // defpackage.InterfaceC7206ry2
    public final int c() {
        return 0;
    }

    public final C1548Ow2 d(String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        InterfaceC5434kt w;
        String str2;
        Object rk1;
        OJ1 oj1 = new OJ1();
        oj1.f(this.f);
        oj1.c.p("Authorization", "Bearer " + this.a);
        String str3 = this.g;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("model", this.b);
        jSONObject.put("modalities", new JSONArray().put("text").put("audio"));
        jSONObject.put("audio", new JSONObject().put("voice", str3).put("format", "pcm16"));
        jSONObject.put("stream", true);
        JSONArray jSONArray = new JSONArray();
        JSONObject q = AbstractC8195vw.q("role", "system");
        C2258Vs0 c2258Vs0 = this.c;
        jSONObject.put("messages", jSONArray.put(q.put("content", ((W7) c2258Vs0.O).b("actor"))).put(AbstractC8195vw.q("role", "user").put("content", c2258Vs0.C(str))));
        String jSONObject2 = jSONObject.toString();
        Charset charset = GC.a;
        C5744m71 c5744m71 = h;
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
                C1548Ow2 e = AbstractC2811aP2.e(i2, y);
                PZ2.s(f, null);
                return e;
            }
            if (ye1 != null && (w = ye1.w()) != null) {
                C1116Ks1 c1116Ks1 = new C1116Ks1(interfaceC0543Ff02);
                Base64.Decoder decoder = Base64.getDecoder();
                while (true) {
                    String S = w.S();
                    if (S == null) {
                        str2 = null;
                        break;
                    }
                    C3904em1 b2 = AbstractC2811aP2.b(S);
                    if (b2 != null) {
                        str2 = b2.b;
                        if (str2 != null) {
                            break;
                        }
                        try {
                            rk1 = decoder.decode(b2.a);
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        byte[] bArr = (byte[]) rk1;
                        if (bArr != null) {
                            c1116Ks1.d(bArr.length, bArr);
                        }
                    }
                }
                c1116Ks1.e();
                if (str2 == null) {
                    PZ2.s(f, null);
                    return null;
                }
                C1548Ow2 c1548Ow2 = new C1548Ow2(6, AbstractC1564Pa2.p0(120, str2));
                PZ2.s(f, null);
                return c1548Ow2;
            }
            C1548Ow2 c1548Ow22 = new C1548Ow2(6, "no body");
            PZ2.s(f, null);
            return c1548Ow22;
        } finally {
        }
    }

    @Override // defpackage.InterfaceC7206ry2
    public final String getName() {
        return this.e;
    }
}
