package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class WP {
    public static final C7363sb1 c = new C7363sb1(24, 0);
    public static final C5744m71 d;
    public static final C5744m71 e;
    public static volatile WP f;
    public final C3063bQ a;
    public final C0868Ii1 b;

    static {
        Pattern pattern = C5744m71.d;
        d = AbstractC7583tU.c("application/x-www-form-urlencoded");
        e = AbstractC7583tU.c("application/json");
    }

    public WP(Context context) {
        this.a = C3063bQ.e.t(context);
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(15L, timeUnit);
        this.b = AbstractC8195vw.d(c0764Hi1, 20L, timeUnit, c0764Hi1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, CS cs) {
        LP lp;
        int i;
        XP b;
        YP a;
        WP wp;
        long j;
        String optString;
        int i2;
        String obj;
        int C;
        long j2;
        long j3;
        String str2 = str;
        if (cs instanceof LP) {
            lp = (LP) cs;
            int i3 = lp.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                lp.W = i3 - Integer.MIN_VALUE;
                Object obj2 = lp.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = lp.W;
                if (i != 0) {
                    LX2.c(obj2);
                    C3063bQ c3063bQ = this.a;
                    b = c3063bQ.b(str2);
                    if (b == null || (a = GP.a(str)) == null) {
                        return null;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    Set set = C2319Wh1.a;
                    long j4 = b.d;
                    String str3 = b.b;
                    if (j4 == 0 || currentTimeMillis < j4 - 60000) {
                        XP b2 = c3063bQ.b(str2);
                        if (b2 != null) {
                            c3063bQ.e(XP.a(b2, null, null, 0L, currentTimeMillis, null, 383));
                        }
                        return str3;
                    }
                    C2215Vh1 c2215Vh1 = a.h;
                    if (c2215Vh1 == null || AbstractC2396Xa2.p(b.c)) {
                        return str3;
                    }
                    LV lv = AbstractC7349sY.b;
                    MP mp = new MP(this, c2215Vh1, b, null);
                    lp.Q = this;
                    lp.R = str2;
                    lp.S = b;
                    lp.T = currentTimeMillis;
                    lp.W = 1;
                    obj2 = KX2.h(lv, mp, lp);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    wp = this;
                    j = currentTimeMillis;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j5 = lp.T;
                    XP xp = lp.S;
                    String str4 = lp.R;
                    wp = lp.Q;
                    LX2.c(obj2);
                    j = j5;
                    b = xp;
                    str2 = str4;
                }
                KP kp = (KP) obj2;
                JSONObject jSONObject = kp == null ? kp.b : null;
                optString = jSONObject == null ? jSONObject.optString("access_token") : null;
                if (optString == null) {
                    optString = "";
                }
                Set set2 = C2319Wh1.a;
                Integer num = kp == null ? new Integer(kp.a) : null;
                String optString2 = jSONObject == null ? jSONObject.optString("error") : null;
                if (!AbstractC2396Xa2.p(optString)) {
                    if (num != null && (num.intValue() == 400 || num.intValue() == 401)) {
                        String lowerCase = (optString2 == null || (obj = AbstractC1564Pa2.s0(optString2).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT);
                        if (lowerCase == null) {
                            lowerCase = "";
                        }
                        if (C2319Wh1.a.contains(lowerCase)) {
                            i2 = 3;
                        }
                    }
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                C = AbstractC8195vw.C(i2);
                if (C != 1) {
                    File file = W5.a;
                    W5.c("CONNECTOR " + str2 + " refresh not answered (HTTP " + (kp != null ? new Integer(kp.a) : "offline") + ") — link kept");
                    return b.b;
                }
                if (C == 2) {
                    File file2 = W5.a;
                    AbstractC8195vw.v("CONNECTOR ", str2, " refresh REJECTED — unlinking");
                    wp.a.f(str2);
                    return null;
                }
                String optString3 = jSONObject != null ? jSONObject.optString("refresh_token") : null;
                String str5 = optString3 != null ? optString3 : "";
                String str6 = AbstractC2396Xa2.p(str5) ? b.c : str5;
                if (jSONObject != null) {
                    j2 = 0;
                    j3 = jSONObject.optLong("expires_in", 0L);
                } else {
                    j2 = 0;
                    j3 = 0;
                }
                wp.a.e(XP.a(b, optString, str6, j3 <= j2 ? j2 : (j3 * 1000) + j, j, null, 369));
                return optString;
            }
        }
        lp = new LP(this, cs);
        Object obj22 = lp.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = lp.W;
        if (i != 0) {
        }
        KP kp2 = (KP) obj22;
        if (kp2 == null) {
        }
        if (jSONObject == null) {
        }
        if (optString == null) {
        }
        Set set22 = C2319Wh1.a;
        if (kp2 == null) {
        }
        if (jSONObject == null) {
        }
        if (!AbstractC2396Xa2.p(optString)) {
        }
        C = AbstractC8195vw.C(i2);
        if (C != 1) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0194, code lost:
    
        if (r2 != 5) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0168, code lost:
    
        if (r2.equals("") == false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0071  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00da -> B:17:0x00e7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(YP yp, JP jp, CS cs) {
        NP np;
        WP wp;
        int i;
        YP yp2;
        C2215Vh1 c2215Vh1;
        long j;
        long currentTimeMillis;
        WP wp2;
        long j2;
        long j3;
        WP wp3;
        JP jp2;
        C2215Vh1 c2215Vh12;
        Object h;
        int i2;
        int C;
        String obj;
        JP jp3 = jp;
        if (cs instanceof NP) {
            np = (NP) cs;
            int i3 = np.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                np.Y = i3 - Integer.MIN_VALUE;
                wp = this;
                Object obj2 = np.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = np.Y;
                int i4 = 1;
                CS cs2 = null;
                if (i != 0) {
                    LX2.c(obj2);
                    yp2 = yp;
                    c2215Vh1 = yp2.h;
                    if (c2215Vh1 == null) {
                        return new RK1(new IllegalStateException("no oauth config"));
                    }
                    j = jp3.d * 1000;
                    currentTimeMillis = (jp3.e * 1000) + System.currentTimeMillis();
                    wp2 = wp;
                    if (System.currentTimeMillis() >= currentTimeMillis) {
                    }
                } else if (i == 1) {
                    j3 = np.V;
                    j2 = np.U;
                    c2215Vh12 = np.T;
                    jp2 = np.S;
                    YP yp3 = np.R;
                    WP wp4 = np.Q;
                    LX2.c(obj2);
                    yp2 = yp3;
                    wp3 = wp4;
                    LV lv = AbstractC7349sY.b;
                    OP op = new OP(wp3, c2215Vh12, jp2, cs2);
                    np.Q = wp3;
                    np.R = yp2;
                    np.S = jp2;
                    np.T = c2215Vh12;
                    np.U = j2;
                    np.V = j3;
                    np.Y = 2;
                    h = KX2.h(lv, op, np);
                    if (h != enumC7579tT) {
                    }
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj2);
                        return ((SK1) obj2).N;
                    }
                    long j4 = np.V;
                    j2 = np.U;
                    C2215Vh1 c2215Vh13 = np.T;
                    JP jp4 = np.S;
                    YP yp4 = np.R;
                    WP wp5 = np.Q;
                    LX2.c(obj2);
                    WP wp6 = wp5;
                    currentTimeMillis = j4;
                    YP yp5 = yp4;
                    NP np2 = np;
                    c2215Vh1 = c2215Vh13;
                    jp3 = jp4;
                    JSONObject jSONObject = (JSONObject) obj2;
                    if (jSONObject == null) {
                        String optString = jSONObject.optString("access_token");
                        if (((AbstractC2396Xa2.p(optString) ? 1 : 0) ^ i4) != 0) {
                            np2.Q = null;
                            np2.R = null;
                            np2.S = null;
                            np2.T = null;
                            np2.Y = 3;
                            Object g = wp6.g(yp5, optString, jSONObject, I30.N, np2);
                            return g == enumC7579tT ? enumC7579tT : g;
                        }
                        Set set = C2319Wh1.a;
                        String optString2 = jSONObject.optString("error");
                        String lowerCase = (optString2 == null || (obj = AbstractC1564Pa2.s0(optString2).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT);
                        if (lowerCase != null) {
                            int hashCode = lowerCase.hashCode();
                            if (hashCode == -1916631087) {
                                if (lowerCase.equals("authorization_pending")) {
                                    i2 = 1;
                                    C = AbstractC8195vw.C(i2);
                                    if (C != 1) {
                                        if (C != 2) {
                                            if (C == 3) {
                                                return new RK1(new IllegalStateException("Tumne access deny kar diya"));
                                            }
                                            if (C == 4) {
                                                return new RK1(new IllegalStateException("Code expire ho gaya — dobara try karo"));
                                            }
                                        }
                                        String optString3 = jSONObject.optString("error_description");
                                        if (AbstractC2396Xa2.p(optString3)) {
                                            optString3 = "GitHub ne link reject kar diya";
                                        }
                                        return new RK1(new IllegalStateException(optString3));
                                    }
                                    long j5 = 5000 + j2;
                                    wp2 = wp6;
                                    i4 = 1;
                                    cs2 = null;
                                    yp2 = yp5;
                                    j = j5;
                                    np = np2;
                                    if (System.currentTimeMillis() >= currentTimeMillis) {
                                        return new RK1(new IllegalStateException("Code expire ho gaya — dobara try karo"));
                                    }
                                    np.Q = wp2;
                                    np.R = yp2;
                                    np.S = jp3;
                                    np.T = c2215Vh1;
                                    np.U = j;
                                    np.V = currentTimeMillis;
                                    np.Y = i4;
                                    if (AbstractC4040fJ2.d(j, np) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    C2215Vh1 c2215Vh14 = c2215Vh1;
                                    jp2 = jp3;
                                    c2215Vh12 = c2215Vh14;
                                    wp3 = wp2;
                                    j2 = j;
                                    j3 = currentTimeMillis;
                                    LV lv2 = AbstractC7349sY.b;
                                    OP op2 = new OP(wp3, c2215Vh12, jp2, cs2);
                                    np.Q = wp3;
                                    np.R = yp2;
                                    np.S = jp2;
                                    np.T = c2215Vh12;
                                    np.U = j2;
                                    np.V = j3;
                                    np.Y = 2;
                                    h = KX2.h(lv2, op2, np);
                                    if (h != enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    np2 = np;
                                    wp6 = wp3;
                                    JP jp5 = jp2;
                                    c2215Vh1 = c2215Vh12;
                                    jp3 = jp5;
                                    long j6 = j3;
                                    yp5 = yp2;
                                    obj2 = h;
                                    currentTimeMillis = j6;
                                }
                                i2 = 6;
                                C = AbstractC8195vw.C(i2);
                                if (C != 1) {
                                }
                            } else if (hashCode == -444618026) {
                                if (lowerCase.equals("access_denied")) {
                                    i2 = 4;
                                    C = AbstractC8195vw.C(i2);
                                    if (C != 1) {
                                    }
                                }
                                i2 = 6;
                                C = AbstractC8195vw.C(i2);
                                if (C != 1) {
                                }
                            } else {
                                if (hashCode != 0) {
                                    if (hashCode == 772475936) {
                                        if (lowerCase.equals("slow_down")) {
                                            i2 = 2;
                                            C = AbstractC8195vw.C(i2);
                                            if (C != 1) {
                                            }
                                        }
                                    } else if (hashCode == 1612125279 && lowerCase.equals("expired_token")) {
                                        i2 = 5;
                                        C = AbstractC8195vw.C(i2);
                                        if (C != 1) {
                                        }
                                    }
                                }
                                i2 = 6;
                                C = AbstractC8195vw.C(i2);
                                if (C != 1) {
                                }
                            }
                            JSONObject jSONObject2 = (JSONObject) obj2;
                            if (jSONObject2 == null) {
                            }
                        }
                        i2 = 3;
                        C = AbstractC8195vw.C(i2);
                        if (C != 1) {
                        }
                    }
                    yp2 = yp5;
                    j = j2;
                    np = np2;
                    i4 = 1;
                    wp2 = wp6;
                    cs2 = null;
                    if (System.currentTimeMillis() >= currentTimeMillis) {
                    }
                }
            }
        }
        wp = this;
        np = new NP(wp, cs);
        Object obj22 = np.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = np.Y;
        int i42 = 1;
        CS cs22 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(YP yp, CS cs) {
        PP pp;
        int i;
        if (cs instanceof PP) {
            pp = (PP) cs;
            int i2 = pp.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pp.S = i2 - Integer.MIN_VALUE;
                Object obj = pp.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = pp.S;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    QP qp = new QP(yp, this, null);
                    pp.S = 1;
                    obj = KX2.h(lv, qp, pp);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((SK1) obj).N;
            }
        }
        pp = new PP(this, cs);
        Object obj2 = pp.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = pp.S;
        if (i != 0) {
        }
        return ((SK1) obj2).N;
    }

    public final String d(YP yp) {
        C2215Vh1 c2215Vh1 = yp.h;
        if (c2215Vh1 == null) {
            return null;
        }
        String str = c2215Vh1.a;
        if (!AbstractC2396Xa2.p(str)) {
            String str2 = c2215Vh1.b;
            if (!AbstractC2396Xa2.p(str2)) {
                Set set = C2319Wh1.a;
                byte[] bArr = new byte[64];
                new SecureRandom().nextBytes(bArr);
                String encodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(bArr);
                byte[] bArr2 = new byte[16];
                new SecureRandom().nextBytes(bArr2);
                String encodeToString2 = Base64.getUrlEncoder().withoutPadding().encodeToString(bArr2);
                SharedPreferences.Editor edit = this.a.c().edit();
                JSONObject jSONObject = new JSONObject();
                String str3 = yp.a;
                jSONObject.put("id", str3);
                jSONObject.put("verifier", encodeToString);
                jSONObject.put("state", encodeToString2);
                jSONObject.put("started_at", System.currentTimeMillis());
                edit.putString("pending_auth", jSONObject.toString()).apply();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("client_id", str);
                linkedHashMap.put("response_type", "code");
                linkedHashMap.put("redirect_uri", C2319Wh1.b(c2215Vh1, str3));
                if (!c2215Vh1.e.isEmpty()) {
                    linkedHashMap.put("scope", SK.R(c2215Vh1.e, c2215Vh1.f, null, null, null, 62));
                }
                linkedHashMap.put("state", encodeToString2);
                linkedHashMap.put("code_challenge", Base64.getUrlEncoder().withoutPadding().encodeToString(MessageDigest.getInstance("SHA-256").digest(encodeToString.getBytes(GC.b))));
                linkedHashMap.put("code_challenge_method", "S256");
                for (Map.Entry entry : c2215Vh1.g.entrySet()) {
                    linkedHashMap.put((String) entry.getKey(), (String) entry.getValue());
                }
                return AbstractC3830eU.j(str2, "?", C2319Wh1.a(linkedHashMap));
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, String str2, String str3, C7314sP0 c7314sP0, CS cs) {
        RP rp;
        int i;
        Object rk1;
        C2812aQ c2812aQ;
        YP yp;
        C7314sP0 c7314sP02;
        WP wp;
        JSONObject jSONObject;
        if (cs instanceof RP) {
            rp = (RP) cs;
            int i2 = rp.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rp.V = i2 - Integer.MIN_VALUE;
                RP rp2 = rp;
                Object obj = rp2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = rp2.V;
                if (i != 0) {
                    LX2.c(obj);
                    C3063bQ c3063bQ = this.a;
                    String string = c3063bQ.c().getString("pending_auth", null);
                    if (string == null) {
                        c2812aQ = null;
                    } else {
                        try {
                            JSONObject jSONObject2 = new JSONObject(string);
                            rk1 = new C2812aQ(jSONObject2.getString("id"), jSONObject2.optLong("started_at", 0L), jSONObject2.getString("verifier"), jSONObject2.getString("state"));
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        c2812aQ = (C2812aQ) rk1;
                    }
                    if (c2812aQ == null) {
                        return new RK1(new IllegalStateException("koi link flow chal hi nahi raha tha"));
                    }
                    boolean b = TX2.b(c2812aQ.c, str3);
                    String str4 = c2812aQ.a;
                    if (!b) {
                        File file = W5.a;
                        W5.c("CONNECTOR oauth STATE MISMATCH for " + str4 + " — rejected");
                        return new RK1(new IllegalStateException("security check fail — dobara try karo"));
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = c2812aQ.d;
                    if (j > 0 && currentTimeMillis - j > 900000) {
                        c3063bQ.c().edit().remove("pending_auth").apply();
                        return new RK1(new IllegalStateException("Ye link flow bahut purana ho gaya — Connectors me Connect dobara dabao"));
                    }
                    c3063bQ.c().edit().remove("pending_auth").apply();
                    YP a = GP.a(str4);
                    if (a == null) {
                        return new RK1(new IllegalStateException("unknown connector"));
                    }
                    C2215Vh1 c2215Vh1 = a.h;
                    if (c2215Vh1 == null) {
                        return new RK1(new IllegalStateException("no oauth config"));
                    }
                    LV lv = AbstractC7349sY.b;
                    SP sp = new SP(this, c2215Vh1, str2, c2812aQ, str, null);
                    rp2.Q = this;
                    rp2.R = c7314sP0;
                    rp2.S = a;
                    rp2.V = 1;
                    Object h = KX2.h(lv, sp, rp2);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    yp = a;
                    c7314sP02 = c7314sP0;
                    obj = h;
                    wp = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return ((SK1) obj).N;
                    }
                    YP yp2 = rp2.S;
                    ?? r2 = rp2.R;
                    WP wp2 = rp2.Q;
                    LX2.c(obj);
                    c7314sP02 = r2;
                    wp = wp2;
                    yp = yp2;
                }
                jSONObject = (JSONObject) obj;
                if (jSONObject != null) {
                    return new RK1(new IOException("network"));
                }
                String optString = jSONObject.optString("access_token");
                if (AbstractC2396Xa2.p(optString)) {
                    String optString2 = jSONObject.optString("error_description");
                    if (AbstractC2396Xa2.p(optString2)) {
                        optString2 = jSONObject.optString("error");
                        if (AbstractC2396Xa2.p(optString2)) {
                            optString2 = "token nahi mila";
                        }
                    }
                    return new RK1(new IllegalStateException(optString2));
                }
                rp2.Q = null;
                rp2.R = null;
                rp2.S = null;
                rp2.V = 2;
                Object g = wp.g(yp, optString, jSONObject, c7314sP02, rp2);
                return g == enumC7579tT ? enumC7579tT : g;
            }
        }
        rp = new RP(this, cs);
        RP rp22 = rp;
        Object obj2 = rp22.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = rp22.V;
        if (i != 0) {
        }
        jSONObject = (JSONObject) obj2;
        if (jSONObject != null) {
        }
    }

    public final String f(String str, String str2) {
        Map map;
        String str3;
        XP b = this.a.b(str);
        if (b == null || (map = b.i) == null || (str3 = (String) map.get(str2)) == null || !(!AbstractC2396Xa2.p(str3))) {
            return null;
        }
        return str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(YP yp, String str, JSONObject jSONObject, Map map, CS cs) {
        TP tp;
        int i;
        JSONObject jSONObject2;
        Map map2;
        WP wp;
        String str2;
        long j;
        String str3;
        XP b;
        YP yp2 = yp;
        if (cs instanceof TP) {
            tp = (TP) cs;
            int i2 = tp.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tp.Y = i2 - Integer.MIN_VALUE;
                Object obj = tp.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = tp.Y;
                if (i != 0) {
                    LX2.c(obj);
                    long currentTimeMillis = System.currentTimeMillis();
                    String str4 = yp2.a;
                    tp.Q = this;
                    tp.R = yp2;
                    tp.S = str;
                    jSONObject2 = jSONObject;
                    tp.T = jSONObject2;
                    map2 = map;
                    tp.U = map2;
                    tp.V = currentTimeMillis;
                    tp.Y = 1;
                    obj = KX2.h(AbstractC7349sY.b, new VP(str4, this, str, null), tp);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    wp = this;
                    str2 = str;
                    j = currentTimeMillis;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j2 = tp.V;
                    Map map3 = tp.U;
                    jSONObject2 = tp.T;
                    String str5 = tp.S;
                    YP yp3 = tp.R;
                    WP wp2 = tp.Q;
                    LX2.c(obj);
                    j = j2;
                    wp = wp2;
                    map2 = map3;
                    str2 = str5;
                    yp2 = yp3;
                }
                str3 = (String) obj;
                if (str3 == null) {
                    str3 = yp2.b;
                }
                String str6 = str3;
                b = wp.a.b(yp2.a);
                if (b != null || (r2 = b.i) == null) {
                    Map map4 = I30.N;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(map4);
                linkedHashMap.putAll(map2);
                String optString = jSONObject2.optString("refresh_token");
                Set set = C2319Wh1.a;
                long optLong = jSONObject2.optLong("expires_in", 0L);
                wp.a.e(new XP(yp2.a, str2, optString, optLong > 0 ? (optLong * 1000) + j : 0L, str6, jSONObject2.optString("scope"), j, j, linkedHashMap));
                File file = W5.a;
                W5.c("CONNECTOR " + yp2.a + " linked as " + str6);
                return str6;
            }
        }
        tp = new TP(this, cs);
        Object obj2 = tp.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = tp.Y;
        if (i != 0) {
        }
        str3 = (String) obj2;
        if (str3 == null) {
        }
        String str62 = str3;
        b = wp.a.b(yp2.a);
        if (b != null) {
        }
        Map map42 = I30.N;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map42);
        linkedHashMap2.putAll(map2);
        String optString2 = jSONObject2.optString("refresh_token");
        Set set2 = C2319Wh1.a;
        long optLong2 = jSONObject2.optLong("expires_in", 0L);
        wp.a.e(new XP(yp2.a, str2, optString2, optLong2 > 0 ? (optLong2 * 1000) + j : 0L, str62, jSONObject2.optString("scope"), j, j, linkedHashMap2));
        File file2 = W5.a;
        W5.c("CONNECTOR " + yp2.a + " linked as " + str62);
        return str62;
    }

    public final JSONObject h(String str, String str2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        Object rk1;
        YE1 ye1;
        try {
            OJ1 oj1 = new OJ1();
            oj1.f(str);
            oj1.c.p("Authorization", "Bearer " + str2);
            oj1.c.p("Accept", "application/json");
            JK1 f2 = this.b.b(((OJ1) interfaceC0543Ff0.l(oj1)).a()).f();
            try {
                rk1 = (f2.c() && (ye1 = f2.T) != null) ? new JSONObject(ye1.y()) : null;
                PZ2.s(f2, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(f2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            rk1 = new RK1(th3);
        }
        return (JSONObject) (rk1 instanceof RK1 ? null : rk1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable i(YP yp, String str, CS cs) {
        UP up;
        int i;
        String str2;
        WP wp;
        String str3;
        YP yp2 = yp;
        if (cs instanceof UP) {
            up = (UP) cs;
            int i2 = up.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                up.V = i2 - Integer.MIN_VALUE;
                Object obj = up.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = up.V;
                if (i != 0) {
                    LX2.c(obj);
                    String obj2 = AbstractC1564Pa2.s0(str).toString();
                    if (obj2.length() == 0) {
                        return new RK1(new IllegalArgumentException("token khali hai"));
                    }
                    String str4 = yp2.a;
                    up.Q = this;
                    up.R = yp2;
                    up.S = obj2;
                    up.V = 1;
                    Object h = KX2.h(AbstractC7349sY.b, new VP(str4, this, obj2, null), up);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str2 = obj2;
                    obj = h;
                    wp = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str5 = up.S;
                    YP yp3 = up.R;
                    wp = up.Q;
                    LX2.c(obj);
                    str2 = str5;
                    yp2 = yp3;
                }
                str3 = (String) obj;
                if (str3 != null) {
                    return new RK1(new IllegalStateException("Ye token kaam nahi kar raha — dobara check karo"));
                }
                long currentTimeMillis = System.currentTimeMillis();
                wp.a.e(new XP(yp2.a, str2, "", 0L, str3, "", currentTimeMillis, currentTimeMillis, I30.N));
                File file = W5.a;
                W5.c("CONNECTOR " + yp2.a + " linked (token) as " + str3);
                return str3;
            }
        }
        up = new UP(this, cs);
        Object obj3 = up.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = up.V;
        if (i != 0) {
        }
        str3 = (String) obj3;
        if (str3 != null) {
        }
    }

    public final KP j(String str, String str2) {
        Object rk1;
        JSONObject jSONObject;
        Object rk12;
        try {
            OJ1 oj1 = new OJ1();
            oj1.f(str);
            oj1.c.p("Accept", "application/json");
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
            byte[] bytes = str2.getBytes(charset);
            int length = bytes.length;
            AbstractC1013Js2.c(bytes.length, 0, length);
            oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
            JK1 f2 = this.b.b(oj1.a()).f();
            try {
                int i = f2.Q;
                YE1 ye1 = f2.T;
                if (ye1 != null) {
                    try {
                        rk12 = new JSONObject(ye1.y());
                    } catch (Throwable th) {
                        rk12 = new RK1(th);
                    }
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    jSONObject = (JSONObject) rk12;
                } else {
                    jSONObject = null;
                }
                rk1 = new KP(i, jSONObject);
                PZ2.s(f2, null);
            } finally {
            }
        } catch (Throwable th2) {
            rk1 = new RK1(th2);
        }
        return (KP) (rk1 instanceof RK1 ? null : rk1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.Map] */
    public final void k(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap;
        C3063bQ c3063bQ = this.a;
        XP b = c3063bQ.b(str);
        if (b == null) {
            return;
        }
        Map map = b.i;
        if (map.isEmpty()) {
            linkedHashMap = Collections.singletonMap(str2, str3);
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
            linkedHashMap2.put(str2, str3);
            linkedHashMap = linkedHashMap2;
        }
        c3063bQ.e(XP.a(b, null, null, 0L, 0L, linkedHashMap, 255));
    }

    public final ZP l(YP yp) {
        String str;
        XP b = this.a.b(yp.a);
        return new ZP(yp, b != null, (b == null || (str = b.e) == null || !(true ^ AbstractC2396Xa2.p(str))) ? null : str, b != null ? b.g : 0L, b != null ? b.h : 0L);
    }
}
