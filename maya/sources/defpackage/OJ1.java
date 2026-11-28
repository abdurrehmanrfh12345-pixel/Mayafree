package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;

/* loaded from: classes2.dex */
public final class OJ1 {
    public C1414Np0 a;
    public SO2 d;
    public LinkedHashMap e = new LinkedHashMap();
    public String b = "GET";
    public C0622Fz c = new C0622Fz(2, false);

    public final PJ1 a() {
        C1414Np0 c1414Np0 = this.a;
        if (c1414Np0 == null) {
            throw new IllegalStateException("url == null".toString());
        }
        String str = this.b;
        C0675Gm0 d = this.c.d();
        SO2 so2 = this.d;
        LinkedHashMap linkedHashMap = this.e;
        byte[] bArr = AbstractC1013Js2.a;
        return new PJ1(c1414Np0, str, d, so2, linkedHashMap.isEmpty() ? I30.N : Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap)));
    }

    public final void b() {
        d("GET", null);
    }

    public final void c(String str, String str2) {
        this.c.p(str, str2);
    }

    public final void d(String str, SO2 so2) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }
        if (so2 == null) {
            if (!(!(str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")))) {
                throw new IllegalArgumentException(AbstractC1815Rl1.g("method ", str, " must have a request body.").toString());
            }
        } else if (!AbstractC5086jU2.a(str)) {
            throw new IllegalArgumentException(AbstractC1815Rl1.g("method ", str, " must not have a request body.").toString());
        }
        this.b = str;
        this.d = so2;
    }

    public final void e(String str) {
        this.c.o(str);
    }

    public final void f(String str) {
        if (AbstractC2396Xa2.u(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (AbstractC2396Xa2.u(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        C1207Lp0 c1207Lp0 = new C1207Lp0();
        c1207Lp0.c(null, str);
        this.a = c1207Lp0.a();
    }
}
