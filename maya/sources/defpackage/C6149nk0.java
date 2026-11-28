package defpackage;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: nk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6149nk0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C6649pk0 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6149nk0(String str, String str2, C6649pk0 c6649pk0, String str3, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = str2;
        this.T = c6649pk0;
        this.U = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6149nk0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6149nk0(this.R, this.S, this.T, this.U, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014c  */
    /* JADX WARN: Type inference failed for: r5v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3, types: [long] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        ?? r8;
        JSONObject jSONObject;
        OJ1 oj1;
        C5744m71 c;
        byte[] bytes;
        int length;
        Object obj2;
        Throwable th;
        String y;
        Object obj3;
        String p0;
        int i;
        int i2;
        JSONObject jSONObject2;
        Object obj4;
        String str2 = this.S;
        String str3 = this.R;
        LX2.c(obj);
        String str4 = null;
        try {
            oj1 = new OJ1();
            oj1.f(str3);
            Pattern pattern = C5744m71.d;
            c = AbstractC7583tU.c("application/json; charset=utf-8");
            Charset charset = GC.a;
            Charset a = c.a(null);
            if (a == null) {
                c = AbstractC7583tU.d(c + "; charset=utf-8");
            } else {
                charset = a;
            }
            bytes = str2.getBytes(charset);
            length = bytes.length;
            str = "_reason";
            r8 = length;
        } catch (Exception e) {
            e = e;
            str = "_reason";
            str4 = null;
            r8 = "unreachable";
        }
        try {
            try {
                AbstractC1013Js2.c(bytes.length, 0, r8);
                oj1.d("POST", new RJ1(c, length, bytes, 0));
                JK1 f = ((C0868Ii1) this.T.f.getValue()).b(oj1.a()).f();
                String str5 = this.U;
                try {
                    YE1 ye1 = f.T;
                    if (ye1 != null) {
                        try {
                            y = ye1.y();
                        } catch (Throwable th2) {
                            th = th2;
                            obj3 = "unreachable";
                            str4 = null;
                            r8 = obj3;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                PZ2.s(f, th);
                                throw th3;
                            }
                        }
                    } else {
                        y = null;
                    }
                    if (y == null) {
                        y = "";
                    }
                    p0 = AbstractC1564Pa2.p0(200, y);
                    i = f.Q;
                    if (200 > i || i >= 300) {
                        if (i != 307) {
                            switch (i) {
                                default:
                                    if (i != 308) {
                                        if (i != 429) {
                                            if (400 <= i && i < 500) {
                                                i2 = 3;
                                                break;
                                            } else {
                                                i2 = 5;
                                                break;
                                            }
                                        } else {
                                            i2 = 4;
                                            break;
                                        }
                                    }
                                    break;
                                case 301:
                                case 302:
                                case 303:
                                    i2 = 2;
                                    break;
                            }
                        }
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                try {
                    int C = AbstractC8195vw.C(i2);
                    if (C != 0 && C != 1) {
                        if (C == 2 || C == 3) {
                            JT1.e(JT1.a, str3, str2);
                        } else if (C != 4) {
                            throw new RuntimeException();
                        }
                    }
                    if (str5 == null) {
                        str5 = "";
                    }
                    String d = DT2.d(i2, i, str5, p0);
                    if (i2 == 1 || i2 == 2) {
                        obj2 = "unreachable";
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("success", true);
                            jSONObject3.put("message", d);
                            jSONObject2 = jSONObject3;
                        } catch (Throwable th5) {
                            th = th5;
                            str4 = null;
                            th = th;
                            r8 = obj2;
                            throw th;
                        }
                    } else {
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("success", false);
                            jSONObject4.put("message", d);
                            if (AbstractC2396Xa2.p("unreachable")) {
                                jSONObject2 = jSONObject4;
                            } else {
                                obj4 = "unreachable";
                                try {
                                    jSONObject4.put(str, obj4);
                                    jSONObject2 = jSONObject4;
                                } catch (Throwable th6) {
                                    th = th6;
                                    th = th;
                                    obj3 = obj4;
                                    str4 = null;
                                    r8 = obj3;
                                    throw th;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            obj4 = "unreachable";
                        }
                    }
                    PZ2.s(f, null);
                    jSONObject = jSONObject2;
                } catch (Throwable th8) {
                    th = th8;
                    obj2 = "unreachable";
                    str4 = null;
                    th = th;
                    r8 = obj2;
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                JT1.e(JT1.a, str3, str2);
                String message = e.getMessage();
                ?? s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Webhook tak pahunch nahi paayi (", message == null ? AbstractC1564Pa2.p0(80, message) : str4, ") - pata nahi data gaya ya nahi, wahan check kar lo."), false);
                jSONObject = s;
                if (!AbstractC2396Xa2.p(r8)) {
                    s.put(str, r8);
                    jSONObject = s;
                }
                return jSONObject;
            }
        } catch (Exception e3) {
            e = e3;
            r8 = "unreachable";
            str4 = null;
            JT1.e(JT1.a, str3, str2);
            String message2 = e.getMessage();
            ?? s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Webhook tak pahunch nahi paayi (", message2 == null ? AbstractC1564Pa2.p0(80, message2) : str4, ") - pata nahi data gaya ya nahi, wahan check kar lo."), false);
            jSONObject = s2;
            if (!AbstractC2396Xa2.p(r8)) {
            }
            return jSONObject;
        }
        return jSONObject;
    }
}
