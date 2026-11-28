package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class TY1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ JSONObject V;
    public final /* synthetic */ long W;
    public final /* synthetic */ InterfaceC0543Ff0 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ List Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TY1(String str, String str2, boolean z, JSONObject jSONObject, long j, InterfaceC0543Ff0 interfaceC0543Ff0, String str3, List list, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = str2;
        this.U = z;
        this.V = jSONObject;
        this.W = j;
        this.X = interfaceC0543Ff0;
        this.Y = str3;
        this.Z = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((TY1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        TY1 ty1 = new TY1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
        ty1.R = obj;
        return ty1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        String str2;
        int i;
        String jSONObject;
        OJ1 oj1;
        TE1 b;
        Object rk1;
        Map map;
        LX2.c(obj);
        StringBuilder sb = new StringBuilder();
        sb.append(this.S);
        String str3 = this.T;
        sb.append(str3);
        String sb2 = sb.toString();
        int[] iArr = C1099Ko0.a;
        if (C1099Ko0.b(sb2) && this.U) {
            String a = AbstractC5036jI0.a();
            JSONObject jSONObject2 = this.V;
            jSONObject2.put("nonce", a);
            long nanoTime = System.nanoTime();
            try {
                try {
                    jSONObject = jSONObject2.toString();
                    try {
                        oj1 = new OJ1();
                        oj1.f(sb2);
                        Pattern pattern = C5744m71.d;
                        C5744m71 c = AbstractC7583tU.c("application/json");
                        Charset charset = GC.a;
                        Charset a2 = c.a(null);
                        if (a2 == null) {
                            c = AbstractC7583tU.d(c + "; charset=utf-8");
                        } else {
                            charset = a2;
                        }
                        byte[] bytes = jSONObject.getBytes(charset);
                        int length = bytes.length;
                        try {
                            try {
                                AbstractC1013Js2.c(bytes.length, 0, length);
                                oj1.d("POST", new RJ1(c, length, bytes, 0));
                            } catch (Exception e) {
                                e = e;
                                str = str3;
                            }
                        } catch (IOException e2) {
                            e = e2;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        str = str3;
                    }
                } catch (IOException e4) {
                    e = e4;
                    str2 = str3;
                    i = 1;
                }
                try {
                    InterfaceC0543Ff0 interfaceC0543Ff0 = this.X;
                    if (interfaceC0543Ff0 != null && (map = (Map) interfaceC0543Ff0.l(jSONObject)) != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            oj1.c((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    PJ1 a3 = oj1.a();
                    long j = this.W;
                    if (j > 0) {
                        C0764Hi1 a4 = UY1.a.a();
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        a4.a(j, timeUnit);
                        b = new C0868Ii1(a4).b(a3);
                        str = timeUnit;
                    } else {
                        b = UY1.a.b(a3);
                        str = jSONObject;
                    }
                } catch (IOException e5) {
                    e = e5;
                    str = str3;
                    i = 1;
                    str2 = str;
                    C0868Ii1 c0868Ii1 = UY1.a;
                    return UY1.c(i, nanoTime, str2, MN2.c(e));
                }
            } catch (Exception e6) {
                e = e6;
                str = str3;
            }
            try {
                JK1 f = b.f();
                String str4 = this.Y;
                List list = this.Z;
                try {
                    try {
                        if (!f.c()) {
                            int i2 = f.Q;
                            C0846Id c2 = UY1.c(i2 == 429 ? 2 : i2 >= 500 ? 3 : 4, nanoTime, str3, "http_" + i2);
                            PZ2.s(f, null);
                            return c2;
                        }
                        YE1 ye1 = f.T;
                        String y = ye1 != null ? ye1.y() : null;
                        if (y == null) {
                            y = "";
                        }
                        String str5 = y;
                        try {
                            rk1 = new JSONObject(str5);
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        JSONObject jSONObject3 = (JSONObject) rk1;
                        if (jSONObject3 == null) {
                            C0846Id c3 = UY1.c(1, nanoTime, str3, "portal");
                            PZ2.s(f, null);
                            return c3;
                        }
                        UY1.b(str3);
                        AbstractC1054Kd a5 = UY1.a(jSONObject3, str5, a, str4, list);
                        PZ2.s(f, null);
                        return a5;
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            PZ2.s(f, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (IOException e7) {
                e = e7;
                i = 1;
                str2 = str;
                C0868Ii1 c0868Ii12 = UY1.a;
                return UY1.c(i, nanoTime, str2, MN2.c(e));
            } catch (Exception e8) {
                e = e8;
                C0868Ii1 c0868Ii13 = UY1.a;
                return UY1.c(1, nanoTime, str, MN2.c(e));
            }
        }
        return new C0950Jd(1);
    }
}
