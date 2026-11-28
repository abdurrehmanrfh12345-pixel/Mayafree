package defpackage;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: jo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5164jo0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C6915qo0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5164jo0(String str, String str2, C6915qo0 c6915qo0, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = str2;
        this.T = c6915qo0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5164jo0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5164jo0(this.R, this.S, this.T, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x016d, code lost:
    
        if (r2.intValue() != 400) goto L71;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        JSONObject jSONObject;
        LX2.c(obj);
        try {
            OJ1 oj1 = new OJ1();
            oj1.f("https://sync.hunterislive.online/home/join");
            C6534pH1 c6534pH1 = AbstractC0483Eq0.a;
            String jSONObject2 = new JSONObject().put("id", this.R).put("password", this.S).toString();
            C5744m71 c5744m71 = C6915qo0.w;
            Charset charset = GC.a;
            if (c5744m71 != null) {
                Charset a = c5744m71.a(null);
                if (a == null) {
                    Pattern pattern = C5744m71.d;
                    c5744m71 = AbstractC7583tU.d(c5744m71 + "; charset=utf-8");
                } else {
                    charset = a;
                }
            }
            byte[] bytes = jSONObject2.getBytes(charset);
            int length = bytes.length;
            AbstractC1013Js2.c(bytes.length, 0, length);
            oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
            JK1 f = this.T.d.b(oj1.a()).f();
            try {
                Integer num = new Integer(f.Q);
                YE1 ye1 = f.T;
                String y = ye1 != null ? ye1.y() : null;
                try {
                    if (y == null) {
                        y = "";
                    }
                    jSONObject = new JSONObject(y);
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                }
                int intValue = num.intValue();
                Object obj2 = C6673pq0.a;
                if (intValue == 200 && jSONObject.optBoolean("ok", false)) {
                    String optString = jSONObject.optString("id");
                    String lowerCase = AbstractC1564Pa2.s0(jSONObject.optString("key")).toString().toLowerCase(Locale.ROOT);
                    if (!AbstractC2396Xa2.p(optString) && AbstractC0483Eq0.a.e(lowerCase)) {
                        obj2 = new C7172rq0(optString, BU2.l(jSONObject.optInt("channels", 8), 1, 8), lowerCase, jSONObject.optString("name"), jSONObject.optString("fw"));
                    }
                } else {
                    String optString2 = jSONObject.optString("error");
                    C5923mq0 c5923mq0 = C5923mq0.a;
                    if (optString2 != null) {
                        switch (optString2.hashCode()) {
                            case -1548612125:
                                if (!optString2.equals("offline")) {
                                    break;
                                } else {
                                    obj2 = C6923qq0.a;
                                    break;
                                }
                            case -1396655211:
                                if (!optString2.equals("bad_id")) {
                                    break;
                                }
                                obj2 = c5923mq0;
                                break;
                            case -1097452790:
                                if (!optString2.equals("locked")) {
                                    break;
                                } else {
                                    obj2 = new C6423oq0(jSONObject.optInt("retry_after", 0));
                                    break;
                                }
                            case -284840886:
                                if (!optString2.equals("unknown")) {
                                    break;
                                } else {
                                    obj2 = C7672tq0.a;
                                    break;
                                }
                            case 113405357:
                                if (!optString2.equals("wrong")) {
                                    break;
                                } else {
                                    obj2 = C7922uq0.a;
                                    break;
                                }
                            case 992440044:
                                if (!optString2.equals("no_reply")) {
                                    break;
                                }
                                break;
                            case 1544803905:
                                if (!optString2.equals("default")) {
                                    break;
                                } else {
                                    obj2 = C6173nq0.a;
                                    break;
                                }
                        }
                    }
                    if (num.intValue() != 422) {
                    }
                    obj2 = c5923mq0;
                }
                PZ2.s(f, null);
                return obj2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(f, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            e.getMessage();
            C6534pH1 c6534pH12 = AbstractC0483Eq0.a;
            return C7422sq0.a;
        }
    }
}
