package defpackage;

import android.content.Context;
import android.provider.Settings;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: pP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6564pP extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public IW1 R;
    public String S;
    public String T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ Context W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6564pP(Context context, CS cs) {
        super(2, cs);
        this.W = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6564pP) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6564pP c6564pP = new C6564pP(this.W, cs);
        c6564pP.V = obj;
        return c6564pP;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0156 A[Catch: Exception -> 0x022a, TryCatch #2 {Exception -> 0x022a, blocks: (B:17:0x0127, B:19:0x0156, B:20:0x016d, B:50:0x021f, B:74:0x0226, B:75:0x0229, B:70:0x0223, B:22:0x0194, B:24:0x0198, B:27:0x01a6, B:56:0x01c3, B:59:0x01ca, B:30:0x01d5, B:33:0x01ea, B:36:0x01f0, B:38:0x01f4, B:42:0x01ff, B:43:0x0219, B:45:0x0205, B:48:0x01e4, B:49:0x021b, B:64:0x01bd), top: B:16:0x0127, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0198 A[Catch: all -> 0x019d, TryCatch #4 {all -> 0x019d, blocks: (B:22:0x0194, B:24:0x0198, B:27:0x01a6, B:56:0x01c3, B:59:0x01ca, B:30:0x01d5, B:33:0x01ea, B:36:0x01f0, B:38:0x01f4, B:42:0x01ff, B:43:0x0219, B:45:0x0205, B:48:0x01e4, B:49:0x021b, B:64:0x01bd, B:32:0x01d7, B:55:0x01ac), top: B:21:0x0194, outer: #2, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01d5 A[Catch: all -> 0x019d, TRY_LEAVE, TryCatch #4 {all -> 0x019d, blocks: (B:22:0x0194, B:24:0x0198, B:27:0x01a6, B:56:0x01c3, B:59:0x01ca, B:30:0x01d5, B:33:0x01ea, B:36:0x01f0, B:38:0x01f4, B:42:0x01ff, B:43:0x0219, B:45:0x0205, B:48:0x01e4, B:49:0x021b, B:64:0x01bd, B:32:0x01d7, B:55:0x01ac), top: B:21:0x0194, outer: #2, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00ae  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        Object k;
        IW1 iw1;
        String str;
        Object i;
        String str2;
        String E;
        String E2;
        JSONObject jSONObject;
        Charset a;
        boolean z;
        JK1 f;
        String y;
        Object rk1;
        Object rk12;
        C6064nP c6064nP;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.U;
        if (i2 == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.V;
            C0868Ii1 c0868Ii1 = AbstractC6814qP.a;
            AbstractC6814qP.b = null;
            IW1 d = IW1.g.d(this.W);
            String string = Settings.Secure.getString(this.W.getContentResolver(), "android_id");
            if (string == null) {
                string = "unknown";
            }
            this.V = interfaceC7329sT;
            this.R = d;
            this.S = string;
            this.U = 1;
            k = d.k(this);
            if (k == enumC7579tT) {
                return enumC7579tT;
            }
            String str3 = string;
            iw1 = d;
            str = str3;
        } else if (i2 == 1) {
            str = this.S;
            iw1 = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.V;
            LX2.c(obj);
            k = obj;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = this.T;
            str = this.S;
            iw1 = this.R;
            LX2.c(obj);
            i = obj;
            V41 v41 = (V41) i;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("gemini", iw1.r());
            E = iw1.E("youtube_api_key");
            String str4 = "";
            if (E == null) {
                E = "";
            }
            jSONObject2.put("youtube", E);
            jSONObject2.put("groq", iw1.i());
            jSONObject2.put("openrouter", iw1.l());
            E2 = iw1.E("maps_api_key");
            if (E2 == null) {
                E2 = "";
            }
            jSONObject2.put("maps", E2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("userName", v41.h);
            jSONObject3.put("assistantName", v41.I);
            jSONObject3.put("voice", v41.d);
            jSONObject3.put("model", v41.b);
            jSONObject3.put("nakhreLevel", 2);
            jSONObject3.put("youtubeChannel", v41.l);
            jSONObject3.put("language", v41.b0);
            jSONObject = new JSONObject();
            if (str2.length() > 0) {
                jSONObject.put("license_key", str2);
            }
            jSONObject.put("device_id", str);
            jSONObject.put("settings", jSONObject3);
            jSONObject.put("keys", jSONObject2);
            try {
                OJ1 oj1 = new OJ1();
                oj1.f(C4536hI0.x + "/api/android/config");
                String jSONObject4 = jSONObject.toString();
                Pattern pattern = C5744m71.d;
                C5744m71 c = AbstractC7583tU.c("application/json");
                Charset charset = GC.a;
                a = c.a(null);
                if (a != null) {
                    c = AbstractC7583tU.d(c + "; charset=utf-8");
                } else {
                    charset = a;
                }
                byte[] bytes = jSONObject4.getBytes(charset);
                int length = bytes.length;
                z = false;
                AbstractC1013Js2.c(bytes.length, 0, length);
                oj1.d("POST", new RJ1(c, length, bytes, 0));
                f = AbstractC6814qP.a.b(oj1.a()).f();
                try {
                    YE1 ye1 = f.T;
                    y = ye1 == null ? ye1.y() : null;
                    if (y == null) {
                        str4 = y;
                    }
                    if (f.c()) {
                        try {
                            rk1 = Boolean.valueOf(new JSONObject(str4).optBoolean("success", false));
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        Object obj2 = Boolean.FALSE;
                        if (rk1 instanceof RK1) {
                            rk1 = obj2;
                        }
                        if (((Boolean) rk1).booleanValue()) {
                            z = true;
                        }
                    }
                    if (!z) {
                        C0868Ii1 c0868Ii12 = AbstractC6814qP.a;
                        try {
                            rk12 = new JSONObject(str4).optString("error");
                        } catch (Throwable th2) {
                            rk12 = new RK1(th2);
                        }
                        if (rk12 instanceof RK1) {
                            rk12 = null;
                        }
                        String str5 = (String) rk12;
                        if (str5 != null) {
                            if (!(!AbstractC2396Xa2.p(str5))) {
                                str5 = null;
                            }
                            if (str5 != null) {
                                c6064nP = new C6064nP(str5);
                                AbstractC6814qP.b = c6064nP;
                            }
                        }
                        c6064nP = new C6064nP("http_" + f.Q);
                        AbstractC6814qP.b = c6064nP;
                    }
                    Boolean valueOf = Boolean.valueOf(z);
                    PZ2.s(f, null);
                    return valueOf;
                } finally {
                }
            } catch (Exception unused) {
                C0868Ii1 c0868Ii13 = AbstractC6814qP.a;
                AbstractC6814qP.b = C6314oP.a;
                return Boolean.FALSE;
            }
        }
        CharSequence charSequence = (CharSequence) k;
        Context context = this.W;
        if (AbstractC2396Xa2.p(charSequence)) {
            charSequence = AX1.b(context);
        }
        String str6 = (String) charSequence;
        this.V = interfaceC7329sT;
        this.R = iw1;
        this.S = str;
        this.T = str6;
        this.U = 2;
        i = AbstractC7070rQ2.i(iw1.f, this);
        if (i == enumC7579tT) {
            return enumC7579tT;
        }
        str2 = str6;
        V41 v412 = (V41) i;
        JSONObject jSONObject22 = new JSONObject();
        jSONObject22.put("gemini", iw1.r());
        E = iw1.E("youtube_api_key");
        String str42 = "";
        if (E == null) {
        }
        jSONObject22.put("youtube", E);
        jSONObject22.put("groq", iw1.i());
        jSONObject22.put("openrouter", iw1.l());
        E2 = iw1.E("maps_api_key");
        if (E2 == null) {
        }
        jSONObject22.put("maps", E2);
        JSONObject jSONObject32 = new JSONObject();
        jSONObject32.put("userName", v412.h);
        jSONObject32.put("assistantName", v412.I);
        jSONObject32.put("voice", v412.d);
        jSONObject32.put("model", v412.b);
        jSONObject32.put("nakhreLevel", 2);
        jSONObject32.put("youtubeChannel", v412.l);
        jSONObject32.put("language", v412.b0);
        jSONObject = new JSONObject();
        if (str2.length() > 0) {
        }
        jSONObject.put("device_id", str);
        jSONObject.put("settings", jSONObject32);
        jSONObject.put("keys", jSONObject22);
        OJ1 oj12 = new OJ1();
        oj12.f(C4536hI0.x + "/api/android/config");
        String jSONObject42 = jSONObject.toString();
        Pattern pattern2 = C5744m71.d;
        C5744m71 c2 = AbstractC7583tU.c("application/json");
        Charset charset2 = GC.a;
        a = c2.a(null);
        if (a != null) {
        }
        byte[] bytes2 = jSONObject42.getBytes(charset2);
        int length2 = bytes2.length;
        z = false;
        AbstractC1013Js2.c(bytes2.length, 0, length2);
        oj12.d("POST", new RJ1(c2, length2, bytes2, 0));
        f = AbstractC6814qP.a.b(oj12.a()).f();
        YE1 ye12 = f.T;
        if (ye12 == null) {
        }
        if (y == null) {
        }
        if (f.c()) {
        }
        if (!z) {
        }
        Boolean valueOf2 = Boolean.valueOf(z);
        PZ2.s(f, null);
        return valueOf2;
    }
}
