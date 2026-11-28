package defpackage;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: qq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6925qq2 implements InterfaceC7206ry2 {
    public static final C5744m71 i;
    public static final C0021Ae2 j;
    public final InterfaceC1024Jv1 a;
    public final String b;
    public final EnumC7174rq2 c;
    public final String d;
    public final InterfaceC0439Ef0 e;
    public final C0868Ii1 f;
    public final InterfaceC0543Ff0 g;
    public final String h;

    static {
        Pattern pattern = C5744m71.d;
        i = AbstractC7583tU.c("application/json; charset=utf-8");
        j = new C0021Ae2(C5253k92.o0);
    }

    public C6925qq2(String str, EnumC7174rq2 enumC7174rq2, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff0) {
        C1543Ov1 c1543Ov1 = C1543Ov1.a;
        C0868Ii1 c0868Ii1 = (C0868Ii1) j.getValue();
        this.a = c1543Ov1;
        this.b = str;
        this.c = enumC7174rq2;
        this.d = str2;
        this.e = interfaceC0439Ef0;
        this.f = c0868Ii1;
        this.g = interfaceC0543Ff0;
        this.h = "ultra";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [RK1] */
    /* JADX WARN: Type inference failed for: r21v0, types: [Ff0] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r9v8, types: [org.json.JSONObject] */
    @Override // defpackage.InterfaceC7206ry2
    public final C1548Ow2 a(String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        JK1 f;
        int i2;
        String y;
        String rk1;
        int i3 = 1;
        int i4 = 0;
        EnumC4457gz0 enumC4457gz0 = (EnumC4457gz0) this.e.a();
        C8067vQ c8067vQ = new C8067vQ(enumC4457gz0);
        ?? obj = new Object();
        C6394oj c6394oj = obj.N == 0 ? new C6394oj(str, 0) : new C6394oj(AbstractC1564Pa2.s0(AbstractC6644pj.f(AbstractC6644pj.e(new C1(14, c8067vQ, obj), str))).toString(), obj.N);
        int i5 = c6394oj.b;
        if (i5 > 0) {
            this.g.l("VOICE ultra dropped " + i5 + " tag(s) above the conversation's level (" + enumC4457gz0 + ")");
        }
        String p0 = AbstractC1564Pa2.p0(1500, c6394oj.a);
        Charset charset = null;
        if (AbstractC2396Xa2.p(p0)) {
            return null;
        }
        boolean z = false;
        while (true) {
            InterfaceC1024Jv1 interfaceC1024Jv1 = this.a;
            AbstractC6329oS2 e = ((C1543Ov1) interfaceC1024Jv1).e();
            if (!(e instanceof C1231Lv1)) {
                if (e instanceof C1128Kv1) {
                    return new C1548Ow2(60000L, 1, AbstractC5894mj.s("no plan bearer: ", ((C1128Kv1) e).a.d()));
                }
                throw new RuntimeException();
            }
            OJ1 oj1 = new OJ1();
            char[] cArr = new char[i3];
            cArr[i4] = '/';
            oj1.f(AbstractC1564Pa2.v0(this.b, cArr) + "/tts");
            StringBuilder sb = new StringBuilder("Bearer ");
            String str2 = ((C1231Lv1) e).a;
            sb.append(str2);
            oj1.c.p("Authorization", sb.toString());
            ?? r = AbstractC8195vw.r("text", p0, "voice", this.c.N);
            String str3 = this.d;
            if (((AbstractC2396Xa2.p(str3) ? 1 : 0) ^ i3) != 0) {
                r.put("language", str3);
            }
            String jSONObject = r.toString();
            Charset charset2 = GC.a;
            C5744m71 c5744m71 = i;
            if (c5744m71 != null) {
                Charset a = c5744m71.a(charset);
                if (a == null) {
                    Pattern pattern = C5744m71.d;
                    c5744m71 = AbstractC8195vw.c(c5744m71, "; charset=utf-8");
                } else {
                    charset2 = a;
                }
            }
            byte[] bytes = jSONObject.getBytes(charset2);
            int length = bytes.length;
            AbstractC1013Js2.c(bytes.length, i4, length);
            i4 = 0;
            oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
            TE1 b = this.f.b(oj1.a());
            interfaceC0543Ff0.l(b);
            f = b.f();
            YE1 ye1 = f.T;
            i2 = f.Q;
            if (i2 != 200) {
                if (ye1 != null) {
                    try {
                        y = ye1.y();
                    } finally {
                    }
                } else {
                    y = null;
                }
                String str4 = "";
                if (y == null) {
                    y = "";
                }
                if (z || i2 != 401) {
                    break;
                }
                try {
                    rk1 = new JSONObject(y).optString("error");
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (!(rk1 instanceof RK1)) {
                    str4 = rk1;
                }
                if (!TX2.b(str4, "token_expired")) {
                    break;
                }
                ((C1543Ov1) interfaceC1024Jv1).g(str2);
                PZ2.s(f, null);
                charset = null;
                z = true;
                i3 = 1;
            } else {
                if (ye1 == null) {
                    C1548Ow2 c1548Ow2 = new C1548Ow2(6, "no body");
                    PZ2.s(f, null);
                    return c1548Ow2;
                }
                InputStream c = ye1.c();
                C1116Ks1 c1116Ks1 = new C1116Ks1(interfaceC0543Ff02);
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = c.read(bArr);
                    if (read < 0) {
                        c1116Ks1.e();
                        PZ2.s(f, null);
                        return null;
                    }
                    c1116Ks1.d(read, bArr);
                }
            }
        }
        String d = f.S.d("X-Maya-Relay");
        if (d == null) {
            d = null;
        }
        C1548Ow2 i6 = BQ2.i(y, i2, TX2.b(d, "1"));
        PZ2.s(f, null);
        return i6;
    }

    @Override // defpackage.InterfaceC7206ry2
    public final void b() {
    }

    @Override // defpackage.InterfaceC7206ry2
    public final int c() {
        return 0;
    }

    @Override // defpackage.InterfaceC7206ry2
    public final String getName() {
        return this.h;
    }
}
