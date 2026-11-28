package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class JB2 implements InterfaceC6659pm2 {
    public static final C6534pH1 f;
    public static final C6534pH1 g;
    public static final C6534pH1 h;
    public final Context a;
    public final YQ1 b;
    public final M10 c = new M10();
    public final C0868Ii1 d;
    public final List e;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.DOT_MATCHES_ALL;
        EnumC6784qH1 enumC6784qH12 = EnumC6784qH1.IGNORE_CASE;
        f = new C6534pH1("<script[^>]*>.*?</script>", AbstractC7835uU1.h(enumC6784qH1, enumC6784qH12));
        g = new C6534pH1("<style[^>]*>.*?</style>", AbstractC7835uU1.h(enumC6784qH1, enumC6784qH12));
        h = new C6534pH1("<(nav|header|footer|aside)[^>]*>.*?</\\1>", AbstractC7835uU1.h(enumC6784qH1, enumC6784qH12));
    }

    public JB2(Context context, YQ1 yq1) {
        this.a = context;
        this.b = yq1;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(10L, timeUnit);
        c0764Hi1.d(20L, timeUnit);
        c0764Hi1.a(30L, timeUnit);
        c0764Hi1.h = true;
        Set set = AbstractC1000Jp1.a;
        c0764Hi1.d.add(new C1203Lo0(1));
        this.d = new C0868Ii1(c0764Hi1);
        this.e = TK.m("search_web", "read_url");
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.e;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("search_web"), C0573Fm2.a("read_url"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        if (TX2.b(str, "search_web")) {
            return d(BU2.l(jSONObject.optInt("max_results", 5), 1, 10), cs, jSONObject.getString("query"));
        }
        if (!TX2.b(str, "read_url")) {
            return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
        }
        return KX2.h(AbstractC7349sY.b, new HB2(AbstractC8195vw.k("url", jSONObject), this, null), cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(int i, CS cs, String str) {
        IB2 ib2;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i2;
        int i3;
        JB2 jb2;
        M10 m10;
        String str2;
        int i4;
        String str3;
        JB2 jb22;
        List list;
        String str4 = str;
        if (cs instanceof IB2) {
            ib2 = (IB2) cs;
            int i5 = ib2.V;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                ib2.V = i5 - Integer.MIN_VALUE;
                obj = ib2.T;
                enumC7579tT = EnumC7579tT.N;
                i2 = ib2.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    try {
                        m10 = this.c;
                        ib2.Q = this;
                        ib2.R = str4;
                        i3 = i;
                    } catch (Exception unused) {
                        i3 = i;
                    }
                    try {
                        ib2.S = i3;
                        ib2.V = 1;
                        obj = m10.d(str4, ib2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        jb2 = this;
                        str2 = str4;
                        i4 = i3;
                    } catch (Exception unused2) {
                        jb2 = this;
                        str3 = null;
                        if (str3 == null) {
                        }
                        YQ1 yq1 = jb2.b;
                        ib2.Q = jb2;
                        ib2.R = str4;
                        ib2.V = 2;
                        obj = yq1.a(str4, i3, ib2);
                        if (obj != enumC7579tT) {
                        }
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str4 = ib2.R;
                        jb22 = ib2.Q;
                        LX2.c(obj);
                        list = (List) obj;
                        if (!(!list.isEmpty())) {
                            return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(AbstractC1815Rl1.g("Top web results for '", str4, "'. Jawab SIRF inme likhi baat se do, apne shabdon me; URL mat padho. Nateeja (kaun jeeta), score, tareekh ya koi number tabhi bolo jab result me saaf likha ho. Saaf nahi likha, ya do result alag baat keh rahe hain, to andaze ya yaad se mat bharo: sabse sahi source ko read_url se khol ke pakka karo, ya bolo ki pakka nahi pata. Kis din ki baat hai, ye bhi result se milao:"), "\n", SK.R(list, "\n• ", "• ", null, C7686tt2.p0, 28)), true);
                        }
                        jb22.getClass();
                        try {
                            jb22.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.com/search?q=" + Uri.encode(str4))).addFlags(268435456));
                            String str5 = "Iska seedha jawab nahi mila, '" + str4 + "' ka search browser me khol diya 🔍";
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("success", true);
                            jSONObject.put("message", str5);
                            return jSONObject;
                        } catch (Exception e) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Browser khol nahi paya (", e.getMessage(), ")."), false);
                        }
                    }
                    i4 = ib2.S;
                    str2 = ib2.R;
                    jb2 = ib2.Q;
                    try {
                        LX2.c(obj);
                    } catch (Exception unused3) {
                        String str6 = str2;
                        i3 = i4;
                        str4 = str6;
                        str3 = null;
                        if (str3 == null) {
                        }
                        YQ1 yq12 = jb2.b;
                        ib2.Q = jb2;
                        ib2.R = str4;
                        ib2.V = 2;
                        obj = yq12.a(str4, i3, ib2);
                        if (obj != enumC7579tT) {
                        }
                    }
                }
                str3 = (String) obj;
                String str7 = str2;
                i3 = i4;
                str4 = str7;
                if (str3 == null && !AbstractC2396Xa2.p(str3)) {
                    return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("Search result for '", str4, "':\n", str3), true);
                }
                YQ1 yq122 = jb2.b;
                ib2.Q = jb2;
                ib2.R = str4;
                ib2.V = 2;
                obj = yq122.a(str4, i3, ib2);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                jb22 = jb2;
                list = (List) obj;
                if (!(!list.isEmpty())) {
                }
            }
        }
        ib2 = new IB2(this, cs);
        obj = ib2.T;
        enumC7579tT = EnumC7579tT.N;
        i2 = ib2.V;
        if (i2 != 0) {
        }
        str3 = (String) obj;
        String str72 = str2;
        i3 = i4;
        str4 = str72;
        if (str3 == null) {
        }
        YQ1 yq1222 = jb2.b;
        ib2.Q = jb2;
        ib2.R = str4;
        ib2.V = 2;
        obj = yq1222.a(str4, i3, ib2);
        if (obj != enumC7579tT) {
        }
    }
}
