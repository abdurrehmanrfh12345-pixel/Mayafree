package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: dI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3534dI1 {
    public static final C1310Mp0 X = new C1310Mp0(11);
    public static volatile C3534dI1 Y;
    public final AS A;
    public volatile AbstractC4100fY2 B;
    public F82 C;
    public final AtomicInteger D;
    public final AtomicInteger E;
    public int F;
    public volatile int G;
    public InterfaceC0543Ff0 H;
    public InterfaceC0543Ff0 I;
    public volatile String J;
    public volatile InterfaceC0959Jf0 K;
    public volatile InterfaceC0439Ef0 L;
    public volatile boolean M;
    public volatile int N;
    public volatile InterfaceC0543Ff0 O;
    public volatile InterfaceC0959Jf0 P;
    public volatile InterfaceC0439Ef0 Q;
    public volatile InterfaceC0543Ff0 R;
    public volatile boolean S;
    public volatile InterfaceC0439Ef0 T;
    public volatile boolean U;
    public volatile boolean V;
    public volatile C0157Bm2 W;
    public final Context a;
    public final C4971j2 b;
    public final Z71 c;
    public final IW1 d;
    public final AS e;
    public final C0868Ii1 f;
    public volatile CB2 g;
    public volatile boolean h;
    public volatile long i;
    public final XB j;
    public volatile long k;
    public volatile long l;
    public final C0021Ae2 m;
    public final C0021Ae2 n;
    public final Object o;
    public volatile int p;
    public volatile InterfaceC1974Sz0 q;
    public FX r;
    public final ConcurrentHashMap s;
    public final ConcurrentHashMap t;
    public final ConcurrentHashMap u;
    public volatile boolean v;
    public final M92 w;
    public final M92 x;
    public volatile C0157Bm2 y;
    public final AbstractC5830mT z;

    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, XB] */
    public C3534dI1(Context context) {
        this.a = context;
        C4971j2 t = C4971j2.f.t(context);
        this.b = t;
        this.c = Z71.r.l(context);
        this.d = IW1.g.d(context);
        this.e = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(12L, timeUnit);
        c0764Hi1.A = AbstractC1013Js2.b("interval", 30L, timeUnit);
        this.f = AbstractC8195vw.d(c0764Hi1, 0L, TimeUnit.MILLISECONDS, c0764Hi1);
        this.i = 2000L;
        this.j = new Object();
        t.e = new C8533xH1(this, 0);
        this.m = new C0021Ae2(new C8533xH1(this, 2));
        this.n = new C0021Ae2(new C8533xH1(this, 1));
        this.o = new Object();
        this.s = new ConcurrentHashMap();
        this.t = new ConcurrentHashMap();
        this.u = new ConcurrentHashMap();
        M92 b = AbstractC8066vP2.b(Boolean.FALSE);
        this.w = b;
        this.x = b;
        AbstractC5830mT v0 = C0901Iq2.O.v0(1);
        this.z = v0;
        this.A = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), v0));
        this.B = C1022Jv.a;
        this.D = new AtomicInteger(0);
        this.E = new AtomicInteger(0);
        this.G = -1;
        this.J = "";
        this.L = C6864qb1.q0;
        this.N = 16000;
    }

    public static void E(C3534dI1 c3534dI1, String str, String str2, Integer num, String str3, int i) {
        String str4;
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        AbstractC4100fY2 abstractC4100fY2 = c3534dI1.B;
        C0918Iv c0918Iv = abstractC4100fY2 instanceof C0918Iv ? (C0918Iv) abstractC4100fY2 : null;
        if (c0918Iv == null) {
            return;
        }
        JSONObject put = AbstractC8195vw.q("state", str).put("call_id", c0918Iv.a);
        if (str2 != null) {
            put.put("by", str2);
        }
        if (num != null) {
            put.put("sec", num.intValue());
        }
        if (str3 != null) {
            put.put("text", str3);
        }
        if (str2 == null || (str4 = " by=".concat(str2)) == null) {
            str4 = "";
        }
        L("call floor-out " + str + str4);
        c3534dI1.C(new JSONObject().put("to_device", c0918Iv.d.a).put("type", "voice.call.floor").put("payload", put));
    }

    public static void L(String str) {
        try {
            File file = W5.a;
            W5.c("RELAY " + str);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(9:5|6|7|(1:(1:(7:11|12|13|14|(1:16)(5:20|(1:36)(1:30)|(1:32)|33|(1:35))|17|18)(2:38|39))(2:40|41))(5:59|60|(2:56|76)|63|(2:65|66))|42|(1:44)|46|47|(2:49|50)(2:51|(2:53|54)(2:55|(1:58)(7:57|12|13|14|(0)(0)|17|18)))))|82|6|7|(0)(0)|42|(0)|46|47|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x007e, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r9) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0048, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0086, code lost:
    
        r9.getMessage();
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0173 A[Catch: Exception -> 0x01c7, TryCatch #2 {Exception -> 0x01c7, blocks: (B:14:0x00eb, B:16:0x0173, B:20:0x0179, B:22:0x018a, B:24:0x0191, B:26:0x0199, B:28:0x01a1, B:30:0x01a7, B:33:0x01b3, B:35:0x01c1), top: B:13:0x00eb }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0179 A[Catch: Exception -> 0x01c7, TryCatch #2 {Exception -> 0x01c7, blocks: (B:14:0x00eb, B:16:0x0173, B:20:0x0179, B:22:0x018a, B:24:0x0191, B:26:0x0199, B:28:0x01a1, B:30:0x01a7, B:33:0x01b3, B:35:0x01c1), top: B:13:0x00eb }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a A[Catch: Exception -> 0x0048, TRY_LEAVE, TryCatch #1 {Exception -> 0x0048, blocks: (B:41:0x0044, B:42:0x0076, B:44:0x007a, B:60:0x004d, B:63:0x0068, B:67:0x0052, B:69:0x0056, B:75:0x0064, B:78:0x0066, B:79:0x0067, B:71:0x0057, B:73:0x005b), top: B:7:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(CS cs, C3534dI1 c3534dI1, String str) {
        LH1 lh1;
        int i;
        String str2;
        String g;
        List l0;
        String str3;
        C3534dI1 c3534dI12;
        String str4;
        String str5;
        AbstractC6829qS2 abstractC6829qS2;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONArray optJSONArray;
        JSONObject optJSONObject3;
        c3534dI1.getClass();
        if (cs instanceof LH1) {
            lh1 = (LH1) cs;
            int i2 = lh1.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lh1.X = i2 - Integer.MIN_VALUE;
                Object obj = lh1.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = lh1.X;
                if (i != 0) {
                    LX2.c(obj);
                    C0157Bm2 c0157Bm2 = c3534dI1.y;
                    if (c0157Bm2 == null && (c0157Bm2 = c3534dI1.W) == null) {
                        synchronized (c3534dI1) {
                            c0157Bm2 = c3534dI1.W;
                            if (c0157Bm2 == null) {
                                c0157Bm2 = c3534dI1.g();
                                c3534dI1.W = c0157Bm2;
                            }
                        }
                    }
                    lh1.Q = c3534dI1;
                    lh1.R = str;
                    lh1.X = 1;
                    obj = c3534dI1.K(str, c0157Bm2, lh1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str4 = lh1.U;
                        l0 = lh1.T;
                        str3 = lh1.S;
                        str2 = lh1.R;
                        c3534dI12 = lh1.Q;
                        LX2.c(obj);
                        try {
                            abstractC6829qS2 = ((C8136vh0) c3534dI12.m(new JSONObject().put("system_instruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", "Tum Maya ho, Boss ki personal AI. Ye sawaal Boss ke PC se aaya hai — phone pe tumse pucha ja raha hai. Short, seedha, " + obj + " me jawab do (1-3 lines). Agar jaankari memory me hai to use karo.\n\n[MEMORY]\n" + str4)))).put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", str2))))).put("generationConfig", new JSONObject().put("temperature", 0.6d)).toString(), str3, l0).O).a;
                            if (abstractC6829qS2 instanceof C8886yh0) {
                                str5 = c3534dI12.u(str2);
                            } else {
                                JSONArray optJSONArray2 = new JSONObject(((C8886yh0) abstractC6829qS2).b).optJSONArray("candidates");
                                String optString = (optJSONArray2 == null || (optJSONObject = optJSONArray2.optJSONObject(0)) == null || (optJSONObject2 = optJSONObject.optJSONObject("content")) == null || (optJSONArray = optJSONObject2.optJSONArray("parts")) == null || (optJSONObject3 = optJSONArray.optJSONObject(0)) == null) ? null : optJSONObject3.optString("text");
                                if (optString == null) {
                                    optString = "";
                                }
                                str5 = AbstractC1564Pa2.s0(optString).toString();
                                if (AbstractC2396Xa2.p(str5)) {
                                    str5 = c3534dI12.u(str2);
                                }
                            }
                        } catch (Exception unused) {
                            str5 = c3534dI12.u(str2);
                        }
                        return str5;
                    }
                    str = lh1.R;
                    c3534dI1 = lh1.Q;
                    LX2.c(obj);
                }
                str5 = (String) obj;
                if (str5 != null) {
                }
                str2 = str;
                g = c3534dI1.d.g();
                if (!AbstractC2396Xa2.p(g)) {
                    return c3534dI1.u(str2);
                }
                C2210Vg0 c2210Vg0 = C6887qh0.a;
                l0 = SK.l0(SK.E(C6887qh0.g(g, C7886uh0.p)), 3);
                if (l0.isEmpty()) {
                    return c3534dI1.u(str2);
                }
                String y = c3534dI1.y();
                lh1.Q = c3534dI1;
                lh1.R = str2;
                lh1.S = g;
                lh1.T = l0;
                lh1.U = y;
                lh1.X = 2;
                Serializable z = c3534dI1.z(lh1);
                if (z == enumC7579tT) {
                    return enumC7579tT;
                }
                str3 = g;
                obj = z;
                c3534dI12 = c3534dI1;
                str4 = y;
                abstractC6829qS2 = ((C8136vh0) c3534dI12.m(new JSONObject().put("system_instruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", "Tum Maya ho, Boss ki personal AI. Ye sawaal Boss ke PC se aaya hai — phone pe tumse pucha ja raha hai. Short, seedha, " + obj + " me jawab do (1-3 lines). Agar jaankari memory me hai to use karo.\n\n[MEMORY]\n" + str4)))).put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", str2))))).put("generationConfig", new JSONObject().put("temperature", 0.6d)).toString(), str3, l0).O).a;
                if (abstractC6829qS2 instanceof C8886yh0) {
                }
                return str5;
            }
        }
        lh1 = new LH1(c3534dI1, cs);
        Object obj2 = lh1.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = lh1.X;
        if (i != 0) {
        }
        str5 = (String) obj2;
        if (str5 != null) {
        }
        str2 = str;
        g = c3534dI1.d.g();
        if (!AbstractC2396Xa2.p(g)) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x03c1, code lost:
    
        if (r8.equals("locate") == false) goto L184;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x007d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C3534dI1 c3534dI1, JSONObject jSONObject, CS cs) {
        MH1 mh1;
        int i;
        JSONObject optJSONObject;
        C0589Fq2 c0589Fq2;
        boolean z;
        Object obj;
        String s;
        boolean equals;
        Object obj2;
        boolean z2;
        Object obj3;
        String optString;
        JSONObject jSONObject2;
        ML ml;
        C3534dI1 c3534dI12 = c3534dI1;
        c3534dI1.getClass();
        if (cs instanceof MH1) {
            mh1 = (MH1) cs;
            int i2 = mh1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mh1.V = i2 - Integer.MIN_VALUE;
                Object obj4 = mh1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = mh1.V;
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                switch (i) {
                    case 0:
                        LX2.c(obj4);
                        String optString2 = jSONObject.optString("type");
                        optJSONObject = jSONObject.optJSONObject("payload");
                        if (optJSONObject == null) {
                            optJSONObject = new JSONObject();
                        }
                        if (optString2 != null) {
                            c0589Fq2 = c0589Fq22;
                            switch (optString2.hashCode()) {
                                case -2086206438:
                                    if (optString2.equals("job.update")) {
                                        Object opt = jSONObject.opt("from_device");
                                        mh1.V = 3;
                                        if (c3534dI12.v(mh1, opt, optJSONObject) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                    }
                                    return c0589Fq2;
                                case -1977935928:
                                    if (optString2.equals("voice.call.line")) {
                                        AbstractC4100fY2 abstractC4100fY2 = c3534dI12.B;
                                        Object opt2 = jSONObject.opt("from_device");
                                        String optString3 = optJSONObject.optString("call_id");
                                        C0918Iv c0918Iv = abstractC4100fY2 instanceof C0918Iv ? (C0918Iv) abstractC4100fY2 : null;
                                        if (c0918Iv != null) {
                                            C6192nv c6192nv = c0918Iv.d;
                                            if (opt2 == null || (obj = c6192nv.a) == null || opt2.equals(obj)) {
                                                if (optString3.length() > 0) {
                                                    z = optString3.equals(c0918Iv.a);
                                                } else if (!c6192nv.b()) {
                                                    z = true;
                                                }
                                                if (z) {
                                                    c3534dI12.d(new C4940iv(jSONObject.opt("from_device"), optJSONObject.optString("call_id")));
                                                    int optInt = optJSONObject.optInt("seq", -1);
                                                    if (optInt < 0 || optInt > c3534dI12.G) {
                                                        if (optInt >= 0) {
                                                            c3534dI12.G = optInt;
                                                        }
                                                        String p0 = AbstractC1564Pa2.p0(2000, AbstractC1564Pa2.s0(optJSONObject.optString("text")).toString());
                                                        if (p0.length() > 0 && optJSONObject.optBoolean("final", true)) {
                                                            boolean optBoolean = optJSONObject.optBoolean("cut", false);
                                                            L("call line-in chars=" + p0.length() + (optBoolean ? " cut" : ""));
                                                            InterfaceC0959Jf0 interfaceC0959Jf0 = c3534dI12.K;
                                                            if (interfaceC0959Jf0 != null) {
                                                                interfaceC0959Jf0.j(p0, Boolean.valueOf(optBoolean));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z = false;
                                        if (z) {
                                        }
                                    }
                                    return c0589Fq2;
                                case -1977616055:
                                    if (optString2.equals("voice.call.wait")) {
                                        c3534dI12.d(new C5692lv(optJSONObject.optString("call_id"), optJSONObject.optInt("eta_sec", 0)));
                                    }
                                    return c0589Fq2;
                                case -1749629003:
                                    if (optString2.equals("remote.control")) {
                                        String optString4 = optJSONObject.optString("action");
                                        Context context = c3534dI12.a;
                                        try {
                                            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                                            String lowerCase = AbstractC1564Pa2.s0(optString4).toString().toLowerCase(Locale.ROOT);
                                            switch (lowerCase.hashCode()) {
                                                case -1097461934:
                                                    break;
                                                case -1039745817:
                                                    if (!lowerCase.equals("normal")) {
                                                        s = "Ye action samajh nahi aaya: ".concat(optString4);
                                                        break;
                                                    } else {
                                                        audioManager.setRingerMode(2);
                                                        s = "Phone ki sound wapas on kar di.";
                                                        break;
                                                    }
                                                case -902327211:
                                                    if (!lowerCase.equals("silent")) {
                                                        s = "Ye action samajh nahi aaya: ".concat(optString4);
                                                        break;
                                                    } else {
                                                        audioManager.setRingerMode(0);
                                                        s = "Phone silent kar diya.";
                                                        break;
                                                    }
                                                case -331239923:
                                                    if (lowerCase.equals("battery")) {
                                                        s = "Phone ki battery " + ((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4) + "% hai.";
                                                        break;
                                                    }
                                                    s = "Ye action samajh nahi aaya: ".concat(optString4);
                                                    break;
                                                case 3143097:
                                                    if (!lowerCase.equals("find")) {
                                                        s = "Ye action samajh nahi aaya: ".concat(optString4);
                                                        break;
                                                    }
                                                    c3534dI12.A(audioManager);
                                                    s = "Phone zor se baj raha hai — dhoondo!";
                                                    break;
                                                case 3500592:
                                                    if (!lowerCase.equals("ring")) {
                                                        s = "Ye action samajh nahi aaya: ".concat(optString4);
                                                        break;
                                                    }
                                                    c3534dI12.A(audioManager);
                                                    s = "Phone zor se baj raha hai — dhoondo!";
                                                    break;
                                                case 451310959:
                                                    if (!lowerCase.equals("vibrate")) {
                                                        s = "Ye action samajh nahi aaya: ".concat(optString4);
                                                        break;
                                                    } else {
                                                        audioManager.setRingerMode(1);
                                                        s = "Phone vibrate pe kar diya.";
                                                        break;
                                                    }
                                                default:
                                                    s = "Ye action samajh nahi aaya: ".concat(optString4);
                                                    break;
                                            }
                                        } catch (SecurityException unused) {
                                            s = "Iske liye permission chahiye (Do Not Disturb access) — phone settings me de do.";
                                        } catch (Exception e) {
                                            s = AbstractC5894mj.s("Nahi kar payi: ", e.getMessage());
                                        }
                                        c3534dI12.C(new JSONObject().put("to_device", jSONObject.opt("from_device")).put("type", "task.result").put("payload", new JSONObject().put("req_id", optJSONObject.optString("req_id")).put("text", s)));
                                    }
                                    return c0589Fq2;
                                case -1610822232:
                                    if (optString2.equals("voice.call.heartbeat")) {
                                        c3534dI12.d(new C4440gv(jSONObject.opt("from_device"), optJSONObject.optString("call_id"), optJSONObject.optBoolean("muted", false), optJSONObject.optBoolean("same_room", false)));
                                    }
                                    return c0589Fq2;
                                case -1191921992:
                                    if (optString2.equals("voice.call.floor")) {
                                        AbstractC4100fY2 abstractC4100fY22 = c3534dI12.B;
                                        Object opt3 = jSONObject.opt("from_device");
                                        String optString5 = optJSONObject.optString("call_id");
                                        C0918Iv c0918Iv2 = abstractC4100fY22 instanceof C0918Iv ? (C0918Iv) abstractC4100fY22 : null;
                                        if (c0918Iv2 != null) {
                                            C6192nv c6192nv2 = c0918Iv2.d;
                                            if (opt3 == null || (obj2 = c6192nv2.a) == null || opt3.equals(obj2)) {
                                                equals = optString5.length() > 0 ? optString5.equals(c0918Iv2.a) : !c6192nv2.b();
                                                if (equals) {
                                                    c3534dI12.d(new C4940iv(jSONObject.opt("from_device"), optJSONObject.optString("call_id")));
                                                    L("call floor-in " + optJSONObject.optString("state") + " by=" + optJSONObject.optString("by", "-"));
                                                    InterfaceC0543Ff0 interfaceC0543Ff0 = c3534dI12.R;
                                                    if (interfaceC0543Ff0 != null) {
                                                        interfaceC0543Ff0.l(optJSONObject);
                                                    }
                                                }
                                            }
                                        }
                                        equals = false;
                                        if (equals) {
                                        }
                                    }
                                    return c0589Fq2;
                                case -1135985638:
                                    if (optString2.equals("voice.audio")) {
                                        AbstractC4100fY2 abstractC4100fY23 = c3534dI12.B;
                                        Object opt4 = jSONObject.opt("from_device");
                                        String optString6 = optJSONObject.optString("call_id");
                                        C0918Iv c0918Iv3 = abstractC4100fY23 instanceof C0918Iv ? (C0918Iv) abstractC4100fY23 : null;
                                        if (c0918Iv3 != null) {
                                            C6192nv c6192nv3 = c0918Iv3.d;
                                            if (opt4 == null || (obj3 = c6192nv3.a) == null || opt4.equals(obj3)) {
                                                if (optString6.length() > 0) {
                                                    z2 = optString6.equals(c0918Iv3.a);
                                                } else if (!c6192nv3.b()) {
                                                    z2 = true;
                                                }
                                                if (z2) {
                                                    c3534dI12.d(new C4940iv(jSONObject.opt("from_device"), optJSONObject.optString("call_id")));
                                                    int optInt2 = optJSONObject.optInt("sr", 0);
                                                    c3534dI12.N = (8000 > optInt2 || optInt2 >= 48001) ? c3534dI1.r().equals("callee") ? 16000 : 24000 : optInt2;
                                                    if (!c3534dI12.U) {
                                                        c3534dI12.U = true;
                                                        String r = c3534dI1.r();
                                                        int i3 = c3534dI12.N;
                                                        String str = (8000 > optInt2 || optInt2 >= 48001) ? "inferred" : "labelled";
                                                        StringBuilder q = AbstractC5894mj.q("call first-in role=", i3, r, " sr=", " ");
                                                        q.append(str);
                                                        L(q.toString());
                                                    }
                                                    InterfaceC0543Ff0 interfaceC0543Ff02 = c3534dI12.H;
                                                    if (interfaceC0543Ff02 != null) {
                                                        interfaceC0543Ff02.l(Base64.decode(optJSONObject.optString("pcm"), 2));
                                                    }
                                                }
                                            }
                                        }
                                        z2 = false;
                                        if (z2) {
                                        }
                                    }
                                    return c0589Fq2;
                                case -736675561:
                                    if (optString2.equals("file.ack")) {
                                        C1631Pr1 c1631Pr1 = (C1631Pr1) c3534dI12.n.getValue();
                                        mh1.V = 5;
                                        if (c1631Pr1.w(optJSONObject, mh1) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                    }
                                    return c0589Fq2;
                                case 737406826:
                                    if (optString2.equals("file.offer")) {
                                        C1631Pr1 c1631Pr12 = (C1631Pr1) c3534dI12.n.getValue();
                                        Object opt5 = jSONObject.opt("from_device");
                                        mh1.V = 4;
                                        if (c1631Pr12.x(mh1, opt5, optJSONObject) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                    }
                                    return c0589Fq2;
                                case 1044567687:
                                    if (optString2.equals("voice.call.end")) {
                                        c3534dI12.d(new C3938ev(jSONObject.opt("from_device"), optJSONObject.optString("call_id"), optJSONObject.optString("reason")));
                                    }
                                    return c0589Fq2;
                                case 1459415206:
                                    if (optString2.equals("task.result")) {
                                        optString = optJSONObject.optString("req_id");
                                        if (optJSONObject.optJSONObject("job") != null) {
                                            try {
                                                C5682ls1 s2 = c3534dI1.s();
                                                mh1.Q = c3534dI12;
                                                mh1.R = optJSONObject;
                                                mh1.S = optString;
                                                mh1.V = 1;
                                                s2.getClass();
                                                Object b = s2.b(new C4909in(optString, 11), mh1);
                                                if (b != enumC7579tT) {
                                                    b = c0589Fq2;
                                                }
                                                if (b == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                            } catch (Throwable unused2) {
                                            }
                                            jSONObject2 = optJSONObject;
                                            optJSONObject = jSONObject2;
                                        }
                                        ml = (ML) c3534dI12.s.remove(optString);
                                        if (ml == null) {
                                            ((NL) ml).h0(optJSONObject);
                                        } else {
                                            C1727Qp1 c1727Qp1 = (C1727Qp1) c3534dI12.t.remove(optString);
                                            if (c1727Qp1 != null) {
                                                String str2 = (String) c1727Qp1.N;
                                                mh1.Q = null;
                                                mh1.R = null;
                                                mh1.S = null;
                                                mh1.V = 2;
                                                if (c3534dI12.w(str2, optJSONObject, mh1) == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                            }
                                        }
                                    }
                                    return c0589Fq2;
                                case 1553299420:
                                    if (optString2.equals("voice.call.accept")) {
                                        c3534dI12.d(new C3687dv(jSONObject.opt("from_device"), optJSONObject.optString("call_id"), optJSONObject.optString("mode", "call"), x(optJSONObject)));
                                    }
                                    return c0589Fq2;
                                case 1793061341:
                                    if (optString2.equals("voice.call.invite")) {
                                        c3534dI12.d(new C4691hv(jSONObject.opt("from_device"), optJSONObject.optString("call_id"), optJSONObject.optString("mode", "call"), x(optJSONObject)));
                                    }
                                    return c0589Fq2;
                                case 2145046498:
                                    if (optString2.equals("task.command")) {
                                        Object opt6 = jSONObject.opt("from_device");
                                        mh1.V = 6;
                                        if (c3534dI12.t(mh1, opt6, optJSONObject) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                    }
                                    return c0589Fq2;
                                default:
                                    return c0589Fq2;
                            }
                        }
                        c0589Fq2 = c0589Fq22;
                        return c0589Fq2;
                    case 1:
                        String str3 = mh1.S;
                        jSONObject2 = mh1.R;
                        C3534dI1 c3534dI13 = mh1.Q;
                        try {
                            LX2.c(obj4);
                        } catch (Throwable unused3) {
                        }
                        optString = str3;
                        c3534dI12 = c3534dI13;
                        c0589Fq2 = c0589Fq22;
                        optJSONObject = jSONObject2;
                        ml = (ML) c3534dI12.s.remove(optString);
                        if (ml == null) {
                        }
                        return c0589Fq2;
                    case 2:
                        LX2.c(obj4);
                        c0589Fq2 = c0589Fq22;
                        return c0589Fq2;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        LX2.c(obj4);
                        c0589Fq2 = c0589Fq22;
                        return c0589Fq2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        mh1 = new MH1(c3534dI12, cs);
        Object obj42 = mh1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = mh1.V;
        C0589Fq2 c0589Fq222 = C0589Fq2.a;
        switch (i) {
        }
    }

    public static C6192nv x(JSONObject jSONObject) {
        return new C6192nv(null, jSONObject.optString("voice", ""), jSONObject.optString("speaker", ""), jSONObject.optString("brain", ""), jSONObject.optInt("proto", 0), jSONObject.optInt("hb_sec", 0), jSONObject.optBoolean("line_partial", false));
    }

    public final void A(AudioManager audioManager) {
        Context context = this.a;
        try {
            audioManager.setRingerMode(2);
            audioManager.setStreamVolume(2, audioManager.getStreamMaxVolume(2), 0);
        } catch (Exception unused) {
        }
        try {
            Uri actualDefaultRingtoneUri = RingtoneManager.getActualDefaultRingtoneUri(context, 1);
            if (actualDefaultRingtoneUri == null) {
                actualDefaultRingtoneUri = RingtoneManager.getDefaultUri(1);
            }
            Ringtone ringtone = RingtoneManager.getRingtone(context, actualDefaultRingtoneUri);
            ringtone.play();
            KX2.d(this.e, null, 0, new UH1(ringtone, null), 3);
        } catch (Exception unused2) {
        }
    }

    public final void B(int i, boolean z) {
        synchronized (this.o) {
            if (i != this.p) {
                return;
            }
            this.p++;
            this.g = null;
            G(false);
            if (this.h) {
                long j = this.i;
                long j2 = z ? 300000L : 15000L;
                long m = BU2.m(j, 1L, j2);
                Long valueOf = Long.valueOf(m);
                Long valueOf2 = Long.valueOf(BU2.i(m * 2, j2));
                long longValue = valueOf.longValue();
                this.i = valueOf2.longValue();
                KX2.d(this.e, null, 0, new VH1(longValue, this, null), 3);
            }
        }
    }

    public final boolean C(JSONObject jSONObject) {
        CB2 cb2 = this.g;
        if (cb2 == null) {
            return false;
        }
        return ((C3271cF1) cb2).j(jSONObject.toString());
    }

    public final void D(int i, byte[] bArr) {
        AbstractC4100fY2 abstractC4100fY2 = this.B;
        C0918Iv c0918Iv = abstractC4100fY2 instanceof C0918Iv ? (C0918Iv) abstractC4100fY2 : null;
        if (c0918Iv == null || bArr.length == 0) {
            return;
        }
        if (!this.V) {
            this.V = true;
            L("call first-out role=" + c0918Iv.c() + " sr=" + i);
        }
        C(new JSONObject().put("to_device", c0918Iv.d.a).put("type", "voice.audio").put("payload", new JSONObject().put("pcm", Base64.encodeToString(bArr, 2)).put("sr", i).put("call_id", c0918Iv.a)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F(Object obj, String str) {
        RK1 rk1;
        JSONObject put = new JSONObject().put("to_device", obj).put("type", "voice.call.heartbeat");
        JSONObject put2 = AbstractC8195vw.q("call_id", str).put("seq", this.D.incrementAndGet());
        try {
            Boolean bool = (Boolean) this.L.a();
            bool.booleanValue();
            rk1 = bool;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Boolean bool2 = Boolean.FALSE;
        boolean z = rk1 instanceof RK1;
        Object obj2 = rk1;
        if (z) {
            obj2 = bool2;
        }
        C(put.put("payload", put2.put("muted", ((Boolean) obj2).booleanValue()).put("same_room", this.M)));
    }

    public final void G(boolean z) {
        this.v = z;
        M92 m92 = this.w;
        Boolean valueOf = Boolean.valueOf(z);
        m92.getClass();
        m92.j(null, valueOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(String str, JSONObject jSONObject, CS cs) {
        YH1 yh1;
        int i;
        C2078Tz0 c2078Tz0;
        EnumC5932ms1 c;
        EnumC5932ms1 enumC5932ms1;
        String str2;
        C3534dI1 c3534dI1;
        String str3;
        if (cs instanceof YH1) {
            yh1 = (YH1) cs;
            int i2 = yh1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yh1.V = i2 - Integer.MIN_VALUE;
                Object obj = yh1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = yh1.V;
                if (i != 0) {
                    LX2.c(obj);
                    String optString = jSONObject.isNull("text") ? "" : jSONObject.optString("text");
                    JSONObject optJSONObject = jSONObject.optJSONObject("job");
                    if (optJSONObject != null) {
                        String k = AbstractC8195vw.k("id", optJSONObject);
                        if (k.length() != 0) {
                            c2078Tz0 = new C2078Tz0(k, optJSONObject.optInt("steps", 0), AbstractC8195vw.k("state", optJSONObject));
                            if (c2078Tz0 == null && (c = AbstractC4072fR2.c(c2078Tz0.b)) != null) {
                                if (c.O) {
                                    C5682ls1 s = s();
                                    yh1.Q = optString;
                                    yh1.R = c;
                                    yh1.V = 3;
                                    s.getClass();
                                    Object b = s.b(new C4681hs1(c2078Tz0, str, optString, 0), yh1);
                                    if (b != enumC7579tT) {
                                        b = C0589Fq2.a;
                                    }
                                    if (b == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    enumC5932ms1 = c;
                                    str2 = optString;
                                    return new C1835Rq1(str2, enumC5932ms1);
                                }
                                C5682ls1 s2 = s();
                                yh1.Q = this;
                                yh1.R = optString;
                                yh1.S = c2078Tz0;
                                yh1.V = 1;
                                if (s2.d(c2078Tz0, str, optString, yh1) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c3534dI1 = this;
                                str3 = optString;
                                C5682ls1 s3 = c3534dI1.s();
                                String str4 = c2078Tz0.a;
                                yh1.Q = str3;
                                yh1.R = null;
                                yh1.S = null;
                                yh1.V = 2;
                                s3.getClass();
                                obj = s3.b(new C4909in(str4, 13), yh1);
                                if (obj == enumC7579tT) {
                                }
                            }
                            return new C1731Qq1(optString);
                        }
                    }
                    c2078Tz0 = null;
                    if (c2078Tz0 == null) {
                        return new C1731Qq1(optString);
                    }
                    if (c.O) {
                    }
                } else if (i == 1) {
                    C2078Tz0 c2078Tz02 = yh1.S;
                    String str5 = (String) yh1.R;
                    c3534dI1 = (C3534dI1) yh1.Q;
                    LX2.c(obj);
                    c2078Tz0 = c2078Tz02;
                    str3 = str5;
                    C5682ls1 s32 = c3534dI1.s();
                    String str42 = c2078Tz0.a;
                    yh1.Q = str3;
                    yh1.R = null;
                    yh1.S = null;
                    yh1.V = 2;
                    s32.getClass();
                    obj = s32.b(new C4909in(str42, 13), yh1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        enumC5932ms1 = (EnumC5932ms1) yh1.R;
                        str2 = (String) yh1.Q;
                        LX2.c(obj);
                        return new C1835Rq1(str2, enumC5932ms1);
                    }
                    str3 = (String) yh1.Q;
                    LX2.c(obj);
                }
                return new C2043Tq1(str3, (C3677ds1) obj);
            }
        }
        yh1 = new YH1(this, cs);
        Object obj2 = yh1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = yh1.V;
        if (i != 0) {
        }
        return new C2043Tq1(str3, (C3677ds1) obj2);
    }

    public final void I() {
        if (this.h) {
            return;
        }
        this.h = true;
        if (this.r == null) {
            Object systemService = this.a.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                FX fx = new FX(this, 5);
                try {
                    connectivityManager.registerDefaultNetworkCallback(fx);
                    this.r = fx;
                } catch (Exception unused) {
                }
            }
        }
        j();
        KX2.d(this.e, null, 0, new ZH1(this, null), 3);
    }

    public final void J() {
        this.h = false;
        Object systemService = this.a.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        FX fx = this.r;
        if (fx != null && connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(fx);
            } catch (Exception unused) {
            }
        }
        this.r = null;
        synchronized (this.o) {
            try {
                this.p++;
                InterfaceC1974Sz0 interfaceC1974Sz0 = this.q;
                if (interfaceC1974Sz0 != null) {
                    interfaceC1974Sz0.g(null);
                }
                this.q = null;
                CB2 cb2 = this.g;
                if (cb2 != null) {
                    ((C3271cF1) cb2).c(1000, "bye");
                }
                this.g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        G(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:20|(1:22)|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|(1:47)(7:49|14|15|16|17|18|(2:77|(4:79|(1:81)(1:125)|82|(11:85|(1:124)(1:89)|(1:91)(1:123)|(1:93)|94|(3:96|(2:98|99)(5:101|(1:103)|104|(1:106)|(2:108|109)(1:110))|100)|111|112|(1:114)|115|(2:117|(1:119)(2:120|121))(3:122|18|(0)(0)))(1:84))(5:126|(1:128)(2:132|(1:134)(2:135|(1:137)(1:138)))|129|130|131))(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x03fe, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x040b, code lost:
    
        r5 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0400, code lost:
    
        r25 = r21;
        r21 = r3;
        r3 = r2;
        r2 = r7;
        r7 = r8;
        r8 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x040a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x040e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x040f, code lost:
    
        r20 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0412, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0413, code lost:
    
        r21 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0415, code lost:
    
        r1 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0418, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0419, code lost:
    
        r33 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x041b, code lost:
    
        r1 = r20;
        r20 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0420, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0421, code lost:
    
        r26 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0428, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0429, code lost:
    
        r9 = r26;
        r26 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0424, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0425, code lost:
    
        r9 = r26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0192 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object, UG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x0326 -> B:18:0x0368). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x03ca -> B:14:0x03d8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x042e -> B:17:0x045d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object K(String str, C0157Bm2 c0157Bm2, CS cs) {
        C3283cI1 c3283cI1;
        int i;
        String y;
        C0157Bm2 c0157Bm22;
        String str2;
        List list;
        UG1 ug1;
        C3534dI1 c3534dI1;
        String str3;
        C3283cI1 c3283cI12;
        JSONArray f;
        UG1 ug12;
        String str4;
        Object obj;
        int i2;
        int i3;
        QG1 qg1;
        List list2;
        String str5;
        UG1 ug13;
        C0157Bm2 c0157Bm23;
        JSONArray jSONArray;
        UG1 ug14;
        C3534dI1 c3534dI12;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        String str6;
        String str7;
        AbstractC6829qS2 b;
        Iterator it;
        UG1 ug15;
        C3283cI1 c3283cI13;
        String str8;
        List list3;
        String str9;
        C3534dI1 c3534dI13;
        String str10;
        C0157Bm2 c0157Bm24;
        String str11;
        UG1 ug16;
        UG1 ug17;
        C3534dI1 c3534dI14;
        JSONObject optJSONObject;
        String str12;
        JSONObject jSONObject2;
        int i4;
        SG1 sg1;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        Iterator it2;
        String str13;
        EnumC7579tT enumC7579tT;
        JSONArray jSONArray5;
        QG1 qg12;
        int i5;
        Exception e;
        C3283cI1 c3283cI14;
        String str14;
        String str15;
        JSONObject s;
        int i6;
        JSONArray jSONArray6;
        Iterator it3;
        QG1 qg13;
        UG1 ug18;
        SG1 sg12;
        String str16;
        UG1 ug19;
        List list4;
        UG1 ug110;
        C0157Bm2 c0157Bm25;
        String str17;
        int i7;
        JSONObject jSONObject3;
        if (cs instanceof C3283cI1) {
            c3283cI1 = (C3283cI1) cs;
            int i8 = c3283cI1.j0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c3283cI1.j0 = i8 - Integer.MIN_VALUE;
                Object obj2 = c3283cI1.h0;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c3283cI1.j0;
                String str18 = "success";
                String str19 = "name";
                String str20 = "role";
                String str21 = "text";
                String str22 = "parts";
                if (i != 0) {
                    LX2.c(obj2);
                    String g = this.d.g();
                    if (AbstractC2396Xa2.p(g)) {
                        return null;
                    }
                    C2210Vg0 c2210Vg0 = C6887qh0.a;
                    List l0 = SK.l0(SK.E(C6887qh0.g(g, C7886uh0.p)), 3);
                    if (l0.isEmpty()) {
                        return null;
                    }
                    ?? obj3 = new Object();
                    obj3.N = SK.K(l0);
                    y = y();
                    c3283cI1.Q = this;
                    c3283cI1.R = str;
                    c0157Bm22 = c0157Bm2;
                    c3283cI1.S = c0157Bm22;
                    c3283cI1.T = g;
                    c3283cI1.U = l0;
                    c3283cI1.V = obj3;
                    c3283cI1.W = y;
                    c3283cI1.j0 = 1;
                    Serializable z = z(c3283cI1);
                    if (z == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                    str2 = g;
                    list = l0;
                    ug1 = obj3;
                    c3534dI1 = this;
                    str3 = str;
                    obj2 = z;
                } else if (i == 1) {
                    String str23 = (String) c3283cI1.W;
                    UG1 ug111 = (UG1) c3283cI1.V;
                    List list5 = (List) c3283cI1.U;
                    String str24 = (String) c3283cI1.T;
                    c0157Bm22 = (C0157Bm2) c3283cI1.S;
                    str3 = (String) c3283cI1.R;
                    C3534dI1 c3534dI15 = c3283cI1.Q;
                    LX2.c(obj2);
                    str2 = str24;
                    list = list5;
                    ug1 = ug111;
                    c3534dI1 = c3534dI15;
                    y = str23;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i9 = c3283cI1.g0;
                    int i10 = c3283cI1.f0;
                    String str25 = c3283cI1.e0;
                    Iterator it4 = c3283cI1.d0;
                    JSONArray jSONArray7 = c3283cI1.c0;
                    SG1 sg13 = c3283cI1.b0;
                    QG1 qg14 = c3283cI1.a0;
                    UG1 ug112 = c3283cI1.Z;
                    UG1 ug113 = c3283cI1.Y;
                    JSONArray jSONArray8 = c3283cI1.X;
                    JSONArray jSONArray9 = (JSONArray) c3283cI1.W;
                    JSONObject jSONObject4 = (JSONObject) c3283cI1.V;
                    UG1 ug114 = (UG1) c3283cI1.U;
                    List list6 = (List) c3283cI1.T;
                    String str26 = (String) c3283cI1.S;
                    C0157Bm2 c0157Bm26 = (C0157Bm2) c3283cI1.R;
                    C3534dI1 c3534dI16 = c3283cI1.Q;
                    try {
                        LX2.c(obj2);
                        str12 = "name";
                        jSONObject3 = jSONObject4;
                        jSONArray4 = jSONArray7;
                        str4 = "message";
                        i7 = i9;
                        enumC7579tT = enumC7579tT2;
                        c3283cI13 = c3283cI1;
                        jSONArray5 = jSONArray8;
                        jSONArray3 = jSONArray9;
                        sg1 = sg13;
                        ug17 = ug112;
                        str11 = "text";
                        ug16 = ug114;
                        str10 = "role";
                        str17 = str25;
                        c3534dI13 = c3534dI16;
                        qg12 = qg14;
                        it2 = it4;
                        ug15 = ug113;
                        str8 = "parts";
                        list3 = list6;
                        str7 = "success";
                        i4 = i10;
                        str9 = str26;
                    } catch (Exception e2) {
                        e = e2;
                        i5 = i9;
                        str12 = "name";
                        jSONArray4 = jSONArray7;
                        enumC7579tT = enumC7579tT2;
                        c3283cI13 = c3283cI1;
                        jSONArray5 = jSONArray8;
                        jSONArray3 = jSONArray9;
                        sg1 = sg13;
                        ug17 = ug112;
                        str11 = "text";
                        ug16 = ug114;
                        str10 = "role";
                        c0157Bm24 = c0157Bm26;
                        jSONObject2 = jSONObject4;
                        str4 = "message";
                        str13 = str25;
                        c3534dI13 = c3534dI16;
                        qg12 = qg14;
                        it2 = it4;
                        ug15 = ug113;
                        str8 = "parts";
                        list3 = list6;
                        str7 = "success";
                        i4 = i10;
                        str9 = str26;
                        QG1 qg15 = qg12;
                        c3283cI14 = c3283cI13;
                        str14 = str4;
                        str15 = str7;
                        s = AbstractC8195vw.s(str15, str14, AbstractC3830eU.k("Error in ", str13, ": ", e.getMessage()), false);
                        i6 = i5;
                        jSONArray6 = jSONArray4;
                        it3 = it2;
                        qg13 = qg15;
                        String str27 = str13;
                        ug18 = ug15;
                        sg12 = sg1;
                        str16 = str9;
                        ug19 = ug17;
                        list4 = list3;
                        ug110 = ug16;
                        c0157Bm25 = c0157Bm24;
                        str17 = str27;
                        sg12.N++;
                        qg13.N = s.optBoolean(str15, false);
                        ug19.N = s.optString(str14);
                        str7 = str15;
                        String str28 = str12;
                        String str29 = str14;
                        JSONArray jSONArray10 = jSONArray6;
                        jSONArray10.put(new JSONObject().put("functionResponse", AbstractC8195vw.q(str28, str17).put("response", new JSONObject().put("result", s))));
                        JSONArray jSONArray11 = jSONArray5;
                        SG1 sg14 = sg12;
                        ug15 = ug18;
                        QG1 qg16 = qg13;
                        it = it3;
                        c0157Bm24 = c0157Bm25;
                        ug16 = ug110;
                        list3 = list4;
                        ug17 = ug19;
                        str9 = str16;
                        int i11 = i4;
                        str19 = str28;
                        EnumC7579tT enumC7579tT3 = enumC7579tT;
                        c3283cI13 = c3283cI14;
                        JSONArray jSONArray12 = jSONArray3;
                        int i12 = i6;
                        str4 = str29;
                        JSONObject jSONObject5 = jSONObject2;
                        JSONArray jSONArray13 = jSONArray10;
                        JSONObject jSONObject6 = jSONObject5;
                        if (!it.hasNext()) {
                        }
                    }
                    try {
                    } catch (Exception e3) {
                        e = e3;
                        C0157Bm2 c0157Bm27 = c0157Bm26;
                        jSONObject2 = jSONObject3;
                        i5 = i7;
                        str13 = str17;
                        c0157Bm24 = c0157Bm27;
                        QG1 qg152 = qg12;
                        c3283cI14 = c3283cI13;
                        str14 = str4;
                        str15 = str7;
                        s = AbstractC8195vw.s(str15, str14, AbstractC3830eU.k("Error in ", str13, ": ", e.getMessage()), false);
                        i6 = i5;
                        jSONArray6 = jSONArray4;
                        it3 = it2;
                        qg13 = qg152;
                        String str272 = str13;
                        ug18 = ug15;
                        sg12 = sg1;
                        str16 = str9;
                        ug19 = ug17;
                        list4 = list3;
                        ug110 = ug16;
                        c0157Bm25 = c0157Bm24;
                        str17 = str272;
                        sg12.N++;
                        qg13.N = s.optBoolean(str15, false);
                        ug19.N = s.optString(str14);
                        str7 = str15;
                        String str282 = str12;
                        String str292 = str14;
                        JSONArray jSONArray102 = jSONArray6;
                        jSONArray102.put(new JSONObject().put("functionResponse", AbstractC8195vw.q(str282, str17).put("response", new JSONObject().put("result", s))));
                        JSONArray jSONArray112 = jSONArray5;
                        SG1 sg142 = sg12;
                        ug15 = ug18;
                        QG1 qg162 = qg13;
                        it = it3;
                        c0157Bm24 = c0157Bm25;
                        ug16 = ug110;
                        list3 = list4;
                        ug17 = ug19;
                        str9 = str16;
                        int i112 = i4;
                        str19 = str282;
                        EnumC7579tT enumC7579tT32 = enumC7579tT;
                        c3283cI13 = c3283cI14;
                        JSONArray jSONArray122 = jSONArray3;
                        int i122 = i6;
                        str4 = str292;
                        JSONObject jSONObject52 = jSONObject2;
                        JSONArray jSONArray132 = jSONArray102;
                        JSONObject jSONObject62 = jSONObject52;
                        if (!it.hasNext()) {
                        }
                    }
                    s = (JSONObject) obj2;
                    c3283cI14 = c3283cI13;
                    jSONArray6 = jSONArray4;
                    str15 = str7;
                    it3 = it2;
                    qg13 = qg12;
                    str14 = str4;
                    i6 = i7;
                    ug18 = ug15;
                    sg12 = sg1;
                    str16 = str9;
                    ug19 = ug17;
                    list4 = list3;
                    ug110 = ug16;
                    c0157Bm25 = c0157Bm26;
                    jSONObject2 = jSONObject3;
                    sg12.N++;
                    qg13.N = s.optBoolean(str15, false);
                    ug19.N = s.optString(str14);
                    str7 = str15;
                    String str2822 = str12;
                    String str2922 = str14;
                    JSONArray jSONArray1022 = jSONArray6;
                    jSONArray1022.put(new JSONObject().put("functionResponse", AbstractC8195vw.q(str2822, str17).put("response", new JSONObject().put("result", s))));
                    JSONArray jSONArray1122 = jSONArray5;
                    SG1 sg1422 = sg12;
                    ug15 = ug18;
                    QG1 qg1622 = qg13;
                    it = it3;
                    c0157Bm24 = c0157Bm25;
                    ug16 = ug110;
                    list3 = list4;
                    ug17 = ug19;
                    str9 = str16;
                    int i1122 = i4;
                    str19 = str2822;
                    EnumC7579tT enumC7579tT322 = enumC7579tT;
                    c3283cI13 = c3283cI14;
                    JSONArray jSONArray1222 = jSONArray3;
                    int i1222 = i6;
                    str4 = str2922;
                    JSONObject jSONObject522 = jSONObject2;
                    JSONArray jSONArray1322 = jSONArray1022;
                    JSONObject jSONObject622 = jSONObject522;
                    if (!it.hasNext()) {
                        JSONObject jSONObject7 = (JSONObject) it.next();
                        Iterator it5 = it;
                        String optString = jSONObject7.optString(str19);
                        str12 = str19;
                        JSONObject optJSONObject2 = jSONObject7.optJSONObject("args");
                        if (optJSONObject2 == null) {
                            optJSONObject2 = new JSONObject();
                        }
                        c3283cI13.Q = c3534dI13;
                        c3283cI13.R = c0157Bm24;
                        c3283cI13.S = str9;
                        c3283cI13.T = list3;
                        c3283cI13.U = ug16;
                        c3283cI13.V = jSONObject622;
                        c3283cI13.W = jSONArray1222;
                        c3283cI13.X = jSONArray1122;
                        c3283cI13.Y = ug15;
                        c3283cI13.Z = ug17;
                        c3283cI13.a0 = qg1622;
                        c3283cI13.b0 = sg1422;
                        jSONArray4 = jSONArray1322;
                        c3283cI13.c0 = jSONArray4;
                        jSONObject2 = jSONObject622;
                        c3283cI13.d0 = it5;
                        c3283cI13.e0 = optString;
                        it5 = it5;
                        int i13 = i1122;
                        c3283cI13.f0 = i13;
                        i1122 = i13;
                        i5 = i1222;
                        c3283cI13.g0 = i5;
                        jSONArray3 = jSONArray1222;
                        c3283cI13.j0 = 2;
                        List list7 = C0157Bm2.n;
                        obj2 = c0157Bm24.e(optString, optJSONObject2, false, c3283cI13);
                        enumC7579tT = enumC7579tT322;
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i4 = i1122;
                        sg1 = sg1422;
                        jSONArray5 = jSONArray1122;
                        qg12 = qg1622;
                        i7 = i5;
                        jSONObject3 = jSONObject2;
                        c0157Bm26 = c0157Bm24;
                        str17 = optString;
                        it2 = it5;
                        s = (JSONObject) obj2;
                        c3283cI14 = c3283cI13;
                        jSONArray6 = jSONArray4;
                        str15 = str7;
                        it3 = it2;
                        qg13 = qg12;
                        str14 = str4;
                        i6 = i7;
                        ug18 = ug15;
                        sg12 = sg1;
                        str16 = str9;
                        ug19 = ug17;
                        list4 = list3;
                        ug110 = ug16;
                        c0157Bm25 = c0157Bm26;
                        jSONObject2 = jSONObject3;
                        sg12.N++;
                        qg13.N = s.optBoolean(str15, false);
                        ug19.N = s.optString(str14);
                        str7 = str15;
                        String str28222 = str12;
                        String str29222 = str14;
                        JSONArray jSONArray10222 = jSONArray6;
                        jSONArray10222.put(new JSONObject().put("functionResponse", AbstractC8195vw.q(str28222, str17).put("response", new JSONObject().put("result", s))));
                        JSONArray jSONArray11222 = jSONArray5;
                        SG1 sg14222 = sg12;
                        ug15 = ug18;
                        QG1 qg16222 = qg13;
                        it = it3;
                        c0157Bm24 = c0157Bm25;
                        ug16 = ug110;
                        list3 = list4;
                        ug17 = ug19;
                        str9 = str16;
                        int i11222 = i4;
                        str19 = str28222;
                        EnumC7579tT enumC7579tT3222 = enumC7579tT;
                        c3283cI13 = c3283cI14;
                        JSONArray jSONArray12222 = jSONArray3;
                        int i12222 = i6;
                        str4 = str29222;
                        JSONObject jSONObject5222 = jSONObject2;
                        JSONArray jSONArray13222 = jSONArray10222;
                        JSONObject jSONObject6222 = jSONObject5222;
                        if (!it.hasNext()) {
                            String str30 = str4;
                            C3283cI1 c3283cI15 = c3283cI13;
                            String str31 = str19;
                            JSONArray jSONArray14 = jSONArray13222;
                            JSONObject jSONObject8 = jSONObject6222;
                            String str32 = str10;
                            String str33 = str8;
                            jSONArray11222.put(new JSONObject().put(str32, "function").put(str33, jSONArray14));
                            int i14 = i12222 + 1;
                            jSONArray2 = jSONArray11222;
                            obj = sg14222;
                            ug13 = ug15;
                            c3534dI12 = c3534dI13;
                            str5 = str9;
                            jSONArray = jSONArray12222;
                            c3283cI12 = c3283cI15;
                            str19 = str31;
                            qg1 = qg16222;
                            list2 = list3;
                            str4 = str30;
                            i2 = i11222;
                            str22 = str33;
                            ug12 = ug17;
                            str18 = str7;
                            ug14 = ug16;
                            str21 = str11;
                            c0157Bm23 = c0157Bm24;
                            str20 = str32;
                            enumC7579tT2 = enumC7579tT3222;
                            i3 = i14;
                            jSONObject = jSONObject8;
                            if (i3 < i2) {
                                if (!AbstractC2396Xa2.p((CharSequence) ug13.N)) {
                                    str6 = (String) ug13.N;
                                } else {
                                    UG1 ug115 = ug12;
                                    if (AbstractC2396Xa2.p((CharSequence) ug115.N)) {
                                        str6 = "Ye kaam 5 steps me poora nahi ho paaya. Phone pe khud dekh lo.";
                                    } else if (qg1.N) {
                                        str6 = "Poora nahi ho paaya — itna hua: " + ug115.N + ". Phone pe check kar lo.";
                                    } else {
                                        str6 = "Nahi ho paaya: " + ug115.N;
                                    }
                                }
                                int i15 = obj.N;
                                return str6;
                            }
                            int i16 = i2;
                            str7 = str18;
                            JSONObject jSONObject9 = jSONObject;
                            JSONArray jSONArray15 = jSONArray2;
                            JSONArray jSONArray16 = jSONArray;
                            JSONObject put = new JSONObject().put("system_instruction", jSONObject).put("tools", jSONArray).put("contents", jSONArray2).put("generationConfig", new JSONObject().put("temperature", 0.4d));
                            if (i3 == 0) {
                                C1727Qp1 m = c3534dI12.m(put.toString(), str5, list2);
                                String str34 = (String) m.N;
                                C8136vh0 c8136vh0 = (C8136vh0) m.O;
                                ug14.N = str34;
                                b = c8136vh0.a;
                            } else {
                                b = C9136zh0.a.b((String) ug14.N, put.toString(), str5, c3534dI12.f);
                            }
                            if (!(b instanceof C8886yh0)) {
                                return null;
                            }
                            JSONArray optJSONArray = new JSONObject(((C8886yh0) b).b).optJSONArray("candidates");
                            JSONObject optJSONObject3 = (optJSONArray == null || (optJSONObject = optJSONArray.optJSONObject(0)) == null) ? null : optJSONObject.optJSONObject("content");
                            JSONArray optJSONArray2 = optJSONObject3 != null ? optJSONObject3.optJSONArray(str22) : null;
                            if (optJSONArray2 == null) {
                                optJSONArray2 = new JSONArray();
                            }
                            ArrayList arrayList = new ArrayList();
                            StringBuilder sb = new StringBuilder();
                            int length = optJSONArray2.length();
                            int i17 = 0;
                            while (i17 < length) {
                                int i18 = i3;
                                JSONObject optJSONObject4 = optJSONArray2.optJSONObject(i17);
                                if (optJSONObject4 == null) {
                                    c3534dI14 = c3534dI12;
                                } else {
                                    c3534dI14 = c3534dI12;
                                    JSONObject optJSONObject5 = optJSONObject4.optJSONObject("functionCall");
                                    if (optJSONObject5 != null) {
                                        arrayList.add(optJSONObject5);
                                    }
                                    String optString2 = optJSONObject4.optString(str21);
                                    if (!(!AbstractC2396Xa2.p(optString2))) {
                                        optString2 = null;
                                    }
                                    if (optString2 != null) {
                                        sb.append(optString2);
                                    }
                                }
                                i17++;
                                i3 = i18;
                                c3534dI12 = c3534dI14;
                            }
                            int i19 = i3;
                            C3534dI1 c3534dI17 = c3534dI12;
                            if (!AbstractC2396Xa2.p(sb)) {
                                ug13.N = AbstractC4244g8.l(sb);
                            }
                            if (arrayList.isEmpty()) {
                                CharSequence charSequence = (CharSequence) ug13.N;
                                if (AbstractC2396Xa2.p(charSequence)) {
                                    return null;
                                }
                                return charSequence;
                            }
                            jSONArray11222 = jSONArray15;
                            jSONArray11222.put(new JSONObject().put(str20, "model").put(str22, optJSONArray2));
                            jSONArray12222 = jSONArray16;
                            jSONArray13222 = new JSONArray();
                            it = arrayList.iterator();
                            ug15 = ug13;
                            qg16222 = qg1;
                            jSONObject6222 = jSONObject9;
                            sg14222 = obj;
                            i12222 = i19;
                            enumC7579tT3222 = enumC7579tT2;
                            c3283cI13 = c3283cI12;
                            str8 = str22;
                            list3 = list2;
                            str9 = str5;
                            c3534dI13 = c3534dI17;
                            str10 = str20;
                            c0157Bm24 = c0157Bm23;
                            str11 = str21;
                            ug16 = ug14;
                            ug17 = ug12;
                            i11222 = i16;
                            if (!it.hasNext()) {
                            }
                        }
                    }
                }
                String str35 = (String) obj2;
                c3283cI12 = c3283cI1;
                C3534dI1 c3534dI18 = c3534dI1;
                StringBuilder o = AbstractC8195vw.o("Tum Maya ho, Boss ki personal AI (phone pe chal rahi ho). Ye command Boss ke DOOSRE device (PC) se relay pe aayi hai. Isme agar koi KAAM hai — app kholo, WhatsApp/message bhejo, call, kuch search, device control, etc. — to apne TOOLS use karke woh kaam ASLI me karo, phir 1-2 line short ", str35, " me confirm karo. Sirf sawaal/jaankari maangi ho to seedha short ", str35, " jawab do (tool ki zaroorat na ho to mat chalao). Tool naam ya JSON mat likho — bas kaam karke natural confirm do.\n\n[MEMORY]\n");
                o.append(y);
                String sb2 = o.toString();
                List list8 = C0157Bm2.n;
                f = c0157Bm22.f(false, false);
                if (f.length() != 0) {
                    return null;
                }
                JSONObject put2 = new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", sb2)));
                JSONArray put3 = new JSONArray().put(new JSONObject().put("function_declarations", f));
                JSONArray put4 = new JSONArray().put(AbstractC8195vw.q("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", str3))));
                ?? obj4 = new Object();
                obj4.N = "";
                ?? obj5 = new Object();
                obj5.N = "";
                ?? obj6 = new Object();
                obj6.N = true;
                ug12 = obj5;
                str4 = "message";
                obj = new Object();
                i2 = 5;
                i3 = 0;
                qg1 = obj6;
                list2 = list;
                str5 = str2;
                ug13 = obj4;
                c0157Bm23 = c0157Bm22;
                jSONArray = put3;
                ug14 = ug1;
                c3534dI12 = c3534dI18;
                jSONArray2 = put4;
                jSONObject = put2;
                if (i3 < i2) {
                }
            }
        }
        c3283cI1 = new C3283cI1(this, cs);
        Object obj22 = c3283cI1.h0;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i = c3283cI1.j0;
        String str182 = "success";
        String str192 = "name";
        String str202 = "role";
        String str212 = "text";
        String str222 = "parts";
        if (i != 0) {
        }
        String str352 = (String) obj22;
        c3283cI12 = c3283cI1;
        C3534dI1 c3534dI182 = c3534dI1;
        StringBuilder o2 = AbstractC8195vw.o("Tum Maya ho, Boss ki personal AI (phone pe chal rahi ho). Ye command Boss ke DOOSRE device (PC) se relay pe aayi hai. Isme agar koi KAAM hai — app kholo, WhatsApp/message bhejo, call, kuch search, device control, etc. — to apne TOOLS use karke woh kaam ASLI me karo, phir 1-2 line short ", str352, " me confirm karo. Sirf sawaal/jaankari maangi ho to seedha short ", str352, " jawab do (tool ki zaroorat na ho to mat chalao). Tool naam ya JSON mat likho — bas kaam karke natural confirm do.\n\n[MEMORY]\n");
        o2.append(y);
        String sb22 = o2.toString();
        List list82 = C0157Bm2.n;
        f = c0157Bm22.f(false, false);
        if (f.length() != 0) {
        }
    }

    public final JSONObject c(String str, String str2) {
        Object rk1;
        Object rk12;
        Object rk13;
        String str3;
        AbstractC4100fY2 abstractC4100fY2 = this.B;
        C0918Iv c0918Iv = abstractC4100fY2 instanceof C0918Iv ? (C0918Iv) abstractC4100fY2 : null;
        C6192nv c6192nv = c0918Iv != null ? c0918Iv.d : null;
        try {
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.O;
            if (interfaceC0543Ff0 != null) {
                if (c6192nv != null && (str3 = c6192nv.b) != null) {
                    if (str3.length() > 0) {
                        rk1 = (String) interfaceC0543Ff0.l(str3);
                    }
                }
                str3 = null;
                rk1 = (String) interfaceC0543Ff0.l(str3);
            } else {
                rk1 = null;
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str4 = (String) rk1;
        if (str4 == null) {
            str4 = "";
        }
        try {
            InterfaceC0959Jf0 interfaceC0959Jf0 = this.P;
            if (interfaceC0959Jf0 != null) {
                String str5 = c6192nv != null ? c6192nv.c : null;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = c6192nv != null ? c6192nv.b : null;
                if (str6 == null) {
                    str6 = "";
                }
                rk12 = (String) interfaceC0959Jf0.j(str5, str6);
            } else {
                rk12 = null;
            }
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            rk12 = null;
        }
        String str7 = (String) rk12;
        JSONObject put = AbstractC8195vw.A("mode", str, "call_id", str2).put("voice", str4).put("speaker", str7 != null ? str7 : "");
        try {
            InterfaceC0439Ef0 interfaceC0439Ef0 = this.Q;
            rk13 = interfaceC0439Ef0 != null ? (String) interfaceC0439Ef0.a() : null;
        } catch (Throwable th3) {
            rk13 = new RK1(th3);
        }
        String str8 = (String) (rk13 instanceof RK1 ? null : rk13);
        if (str8 == null) {
            str8 = "live";
        }
        return put.put("brain", str8).put("proto", 2).put("hb_sec", 5);
    }

    public final C1229Lv d(AbstractC3599dY2 abstractC3599dY2) {
        C1229Lv c1229Lv;
        C1229Lv c1229Lv2;
        C1229Lv c1229Lv3;
        C1229Lv c1229Lv4;
        C1229Lv c1229Lv5;
        C1229Lv c1229Lv6;
        Object rk1;
        AbstractC4100fY2 abstractC4100fY2 = this.B;
        long currentTimeMillis = System.currentTimeMillis();
        C8429ws c8429ws = C8429ws.U;
        boolean z = abstractC3599dY2 instanceof C5191jv;
        C1022Jv c1022Jv = C1022Jv.a;
        if (z) {
            C5191jv c5191jv = (C5191jv) abstractC3599dY2;
            if (TX2.b(abstractC4100fY2, c1022Jv)) {
                String str = (String) c8429ws.a();
                String str2 = c5191jv.a;
                String str3 = c5191jv.b;
                C1126Kv c1126Kv = new C1126Kv(str, str2, str3, currentTimeMillis, currentTimeMillis, false, 0);
                C2936av c2936av = new C2936av(null, str3, str, str2);
                StringBuilder o = AbstractC8195vw.o("call start to=", str3, " mode=", str2, " id=");
                o.append(str);
                c1229Lv5 = new C1229Lv(c1126Kv, TK.m(c2936av, new C3187bv(o.toString())), B92.N);
                c1229Lv4 = c1229Lv5;
            } else {
                boolean z2 = abstractC4100fY2 instanceof C1126Kv;
                B92 b92 = B92.Q;
                B92 b922 = B92.O;
                String str4 = c5191jv.a;
                if (z2) {
                    StringBuilder sb = new StringBuilder("call start refused: already ringing (");
                    String str5 = ((C1126Kv) abstractC4100fY2).b;
                    List singletonList = Collections.singletonList(new C3187bv(AbstractC6454oy.g(sb, str5, ")")));
                    if (TX2.b(str5, str4)) {
                        b92 = b922;
                    }
                    c1229Lv = new C1229Lv(abstractC4100fY2, singletonList, b92);
                    c1229Lv4 = c1229Lv;
                } else {
                    if (!(abstractC4100fY2 instanceof C0918Iv)) {
                        throw new RuntimeException();
                    }
                    C0918Iv c0918Iv = (C0918Iv) abstractC4100fY2;
                    String str6 = c0918Iv.b;
                    if (TX2.b(str6, str4) || TX2.b(c0918Iv.k, str4)) {
                        c1229Lv4 = new C1229Lv(abstractC4100fY2, Collections.singletonList(new C3187bv(AbstractC1815Rl1.g("call start refused: ", str6, " already up"))), b922);
                    } else if (TX2.b(str6, "call") && TX2.b(str4, "duet")) {
                        C0918Iv b = C0918Iv.b(c0918Iv, null, false, null, 0L, false, false, 0, 0L, "duet", 1023);
                        Object obj = c0918Iv.d.a;
                        String str7 = c5191jv.b;
                        String str8 = c0918Iv.a;
                        c1229Lv4 = new C1229Lv(b, TK.m(new C2936av(obj, str7, str8, "duet"), new C3187bv("call upgrade to duet id=".concat(str8))), B92.P);
                    } else {
                        c1229Lv4 = new C1229Lv(abstractC4100fY2, Collections.singletonList(new C3187bv(AbstractC3830eU.k("call start refused: ", str6, " up, asked ", str4))), b92);
                    }
                }
            }
        } else if (abstractC3599dY2 instanceof C4189fv) {
            C4189fv c4189fv = (C4189fv) abstractC3599dY2;
            if (TX2.b(abstractC4100fY2, c1022Jv)) {
                c1229Lv = new C1229Lv(abstractC4100fY2, (List) null, 6);
                c1229Lv4 = c1229Lv;
            } else {
                boolean z3 = abstractC4100fY2 instanceof C1126Kv;
                String str9 = c4189fv.a;
                if (z3) {
                    C1126Kv c1126Kv2 = (C1126Kv) abstractC4100fY2;
                    c1229Lv2 = new C1229Lv(c1022Jv, TK.m(new C2577Yu(null, c1126Kv2.c, c1126Kv2.a, str9), new C3187bv("call ended here while ringing reason=".concat(str9)), new C2369Wu("ended", str9)), 4);
                    c1229Lv4 = c1229Lv2;
                } else {
                    if (!(abstractC4100fY2 instanceof C0918Iv)) {
                        throw new RuntimeException();
                    }
                    C0918Iv c0918Iv2 = (C0918Iv) abstractC4100fY2;
                    c1229Lv3 = new C1229Lv(c1022Jv, TK.m(new C2577Yu(c0918Iv2.d.a, "pc", c0918Iv2.a, str9), new C3187bv(AbstractC3830eU.k("call ended here role=", c0918Iv2.c(), " reason=", str9)), new C2369Wu("ended", str9)), 4);
                    c1229Lv4 = c1229Lv3;
                }
            }
        } else {
            if (abstractC3599dY2 instanceof C4691hv) {
                C4691hv c4691hv = (C4691hv) abstractC3599dY2;
                String str10 = TX2.b(c4691hv.c, "duet") ? "duet" : "call";
                boolean z4 = TX2.b(abstractC4100fY2, c1022Jv) ? true : abstractC4100fY2 instanceof C1126Kv;
                Object obj2 = c4691hv.a;
                if (z4) {
                    C0918Iv a = AbstractC3849eY2.a(c4691hv, currentTimeMillis, c8429ws);
                    String str11 = a.a;
                    C2473Xu c2473Xu = new C2473Xu(obj2, str11, str10);
                    String c = a.c();
                    int i = c4691hv.d.e;
                    StringBuilder o2 = AbstractC8195vw.o("call invite-in mode=", str10, " -> role=", c, " id=");
                    o2.append(str11);
                    o2.append(" proto=");
                    o2.append(i);
                    c1229Lv4 = new C1229Lv(a, TK.m(c2473Xu, new C3187bv(o2.toString()), new C2369Wu(str10.equals("duet") ? "connected" : "incoming")), 4);
                } else {
                    if (!(abstractC4100fY2 instanceof C0918Iv)) {
                        throw new RuntimeException();
                    }
                    C0918Iv c0918Iv3 = (C0918Iv) abstractC4100fY2;
                    C6192nv c6192nv = c0918Iv3.d;
                    Object obj3 = c6192nv.a;
                    String str12 = c4691hv.b;
                    if (obj3 == null || obj2 == null || obj2.equals(obj3)) {
                        int length = str12.length();
                        String str13 = c0918Iv3.a;
                        if ((length != 0 || c6192nv.b()) && !str12.equals(str13)) {
                            C0918Iv a2 = AbstractC3849eY2.a(c4691hv, currentTimeMillis, c8429ws);
                            String str14 = a2.a;
                            C2473Xu c2473Xu2 = new C2473Xu(obj2, str14, str10);
                            String c2 = a2.c();
                            StringBuilder o3 = AbstractC8195vw.o("call superseded ", str13, " -> ", str14, " role=");
                            o3.append(c2);
                            c1229Lv3 = new C1229Lv(a2, TK.m(c2473Xu2, new C3187bv(o3.toString()), new C2369Wu(str10.equals("duet") ? "connected" : "incoming")), 4);
                            c1229Lv4 = c1229Lv3;
                        } else if (str10.equals(c0918Iv3.b)) {
                            c1229Lv = new C1229Lv(C0918Iv.b(c0918Iv3, null, false, null, currentTimeMillis, false, false, 0, 0L, null, 2015), Collections.singletonList(new C2473Xu(obj2, str13, str10)), 4);
                        } else {
                            C0918Iv b2 = C0918Iv.b(c0918Iv3, str10, false, null, currentTimeMillis, false, false, 0, 0L, null, 985);
                            c1229Lv4 = new C1229Lv(b2, TK.m(new C2473Xu(obj2, str13, str10), new C3187bv(AbstractC3830eU.k("call role change -> ", b2.c(), " id=", str13)), new C2369Wu("role_changed")), 4);
                        }
                    } else {
                        c1229Lv = new C1229Lv(abstractC4100fY2, TK.m(new C2577Yu(obj2, "pc", str12, "busy"), new C3187bv("call invite-in from another device: busy")), 4);
                    }
                    c1229Lv4 = c1229Lv;
                }
            } else {
                if (abstractC3599dY2 instanceof C3687dv) {
                    C3687dv c3687dv = (C3687dv) abstractC3599dY2;
                    boolean b3 = TX2.b(abstractC4100fY2, c1022Jv);
                    String str15 = c3687dv.b;
                    Object obj4 = c3687dv.a;
                    if (b3) {
                        c1229Lv6 = new C1229Lv(abstractC4100fY2, TK.m(new C2577Yu(obj4, "pc", str15, "no_answer"), new C3187bv("call late accept id=" + ((Object) (str15.length() != 0 ? str15 : "-")) + ": ended")), 4);
                    } else {
                        boolean z5 = abstractC4100fY2 instanceof C1126Kv;
                        C6192nv c6192nv2 = c3687dv.d;
                        if (z5) {
                            if (str15.length() != 0) {
                                C1126Kv c1126Kv3 = (C1126Kv) abstractC4100fY2;
                                if (!str15.equals(c1126Kv3.a)) {
                                    C2577Yu c2577Yu = new C2577Yu(obj4, "pc", str15, "superseded");
                                    StringBuilder g = AbstractC8232w42.g("call stale accept id=", str15, " while ringing ");
                                    g.append(c1126Kv3.a);
                                    c1229Lv = new C1229Lv(abstractC4100fY2, TK.m(c2577Yu, new C3187bv(g.toString())), 4);
                                }
                            }
                            C1126Kv c1126Kv4 = (C1126Kv) abstractC4100fY2;
                            C6192nv a3 = C6192nv.a(c3687dv.d, c3687dv.a, null, null, null, 0, 0, false, 126);
                            String str16 = c1126Kv4.a;
                            C0918Iv c0918Iv4 = new C0918Iv(str16, c1126Kv4.b, true, a3, currentTimeMillis, currentTimeMillis);
                            String c3 = c0918Iv4.c();
                            String str17 = c6192nv2.b;
                            if (str17.length() == 0) {
                                str17 = "?";
                            }
                            StringBuilder o4 = AbstractC8195vw.o("call accepted role=", c3, " id=", str16, " peerVoice=");
                            o4.append((Object) str17);
                            o4.append(" proto=");
                            o4.append(c6192nv2.e);
                            c1229Lv6 = new C1229Lv(c0918Iv4, TK.m(new C3187bv(o4.toString()), new C2369Wu("connected")), 4);
                        } else {
                            if (!(abstractC4100fY2 instanceof C0918Iv)) {
                                throw new RuntimeException();
                            }
                            if (AbstractC3849eY2.b(abstractC4100fY2, obj4, str15)) {
                                C0918Iv c0918Iv5 = (C0918Iv) abstractC4100fY2;
                                String str18 = c0918Iv5.k;
                                if (str18 == null || !TX2.b(c3687dv.c, str18)) {
                                    c1229Lv = new C1229Lv(C0918Iv.b(c0918Iv5, null, false, null, currentTimeMillis, false, false, 0, 0L, null, 2015), (List) null, 6);
                                } else {
                                    String str19 = c6192nv2.b;
                                    int length2 = str19.length();
                                    C6192nv c6192nv3 = c0918Iv5.d;
                                    if (length2 == 0) {
                                        str19 = c6192nv3.b;
                                    }
                                    String str20 = str19;
                                    String str21 = c6192nv2.c;
                                    if (str21.length() == 0) {
                                        str21 = c6192nv3.c;
                                    }
                                    String str22 = str21;
                                    String str23 = c6192nv2.d;
                                    if (str23.length() == 0) {
                                        str23 = c6192nv3.d;
                                    }
                                    String str24 = str23;
                                    int max = Math.max(c6192nv3.e, c6192nv2.e);
                                    int i2 = c6192nv2.f;
                                    if (i2 <= 0) {
                                        i2 = c6192nv3.f;
                                    }
                                    C0918Iv b4 = C0918Iv.b(c0918Iv5, c0918Iv5.k, true, C6192nv.a(c6192nv3, null, str20, str22, str24, max, i2, c6192nv3.g || c6192nv2.g, 1), currentTimeMillis, false, false, 0, 0L, null, 977);
                                    StringBuilder g2 = AbstractC8232w42.g("call role change -> ", b4.c(), " id=");
                                    g2.append(b4.a);
                                    c1229Lv5 = new C1229Lv(b4, TK.m(new C3187bv(g2.toString()), new C2369Wu("role_changed")), 4);
                                    c1229Lv4 = c1229Lv5;
                                }
                            } else {
                                if (str15.length() > 0) {
                                    C0918Iv c0918Iv6 = (C0918Iv) abstractC4100fY2;
                                    if (!str15.equals(c0918Iv6.a)) {
                                        C2577Yu c2577Yu2 = new C2577Yu(obj4, "pc", str15, "superseded");
                                        StringBuilder g3 = AbstractC8232w42.g("call stale accept id=", str15, " during ");
                                        g3.append(c0918Iv6.a);
                                        c1229Lv3 = new C1229Lv(abstractC4100fY2, TK.m(c2577Yu2, new C3187bv(g3.toString())), 4);
                                        c1229Lv4 = c1229Lv3;
                                    }
                                }
                                c1229Lv = new C1229Lv(abstractC4100fY2, (List) null, 6);
                            }
                        }
                        c1229Lv4 = c1229Lv;
                    }
                    c1229Lv4 = c1229Lv6;
                } else if (abstractC3599dY2 instanceof C5692lv) {
                    C5692lv c5692lv = (C5692lv) abstractC3599dY2;
                    C1126Kv c1126Kv5 = abstractC4100fY2 instanceof C1126Kv ? (C1126Kv) abstractC4100fY2 : null;
                    if (c1126Kv5 == null) {
                        c1229Lv = new C1229Lv(abstractC4100fY2, (List) null, 6);
                    } else if (c5692lv.a.length() <= 0 || TX2.b(c5692lv.a, c1126Kv5.a)) {
                        int i3 = c5692lv.b;
                        if (i3 <= 0) {
                            i3 = 45;
                        }
                        c1229Lv3 = new C1229Lv(C1126Kv.b(c1126Kv5, 0L, true, i3, 31), TK.m(new C3187bv(AbstractC5894mj.i("call peer is starting Maya eta=", i3, "s")), new C2369Wu("waiting")), 4);
                        c1229Lv4 = c1229Lv3;
                    } else {
                        c1229Lv = new C1229Lv(abstractC4100fY2, (List) null, 6);
                    }
                    c1229Lv4 = c1229Lv;
                } else if (abstractC3599dY2 instanceof C3938ev) {
                    C3938ev c3938ev = (C3938ev) abstractC3599dY2;
                    String str25 = c3938ev.c;
                    if (str25.length() == 0) {
                        str25 = "hangup";
                    }
                    if (TX2.b(abstractC4100fY2, c1022Jv)) {
                        c1229Lv = new C1229Lv(abstractC4100fY2, (List) null, 6);
                    } else {
                        boolean z6 = abstractC4100fY2 instanceof C1126Kv;
                        String str26 = c3938ev.b;
                        if (z6) {
                            c1229Lv = (str26.length() == 0 || str26.equals(((C1126Kv) abstractC4100fY2).a)) ? new C1229Lv(c1022Jv, TK.m(new C3187bv("call refused by peer reason=".concat(str25)), new C2369Wu("ended", str25)), 4) : new C1229Lv(abstractC4100fY2, (List) null, 6);
                        } else {
                            if (!(abstractC4100fY2 instanceof C0918Iv)) {
                                throw new RuntimeException();
                            }
                            if (AbstractC3849eY2.b(abstractC4100fY2, c3938ev.a, str26)) {
                                c1229Lv = new C1229Lv(c1022Jv, TK.m(new C3187bv(AbstractC3830eU.k("call ended by peer role=", ((C0918Iv) abstractC4100fY2).c(), " reason=", str25)), new C2369Wu("ended", str25)), 4);
                            } else {
                                String str27 = str26.length() != 0 ? str26 : "-";
                                StringBuilder sb2 = new StringBuilder("call end ignored id=");
                                sb2.append((Object) str27);
                                sb2.append(" (current ");
                                c1229Lv3 = new C1229Lv(abstractC4100fY2, Collections.singletonList(new C3187bv(AbstractC6454oy.g(sb2, ((C0918Iv) abstractC4100fY2).a, ")"))), 4);
                                c1229Lv4 = c1229Lv3;
                            }
                        }
                    }
                    c1229Lv4 = c1229Lv;
                } else {
                    if (abstractC3599dY2 instanceof C4440gv) {
                        C4440gv c4440gv = (C4440gv) abstractC3599dY2;
                        if (AbstractC3849eY2.b(abstractC4100fY2, c4440gv.a, c4440gv.b)) {
                            C0918Iv c0918Iv7 = (C0918Iv) abstractC4100fY2;
                            boolean z7 = c0918Iv7.h;
                            boolean z8 = z7 || c4440gv.d;
                            C0918Iv b5 = C0918Iv.b(c0918Iv7, null, false, null, currentTimeMillis, c4440gv.c, z8, 0, 0L, null, 1823);
                            ArrayList arrayList = new ArrayList();
                            if (z8 && !z7) {
                                arrayList.add(new C3187bv("call peer says same room"));
                                arrayList.add(new C2369Wu("same_room"));
                            }
                            boolean z9 = c0918Iv7.g;
                            boolean z10 = c4440gv.c;
                            if (z10 != z9) {
                                arrayList.add(new C3187bv("call peer ".concat(z10 ? "muted" : "unmuted")));
                            }
                            c1229Lv = new C1229Lv(b5, arrayList, 4);
                        } else {
                            c1229Lv = new C1229Lv(abstractC4100fY2, (List) null, 6);
                        }
                    } else if (abstractC3599dY2 instanceof C4940iv) {
                        C4940iv c4940iv = (C4940iv) abstractC3599dY2;
                        if (AbstractC3849eY2.b(abstractC4100fY2, c4940iv.a, c4940iv.b)) {
                            c1229Lv = new C1229Lv(C0918Iv.b((C0918Iv) abstractC4100fY2, null, false, null, currentTimeMillis, false, false, 0, 0L, null, 2015), (List) null, 6);
                        } else {
                            c1229Lv4 = new C1229Lv(abstractC4100fY2, (List) null, 6);
                        }
                    } else {
                        if (!abstractC3599dY2.equals(C5442kv.a)) {
                            throw new RuntimeException();
                        }
                        if (TX2.b(abstractC4100fY2, c1022Jv)) {
                            c1229Lv = new C1229Lv(abstractC4100fY2, (List) null, 6);
                        } else if (abstractC4100fY2 instanceof C1126Kv) {
                            C1126Kv c1126Kv6 = (C1126Kv) abstractC4100fY2;
                            long l = c1126Kv6.f ? (BU2.l(c1126Kv6.g, 10, 180) * 1000) + 25000 : 25000L;
                            long j = currentTimeMillis - c1126Kv6.d;
                            String str28 = c1126Kv6.a;
                            String str29 = c1126Kv6.c;
                            if (j > l) {
                                c1229Lv2 = new C1229Lv(c1022Jv, TK.m(new C2577Yu(null, str29, str28, "no_answer"), new C3187bv(YK1.c(AbstractC8232w42.f(l, "call never answered after ", "ms (waiting="), c1126Kv6.f, ")")), new C2369Wu("ended", "no_answer")), 4);
                                c1229Lv4 = c1229Lv2;
                            } else if (currentTimeMillis - c1126Kv6.e >= 5000) {
                                c1229Lv3 = new C1229Lv(C1126Kv.b(c1126Kv6, currentTimeMillis, false, 0, 111), Collections.singletonList(new C2936av(null, str29, str28, c1126Kv6.b)), 4);
                                c1229Lv4 = c1229Lv3;
                            } else {
                                c1229Lv = new C1229Lv(abstractC4100fY2, (List) null, 6);
                            }
                        } else {
                            if (!(abstractC4100fY2 instanceof C0918Iv)) {
                                throw new RuntimeException();
                            }
                            C0918Iv c0918Iv8 = (C0918Iv) abstractC4100fY2;
                            C6192nv c6192nv4 = c0918Iv8.d;
                            long max2 = Math.max(20000L, BU2.l(c6192nv4.f, 0, 30) * 4000);
                            if (c6192nv4.b()) {
                                long j2 = currentTimeMillis - c0918Iv8.f;
                                String str30 = c0918Iv8.a;
                                Object obj5 = c6192nv4.a;
                                if (j2 > max2) {
                                    c1229Lv = new C1229Lv(c1022Jv, TK.m(new C2577Yu(obj5, "pc", str30, "peer_silent"), new C3187bv(AbstractC1815Rl1.f(j2, "call peer silent ", "ms: ended")), new C2369Wu("ended", "peer_silent")), 4);
                                } else if (currentTimeMillis - c0918Iv8.j >= 5000) {
                                    int i4 = c0918Iv8.i + 1;
                                    c1229Lv2 = new C1229Lv(C0918Iv.b(c0918Iv8, null, false, null, 0L, false, false, i4, currentTimeMillis, null, 1279), Collections.singletonList(new C2681Zu(str30, i4, obj5)), 4);
                                    c1229Lv4 = c1229Lv2;
                                } else {
                                    c1229Lv = new C1229Lv(abstractC4100fY2, (List) null, 6);
                                }
                            } else {
                                c1229Lv = new C1229Lv(abstractC4100fY2, (List) null, 6);
                            }
                        }
                    }
                    c1229Lv4 = c1229Lv;
                }
            }
        }
        this.B = c1229Lv4.a;
        if ((abstractC4100fY2 instanceof C1022Jv) && !(c1229Lv4.a instanceof C1022Jv)) {
            F82 f82 = this.C;
            if (f82 != null) {
                f82.g(null);
            }
            this.C = KX2.d(this.A, null, 0, new C3033bI1(this, null), 3);
        }
        for (AbstractC3437cv abstractC3437cv : c1229Lv4.b) {
            try {
                i(abstractC3437cv);
                rk1 = C0589Fq2.a;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Throwable a4 = SK1.a(rk1);
            if (a4 != null) {
                L("call effect failed " + abstractC3437cv.getClass().getSimpleName() + ": " + a4.getClass().getSimpleName());
            }
        }
        return c1229Lv4;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, String str2, long j, CS cs) {
        CH1 ch1;
        int i;
        String uuid;
        Object e;
        C3534dI1 c3534dI1;
        JSONObject jSONObject;
        String str3;
        String str4;
        if (cs instanceof CH1) {
            ch1 = (CH1) cs;
            int i2 = ch1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ch1.V = i2 - Integer.MIN_VALUE;
                Object obj = ch1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ch1.V;
                if (i != 0) {
                    LX2.c(obj);
                    if (this.g == null) {
                        return new C2251Vq1("PC abhi connected nahi hai (relay offline).");
                    }
                    uuid = UUID.randomUUID().toString();
                    NL a = AbstractC6717q03.a();
                    this.s.put(uuid, a);
                    if (!C(new JSONObject().put("to_platform", str2).put("type", "task.command").put("payload", AbstractC8195vw.A("text", str, "req_id", uuid).put("jobs", 1)))) {
                        this.s.remove(uuid);
                        return new C2251Vq1("Message bhej nahi paya (relay offline).");
                    }
                    DH1 dh1 = new DH1(a, null);
                    ch1.Q = this;
                    ch1.R = str;
                    ch1.S = uuid;
                    ch1.V = 1;
                    e = AbstractC6067nP2.e(j, dh1, ch1);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3534dI1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str4 = ch1.S;
                        str3 = ch1.R;
                        c3534dI1 = ch1.Q;
                        try {
                            LX2.c(obj);
                        } catch (Throwable unused) {
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        Set entrySet = c3534dI1.t.entrySet();
                        final C0938Ja c0938Ja = new C0938Ja(13, currentTimeMillis);
                        entrySet.removeIf(new Predicate() { // from class: vH1
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj2) {
                                return ((Boolean) c0938Ja.l(obj2)).booleanValue();
                            }
                        });
                        c3534dI1.t.put(str4, new C1727Qp1(str3, new Long(currentTimeMillis)));
                        return new Object();
                    }
                    String str5 = ch1.S;
                    String str6 = ch1.R;
                    c3534dI1 = ch1.Q;
                    LX2.c(obj);
                    uuid = str5;
                    str = str6;
                    e = obj;
                }
                jSONObject = (JSONObject) e;
                if (jSONObject == null) {
                    ch1.Q = null;
                    ch1.R = null;
                    ch1.S = null;
                    ch1.V = 3;
                    obj = c3534dI1.H(str, jSONObject, ch1);
                    return obj == enumC7579tT ? enumC7579tT : obj;
                }
                c3534dI1.s.remove(uuid);
                try {
                    C5682ls1 s = c3534dI1.s();
                    ch1.Q = c3534dI1;
                    ch1.R = str;
                    ch1.S = uuid;
                    ch1.V = 2;
                    if (s.c(uuid, ch1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } catch (Throwable unused2) {
                }
                str3 = str;
                str4 = uuid;
                long currentTimeMillis2 = System.currentTimeMillis();
                Set entrySet2 = c3534dI1.t.entrySet();
                final C0938Ja c0938Ja2 = new C0938Ja(13, currentTimeMillis2);
                entrySet2.removeIf(new Predicate() { // from class: vH1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return ((Boolean) c0938Ja2.l(obj2)).booleanValue();
                    }
                });
                c3534dI1.t.put(str4, new C1727Qp1(str3, new Long(currentTimeMillis2)));
                return new Object();
            }
        }
        ch1 = new CH1(this, cs);
        Object obj2 = ch1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ch1.V;
        if (i != 0) {
        }
        jSONObject = (JSONObject) e;
        if (jSONObject == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0121 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, String str2, long j, CS cs) {
        EH1 eh1;
        int i;
        String str3;
        long j2;
        C3534dI1 c3534dI1;
        C3677ds1 c3677ds1;
        String str4;
        C3534dI1 c3534dI12;
        ML ml;
        String str5 = str;
        if (cs instanceof EH1) {
            eh1 = (EH1) cs;
            int i2 = eh1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eh1.W = i2 - Integer.MIN_VALUE;
                EH1 eh12 = eh1;
                Object obj = eh12.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = eh12.W;
                if (i != 0) {
                    LX2.c(obj);
                    C5682ls1 s = s();
                    eh12.Q = this;
                    eh12.R = str5;
                    eh12.S = str2;
                    eh12.T = j;
                    eh12.W = 1;
                    s.getClass();
                    obj = s.b(new C4909in(str5, 15), eh12);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str3 = str2;
                    j2 = j;
                    c3534dI1 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ml = (ML) eh12.S;
                        str4 = eh12.R;
                        c3534dI12 = eh12.Q;
                        try {
                            LX2.c(obj);
                            AbstractC2355Wq1 abstractC2355Wq1 = (AbstractC2355Wq1) obj;
                            ((NL) ml).h0(abstractC2355Wq1);
                            return abstractC2355Wq1;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                ((NL) ml).t0(th);
                                throw th;
                            } finally {
                                if (str4.length() > 0) {
                                    c3534dI12.u.remove(str4, ml);
                                }
                            }
                        }
                    }
                    long j3 = eh12.T;
                    String str6 = (String) eh12.S;
                    String str7 = eh12.R;
                    C3534dI1 c3534dI13 = eh12.Q;
                    LX2.c(obj);
                    j2 = j3;
                    c3534dI1 = c3534dI13;
                    str3 = str6;
                    str5 = str7;
                }
                c3677ds1 = (C3677ds1) obj;
                if (c3677ds1 == null) {
                    return new C1939Sq1(c3677ds1);
                }
                StringBuilder sb = new StringBuilder(str5.length());
                String lowerCase = str5.toLowerCase(Locale.ROOT);
                int length = lowerCase.length();
                boolean z = false;
                for (int i3 = 0; i3 < length; i3++) {
                    char charAt = lowerCase.charAt(i3);
                    if (Character.isLetterOrDigit(charAt)) {
                        if (z && sb.length() > 0) {
                            sb.append(' ');
                        }
                        sb.append(charAt);
                        z = false;
                    } else {
                        z = true;
                    }
                }
                String sb2 = sb.toString();
                NL a = AbstractC6717q03.a();
                ML ml2 = sb2.length() == 0 ? null : (ML) c3534dI1.u.putIfAbsent(sb2, a);
                if (ml2 != null) {
                    eh12.Q = null;
                    eh12.R = null;
                    eh12.S = null;
                    eh12.W = 2;
                    obj = ((NL) ml2).x(eh12);
                    return obj == enumC7579tT ? enumC7579tT : obj;
                }
                try {
                    eh12.Q = c3534dI1;
                    eh12.R = sb2;
                    eh12.S = a;
                    eh12.W = 3;
                    Object e = c3534dI1.e(str5, str3, j2, eh12);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str4 = sb2;
                    c3534dI12 = c3534dI1;
                    ml = a;
                    obj = e;
                    AbstractC2355Wq1 abstractC2355Wq12 = (AbstractC2355Wq1) obj;
                    ((NL) ml).h0(abstractC2355Wq12);
                    return abstractC2355Wq12;
                } catch (Throwable th2) {
                    th = th2;
                    str4 = sb2;
                    c3534dI12 = c3534dI1;
                    ml = a;
                    ((NL) ml).t0(th);
                    throw th;
                }
            }
        }
        eh1 = new EH1(this, cs);
        EH1 eh122 = eh1;
        Object obj2 = eh122.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = eh122.W;
        if (i != 0) {
        }
        c3677ds1 = (C3677ds1) obj2;
        if (c3677ds1 == null) {
        }
    }

    public final C0157Bm2 g() {
        Context context = this.a;
        LL0 ll0 = new LL0(context);
        C7939uu1 c7939uu1 = new C7939uu1(context);
        C5269kD2 c5269kD2 = new C5269kD2(context, null);
        YG2 yg2 = new YG2(context);
        AX ax = new AX(context, null);
        C0448Eh1 c0448Eh1 = new C0448Eh1(context);
        P42 p42 = new P42(context, 4);
        P42 p422 = new P42(context, 5);
        C8841yW c8841yW = new C8841yW(context, 5);
        P42 p423 = new P42(context, 1);
        C2676Zs2 c2676Zs2 = new C2676Zs2(context);
        P42 p424 = new P42(context, 10);
        HashMap hashMap = YQ1.b;
        InterfaceC6659pm2[] interfaceC6659pm2Arr = {c7939uu1, c5269kD2, yg2, ax, c0448Eh1, p42, p422, c8841yW, p423, c2676Zs2, p424, new JB2(context, C5435kt0.n("", "", "", "auto")), new C5494l71(context), new C5372kd1(context), new P42(context, 9), new C3725e32(context), new C8841yW(context, 2), new C6069nQ0(this.c, context, (InterfaceC1063Kf0) null), ll0, new LA2(ll0)};
        CS cs = null;
        return new C0157Bm2(TK.m(interfaceC6659pm2Arr), new YE(this, cs, 5), new WB0(this, cs, 3), null, C5253k92.c0, C3893ej2.f0, C3893ej2.g0);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:(1:(1:(3:13|(1:15)|(2:17|18)(1:(2:25|26)(2:23|24)))(2:27|28))(4:29|30|31|32))(3:34|35|(6:37|38|(1:40)|30|31|32)(8:41|(1:43)|44|(2:53|(4:55|47|(1:49)|(1:51)(3:52|(0)|(0)(0))))|46|47|(0)|(0)(0))))(1:56))(3:73|(2:75|(1:77))(1:79)|78)|57|(2:59|60)(4:61|(1:63)(1:72)|64|(2:66|67)(2:68|(1:70)(3:71|35|(0)(0))))))|81|6|7|(0)(0)|57|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, long j, CS cs) {
        FH1 fh1;
        int i;
        long j2;
        C3534dI1 c3534dI1;
        long j3;
        CB2 cb2;
        C3534dI1 c3534dI12;
        String str2;
        String str3;
        JSONObject jSONObject;
        C2078Tz0 c2078Tz0;
        Object b;
        String str4;
        String str5 = str;
        if (cs instanceof FH1) {
            fh1 = (FH1) cs;
            int i2 = fh1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fh1.W = i2 - Integer.MIN_VALUE;
                Object obj = fh1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = fh1.W;
                if (i != 0) {
                    LX2.c(obj);
                    if (str5 != null) {
                        C5682ls1 s = s();
                        fh1.Q = this;
                        fh1.R = str5;
                        j2 = j;
                        fh1.T = j2;
                        fh1.W = 1;
                        s.getClass();
                        if (s.b(new C4909in(str5, 17), fh1) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        j2 = j;
                    }
                    c3534dI1 = this;
                    j3 = j2;
                } else if (i == 1) {
                    j3 = fh1.T;
                    str5 = (String) fh1.R;
                    c3534dI1 = (C3534dI1) fh1.Q;
                    LX2.c(obj);
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            LX2.c(obj);
                            return C2922ar1.a;
                        }
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2078Tz0 = (C2078Tz0) fh1.R;
                        str4 = (String) fh1.Q;
                        LX2.c(obj);
                        EnumC5932ms1 c = c2078Tz0 != null ? AbstractC4072fR2.c(c2078Tz0.b) : null;
                        return c2078Tz0 != null ? new C2459Xq1(str4) : (c == null || c.O) ? new C2667Zq1(str4) : new C2563Yq1(str4);
                    }
                    str3 = fh1.S;
                    str2 = (String) fh1.R;
                    c3534dI12 = (C3534dI1) fh1.Q;
                    LX2.c(obj);
                    jSONObject = (JSONObject) obj;
                    if (jSONObject != null) {
                        c3534dI12.s.remove(str3);
                        KX2.d(c3534dI12.e, null, 0, new HH1(null, c3534dI12, str2), 3);
                        C5682ls1 s2 = c3534dI12.s();
                        fh1.Q = null;
                        fh1.R = null;
                        fh1.S = null;
                        fh1.W = 3;
                        if (s2.c(str3, fh1) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return C2922ar1.a;
                    }
                    String optString = jSONObject.isNull("text") ? "" : jSONObject.optString("text");
                    JSONObject optJSONObject = jSONObject.optJSONObject("job");
                    if (optJSONObject != null) {
                        String k = AbstractC8195vw.k("id", optJSONObject);
                        if (k.length() != 0) {
                            c2078Tz0 = new C2078Tz0(k, optJSONObject.optInt("steps", 0), AbstractC8195vw.k("state", optJSONObject));
                            C5682ls1 s3 = c3534dI12.s();
                            fh1.Q = optString;
                            fh1.R = c2078Tz0;
                            fh1.S = null;
                            fh1.W = 4;
                            s3.getClass();
                            b = s3.b(new C4681hs1(str2, c2078Tz0, optString), fh1);
                            if (b != enumC7579tT) {
                                b = C0589Fq2.a;
                            }
                            if (b != enumC7579tT) {
                                return enumC7579tT;
                            }
                            str4 = optString;
                            if (c2078Tz0 != null) {
                            }
                            if (c2078Tz0 != null) {
                            }
                        }
                    }
                    c2078Tz0 = null;
                    C5682ls1 s32 = c3534dI12.s();
                    fh1.Q = optString;
                    fh1.R = c2078Tz0;
                    fh1.S = null;
                    fh1.W = 4;
                    s32.getClass();
                    b = s32.b(new C4681hs1(str2, c2078Tz0, optString), fh1);
                    if (b != enumC7579tT) {
                    }
                    if (b != enumC7579tT) {
                    }
                }
                cb2 = c3534dI1.g;
                C2922ar1 c2922ar1 = C2922ar1.b;
                if (cb2 != null) {
                    KX2.d(c3534dI1.e, null, 0, new HH1(null, c3534dI1, str5), 3);
                    return c2922ar1;
                }
                String uuid = UUID.randomUUID().toString();
                NL a = AbstractC6717q03.a();
                c3534dI1.s.put(uuid, a);
                if (!c3534dI1.C(new JSONObject().put("to_platform", "pc").put("type", "task.cancel").put("payload", new JSONObject().put("job_id", str5 == null ? "" : str5).put("req_id", uuid)))) {
                    c3534dI1.s.remove(uuid);
                    KX2.d(c3534dI1.e, null, 0, new HH1(null, c3534dI1, str5), 3);
                    return c2922ar1;
                }
                GH1 gh1 = new GH1(a, null);
                fh1.Q = c3534dI1;
                fh1.R = str5;
                fh1.S = uuid;
                fh1.W = 2;
                Object e = AbstractC6067nP2.e(j3, gh1, fh1);
                if (e == enumC7579tT) {
                    return enumC7579tT;
                }
                c3534dI12 = c3534dI1;
                str2 = str5;
                str3 = uuid;
                obj = e;
                jSONObject = (JSONObject) obj;
                if (jSONObject != null) {
                }
            }
        }
        fh1 = new FH1(this, cs);
        Object obj2 = fh1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = fh1.W;
        if (i != 0) {
        }
        cb2 = c3534dI1.g;
        C2922ar1 c2922ar12 = C2922ar1.b;
        if (cb2 != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e1, code lost:
    
        if (r0.equals("incoming") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ed, code lost:
    
        r7.U = false;
        r7.V = false;
        r7.G = -1;
        r7.E.set(0);
        r7.F = 0;
        r7.D.set(0);
        r7.M = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ea, code lost:
    
        if (r0.equals("connected") == false) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(AbstractC3437cv abstractC3437cv) {
        if (abstractC3437cv instanceof C3187bv) {
            L(((C3187bv) abstractC3437cv).a);
            return;
        }
        if (abstractC3437cv instanceof C2936av) {
            C2936av c2936av = (C2936av) abstractC3437cv;
            JSONObject put = AbstractC8195vw.q("type", "voice.call.invite").put("payload", c(c2936av.d, c2936av.c));
            Object obj = c2936av.a;
            if (obj != null) {
                put.put("to_device", obj);
            } else {
                put.put("to_platform", c2936av.b);
            }
            C(put);
            return;
        }
        if (abstractC3437cv instanceof C2473Xu) {
            C2473Xu c2473Xu = (C2473Xu) abstractC3437cv;
            C(new JSONObject().put("to_device", c2473Xu.a).put("type", "voice.call.accept").put("payload", c(c2473Xu.c, c2473Xu.b)));
            return;
        }
        if (abstractC3437cv instanceof C2577Yu) {
            C2577Yu c2577Yu = (C2577Yu) abstractC3437cv;
            JSONObject put2 = AbstractC8195vw.q("type", "voice.call.end").put("payload", new JSONObject().put("call_id", c2577Yu.c).put("reason", c2577Yu.d));
            Object obj2 = c2577Yu.a;
            if (obj2 != null) {
                put2.put("to_device", obj2);
            } else {
                put2.put("to_platform", c2577Yu.b);
            }
            C(put2);
            return;
        }
        if (abstractC3437cv instanceof C2681Zu) {
            C2681Zu c2681Zu = (C2681Zu) abstractC3437cv;
            F(c2681Zu.a, c2681Zu.b);
            return;
        }
        if (abstractC3437cv instanceof C2369Wu) {
            C2369Wu c2369Wu = (C2369Wu) abstractC3437cv;
            String str = c2369Wu.a;
            int hashCode = str.hashCode();
            if (hashCode != -579210487) {
                if (hashCode != 92796966) {
                    if (hashCode == 96651962 && str.equals("ended")) {
                        this.J = c2369Wu.b;
                        this.S = false;
                        this.M = false;
                    }
                }
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.I;
            if (interfaceC0543Ff0 != null) {
                interfaceC0543Ff0.l(c2369Wu.a);
            }
        }
    }

    public final void j() {
        synchronized (this.o) {
            if (this.h && this.g == null) {
                String q = this.b.q();
                boolean z = true;
                if (q != null && this.b.i()) {
                    OJ1 oj1 = new OJ1();
                    oj1.f(q);
                    PJ1 a = oj1.a();
                    this.p++;
                    this.g = this.f.c(a, new BH1(this, this.p));
                    return;
                }
                InterfaceC1974Sz0 interfaceC1974Sz0 = this.q;
                if (interfaceC1974Sz0 == null || !interfaceC1974Sz0.c()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (this.l == 0 || elapsedRealtime - this.l > 600000) {
                        this.l = elapsedRealtime;
                        if (q == null) {
                            z = false;
                        }
                        L("idle: not linked (url=" + z + ") — retrying every 15s");
                    }
                    this.q = KX2.d(this.e, null, 0, new IH1(this, null), 3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008c -> B:21:0x004d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, JSONObject jSONObject, long j, CS cs) {
        JH1 jh1;
        int i;
        String str2;
        long j2;
        C3534dI1 c3534dI1;
        JH1 jh12;
        JSONObject jSONObject2;
        int i2;
        String str3;
        C3534dI1 c3534dI12;
        Iterator<String> keys;
        String optString;
        if (cs instanceof JH1) {
            jh1 = (JH1) cs;
            int i3 = jh1.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jh1.X = i3 - Integer.MIN_VALUE;
                Object obj = jh1.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = jh1.X;
                if (i != 0) {
                    LX2.c(obj);
                    if (this.g == null) {
                        if (this.h) {
                            this.i = 1000L;
                            j();
                        } else {
                            I();
                        }
                        j2 = j;
                        c3534dI1 = this;
                        i2 = 0;
                        jh12 = jh1;
                        str2 = str;
                        jSONObject2 = jSONObject;
                        if (c3534dI1.g == null) {
                        }
                        if (c3534dI1.g == null) {
                        }
                    } else {
                        str2 = str;
                        j2 = j;
                        c3534dI1 = this;
                        jh12 = jh1;
                        jSONObject2 = jSONObject;
                        if (c3534dI1.g == null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str3 = jh1.R;
                        c3534dI12 = jh1.Q;
                        LX2.c(obj);
                        JSONObject jSONObject3 = (JSONObject) obj;
                        optString = jSONObject3 != null ? jSONObject3.optString("text") : null;
                        if (optString == null) {
                            return optString;
                        }
                        c3534dI12.s.remove(str3);
                        return "PC ne time pe jawab nahi diya.";
                    }
                    int i4 = jh1.U;
                    long j3 = jh1.T;
                    JSONObject jSONObject4 = jh1.S;
                    String str4 = jh1.R;
                    c3534dI1 = jh1.Q;
                    LX2.c(obj);
                    str2 = str4;
                    long j4 = j3;
                    JH1 jh13 = jh1;
                    jSONObject2 = jSONObject4;
                    i2 = i4 + 150;
                    jh12 = jh13;
                    j2 = j4;
                    if (c3534dI1.g == null && i2 < 8000) {
                        jh12.Q = c3534dI1;
                        jh12.R = str2;
                        jh12.S = jSONObject2;
                        jh12.T = j2;
                        jh12.U = i2;
                        jh12.X = 1;
                        if (AbstractC4040fJ2.d(150L, jh12) != enumC7579tT) {
                            return enumC7579tT;
                        }
                        j4 = j2;
                        jh13 = jh12;
                        i4 = i2;
                        i2 = i4 + 150;
                        jh12 = jh13;
                        j2 = j4;
                        if (c3534dI1.g == null) {
                            jh12.Q = c3534dI1;
                            jh12.R = str2;
                            jh12.S = jSONObject2;
                            jh12.T = j2;
                            jh12.U = i2;
                            jh12.X = 1;
                            if (AbstractC4040fJ2.d(150L, jh12) != enumC7579tT) {
                            }
                        }
                    }
                    if (c3534dI1.g == null) {
                        return "PC se connection abhi live nahi hai.";
                    }
                    String uuid = UUID.randomUUID().toString();
                    NL a = AbstractC6717q03.a();
                    c3534dI1.s.put(uuid, a);
                    JSONObject put = new JSONObject().put("action", str2).put("req_id", uuid);
                    if (jSONObject2 != null && (keys = jSONObject2.keys()) != null) {
                        while (keys.hasNext()) {
                            String next = keys.next();
                            put.put(next, jSONObject2.get(next));
                        }
                    }
                    if (!c3534dI1.C(AbstractC8195vw.A("to_platform", "pc", "type", "remote.control").put("payload", put))) {
                        c3534dI1.s.remove(uuid);
                        return "Command bhej nahi payi (relay offline).";
                    }
                    KH1 kh1 = new KH1(a, null);
                    jh12.Q = c3534dI1;
                    jh12.R = uuid;
                    jh12.S = null;
                    jh12.X = 2;
                    obj = AbstractC6067nP2.e(j2, kh1, jh12);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str3 = uuid;
                    c3534dI12 = c3534dI1;
                    JSONObject jSONObject32 = (JSONObject) obj;
                    if (jSONObject32 != null) {
                    }
                    if (optString == null) {
                    }
                }
            }
        }
        jh1 = new JH1(this, cs);
        Object obj2 = jh1.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = jh1.X;
        if (i != 0) {
        }
    }

    public final void l(String str) {
        KX2.d(this.A, null, 0, new NH1(null, this, str), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0091 A[EDGE_INSN: B:31:0x0091->B:32:0x0091 BREAK  A[LOOP:0: B:2:0x0002->B:28:0x0083], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1727Qp1 m(String str, String str2, List list) {
        String str3;
        C8136vh0 a;
        Object obj;
        int i = 0;
        while (true) {
            str3 = (String) list.get(i);
            C9136zh0 c9136zh0 = C9136zh0.a;
            a = C9136zh0.a(str3, str, str2, this.f, false, i < list.size() + (-1) ? 30000L : 0L);
            AbstractC6829qS2 abstractC6829qS2 = a.a;
            C8386wh0 c8386wh0 = abstractC6829qS2 instanceof C8386wh0 ? (C8386wh0) abstractC6829qS2 : null;
            String str4 = c8386wh0 != null ? c8386wh0.a : null;
            boolean z = abstractC6829qS2 instanceof C8636xh0;
            C8886yh0 c8886yh0 = abstractC6829qS2 instanceof C8886yh0 ? (C8886yh0) abstractC6829qS2 : null;
            int i2 = c8886yh0 != null ? c8886yh0.a : 0;
            AbstractC5387kh0 abstractC5387kh0 = a.b;
            EnumC3257cC enumC3257cC = abstractC5387kh0 != null ? abstractC5387kh0.a : null;
            if (str4 != null) {
                if (!str4.equals("upstream")) {
                    break;
                }
                if (i != TK.l(list)) {
                    break;
                }
                if (abstractC5387kh0 == null || (obj = abstractC5387kh0.a) == null) {
                    obj = "no answer";
                }
                i++;
                Object obj2 = list.get(i);
                obj.toString();
                Objects.toString(obj2);
            } else {
                if (!z) {
                    if (enumC3257cC != EnumC3257cC.X) {
                        if (200 <= i2) {
                            if (i2 < 300) {
                                break;
                            }
                        }
                        if (enumC3257cC != EnumC3257cC.U) {
                            if (enumC3257cC != EnumC3257cC.V) {
                                if (enumC3257cC == EnumC3257cC.Z) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (i != TK.l(list)) {
                }
            }
        }
        return new C1727Qp1(str3, a);
    }

    public final void n(String str, String str2, String str3) {
        if (this.g == null || (this.B instanceof C0918Iv)) {
            return;
        }
        C(AbstractC8195vw.A("to_platform", "pc", "type", "notification.push").put("payload", AbstractC8195vw.A("app", str, "title", str2).put("text", str3)));
    }

    public final String o() {
        AbstractC4100fY2 abstractC4100fY2 = this.B;
        if (abstractC4100fY2 instanceof C0918Iv) {
            return ((C0918Iv) abstractC4100fY2).a;
        }
        if (abstractC4100fY2 instanceof C1126Kv) {
            return ((C1126Kv) abstractC4100fY2).a;
        }
        if (TX2.b(abstractC4100fY2, C1022Jv.a)) {
            return "";
        }
        throw new RuntimeException();
    }

    public final boolean p() {
        AbstractC4100fY2 abstractC4100fY2 = this.B;
        if (abstractC4100fY2 instanceof C0918Iv) {
            return ((C0918Iv) abstractC4100fY2).c;
        }
        if (abstractC4100fY2 instanceof C1126Kv) {
            return true;
        }
        if (TX2.b(abstractC4100fY2, C1022Jv.a)) {
            return false;
        }
        throw new RuntimeException();
    }

    public final boolean q() {
        C6192nv c6192nv;
        AbstractC4100fY2 abstractC4100fY2 = this.B;
        C0918Iv c0918Iv = abstractC4100fY2 instanceof C0918Iv ? (C0918Iv) abstractC4100fY2 : null;
        return (c0918Iv == null || (c6192nv = c0918Iv.d) == null || !c6192nv.b()) ? false : true;
    }

    public final String r() {
        AbstractC4100fY2 abstractC4100fY2 = this.B;
        if (abstractC4100fY2 instanceof C0918Iv) {
            return ((C0918Iv) abstractC4100fY2).c();
        }
        if (abstractC4100fY2 instanceof C1126Kv) {
            return TX2.b(((C1126Kv) abstractC4100fY2).b, "duet") ? "duet" : "caller";
        }
        if (TX2.b(abstractC4100fY2, C1022Jv.a)) {
            return "";
        }
        throw new RuntimeException();
    }

    public final C5682ls1 s() {
        return (C5682ls1) this.m.getValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(7:5|6|(1:(4:9|10|11|12)(2:24|25))(2:26|(3:28|15|16)(3:29|30|(1:32)(1:33)))|13|14|15|16))|37|6|(0)(0)|13|14|15|16|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
    
        r8 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(CS cs, Object obj, JSONObject jSONObject) {
        PH1 ph1;
        int i;
        String optString;
        C3534dI1 c3534dI1;
        String str;
        if (cs instanceof PH1) {
            ph1 = (PH1) cs;
            int i2 = ph1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ph1.V = i2 - Integer.MIN_VALUE;
                Object obj2 = ph1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ph1.V;
                if (i != 0) {
                    String h = AT0.h(obj2, jSONObject, "text");
                    optString = jSONObject.optString("req_id");
                    if (h.length() == 0) {
                        str = "";
                        c3534dI1 = this;
                        c3534dI1.C(new JSONObject().put("to_device", obj).put("type", "task.result").put("payload", AbstractC8195vw.A("req_id", optString, "text", str)));
                        return C0589Fq2.a;
                    }
                    try {
                        ph1.Q = this;
                        ph1.R = obj;
                        ph1.S = optString;
                        ph1.V = 1;
                        obj2 = a(ph1, this, h);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3534dI1 = this;
                    } catch (Exception e) {
                        e = e;
                        c3534dI1 = this;
                        e.getMessage();
                        str = "Phone pe ye handle nahi ho paya.";
                        c3534dI1.C(new JSONObject().put("to_device", obj).put("type", "task.result").put("payload", AbstractC8195vw.A("req_id", optString, "text", str)));
                        return C0589Fq2.a;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str2 = ph1.S;
                    Object obj3 = ph1.R;
                    c3534dI1 = ph1.Q;
                    try {
                        LX2.c(obj2);
                        optString = str2;
                        obj = obj3;
                    } catch (Exception e2) {
                        e = e2;
                        optString = str2;
                        obj = obj3;
                        e.getMessage();
                        str = "Phone pe ye handle nahi ho paya.";
                        c3534dI1.C(new JSONObject().put("to_device", obj).put("type", "task.result").put("payload", AbstractC8195vw.A("req_id", optString, "text", str)));
                        return C0589Fq2.a;
                    }
                }
                str = (String) obj2;
                c3534dI1.C(new JSONObject().put("to_device", obj).put("type", "task.result").put("payload", AbstractC8195vw.A("req_id", optString, "text", str)));
                return C0589Fq2.a;
            }
        }
        ph1 = new PH1(this, cs);
        Object obj22 = ph1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ph1.V;
        if (i != 0) {
        }
        str = (String) obj22;
        c3534dI1.C(new JSONObject().put("to_device", obj).put("type", "task.result").put("payload", AbstractC8195vw.A("req_id", optString, "text", str)));
        return C0589Fq2.a;
    }

    public final String u(String str) {
        List q = Z71.q(this.c, str, 3, 4);
        return q.isEmpty() ^ true ? SK.R(q, " ", null, null, XD1.Y, 30) : "Phone pe iska jawab abhi nahi mil paya.";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(CS cs, Object obj, JSONObject jSONObject) {
        QH1 qh1;
        int i;
        C3534dI1 c3534dI1;
        Object rk1;
        Throwable a;
        if (cs instanceof QH1) {
            qh1 = (QH1) cs;
            int i2 = qh1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qh1.U = i2 - Integer.MIN_VALUE;
                Object obj2 = qh1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = qh1.U;
                if (i != 0) {
                    LX2.c(obj2);
                    try {
                        C5682ls1 s = s();
                        C5255kA0 d = AbstractC3849eY2.d(jSONObject);
                        C6428or1 c6428or1 = new C6428or1(this, 11);
                        qh1.Q = this;
                        qh1.R = obj;
                        qh1.U = 1;
                        obj2 = s.h(d, c6428or1, qh1);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3534dI1 = this;
                    } catch (Throwable th) {
                        th = th;
                        c3534dI1 = this;
                        rk1 = new RK1(th);
                        a = SK1.a(rk1);
                        C0589Fq2 c0589Fq2 = C0589Fq2.a;
                        if (a == null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = qh1.R;
                    c3534dI1 = qh1.Q;
                    try {
                        LX2.c(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        rk1 = new RK1(th);
                        a = SK1.a(rk1);
                        C0589Fq2 c0589Fq22 = C0589Fq2.a;
                        if (a == null) {
                        }
                    }
                }
                rk1 = (C2464Xr2) obj2;
                a = SK1.a(rk1);
                C0589Fq2 c0589Fq222 = C0589Fq2.a;
                if (a == null) {
                    String concat = "job update failed ".concat(a.getClass().getSimpleName());
                    c3534dI1.getClass();
                    L(concat);
                    return c0589Fq222;
                }
                C2464Xr2 c2464Xr2 = (C2464Xr2) rk1;
                C1727Qp1 c1727Qp1 = c2464Xr2.a;
                if (c1727Qp1 != null) {
                    String str = (String) c1727Qp1.N;
                    JSONObject put = AbstractC8195vw.q("type", "job.ack").put("payload", new JSONObject().put("job_id", str).put("seq", ((Number) c1727Qp1.O).intValue()));
                    if (obj == null || obj.equals(JSONObject.NULL)) {
                        put.put("to_platform", "pc");
                    } else {
                        put.put("to_device", obj);
                    }
                    c3534dI1.C(put);
                }
                C3677ds1 c3677ds1 = c2464Xr2.b;
                if (c3677ds1 != null) {
                    try {
                        c3534dI1.s().f(c3677ds1);
                    } catch (Throwable unused) {
                    }
                }
                return c0589Fq222;
            }
        }
        qh1 = new QH1(this, cs);
        Object obj22 = qh1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = qh1.U;
        if (i != 0) {
        }
        rk1 = (C2464Xr2) obj22;
        a = SK1.a(rk1);
        C0589Fq2 c0589Fq2222 = C0589Fq2.a;
        if (a == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(String str, JSONObject jSONObject, CS cs) {
        RH1 rh1;
        int i;
        C2078Tz0 c2078Tz0;
        JSONObject jSONObject2;
        C3677ds1 c3677ds1;
        C3534dI1 c3534dI1;
        String str2;
        C2078Tz0 c2078Tz02;
        C3534dI1 c3534dI12;
        C3677ds1 c3677ds12;
        EnumC5932ms1 c;
        AbstractC2355Wq1 abstractC2355Wq1;
        if (cs instanceof RH1) {
            rh1 = (RH1) cs;
            int i2 = rh1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rh1.W = i2 - Integer.MIN_VALUE;
                Object obj = rh1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = rh1.W;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    L("late task.result");
                    JSONObject optJSONObject = jSONObject.optJSONObject("job");
                    if (optJSONObject != null) {
                        String k = AbstractC8195vw.k("id", optJSONObject);
                        if (k.length() != 0) {
                            c2078Tz0 = new C2078Tz0(k, optJSONObject.optInt("steps", 0), AbstractC8195vw.k("state", optJSONObject));
                            if (c2078Tz0 != null) {
                                jSONObject2 = jSONObject;
                                c3677ds1 = null;
                                c3534dI1 = this;
                                if (c3677ds1 != null) {
                                    return c0589Fq2;
                                }
                                rh1.Q = c3534dI1;
                                rh1.R = str;
                                rh1.S = null;
                                rh1.T = null;
                                rh1.W = 2;
                                obj = c3534dI1.H(str, jSONObject2, rh1);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                abstractC2355Wq1 = (AbstractC2355Wq1) obj;
                                if (!(abstractC2355Wq1 instanceof C2043Tq1)) {
                                }
                                return c0589Fq2;
                            }
                            C5682ls1 s = s();
                            rh1.Q = this;
                            rh1.R = str;
                            rh1.S = jSONObject;
                            rh1.T = c2078Tz0;
                            rh1.W = 1;
                            s.getClass();
                            obj = s.b(new C4909in(c2078Tz0.a, 13), rh1);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            str2 = str;
                            c2078Tz02 = c2078Tz0;
                            c3534dI12 = this;
                        }
                    }
                    c2078Tz0 = null;
                    if (c2078Tz0 != null) {
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = rh1.R;
                        c3534dI1 = rh1.Q;
                        LX2.c(obj);
                        abstractC2355Wq1 = (AbstractC2355Wq1) obj;
                        if (!(abstractC2355Wq1 instanceof C2043Tq1)) {
                            c3534dI1.s().g(str, ((C2043Tq1) abstractC2355Wq1).a, true);
                        } else if (abstractC2355Wq1 instanceof C1731Qq1) {
                            C1731Qq1 c1731Qq1 = (C1731Qq1) abstractC2355Wq1;
                            if (!AbstractC2396Xa2.p(c1731Qq1.a)) {
                                c3534dI1.s().g(str, c1731Qq1.a, false);
                            }
                        } else if (abstractC2355Wq1 instanceof C1835Rq1) {
                            c3534dI1.s().g(str, ((C1835Rq1) abstractC2355Wq1).a, false);
                        }
                        return c0589Fq2;
                    }
                    c2078Tz02 = rh1.T;
                    jSONObject = rh1.S;
                    str2 = rh1.R;
                    c3534dI12 = rh1.Q;
                    LX2.c(obj);
                }
                c3677ds12 = (C3677ds1) obj;
                if (c3677ds12 != null || c3677ds12.c.O || (c = AbstractC4072fR2.c(c2078Tz02.b)) == null || c.O) {
                    c3677ds12 = null;
                }
                str = str2;
                c3677ds1 = c3677ds12;
                jSONObject2 = jSONObject;
                c3534dI1 = c3534dI12;
                if (c3677ds1 != null) {
                }
            }
        }
        rh1 = new RH1(this, cs);
        Object obj2 = rh1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = rh1.W;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        c3677ds12 = (C3677ds1) obj2;
        if (c3677ds12 != null) {
        }
        c3677ds12 = null;
        str = str2;
        c3677ds1 = c3677ds12;
        jSONObject2 = jSONObject;
        c3534dI1 = c3534dI12;
        if (c3677ds1 != null) {
        }
    }

    public final String y() {
        Object rk1;
        UC1 uc1;
        try {
            List list = ZC1.a;
            G81 m = G81.o.m(this.a);
            synchronized (m.e) {
                uc1 = m.h().a;
            }
            rk1 = ZC1.c(uc1, 3000);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = "";
        }
        String str = (String) rk1;
        String i = this.c.i(30);
        if (!(!AbstractC2396Xa2.p(str))) {
            str = null;
        }
        String concat = str != null ? "## Profile card (user ke baare me)\n".concat(str) : null;
        if (!(!AbstractC2396Xa2.p(i))) {
            i = null;
        }
        String R = SK.R(AbstractC6140ni.v(new String[]{concat, i}), "\n", null, null, null, 62);
        return AbstractC2396Xa2.p(R) ? "(khaali)" : R;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(9:5|6|7|(1:(2:10|11)(2:24|25))(3:26|27|(1:29)(1:30))|12|(1:14)|23|16|(1:21)(2:18|19)))|33|6|7|(0)(0)|12|(0)|23|16|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
    
        if (r0 != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x002b, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006d, code lost:
    
        r7 = new defpackage.RK1(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0065 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #0 {all -> 0x002b, blocks: (B:11:0x0027, B:12:0x004c, B:14:0x0065, B:27:0x0038), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable z(CS cs) {
        TH1 th1;
        int i;
        Serializable rk1;
        UU1 uu1;
        String str;
        if (cs instanceof TH1) {
            th1 = (TH1) cs;
            int i2 = th1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                th1.T = i2 - Integer.MIN_VALUE;
                Object obj = th1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = th1.T;
                if (i != 0) {
                    LX2.c(obj);
                    UU1 uu12 = IW1.g;
                    IW1 iw1 = this.d;
                    th1.Q = uu12;
                    th1.T = 1;
                    Object i3 = AbstractC7070rQ2.i(iw1.f, th1);
                    if (i3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    uu1 = uu12;
                    obj = i3;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    uu1 = th1.Q;
                    LX2.c(obj);
                }
                String str2 = ((V41) obj).b0;
                uu1.getClass();
                C7266sD0 g = UU1.g(str2);
                Set set = AbstractC7016rD0.a;
                str = g.a;
                String str3 = g.d;
                if (!str.equals("hinglish")) {
                    boolean p = AbstractC2396Xa2.p(str3);
                    rk1 = str3;
                }
                rk1 = "Hinglish";
                return !(rk1 instanceof RK1) ? "Hinglish" : rk1;
            }
        }
        th1 = new TH1(this, cs);
        Object obj2 = th1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = th1.T;
        if (i != 0) {
        }
        String str22 = ((V41) obj2).b0;
        uu1.getClass();
        C7266sD0 g2 = UU1.g(str22);
        Set set2 = AbstractC7016rD0.a;
        str = g2.a;
        String str32 = g2.d;
        if (!str.equals("hinglish")) {
        }
        rk1 = "Hinglish";
        if (!(rk1 instanceof RK1)) {
        }
    }
}
