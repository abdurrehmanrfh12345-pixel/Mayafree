package defpackage;

import android.content.Context;
import com.getmaya.android.MayaApplication;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: zh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9136zh0 {
    public static final C9136zh0 a = new Object();
    public static final C5744m71 b;

    /* JADX WARN: Type inference failed for: r0v0, types: [zh0, java.lang.Object] */
    static {
        Pattern pattern = C5744m71.d;
        b = AbstractC7583tU.c("application/json");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:1|(1:3)(1:249)|(2:5|23)|14|(17:16|(1:18)(2:151|(1:153)(2:154|(1:156)(32:157|(2:159|(1:161)(1:162))|163|164|165|(1:167)|168|169|170|(1:172)(1:223)|(1:174)|175|(1:177)|178|(2:221|222)(11:182|183|184|(1:186)|187|188|189|190|(1:192)|193|(19:195|161|201|202|203|20|(1:22)(2:141|(1:143)(2:144|(2:146|(12:148|(3:25|(1:27)(2:62|(1:64)(30:65|66|67|68|69|(2:71|(1:73)(1:74))|75|76|77|78|(1:80)|81|82|84|85|(2:95|96)(1:87)|(1:89)|90|91|92|93|30|31|(1:33)(2:51|(3:56|(2:58|(1:60))|61))|34|(1:36)(4:43|(1:50)|39|40)|37|38|39|40))|28)(1:140)|29|30|31|(0)(0)|34|(0)(0)|37|38|39|40))(1:150)))|23|(0)(0)|29|30|31|(0)(0)|34|(0)(0)|37|38|39|40)(3:208|(1:210)|211))|212|213|214|20|(0)(0)|23|(0)(0)|29|30|31|(0)(0)|34|(0)(0)|37|38|39|40)))|19|20|(0)(0)|23|(0)(0)|29|30|31|(0)(0)|34|(0)(0)|37|38|39|40)(1:248)|149|(0)(0)|29|30|31|(0)(0)|34|(0)(0)|37|38|39|40|(3:(0)|(1:102)|(1:228))) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03da  */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8136vh0 a(String str, String str2, String str3, C0868Ii1 c0868Ii1, boolean z, long j) {
        String str4;
        C4526hF2 c4526hF2;
        String str5;
        Integer num;
        C1898Sg0 c1898Sg0;
        Integer num2;
        AbstractC5387kh0 abstractC5387kh0;
        C8886yh0 c8886yh0;
        int i;
        AbstractC5387kh0 abstractC5387kh02;
        int i2;
        String sb;
        ?? r7;
        String str6;
        ?? r4;
        long currentTimeMillis;
        String message;
        String lowerCase;
        Object c3633dh0;
        C4526hF2 c4526hF22;
        Integer num3;
        Throwable th;
        String y;
        C4526hF2 c4526hF23;
        AbstractC8848yX2 c1338Mw0;
        JK1 f;
        AbstractC8848yX2 c1131Kw0;
        Object rk1;
        Object rk12;
        C4526hF2 c4526hF24;
        String X = AbstractC1564Pa2.X("models/", str);
        C1898Sg0 c1898Sg02 = C1898Sg0.d;
        long currentTimeMillis2 = System.currentTimeMillis();
        String a2 = C2586Yw0.a() ? "relay" : YR2.a(str3);
        if (!z) {
            synchronized (c1898Sg02.b) {
                C1482Og0 i3 = c1898Sg02.i(currentTimeMillis2, a2, X);
                C1898Sg0.f(i3, currentTimeMillis2);
                i3.a.h(Long.valueOf(currentTimeMillis2));
            }
        }
        C5744m71 c5744m71 = C2586Yw0.a;
        if (C2586Yw0.a()) {
            String g = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
            if (g.length() == 0) {
                c1338Mw0 = C1027Jw0.a;
            } else {
                Context context = MayaApplication.N;
                Context context2 = MayaApplication.N;
                if (context2 == null) {
                    c1338Mw0 = C1027Jw0.a;
                } else {
                    String m = C2586Yw0.m(context2, g);
                    if (m == null) {
                        c1338Mw0 = C2586Yw0.m;
                    } else {
                        JSONObject k = AT0.k("model", X);
                        k.put("body", new JSONObject(str2));
                        String jSONObject = k.toString();
                        OJ1 oj1 = new OJ1();
                        oj1.f(g.concat("/v1/generate"));
                        oj1.c.p("Authorization", "Bearer ".concat(m));
                        C5744m71 c5744m712 = C2586Yw0.a;
                        Charset charset = GC.a;
                        if (c5744m712 != null) {
                            Charset a3 = c5744m712.a(null);
                            if (a3 == null) {
                                Pattern pattern = C5744m71.d;
                                c5744m712 = AbstractC8195vw.c(c5744m712, "; charset=utf-8");
                            } else {
                                charset = a3;
                            }
                        }
                        byte[] bytes = jSONObject.getBytes(charset);
                        int length = bytes.length;
                        str4 = X;
                        AbstractC1013Js2.c(bytes.length, 0, length);
                        oj1.d("POST", new RJ1(c5744m712, length, bytes, 0));
                        PJ1 a4 = oj1.a();
                        long currentTimeMillis3 = System.currentTimeMillis();
                        try {
                            TE1 b2 = C2586Yw0.c().b(a4);
                            if (j > 0) {
                                b2.S.g(j, TimeUnit.MILLISECONDS);
                            }
                            f = b2.f();
                        } catch (Exception e) {
                            if (j <= 0 || ((!(e instanceof InterruptedIOException) || (e instanceof SocketTimeoutException)) && System.currentTimeMillis() - currentTimeMillis3 < j - 50)) {
                                String message2 = e.getMessage();
                                if (message2 == null) {
                                    message2 = e.getClass().getSimpleName();
                                }
                                c1338Mw0 = new C1338Mw0(message2);
                            } else {
                                c1338Mw0 = new C1338Mw0("deadline");
                            }
                        }
                        try {
                            YE1 ye1 = f.T;
                            String y2 = ye1 != null ? ye1.y() : null;
                            if (y2 == null) {
                                y2 = "";
                            }
                            String str7 = y2;
                            String d = f.S.d("X-Maya-Relay");
                            if (d == null) {
                                d = null;
                            }
                            if (!TX2.b(d, "1") || f.c()) {
                                c1131Kw0 = new C1131Kw0(f.Q, str7);
                            } else {
                                try {
                                    rk1 = new JSONObject(str7).optString("error");
                                } catch (Throwable th2) {
                                    rk1 = new RK1(th2);
                                }
                                if (rk1 instanceof RK1) {
                                    rk1 = "";
                                }
                                String str8 = (String) rk1;
                                try {
                                    rk12 = new JSONObject(str7).optString("reason");
                                } catch (Throwable th3) {
                                    rk12 = new RK1(th3);
                                }
                                if (rk12 instanceof RK1) {
                                    rk12 = "";
                                }
                                String str9 = (String) rk12;
                                if (TX2.b(str8, "ticket_expired")) {
                                    synchronized (C2586Yw0.i) {
                                        C2586Yw0.c = null;
                                        C2586Yw0.d = 0L;
                                    }
                                    c1338Mw0 = new C1338Mw0("ticket_expired");
                                    PZ2.s(f, null);
                                    if (c1338Mw0 instanceof C1131Kw0) {
                                        C1131Kw0 c1131Kw02 = (C1131Kw0) c1338Mw0;
                                        int i4 = c1131Kw02.a;
                                        String str10 = c1131Kw02.b;
                                        C8886yh0 c8886yh02 = new C8886yh0(i4, str10);
                                        List list = AbstractC5387kh0.b;
                                        c4526hF24 = new C4526hF2(c8886yh02, AbstractC5078jS2.c(i4, str10), "relay", 20);
                                    } else if (c1338Mw0 instanceof C1234Lw0) {
                                        C1234Lw0 c1234Lw0 = (C1234Lw0) c1338Mw0;
                                        c4526hF24 = new C4526hF2(new C8386wh0(c1234Lw0.a, c1234Lw0.b), (Object) null, "relay", 20);
                                    } else if (!(c1338Mw0 instanceof C1338Mw0)) {
                                        boolean z2 = c1338Mw0 instanceof C1027Jw0;
                                    } else if (TX2.b(((C1338Mw0) c1338Mw0).a, "deadline")) {
                                        c4526hF2 = new C4526hF2(C8636xh0.a, new C4636hh0(System.currentTimeMillis() - currentTimeMillis2, false), "relay", 20);
                                        if (c4526hF2 == null) {
                                            C1898Sg0 c1898Sg03 = C1898Sg0.d;
                                            String a5 = YR2.a(str3);
                                            boolean p = AbstractC2396Xa2.p(str3);
                                            C8636xh0 c8636xh0 = C8636xh0.a;
                                            if (p) {
                                                r7 = null;
                                                c4526hF23 = new C4526hF2(c8636xh0, (Object) r7, a5, 20);
                                            } else {
                                                r7 = null;
                                                int i5 = 20;
                                                IW1.g.getClass();
                                                if (UU1.f(str3)) {
                                                    try {
                                                        OJ1 oj12 = new OJ1();
                                                        StringBuilder sb2 = new StringBuilder("https://generativelanguage.googleapis.com/v1beta/models/");
                                                        String str11 = str4;
                                                        try {
                                                            sb2.append(str11);
                                                            sb2.append(":generateContent");
                                                            oj12.f(sb2.toString());
                                                            oj12.c.p("x-goog-api-key", str3);
                                                            C5744m71 c5744m713 = b;
                                                            Charset charset2 = GC.a;
                                                            if (c5744m713 != null) {
                                                                Charset a6 = c5744m713.a(null);
                                                                if (a6 == null) {
                                                                    Pattern pattern2 = C5744m71.d;
                                                                    c5744m713 = AbstractC7583tU.d(c5744m713 + "; charset=utf-8");
                                                                } else {
                                                                    charset2 = a6;
                                                                }
                                                            }
                                                            byte[] bytes2 = str2.getBytes(charset2);
                                                            int length2 = bytes2.length;
                                                            str6 = "";
                                                            c1898Sg0 = c1898Sg02;
                                                            str5 = str11;
                                                            try {
                                                                AbstractC1013Js2.c(bytes2.length, 0, length2);
                                                                oj12.d("POST", new RJ1(c5744m713, length2, bytes2, 0));
                                                                TE1 b3 = c0868Ii1.b(oj12.a());
                                                                r4 = 0;
                                                                if (j > 0) {
                                                                    SE1 se1 = b3.S;
                                                                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                                                    se1.g(j, timeUnit);
                                                                    r4 = timeUnit;
                                                                }
                                                                try {
                                                                    JK1 f2 = b3.f();
                                                                    try {
                                                                        YE1 ye12 = f2.T;
                                                                        if (ye12 != null) {
                                                                            try {
                                                                                y = ye12.y();
                                                                            } catch (Throwable th4) {
                                                                                th = th4;
                                                                                r4 = 0;
                                                                                try {
                                                                                    throw th;
                                                                                } catch (Throwable th5) {
                                                                                    PZ2.s(f2, th);
                                                                                    throw th5;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            y = null;
                                                                        }
                                                                        if (y == null) {
                                                                            y = str6;
                                                                        }
                                                                        int i6 = f2.Q;
                                                                        C8886yh0 c8886yh03 = new C8886yh0(i6, y);
                                                                        List list2 = AbstractC5387kh0.b;
                                                                        c4526hF22 = new C4526hF2(c8886yh03, AbstractC5078jS2.c(i6, y), a5, 20);
                                                                        num3 = null;
                                                                        PZ2.s(f2, null);
                                                                    } catch (Throwable th6) {
                                                                        r4 = 0;
                                                                        th = th6;
                                                                    }
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    currentTimeMillis = System.currentTimeMillis() - currentTimeMillis2;
                                                                    message = e.getMessage();
                                                                    if (message == null) {
                                                                        message = str6;
                                                                    }
                                                                    lowerCase = message.toLowerCase(Locale.ROOT);
                                                                    if (j > 0 || currentTimeMillis < j - 50) {
                                                                        boolean z3 = e instanceof SocketTimeoutException;
                                                                        c3633dh0 = (z3 || AbstractC1564Pa2.x(lowerCase, "connect", false)) ? ((e instanceof InterruptedIOException) || z3 || !AbstractC1564Pa2.x(lowerCase, "timeout", false)) ? new C3633dh0(e.getClass().getSimpleName()) : new C4636hh0(currentTimeMillis, false) : new C4636hh0(currentTimeMillis, false);
                                                                    } else {
                                                                        c3633dh0 = new C4636hh0(currentTimeMillis, false);
                                                                    }
                                                                    c4526hF22 = new C4526hF2(c8636xh0, c3633dh0, a5, 20);
                                                                    num3 = r4;
                                                                    c4526hF2 = c4526hF22;
                                                                    num2 = num3;
                                                                    C4526hF2 c4526hF25 = c4526hF2;
                                                                    long currentTimeMillis4 = System.currentTimeMillis();
                                                                    long j2 = currentTimeMillis4 - currentTimeMillis2;
                                                                    AbstractC6829qS2 abstractC6829qS2 = (AbstractC6829qS2) c4526hF25.O;
                                                                    abstractC5387kh0 = (AbstractC5387kh0) c4526hF25.P;
                                                                    if (abstractC5387kh0 == null) {
                                                                    }
                                                                    String str12 = (String) c4526hF25.Q;
                                                                    abstractC5387kh02 = (AbstractC5387kh0) c4526hF25.P;
                                                                    if (abstractC5387kh02 != null) {
                                                                    }
                                                                    W5.c(sb);
                                                                    return new C8136vh0(abstractC6829qS2, (AbstractC5387kh0) c4526hF25.P);
                                                                }
                                                            } catch (Exception e3) {
                                                                e = e3;
                                                                r4 = 0;
                                                                currentTimeMillis = System.currentTimeMillis() - currentTimeMillis2;
                                                                message = e.getMessage();
                                                                if (message == null) {
                                                                }
                                                                lowerCase = message.toLowerCase(Locale.ROOT);
                                                                if (j > 0) {
                                                                }
                                                                boolean z32 = e instanceof SocketTimeoutException;
                                                                if (z32) {
                                                                }
                                                                c4526hF22 = new C4526hF2(c8636xh0, c3633dh0, a5, 20);
                                                                num3 = r4;
                                                                c4526hF2 = c4526hF22;
                                                                num2 = num3;
                                                                C4526hF2 c4526hF252 = c4526hF2;
                                                                long currentTimeMillis42 = System.currentTimeMillis();
                                                                long j22 = currentTimeMillis42 - currentTimeMillis2;
                                                                AbstractC6829qS2 abstractC6829qS22 = (AbstractC6829qS2) c4526hF252.O;
                                                                abstractC5387kh0 = (AbstractC5387kh0) c4526hF252.P;
                                                                if (abstractC5387kh0 == null) {
                                                                }
                                                                String str122 = (String) c4526hF252.Q;
                                                                abstractC5387kh02 = (AbstractC5387kh0) c4526hF252.P;
                                                                if (abstractC5387kh02 != null) {
                                                                }
                                                                W5.c(sb);
                                                                return new C8136vh0(abstractC6829qS22, (AbstractC5387kh0) c4526hF252.P);
                                                            }
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            str6 = "";
                                                            c1898Sg0 = c1898Sg02;
                                                            str5 = str11;
                                                        }
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        str6 = "";
                                                        str5 = str4;
                                                        r4 = 0;
                                                        c1898Sg0 = c1898Sg02;
                                                    }
                                                    c4526hF2 = c4526hF22;
                                                    num2 = num3;
                                                    C4526hF2 c4526hF2522 = c4526hF2;
                                                    long currentTimeMillis422 = System.currentTimeMillis();
                                                    long j222 = currentTimeMillis422 - currentTimeMillis2;
                                                    AbstractC6829qS2 abstractC6829qS222 = (AbstractC6829qS2) c4526hF2522.O;
                                                    abstractC5387kh0 = (AbstractC5387kh0) c4526hF2522.P;
                                                    if (abstractC5387kh0 == null) {
                                                        c1898Sg0.g((String) c4526hF2522.Q, str5, abstractC5387kh0, currentTimeMillis422);
                                                    } else if ((abstractC6829qS222 instanceof C8886yh0) && 200 <= (i = (c8886yh0 = (C8886yh0) abstractC6829qS222).a) && i < 300) {
                                                        String str13 = (String) c4526hF2522.Q;
                                                        List list3 = AbstractC5387kh0.b;
                                                        C3577dT0 b4 = C6534pH1.b(AbstractC5387kh0.e, c8886yh0.b);
                                                        Integer num4 = num2;
                                                        if (b4 != null) {
                                                            String str14 = (String) ((C3076bT0) b4.a()).get(1);
                                                            num4 = num2;
                                                            if (str14 != null) {
                                                                num4 = AbstractC2292Wa2.k(10, str14);
                                                            }
                                                        }
                                                        c1898Sg0.h(str13, str5, num4, currentTimeMillis2, currentTimeMillis422);
                                                    }
                                                    String str1222 = (String) c4526hF2522.Q;
                                                    abstractC5387kh02 = (AbstractC5387kh0) c4526hF2522.P;
                                                    if (abstractC5387kh02 != null) {
                                                        String str15 = str5;
                                                        if ((abstractC6829qS222 instanceof C8886yh0) && 200 <= (i2 = ((C8886yh0) abstractC6829qS222).a) && i2 < 300 && j222 >= 30000) {
                                                            StringBuilder o = AbstractC8195vw.o("GEMINI late model=", str15, " route=", str1222, " ms=");
                                                            o.append(j222);
                                                            sb = o.toString();
                                                        }
                                                        return new C8136vh0(abstractC6829qS222, (AbstractC5387kh0) c4526hF2522.P);
                                                    }
                                                    StringBuilder o2 = AbstractC8195vw.o("GEMINI fault model=", str5, " ", abstractC5387kh02.a(), " route=");
                                                    o2.append(str1222);
                                                    o2.append(" ms=");
                                                    o2.append(j222);
                                                    sb = o2.toString();
                                                    W5.c(sb);
                                                    return new C8136vh0(abstractC6829qS222, (AbstractC5387kh0) c4526hF2522.P);
                                                }
                                                c4526hF23 = new C4526hF2(c8636xh0, (Object) r7, a5, i5);
                                            }
                                            c4526hF2 = c4526hF23;
                                            num = r7;
                                            str5 = str4;
                                        } else {
                                            str5 = str4;
                                            num = null;
                                        }
                                        c1898Sg0 = c1898Sg02;
                                        num2 = num;
                                        C4526hF2 c4526hF25222 = c4526hF2;
                                        long currentTimeMillis4222 = System.currentTimeMillis();
                                        long j2222 = currentTimeMillis4222 - currentTimeMillis2;
                                        AbstractC6829qS2 abstractC6829qS2222 = (AbstractC6829qS2) c4526hF25222.O;
                                        abstractC5387kh0 = (AbstractC5387kh0) c4526hF25222.P;
                                        if (abstractC5387kh0 == null) {
                                        }
                                        String str12222 = (String) c4526hF25222.Q;
                                        abstractC5387kh02 = (AbstractC5387kh0) c4526hF25222.P;
                                        if (abstractC5387kh02 != null) {
                                        }
                                        W5.c(sb);
                                        return new C8136vh0(abstractC6829qS2222, (AbstractC5387kh0) c4526hF25222.P);
                                    }
                                    c4526hF2 = c4526hF24;
                                    if (c4526hF2 == null) {
                                    }
                                    c1898Sg0 = c1898Sg02;
                                    num2 = num;
                                    C4526hF2 c4526hF252222 = c4526hF2;
                                    long currentTimeMillis42222 = System.currentTimeMillis();
                                    long j22222 = currentTimeMillis42222 - currentTimeMillis2;
                                    AbstractC6829qS2 abstractC6829qS22222 = (AbstractC6829qS2) c4526hF252222.O;
                                    abstractC5387kh0 = (AbstractC5387kh0) c4526hF252222.P;
                                    if (abstractC5387kh0 == null) {
                                    }
                                    String str122222 = (String) c4526hF252222.Q;
                                    abstractC5387kh02 = (AbstractC5387kh0) c4526hF252222.P;
                                    if (abstractC5387kh02 != null) {
                                    }
                                    W5.c(sb);
                                    return new C8136vh0(abstractC6829qS22222, (AbstractC5387kh0) c4526hF252222.P);
                                }
                                if (str8.length() == 0) {
                                    str8 = "refused";
                                }
                                c1131Kw0 = new C1234Lw0(str8, str9);
                            }
                            PZ2.s(f, null);
                            c1338Mw0 = c1131Kw0;
                            if (c1338Mw0 instanceof C1131Kw0) {
                            }
                            c4526hF2 = c4526hF24;
                            if (c4526hF2 == null) {
                            }
                            c1898Sg0 = c1898Sg02;
                            num2 = num;
                            C4526hF2 c4526hF2522222 = c4526hF2;
                            long currentTimeMillis422222 = System.currentTimeMillis();
                            long j222222 = currentTimeMillis422222 - currentTimeMillis2;
                            AbstractC6829qS2 abstractC6829qS222222 = (AbstractC6829qS2) c4526hF2522222.O;
                            abstractC5387kh0 = (AbstractC5387kh0) c4526hF2522222.P;
                            if (abstractC5387kh0 == null) {
                            }
                            String str1222222 = (String) c4526hF2522222.Q;
                            abstractC5387kh02 = (AbstractC5387kh0) c4526hF2522222.P;
                            if (abstractC5387kh02 != null) {
                            }
                            W5.c(sb);
                            return new C8136vh0(abstractC6829qS222222, (AbstractC5387kh0) c4526hF2522222.P);
                        } finally {
                        }
                    }
                }
            }
            str4 = X;
            if (c1338Mw0 instanceof C1131Kw0) {
            }
            c4526hF2 = c4526hF24;
            if (c4526hF2 == null) {
            }
            c1898Sg0 = c1898Sg02;
            num2 = num;
            C4526hF2 c4526hF25222222 = c4526hF2;
            long currentTimeMillis4222222 = System.currentTimeMillis();
            long j2222222 = currentTimeMillis4222222 - currentTimeMillis2;
            AbstractC6829qS2 abstractC6829qS2222222 = (AbstractC6829qS2) c4526hF25222222.O;
            abstractC5387kh0 = (AbstractC5387kh0) c4526hF25222222.P;
            if (abstractC5387kh0 == null) {
            }
            String str12222222 = (String) c4526hF25222222.Q;
            abstractC5387kh02 = (AbstractC5387kh0) c4526hF25222222.P;
            if (abstractC5387kh02 != null) {
            }
            W5.c(sb);
            return new C8136vh0(abstractC6829qS2222222, (AbstractC5387kh0) c4526hF25222222.P);
        }
        str4 = X;
        c4526hF2 = null;
        if (c4526hF2 == null) {
        }
        c1898Sg0 = c1898Sg02;
        num2 = num;
        C4526hF2 c4526hF252222222 = c4526hF2;
        long currentTimeMillis42222222 = System.currentTimeMillis();
        long j22222222 = currentTimeMillis42222222 - currentTimeMillis2;
        AbstractC6829qS2 abstractC6829qS22222222 = (AbstractC6829qS2) c4526hF252222222.O;
        abstractC5387kh0 = (AbstractC5387kh0) c4526hF252222222.P;
        if (abstractC5387kh0 == null) {
        }
        String str122222222 = (String) c4526hF252222222.Q;
        abstractC5387kh02 = (AbstractC5387kh0) c4526hF252222222.P;
        if (abstractC5387kh02 != null) {
        }
        W5.c(sb);
        return new C8136vh0(abstractC6829qS22222222, (AbstractC5387kh0) c4526hF252222222.P);
    }

    public final AbstractC6829qS2 b(String str, String str2, String str3, C0868Ii1 c0868Ii1) {
        return a(str, str2, str3, c0868Ii1, false, 0L).a;
    }
}
