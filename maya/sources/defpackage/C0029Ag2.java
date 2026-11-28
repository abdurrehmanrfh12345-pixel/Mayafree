package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: Ag2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0029Ag2 implements InterfaceC6659pm2 {
    public static final C5744m71 d;
    public final Context a;
    public final C0868Ii1 b;
    public final List c;

    static {
        Pattern pattern = C5744m71.d;
        d = AbstractC7583tU.c("application/json");
    }

    public C0029Ag2(Context context) {
        this.a = context;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(15L, timeUnit);
        c0764Hi1.d(30L, timeUnit);
        c0764Hi1.e(60L, timeUnit);
        this.b = new C0868Ii1(c0764Hi1);
        this.c = TK.m("telegram_send_message", "telegram_send_file");
    }

    public static boolean d(C6510pB1 c6510pB1) {
        Object rk1;
        if (!c6510pB1.n()) {
            return false;
        }
        try {
            String str = (String) c6510pB1.P;
            if (str == null) {
                str = "";
            }
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null) {
            return true;
        }
        return jSONObject.optBoolean("ok", true);
    }

    public static JSONObject e(C6510pB1 c6510pB1, String str) {
        Object rk1;
        String str2;
        int l = c6510pB1.n() ? 6 : c6510pB1.l();
        Integer num = (Integer) c6510pB1.O;
        int intValue = num != null ? num.intValue() : 0;
        try {
            String str3 = (String) c6510pB1.P;
            if (str3 == null) {
                str3 = "";
            }
            rk1 = new JSONObject(str3).optString("description");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str4 = (String) rk1;
        String k = q13.k(3, l, null, intValue, str4 == null ? "" : str4, false, 36);
        if (!AbstractC2396Xa2.p(str)) {
            k = AbstractC3830eU.j(str, " ", k);
        }
        switch (AbstractC8195vw.C(l)) {
            case 0:
                str2 = "unreachable";
                break;
            case 1:
            case 2:
                str2 = "unauthorized";
                break;
            case 3:
                str2 = "not_found";
                break;
            case 4:
                str2 = "rate_limited";
                break;
            case 5:
            case 7:
                str2 = "error";
                break;
            case 6:
                str2 = "server_down";
                break;
            default:
                throw new RuntimeException();
        }
        JSONObject s = AbstractC8195vw.s("success", "message", k, false);
        if (!AbstractC2396Xa2.p(str2)) {
            s.put("_reason", str2);
        }
        return s;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("telegram_send_message"), C0573Fm2.a("telegram_send_file"));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C8884yg2 c8884yg2;
        int i;
        C0029Ag2 c0029Ag2;
        String str2;
        JSONObject jSONObject2;
        String str3;
        if (cs instanceof C8884yg2) {
            c8884yg2 = (C8884yg2) cs;
            int i2 = c8884yg2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8884yg2.V = i2 - Integer.MIN_VALUE;
                Object obj = c8884yg2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8884yg2.V;
                if (i != 0) {
                    LX2.c(obj);
                    WP k = WP.c.k(this.a);
                    c8884yg2.Q = this;
                    c8884yg2.R = str;
                    c8884yg2.S = jSONObject;
                    c8884yg2.V = 1;
                    obj = k.a("telegram", c8884yg2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0029Ag2 = this;
                    str2 = str;
                    jSONObject2 = jSONObject;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    JSONObject jSONObject3 = c8884yg2.S;
                    String str4 = c8884yg2.R;
                    C0029Ag2 c0029Ag22 = c8884yg2.Q;
                    LX2.c(obj);
                    str2 = str4;
                    jSONObject2 = jSONObject3;
                    c0029Ag2 = c0029Ag22;
                }
                str3 = (String) obj;
                if (str3 != null) {
                    return AbstractC8195vw.s("success", "message", "Telegram connect nahi hai. Settings → Connectors se bot token daal do.", false);
                }
                c0029Ag2.getClass();
                String f = WP.c.k(c0029Ag2.a).f("telegram", "chat_id");
                if (f == null) {
                    return AbstractC8195vw.s("success", "message", "Bot ko pata nahi kis chat me bhejna hai. Telegram me apne bot ko koi bhi message bhejo, phir Settings → Connectors → Telegram me 'Detect chat' dabao.", false);
                }
                LV lv = AbstractC7349sY.b;
                C9134zg2 c9134zg2 = new C9134zg2(str2, c0029Ag2, str3, f, jSONObject2, null);
                c8884yg2.Q = null;
                c8884yg2.R = null;
                c8884yg2.S = null;
                c8884yg2.V = 2;
                obj = KX2.h(lv, c9134zg2, c8884yg2);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c8884yg2 = new C8884yg2(this, cs);
        Object obj2 = c8884yg2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8884yg2.V;
        if (i != 0) {
        }
        str3 = (String) obj2;
        if (str3 != null) {
        }
    }
}
