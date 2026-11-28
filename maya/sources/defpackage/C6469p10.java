package defpackage;

import android.content.Context;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: p10, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6469p10 implements InterfaceC6659pm2 {
    public static final C5744m71 d;
    public static final C5744m71 e;
    public final Context a;
    public final C0868Ii1 b;
    public final List c;

    static {
        Pattern pattern = C5744m71.d;
        d = AbstractC7583tU.c("application/json; charset=UTF-8");
        e = AbstractC7583tU.c("multipart/related");
    }

    public C6469p10(Context context) {
        this.a = context;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(15L, timeUnit);
        c0764Hi1.d(30L, timeUnit);
        c0764Hi1.e(120L, timeUnit);
        this.b = new C0868Ii1(c0764Hi1);
        this.c = TK.m("drive_list_files", "drive_read_file", "drive_create_doc", "drive_upload_file", "drive_create_folder", "drive_share_link", "drive_trash_file");
    }

    public static OJ1 d(String str, String str2) {
        OJ1 g = AbstractC4244g8.g(str);
        g.c.p("Authorization", AbstractC5894mj.s("Bearer ", str2));
        return g;
    }

    public static String e(String str) {
        return AbstractC2396Xa2.s(URLEncoder.encode(str, "UTF-8"), "+", "%20", false);
    }

    public static JSONObject g(String str) {
        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye file (", str, ") meri pahunch me nahi hai. Main sirf wahi files dekh sakti hoon jo maine banayi ya jo tumne Connectors → Google Drive me mujhe pick karke di."), false);
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("drive_list_files"), C0573Fm2.a("drive_read_file"), C0573Fm2.a("drive_create_doc"), C0573Fm2.a("drive_upload_file"), C0573Fm2.a("drive_create_folder"), C0573Fm2.a("drive_share_link"), C0573Fm2.a("drive_trash_file"));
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
        C5969n10 c5969n10;
        int i;
        C6469p10 c6469p10;
        String str2;
        JSONObject jSONObject2;
        String str3;
        if (cs instanceof C5969n10) {
            c5969n10 = (C5969n10) cs;
            int i2 = c5969n10.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5969n10.V = i2 - Integer.MIN_VALUE;
                Object obj = c5969n10.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5969n10.V;
                if (i != 0) {
                    LX2.c(obj);
                    WP k = WP.c.k(this.a);
                    c5969n10.Q = this;
                    c5969n10.R = str;
                    c5969n10.S = jSONObject;
                    c5969n10.V = 1;
                    obj = k.a("gdrive", c5969n10);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6469p10 = this;
                    str2 = str;
                    jSONObject2 = jSONObject;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    JSONObject jSONObject3 = c5969n10.S;
                    String str4 = c5969n10.R;
                    C6469p10 c6469p102 = c5969n10.Q;
                    LX2.c(obj);
                    str2 = str4;
                    jSONObject2 = jSONObject3;
                    c6469p10 = c6469p102;
                }
                str3 = (String) obj;
                if (str3 != null) {
                    return AbstractC8195vw.s("success", "message", "Google Drive connect nahi hai. Settings → Connectors se Drive link kar do.", false);
                }
                LV lv = AbstractC7349sY.b;
                C6219o10 c6219o10 = new C6219o10(str2, c6469p10, str3, jSONObject2, null);
                c5969n10.Q = null;
                c5969n10.R = null;
                c5969n10.S = null;
                c5969n10.V = 2;
                obj = KX2.h(lv, c6219o10, c5969n10);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c5969n10 = new C5969n10(this, cs);
        Object obj2 = c5969n10.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5969n10.V;
        if (i != 0) {
        }
        str3 = (String) obj2;
        if (str3 != null) {
        }
    }

    public final JSONObject f(String str, String str2) {
        Object rk1;
        YE1 ye1;
        try {
            JK1 f = this.b.b(d(str, str2).a()).f();
            try {
                rk1 = (f.c() && (ye1 = f.T) != null) ? new JSONObject(ye1.y()) : null;
                PZ2.s(f, null);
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
        return (JSONObject) (rk1 instanceof RK1 ? null : rk1);
    }

    public final JSONObject h(String str, String str2, String str3, JSONObject jSONObject) {
        Object rk1;
        YE1 ye1;
        try {
            OJ1 d2 = d(str2, str3);
            String jSONObject2 = jSONObject.toString();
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
            byte[] bytes = jSONObject2.getBytes(charset);
            int length = bytes.length;
            AbstractC1013Js2.c(bytes.length, 0, length);
            d2.d(str, new RJ1(c5744m71, length, bytes, 0));
            JK1 f = this.b.b(d2.a()).f();
            try {
                rk1 = (f.c() && (ye1 = f.T) != null) ? new JSONObject(ye1.y()) : null;
                PZ2.s(f, null);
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
        return (JSONObject) (rk1 instanceof RK1 ? null : rk1);
    }
}
