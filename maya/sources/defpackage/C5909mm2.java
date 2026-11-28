package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: mm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5909mm2 implements InterfaceC6659pm2 {
    public static final C5744m71 d;
    public final Context a;
    public final C0868Ii1 b;
    public final List c;

    static {
        Pattern pattern = C5744m71.d;
        d = AbstractC7583tU.c("application/json");
    }

    public C5909mm2(Context context) {
        this.a = context;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(15L, timeUnit);
        this.b = AbstractC8195vw.d(c0764Hi1, 20L, timeUnit, c0764Hi1);
        this.c = TK.m("todoist_add_task", "todoist_list_tasks", "todoist_complete_task");
    }

    public static OJ1 d(String str, String str2) {
        OJ1 g = AbstractC4244g8.g(str);
        g.c.p("Authorization", "Bearer ".concat(str2));
        return g;
    }

    public static JSONObject e(C6510pB1 c6510pB1, String str, boolean z) {
        String str2;
        int l = c6510pB1.l();
        Integer num = (Integer) c6510pB1.O;
        String k = q13.k(1, l, str, num != null ? num.intValue() : 0, null, z, 16);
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
        return TK.m(C0573Fm2.a("todoist_add_task"), C0573Fm2.a("todoist_list_tasks"), C0573Fm2.a("todoist_complete_task"));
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
        C5409km2 c5409km2;
        int i;
        C5909mm2 c5909mm2;
        String str2;
        JSONObject jSONObject2;
        String str3;
        if (cs instanceof C5409km2) {
            c5409km2 = (C5409km2) cs;
            int i2 = c5409km2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5409km2.V = i2 - Integer.MIN_VALUE;
                Object obj = c5409km2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5409km2.V;
                if (i != 0) {
                    LX2.c(obj);
                    WP k = WP.c.k(this.a);
                    c5409km2.Q = this;
                    c5409km2.R = str;
                    c5409km2.S = jSONObject;
                    c5409km2.V = 1;
                    obj = k.a("todoist", c5409km2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5909mm2 = this;
                    str2 = str;
                    jSONObject2 = jSONObject;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    JSONObject jSONObject3 = c5409km2.S;
                    String str4 = c5409km2.R;
                    C5909mm2 c5909mm22 = c5409km2.Q;
                    LX2.c(obj);
                    str2 = str4;
                    jSONObject2 = jSONObject3;
                    c5909mm2 = c5909mm22;
                }
                str3 = (String) obj;
                if (str3 != null) {
                    return AbstractC8195vw.s("success", "message", "Todoist connect nahi hai. Settings → Connectors se token daal do.", false);
                }
                LV lv = AbstractC7349sY.b;
                C5659lm2 c5659lm2 = new C5659lm2(str2, c5909mm2, str3, jSONObject2, null);
                c5409km2.Q = null;
                c5409km2.R = null;
                c5409km2.S = null;
                c5409km2.V = 2;
                obj = KX2.h(lv, c5659lm2, c5409km2);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c5409km2 = new C5409km2(this, cs);
        Object obj2 = c5409km2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5409km2.V;
        if (i != 0) {
        }
        str3 = (String) obj2;
        if (str3 != null) {
        }
    }
}
