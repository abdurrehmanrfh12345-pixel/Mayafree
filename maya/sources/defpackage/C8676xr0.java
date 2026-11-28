package defpackage;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* renamed from: xr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8676xr0 implements InterfaceC7206ry2 {
    public static volatile long g;
    public static final C5744m71 h;
    public static final C0021Ae2 i;
    public final String a;
    public final C0868Ii1 b;
    public final String c;
    public final InterfaceC0439Ef0 d;
    public final String e;
    public String f;

    static {
        Pattern pattern = C5744m71.d;
        h = AbstractC7583tU.c("application/json; charset=utf-8");
        i = new C0021Ae2(C0995Jo0.X);
    }

    public C8676xr0(String str) {
        C0868Ii1 c0868Ii1 = (C0868Ii1) i.getValue();
        C8426wr0 c8426wr0 = C8426wr0.V;
        this.a = str;
        this.b = c0868Ii1;
        this.c = "https://api.getmaya.cloud/tts/v1";
        this.d = c8426wr0;
        this.e = "hunter";
        this.f = "";
    }

    @Override // defpackage.InterfaceC7206ry2
    public final C1548Ow2 a(String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        Object next;
        IW1.g.getClass();
        if (!UU1.f(this.a)) {
            return new C1548Ow2(600000L, 1, "the key is empty or has whitespace in it");
        }
        C6534pH1 c6534pH1 = AbstractC6427or0.a;
        String p0 = AbstractC1564Pa2.p0(1200, AbstractC6427or0.a(str, this.f));
        C1548Ow2 d = d(p0, interfaceC0543Ff0, interfaceC0543Ff02);
        if (d == null) {
            C1486Oh0 c1486Oh0 = new C1486Oh0(C6534pH1.c(AbstractC6427or0.a, p0));
            if (c1486Oh0.hasNext()) {
                next = c1486Oh0.next();
                while (c1486Oh0.hasNext()) {
                    next = c1486Oh0.next();
                }
            } else {
                next = null;
            }
            C3577dT0 c3577dT0 = (C3577dT0) next;
            String group = c3577dT0 != null ? c3577dT0.a.group() : null;
            if (group != null) {
                this.f = group;
            }
        }
        return d;
    }

    @Override // defpackage.InterfaceC7206ry2
    public final void b() {
        long longValue = ((Number) this.d.a()).longValue();
        if (longValue - g < 600000) {
            return;
        }
        g = longValue;
        d("[neutral] हाँ।", C7652tl0.l0, C7652tl0.m0);
    }

    @Override // defpackage.InterfaceC7206ry2
    public final int c() {
        return 0;
    }

    public final C1548Ow2 d(String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        String jSONObject = AbstractC8195vw.A("text", str, "mood", "neutral").put("format", "pcm").toString();
        OJ1 oj1 = new OJ1();
        oj1.f(this.c + "/speak");
        StringBuilder sb = new StringBuilder("Bearer ");
        sb.append(this.a);
        oj1.c.p("Authorization", sb.toString());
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
        byte[] bytes = jSONObject.getBytes(charset);
        int length = bytes.length;
        AbstractC1013Js2.c(bytes.length, 0, length);
        oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
        TE1 b = this.b.b(oj1.a());
        interfaceC0543Ff0.l(b);
        JK1 f = b.f();
        try {
            int i2 = f.Q;
            YE1 ye1 = f.T;
            if (i2 != 200) {
                C6534pH1 c6534pH1 = AbstractC6427or0.a;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                C1548Ow2 d = AbstractC6427or0.d(((Number) this.d.a()).longValue(), i2, y);
                PZ2.s(f, null);
                return d;
            }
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
        } finally {
        }
    }

    @Override // defpackage.InterfaceC7206ry2
    public final String getName() {
        return this.e;
    }
}
