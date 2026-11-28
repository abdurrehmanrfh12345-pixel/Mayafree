package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.Serializable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Locale;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: hI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4536hI0 {
    public static final C2566Yr0 w = new Object();
    public static final String x;
    public static final String y;
    public static volatile C4536hI0 z;
    public final Context a;
    public final IW1 b;
    public final C4625he1 c = SN2.a();
    public long d;
    public final AS e;
    public final M92 f;
    public final M92 g;
    public final M92 h;
    public final M92 i;
    public final M92 j;
    public final M92 k;
    public volatile long l;
    public volatile long m;
    public final M92 n;
    public volatile boolean o;
    public final ME1 p;
    public volatile boolean q;
    public final M92 r;
    public final M92 s;
    public volatile String t;
    public final C0021Ae2 u;
    public final C4625he1 v;

    /* JADX WARN: Type inference failed for: r0v0, types: [Yr0, java.lang.Object] */
    static {
        String g = YO2.g("V+VWCrcycZx2shj3IZvkM1D/ThOqbQ==");
        x = g;
        y = g.concat("/android");
    }

    public C4536hI0(Context context) {
        this.a = context;
        this.b = IW1.g.d(context);
        AS a = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        this.e = a;
        M92 b = AbstractC8066vP2.b(EnumC4787iI0.N);
        this.f = b;
        this.g = b;
        M92 b2 = AbstractC8066vP2.b("");
        this.h = b2;
        this.i = b2;
        M92 b3 = AbstractC8066vP2.b(Boolean.FALSE);
        this.j = b3;
        this.k = b3;
        EnumC2336Wl2 enumC2336Wl2 = EnumC2336Wl2.N;
        M92 b4 = AbstractC8066vP2.b(enumC2336Wl2);
        this.n = b4;
        this.p = AbstractC7070rQ2.m(new C5367kc0(b4, b, new C3533dI0(3, 0, null)), a, CY1.a, enumC2336Wl2);
        M92 b5 = AbstractC8066vP2.b("");
        this.r = b5;
        this.s = b5;
        this.t = "";
        this.u = new C0021Ae2(new C3783eI0(this, 0));
        this.v = SN2.a();
    }

    public static /* synthetic */ Object B(C4536hI0 c4536hI0, boolean z2, CS cs, int i) {
        if ((i & 1) != 0) {
            z2 = false;
        }
        return c4536hI0.A(z2, false, cs);
    }

    public static final InterfaceC8360wa2 E(long j, String str, String str2) {
        if (str2.length() == 0) {
            return C7610ta2.a;
        }
        C0868Ii1 c0868Ii1 = UY1.a;
        JSONObject e = UY1.e(str2, str);
        return e == null ? new C8110va2(j) : new C7860ua2(e.optString("entitlement"), e.optString("tier"), TX2.b(e.optString("action"), "suspended"), j);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0032. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C4536hI0 c4536hI0, AbstractC1054Kd abstractC1054Kd, CS cs) {
        GH0 gh0;
        int i;
        AbstractC1054Kd abstractC1054Kd2;
        String str;
        C0742Hd c0742Hd;
        C4536hI0 c4536hI02;
        JSONObject jSONObject;
        JSONObject optJSONObject;
        C0742Hd c0742Hd2;
        JSONObject jSONObject2;
        JSONObject optJSONObject2;
        String optString;
        JSONArray optJSONArray;
        C0589Fq2 c0589Fq2;
        boolean optBoolean;
        SharedPreferences sharedPreferences;
        boolean optBoolean2;
        M92 m92;
        JSONObject optJSONObject3;
        C9174zq2 c9174zq2;
        String optString2;
        String str2;
        long j;
        C4536hI0 c4536hI03;
        EnumC2336Wl2 h;
        String str3;
        K92 k92;
        Object obj;
        EnumC4787iI0 enumC4787iI0;
        K92 k922;
        C4536hI0 c4536hI04 = c4536hI0;
        c4536hI0.getClass();
        if (cs instanceof GH0) {
            gh0 = (GH0) cs;
            int i2 = gh0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gh0.X = i2 - Integer.MIN_VALUE;
                Object obj2 = gh0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = gh0.X;
                EnumC2336Wl2 enumC2336Wl2 = EnumC2336Wl2.N;
                EnumC4787iI0 enumC4787iI02 = EnumC4787iI0.S;
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                switch (i) {
                    case 0:
                        LX2.c(obj2);
                        IW1 iw1 = c4536hI04.b;
                        gh0.Q = c4536hI04;
                        abstractC1054Kd2 = abstractC1054Kd;
                        gh0.R = abstractC1054Kd2;
                        gh0.X = 1;
                        obj2 = iw1.k(gh0);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str = (String) obj2;
                        if (!(abstractC1054Kd2 instanceof C0846Id)) {
                            M92 m922 = c4536hI04.h;
                            C0846Id c0846Id = (C0846Id) abstractC1054Kd2;
                            String str4 = c0846Id.b;
                            if (str4.length() == 0) {
                                str4 = AbstractC4244g8.s(c0846Id.a).toLowerCase(Locale.ROOT);
                            }
                            m922.getClass();
                            m922.j(null, str4);
                            gh0.Q = null;
                            gh0.R = null;
                            gh0.X = 2;
                            if (c4536hI04.e(str, gh0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        } else if (abstractC1054Kd2 instanceof C0950Jd) {
                            c4536hI04.f(((C0950Jd) abstractC1054Kd2).a, str);
                        } else {
                            if (!(abstractC1054Kd2 instanceof C0742Hd)) {
                                throw new RuntimeException();
                            }
                            c0742Hd = (C0742Hd) abstractC1054Kd2;
                            c4536hI04.x();
                            JSONObject jSONObject3 = c0742Hd.a;
                            if (TX2.b(jSONObject3.optString("action"), "suspended")) {
                                GH0 gh02 = gh0;
                                c4536hI04.m = 0L;
                                if (C2566Yr0.w(jSONObject3)) {
                                    M92 m923 = c4536hI04.r;
                                    String optString3 = jSONObject3.optString("reason");
                                    if (AbstractC2396Xa2.p(optString3)) {
                                        optString3 = "Maya ka naya version aa gaya hai. Update karke chalu ho jayegi — tumhara data, memories aur license sab waise ka waisa rahega.";
                                    }
                                    m923.getClass();
                                    m923.j(null, optString3);
                                    M92 m924 = c4536hI04.f;
                                    EnumC4787iI0 enumC4787iI03 = EnumC4787iI0.T;
                                    m924.getClass();
                                    m924.j(null, enumC4787iI03);
                                } else {
                                    M92 m925 = c4536hI04.r;
                                    String optString4 = jSONObject3.optString("reason");
                                    if (AbstractC2396Xa2.p(optString4)) {
                                        optString4 = "Aapka access rok diya gaya hai. Agar galti lage to getmaya.online/contact pe baat karo.";
                                    }
                                    m925.getClass();
                                    m925.j(null, optString4);
                                    gh02.Q = c4536hI04;
                                    gh02.R = null;
                                    gh02.X = 3;
                                    if (c4536hI04.i(c0742Hd, gh02) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    M92 m926 = c4536hI04.f;
                                    m926.getClass();
                                    m926.j(null, enumC4787iI02);
                                    M92 m927 = c4536hI04.n;
                                    m927.getClass();
                                    m927.j(null, enumC2336Wl2);
                                    c4536hI04.o = true;
                                }
                            } else if (jSONObject3.optBoolean("ok", false)) {
                                JSONObject optJSONObject4 = jSONObject3.optJSONObject("config");
                                if (optJSONObject4 != null) {
                                    IW1 iw12 = c4536hI04.b;
                                    gh0.Q = c4536hI04;
                                    gh0.R = str;
                                    gh0.S = c0742Hd;
                                    gh0.T = jSONObject3;
                                    gh0.X = 5;
                                    if (iw12.b(optJSONObject4, gh0) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                }
                                c4536hI02 = c4536hI04;
                                jSONObject = jSONObject3;
                                optJSONObject = jSONObject.optJSONObject("pricing");
                                if (optJSONObject != null) {
                                    IW1 iw13 = c4536hI02.b;
                                    gh0.Q = c4536hI02;
                                    gh0.R = str;
                                    gh0.S = c0742Hd;
                                    gh0.T = jSONObject;
                                    gh0.X = 6;
                                    iw13.getClass();
                                    int optInt = optJSONObject.optInt("android", 0);
                                    int optInt2 = optJSONObject.optInt("promaxMonthly", 0);
                                    int optInt3 = optJSONObject.optInt("promaxQuarterly", 0);
                                    String optString5 = optJSONObject.optString("buyUrl", "https://getmaya.online/android");
                                    int optInt4 = optJSONObject.optInt("promaxLifetime", 0);
                                    Object c = DT2.c(UU1.a(IW1.g, iw13.a), new C5594lW1(optInt, optInt2, optInt3, optInt4 < 0 ? 0 : optInt4, optString5, null), gh0);
                                    if (c != enumC7579tT) {
                                        c = c0589Fq22;
                                    }
                                    if (c != enumC7579tT) {
                                        c = c0589Fq22;
                                    }
                                    if (c == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                }
                                c0742Hd2 = c0742Hd;
                                jSONObject2 = jSONObject;
                                optJSONObject2 = jSONObject2.optJSONObject("prompts");
                                if (optJSONObject2 != null) {
                                    Context context = c4536hI02.a;
                                    String jSONObject4 = optJSONObject2.toString();
                                    if (VT2.b(jSONObject4)) {
                                        IW1.g.d(context).m().edit().putString("prompt_bundle_json", jSONObject4).apply();
                                    }
                                }
                                optString = jSONObject2.optString("toolsVersion");
                                if (optString.length() <= 0) {
                                    optString = null;
                                }
                                if (optString != null) {
                                    KX2.d(c4536hI02.e, null, 0, new HH0(c4536hI02, optString, null), 3);
                                }
                                Set set = AbstractC4126ff0.a;
                                Context context2 = c4536hI02.a;
                                optJSONArray = jSONObject2.optJSONArray("freeTools");
                                if (optJSONArray == null) {
                                    c0589Fq2 = c0589Fq22;
                                } else {
                                    ArrayList arrayList = new ArrayList(optJSONArray.length());
                                    int length = optJSONArray.length();
                                    for (int i3 = 0; i3 < length; i3++) {
                                        arrayList.add(optJSONArray.optString(i3));
                                        c0589Fq22 = c0589Fq22;
                                    }
                                    c0589Fq2 = c0589Fq22;
                                    Set b = AbstractC4126ff0.b(arrayList);
                                    AbstractC4126ff0.b = b;
                                    try {
                                        context2.getApplicationContext().getSharedPreferences("maya_free_tools", 0).edit().putString("names", SK.R(b, ",", null, null, null, 62)).apply();
                                    } catch (Throwable unused) {
                                    }
                                    try {
                                        File file = W5.a;
                                        W5.c("FREE tools from server: " + b.size() + " (" + SK.R(b, ",", null, null, null, 62) + ")");
                                    } catch (Throwable unused2) {
                                    }
                                }
                                Context context3 = c4536hI02.a;
                                optBoolean = jSONObject2.optBoolean("voiceLowRam", false);
                                sharedPreferences = context3.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0);
                                if (sharedPreferences.getBoolean("voice_low_ram", false) != optBoolean) {
                                    AbstractC4244g8.p(sharedPreferences, "voice_low_ram", optBoolean);
                                    SO2.a = null;
                                    File file2 = W5.a;
                                    W5.c(optBoolean ? "ONDEVICE low-memory rule lifted for this licence by the server" : "ONDEVICE low-memory rule back in force for this licence");
                                }
                                M92 m928 = AbstractC1177Lh2.a;
                                Context context4 = c4536hI02.a;
                                optBoolean2 = jSONObject2.has("terminalLive") ? jSONObject2.optBoolean("terminalLive", true) : true;
                                m92 = AbstractC1177Lh2.b;
                                if (((Boolean) m92.getValue()).booleanValue() != optBoolean2) {
                                    m92.j(null, Boolean.valueOf(optBoolean2));
                                    try {
                                        context4.getApplicationContext().getSharedPreferences("maya_terminal", 0).edit().putBoolean("server_on", optBoolean2).apply();
                                    } catch (Throwable unused3) {
                                    }
                                    File file3 = W5.a;
                                    W5.c("TERMINAL switch server=".concat(optBoolean2 ? "on" : "off"));
                                    if (!optBoolean2) {
                                        C6139nh2 c6139nh2 = C6139nh2.a;
                                        C6139nh2.s(context4);
                                    }
                                }
                                C3290cK0 c3290cK0 = AbstractC3541dK0.a;
                                AbstractC3541dK0.a(c4536hI02.a, jSONObject2.optJSONObject("live"));
                                C2210Vg0 c2210Vg0 = C6887qh0.a;
                                C6887qh0.c(c4536hI02.a, jSONObject2.optJSONObject("textModels"));
                                C0481Ep2 c0481Ep2 = AbstractC0169Bp2.a;
                                AbstractC0169Bp2.a(c4536hI02.a, jSONObject2.optJSONObject("turn"));
                                optJSONObject3 = jSONObject2.optJSONObject("skills");
                                if (optJSONObject3 != null) {
                                    String str5 = AbstractC7215s02.a;
                                    Context context5 = c4536hI02.a;
                                    String jSONObject5 = optJSONObject3.toString();
                                    if (AbstractC7215s02.a(jSONObject5)) {
                                        IW1.g.d(context5).m().edit().putString("skill_bundle_json", jSONObject5).apply();
                                        c9174zq2 = null;
                                        KX2.d(c4536hI02.e, null, 0, new IH0(c4536hI02, null), 3);
                                        if (!c4536hI02.q) {
                                            c4536hI02.q = true;
                                            IW1 iw14 = c4536hI02.b;
                                            KX2.d(iw14.e, c9174zq2, 0, new HW1(iw14, c9174zq2), 3);
                                        }
                                        optString2 = jSONObject2.optString("entitlement", "free");
                                        str2 = "";
                                        j = 0;
                                        jSONObject2.optLong("graceExp", 0L);
                                        gh0.Q = c4536hI02;
                                        gh0.R = str;
                                        gh0.S = c0742Hd2;
                                        gh0.T = jSONObject2;
                                        gh0.U = optString2;
                                        gh0.X = 7;
                                        if (c4536hI02.i(c0742Hd2, gh0) != enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        c4536hI03 = c4536hI02;
                                        M92 m929 = c4536hI03.n;
                                        h = AbstractC4315gP2.h(jSONObject2.optString("tier"));
                                        if (h == enumC2336Wl2 && TX2.b(optString2, "licensed")) {
                                            h = EnumC2336Wl2.O;
                                        }
                                        m929.getClass();
                                        m929.j(null, h);
                                        c4536hI03.o = true;
                                        int[] iArr = C0723Gy0.a;
                                        if (!C0723Gy0.c) {
                                            M92 m9210 = c4536hI03.f;
                                            m9210.getClass();
                                            m9210.j(null, enumC4787iI02);
                                            return c0589Fq2;
                                        }
                                        str3 = str2;
                                        c4536hI03.t = jSONObject2.optString("reason", str3);
                                        c4536hI03.m = (!TX2.b(optString2, "licensed") || c0742Hd2.b == null) ? j : SystemClock.elapsedRealtime();
                                        k92 = c4536hI03.f;
                                        if (!TX2.b(optString2, "licensed")) {
                                            obj = null;
                                            if (str.length() == 0) {
                                                M92 m9211 = c4536hI03.r;
                                                m9211.getClass();
                                                m9211.j(null, str3);
                                                enumC4787iI0 = EnumC4787iI0.O;
                                            } else {
                                                M92 m9212 = c4536hI03.r;
                                                String w2 = c4536hI03.w();
                                                m9212.getClass();
                                                m9212.j(null, w2);
                                                enumC4787iI0 = EnumC4787iI0.Q;
                                            }
                                            M92 m9213 = (M92) k92;
                                            m9213.getClass();
                                            m9213.j(obj, enumC4787iI0);
                                            return c0589Fq2;
                                        }
                                        IW1 iw15 = c4536hI03.b;
                                        long currentTimeMillis = System.currentTimeMillis();
                                        gh0.Q = c4536hI03;
                                        gh0.R = k92;
                                        obj = null;
                                        gh0.S = null;
                                        gh0.T = null;
                                        gh0.U = null;
                                        gh0.X = 8;
                                        if (iw15.N(str, currentTimeMillis, gh0) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        k922 = k92;
                                        M92 m9214 = c4536hI03.r;
                                        m9214.getClass();
                                        m9214.j(obj, str3);
                                        enumC4787iI0 = EnumC4787iI0.P;
                                        k92 = k922;
                                        M92 m92132 = (M92) k92;
                                        m92132.getClass();
                                        m92132.j(obj, enumC4787iI0);
                                        return c0589Fq2;
                                    }
                                }
                                c9174zq2 = null;
                                if (!c4536hI02.q) {
                                }
                                optString2 = jSONObject2.optString("entitlement", "free");
                                str2 = "";
                                j = 0;
                                jSONObject2.optLong("graceExp", 0L);
                                gh0.Q = c4536hI02;
                                gh0.R = str;
                                gh0.S = c0742Hd2;
                                gh0.T = jSONObject2;
                                gh0.U = optString2;
                                gh0.X = 7;
                                if (c4536hI02.i(c0742Hd2, gh0) != enumC7579tT) {
                                }
                            } else {
                                M92 m9215 = c4536hI04.h;
                                m9215.getClass();
                                m9215.j(null, "not_ok");
                                gh0.Q = null;
                                gh0.R = null;
                                gh0.X = 4;
                                if (c4536hI04.e(str, gh0) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                        }
                        return c0589Fq22;
                    case 1:
                        AbstractC1054Kd abstractC1054Kd3 = (AbstractC1054Kd) gh0.R;
                        C4536hI0 c4536hI05 = gh0.Q;
                        LX2.c(obj2);
                        abstractC1054Kd2 = abstractC1054Kd3;
                        c4536hI04 = c4536hI05;
                        str = (String) obj2;
                        if (!(abstractC1054Kd2 instanceof C0846Id)) {
                        }
                        return c0589Fq22;
                    case 2:
                    case 4:
                        LX2.c(obj2);
                        return c0589Fq22;
                    case 3:
                        c4536hI04 = gh0.Q;
                        LX2.c(obj2);
                        M92 m9262 = c4536hI04.f;
                        m9262.getClass();
                        m9262.j(null, enumC4787iI02);
                        M92 m9272 = c4536hI04.n;
                        m9272.getClass();
                        m9272.j(null, enumC2336Wl2);
                        c4536hI04.o = true;
                        return c0589Fq22;
                    case 5:
                        jSONObject = gh0.T;
                        c0742Hd = gh0.S;
                        str = (String) gh0.R;
                        c4536hI02 = gh0.Q;
                        LX2.c(obj2);
                        optJSONObject = jSONObject.optJSONObject("pricing");
                        if (optJSONObject != null) {
                        }
                        c0742Hd2 = c0742Hd;
                        jSONObject2 = jSONObject;
                        optJSONObject2 = jSONObject2.optJSONObject("prompts");
                        if (optJSONObject2 != null) {
                        }
                        optString = jSONObject2.optString("toolsVersion");
                        if (optString.length() <= 0) {
                        }
                        if (optString != null) {
                        }
                        Set set2 = AbstractC4126ff0.a;
                        Context context22 = c4536hI02.a;
                        optJSONArray = jSONObject2.optJSONArray("freeTools");
                        if (optJSONArray == null) {
                        }
                        Context context32 = c4536hI02.a;
                        optBoolean = jSONObject2.optBoolean("voiceLowRam", false);
                        sharedPreferences = context32.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0);
                        if (sharedPreferences.getBoolean("voice_low_ram", false) != optBoolean) {
                        }
                        M92 m9282 = AbstractC1177Lh2.a;
                        Context context42 = c4536hI02.a;
                        if (jSONObject2.has("terminalLive")) {
                        }
                        m92 = AbstractC1177Lh2.b;
                        if (((Boolean) m92.getValue()).booleanValue() != optBoolean2) {
                        }
                        C3290cK0 c3290cK02 = AbstractC3541dK0.a;
                        AbstractC3541dK0.a(c4536hI02.a, jSONObject2.optJSONObject("live"));
                        C2210Vg0 c2210Vg02 = C6887qh0.a;
                        C6887qh0.c(c4536hI02.a, jSONObject2.optJSONObject("textModels"));
                        C0481Ep2 c0481Ep22 = AbstractC0169Bp2.a;
                        AbstractC0169Bp2.a(c4536hI02.a, jSONObject2.optJSONObject("turn"));
                        optJSONObject3 = jSONObject2.optJSONObject("skills");
                        if (optJSONObject3 != null) {
                        }
                        c9174zq2 = null;
                        if (!c4536hI02.q) {
                        }
                        optString2 = jSONObject2.optString("entitlement", "free");
                        str2 = "";
                        j = 0;
                        jSONObject2.optLong("graceExp", 0L);
                        gh0.Q = c4536hI02;
                        gh0.R = str;
                        gh0.S = c0742Hd2;
                        gh0.T = jSONObject2;
                        gh0.U = optString2;
                        gh0.X = 7;
                        if (c4536hI02.i(c0742Hd2, gh0) != enumC7579tT) {
                        }
                        break;
                    case 6:
                        jSONObject = gh0.T;
                        c0742Hd = gh0.S;
                        str = (String) gh0.R;
                        c4536hI02 = gh0.Q;
                        LX2.c(obj2);
                        c0742Hd2 = c0742Hd;
                        jSONObject2 = jSONObject;
                        optJSONObject2 = jSONObject2.optJSONObject("prompts");
                        if (optJSONObject2 != null) {
                        }
                        optString = jSONObject2.optString("toolsVersion");
                        if (optString.length() <= 0) {
                        }
                        if (optString != null) {
                        }
                        Set set22 = AbstractC4126ff0.a;
                        Context context222 = c4536hI02.a;
                        optJSONArray = jSONObject2.optJSONArray("freeTools");
                        if (optJSONArray == null) {
                        }
                        Context context322 = c4536hI02.a;
                        optBoolean = jSONObject2.optBoolean("voiceLowRam", false);
                        sharedPreferences = context322.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0);
                        if (sharedPreferences.getBoolean("voice_low_ram", false) != optBoolean) {
                        }
                        M92 m92822 = AbstractC1177Lh2.a;
                        Context context422 = c4536hI02.a;
                        if (jSONObject2.has("terminalLive")) {
                        }
                        m92 = AbstractC1177Lh2.b;
                        if (((Boolean) m92.getValue()).booleanValue() != optBoolean2) {
                        }
                        C3290cK0 c3290cK022 = AbstractC3541dK0.a;
                        AbstractC3541dK0.a(c4536hI02.a, jSONObject2.optJSONObject("live"));
                        C2210Vg0 c2210Vg022 = C6887qh0.a;
                        C6887qh0.c(c4536hI02.a, jSONObject2.optJSONObject("textModels"));
                        C0481Ep2 c0481Ep222 = AbstractC0169Bp2.a;
                        AbstractC0169Bp2.a(c4536hI02.a, jSONObject2.optJSONObject("turn"));
                        optJSONObject3 = jSONObject2.optJSONObject("skills");
                        if (optJSONObject3 != null) {
                        }
                        c9174zq2 = null;
                        if (!c4536hI02.q) {
                        }
                        optString2 = jSONObject2.optString("entitlement", "free");
                        str2 = "";
                        j = 0;
                        jSONObject2.optLong("graceExp", 0L);
                        gh0.Q = c4536hI02;
                        gh0.R = str;
                        gh0.S = c0742Hd2;
                        gh0.T = jSONObject2;
                        gh0.U = optString2;
                        gh0.X = 7;
                        if (c4536hI02.i(c0742Hd2, gh0) != enumC7579tT) {
                        }
                        break;
                    case 7:
                        optString2 = gh0.U;
                        jSONObject2 = gh0.T;
                        c0742Hd2 = gh0.S;
                        String str6 = (String) gh0.R;
                        C4536hI0 c4536hI06 = gh0.Q;
                        LX2.c(obj2);
                        c0589Fq2 = c0589Fq22;
                        str2 = "";
                        c4536hI03 = c4536hI06;
                        str = str6;
                        j = 0;
                        M92 m9292 = c4536hI03.n;
                        h = AbstractC4315gP2.h(jSONObject2.optString("tier"));
                        if (h == enumC2336Wl2) {
                            h = EnumC2336Wl2.O;
                            break;
                        }
                        m9292.getClass();
                        m9292.j(null, h);
                        c4536hI03.o = true;
                        int[] iArr2 = C0723Gy0.a;
                        if (!C0723Gy0.c) {
                        }
                        break;
                    case 8:
                        k922 = (InterfaceC1471Od1) gh0.R;
                        c4536hI03 = gh0.Q;
                        LX2.c(obj2);
                        c0589Fq2 = c0589Fq22;
                        obj = null;
                        str3 = "";
                        M92 m92142 = c4536hI03.r;
                        m92142.getClass();
                        m92142.j(obj, str3);
                        enumC4787iI0 = EnumC4787iI0.P;
                        k92 = k922;
                        M92 m921322 = (M92) k92;
                        m921322.getClass();
                        m921322.j(obj, enumC4787iI0);
                        return c0589Fq2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        gh0 = new GH0(c4536hI04, cs);
        Object obj22 = gh0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = gh0.X;
        EnumC2336Wl2 enumC2336Wl22 = EnumC2336Wl2.N;
        EnumC4787iI0 enumC4787iI022 = EnumC4787iI0.S;
        C0589Fq2 c0589Fq222 = C0589Fq2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0077 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00cc -> B:12:0x00cf). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C4536hI0 c4536hI0, CS cs) {
        LH0 lh0;
        int i;
        long elapsedRealtime;
        AbstractC1054Kd abstractC1054Kd;
        int i2;
        C4536hI0 c4536hI02;
        int i3;
        long j;
        int C;
        C4536hI0 c4536hI03 = c4536hI0;
        c4536hI0.getClass();
        if (cs instanceof LH0) {
            lh0 = (LH0) cs;
            int i4 = lh0.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                lh0.V = i4 - Integer.MIN_VALUE;
                Object obj = lh0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = lh0.V;
                if (i != 0) {
                    LX2.c(obj);
                    elapsedRealtime = SystemClock.elapsedRealtime();
                    lh0.Q = c4536hI03;
                    lh0.R = elapsedRealtime;
                    lh0.V = 1;
                    obj = c4536hI03.h(lh0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (i == 1) {
                    elapsedRealtime = lh0.R;
                    c4536hI03 = lh0.Q;
                    LX2.c(obj);
                } else if (i == 2) {
                    i3 = lh0.S;
                    elapsedRealtime = lh0.R;
                    c4536hI02 = lh0.Q;
                    LX2.c(obj);
                    lh0.Q = c4536hI02;
                    lh0.R = elapsedRealtime;
                    lh0.S = i3;
                    lh0.V = 3;
                    obj = c4536hI02.h(lh0);
                    if (obj == enumC7579tT) {
                    }
                    abstractC1054Kd = (AbstractC1054Kd) obj;
                    C4536hI0 c4536hI04 = c4536hI02;
                    i2 = i3 + 1;
                    c4536hI03 = c4536hI04;
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    j = -1;
                    if (i2 >= 1) {
                    }
                    if (j < 0) {
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = lh0.S;
                    elapsedRealtime = lh0.R;
                    c4536hI02 = lh0.Q;
                    LX2.c(obj);
                    abstractC1054Kd = (AbstractC1054Kd) obj;
                    C4536hI0 c4536hI042 = c4536hI02;
                    i2 = i3 + 1;
                    c4536hI03 = c4536hI042;
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    j = -1;
                    if (i2 >= 1 && i2 < 3 && elapsedRealtime22 < 20000 && (abstractC1054Kd instanceof C0846Id)) {
                        C = AbstractC8195vw.C(((C0846Id) abstractC1054Kd).a);
                        if (C != 0) {
                            if (C != 1) {
                                if (C != 2) {
                                    if (C != 3) {
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                        j = AbstractC3042bK2.a[i2 - 1];
                    }
                    if (j < 0) {
                        return abstractC1054Kd;
                    }
                    lh0.Q = c4536hI03;
                    lh0.R = elapsedRealtime;
                    lh0.S = i2;
                    lh0.V = 2;
                    if (AbstractC4040fJ2.d(j, lh0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    int i5 = i2;
                    c4536hI02 = c4536hI03;
                    i3 = i5;
                    lh0.Q = c4536hI02;
                    lh0.R = elapsedRealtime;
                    lh0.S = i3;
                    lh0.V = 3;
                    obj = c4536hI02.h(lh0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    abstractC1054Kd = (AbstractC1054Kd) obj;
                    C4536hI0 c4536hI0422 = c4536hI02;
                    i2 = i3 + 1;
                    c4536hI03 = c4536hI0422;
                    long elapsedRealtime222 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    j = -1;
                    if (i2 >= 1) {
                        C = AbstractC8195vw.C(((C0846Id) abstractC1054Kd).a);
                        if (C != 0) {
                        }
                        j = AbstractC3042bK2.a[i2 - 1];
                    }
                    if (j < 0) {
                    }
                }
                abstractC1054Kd = (AbstractC1054Kd) obj;
                i2 = 1;
                long elapsedRealtime2222 = SystemClock.elapsedRealtime() - elapsedRealtime;
                j = -1;
                if (i2 >= 1) {
                }
                if (j < 0) {
                }
            }
        }
        lh0 = new LH0(c4536hI03, cs);
        Object obj2 = lh0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = lh0.V;
        if (i != 0) {
        }
        abstractC1054Kd = (AbstractC1054Kd) obj2;
        i2 = 1;
        long elapsedRealtime22222 = SystemClock.elapsedRealtime() - elapsedRealtime;
        j = -1;
        if (i2 >= 1) {
        }
        if (j < 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|(1:(3:(1:(14:11|12|13|14|(1:16)(1:46)|17|(5:22|(1:24)(2:29|(2:31|32)(1:33))|25|26|27)|34|(1:36)(2:38|(1:40)(2:41|(1:43)(2:44|45)))|37|32|25|26|27)(2:50|51))(7:52|53|54|55|56|(11:58|14|(0)(0)|17|(5:19|22|(0)(0)|25|26)|34|(0)(0)|37|32|25|26)|27)|48|49)(1:65))(1:71)|66|67|(2:69|27)(4:70|56|(0)|27)))|73|6|(0)(0)|66|67|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0186, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0187, code lost:
    
        r13 = r15;
        r15 = r14;
        r14 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0075, code lost:
    
        if (r15.d(r5, null) == r6) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b8 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003b, B:14:0x00b2, B:16:0x00b8, B:19:0x00c0, B:22:0x00c5, B:24:0x00cf, B:25:0x0176, B:29:0x00d7, B:31:0x00e0, B:33:0x0107, B:34:0x0138, B:36:0x013e, B:37:0x0166, B:38:0x014f, B:40:0x0153, B:41:0x0160, B:44:0x0180, B:45:0x0185), top: B:12:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cf A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003b, B:14:0x00b2, B:16:0x00b8, B:19:0x00c0, B:22:0x00c5, B:24:0x00cf, B:25:0x0176, B:29:0x00d7, B:31:0x00e0, B:33:0x0107, B:34:0x0138, B:36:0x013e, B:37:0x0166, B:38:0x014f, B:40:0x0153, B:41:0x0160, B:44:0x0180, B:45:0x0185), top: B:12:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d7 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003b, B:14:0x00b2, B:16:0x00b8, B:19:0x00c0, B:22:0x00c5, B:24:0x00cf, B:25:0x0176, B:29:0x00d7, B:31:0x00e0, B:33:0x0107, B:34:0x0138, B:36:0x013e, B:37:0x0166, B:38:0x014f, B:40:0x0153, B:41:0x0160, B:44:0x0180, B:45:0x0185), top: B:12:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x013e A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003b, B:14:0x00b2, B:16:0x00b8, B:19:0x00c0, B:22:0x00c5, B:24:0x00cf, B:25:0x0176, B:29:0x00d7, B:31:0x00e0, B:33:0x0107, B:34:0x0138, B:36:0x013e, B:37:0x0166, B:38:0x014f, B:40:0x0153, B:41:0x0160, B:44:0x0180, B:45:0x0185), top: B:12:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014f A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003b, B:14:0x00b2, B:16:0x00b8, B:19:0x00c0, B:22:0x00c5, B:24:0x00cf, B:25:0x0176, B:29:0x00d7, B:31:0x00e0, B:33:0x0107, B:34:0x0138, B:36:0x013e, B:37:0x0166, B:38:0x014f, B:40:0x0153, B:41:0x0160, B:44:0x0180, B:45:0x0185), top: B:12:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Type inference failed for: r14v13, types: [ee1] */
    /* JADX WARN: Type inference failed for: r7v10, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(C4536hI0 c4536hI0, CS cs) {
        SH0 sh0;
        Object obj;
        int i;
        C4625he1 c4625he1;
        Object k;
        C4536hI0 c4536hI02;
        Throwable th;
        InterfaceC3872ee1 interfaceC3872ee1;
        Object y2;
        C4536hI0 c4536hI03;
        AbstractC1054Kd abstractC1054Kd;
        C0742Hd c0742Hd;
        String str;
        JSONObject jSONObject;
        c4536hI0.getClass();
        if (cs instanceof SH0) {
            sh0 = (SH0) cs;
            int i2 = sh0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sh0.V = i2 - Integer.MIN_VALUE;
                Object obj2 = sh0.T;
                obj = EnumC7579tT.N;
                i = sh0.V;
                boolean z2 = true;
                if (i != 0) {
                    LX2.c(obj2);
                    c4625he1 = c4536hI0.v;
                    sh0.Q = c4536hI0;
                    sh0.R = c4625he1;
                    sh0.V = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            c4536hI0 = sh0.S;
                            ?? r7 = sh0.R;
                            c4536hI02 = sh0.Q;
                            try {
                                LX2.c(obj2);
                                k = obj2;
                                c4625he1 = r7;
                                JSONObject g = c4536hI0.g((String) k);
                                C6909qm2 c6909qm2 = C6909qm2.a;
                                JSONObject put = g.put("have", C6909qm2.e);
                                sh0.Q = c4536hI02;
                                sh0.R = c4625he1;
                                sh0.S = null;
                                sh0.V = 3;
                                y2 = c4536hI02.y("/api/android/tools", put, sh0);
                                if (y2 != obj) {
                                    c4536hI03 = c4536hI02;
                                    C4625he1 c4625he12 = c4625he1;
                                    obj2 = y2;
                                    interfaceC3872ee1 = c4625he12;
                                    abstractC1054Kd = (AbstractC1054Kd) obj2;
                                    if (!(abstractC1054Kd instanceof C0742Hd)) {
                                    }
                                    if (c0742Hd != null) {
                                        jSONObject = c0742Hd.a;
                                        if (jSONObject.optBoolean("same")) {
                                        }
                                        obj = Boolean.valueOf(z2);
                                        ((C4625he1) interfaceC3872ee1).f(null);
                                    }
                                    File file = W5.a;
                                    if (!(abstractC1054Kd instanceof C0846Id)) {
                                    }
                                    W5.c("TOOLS fetch failed " + str);
                                    z2 = false;
                                    obj = Boolean.valueOf(z2);
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                interfaceC3872ee1 = r7;
                            }
                        } else {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = sh0.R;
                            c4536hI03 = sh0.Q;
                            try {
                                LX2.c(obj2);
                                abstractC1054Kd = (AbstractC1054Kd) obj2;
                                c0742Hd = !(abstractC1054Kd instanceof C0742Hd) ? (C0742Hd) abstractC1054Kd : null;
                                if (c0742Hd != null && c0742Hd.b != null) {
                                    jSONObject = c0742Hd.a;
                                    if (jSONObject.optBoolean("same")) {
                                        c4536hI03.getClass();
                                        if (p(jSONObject)) {
                                            AbstractC4084fU2.j((File) c4536hI03.u.getValue(), c0742Hd.b);
                                            File file2 = W5.a;
                                            C6909qm2 c6909qm22 = C6909qm2.a;
                                            W5.c("TOOLS installed n=" + C6909qm2.d.size() + " version=" + C6909qm2.e);
                                        } else {
                                            File file3 = W5.a;
                                            W5.c("TOOLS answer not usable ok=" + jSONObject.optBoolean("ok") + " action=" + jSONObject.optString("action"));
                                            z2 = false;
                                        }
                                    } else {
                                        C6909qm2 c6909qm23 = C6909qm2.a;
                                        z2 = C6909qm2.a();
                                    }
                                    obj = Boolean.valueOf(z2);
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return obj;
                                }
                                File file4 = W5.a;
                                if (!(abstractC1054Kd instanceof C0846Id)) {
                                    str = "unreachable " + ((C0846Id) abstractC1054Kd).b;
                                } else if (abstractC1054Kd instanceof C0950Jd) {
                                    str = "unverified ".concat(AbstractC4244g8.u(((C0950Jd) abstractC1054Kd).a));
                                } else {
                                    if (!(abstractC1054Kd instanceof C0742Hd)) {
                                        throw new RuntimeException();
                                    }
                                    str = "unsigned";
                                }
                                W5.c("TOOLS fetch failed " + str);
                                z2 = false;
                                obj = Boolean.valueOf(z2);
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return obj;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        ((C4625he1) interfaceC3872ee1).f(null);
                        throw th;
                    }
                    ?? r14 = sh0.R;
                    C4536hI0 c4536hI04 = sh0.Q;
                    LX2.c(obj2);
                    c4625he1 = r14;
                    c4536hI0 = c4536hI04;
                }
                IW1 iw1 = c4536hI0.b;
                sh0.Q = c4536hI0;
                sh0.R = c4625he1;
                sh0.S = c4536hI0;
                sh0.V = 2;
                k = iw1.k(sh0);
                if (k != obj) {
                    return obj;
                }
                c4536hI02 = c4536hI0;
                JSONObject g2 = c4536hI0.g((String) k);
                C6909qm2 c6909qm24 = C6909qm2.a;
                JSONObject put2 = g2.put("have", C6909qm2.e);
                sh0.Q = c4536hI02;
                sh0.R = c4625he1;
                sh0.S = null;
                sh0.V = 3;
                y2 = c4536hI02.y("/api/android/tools", put2, sh0);
                if (y2 != obj) {
                }
                return obj;
            }
        }
        sh0 = new SH0(c4536hI0, cs);
        Object obj22 = sh0.T;
        obj = EnumC7579tT.N;
        i = sh0.V;
        boolean z22 = true;
        if (i != 0) {
        }
        IW1 iw12 = c4536hI0.b;
        sh0.Q = c4536hI0;
        sh0.R = c4625he1;
        sh0.S = c4536hI0;
        sh0.V = 2;
        k = iw12.k(sh0);
        if (k != obj) {
        }
    }

    public static boolean p(JSONObject jSONObject) {
        Object rk1;
        String optString = jSONObject.optString("gz");
        if (optString.length() == 0) {
            return false;
        }
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(optString)));
            try {
                String str = new String(TX2.g(gZIPInputStream), GC.a);
                PZ2.s(gZIPInputStream, null);
                JSONObject jSONObject2 = new JSONObject(str);
                C6909qm2 c6909qm2 = C6909qm2.a;
                rk1 = Boolean.valueOf(C6909qm2.b(jSONObject.optString("toolsVersion"), jSONObject2.getJSONObject("tools"), jSONObject2.optJSONObject("texts")));
            } finally {
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069 A[Catch: all -> 0x0084, TRY_LEAVE, TryCatch #2 {all -> 0x0084, blocks: (B:24:0x0063, B:26:0x0069, B:29:0x0073, B:39:0x008a, B:41:0x0094, B:46:0x00a6), top: B:23:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(boolean z2, boolean z3, CS cs) {
        C2781aI0 c2781aI0;
        EnumC7579tT enumC7579tT;
        int i;
        C4625he1 c4625he1;
        C4536hI0 c4536hI0;
        InterfaceC3872ee1 interfaceC3872ee1;
        C0652Gg1 c0652Gg1;
        C3032bI0 c3032bI0;
        try {
            if (cs instanceof C2781aI0) {
                c2781aI0 = (C2781aI0) cs;
                int i2 = c2781aI0.W;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c2781aI0.W = i2 - Integer.MIN_VALUE;
                    Object obj = c2781aI0.U;
                    enumC7579tT = EnumC7579tT.N;
                    i = c2781aI0.W;
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    if (i != 0) {
                        LX2.c(obj);
                        c4625he1 = this.c;
                        c2781aI0.Q = this;
                        c2781aI0.R = c4625he1;
                        c2781aI0.S = z2;
                        c2781aI0.T = z3;
                        c2781aI0.W = 1;
                        if (c4625he1.d(c2781aI0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4536hI0 = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = (InterfaceC3872ee1) c2781aI0.Q;
                            try {
                                LX2.c(obj);
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return c0589Fq2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        z3 = c2781aI0.T;
                        z2 = c2781aI0.S;
                        C4625he1 c4625he12 = c2781aI0.R;
                        c4536hI0 = (C4536hI0) c2781aI0.Q;
                        LX2.c(obj);
                        c4625he1 = c4625he12;
                    }
                    int[] iArr = C0723Gy0.a;
                    if (C0723Gy0.c) {
                        M92 m92 = c4536hI0.r;
                        try {
                            m92.getClass();
                            m92.j(null, "Aapka access rok diya gaya hai. Agar galti lage to getmaya.online/contact pe baat karo.");
                            M92 m922 = c4536hI0.f;
                            EnumC4787iI0 enumC4787iI0 = EnumC4787iI0.S;
                            try {
                                m922.getClass();
                                m922.j(null, enumC4787iI0);
                            } catch (Throwable th2) {
                                th = th2;
                                th = th;
                                interfaceC3872ee1 = c4625he1;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    if (z2 && c4536hI0.f.getValue() != EnumC4787iI0.N && System.currentTimeMillis() - c4536hI0.d < 60000) {
                        c4625he1.f(null);
                        return c0589Fq2;
                    }
                    c0652Gg1 = C0652Gg1.O;
                    c3032bI0 = new C3032bI0(c4536hI0, z3, null);
                    c2781aI0.Q = c4625he1;
                    c2781aI0.R = null;
                    c2781aI0.W = 2;
                    if (KX2.h(c0652Gg1, c3032bI0, c2781aI0) != enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee1 = c4625he1;
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return c0589Fq2;
                }
            }
            int[] iArr2 = C0723Gy0.a;
            if (C0723Gy0.c) {
            }
            if (z2) {
            }
            c0652Gg1 = C0652Gg1.O;
            c3032bI0 = new C3032bI0(c4536hI0, z3, null);
            c2781aI0.Q = c4625he1;
            c2781aI0.R = null;
            c2781aI0.W = 2;
            if (KX2.h(c0652Gg1, c3032bI0, c2781aI0) != enumC7579tT) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
        c2781aI0 = new C2781aI0(this, cs);
        Object obj2 = c2781aI0.U;
        enumC7579tT = EnumC7579tT.N;
        i = c2781aI0.W;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
    }

    public final Object C(long j, CS cs) {
        Object B;
        M92 m92 = this.f;
        Object value = m92.getValue();
        EnumC4787iI0 enumC4787iI0 = EnumC4787iI0.P;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        return (((value == enumC4787iI0 || m92.getValue() == EnumC4787iI0.O) && System.currentTimeMillis() - this.d < j) || (B = B(this, false, cs, 3)) != EnumC7579tT.N) ? c0589Fq2 : B;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(CS cs) {
        C3282cI0 c3282cI0;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        C4536hI0 c4536hI0;
        String str;
        String str2;
        String str3;
        long j;
        InterfaceC8360wa2 E;
        InterfaceC8360wa2 E2;
        if (cs instanceof C3282cI0) {
            c3282cI0 = (C3282cI0) cs;
            int i2 = c3282cI0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3282cI0.V = i2 - Integer.MIN_VALUE;
                obj = c3282cI0.T;
                enumC7579tT = EnumC7579tT.N;
                i = c3282cI0.V;
                if (i != 0) {
                    LX2.c(obj);
                    int[] iArr = C0723Gy0.a;
                    if (C0723Gy0.c) {
                        return Boolean.FALSE;
                    }
                    String k = k();
                    IW1 iw1 = this.b;
                    c3282cI0.Q = this;
                    c3282cI0.R = k;
                    c3282cI0.V = 1;
                    Object n = iw1.n(c3282cI0);
                    if (n == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4536hI0 = this;
                    str = k;
                    obj = n;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j = c3282cI0.S;
                        str3 = c3282cI0.R;
                        str2 = (String) c3282cI0.Q;
                        LX2.c(obj);
                        C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                        String str4 = (String) c1727Qp1.N;
                        long longValue = ((Number) c1727Qp1.O).longValue();
                        E = E(j, str2, str3);
                        E2 = E(longValue, str2, str4);
                        long currentTimeMillis = System.currentTimeMillis();
                        if (!(E2 instanceof C7610ta2) && AbstractC6857qZ2.a(E2) > AbstractC6857qZ2.a(E)) {
                            E = E2;
                        }
                        boolean z2 = false;
                        if (E instanceof C7860ua2) {
                            C7860ua2 c7860ua2 = (C7860ua2) E;
                            if (!c7860ua2.c) {
                                long j2 = currentTimeMillis - c7860ua2.d;
                                if (j2 >= -120000 && j2 <= 604800000) {
                                    z2 = TX2.b(c7860ua2.a, "licensed") && AbstractC4315gP2.h(c7860ua2.b) == EnumC2336Wl2.P;
                                }
                            }
                        }
                        return Boolean.valueOf(z2);
                    }
                    str = c3282cI0.R;
                    c4536hI0 = (C4536hI0) c3282cI0.Q;
                    LX2.c(obj);
                }
                C7420sp2 c7420sp2 = (C7420sp2) obj;
                String str5 = (String) c7420sp2.N;
                long longValue2 = ((Number) c7420sp2.O).longValue();
                IW1 iw12 = c4536hI0.b;
                c3282cI0.Q = str;
                c3282cI0.R = str5;
                c3282cI0.S = longValue2;
                c3282cI0.V = 2;
                obj = AbstractC7070rQ2.i(new C4987j6(((FU) UU1.a(IW1.g, iw12.a).O).c(), 13), c3282cI0);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                str2 = str;
                str3 = str5;
                j = longValue2;
                C1727Qp1 c1727Qp12 = (C1727Qp1) obj;
                String str42 = (String) c1727Qp12.N;
                long longValue3 = ((Number) c1727Qp12.O).longValue();
                E = E(j, str2, str3);
                E2 = E(longValue3, str2, str42);
                long currentTimeMillis2 = System.currentTimeMillis();
                if (!(E2 instanceof C7610ta2)) {
                    E = E2;
                }
                boolean z22 = false;
                if (E instanceof C7860ua2) {
                }
                return Boolean.valueOf(z22);
            }
        }
        c3282cI0 = new C3282cI0(this, cs);
        obj = c3282cI0.T;
        enumC7579tT = EnumC7579tT.N;
        i = c3282cI0.V;
        if (i != 0) {
        }
        C7420sp2 c7420sp22 = (C7420sp2) obj;
        String str52 = (String) c7420sp22.N;
        long longValue22 = ((Number) c7420sp22.O).longValue();
        IW1 iw122 = c4536hI0.b;
        c3282cI0.Q = str;
        c3282cI0.R = str52;
        c3282cI0.S = longValue22;
        c3282cI0.V = 2;
        obj = AbstractC7070rQ2.i(new C4987j6(((FU) UU1.a(IW1.g, iw122.a).O).c(), 13), c3282cI0);
        if (obj != enumC7579tT) {
        }
    }

    public final String F() {
        EnumC4787iI0 enumC4787iI0 = (EnumC4787iI0) this.f.getValue();
        int[] iArr = C0723Gy0.a;
        boolean z2 = C0723Gy0.c;
        String str = this.t;
        if (z2 || enumC4787iI0 == EnumC4787iI0.S) {
            return "Aapka access rok diya gaya hai. Agar galti lage to getmaya.online/contact pe baat karo.";
        }
        if (enumC4787iI0 == EnumC4787iI0.T) {
            return "Maya ka naya version aa gaya hai. Update karke chalu ho jayegi — tumhara data, memories aur license sab waise ka waisa rahega.";
        }
        if (enumC4787iI0 == EnumC4787iI0.P) {
            return "Tumhara license to active hai, par server se live confirmation nahi mil paa raha 🥺 ek baar internet check karke dobara bolo, main turant kar dungi.";
        }
        if (enumC4787iI0 == EnumC4787iI0.N) {
            return "Ek second ruko, tumhara license check ho raha hai... phir se bolo na, main kar dungi.";
        }
        if (enumC4787iI0 == EnumC4787iI0.R) {
            return "Net nahi mil raha isliye license verify nahi ho paa raha 🥺 ek baar internet on karke dobara bolo, main turant kar dungi.";
        }
        EnumC4787iI0 enumC4787iI02 = EnumC4787iI0.Q;
        return (enumC4787iI0 == enumC4787iI02 && str.equals("clock_skew")) ? "Tumhare phone ki date/time galat hai isliye license verify nahi ho paa raha 🥺 Settings > Date & time me 'automatic' on kar do, phir dobara bolo." : (enumC4787iI0 == enumC4787iI02 && str.equals("bad_response")) ? "Server ka jawaab verify nahi ho paa raha — lagta hai net beech me kuch badal raha hai 🥺 Wifi ya mobile data switch karke dobara bolo na." : (enumC4787iI0 == enumC4787iI02 && str.equals("unbound")) ? "Tumhari key abhi kisi phone se linked nahi hai. App ki Upgrade screen pe key dobara daal do na, phir main sab kar dungi 🥺" : (enumC4787iI0 == enumC4787iI02 && str.equals("other_device")) ? "Ye key abhi dusre phone pe active hai. getmaya.online dashboard se us phone ko unlink karke yahan key daalo, phir main sab kar dungi 🥺" : enumC4787iI0 == enumC4787iI02 ? "Tumhara license ab valid nahi hai — getmaya.online pe check kar lo na, phir main sab kar dungi 🥺" : "License activate nahi hai isliye main abhi ye kaam nahi kar sakti. Sir, licence activate karo na — phir main sab kar dungi 🥺";
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(String str, CS cs) {
        C4034fI0 c4034fI0;
        int i;
        AbstractC1054Kd abstractC1054Kd;
        if (cs instanceof C4034fI0) {
            c4034fI0 = (C4034fI0) cs;
            int i2 = c4034fI0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4034fI0.S = i2 - Integer.MIN_VALUE;
                Object obj = c4034fI0.Q;
                Object obj2 = EnumC7579tT.N;
                i = c4034fI0.S;
                if (i != 0) {
                    LX2.c(obj);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("license_key", str);
                    jSONObject.put("device_id", k());
                    jSONObject.put("device_name", Build.MANUFACTURER + " " + Build.MODEL);
                    c4034fI0.S = 1;
                    obj = y("/api/license/verify-android", jSONObject, c4034fI0);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                abstractC1054Kd = (AbstractC1054Kd) obj;
                if (!(abstractC1054Kd instanceof C0846Id)) {
                    return C4188fu2.a;
                }
                if (abstractC1054Kd instanceof C0950Jd) {
                    return new C3937eu2(((C0950Jd) abstractC1054Kd).a == 2 ? "clock_skew" : "unverified", "");
                }
                if (!(abstractC1054Kd instanceof C0742Hd)) {
                    throw new RuntimeException();
                }
                JSONObject jSONObject2 = ((C0742Hd) abstractC1054Kd).a;
                return jSONObject2.optBoolean("success", false) ? C4439gu2.a : new C3937eu2(jSONObject2.optString("error", "rejected"), jSONObject2.optString("message", ""));
            }
        }
        c4034fI0 = new C4034fI0(this, cs);
        Object obj3 = c4034fI0.Q;
        Object obj22 = EnumC7579tT.N;
        i = c4034fI0.S;
        if (i != 0) {
        }
        abstractC1054Kd = (AbstractC1054Kd) obj3;
        if (!(abstractC1054Kd instanceof C0846Id)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(CS cs) {
        C4285gI0 c4285gI0;
        int i;
        C4536hI0 c4536hI0;
        Object rk1;
        String str;
        if (cs instanceof C4285gI0) {
            c4285gI0 = (C4285gI0) cs;
            int i2 = c4285gI0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4285gI0.T = i2 - Integer.MIN_VALUE;
                Object obj = c4285gI0.R;
                Object obj2 = EnumC7579tT.N;
                i = c4285gI0.T;
                EnumC4787iI0 enumC4787iI0 = EnumC4787iI0.S;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (this.f.getValue() != EnumC4787iI0.N) {
                        return c0589Fq2;
                    }
                    int[] iArr = C0723Gy0.a;
                    if (C0723Gy0.c) {
                        M92 m92 = this.f;
                        m92.getClass();
                        m92.j(null, enumC4787iI0);
                        return c0589Fq2;
                    }
                    try {
                        c4285gI0.Q = this;
                        c4285gI0.T = 1;
                        obj = j(c4285gI0);
                        if (obj == obj2) {
                            return obj2;
                        }
                        c4536hI0 = this;
                    } catch (Throwable th) {
                        th = th;
                        c4536hI0 = this;
                        rk1 = new RK1(th);
                        Object c1727Qp1 = new C1727Qp1("", Boolean.FALSE);
                        if (rk1 instanceof RK1) {
                        }
                        C1727Qp1 c1727Qp12 = (C1727Qp1) rk1;
                        str = (String) c1727Qp12.N;
                        boolean booleanValue = ((Boolean) c1727Qp12.O).booleanValue();
                        if (!TX2.b(str, "suspended")) {
                        }
                        return c0589Fq2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4536hI0 = c4285gI0.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        rk1 = new RK1(th);
                        Object c1727Qp13 = new C1727Qp1("", Boolean.FALSE);
                        if (rk1 instanceof RK1) {
                        }
                        C1727Qp1 c1727Qp122 = (C1727Qp1) rk1;
                        str = (String) c1727Qp122.N;
                        boolean booleanValue2 = ((Boolean) c1727Qp122.O).booleanValue();
                        if (!TX2.b(str, "suspended")) {
                        }
                        return c0589Fq2;
                    }
                }
                rk1 = (C1727Qp1) obj;
                Object c1727Qp132 = new C1727Qp1("", Boolean.FALSE);
                if (rk1 instanceof RK1) {
                    rk1 = c1727Qp132;
                }
                C1727Qp1 c1727Qp1222 = (C1727Qp1) rk1;
                str = (String) c1727Qp1222.N;
                boolean booleanValue22 = ((Boolean) c1727Qp1222.O).booleanValue();
                if (!TX2.b(str, "suspended")) {
                    M92 m922 = c4536hI0.f;
                    m922.getClass();
                    m922.j(null, enumC4787iI0);
                } else if (TX2.b(str, "licensed") && booleanValue22) {
                    M92 m923 = c4536hI0.f;
                    EnumC4787iI0 enumC4787iI02 = EnumC4787iI0.P;
                    m923.getClass();
                    m923.j(null, enumC4787iI02);
                }
                return c0589Fq2;
            }
        }
        c4285gI0 = new C4285gI0(this, cs);
        Object obj3 = c4285gI0.R;
        Object obj22 = EnumC7579tT.N;
        i = c4285gI0.T;
        EnumC4787iI0 enumC4787iI03 = EnumC4787iI0.S;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        rk1 = (C1727Qp1) obj3;
        Object c1727Qp1322 = new C1727Qp1("", Boolean.FALSE);
        if (rk1 instanceof RK1) {
        }
        C1727Qp1 c1727Qp12222 = (C1727Qp1) rk1;
        str = (String) c1727Qp12222.N;
        boolean booleanValue222 = ((Boolean) c1727Qp12222.O).booleanValue();
        if (!TX2.b(str, "suspended")) {
        }
        return c0589Fq22;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, CS cs) {
        EH0 eh0;
        int i;
        C4536hI0 c4536hI0;
        AbstractC4690hu2 abstractC4690hu2;
        AbstractC4690hu2 abstractC4690hu22;
        F82 d;
        if (cs instanceof EH0) {
            eh0 = (EH0) cs;
            int i2 = eh0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eh0.U = i2 - Integer.MIN_VALUE;
                Object obj = eh0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = eh0.U;
                if (i != 0) {
                    LX2.c(obj);
                    String upperCase = AbstractC1564Pa2.s0(str).toString().toUpperCase(Locale.ROOT);
                    eh0.Q = this;
                    eh0.R = str;
                    eh0.U = 1;
                    obj = G(upperCase, eh0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4536hI0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            abstractC4690hu22 = (AbstractC4690hu2) eh0.Q;
                            LX2.c(obj);
                            return abstractC4690hu22;
                        }
                        abstractC4690hu22 = (AbstractC4690hu2) eh0.R;
                        c4536hI0 = (C4536hI0) eh0.Q;
                        LX2.c(obj);
                        M92 m92 = c4536hI0.r;
                        m92.getClass();
                        m92.j(null, "");
                        d = KX2.d(c4536hI0.e, null, 0, new FH0(c4536hI0, null), 3);
                        eh0.Q = abstractC4690hu22;
                        eh0.R = null;
                        eh0.U = 3;
                        if (d.r0(eh0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return abstractC4690hu22;
                    }
                    str = (String) eh0.R;
                    c4536hI0 = (C4536hI0) eh0.Q;
                    LX2.c(obj);
                }
                abstractC4690hu2 = (AbstractC4690hu2) obj;
                if (abstractC4690hu2 instanceof C4439gu2) {
                    if (abstractC4690hu2 instanceof C3937eu2) {
                        return abstractC4690hu2;
                    }
                    boolean z2 = abstractC4690hu2 instanceof C4188fu2;
                    return abstractC4690hu2;
                }
                IW1 iw1 = c4536hI0.b;
                String upperCase2 = AbstractC1564Pa2.s0(str).toString().toUpperCase(Locale.ROOT);
                long currentTimeMillis = System.currentTimeMillis();
                eh0.Q = c4536hI0;
                eh0.R = abstractC4690hu2;
                eh0.U = 2;
                if (iw1.N(upperCase2, currentTimeMillis, eh0) == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC4690hu22 = abstractC4690hu2;
                M92 m922 = c4536hI0.r;
                m922.getClass();
                m922.j(null, "");
                d = KX2.d(c4536hI0.e, null, 0, new FH0(c4536hI0, null), 3);
                eh0.Q = abstractC4690hu22;
                eh0.R = null;
                eh0.U = 3;
                if (d.r0(eh0) == enumC7579tT) {
                }
                return abstractC4690hu22;
            }
        }
        eh0 = new EH0(this, cs);
        Object obj2 = eh0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = eh0.U;
        if (i != 0) {
        }
        abstractC4690hu2 = (AbstractC4690hu2) obj2;
        if (abstractC4690hu2 instanceof C4439gu2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, CS cs) {
        JH0 jh0;
        int i;
        EnumC4787iI0 enumC4787iI0;
        C4536hI0 c4536hI0;
        boolean b;
        EnumC4787iI0 enumC4787iI02;
        Object rk1;
        String name;
        if (cs instanceof JH0) {
            jh0 = (JH0) cs;
            int i2 = jh0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jh0.U = i2 - Integer.MIN_VALUE;
                Object obj = jh0.S;
                Object obj2 = EnumC7579tT.N;
                i = jh0.U;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                enumC4787iI0 = EnumC4787iI0.S;
                if (i != 0) {
                    LX2.c(obj);
                    int[] iArr = C0723Gy0.a;
                    if (C0723Gy0.c) {
                        M92 m92 = this.f;
                        m92.getClass();
                        m92.j(null, enumC4787iI0);
                        return c0589Fq2;
                    }
                    jh0.Q = this;
                    jh0.R = str;
                    jh0.U = 1;
                    obj = j(jh0);
                    if (obj == obj2) {
                        return obj2;
                    }
                    c4536hI0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = jh0.R;
                    c4536hI0 = jh0.Q;
                    LX2.c(obj);
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                String str2 = (String) c1727Qp1.N;
                boolean booleanValue = ((Boolean) c1727Qp1.O).booleanValue();
                long j = c4536hI0.m;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                boolean z2 = j <= 0 && elapsedRealtime >= j && elapsedRealtime - j < 2700000;
                b = TX2.b(str2, "suspended");
                enumC4787iI02 = EnumC4787iI0.R;
                if (!b) {
                    enumC4787iI0 = (TX2.b(str2, "licensed") && (booleanValue || z2)) ? EnumC4787iI0.P : TX2.b(str2, "licensed") ? enumC4787iI02 : str.length() == 0 ? EnumC4787iI0.O : EnumC4787iI0.Q;
                }
                if (enumC4787iI0 == enumC4787iI02 && c4536hI0.l == 0) {
                    c4536hI0.l = BU2.f(SystemClock.elapsedRealtime(), 1L);
                    try {
                        rk1 = DU2.d(c4536hI0.a);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    EnumC1274Mg0 enumC1274Mg0 = (EnumC1274Mg0) rk1;
                    File file = W5.a;
                    W5.c("LICENCE offline kind=" + c4536hI0.h.getValue() + " phone=" + ((enumC1274Mg0 != null || (name = enumC1274Mg0.name()) == null) ? "unknown" : name.toLowerCase(Locale.ROOT)));
                }
                M92 m922 = c4536hI0.f;
                m922.getClass();
                m922.j(null, enumC4787iI0);
                return c0589Fq2;
            }
        }
        jh0 = new JH0(this, cs);
        Object obj3 = jh0.S;
        Object obj22 = EnumC7579tT.N;
        i = jh0.U;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        enumC4787iI0 = EnumC4787iI0.S;
        if (i != 0) {
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) obj3;
        String str22 = (String) c1727Qp12.N;
        boolean booleanValue2 = ((Boolean) c1727Qp12.O).booleanValue();
        long j2 = c4536hI0.m;
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (j2 <= 0) {
        }
        b = TX2.b(str22, "suspended");
        enumC4787iI02 = EnumC4787iI0.R;
        if (!b) {
        }
        if (enumC4787iI0 == enumC4787iI02) {
            c4536hI0.l = BU2.f(SystemClock.elapsedRealtime(), 1L);
            rk1 = DU2.d(c4536hI0.a);
            if (rk1 instanceof RK1) {
            }
            EnumC1274Mg0 enumC1274Mg02 = (EnumC1274Mg0) rk1;
            File file2 = W5.a;
            if (enumC1274Mg02 != null) {
            }
            W5.c("LICENCE offline kind=" + c4536hI0.h.getValue() + " phone=" + ((enumC1274Mg02 != null || (name = enumC1274Mg02.name()) == null) ? "unknown" : name.toLowerCase(Locale.ROOT)));
        }
        M92 m9222 = c4536hI0.f;
        m9222.getClass();
        m9222.j(null, enumC4787iI0);
        return c0589Fq22;
    }

    public final void f(int i, String str) {
        int[] iArr = C0723Gy0.a;
        if (C0723Gy0.c) {
            M92 m92 = this.f;
            EnumC4787iI0 enumC4787iI0 = EnumC4787iI0.S;
            m92.getClass();
            m92.j(null, enumC4787iI0);
            return;
        }
        this.t = i == 2 ? "clock_skew" : "bad_response";
        if (str.length() == 0) {
            M92 m922 = this.r;
            m922.getClass();
            m922.j(null, "");
            M92 m923 = this.f;
            EnumC4787iI0 enumC4787iI02 = EnumC4787iI0.O;
            m923.getClass();
            m923.j(null, enumC4787iI02);
            return;
        }
        M92 m924 = this.r;
        String w2 = w();
        m924.getClass();
        m924.j(null, w2);
        M92 m925 = this.f;
        EnumC4787iI0 enumC4787iI03 = EnumC4787iI0.Q;
        m925.getClass();
        m925.j(null, enumC4787iI03);
    }

    public final JSONObject g(String str) {
        JSONObject jSONObject = new JSONObject();
        if (str.length() > 0) {
            jSONObject.put("license_key", str);
        }
        jSONObject.put("device_id", k());
        jSONObject.put("device_name", Build.MANUFACTURER + " " + Build.MODEL);
        jSONObject.put("app_version", "5.2.67");
        int[] iArr = C0723Gy0.a;
        String d = C0723Gy0.d(this.a);
        if (d == null) {
            d = "";
        }
        jSONObject.put("signature_hash", d);
        jSONObject.put("tamper", C0723Gy0.c);
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005d A[PHI: r6
      0x005d: PHI (r6v8 java.lang.Object) = (r6v7 java.lang.Object), (r6v1 java.lang.Object) binds: [B:17:0x005a, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(CS cs) {
        KH0 kh0;
        int i;
        C4536hI0 c4536hI0;
        if (cs instanceof KH0) {
            kh0 = (KH0) cs;
            int i2 = kh0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kh0.T = i2 - Integer.MIN_VALUE;
                Object obj = kh0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = kh0.T;
                if (i != 0) {
                    LX2.c(obj);
                    kh0.Q = this;
                    kh0.T = 1;
                    obj = this.b.k(kh0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4536hI0 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4536hI0 = kh0.Q;
                    LX2.c(obj);
                }
                JSONObject g = c4536hI0.g((String) obj);
                kh0.Q = null;
                kh0.T = 2;
                obj = c4536hI0.y("/api/android/bootstrap", g, kh0);
                return obj != enumC7579tT ? enumC7579tT : obj;
            }
        }
        kh0 = new KH0(this, cs);
        Object obj2 = kh0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = kh0.T;
        if (i != 0) {
        }
        JSONObject g2 = c4536hI0.g((String) obj2);
        kh0.Q = null;
        kh0.T = 2;
        obj2 = c4536hI0.y("/api/android/bootstrap", g2, kh0);
        if (obj2 != enumC7579tT2) {
        }
    }

    public final Object i(C0742Hd c0742Hd, DS ds) {
        String str = c0742Hd.b;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (str == null) {
            return c0589Fq2;
        }
        Object c = DT2.c(UU1.a(IW1.g, this.b.a), new C6844qW1(str, System.currentTimeMillis(), SystemClock.elapsedRealtime(), null), ds);
        return c == EnumC7579tT.N ? c : c0589Fq2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable j(CS cs) {
        MH0 mh0;
        int i;
        C4536hI0 c4536hI0;
        String str;
        if (cs instanceof MH0) {
            mh0 = (MH0) cs;
            int i2 = mh0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mh0.T = i2 - Integer.MIN_VALUE;
                Object obj = mh0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = mh0.T;
                if (i != 0) {
                    LX2.c(obj);
                    mh0.Q = this;
                    mh0.T = 1;
                    obj = this.b.n(mh0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4536hI0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4536hI0 = mh0.Q;
                    LX2.c(obj);
                }
                C7420sp2 c7420sp2 = (C7420sp2) obj;
                str = (String) c7420sp2.N;
                long longValue = ((Number) c7420sp2.O).longValue();
                long longValue2 = ((Number) c7420sp2.P).longValue();
                if (str.length() != 0) {
                    return new C1727Qp1("", Boolean.FALSE);
                }
                C0868Ii1 c0868Ii1 = UY1.a;
                JSONObject e = UY1.e(str, c4536hI0.k());
                if (e == null) {
                    return new C1727Qp1("", Boolean.FALSE);
                }
                if (TX2.b(e.optString("action"), "suspended")) {
                    return new C1727Qp1("suspended", Boolean.FALSE);
                }
                SecureRandom secureRandom = AbstractC5036jI0.a;
                long optLong = e.optLong("graceExp", 0L);
                long currentTimeMillis = System.currentTimeMillis();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                boolean z2 = false;
                if (optLong > 0 && longValue > 0 && optLong > longValue) {
                    long j = longValue + 2700000;
                    if (optLong >= j) {
                        optLong = j;
                    }
                    long j2 = elapsedRealtime - longValue2;
                    if (j2 >= 0) {
                        currentTimeMillis = longValue + j2;
                    }
                    z2 = currentTimeMillis < optLong;
                }
                return new C1727Qp1(e.optString("entitlement", "free"), Boolean.valueOf(z2));
            }
        }
        mh0 = new MH0(this, cs);
        Object obj2 = mh0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = mh0.T;
        if (i != 0) {
        }
        C7420sp2 c7420sp22 = (C7420sp2) obj2;
        str = (String) c7420sp22.N;
        long longValue3 = ((Number) c7420sp22.O).longValue();
        long longValue22 = ((Number) c7420sp22.P).longValue();
        if (str.length() != 0) {
        }
    }

    public final String k() {
        String string = Settings.Secure.getString(this.a.getContentResolver(), "android_id");
        return string == null ? "unknown" : string;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(long j, CS cs) {
        NH0 nh0;
        int i;
        C4536hI0 c4536hI0;
        if (cs instanceof NH0) {
            nh0 = (NH0) cs;
            int i2 = nh0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nh0.T = i2 - Integer.MIN_VALUE;
                Object obj = nh0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = nh0.T;
                if (i != 0) {
                    LX2.c(obj);
                    M92 m92 = this.f;
                    boolean z2 = m92.getValue() == EnumC4787iI0.N;
                    if (z2 || m92.getValue() == EnumC4787iI0.R || m92.getValue() == EnumC4787iI0.Q) {
                        KX2.d(this.e, null, 0, new OH0(this, null), 3);
                    }
                    if (!z2) {
                        return m92.getValue();
                    }
                    QH0 qh0 = new QH0(this, null);
                    nh0.Q = this;
                    nh0.T = 1;
                    if (AbstractC6067nP2.e(j, qh0, nh0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4536hI0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4536hI0 = nh0.Q;
                    LX2.c(obj);
                }
                return c4536hI0.f.getValue();
            }
        }
        nh0 = new NH0(this, cs);
        Object obj2 = nh0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = nh0.T;
        if (i != 0) {
        }
        return c4536hI0.f.getValue();
    }

    public final Object n(CS cs) {
        return KX2.h(AbstractC7349sY.b, new RH0(this, null), cs);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:(1:(1:(5:13|14|15|(1:17)|18)(2:20|21))(4:22|23|24|18))(5:25|26|27|28|(1:30)(2:31|(2:33|34)(2:35|(4:37|38|(2:46|(4:48|(1:50)(1:55)|51|(1:53)(2:54|24))(2:56|(5:58|(1:61)|62|(5:64|65|(1:67)(2:71|(1:73)(1:74))|68|(1:70))|(2:78|(1:80)(3:81|15|(0))))))(3:42|(1:44)|45)|18)(2:82|83)))))(1:84))(4:90|(1:92)|93|(1:95)(1:96))|85|86|(1:88)(3:89|28|(0)(0))))|98|6|7|(0)(0)|85|86|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01ed A[Catch: Exception -> 0x01fa, TryCatch #0 {Exception -> 0x01fa, blocks: (B:14:0x003b, B:15:0x01e7, B:17:0x01ed, B:23:0x004a, B:24:0x0122, B:26:0x0053, B:28:0x00a3, B:31:0x00aa, B:33:0x00ae, B:35:0x00b6, B:37:0x00ba, B:40:0x00d3, B:42:0x00d9, B:45:0x00e7, B:46:0x00f9, B:48:0x00ff, B:51:0x010d, B:56:0x012c, B:58:0x0135, B:61:0x0153, B:62:0x0155, B:64:0x0192, B:67:0x0198, B:68:0x01a5, B:70:0x01b3, B:71:0x019b, B:73:0x01a1, B:76:0x01c1, B:78:0x01c5, B:82:0x01f4, B:83:0x01f9, B:86:0x008f), top: B:7:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa A[Catch: Exception -> 0x01fa, TryCatch #0 {Exception -> 0x01fa, blocks: (B:14:0x003b, B:15:0x01e7, B:17:0x01ed, B:23:0x004a, B:24:0x0122, B:26:0x0053, B:28:0x00a3, B:31:0x00aa, B:33:0x00ae, B:35:0x00b6, B:37:0x00ba, B:40:0x00d3, B:42:0x00d9, B:45:0x00e7, B:46:0x00f9, B:48:0x00ff, B:51:0x010d, B:56:0x012c, B:58:0x0135, B:61:0x0153, B:62:0x0155, B:64:0x0192, B:67:0x0198, B:68:0x01a5, B:70:0x01b3, B:71:0x019b, B:73:0x01a1, B:76:0x01c1, B:78:0x01c5, B:82:0x01f4, B:83:0x01f9, B:86:0x008f), top: B:7:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(CS cs) {
        TH0 th0;
        EnumC7579tT enumC7579tT;
        int i;
        C4536hI0 c4536hI0;
        Object y2;
        String str;
        AbstractC1054Kd abstractC1054Kd;
        String str2;
        C4536hI0 c4536hI02;
        C4536hI0 c4536hI03;
        if (cs instanceof TH0) {
            th0 = (TH0) cs;
            int i2 = th0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                th0.U = i2 - Integer.MIN_VALUE;
                Object obj = th0.S;
                enumC7579tT = EnumC7579tT.N;
                i = th0.U;
                EnumC4787iI0 enumC4787iI0 = EnumC4787iI0.S;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                String str3 = "Aapka access rok diya gaya hai. Agar galti lage to getmaya.online/contact pe baat karo.";
                if (i != 0) {
                    LX2.c(obj);
                    int[] iArr = C0723Gy0.a;
                    if (C0723Gy0.c) {
                        M92 m92 = this.r;
                        m92.getClass();
                        m92.j(null, "Aapka access rok diya gaya hai. Agar galti lage to getmaya.online/contact pe baat karo.");
                        M92 m922 = this.f;
                        m922.getClass();
                        m922.j(null, enumC4787iI0);
                    }
                    IW1 iw1 = this.b;
                    th0.Q = this;
                    th0.U = 1;
                    obj = iw1.k(th0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4536hI0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                c4536hI03 = th0.Q;
                                LX2.c(obj);
                                M92 m923 = c4536hI03.f;
                                m923.getClass();
                                m923.j(null, enumC4787iI0);
                                return c0589Fq2;
                            }
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c4536hI02 = th0.Q;
                            LX2.c(obj);
                            int[] iArr2 = C0723Gy0.a;
                            if (!C0723Gy0.c) {
                                c4536hI02.m = SystemClock.elapsedRealtime();
                            }
                            return c0589Fq2;
                        }
                        String str4 = th0.R;
                        C4536hI0 c4536hI04 = th0.Q;
                        LX2.c(obj);
                        str = str4;
                        c4536hI0 = c4536hI04;
                        abstractC1054Kd = (AbstractC1054Kd) obj;
                        if (!(abstractC1054Kd instanceof C0846Id)) {
                            return c0589Fq2;
                        }
                        if (abstractC1054Kd instanceof C0950Jd) {
                            c4536hI0.f(((C0950Jd) abstractC1054Kd).a, str);
                            return c0589Fq2;
                        }
                        if (!(abstractC1054Kd instanceof C0742Hd)) {
                            throw new RuntimeException();
                        }
                        C0742Hd c0742Hd = (C0742Hd) abstractC1054Kd;
                        c4536hI0.x();
                        JSONObject jSONObject = c0742Hd.a;
                        String optString = jSONObject.optString("action");
                        c4536hI0.m = 0L;
                        if (TX2.b(optString, "suspended") && C2566Yr0.w(jSONObject)) {
                            M92 m924 = c4536hI0.r;
                            String optString2 = jSONObject.optString("reason");
                            if (AbstractC2396Xa2.p(optString2)) {
                                optString2 = "Maya ka naya version aa gaya hai. Update karke chalu ho jayegi — tumhara data, memories aur license sab waise ka waisa rahega.";
                            }
                            m924.getClass();
                            m924.j(null, optString2);
                            M92 m925 = c4536hI0.f;
                            EnumC4787iI0 enumC4787iI02 = EnumC4787iI0.T;
                            m925.getClass();
                            m925.j(null, enumC4787iI02);
                        } else if (TX2.b(optString, "suspended")) {
                            M92 m926 = c4536hI0.r;
                            String optString3 = jSONObject.optString("reason");
                            if (!AbstractC2396Xa2.p(optString3)) {
                                str3 = optString3;
                            }
                            m926.getClass();
                            m926.j(null, str3);
                            th0.Q = c4536hI0;
                            th0.R = null;
                            th0.U = 3;
                            if (c4536hI0.i(c0742Hd, th0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c4536hI03 = c4536hI0;
                            M92 m9232 = c4536hI03.f;
                            m9232.getClass();
                            m9232.j(null, enumC4787iI0);
                        } else if (jSONObject.optBoolean("ok", false)) {
                            boolean b = TX2.b(jSONObject.optString("entitlement"), "licensed");
                            M92 m927 = c4536hI0.n;
                            EnumC2336Wl2 h = AbstractC4315gP2.h(jSONObject.optString("tier"));
                            if (h == EnumC2336Wl2.N && b) {
                                h = EnumC2336Wl2.O;
                            }
                            m927.getClass();
                            m927.j(null, h);
                            c4536hI0.o = true;
                            c4536hI0.t = jSONObject.optString("reason", "");
                            C3290cK0 c3290cK0 = AbstractC3541dK0.a;
                            AbstractC3541dK0.a(c4536hI0.a, jSONObject.optJSONObject("live"));
                            C2210Vg0 c2210Vg0 = C6887qh0.a;
                            C6887qh0.c(c4536hI0.a, jSONObject.optJSONObject("textModels"));
                            C0481Ep2 c0481Ep2 = AbstractC0169Bp2.a;
                            AbstractC0169Bp2.a(c4536hI0.a, jSONObject.optJSONObject("turn"));
                            int[] iArr3 = C0723Gy0.a;
                            if (!C0723Gy0.c) {
                                M92 m928 = c4536hI0.f;
                                EnumC4787iI0 enumC4787iI03 = EnumC4787iI0.Q;
                                EnumC4787iI0 enumC4787iI04 = b ? EnumC4787iI0.P : str.length() == 0 ? EnumC4787iI0.O : enumC4787iI03;
                                m928.getClass();
                                m928.j(null, enumC4787iI04);
                                if (c4536hI0.f.getValue() == enumC4787iI03) {
                                    M92 m929 = c4536hI0.r;
                                    String w2 = c4536hI0.w();
                                    m929.getClass();
                                    m929.j(null, w2);
                                }
                            }
                            if (b && (str2 = c0742Hd.b) != null) {
                                IW1 iw12 = c4536hI0.b;
                                long currentTimeMillis = System.currentTimeMillis();
                                th0.Q = c4536hI0;
                                th0.R = null;
                                th0.U = 4;
                                if (DT2.c(UU1.a(IW1.g, iw12.a), new C5844mW1(str2, currentTimeMillis, null), th0) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c4536hI02 = c4536hI0;
                                int[] iArr22 = C0723Gy0.a;
                                if (!C0723Gy0.c) {
                                }
                            }
                        }
                        return c0589Fq2;
                    }
                    c4536hI0 = th0.Q;
                    LX2.c(obj);
                }
                String str5 = (String) obj;
                JSONObject g = c4536hI0.g(str5);
                th0.Q = c4536hI0;
                th0.R = str5;
                th0.U = 2;
                y2 = c4536hI0.y("/api/android/heartbeat", g, th0);
                if (y2 != enumC7579tT) {
                    return enumC7579tT;
                }
                str = str5;
                obj = y2;
                abstractC1054Kd = (AbstractC1054Kd) obj;
                if (!(abstractC1054Kd instanceof C0846Id)) {
                }
            }
        }
        th0 = new TH0(this, cs);
        Object obj2 = th0.S;
        enumC7579tT = EnumC7579tT.N;
        i = th0.U;
        EnumC4787iI0 enumC4787iI05 = EnumC4787iI0.S;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        String str32 = "Aapka access rok diya gaya hai. Agar galti lage to getmaya.online/contact pe baat karo.";
        if (i != 0) {
        }
        String str52 = (String) obj2;
        JSONObject g2 = c4536hI0.g(str52);
        th0.Q = c4536hI0;
        th0.R = str52;
        th0.U = 2;
        y2 = c4536hI0.y("/api/android/heartbeat", g2, th0);
        if (y2 != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(CS cs) {
        UH0 uh0;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        C4536hI0 c4536hI0;
        String str;
        long j;
        if (cs instanceof UH0) {
            uh0 = (UH0) cs;
            int i2 = uh0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uh0.U = i2 - Integer.MIN_VALUE;
                obj = uh0.S;
                enumC7579tT = EnumC7579tT.N;
                i = uh0.U;
                if (i != 0) {
                    LX2.c(obj);
                    uh0.Q = this;
                    uh0.U = 1;
                    obj = this.b.n(uh0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4536hI0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j = uh0.R;
                        str = (String) uh0.Q;
                        LX2.c(obj);
                        C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                        String str2 = (String) c1727Qp1.N;
                        return (str2.length() <= 0 || ((Number) c1727Qp1.O).longValue() <= j) ? str : str2;
                    }
                    c4536hI0 = (C4536hI0) uh0.Q;
                    LX2.c(obj);
                }
                C7420sp2 c7420sp2 = (C7420sp2) obj;
                String str3 = (String) c7420sp2.N;
                long longValue = ((Number) c7420sp2.O).longValue();
                IW1 iw1 = c4536hI0.b;
                uh0.Q = str3;
                uh0.R = longValue;
                uh0.U = 2;
                obj = AbstractC7070rQ2.i(new C4987j6(((FU) UU1.a(IW1.g, iw1.a).O).c(), 13), uh0);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                str = str3;
                j = longValue;
                C1727Qp1 c1727Qp12 = (C1727Qp1) obj;
                String str22 = (String) c1727Qp12.N;
                if (str22.length() <= 0) {
                    return str;
                }
            }
        }
        uh0 = new UH0(this, cs);
        obj = uh0.S;
        enumC7579tT = EnumC7579tT.N;
        i = uh0.U;
        if (i != 0) {
        }
        C7420sp2 c7420sp22 = (C7420sp2) obj;
        String str32 = (String) c7420sp22.N;
        long longValue2 = ((Number) c7420sp22.O).longValue();
        IW1 iw12 = c4536hI0.b;
        uh0.Q = str32;
        uh0.R = longValue2;
        uh0.U = 2;
        obj = AbstractC7070rQ2.i(new C4987j6(((FU) UU1.a(IW1.g, iw12.a).O).c(), 13), uh0);
        if (obj != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(CS cs) {
        VH0 vh0;
        int i;
        C4536hI0 c4536hI0;
        if (cs instanceof VH0) {
            vh0 = (VH0) cs;
            int i2 = vh0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vh0.T = i2 - Integer.MIN_VALUE;
                Object obj = vh0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = vh0.T;
                if (i != 0) {
                    LX2.c(obj);
                    M92 m92 = this.f;
                    if (m92.getValue() != EnumC4787iI0.N) {
                        if (m92.getValue() == EnumC4787iI0.R || m92.getValue() == EnumC4787iI0.Q) {
                            KX2.d(this.e, null, 0, new WH0(this, null), 3);
                        }
                        return Boolean.valueOf(s());
                    }
                    vh0.Q = this;
                    vh0.T = 1;
                    if (l(500L, vh0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4536hI0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4536hI0 = vh0.Q;
                    LX2.c(obj);
                }
                return Boolean.valueOf(c4536hI0.s());
            }
        }
        vh0 = new VH0(this, cs);
        Object obj2 = vh0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = vh0.T;
        if (i != 0) {
        }
        return Boolean.valueOf(c4536hI0.s());
    }

    public final boolean s() {
        if (this.f.getValue() == EnumC4787iI0.P) {
            int[] iArr = C0723Gy0.a;
            if (!C0723Gy0.c) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(CS cs) {
        XH0 xh0;
        int i;
        C4536hI0 c4536hI0;
        if (cs instanceof XH0) {
            xh0 = (XH0) cs;
            int i2 = xh0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xh0.T = i2 - Integer.MIN_VALUE;
                Object obj = xh0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = xh0.T;
                if (i != 0) {
                    LX2.c(obj);
                    xh0.Q = this;
                    xh0.T = 1;
                    if (l(2500L, xh0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4536hI0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4536hI0 = xh0.Q;
                    LX2.c(obj);
                }
                return Boolean.valueOf(c4536hI0.s());
            }
        }
        xh0 = new XH0(this, cs);
        Object obj2 = xh0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = xh0.T;
        if (i != 0) {
        }
        return Boolean.valueOf(c4536hI0.s());
    }

    public final EnumC2336Wl2 u() {
        if (this.o) {
            int[] iArr = C0723Gy0.a;
            if (!C0723Gy0.c) {
                return (EnumC2336Wl2) this.n.getValue();
            }
        }
        return null;
    }

    public final boolean v() {
        String str;
        C6909qm2 c6909qm2 = C6909qm2.a;
        if (C6909qm2.a()) {
            return true;
        }
        if (!this.b.v() || (str = AbstractC4084fU2.g((File) this.u.getValue(), new C3071bS(1, 4)).a) == null) {
            return false;
        }
        C0868Ii1 c0868Ii1 = UY1.a;
        JSONObject e = UY1.e(str, k());
        if (e == null) {
            return false;
        }
        return p(e);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String w() {
        String str = this.t;
        switch (str.hashCode()) {
            case -1166704837:
                return !str.equals("bad_response") ? "" : "We couldn't verify the reply from our servers, so Maya has stayed locked rather than trusting it. This usually means something on the network is intercepting traffic — try a different Wi-Fi or mobile data. If it keeps happening, contact us from getmaya.online/contact.";
            case -293117307:
                if (str.equals("unbound")) {
                    return "This key isn't linked to any phone right now. Enter it below to bind it to this one.";
                }
                break;
            case 24665195:
                if (str.equals("inactive")) {
                    return "This license has been deactivated. Contact us from getmaya.online/contact.";
                }
                break;
            case 513706597:
                if (str.equals("other_device")) {
                    return "This key is active on another phone. Unlink that phone from your dashboard on getmaya.online, then enter the key here.";
                }
                break;
            case 1090001563:
                if (str.equals("clock_skew")) {
                    return "This phone's date and time are wrong, so our reply looked expired to it and Maya stayed locked rather than guessing. Open Settings > Date & time and turn on automatic date/time (and automatic time zone), then try again.";
                }
                break;
        }
    }

    public final void x() {
        M92 m92 = this.h;
        m92.getClass();
        m92.j(null, "");
        long j = this.l;
        if (j == 0) {
            return;
        }
        this.l = 0L;
        long elapsedRealtime = (SystemClock.elapsedRealtime() - j) / 1000;
        File file = W5.a;
        W5.c("LICENCE back after_s=" + elapsedRealtime);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(String str, JSONObject jSONObject, CS cs) {
        YH0 yh0;
        int i;
        C4536hI0 c4536hI0;
        AbstractC1054Kd abstractC1054Kd;
        if (cs instanceof YH0) {
            yh0 = (YH0) cs;
            int i2 = yh0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yh0.T = i2 - Integer.MIN_VALUE;
                YH0 yh02 = yh0;
                Object obj = yh02.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = yh02.T;
                if (i != 0) {
                    LX2.c(obj);
                    C0868Ii1 c0868Ii1 = UY1.a;
                    String k = k();
                    yh02.Q = this;
                    yh02.T = 1;
                    obj = UY1.d(str, jSONObject, k, 45000L, yh02, 120);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4536hI0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4536hI0 = yh02.Q;
                    LX2.c(obj);
                }
                abstractC1054Kd = (AbstractC1054Kd) obj;
                if ((abstractC1054Kd instanceof C0742Hd) && ((C0742Hd) abstractC1054Kd).b != null) {
                    c4536hI0.b.x();
                }
                return abstractC1054Kd;
            }
        }
        yh0 = new YH0(this, cs);
        YH0 yh022 = yh0;
        Object obj2 = yh022.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = yh022.T;
        if (i != 0) {
        }
        abstractC1054Kd = (AbstractC1054Kd) obj2;
        if (abstractC1054Kd instanceof C0742Hd) {
            c4536hI0.b.x();
        }
        return abstractC1054Kd;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(CS cs) {
        ZH0 zh0;
        int i;
        C4536hI0 c4536hI0;
        C4536hI0 c4536hI02;
        if (cs instanceof ZH0) {
            zh0 = (ZH0) cs;
            int i2 = zh0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zh0.T = i2 - Integer.MIN_VALUE;
                Object obj = zh0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = zh0.T;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    zh0.Q = this;
                    zh0.T = 1;
                    if (B(this, true, zh0, 2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4536hI0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4536hI02 = zh0.Q;
                        try {
                            LX2.c(obj);
                            M92 m92 = c4536hI02.j;
                            Boolean bool = Boolean.FALSE;
                            m92.getClass();
                            m92.j(null, bool);
                            return c0589Fq2;
                        } catch (Throwable th) {
                            th = th;
                            M92 m922 = c4536hI02.j;
                            Boolean bool2 = Boolean.FALSE;
                            m922.getClass();
                            m922.j(null, bool2);
                            throw th;
                        }
                    }
                    c4536hI0 = zh0.Q;
                    LX2.c(obj);
                }
                if (c4536hI0.f.getValue() == EnumC4787iI0.R) {
                    return c0589Fq2;
                }
                Boolean bool3 = Boolean.TRUE;
                M92 m923 = c4536hI0.j;
                m923.getClass();
                m923.j(null, bool3);
                try {
                    zh0.Q = c4536hI0;
                    zh0.T = 2;
                    if (c4536hI0.o(zh0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4536hI02 = c4536hI0;
                    M92 m924 = c4536hI02.j;
                    Boolean bool4 = Boolean.FALSE;
                    m924.getClass();
                    m924.j(null, bool4);
                    return c0589Fq2;
                } catch (Throwable th2) {
                    th = th2;
                    c4536hI02 = c4536hI0;
                    M92 m9222 = c4536hI02.j;
                    Boolean bool22 = Boolean.FALSE;
                    m9222.getClass();
                    m9222.j(null, bool22);
                    throw th;
                }
            }
        }
        zh0 = new ZH0(this, cs);
        Object obj2 = zh0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = zh0.T;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        if (c4536hI0.f.getValue() == EnumC4787iI0.R) {
        }
    }
}
