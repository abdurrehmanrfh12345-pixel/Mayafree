package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class TI0 implements InterfaceC6659pm2 {
    public static final C5744m71 d;
    public final Context a;
    public final C0868Ii1 b;
    public final List c;

    static {
        Pattern pattern = C5744m71.d;
        d = AbstractC7583tU.c("application/json");
    }

    public TI0(Context context) {
        this.a = context;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(15L, timeUnit);
        this.b = AbstractC8195vw.d(c0764Hi1, 20L, timeUnit, c0764Hi1);
        this.c = TK.m("linear_my_issues", "linear_create_issue", "linear_list_teams");
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("linear_my_issues"), C0573Fm2.a("linear_list_teams"), C0573Fm2.a("linear_create_issue"));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        RI0 ri0;
        int i;
        TI0 ti0;
        String str2;
        JSONObject jSONObject2;
        String str3;
        if (cs instanceof RI0) {
            ri0 = (RI0) cs;
            int i2 = ri0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ri0.V = i2 - Integer.MIN_VALUE;
                Object obj = ri0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ri0.V;
                if (i != 0) {
                    LX2.c(obj);
                    WP k = WP.c.k(this.a);
                    ri0.Q = this;
                    ri0.R = str;
                    ri0.S = jSONObject;
                    ri0.V = 1;
                    obj = k.a("linear", ri0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ti0 = this;
                    str2 = str;
                    jSONObject2 = jSONObject;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    JSONObject jSONObject3 = ri0.S;
                    String str4 = ri0.R;
                    TI0 ti02 = ri0.Q;
                    LX2.c(obj);
                    str2 = str4;
                    jSONObject2 = jSONObject3;
                    ti0 = ti02;
                }
                str3 = (String) obj;
                if (str3 != null) {
                    return AbstractC8195vw.s("success", "message", "Linear connect nahi hai. Settings → Connectors se API key daal do.", false);
                }
                LV lv = AbstractC7349sY.b;
                SI0 si0 = new SI0(str2, ti0, str3, jSONObject2, null);
                ri0.Q = null;
                ri0.R = null;
                ri0.S = null;
                ri0.V = 2;
                obj = KX2.h(lv, si0, ri0);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        ri0 = new RI0(this, cs);
        Object obj2 = ri0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ri0.V;
        if (i != 0) {
        }
        str3 = (String) obj2;
        if (str3 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject d(String str, String str2, JSONObject jSONObject) {
        Object rk1;
        JK1 f;
        YE1 ye1;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("query", str2);
            if (jSONObject != null) {
                jSONObject2.put("variables", jSONObject);
            }
            OJ1 oj1 = new OJ1();
            oj1.f("https://api.linear.app/graphql");
            oj1.c.p("Authorization", str);
            String jSONObject3 = jSONObject2.toString();
            C5744m71 c5744m71 = d;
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
            byte[] bytes = jSONObject3.getBytes(charset);
            int length = bytes.length;
            AbstractC1013Js2.c(bytes.length, 0, length);
            oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
            f = this.b.b(oj1.a()).f();
            try {
                ye1 = f.T;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(f, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            rk1 = new RK1(th3);
        }
        if (ye1 != null) {
            String y = ye1.y();
            if (f.c()) {
                JSONObject jSONObject4 = new JSONObject(y);
                if (jSONObject4.optJSONArray("errors") == null) {
                    rk1 = jSONObject4.optJSONObject("data");
                    PZ2.s(f, null);
                    return (JSONObject) (rk1 instanceof RK1 ? null : rk1);
                }
            }
        }
        rk1 = null;
        PZ2.s(f, null);
        return (JSONObject) (rk1 instanceof RK1 ? null : rk1);
    }
}
