package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class HB2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ JB2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HB2(String str, JB2 jb2, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = jb2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HB2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new HB2(this.R, this.S, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x01f0, code lost:
    
        if (r0 == null) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02cc A[LOOP:1: B:111:0x02bf->B:116:0x02cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f5  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        Object c0792Hp1;
        C0376Dp1 c0376Dp1;
        Throwable th;
        C0376Dp1 c0376Dp12;
        JSONObject s;
        JK1 f;
        Throwable th2;
        Charset a;
        JB2 jb2 = this.S;
        String str = this.R;
        LX2.c(obj);
        Set set = AbstractC1000Jp1.a;
        try {
            rk1 = new URI(AbstractC1564Pa2.s0(str).toString());
        } catch (Throwable th3) {
            rk1 = new RK1(th3);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        URI uri = (URI) rk1;
        if (uri == null) {
            c0792Hp1 = new C0792Hp1("Ye URL samajh nahi aaya.");
        } else {
            String scheme = uri.getScheme();
            String lowerCase = scheme != null ? scheme.toLowerCase(Locale.ROOT) : null;
            if (TX2.b(lowerCase, "http") || TX2.b(lowerCase, "https")) {
                String host = uri.getHost();
                if (host == null) {
                    String authority = uri.getAuthority();
                    if (authority != null) {
                        String j0 = AbstractC1564Pa2.j0(authority, '@', authority);
                        host = AbstractC1564Pa2.l0(j0, ':', j0);
                    } else {
                        host = null;
                    }
                }
                c0792Hp1 = (host == null || AbstractC2396Xa2.p(host)) ? new C0792Hp1("URL me host nahi hai.") : AbstractC1000Jp1.a(host);
            } else {
                c0792Hp1 = new C0792Hp1("Poora URL chahiye (https:// ke saath).");
            }
        }
        int i = 0;
        if (c0792Hp1 instanceof C0792Hp1) {
            JSONObject i2 = IB0.i("success", false);
            i2.put("message", ((C0792Hp1) c0792Hp1).b);
            if (!AbstractC2396Xa2.p("needs_input")) {
                i2.put("_reason", "needs_input");
            }
            return i2;
        }
        if (c0792Hp1 instanceof C0688Gp1) {
            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("Ye address is phone ya ghar ke network ka hai ("), ((C0688Gp1) c0792Hp1).b, ") — Maya andar ke addresses nahi kholti. Public website ka link do."), false);
            if (!AbstractC2396Xa2.p("local_host")) {
                s2.put("_reason", "local_host");
            }
            return s2;
        }
        c0792Hp1.equals(C0896Ip1.b);
        try {
            try {
                OJ1 oj1 = new OJ1();
                oj1.f(str);
                oj1.c.p("User-Agent", "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
                oj1.c.p("Accept-Language", "en-IN,en;q=0.9,hi;q=0.8");
                oj1.c.p("Accept", "text/html,application/xhtml+xml,text/plain;q=0.9,*/*;q=0.5");
                f = jb2.d.b(oj1.a()).f();
                try {
                    try {
                    } catch (Throwable th4) {
                        th2 = th4;
                        c0376Dp1 = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    c0376Dp1 = null;
                }
            } catch (Exception e) {
                e = e;
                c0376Dp1 = null;
            }
        } catch (Exception e2) {
            e = e2;
            Set set2 = AbstractC1000Jp1.a;
            th = e;
            for (int i3 = 0; th != null && i3 < 6; i3++) {
                if (!(th instanceof C0376Dp1)) {
                    c0376Dp12 = (C0376Dp1) th;
                    break;
                }
                th = th.getCause();
            }
            c0376Dp12 = c0376Dp1;
            if (c0376Dp12 == null) {
                JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("Ye link ghumkar is phone ya ghar ke network ke andar jaa raha tha ("), c0376Dp12.N, ") — Maya wahan request nahi bhejti."), false);
                if (!AbstractC2396Xa2.p("local_host")) {
                    s3.put("_reason", "local_host");
                }
                return s3;
            }
            s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Page padh nahi paayi (", e.getMessage(), ")."), false);
            if (!AbstractC2396Xa2.p("unreachable")) {
                s.put("_reason", "unreachable");
            }
            return s;
        }
        if (!f.c()) {
            String str2 = "Page nahi khula (HTTP " + f.Q + ").";
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", false);
            jSONObject.put("message", str2);
            if (!AbstractC2396Xa2.p("http_error")) {
                jSONObject.put("_reason", "http_error");
            }
            PZ2.s(f, null);
            return jSONObject;
        }
        YE1 ye1 = f.T;
        if (ye1 == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject2.put("message", "Page khaali aaya.");
            if (!AbstractC2396Xa2.p("http_error")) {
                jSONObject2.put("_reason", "http_error");
            }
            PZ2.s(f, null);
            return jSONObject2;
        }
        Set set3 = AbstractC1000Jp1.a;
        String d = f.S.d("Content-Type");
        if (d == null) {
            d = null;
        }
        GQ2 e3 = AbstractC1000Jp1.e(ye1.g(), d);
        if (e3 instanceof C0584Fp1) {
            String str3 = ((C0584Fp1) e3).c;
            String str4 = ((C0584Fp1) e3).d;
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("success", false);
            jSONObject3.put("message", str3);
            if (str4 != null && !AbstractC2396Xa2.p(str4)) {
                jSONObject3.put("_reason", str4);
            }
            PZ2.s(f, null);
            return jSONObject3;
        }
        e3.equals(C0480Ep1.c);
        InputStream c = ye1.c();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(3145728, 65536));
        int i4 = 16384;
        try {
            byte[] bArr = new byte[16384];
            while (i < 3145728) {
                int read = c.read(bArr, 0, Math.min(i4, 3145728 - i));
                if (read <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
                i += read;
                i4 = 16384;
            }
            boolean z = i >= 3145728 && c.read() >= 0;
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            C5744m71 m = ye1.m();
            if (m != null) {
                try {
                    a = m.a(GC.a);
                } catch (Throwable th6) {
                    th2 = th6;
                    c0376Dp1 = null;
                    try {
                        throw th2;
                    } catch (Throwable th7) {
                        PZ2.s(f, th2);
                        throw th7;
                    }
                }
            }
            a = GC.a;
            String str5 = new String(byteArray, a);
            try {
            } catch (Exception e4) {
                e = e4;
                c0376Dp1 = null;
                Set set22 = AbstractC1000Jp1.a;
                th = e;
                while (th != null) {
                    if (!(th instanceof C0376Dp1)) {
                    }
                }
                c0376Dp12 = c0376Dp1;
                if (c0376Dp12 == null) {
                }
            }
            if (AbstractC2396Xa2.p(str5)) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("success", false);
                jSONObject4.put("message", "Page khaali aaya.");
                if (!AbstractC2396Xa2.p("no_text")) {
                    jSONObject4.put("_reason", "no_text");
                }
                PZ2.s(f, null);
                return jSONObject4;
            }
            String a2 = AbstractC5588lV.a(JB2.h.g(JB2.g.g(JB2.f.g(str5, " "), " "), " "));
            if (AbstractC2396Xa2.p(a2)) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("success", false);
                jSONObject5.put("message", "Is page se text nahi nikla (shayad JS-only hai).");
                if (!AbstractC2396Xa2.p("no_text")) {
                    jSONObject5.put("_reason", "no_text");
                }
                PZ2.s(f, null);
                return jSONObject5;
            }
            boolean z2 = z || a2.length() > 6000;
            String str6 = "Page text from " + str + " (summarise; don't read it out verbatim):\n" + AbstractC1564Pa2.p0(6000, a2) + (z2 ? "\n...(page lamba tha, sirf shuruaat padhi)" : "");
            s = new JSONObject();
            s.put("success", true);
            s.put("message", str6);
            PZ2.s(f, null);
            return s;
        } catch (Throwable th8) {
            th = th8;
            c0376Dp1 = null;
            th2 = th;
            throw th2;
        }
    }
}
