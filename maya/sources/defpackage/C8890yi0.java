package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: yi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8890yi0 {
    public static final C5744m71 b;
    public static final C0021Ae2 c;
    public static final C0021Ae2 d;
    public final String a;

    static {
        Pattern pattern = C5744m71.d;
        b = AbstractC7583tU.c("application/json");
        c = new C0021Ae2(C1378Ng0.X);
        d = new C0021Ae2(C1378Ng0.Y);
    }

    public C8890yi0(String str) {
        this.a = str;
    }

    public static AbstractC5391ki0 a(PJ1 pj1) {
        AbstractC5391ki0 c4890ii0;
        try {
            JK1 f = q13.a().b(pj1).f();
            try {
                YE1 ye1 = f.T;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                if (f.c()) {
                    String d2 = f.S.d("Link");
                    if (d2 == null) {
                        d2 = null;
                    }
                    c4890ii0 = new C5140ji0(y, d2);
                } else {
                    c4890ii0 = b(f.Q, y, f);
                }
                PZ2.s(f, null);
            } finally {
            }
        } catch (IOException e) {
            String message = e.getMessage();
            c4890ii0 = new C4890ii0(message != null ? message : "network");
        } catch (IllegalStateException e2) {
            String message2 = e2.getMessage();
            c4890ii0 = new C4890ii0(message2 != null ? message2 : "network");
        }
        return c4890ii0;
    }

    public static C4640hi0 b(int i, String str, JK1 jk1) {
        C0675Gm0 c0675Gm0 = jk1.S;
        String d2 = c0675Gm0.d("x-ratelimit-remaining");
        String str2 = d2 == null ? null : d2;
        String d3 = c0675Gm0.d("x-ratelimit-reset");
        if (d3 == null) {
            d3 = null;
        }
        Long l = d3 != null ? AbstractC2292Wa2.l(d3) : null;
        String d4 = c0675Gm0.d("retry-after");
        if (d4 == null) {
            d4 = null;
        }
        return new C4640hi0(i, str, str2, l, d4 != null ? AbstractC2292Wa2.l(d4) : null);
    }

    public static C4640hi0 e(String str) {
        if (!AbstractC2396Xa2.p(str)) {
            if (!AbstractC2396Xa2.u(str, "http://", false) && !AbstractC2396Xa2.u(str, "https://", false)) {
                if (AbstractC2396Xa2.u(str, "/", false)) {
                    int length = str.length();
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            char charAt = str.charAt(i);
                            if (charAt == '#' || charAt == '\\' || charAt < ' ' || charAt == 127) {
                                break;
                            }
                            i++;
                        } else {
                            List d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.l0(str, '?', str), new char[]{'/'}, 0, 6);
                            if (!d0.isEmpty()) {
                                Iterator it = d0.iterator();
                                while (it.hasNext()) {
                                    String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                                    switch (lowerCase.hashCode()) {
                                        case 46:
                                            if (!lowerCase.equals(".")) {
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 1472:
                                            if (!lowerCase.equals("..")) {
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 37208:
                                            if (!lowerCase.equals("%2e")) {
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 1153494:
                                            if (!lowerCase.equals("%2e.")) {
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 1407594:
                                            if (!lowerCase.equals(".%2e")) {
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 1108500736:
                                            if (!lowerCase.equals("%2e%2e")) {
                                                break;
                                            } else {
                                                break;
                                            }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return null;
        }
        return new C4640hi0(-2, "", null, null, null);
    }

    public final AbstractC5391ki0 c(String str, String str2) {
        C4640hi0 e = e(str);
        if (e != null) {
            return e;
        }
        OJ1 f = f(str, str2);
        f.b();
        return a(f.a());
    }

    public final C0675Gm0 d(String str) {
        C0622Fz c0622Fz = new C0622Fz(2, false);
        c0622Fz.a("Authorization", "Bearer " + this.a);
        c0622Fz.a("Accept", str);
        c0622Fz.a("X-GitHub-Api-Version", "2022-11-28");
        c0622Fz.a("User-Agent", "Maya-Android");
        return c0622Fz.d();
    }

    public final OJ1 f(String str, String str2) {
        OJ1 oj1 = new OJ1();
        if (!AbstractC2396Xa2.u(str, "http", false)) {
            str = "https://api.github.com".concat(str);
        }
        oj1.f(str);
        oj1.c = d(str2).f();
        return oj1;
    }

    public final AbstractC5391ki0 g(String str, String str2, String str3) {
        C4640hi0 e = e(str2);
        if (e != null) {
            return e;
        }
        if (str3 == null) {
            str3 = "";
        }
        Charset charset = GC.a;
        C5744m71 c5744m71 = b;
        if (c5744m71 != null) {
            Charset a = c5744m71.a(null);
            if (a == null) {
                Pattern pattern = C5744m71.d;
                c5744m71 = AbstractC8195vw.c(c5744m71, "; charset=utf-8");
            } else {
                charset = a;
            }
        }
        byte[] bytes = str3.getBytes(charset);
        int length = bytes.length;
        AbstractC1013Js2.c(bytes.length, 0, length);
        RJ1 rj1 = new RJ1(c5744m71, length, bytes, 0);
        OJ1 f = f(str2, "application/vnd.github+json");
        f.d(str, rj1);
        return a(f.a());
    }
}
