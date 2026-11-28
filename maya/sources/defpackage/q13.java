package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.provider.Settings;
import com.getmaya.android.MainActivity;
import com.getmaya.android.MayaApplication;
import java.io.File;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q13 implements KR, W30, TD1 {
    public static q13 N = null;
    public static volatile String R = "";
    public static volatile long S;
    public static final q13 O = new Object();
    public static final q13 P = new Object();
    public static final q13 Q = new Object();
    public static final long[] T = {400, 1200};
    public static final q13 U = new Object();
    public static final q13 V = new Object();
    public static final q13 W = new Object();
    public static final XR1 X = new XR1(0);
    public static final XR1 Y = new XR1(1);
    public static final XR1 Z = new XR1(2);
    public static final XR1 a0 = new XR1(3);
    public static final q13 b0 = new Object();
    public static final q13 c0 = new Object();

    public static CI D(String str, List list) {
        List list2 = CI.e;
        H30 h30 = H30.N;
        String obj = AbstractC1564Pa2.s0(str).toString();
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            String obj3 = AbstractC1564Pa2.s0((String) obj2).toString();
            List list3 = (List) SK.N(i, h30);
            if (list3 == null) {
                list3 = h30;
            }
            Integer num = (Integer) SK.N(i, h30);
            arrayList.add(new C4446gw1(i2, obj3, list3, BU2.l(num != null ? num.intValue() : 0, 0, 30)));
            i = i2;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C4446gw1) next).b.length() > 0) {
                arrayList2.add(next);
            }
        }
        return new CI(1, System.currentTimeMillis(), obj, SK.l0(arrayList2, 20));
    }

    public static void E(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) 0;
    }

    public static void F(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >> 8) & 255);
        bArr[i + 2] = (byte) ((i2 >> 16) & 255);
        bArr[i + 3] = (byte) ((i2 >> 24) & 255);
    }

    public static void G(int i, String str, byte[] bArr) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i + i2] = (byte) str.charAt(i2);
        }
    }

    public static String H(int i, String str) {
        if (str == null || AbstractC2396Xa2.p(str)) {
            return "<<khaali>>";
        }
        StringBuilder sb = new StringBuilder(Math.min(str.length(), i) + 8);
        boolean z = false;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '[' || charAt == ']' || charAt == '<' || charAt == '>' || charAt == '\"' || charAt == 8220 || charAt == 8221 || charAt == '\n' || charAt == '\r' || charAt == '\t') {
                charAt = ' ';
            }
            if (charAt == ' ') {
                if (!z && sb.length() > 0) {
                    sb.append(' ');
                }
                z = true;
            } else {
                sb.append(charAt);
                z = false;
            }
            if (sb.length() >= i) {
                break;
            }
        }
        String l = AbstractC4244g8.l(sb);
        if (l.length() >= i) {
            l = l.concat("…");
        }
        return AbstractC1815Rl1.g("<<", l, ">>");
    }

    public static HX2 I(String str, C2356Wq2 c2356Wq2) {
        byte[] copyOf;
        C1006Jr K;
        SecureRandom secureRandom = new SecureRandom();
        boolean p = AbstractC2396Xa2.p(str);
        C0694Gr c0694Gr = C0694Gr.b;
        if (p) {
            return c0694Gr;
        }
        C6738q6 c6738q6 = null;
        if (c2356Wq2.f) {
            copyOf = null;
        } else {
            byte[] bArr = c2356Wq2.c;
            copyOf = Arrays.copyOf(bArr, bArr.length);
        }
        if (copyOf != null) {
            AbstractC4763iC0 c = AbstractC5012jC0.c(str, copyOf);
            if (c instanceof C4512hC0) {
                Iterator it = c2356Wq2.e().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        c6738q6 = new C6738q6(c, false);
                        break;
                    }
                    AbstractC4763iC0 c2 = AbstractC5012jC0.c(str, (byte[]) it.next());
                    if (c2 instanceof C4261gC0) {
                        c6738q6 = new C6738q6(c2, true);
                        break;
                    }
                }
            } else {
                c6738q6 = new C6738q6(c, false);
            }
        }
        if (c6738q6 == null) {
            return c0694Gr;
        }
        AbstractC4763iC0 abstractC4763iC0 = (AbstractC4763iC0) c6738q6.b;
        return !(abstractC4763iC0 instanceof C4261gC0) ? new C0902Ir(abstractC4763iC0) : (c6738q6.a && (K = K(((C4261gC0) abstractC4763iC0).a, c2356Wq2, secureRandom)) != null) ? new C0798Hr(K) : c0694Gr;
    }

    public static C1006Jr K(String str, C2356Wq2 c2356Wq2, SecureRandom secureRandom) {
        byte[] copyOf;
        String str2;
        Object rk1;
        String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"', '\'', '`');
        if (t0.length() == 0) {
            return null;
        }
        if (c2356Wq2.f) {
            copyOf = null;
        } else {
            byte[] bArr = c2356Wq2.c;
            copyOf = Arrays.copyOf(bArr, bArr.length);
        }
        if (copyOf == null) {
            return null;
        }
        byte[] bArr2 = AbstractC5012jC0.a;
        if (t0.length() != 0 && copyOf.length == 32) {
            try {
                byte[] bArr3 = new byte[12];
                secureRandom.nextBytes(bArr3);
                byte[] bArr4 = new byte[5];
                bArr4[0] = 1;
                byte[] bArr5 = AbstractC5012jC0.a;
                AbstractC6140ni.k(AbstractC5012jC0.a(copyOf, bArr5, AbstractC5012jC0.c, 4), bArr4, 1, 0, 0, 12);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, new SecretKeySpec(AbstractC5012jC0.a(copyOf, bArr5, AbstractC5012jC0.b, 32), "AES"), new GCMParameterSpec(128, bArr3));
                cipher.updateAAD(bArr4);
                rk1 = Base64.getEncoder().encodeToString(AbstractC6140ni.D(AbstractC6140ni.D(bArr4, bArr3), cipher.doFinal(t0.getBytes(GC.a))));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            str2 = (String) rk1;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        AbstractC4763iC0 c = AbstractC5012jC0.c(str2, copyOf);
        if ((c instanceof C4261gC0) && TX2.b(((C4261gC0) c).a, t0)) {
            return new C1006Jr(str2, AbstractC1564Pa2.q0(4, t0));
        }
        return null;
    }

    public static String M(C3874ef c3874ef) {
        if (((List) c3874ef.Q).isEmpty()) {
            String str = (String) c3874ef.P;
            if ((AbstractC2396Xa2.p(str) ? "empty" : !AbstractC6427or0.b(str) ? "no_devanagari" : AbstractC6427or0.c(str) ? AbstractC4244g8.j("still_roman:", AbstractC6427or0.e(str).size()) : "").length() == 0) {
                return str;
            }
        }
        return null;
    }

    public static ArrayList N(String str) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [q13, java.lang.Object] */
    public static synchronized void P() {
        synchronized (q13.class) {
            if (N == null) {
                N = new Object();
            }
        }
    }

    public static void Q(Object obj) {
        C6317oP2 c6317oP2 = ((IM2) obj).zzc;
        if (c6317oP2.e) {
            c6317oP2.e = false;
        }
    }

    public static final C0868Ii1 a() {
        C5744m71 c5744m71 = C8890yi0.b;
        return (C0868Ii1) C8890yi0.c.getValue();
    }

    public static final float[] b() {
        float[] fArr = C2005Th.s;
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[91];
        C2005Th.s = fArr2;
        return fArr2;
    }

    public static final UF e(q13 q13Var, String str) {
        UF uf = new UF(str);
        UF.d.put(str, uf);
        return uf;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0055. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:46:0x008e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:60:0x00bb. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:74:0x00e4. Please report as an issue. */
    public static String k(int i, int i2, String str, int i3, String str2, boolean z, int i4) {
        String str3;
        String str4;
        String str5;
        String str6;
        if ((i4 & 4) != 0) {
            str = "";
        }
        if ((i4 & 8) != 0) {
            i3 = 0;
        }
        if ((i4 & 16) != 0) {
            str2 = "";
        }
        if ((i4 & 32) != 0) {
            z = false;
        }
        String h = AbstractC8195vw.h(str2, 160);
        String g = AbstractC2396Xa2.p(h) ? "" : AbstractC1815Rl1.g(" Unhone bola: ", h, ".");
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (AbstractC2396Xa2.p(obj)) {
            obj = "wo cheez";
        }
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            switch (AbstractC8195vw.C(i2)) {
                case 0:
                    return "Todoist tak pahunch hi nahi payi — internet check kar lo. Token bilkul theek hai.";
                case 1:
                    return "Todoist ka token kaam nahi kar raha — lagta hai revoke ho gaya. Settings > Connectors > Todoist me naya API token daal do.";
                case 2:
                    return "Todoist ne is token ko mana kar diya — Todoist Settings > Integrations se naya API token banao aur Settings > Connectors me daalo.";
                case 3:
                    if (!z) {
                        return "Todoist ki API badal gayi lagti hai (server ne 404 diya) — Maya ka update chahiye. Tumhara token theek hai.";
                    }
                    str3 = "' Todoist me nahi mila — id purani ho sakti hai, todoist_list_tasks se dobara le lo.";
                    return AbstractC1815Rl1.g("'", obj, str3);
                case 4:
                    return "Todoist ne thodi der ke liye rok diya (bahut requests) — 1-2 minute baad try karo.";
                case 5:
                    str4 = "Todoist ne ye request mana kar di.";
                    return AbstractC5894mj.s(str4, g);
                case 6:
                    str5 = "Todoist ke server pe dikkat hai (error ";
                    return AbstractC5894mj.i(str5, i3, ") — thodi der me theek ho jayega.");
                case 7:
                    str6 = "Todoist se error ";
                    return AT0.d(i3, str6, " aaya.", g);
                default:
                    throw new RuntimeException();
            }
        }
        if (C == 1) {
            switch (AbstractC8195vw.C(i2)) {
                case 0:
                    return "Notion tak pahunch hi nahi payi — internet check kar lo. Integration theek hai.";
                case 1:
                    return "Notion ka integration secret kaam nahi kar raha — Settings > Connectors me Notion dobara link kar do.";
                case 2:
                    return "Notion ne mana kar diya — us page me ... (top-right) > Connections > Maya wala integration add karo, tabhi main use chhu sakti hoon.";
                case 3:
                    str3 = "' Notion me nahi mila — ya id galat hai, ya page Maya ke integration ke saath share nahi hai (page > ... > Connections > Maya).";
                    return AbstractC1815Rl1.g("'", obj, str3);
                case 4:
                    return "Notion ne rate limit laga di — thodi der me phir try karti hoon.";
                case 5:
                    str4 = "Notion ne ye request hi mana kar di.";
                    return AbstractC5894mj.s(str4, g);
                case 6:
                    str5 = "Notion ke server pe dikkat hai (error ";
                    return AbstractC5894mj.i(str5, i3, ") — thodi der me theek ho jayega.");
                case 7:
                    str6 = "Notion se error ";
                    return AT0.d(i3, str6, " aaya.", g);
                default:
                    throw new RuntimeException();
            }
        }
        if (C != 2) {
            if (C != 3) {
                throw new RuntimeException();
            }
            switch (AbstractC8195vw.C(i2)) {
                case 0:
                    return "Maps tak pahunch hi nahi payi — internet check kar lo. Key theek hai.";
                case 1:
                case 2:
                    return "Maps ne key mana kar di — Cloud Console me Places API enable hai aur key ki restrictions sahi hain, ye check karo.";
                case 3:
                case 5:
                    str4 = "Maps ye search samajh nahi paaya.";
                    return AbstractC5894mj.s(str4, g);
                case 4:
                    return "Aaj ka Maps quota khatam ho gaya — list nahi bana paungi, map khol rahi hoon.";
                case 6:
                    return AbstractC5894mj.i("Maps ke server pe dikkat hai (error ", i3, ") — map khol rahi hoon.");
                case 7:
                    str6 = "Maps se error ";
                    return AT0.d(i3, str6, " aaya.", g);
                default:
                    throw new RuntimeException();
            }
        }
        switch (AbstractC8195vw.C(i2)) {
            case 0:
                return "Telegram tak pahunch hi nahi payi — internet check kar lo. Bot token theek hai.";
            case 1:
                return "Bot token galat ya revoke ho gaya — @BotFather se naya lo aur Settings > Connectors > Telegram me daalo.";
            case 2:
                return "Bot is chat me bhej nahi sakta — Telegram me apne bot ko ek message bhejo (group me add karo), phir Settings > Connectors > Telegram me 'Detect chat' dabao.";
            case 3:
                return "Bot token galat lag raha hai (Telegram ne 404 diya) — @BotFather se dobara copy karke Settings > Connectors > Telegram me daalo.";
            case 4:
                return "Telegram ne bahut messages ki wajah se thodi der rok diya — ek minute baad bhejti hoon.";
            case 5:
                str4 = "Telegram ne ye message mana kar diya.";
                return AbstractC5894mj.s(str4, g);
            case 6:
                str5 = "Telegram ke server pe dikkat hai (error ";
                return AbstractC5894mj.i(str5, i3, ") — thodi der me theek ho jayega.");
            case 7:
                str6 = "Telegram se error ";
                return AT0.d(i3, str6, " aaya.", g);
            default:
                throw new RuntimeException();
        }
    }

    public static boolean m(CI ci, String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj.toLowerCase(locale);
        if (lowerCase.length() == 0 || lowerCase.equals(AbstractC1564Pa2.s0(ci.a).toString().toLowerCase(locale))) {
            return true;
        }
        if (lowerCase.length() > 60) {
            return false;
        }
        List list = CI.e;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC1564Pa2.x(lowerCase, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static short[] n(byte[] bArr) {
        if (bArr.length < 44) {
            return null;
        }
        Charset charset = GC.b;
        if (new String(bArr, 0, 4, charset).equals("RIFF") && new String(bArr, 8, 4, charset).equals("WAVE")) {
            int i = 12;
            int i2 = -1;
            int i3 = 1;
            int i4 = 16;
            int i5 = 0;
            while (true) {
                int i6 = i + 8;
                if (i6 > bArr.length) {
                    break;
                }
                String str = new String(bArr, i, 4, GC.b);
                int i7 = (bArr[i + 4] & 255) | ((bArr[i + 5] & 255) << 8) | ((bArr[i + 6] & 255) << 16) | ((bArr[i + 7] & 255) << 24);
                if (str.equals("fmt ")) {
                    i3 = ((bArr[i + 11] & 255) << 8) | (bArr[i + 10] & 255);
                    i4 = (bArr[i + 22] & 255) | ((bArr[i + 23] & 255) << 8);
                } else if (str.equals("data")) {
                    i5 = Math.min(i7, bArr.length - i6);
                    i2 = i6;
                }
                if (i2 >= 0) {
                    break;
                }
                i = (i7 & 1) + i6 + i7;
            }
            if (i2 >= 0 && i4 == 16) {
                int i8 = i5 / 2;
                short[] sArr = new short[i8];
                for (int i9 = 0; i9 < i8; i9++) {
                    int i10 = (i9 * 2) + i2;
                    sArr[i9] = (short) ((bArr[i10 + 1] << 8) | (bArr[i10] & 255));
                }
                if (i3 <= 1) {
                    return sArr;
                }
                int i11 = i8 / i3;
                short[] sArr2 = new short[i11];
                for (int i12 = 0; i12 < i11; i12++) {
                    sArr2[i12] = sArr[i12 * i3];
                }
                return sArr2;
            }
        }
        return null;
    }

    public static C6001n90 o(String str) {
        Object rk1;
        JSONArray optJSONArray;
        String str2;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        ArrayList arrayList;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("people")) == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int length = optJSONArray.length();
        int i = 0;
        boolean z = false;
        while (i < length) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String k = AbstractC8195vw.k("name", optJSONObject);
                if (k.length() != 0) {
                    String optString = optJSONObject.optString("id");
                    if (AbstractC2396Xa2.p(optString) || !hashSet.add(optString)) {
                        String uuid = UUID.randomUUID().toString();
                        hashSet.add(uuid);
                        str2 = uuid;
                        z = true;
                    } else {
                        str2 = optString;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("prints");
                    if (optJSONArray2 == null) {
                        optJSONArray2 = new JSONArray();
                    }
                    int length2 = optJSONArray2.length();
                    int i2 = 0;
                    while (i2 < length2) {
                        JSONArray optJSONArray3 = optJSONArray2.optJSONArray(i2);
                        if (optJSONArray3 != null) {
                            int i3 = 128;
                            if (optJSONArray3.length() != 128) {
                                jSONArray2 = optJSONArray;
                                arrayList = arrayList3;
                            } else {
                                float[] fArr = new float[128];
                                jSONArray2 = optJSONArray;
                                int i4 = 0;
                                while (i4 < i3) {
                                    fArr[i4] = (float) optJSONArray3.optDouble(i4, Double.NaN);
                                    i4++;
                                    arrayList3 = arrayList3;
                                    i3 = 128;
                                }
                                ArrayList arrayList4 = arrayList3;
                                int i5 = i3;
                                for (int i6 = 0; i6 < i5; i6++) {
                                    float f = fArr[i6];
                                    if (Float.isNaN(f) || Float.isInfinite(f)) {
                                        arrayList = arrayList4;
                                    }
                                }
                                arrayList = arrayList4;
                                arrayList.add(fArr);
                            }
                            z = true;
                            break;
                        } else {
                            jSONArray2 = optJSONArray;
                            arrayList = arrayList3;
                        }
                        i2++;
                        arrayList3 = arrayList;
                        optJSONArray = jSONArray2;
                    }
                    jSONArray = optJSONArray;
                    ArrayList arrayList5 = arrayList3;
                    if (arrayList5.size() > 8) {
                        z = true;
                    }
                    String optString2 = optJSONObject.optString("role");
                    if (AbstractC2396Xa2.p(optString2)) {
                        optString2 = "family";
                    }
                    arrayList2.add(new C8610xa2(str2, k, optString2, optJSONObject.optString("model"), optJSONObject.optLong("created_at"), SK.l0(arrayList5, 8), optJSONObject.optString("contact_name"), optJSONObject.optString("phone")));
                    i++;
                    optJSONArray = jSONArray;
                }
            }
            jSONArray = optJSONArray;
            z = true;
            i++;
            optJSONArray = jSONArray;
        }
        return new C6001n90(arrayList2, z);
    }

    public static String r(String str) {
        return AbstractC2396Xa2.s(URLEncoder.encode(str, "UTF-8"), "+", "%20", false);
    }

    public static String s(String str) {
        return SK.R(AbstractC1564Pa2.e0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '/'), new String[]{"/"}), "/", null, null, C0551Fh0.Q, 30);
    }

    public static byte[] t(short[] sArr) {
        int length = sArr.length * 2;
        byte[] bArr = new byte[length + 44];
        G(0, "RIFF", bArr);
        F(bArr, 4, length + 36);
        G(8, "WAVE", bArr);
        G(12, "fmt ", bArr);
        F(bArr, 16, 16);
        E(bArr, 20, 1);
        E(bArr, 22, 1);
        F(bArr, 24, 16000);
        F(bArr, 28, 32000);
        E(bArr, 32, 2);
        E(bArr, 34, 16);
        G(36, "data", bArr);
        F(bArr, 40, length);
        int length2 = sArr.length;
        for (int i = 0; i < length2; i++) {
            short s = sArr[i];
            int i2 = i * 2;
            bArr[i2 + 44] = (byte) (s & 255);
            bArr[i2 + 45] = (byte) ((s >> 8) & 255);
        }
        return bArr;
    }

    public static void u(C2420Xg2 c2420Xg2, long j) {
        String sb;
        if (c2420Xg2.q) {
            return;
        }
        C4795iK0 c4795iK0 = c2420Xg2.l;
        if (c4795iK0.d != null) {
            sb = "";
        } else {
            byte[] bArr = c4795iK0.g;
            boolean z = !(bArr.length == 0);
            StringBuilder sb2 = c4795iK0.h;
            if (z) {
                sb2.append(new String(bArr, GC.a));
                c4795iK0.g = new byte[0];
            }
            sb = sb2.toString();
            sb2.setLength(0);
        }
        if (sb.length() > 0) {
            c2420Xg2.k.d(j, sb);
        }
        C0861Ig2 c0861Ig2 = c2420Xg2.k;
        c0861Ig2.q = j;
        c0861Ig2.p = -4611686018427387904L;
        ArrayList arrayList = c0861Ig2.i;
        if (arrayList.size() > 1 && ((C0445Eg2) SK.S(arrayList)).b.length() == 0) {
            arrayList.remove(arrayList.size() - 1);
            int i = c0861Ig2.j;
            int size = arrayList.size() - 1;
            if (i > size) {
                i = size;
            }
            c0861Ig2.j = i;
        }
        if (arrayList.size() == 1 && ((C0445Eg2) arrayList.get(0)).b.length() == 0) {
            arrayList.clear();
        }
        c2420Xg2.q = true;
    }

    public static String w() {
        RL1 rl1;
        KE ke = KE.a;
        PE pe = (PE) KE.j.getValue();
        String str = (pe == null || (rl1 = pe.f) == null) ? null : rl1.b;
        return str == null ? "" : str;
    }

    public static CI x(JSONObject jSONObject) {
        JSONArray optJSONArray;
        Object rk1;
        String optString;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("steps")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(optJSONArray.length());
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String k = AbstractC8195vw.k("what", optJSONObject);
                if (k.length() != 0) {
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("files");
                    ArrayList arrayList2 = new ArrayList();
                    int length2 = optJSONArray2 != null ? optJSONArray2.length() : 0;
                    for (int i2 = 0; i2 < length2; i2++) {
                        if (optJSONArray2 != null && (optString = optJSONArray2.optString(i2)) != null) {
                            if (!(!AbstractC2396Xa2.p(optString))) {
                                optString = null;
                            }
                            if (optString != null) {
                                arrayList2.add(optString);
                            }
                        }
                    }
                    int optInt = optJSONObject.optInt("id", i + 1);
                    try {
                        rk1 = EnumC3944ew1.valueOf(optJSONObject.optString("status"));
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj = EnumC3944ew1.N;
                    if (rk1 instanceof RK1) {
                        rk1 = obj;
                    }
                    arrayList.add(new C4446gw1(optInt, k, arrayList2, (EnumC3944ew1) rk1, optJSONObject.optString("note"), optJSONObject.optInt("turns", 0)));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new CI(jSONObject.optInt("revision", 1), jSONObject.optLong("createdAt"), jSONObject.optString("forRequest"), arrayList);
    }

    public static String y(String str, String str2) {
        String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '/');
        return (AbstractC1564Pa2.y(t0, '/') || AbstractC2396Xa2.p(str2)) ? t0 : AbstractC3830eU.j(str2, "/", t0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A(Context context, List list, CS cs) {
        C1692Qg2 c1692Qg2;
        int i;
        q13 q13Var;
        Context context2;
        Object obj;
        List<C2420Xg2> list2;
        C2420Xg2 c2420Xg2;
        AbstractC2220Vi2 abstractC2220Vi2;
        long j;
        boolean z;
        LinkedHashMap linkedHashMap;
        boolean z2;
        Object rk1;
        String str;
        if (cs instanceof C1692Qg2) {
            c1692Qg2 = (C1692Qg2) cs;
            int i2 = c1692Qg2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1692Qg2.V = i2 - Integer.MIN_VALUE;
                Object obj2 = c1692Qg2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1692Qg2.V;
                if (i != 0) {
                    LX2.c(obj2);
                    int size = list.size();
                    int max = size > 0 ? Math.max(6144, 61440 / size) : 61440;
                    ArrayList arrayList = new ArrayList(UK.t(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C2420Xg2 c2420Xg22 = (C2420Xg2) it.next();
                        synchronized (c2420Xg22) {
                            try {
                                long j2 = c2420Xg22.l.c;
                                Long l = c2420Xg22.r;
                                if (l != null && l.longValue() - j2 > 1048576) {
                                    j2 = l.longValue() - 196608;
                                }
                                C4795iK0 c4795iK0 = c2420Xg22.l;
                                if (j2 > c4795iK0.c) {
                                    c4795iK0.b(j2);
                                }
                                c2420Xg2 = c2420Xg22;
                                try {
                                    C2789aK0 c2789aK0 = new C2789aK0(max, c2420Xg22.l.c, c2420Xg22.b, c2420Xg22.e);
                                    arrayList.add(c2789aK0);
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                c2420Xg2 = c2420Xg22;
                            }
                        }
                    }
                    C4395gj2 c4395gj2 = C4395gj2.a;
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C2789aK0 c2789aK02 = (C2789aK0) it2.next();
                        sb.append("f=");
                        List list3 = AbstractC0765Hi2.a;
                        sb.append(AbstractC0765Hi2.b(c2789aK02.b));
                        sb.append("; if [ -f \"$f\" ]; then s=$(wc -c < \"$f\" 2>/dev/null); s=$((s+0)); echo \"MAYA_LIVE_READ ");
                        String str2 = c2789aK02.a;
                        sb.append(str2);
                        sb.append(" size=$s from=");
                        long j3 = c2789aK02.c;
                        sb.append(j3);
                        sb.append("\"; tail -c +");
                        sb.append(j3 + 1);
                        sb.append(" \"$f\" 2>/dev/null | head -c ");
                        AbstractC8195vw.t(c2789aK02.d, " | base64 -w 0 2>/dev/null; echo; else echo \"MAYA_LIVE_READ ", str2, " none\"; fi\n", sb);
                    }
                    C0973Ji2 j4 = C4395gj2.j(context, sb.toString());
                    if (j4 == null) {
                        return new C1588Pg2(false, true, false, "not_sent", 5);
                    }
                    C4395gj2 c4395gj22 = C4395gj2.a;
                    c1692Qg2.Q = this;
                    c1692Qg2.R = context;
                    c1692Qg2.S = list;
                    c1692Qg2.V = 1;
                    Object b = c4395gj22.b(j4, 5000L, c1692Qg2);
                    if (b == enumC7579tT) {
                        return enumC7579tT;
                    }
                    q13Var = this;
                    context2 = context;
                    obj = b;
                    list2 = list;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    List list4 = c1692Qg2.S;
                    context2 = c1692Qg2.R;
                    q13Var = c1692Qg2.Q;
                    LX2.c(obj2);
                    list2 = list4;
                    obj = obj2;
                }
                abstractC2220Vi2 = (AbstractC2220Vi2) obj;
                if (abstractC2220Vi2 != null) {
                    return new C1588Pg2(false, true, false, "timeout", 5);
                }
                boolean z3 = abstractC2220Vi2 instanceof C1596Pi2;
                Long l2 = null;
                C1596Pi2 c1596Pi2 = z3 ? (C1596Pi2) abstractC2220Vi2 : null;
                if (c1596Pi2 == null) {
                    q13Var.getClass();
                    if (z3) {
                        str = "ran";
                    } else if (abstractC2220Vi2.equals(C1388Ni2.a)) {
                        str = "not_installed";
                    } else if (abstractC2220Vi2.equals(C1284Mi2.a)) {
                        str = "no_permission";
                    } else if (abstractC2220Vi2.equals(C1077Ki2.a)) {
                        str = "external_apps_blocked";
                    } else if (abstractC2220Vi2.equals(C1492Oi2.a)) {
                        str = "not_running";
                    } else if (abstractC2220Vi2 instanceof C1804Ri2) {
                        str = "start_failed";
                    } else if (abstractC2220Vi2 instanceof C1700Qi2) {
                        str = AbstractC4244g8.j("refused_", ((C1700Qi2) abstractC2220Vi2).a);
                    } else if (abstractC2220Vi2 instanceof C1908Si2) {
                        str = "still_running";
                    } else if (abstractC2220Vi2 instanceof C2116Ui2) {
                        str = "vanished";
                    } else if (abstractC2220Vi2 instanceof C2012Ti2) {
                        str = "timed_out";
                    } else {
                        if (!abstractC2220Vi2.equals(C1181Li2.a)) {
                            throw new RuntimeException();
                        }
                        str = "launched";
                    }
                    return new C1588Pg2(false, true, false, str, 5);
                }
                boolean z4 = false;
                int i3 = 6;
                List d0 = AbstractC1564Pa2.d0(AbstractC2396Xa2.s(c1596Pi2.a, "\r", "", false), new char[]{'\n'}, 0, 6);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                int i4 = 0;
                while (true) {
                    j = 0;
                    if (i4 >= d0.size()) {
                        break;
                    }
                    String str3 = (String) d0.get(i4);
                    if (AbstractC2396Xa2.u(str3, "MAYA_LIVE_READ ", z4)) {
                        String obj3 = AbstractC1564Pa2.s0(str3.substring(15)).toString();
                        char[] cArr = new char[1];
                        cArr[z4 ? 1 : 0] = ' ';
                        List d02 = AbstractC1564Pa2.d0(obj3, cArr, z4 ? 1 : 0, i3);
                        String str4 = (String) SK.N(z4 ? 1 : 0, d02);
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (str4.length() != 0) {
                            int i5 = 0;
                            while (true) {
                                if (i5 < str4.length()) {
                                    if (!Character.isLetterOrDigit(str4.charAt(i5))) {
                                        break;
                                    }
                                    i5++;
                                } else if (TX2.b(SK.N(1, d02), "none")) {
                                    linkedHashMap2.put(str4, new ZJ0(l2, 0L, new byte[0]));
                                } else {
                                    List<String> F = SK.F(d02, 1);
                                    ArrayList arrayList2 = new ArrayList();
                                    for (String str5 : F) {
                                        int K = AbstractC1564Pa2.K(str5, '=', 0, false, 6);
                                        C1727Qp1 c1727Qp1 = K > 0 ? new C1727Qp1(str5.substring(0, K), str5.substring(K + 1)) : null;
                                        if (c1727Qp1 != null) {
                                            arrayList2.add(c1727Qp1);
                                        }
                                    }
                                    Map l3 = CP0.l(arrayList2);
                                    String str6 = (String) l3.get("size");
                                    Long l4 = str6 != null ? AbstractC2292Wa2.l(str6) : null;
                                    String str7 = (String) l3.get("from");
                                    Long l5 = str7 != null ? AbstractC2292Wa2.l(str7) : null;
                                    int i6 = i4 + 1;
                                    String str8 = (String) SK.N(i6, d0);
                                    if (l4 == null || l5 == null || str8 == null || AbstractC2396Xa2.u(str8, "MAYA_LIVE_READ ", false)) {
                                        i4 = i6;
                                    } else {
                                        try {
                                            rk1 = Base64.getDecoder().decode(AbstractC1564Pa2.s0(str8).toString());
                                        } catch (Throwable th3) {
                                            rk1 = new RK1(th3);
                                        }
                                        if (rk1 instanceof RK1) {
                                            rk1 = null;
                                        }
                                        byte[] bArr = (byte[]) rk1;
                                        if (bArr != null) {
                                            linkedHashMap2.put(str4, new ZJ0(l4, l5.longValue(), bArr));
                                        }
                                        i4 += 2;
                                    }
                                    l2 = null;
                                }
                            }
                        }
                        i4++;
                        i3 = 6;
                        z4 = false;
                    } else {
                        i4++;
                    }
                }
                if (linkedHashMap2.isEmpty()) {
                    return new C1588Pg2(false, true, false, AbstractC4244g8.j("unreadable_exit_", c1596Pi2.c), 5);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                boolean z5 = false;
                for (C2420Xg2 c2420Xg23 : list2) {
                    ZJ0 zj0 = (ZJ0) linkedHashMap2.get(c2420Xg23.b);
                    if (zj0 != null) {
                        synchronized (c2420Xg23) {
                            try {
                                c2420Xg23.u++;
                                long j5 = elapsedRealtime - c2420Xg23.j;
                                if (zj0.a == null) {
                                    c2420Xg23.s++;
                                    if (c2420Xg23.a() && c2420Xg23.f && j5 > 10000) {
                                        c2420Xg23.t = true;
                                    }
                                    if (c2420Xg23.a() || c2420Xg23.s < 2) {
                                        linkedHashMap = linkedHashMap2;
                                    } else {
                                        linkedHashMap = linkedHashMap2;
                                        c2420Xg23.t = c2420Xg23.l.c == j;
                                        u(c2420Xg23, j5);
                                    }
                                } else {
                                    linkedHashMap = linkedHashMap2;
                                    c2420Xg23.s = 0;
                                    c2420Xg23.t = false;
                                    c2420Xg23.r = zj0.a;
                                    c2420Xg23.v += zj0.c.length;
                                    String a = c2420Xg23.l.a(zj0.c, zj0.b);
                                    if (a.length() > 0) {
                                        c2420Xg23.k.d(j5, a);
                                        z5 = true;
                                    }
                                    if (!(c2420Xg23.l.d != null) && (zj0.c.length != 0 || zj0.b < zj0.a.longValue())) {
                                        z2 = false;
                                        if (!c2420Xg23.a() && z2) {
                                            u(c2420Xg23, j5);
                                        }
                                    }
                                    z2 = true;
                                    if (!c2420Xg23.a()) {
                                        u(c2420Xg23, j5);
                                    }
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                        linkedHashMap2 = linkedHashMap;
                        j = 0;
                    }
                }
                for (C2420Xg2 c2420Xg24 : list2) {
                    if (c2420Xg24.q && !c2420Xg24.w) {
                        C6139nh2 c6139nh2 = C6139nh2.a;
                        synchronized (c2420Xg24) {
                            if (!c2420Xg24.w && c2420Xg24.q) {
                                c2420Xg24.w = true;
                                z = true;
                            }
                            z = false;
                        }
                        if (z) {
                            KX2.d(C6139nh2.b, null, 0, new C4888ih2(context2, c2420Xg24, null), 3);
                        }
                    }
                }
                return new C1588Pg2(z5, false, true, null, 10);
            }
        }
        c1692Qg2 = new C1692Qg2(this, cs);
        Object obj22 = c1692Qg2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1692Qg2.V;
        if (i != 0) {
        }
        abstractC2220Vi2 = (AbstractC2220Vi2) obj;
        if (abstractC2220Vi2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object B(Context context, C6770qE c6770qE, boolean z, String str, CS cs) {
        C4254gA1 c4254gA1;
        int i;
        String str2;
        C5256kA1 c5256kA1;
        q13 q13Var;
        StringBuilder sb;
        StringBuilder sb2;
        JSONObject s;
        if (cs instanceof C4254gA1) {
            c4254gA1 = (C4254gA1) cs;
            int i2 = c4254gA1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4254gA1.V = i2 - Integer.MIN_VALUE;
                Object obj = c4254gA1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4254gA1.V;
                if (i != 0) {
                    LX2.c(obj);
                    AbstractC9106zZ2 abstractC9106zZ2 = c6770qE.a;
                    if (abstractC9106zZ2 != null) {
                        if (abstractC9106zZ2 instanceof C6270oE) {
                            int i3 = ((C6270oE) abstractC9106zZ2).a;
                            String f = FZ2.f(i3, str);
                            int C = AbstractC8195vw.C(i3);
                            String str3 = C != 4 ? C != 5 ? C != 6 ? "nothing_to_do" : "blocked_by_policy" : "error" : "needs_input";
                            s = AbstractC8195vw.s("success", "message", f, false);
                            if (!AbstractC2396Xa2.p(str3)) {
                                s.put("_reason", str3);
                            }
                        } else if (abstractC9106zZ2.equals(C6020nE.b)) {
                            s = AbstractC8195vw.s("success", "message", "Games server se connection nahi hai: chaal NAHI gayi. Internet theek hote hi dobara.", false);
                            if (!AbstractC2396Xa2.p("unreachable")) {
                                s.put("_reason", "unreachable");
                            }
                        } else if (abstractC9106zZ2.equals(C6020nE.c)) {
                            s = AbstractC8195vw.s("success", "message", "Chaal bheji, par server ka jawab nahi aaya: gayi ya nahi, pakka nahi. 'Ho gaya' mat bolo; chess_status se dekho.", false);
                            if (!AbstractC2396Xa2.p("unverified")) {
                                s.put("_reason", "unverified");
                            }
                        } else if (abstractC9106zZ2.equals(C6020nE.a)) {
                            s = AbstractC8195vw.s("success", "message", "Engine ko is position me koi chaal nahi mili. Kuch nahi chala.", false);
                            if (!AbstractC2396Xa2.p("error")) {
                                s.put("_reason", "error");
                            }
                        } else {
                            if (!(abstractC9106zZ2 instanceof C6520pE)) {
                                throw new RuntimeException();
                            }
                            String str4 = ((C6520pE) abstractC9106zZ2).a;
                            int hashCode = str4.hashCode();
                            if (hashCode == -346628827) {
                                if (str4.equals("bad_seq")) {
                                    s = AbstractC8195vw.s("success", "message", "Beech me board badal gaya (nayi chaal aa gayi): chaal NAHI gayi. chess_status dekho, phir Boss se dobara poochho.", false);
                                    if (!AbstractC2396Xa2.p("needs_input")) {
                                        s.put("_reason", "needs_input");
                                    }
                                }
                                s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Server ne chaal nahi li (", str4, "). Kuch nahi chala."), false);
                                if (!AbstractC2396Xa2.p("error")) {
                                }
                            } else if (hashCode != 90385053) {
                                if (hashCode == 247578960 && str4.equals("room_closed")) {
                                    s = AbstractC8195vw.s("success", "message", FZ2.f(3, str), false);
                                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                        s.put("_reason", "nothing_to_do");
                                    }
                                }
                                s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Server ne chaal nahi li (", str4, "). Kuch nahi chala."), false);
                                if (!AbstractC2396Xa2.p("error")) {
                                    s.put("_reason", "error");
                                }
                            } else {
                                if (str4.equals("not_your_turn")) {
                                    s = AbstractC8195vw.s("success", "message", FZ2.f(4, str), false);
                                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                        s.put("_reason", "nothing_to_do");
                                    }
                                }
                                s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Server ne chaal nahi li (", str4, "). Kuch nahi chala."), false);
                                if (!AbstractC2396Xa2.p("error")) {
                                }
                            }
                        }
                        return s;
                    }
                    KE ke = KE.a;
                    PE pe = (PE) KE.j.getValue();
                    StringBuilder sb3 = new StringBuilder();
                    if (z) {
                        sb3.append("Tumne Boss ki jagah chal di (engine ne chuni, 1400 rating ke andaaz me): ");
                    } else {
                        sb3.append("Boss ki chaal chal di: ");
                    }
                    C3778eH c3778eH = c6770qE.c;
                    if (c3778eH == null || (str2 = IZ2.g(c3778eH)) == null) {
                        LE le = c6770qE.b;
                        str2 = (le == null || (c5256kA1 = le.g) == null) ? null : c5256kA1.b;
                        if (str2 == null) {
                            str2 = "";
                        }
                    }
                    sb3.append(str2);
                    sb3.append(". ");
                    if (z) {
                        sb3.append(FZ2.d(str).concat(" ki screen pe is chaal pe 'Maya ne chali' likha dikhega. "));
                    }
                    if (pe != null) {
                        sb3.append(FZ2.e(pe.m, pe.l, pe.i, str, pe.o));
                        sb3.append(' ');
                    }
                    if ((pe != null ? pe.o : null) == null) {
                        sb3.append("Tumhe koi jawabi chaal NAHI chalni: dost apni chaal khud chalega, aate hi tumhe bataya jayega. ");
                    }
                    sb3.append("Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. JAWAB CHHOTA: ek chhoti line. ");
                    c4254gA1.Q = sb3;
                    c4254gA1.R = sb3;
                    c4254gA1.S = this;
                    c4254gA1.V = 1;
                    obj = L(context, c4254gA1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    q13Var = this;
                    sb = sb3;
                    sb2 = sb;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q13Var = c4254gA1.S;
                    sb = c4254gA1.R;
                    sb2 = c4254gA1.Q;
                    LX2.c(obj);
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                q13Var.getClass();
                sb.append(!booleanValue ? "Board Boss ke saamne screen pe hai." : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): bina dekhe bhi bol ke khel sakte hain.");
                sb.append(' ');
                sb2.append("Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
                return AbstractC8195vw.s("success", "message", sb2.toString(), true);
            }
        }
        c4254gA1 = new C4254gA1(this, cs);
        Object obj2 = c4254gA1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4254gA1.V;
        if (i != 0) {
        }
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        q13Var.getClass();
        sb.append(!booleanValue2 ? "Board Boss ke saamne screen pe hai." : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): bina dekhe bhi bol ke khel sakte hain.");
        sb.append(' ');
        sb2.append("Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
        return AbstractC8195vw.s("success", "message", sb2.toString(), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071 A[PHI: r9
      0x0071: PHI (r9v7 java.lang.Object) = (r9v6 java.lang.Object), (r9v1 java.lang.Object) binds: [B:18:0x006e, B:11:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object C(Context context, CS cs) {
        C4505hA1 c4505hA1;
        int i;
        String str;
        q13 q13Var;
        if (cs instanceof C4505hA1) {
            c4505hA1 = (C4505hA1) cs;
            int i2 = c4505hA1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4505hA1.V = i2 - Integer.MIN_VALUE;
                C4505hA1 c4505hA12 = c4505hA1;
                Object obj = c4505hA12.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4505hA12.V;
                if (i != 0) {
                    LX2.c(obj);
                    String w = w();
                    KE ke = KE.a;
                    c4505hA12.Q = this;
                    c4505hA12.R = context;
                    c4505hA12.S = w;
                    c4505hA12.V = 1;
                    Object i3 = ke.i(true, c4505hA12);
                    if (i3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str = w;
                    obj = i3;
                    q13Var = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str2 = c4505hA12.S;
                    Context context2 = c4505hA12.R;
                    q13 q13Var2 = c4505hA12.Q;
                    LX2.c(obj);
                    str = str2;
                    context = context2;
                    q13Var = q13Var2;
                }
                c4505hA12.Q = null;
                c4505hA12.R = null;
                c4505hA12.S = null;
                c4505hA12.V = 2;
                obj = q13Var.B(context, (C6770qE) obj, true, str, c4505hA12);
                return obj != enumC7579tT ? enumC7579tT : obj;
            }
        }
        c4505hA1 = new C4505hA1(this, cs);
        C4505hA1 c4505hA122 = c4505hA1;
        Object obj2 = c4505hA122.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4505hA122.V;
        if (i != 0) {
        }
        c4505hA122.Q = null;
        c4505hA122.R = null;
        c4505hA122.S = null;
        c4505hA122.V = 2;
        obj2 = q13Var.B(context, (C6770qE) obj2, true, str, c4505hA122);
        if (obj2 != enumC7579tT2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0052  */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, UG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x00a3 -> B:10:0x00a8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object J(String str, int i, Z6 z6, CS cs) {
        CK1 ck1;
        q13 q13Var;
        int i2;
        String str2;
        C3874ef e;
        int i3;
        q13 q13Var2;
        C3874ef c3874ef;
        String str3;
        UG1 ug1;
        int i4;
        CK1 ck12;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        Object l;
        UG1 ug12;
        CharSequence charSequence;
        int i5;
        boolean z;
        int size;
        int length;
        String M;
        int i6 = 1;
        if (cs instanceof CK1) {
            ck1 = (CK1) cs;
            int i7 = ck1.a0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                ck1.a0 = i7 - Integer.MIN_VALUE;
                q13Var = this;
                Object obj = ck1.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = ck1.a0;
                String str4 = "";
                if (i2 != 0) {
                    LX2.c(obj);
                    str2 = str;
                    e = KL1.e(str2, false);
                    String M2 = M(e);
                    if (M2 != null) {
                        return new BK1(M2, "ok=true table=first cleared=" + e.O);
                    }
                    ?? obj2 = new Object();
                    obj2.N = "";
                    i3 = i;
                    ug12 = obj2;
                    if (1 <= i3) {
                        q13Var2 = q13Var;
                        c3874ef = e;
                        str3 = "";
                        ug1 = obj2;
                        i4 = 1;
                        ck12 = ck1;
                        interfaceC0543Ff0 = z6;
                        ck12.Q = q13Var2;
                        ck12.R = str2;
                        ck12.S = interfaceC0543Ff0;
                        ck12.T = c3874ef;
                        ck12.U = ug1;
                        ck12.V = str3;
                        ck12.W = i3;
                        ck12.X = i4;
                        ck12.a0 = i6;
                        l = interfaceC0543Ff0.l(ck12);
                        if (l != enumC7579tT) {
                        }
                    }
                    charSequence = (CharSequence) ug12.N;
                    if (charSequence.length() == 0) {
                    }
                    int size2 = ((List) e.Q).size();
                    String R2 = SK.R(SK.l0((List) e.Q, 4), ",", null, null, XD1.g0, 30);
                    if (R2.length() != 0) {
                    }
                    StringBuilder sb = new StringBuilder("ok=false why=");
                    sb.append((Object) charSequence);
                    sb.append(" left=");
                    sb.append(size2);
                    sb.append(" shapes=");
                    return new BK1(null, AbstractC6454oy.g(sb, r2, str4));
                }
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i8 = ck1.X;
                int i9 = ck1.W;
                String str5 = ck1.V;
                UG1 ug13 = ck1.U;
                C3874ef c3874ef2 = ck1.T;
                InterfaceC0543Ff0 interfaceC0543Ff02 = ck1.S;
                String str6 = ck1.R;
                q13Var2 = ck1.Q;
                LX2.c(obj);
                ck12 = ck1;
                interfaceC0543Ff0 = interfaceC0543Ff02;
                c3874ef = c3874ef2;
                ug1 = ug13;
                str3 = str5;
                i3 = i9;
                i4 = i8;
                AK1 ak1 = (AK1) obj;
                AbstractC3599dY2.d(ck12.O);
                int length2 = ak1.b.length();
                String str7 = "no_devanagari";
                InterfaceC0543Ff0 interfaceC0543Ff03 = interfaceC0543Ff0;
                String str8 = ak1.a;
                if (length2 == 0) {
                    if ((!AbstractC2396Xa2.p(str8) ? AbstractC6427or0.b(str8) ? AbstractC6427or0.c(str8) ? AbstractC4244g8.j("still_roman:", AbstractC6427or0.e(str8).size()) : "" : "no_devanagari" : "empty").length() == 0) {
                        return new BK1(str8, AbstractC4244g8.j("ok=true try=", i4));
                    }
                }
                String str9 = ak1.b;
                if (str9.length() == 0) {
                    if (AbstractC2396Xa2.p(str8)) {
                        str7 = "empty";
                    } else if (AbstractC6427or0.b(str8)) {
                        str7 = AbstractC6427or0.c(str8) ? AbstractC4244g8.j("still_roman:", AbstractC6427or0.e(str8).size()) : "";
                    }
                    str9 = str7;
                }
                if (((CharSequence) ug1.N).length() != 0) {
                    str9 = ug1.N + "," + str9;
                }
                ug1.N = str9;
                if (!AbstractC2396Xa2.p(str8) && AbstractC6427or0.b(str8) && JX2.n(str6).equals(JX2.n(str8))) {
                    length = AbstractC6427or0.f(str6).length();
                    int length3 = AbstractC6427or0.f(str8).length();
                    if (length > 0 && length3 * 2 >= length && length3 <= length * 2) {
                        C3874ef e2 = KL1.e(str8, false);
                        q13Var2.getClass();
                        M = M(e2);
                        if (M != null) {
                            Object obj3 = ug1.N;
                            StringBuilder h = AbstractC1815Rl1.h("ok=true try=", i4, " table=answer cleared=");
                            h.append(e2.O);
                            h.append(" after=");
                            h.append(obj3);
                            return new BK1(M, h.toString());
                        }
                    }
                }
                if (ak1.c) {
                    if (i4 >= i3 || (size = AbstractC6427or0.e(str8).size()) == 0) {
                        i5 = 1;
                        z = false;
                    } else {
                        z = false;
                        Iterator it = AbstractC1564Pa2.d0(AbstractC6427or0.f(str8), new char[]{' ', '\t', '\n', '\r'}, 0, 6).iterator();
                        int i10 = 0;
                        while (it.hasNext()) {
                            if (AbstractC6427or0.b((String) it.next())) {
                                i10++;
                            }
                        }
                        i5 = 1;
                        if (size >= i10) {
                            str4 = " stop=mostly_roman";
                            ug12 = ug1;
                            e = c3874ef;
                            charSequence = (CharSequence) ug12.N;
                            if (charSequence.length() == 0) {
                                charSequence = "-";
                            }
                            int size22 = ((List) e.Q).size();
                            String R22 = SK.R(SK.l0((List) e.Q, 4), ",", null, null, XD1.g0, 30);
                            String str10 = R22.length() != 0 ? R22 : "-";
                            StringBuilder sb2 = new StringBuilder("ok=false why=");
                            sb2.append((Object) charSequence);
                            sb2.append(" left=");
                            sb2.append(size22);
                            sb2.append(" shapes=");
                            return new BK1(null, AbstractC6454oy.g(sb2, str10, str4));
                        }
                    }
                    if (i4 != i3) {
                        i4 += i5;
                        i6 = i5;
                        str2 = str6;
                        interfaceC0543Ff0 = interfaceC0543Ff03;
                        ck12.Q = q13Var2;
                        ck12.R = str2;
                        ck12.S = interfaceC0543Ff0;
                        ck12.T = c3874ef;
                        ck12.U = ug1;
                        ck12.V = str3;
                        ck12.W = i3;
                        ck12.X = i4;
                        ck12.a0 = i6;
                        l = interfaceC0543Ff0.l(ck12);
                        if (l != enumC7579tT) {
                            return enumC7579tT;
                        }
                        str6 = str2;
                        obj = l;
                        AK1 ak12 = (AK1) obj;
                        AbstractC3599dY2.d(ck12.O);
                        int length22 = ak12.b.length();
                        String str72 = "no_devanagari";
                        InterfaceC0543Ff0 interfaceC0543Ff032 = interfaceC0543Ff0;
                        String str82 = ak12.a;
                        if (length22 == 0) {
                        }
                        String str92 = ak12.b;
                        if (str92.length() == 0) {
                        }
                        if (((CharSequence) ug1.N).length() != 0) {
                        }
                        ug1.N = str92;
                        if (!AbstractC2396Xa2.p(str82)) {
                            length = AbstractC6427or0.f(str6).length();
                            int length32 = AbstractC6427or0.f(str82).length();
                            if (length > 0) {
                                C3874ef e22 = KL1.e(str82, false);
                                q13Var2.getClass();
                                M = M(e22);
                                if (M != null) {
                                }
                            }
                        }
                        if (ak12.c) {
                        }
                    }
                }
                str4 = str3;
                ug12 = ug1;
                e = c3874ef;
                charSequence = (CharSequence) ug12.N;
                if (charSequence.length() == 0) {
                }
                int size222 = ((List) e.Q).size();
                String R222 = SK.R(SK.l0((List) e.Q, 4), ",", null, null, XD1.g0, 30);
                if (R222.length() != 0) {
                }
                StringBuilder sb22 = new StringBuilder("ok=false why=");
                sb22.append((Object) charSequence);
                sb22.append(" left=");
                sb22.append(size222);
                sb22.append(" shapes=");
                return new BK1(null, AbstractC6454oy.g(sb22, str10, str4));
            }
        }
        q13Var = this;
        ck1 = new CK1(q13Var, cs);
        Object obj4 = ck1.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = ck1.a0;
        String str42 = "";
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0084 -> B:10:0x0087). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object L(Context context, CS cs) {
        C4756iA1 c4756iA1;
        int i;
        C1310Mp0 c1310Mp0;
        int i2;
        int i3;
        if (cs instanceof C4756iA1) {
            c4756iA1 = (C4756iA1) cs;
            int i4 = c4756iA1.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c4756iA1.V = i4 - Integer.MIN_VALUE;
                Object obj = c4756iA1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4756iA1.V;
                if (i != 0) {
                    LX2.c(obj);
                    C1310Mp0 c1310Mp02 = MainActivity.k0;
                    if (MainActivity.l0 && TX2.b(MainActivity.o0, "play_room")) {
                        return Boolean.TRUE;
                    }
                    if (MainActivity.l0) {
                        M92 m92 = MainActivity.m0;
                        m92.getClass();
                        m92.j(null, "play_room");
                    } else {
                        try {
                            Intent intent = new Intent(context, (Class<?>) MainActivity.class);
                            intent.addFlags(805306368);
                            intent.putExtra("open_route", "play_room");
                            context.startActivity(intent);
                        } catch (Throwable unused) {
                        }
                    }
                    c1310Mp0 = c1310Mp02;
                    i2 = 30;
                    i3 = 0;
                    if (i3 < i2) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c4756iA1.S;
                    i2 = c4756iA1.R;
                    c1310Mp0 = c4756iA1.Q;
                    LX2.c(obj);
                    c1310Mp0.getClass();
                    if (!MainActivity.l0 && TX2.b(MainActivity.o0, "play_room")) {
                        return Boolean.TRUE;
                    }
                    i3++;
                    if (i3 < i2) {
                        c4756iA1.Q = c1310Mp0;
                        c4756iA1.R = i2;
                        c4756iA1.S = i3;
                        c4756iA1.V = 1;
                        if (AbstractC4040fJ2.d(100L, c4756iA1) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1310Mp0.getClass();
                        if (!MainActivity.l0) {
                        }
                        i3++;
                        if (i3 < i2) {
                            return Boolean.FALSE;
                        }
                    }
                }
            }
        }
        c4756iA1 = new C4756iA1(this, cs);
        Object obj2 = c4756iA1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4756iA1.V;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object O(CS cs) {
        C5005jA1 c5005jA1;
        int i;
        C3299cM1 c3299cM1;
        C1727Qp1 c1727Qp1;
        if (cs instanceof C5005jA1) {
            c5005jA1 = (C5005jA1) cs;
            int i2 = c5005jA1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5005jA1.S = i2 - Integer.MIN_VALUE;
                Object obj = c5005jA1.Q;
                Object obj2 = EnumC7579tT.N;
                i = c5005jA1.S;
                if (i != 0) {
                    LX2.c(obj);
                    Context context = MayaApplication.N;
                    Context context2 = MayaApplication.N;
                    if (context2 != null && (c3299cM1 = (C3299cM1) C0204By1.Y.n(context2).i.N.getValue()) != null && c3299cM1.c()) {
                        if (c3299cM1.h == EnumC3550dM1.P) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Ye random match hai (anjaan khiladi ke saath): isme tum Boss ki jagah nahi chal sakti aur chaal bhi nahi bata sakti, ye fair nahi hoga. Kuch nahi chala. Boss se bas itna kaho: \"random match me main tere liye nahi chal sakti, ye fair nahi hoga\". Boss khud chalein.", false);
                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                s.put("_reason", "blocked_by_policy");
                            }
                            return s;
                        }
                    }
                    KE ke = KE.a;
                    PE pe = (PE) KE.j.getValue();
                    String w = w();
                    if (pe == null || !pe.a()) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", FZ2.f(1, w), false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s2.put("_reason", "nothing_to_do");
                        }
                        return s2;
                    }
                    if (!pe.l) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", FZ2.f(4, w), false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s3.put("_reason", "nothing_to_do");
                        }
                        return s3;
                    }
                    c5005jA1.S = 1;
                    obj = ke.o(c5005jA1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                c1727Qp1 = (C1727Qp1) obj;
                if (c1727Qp1 == null) {
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("SUGGESTION (engine ki sabse achhi chaal, CHALI NAHI gayi): ", IZ2.g((C3778eH) c1727Qp1.O), ". Board pe teer se dikha di. Boss ko batao; chalni hai ya nahi, wo khud tay karenge (khud chalein, ya 'tu chal de' bolein to play_move_for_me). Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana."), true);
                }
                JSONObject s4 = AbstractC8195vw.s("success", "message", "Abhi suggestion nahi ban paya. Thodi der me dobara poochho.", false);
                if (!AbstractC2396Xa2.p("error")) {
                    s4.put("_reason", "error");
                }
                return s4;
            }
        }
        c5005jA1 = new C5005jA1(this, cs);
        Object obj3 = c5005jA1.Q;
        Object obj22 = EnumC7579tT.N;
        i = c5005jA1.S;
        if (i != 0) {
        }
        c1727Qp1 = (C1727Qp1) obj3;
        if (c1727Qp1 == null) {
        }
    }

    @Override // defpackage.W30
    public void c(O30 o30) {
    }

    @Override // defpackage.W30
    public void d(N2 n2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(CS cs, Context context, String str) {
        VG0 vg0;
        int i;
        AbstractC5032jH0 abstractC5032jH0;
        if (cs instanceof VG0) {
            vg0 = (VG0) cs;
            int i2 = vg0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vg0.T = i2 - Integer.MIN_VALUE;
                Object obj = vg0.R;
                Object obj2 = EnumC7579tT.N;
                i = vg0.T;
                if (i != 0) {
                    LX2.c(obj);
                    vg0.Q = context;
                    vg0.T = 1;
                    obj = j(vg0, context, str);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    context = vg0.Q;
                    LX2.c(obj);
                }
                abstractC5032jH0 = (AbstractC5032jH0) obj;
                int[] iArr = C0723Gy0.a;
                long a = C0723Gy0.a(context);
                long currentTimeMillis = System.currentTimeMillis();
                if ((abstractC5032jH0 instanceof C4281gH0) || a == 0 || currentTimeMillis <= 0) {
                    AbstractC5857mZ2.a = 0L;
                } else {
                    AbstractC5857mZ2.a = a ^ currentTimeMillis;
                    AbstractC5857mZ2.b = ((C4281gH0) abstractC5032jH0).a;
                }
                return abstractC5032jH0;
            }
        }
        vg0 = new VG0(this, cs);
        Object obj3 = vg0.R;
        Object obj22 = EnumC7579tT.N;
        i = vg0.T;
        if (i != 0) {
        }
        abstractC5032jH0 = (AbstractC5032jH0) obj3;
        int[] iArr2 = C0723Gy0.a;
        long a2 = C0723Gy0.a(context);
        long currentTimeMillis2 = System.currentTimeMillis();
        if (abstractC5032jH0 instanceof C4281gH0) {
        }
        AbstractC5857mZ2.a = 0L;
        return abstractC5032jH0;
    }

    @Override // defpackage.KR
    public long g(long j, long j2) {
        float max = Math.max(C5716m02.d(j2) / C5716m02.d(j), C5716m02.b(j2) / C5716m02.b(j));
        return AbstractC5102jY2.a(max, max);
    }

    @Override // defpackage.TD1
    public Object get() {
        return new ExecutorC6411on0(Executors.newSingleThreadExecutor());
    }

    @Override // defpackage.W30
    public void h(N30 n30) {
    }

    @Override // defpackage.W30
    public void i() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0117, code lost:
    
        if ((r0 instanceof defpackage.C3529dH0) == false) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object j(CS cs, Context context, String str) {
        WG0 wg0;
        int i;
        Object rk1;
        Context context2;
        String str2;
        q13 q13Var;
        String str3;
        String str4;
        Object obj;
        boolean z;
        String str5;
        String str6;
        Object obj2;
        if (cs instanceof WG0) {
            wg0 = (WG0) cs;
            int i2 = wg0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wg0.X = i2 - Integer.MIN_VALUE;
                WG0 wg02 = wg0;
                Object obj3 = wg02.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = wg02.X;
                Object obj4 = C3779eH0.a;
                if (i != 0) {
                    LX2.c(obj3);
                    String g = YO2.g("V+VWCrcycZx+px+0KJfraVrjQxOoaTzAP7gC9imM4A==");
                    if (g.length() == 0) {
                        return C4532hH0.a;
                    }
                    try {
                        rk1 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    String str7 = (String) rk1;
                    if (str7 == null) {
                        str7 = "";
                    }
                    if (str7.length() == 0 || str7.equals("unknown")) {
                        return C4783iH0.a;
                    }
                    boolean z2 = str.length() > 0;
                    wg02.Q = this;
                    wg02.R = context;
                    wg02.S = str;
                    wg02.T = g;
                    wg02.U = str7;
                    wg02.X = 1;
                    Object l = l(context, str7, g, str, z2, false, wg02);
                    if (l == enumC7579tT) {
                        return enumC7579tT;
                    }
                    context2 = context;
                    str2 = str;
                    q13Var = this;
                    str3 = str7;
                    obj3 = l;
                    str4 = g;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str5 = (String) wg02.R;
                        q13Var = wg02.Q;
                        LX2.c(obj3);
                        z = true;
                        obj2 = (AbstractC5032jH0) obj3;
                        if (!(obj2 instanceof C3529dH0)) {
                            obj4 = obj2;
                        }
                        str2 = str5;
                        obj = obj4;
                        File file = W5.a;
                        q13Var.getClass();
                        if (!(obj instanceof ZG0)) {
                            ZG0 zg0 = (ZG0) obj;
                            StringBuilder f = AbstractC8232w42.f(zg0.a, "ok granted=", " left=");
                            f.append(zg0.b);
                            f.append(" renew=");
                            f.append(zg0.c);
                            str6 = f.toString();
                        } else if (obj instanceof C4281gH0) {
                            str6 = AT0.e(((C4281gH0) obj).a, "unlimited recheck=");
                        } else if (obj instanceof C2777aH0) {
                            str6 = "banned";
                        } else if (obj instanceof C4030fH0) {
                            str6 = "trial_off";
                        } else if (obj instanceof C3278cH0) {
                            str6 = "quota_exhausted";
                        } else if (obj instanceof C4532hH0) {
                            str6 = "unreachable";
                        } else if (obj instanceof C3028bH0) {
                            str6 = "rate_limited";
                        } else if (obj instanceof C3779eH0) {
                            str6 = "server_fault";
                        } else if (obj instanceof C3529dH0) {
                            str6 = "need_proof";
                        } else {
                            if (!(obj instanceof C4783iH0)) {
                                throw new RuntimeException();
                            }
                            str6 = "untrusted";
                        }
                        if (str2.length() <= 0) {
                            z = false;
                        }
                        W5.c("LEASE " + str6 + " proof=" + z);
                        return obj;
                    }
                    String str8 = wg02.U;
                    String str9 = wg02.T;
                    str2 = wg02.S;
                    context2 = (Context) wg02.R;
                    q13 q13Var2 = wg02.Q;
                    LX2.c(obj3);
                    str3 = str8;
                    str4 = str9;
                    q13Var = q13Var2;
                }
                obj = (AbstractC5032jH0) obj3;
                if (str2.length() <= 0 && ((obj instanceof C3529dH0) || (obj instanceof ZG0))) {
                    wg02.Q = q13Var;
                    wg02.R = str2;
                    wg02.S = null;
                    wg02.T = null;
                    wg02.U = null;
                    wg02.X = 2;
                    Context context3 = context2;
                    z = true;
                    obj3 = q13Var.l(context3, str3, str4, str2, false, true, wg02);
                    if (obj3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str5 = str2;
                    obj2 = (AbstractC5032jH0) obj3;
                    if (!(obj2 instanceof C3529dH0)) {
                    }
                    str2 = str5;
                    obj = obj4;
                    File file2 = W5.a;
                    q13Var.getClass();
                    if (!(obj instanceof ZG0)) {
                    }
                    if (str2.length() <= 0) {
                    }
                    W5.c("LEASE " + str6 + " proof=" + z);
                    return obj;
                }
                z = true;
            }
        }
        wg0 = new WG0(this, cs);
        WG0 wg022 = wg0;
        Object obj32 = wg022.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = wg022.X;
        Object obj42 = C3779eH0.a;
        if (i != 0) {
        }
        obj = (AbstractC5032jH0) obj32;
        if (str2.length() <= 0) {
        }
        z = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(13:89|(1:91)|92|93|94|95|(1:97)|98|(1:100)(2:134|(1:138))|101|102|67|(2:74|(1:76)(3:77|11|(2:144|145)(0)))(1:71)) */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0243, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0244, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, UG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x03ae -> B:11:0x03b4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object l(Context context, String str, String str2, String str3, boolean z, boolean z2, CS cs) {
        XG0 xg0;
        int i;
        String str4;
        String str5;
        boolean z3;
        boolean z4;
        UG1 ug1;
        XG0 xg02;
        int i2;
        int i3;
        Context context2;
        String str6;
        C4532hH0 c4532hH0;
        String str7;
        String str8;
        UG1 ug12;
        boolean z5;
        boolean z6;
        int i4;
        int i5;
        Context context3;
        int i6;
        EnumC7579tT enumC7579tT;
        String str9;
        AbstractC1054Kd abstractC1054Kd;
        int i7;
        int i8;
        EnumC7579tT enumC7579tT2;
        boolean z7;
        boolean z8;
        Context context4;
        String str10;
        String str11;
        String str12;
        XG0 xg03;
        Object obj;
        String str13;
        int i9;
        Object d;
        EnumC7579tT enumC7579tT3;
        if (cs instanceof XG0) {
            xg0 = (XG0) cs;
            int i10 = xg0.c0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xg0.c0 = i10 - Integer.MIN_VALUE;
                Object obj2 = xg0.a0;
                EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
                i = xg0.c0;
                C4532hH0 c4532hH02 = C4532hH0.a;
                if (i != 0) {
                    LX2.c(obj2);
                    ?? obj3 = new Object();
                    obj3.N = c4532hH02;
                    str4 = str2;
                    str5 = str3;
                    z3 = z;
                    z4 = z2;
                    ug1 = obj3;
                    xg02 = xg0;
                    i2 = 0;
                    i3 = 3;
                    context2 = context;
                    str6 = str;
                    if (i2 < i3) {
                    }
                } else if (i == 1) {
                    i6 = xg0.Z;
                    i5 = xg0.Y;
                    i4 = xg0.X;
                    z6 = xg0.W;
                    z5 = xg0.V;
                    UG1 ug13 = xg0.U;
                    String str14 = xg0.T;
                    str8 = xg0.S;
                    str7 = xg0.R;
                    context3 = xg0.Q;
                    LX2.c(obj2);
                    enumC7579tT = enumC7579tT4;
                    c4532hH0 = c4532hH02;
                    str9 = str14;
                    ug12 = ug13;
                    abstractC1054Kd = (AbstractC1054Kd) obj2;
                    if (abstractC1054Kd instanceof C0846Id) {
                    }
                    str10 = str8;
                    str11 = str7;
                    xg03 = xg0;
                    ug12.N = obj;
                    if (obj instanceof C4532hH0) {
                    }
                    long j = T[i6];
                    xg02 = xg03;
                    Context context5 = context4;
                    xg02.Q = context5;
                    String str15 = str11;
                    xg02.R = str15;
                    str13 = str10;
                    xg02.S = str13;
                    String str16 = str12;
                    xg02.T = str16;
                    xg02.U = ug12;
                    z3 = z8;
                    xg02.V = z3;
                    z4 = z7;
                    xg02.W = z4;
                    int i11 = i8;
                    xg02.X = i11;
                    i9 = i7;
                    xg02.Y = i9;
                    xg02.c0 = 2;
                    d = AbstractC4040fJ2.d(j, xg02);
                    enumC7579tT3 = enumC7579tT2;
                    if (d != enumC7579tT3) {
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i12 = xg0.Y;
                    int i13 = xg0.X;
                    boolean z9 = xg0.W;
                    boolean z10 = xg0.V;
                    UG1 ug14 = xg0.U;
                    String str17 = xg0.T;
                    String str18 = xg0.S;
                    String str19 = xg0.R;
                    Context context6 = xg0.Q;
                    LX2.c(obj2);
                    int i14 = 1;
                    enumC7579tT3 = enumC7579tT4;
                    c4532hH0 = c4532hH02;
                    context2 = context6;
                    z3 = z10;
                    xg02 = xg0;
                    str6 = str19;
                    z4 = z9;
                    ug1 = ug14;
                    i3 = i13;
                    i9 = i12;
                    str5 = str17;
                    str13 = str18;
                    i2 = i9 + i14;
                    enumC7579tT4 = enumC7579tT3;
                    str4 = str13;
                    c4532hH02 = c4532hH0;
                    if (i2 < i3) {
                        JSONObject r = AbstractC8195vw.r("device_id", str6, "app_version", "5.2.67");
                        int[] iArr = C0723Gy0.a;
                        String d2 = C0723Gy0.d(context2);
                        if (d2 == null) {
                            d2 = "";
                        }
                        r.put("signature_hash", d2);
                        r.put("tamper", C0723Gy0.c);
                        if (z4 && str5.length() > 0) {
                            r.put("license_proof", str5);
                        }
                        if (z3) {
                            r.put("has_license_proof", true);
                        }
                        C0868Ii1 c0868Ii1 = UY1.a;
                        List m = TK.m(AbstractC6063nO2.b, AbstractC6063nO2.c);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj4 : m) {
                            C4532hH0 c4532hH03 = c4532hH02;
                            if (!(((int[]) obj4).length == 0)) {
                                arrayList.add(obj4);
                            }
                            c4532hH02 = c4532hH03;
                        }
                        c4532hH0 = c4532hH02;
                        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            int[] iArr2 = (int[]) it.next();
                            int length = iArr2.length;
                            Iterator it2 = it;
                            byte[] bArr = new byte[length];
                            EnumC7579tT enumC7579tT5 = enumC7579tT4;
                            int i15 = 0;
                            while (i15 < length) {
                                bArr[i15] = (byte) (iArr2[i15] ^ AbstractC6063nO2.a[i15 % 16]);
                                i15++;
                                iArr2 = iArr2;
                            }
                            arrayList2.add(bArr);
                            it = it2;
                            enumC7579tT4 = enumC7579tT5;
                        }
                        EnumC7579tT enumC7579tT6 = enumC7579tT4;
                        J8 j8 = new J8(str6, 24);
                        xg02.Q = context2;
                        xg02.R = str6;
                        xg02.S = str4;
                        xg02.T = str5;
                        xg02.U = ug1;
                        xg02.V = z3;
                        xg02.W = z4;
                        xg02.X = i3;
                        xg02.Y = i2;
                        xg02.Z = i2;
                        xg02.c0 = 1;
                        Object h = KX2.h(AbstractC7349sY.b, new TY1(str4, "/api/v1/lease", true, r, 90000L, j8, str6, arrayList2, null), xg02);
                        enumC7579tT = enumC7579tT6;
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str7 = str6;
                        str8 = str4;
                        i6 = i2;
                        xg0 = xg02;
                        z6 = z4;
                        i4 = i3;
                        ug12 = ug1;
                        z5 = z3;
                        i5 = i6;
                        String str20 = str5;
                        context3 = context2;
                        obj2 = h;
                        str9 = str20;
                        abstractC1054Kd = (AbstractC1054Kd) obj2;
                        if (abstractC1054Kd instanceof C0846Id) {
                            int C = AbstractC8195vw.C(((C0846Id) abstractC1054Kd).a);
                            if (C == 0) {
                                str12 = str9;
                                enumC7579tT2 = enumC7579tT;
                                context4 = context3;
                                i7 = i5;
                                i8 = i4;
                                z7 = z6;
                                z8 = z5;
                                str10 = str8;
                                str11 = str7;
                                obj = c4532hH0;
                                xg03 = xg0;
                                ug12.N = obj;
                                if (obj instanceof C4532hH0) {
                                }
                                long j2 = T[i6];
                                xg02 = xg03;
                                Context context52 = context4;
                                xg02.Q = context52;
                                String str152 = str11;
                                xg02.R = str152;
                                str13 = str10;
                                xg02.S = str13;
                                String str162 = str12;
                                xg02.T = str162;
                                xg02.U = ug12;
                                z3 = z8;
                                xg02.V = z3;
                                z4 = z7;
                                xg02.W = z4;
                                int i112 = i8;
                                xg02.X = i112;
                                i9 = i7;
                                xg02.Y = i9;
                                xg02.c0 = 2;
                                d = AbstractC4040fJ2.d(j2, xg02);
                                enumC7579tT3 = enumC7579tT2;
                                if (d != enumC7579tT3) {
                                }
                            } else {
                                if (C == 1) {
                                    obj = C3028bH0.a;
                                } else {
                                    if (C != 2 && C != 3) {
                                        throw new RuntimeException();
                                    }
                                    obj = C3779eH0.a;
                                }
                                str12 = str9;
                                enumC7579tT2 = enumC7579tT;
                                context4 = context3;
                                i7 = i5;
                                i8 = i4;
                                z7 = z6;
                                z8 = z5;
                            }
                        } else {
                            boolean z11 = abstractC1054Kd instanceof C0950Jd;
                            C4783iH0 c4783iH0 = C4783iH0.a;
                            if (z11) {
                                if (((C0950Jd) abstractC1054Kd).a == 2) {
                                    W5.c("LEASE untrusted cause=clock_skew (phone date/time out by more than 10 min)");
                                }
                                str12 = str9;
                                enumC7579tT2 = enumC7579tT;
                                context4 = context3;
                                i7 = i5;
                                i8 = i4;
                                z7 = z6;
                                z8 = z5;
                                obj = c4783iH0;
                            } else {
                                if (!(abstractC1054Kd instanceof C0742Hd)) {
                                    throw new RuntimeException();
                                }
                                C0742Hd c0742Hd = (C0742Hd) abstractC1054Kd;
                                String str21 = c0742Hd.b;
                                if (str21 != null) {
                                    R = str21;
                                    S = System.currentTimeMillis();
                                }
                                ExecutorService executorService = AbstractC4957iz0.a;
                                i7 = i5;
                                i8 = i4;
                                enumC7579tT2 = enumC7579tT;
                                long optLong = c0742Hd.a.optLong("intimacy_cleared_at", 0L);
                                Context applicationContext = context3.getApplicationContext();
                                Object rk1 = applicationContext.getSharedPreferences("maya_intimacy", 0);
                                if (rk1 instanceof RK1) {
                                    rk1 = null;
                                }
                                SharedPreferences sharedPreferences = (SharedPreferences) rk1;
                                if (sharedPreferences == null) {
                                    z7 = z6;
                                    z8 = z5;
                                } else {
                                    z7 = z6;
                                    z8 = z5;
                                    long j3 = sharedPreferences.getLong("review_cleared_applied", 0L);
                                    if (optLong > 0 && optLong != j3) {
                                        AbstractC4957iz0.a.execute(new RunnableC5342kW(applicationContext, sharedPreferences, optLong));
                                    }
                                }
                                JSONObject jSONObject = c0742Hd.a;
                                String optString = jSONObject.optString("action");
                                boolean optBoolean = jSONObject.optBoolean("unlimited", false);
                                long optLong2 = jSONObject.optLong("granted_ms", 0L);
                                context4 = context3;
                                long optLong3 = jSONObject.optLong("remaining_ms", 0L);
                                long optLong4 = jSONObject.optLong("renew_lead_ms", 15000L);
                                String optString2 = jSONObject.optString("reason");
                                str10 = str8;
                                str11 = str7;
                                long optLong5 = jSONObject.optLong("resets_at", 0L);
                                str12 = str9;
                                xg03 = xg0;
                                long optLong6 = jSONObject.optLong("recheck_ms", 120000L);
                                switch (optString.hashCode()) {
                                    case -1396343010:
                                        if (optString.equals("banned")) {
                                            if (AbstractC2396Xa2.p(optString2)) {
                                                optString2 = "Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo.";
                                            }
                                            obj = new C2777aH0(optString2);
                                            break;
                                        }
                                        obj = c4783iH0;
                                        break;
                                    case -992973733:
                                        if (optString.equals("need_proof")) {
                                            obj = C3529dH0.a;
                                            break;
                                        }
                                        obj = c4783iH0;
                                        break;
                                    case -816090938:
                                        if (optString.equals("trial_off")) {
                                            if (AbstractC2396Xa2.p(optString2)) {
                                                optString2 = "Free trial abhi band hai. License lene par unlimited baat ho sakti hai.";
                                            }
                                            obj = new C4030fH0(optString2);
                                            break;
                                        }
                                        obj = c4783iH0;
                                        break;
                                    case 3548:
                                        if (optString.equals("ok")) {
                                            if (optBoolean) {
                                                obj = new C4281gH0(BU2.m(optLong6, 5000L, 600000L));
                                                break;
                                            } else if (optLong2 <= 0) {
                                                obj = new C3278cH0(optLong5);
                                                break;
                                            } else {
                                                obj = new ZG0(optLong2, BU2.f(optLong3, 0L), BU2.i(BU2.m(optLong2 - (optLong4 > 0 ? optLong4 : 15000L), 5000L, 120000L), optLong2));
                                                break;
                                            }
                                        }
                                        obj = c4783iH0;
                                        break;
                                    case 934298178:
                                        if (optString.equals("quota_exhausted")) {
                                            obj = new C3278cH0(optLong5);
                                            break;
                                        }
                                        obj = c4783iH0;
                                        break;
                                    default:
                                        obj = c4783iH0;
                                        break;
                                }
                                ug12.N = obj;
                                if (((obj instanceof C4532hH0) && !(obj instanceof C3779eH0)) || i6 >= 2) {
                                    return obj;
                                }
                                long j22 = T[i6];
                                xg02 = xg03;
                                Context context522 = context4;
                                xg02.Q = context522;
                                String str1522 = str11;
                                xg02.R = str1522;
                                str13 = str10;
                                xg02.S = str13;
                                String str1622 = str12;
                                xg02.T = str1622;
                                xg02.U = ug12;
                                z3 = z8;
                                xg02.V = z3;
                                z4 = z7;
                                xg02.W = z4;
                                int i1122 = i8;
                                xg02.X = i1122;
                                i9 = i7;
                                xg02.Y = i9;
                                xg02.c0 = 2;
                                d = AbstractC4040fJ2.d(j22, xg02);
                                enumC7579tT3 = enumC7579tT2;
                                if (d != enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                context2 = context522;
                                ug1 = ug12;
                                str6 = str1522;
                                str5 = str1622;
                                i3 = i1122;
                                i14 = 1;
                                i2 = i9 + i14;
                                enumC7579tT4 = enumC7579tT3;
                                str4 = str13;
                                c4532hH02 = c4532hH0;
                                if (i2 < i3) {
                                    return ug1.N;
                                }
                            }
                        }
                        str10 = str8;
                        str11 = str7;
                        xg03 = xg0;
                        ug12.N = obj;
                        if (obj instanceof C4532hH0) {
                        }
                        long j222 = T[i6];
                        xg02 = xg03;
                        Context context5222 = context4;
                        xg02.Q = context5222;
                        String str15222 = str11;
                        xg02.R = str15222;
                        str13 = str10;
                        xg02.S = str13;
                        String str16222 = str12;
                        xg02.T = str16222;
                        xg02.U = ug12;
                        z3 = z8;
                        xg02.V = z3;
                        z4 = z7;
                        xg02.W = z4;
                        int i11222 = i8;
                        xg02.X = i11222;
                        i9 = i7;
                        xg02.Y = i9;
                        xg02.c0 = 2;
                        d = AbstractC4040fJ2.d(j222, xg02);
                        enumC7579tT3 = enumC7579tT2;
                        if (d != enumC7579tT3) {
                        }
                    }
                }
            }
        }
        xg0 = new XG0(this, cs);
        Object obj22 = xg0.a0;
        EnumC7579tT enumC7579tT42 = EnumC7579tT.N;
        i = xg0.c0;
        C4532hH0 c4532hH022 = C4532hH0.a;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object p(CS cs, Context context, String str) {
        C3752eA1 c3752eA1;
        int i;
        Context context2;
        String str2;
        q13 q13Var;
        AbstractC7769uE abstractC7769uE;
        String s;
        if (cs instanceof C3752eA1) {
            c3752eA1 = (C3752eA1) cs;
            int i2 = c3752eA1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3752eA1.V = i2 - Integer.MIN_VALUE;
                C3752eA1 c3752eA12 = c3752eA1;
                Object obj = c3752eA12.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3752eA12.V;
                if (i != 0) {
                    LX2.c(obj);
                    KE ke = KE.a;
                    if (!KE.c()) {
                        return null;
                    }
                    String w = w();
                    c3752eA12.Q = this;
                    c3752eA12.R = context;
                    c3752eA12.S = w;
                    c3752eA12.V = 1;
                    obj = ke.m(str, c3752eA12);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    context2 = context;
                    str2 = w;
                    q13Var = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return (JSONObject) obj;
                    }
                    str2 = c3752eA12.S;
                    context2 = c3752eA12.R;
                    q13Var = c3752eA12.Q;
                    LX2.c(obj);
                }
                abstractC7769uE = (AbstractC7769uE) obj;
                if (!(abstractC7769uE instanceof C7519tE)) {
                    C7519tE c7519tE = (C7519tE) abstractC7769uE;
                    String f = FZ2.f(c7519tE.a, str2);
                    q13Var.getClass();
                    int C = AbstractC8195vw.C(c7519tE.a);
                    String str3 = C != 4 ? C != 5 ? C != 6 ? "nothing_to_do" : "blocked_by_policy" : "error" : "needs_input";
                    JSONObject s2 = AbstractC8195vw.s("success", "message", f, false);
                    if (AbstractC2396Xa2.p(str3)) {
                        return s2;
                    }
                    s2.put("_reason", str3);
                    return s2;
                }
                if (!(abstractC7769uE instanceof C7019rE)) {
                    if (!(abstractC7769uE instanceof C7269sE)) {
                        throw new RuntimeException();
                    }
                    C6770qE c6770qE = ((C7269sE) abstractC7769uE).a;
                    c3752eA12.Q = null;
                    c3752eA12.R = null;
                    c3752eA12.S = null;
                    c3752eA12.V = 2;
                    q13Var.getClass();
                    obj = q13Var.B(context2, c6770qE, false, w(), c3752eA12);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return (JSONObject) obj;
                }
                AbstractC6998r82 abstractC6998r82 = ((C7019rE) abstractC7769uE).a;
                if (abstractC6998r82 instanceof C6249o82) {
                    C6249o82 c6249o82 = (C6249o82) abstractC6998r82;
                    if (c6249o82.a == 2) {
                        int i3 = c6249o82.c;
                        StringBuilder sb = new StringBuilder();
                        sb.append((char) ((i3 & 7) + 97));
                        sb.append((char) ((i3 >> 3) + 49));
                        s = AbstractC2628Zg2.l(sb.toString(), " pe Boss ka nahi, ", FZ2.d(str2), " ka mohra hai. Chaal NAHI chali; Boss se dobara poochho.");
                        JSONObject s3 = AbstractC8195vw.s("success", "message", s, false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            return s3;
                        }
                        s3.put("_reason", "needs_input");
                        return s3;
                    }
                }
                s = AbstractC2396Xa2.s(IZ2.k(abstractC6998r82), "chess_start", "nayi game (screen pe Rematch)", false);
                JSONObject s32 = AbstractC8195vw.s("success", "message", s, false);
                if (!AbstractC2396Xa2.p("needs_input")) {
                }
            }
        }
        c3752eA1 = new C3752eA1(this, cs);
        C3752eA1 c3752eA122 = c3752eA1;
        Object obj2 = c3752eA122.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3752eA122.V;
        if (i != 0) {
        }
        abstractC7769uE = (AbstractC7769uE) obj2;
        if (!(abstractC7769uE instanceof C7519tE)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object q(Context context, CS cs) {
        C4003fA1 c4003fA1;
        int i;
        PE pe;
        q13 q13Var;
        String str;
        List list;
        int C;
        int i2 = 2;
        if (cs instanceof C4003fA1) {
            c4003fA1 = (C4003fA1) cs;
            int i3 = c4003fA1.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4003fA1.U = i3 - Integer.MIN_VALUE;
                Object obj = c4003fA1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4003fA1.U;
                if (i != 0) {
                    LX2.c(obj);
                    KE ke = KE.a;
                    PE pe2 = (PE) KE.j.getValue();
                    if (pe2 == null) {
                        return null;
                    }
                    if (!pe2.a() && pe2.o == null) {
                        return null;
                    }
                    c4003fA1.Q = this;
                    c4003fA1.R = pe2;
                    c4003fA1.U = 1;
                    Object L = L(context, c4003fA1);
                    if (L == enumC7579tT) {
                        return enumC7579tT;
                    }
                    pe = pe2;
                    obj = L;
                    q13Var = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pe = c4003fA1.R;
                    q13Var = c4003fA1.Q;
                    LX2.c(obj);
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                q13Var.getClass();
                RL1 rl1 = pe.f;
                str = rl1 == null ? rl1.b : null;
                if (str == null) {
                    str = "";
                }
                String d = FZ2.d(str);
                int i4 = pe.d;
                StringBuilder sb = new StringBuilder(AbstractC6454oy.g(AbstractC8195vw.o("Dost ke saath chess: Boss ", i4 != 0 ? "safed" : "kaala", ", ", d, " "), (i4 ^ 1) == 0 ? "safed" : "kaala", ". Chaalein: "));
                list = pe.j;
                if (list.isEmpty()) {
                    ArrayList arrayList = new ArrayList(UK.t(list, 10));
                    int i5 = 0;
                    for (Object obj2 : list) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            TK.s();
                            throw null;
                        }
                        QL1 ql1 = (QL1) obj2;
                        arrayList.add((ql1.a.e == 0 ? AbstractC8195vw.f((i5 / i2) + 1, ". ") : "") + ql1.a.b + (ql1.d ? " (tumne Boss ke liye)" : ""));
                        i5 = i6;
                        i2 = 2;
                    }
                    sb.append(SK.R(SK.m0(12, arrayList), " ", null, null, null, 62));
                } else {
                    sb.append("abhi koi nahi");
                }
                sb.append(". ");
                sb.append(FZ2.e(pe.m, pe.l, pe.i, str, pe.o));
                sb.append(' ');
                sb.append(IZ2.f(pe.g));
                sb.append(' ');
                if (pe.p) {
                    sb.append(d.concat(" abhi offline hain (unki seat 90 second rukti hai). "));
                }
                C = AbstractC8195vw.C(pe.r);
                if (C != 1) {
                    AbstractC1815Rl1.k("Boss ne draw offer kiya hai, ", d, " ke jawab ka intezaar. ", sb);
                } else if (C == 2) {
                    sb.append(d.concat(" ne draw offer kiya hai: faisla Boss ka (screen pe). "));
                }
                if (pe.v) {
                    sb.append("Rated game: tum Boss ki jagah nahi chal sakti. ");
                }
                sb.append("Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
                return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(sb.toString(), " ", !booleanValue ? "Board Boss ke saamne screen pe hai." : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): bina dekhe bhi bol ke khel sakte hain."), true);
            }
        }
        c4003fA1 = new C4003fA1(this, cs);
        Object obj3 = c4003fA1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4003fA1.U;
        if (i != 0) {
        }
        boolean booleanValue2 = ((Boolean) obj3).booleanValue();
        q13Var.getClass();
        RL1 rl12 = pe.f;
        if (rl12 == null) {
        }
        if (str == null) {
        }
        String d2 = FZ2.d(str);
        int i42 = pe.d;
        StringBuilder sb2 = new StringBuilder(AbstractC6454oy.g(AbstractC8195vw.o("Dost ke saath chess: Boss ", i42 != 0 ? "safed" : "kaala", ", ", d2, " "), (i42 ^ 1) == 0 ? "safed" : "kaala", ". Chaalein: "));
        list = pe.j;
        if (list.isEmpty()) {
        }
        sb2.append(". ");
        sb2.append(FZ2.e(pe.m, pe.l, pe.i, str, pe.o));
        sb2.append(' ');
        sb2.append(IZ2.f(pe.g));
        sb2.append(' ');
        if (pe.p) {
        }
        C = AbstractC8195vw.C(pe.r);
        if (C != 1) {
        }
        if (pe.v) {
        }
        sb2.append("Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
        return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(sb2.toString(), " ", !booleanValue2 ? "Board Boss ke saamne screen pe hai." : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): bina dekhe bhi bol ke khel sakte hain."), true);
    }

    public synchronized UF v(String str) {
        UF uf;
        try {
            LinkedHashMap linkedHashMap = UF.d;
            uf = (UF) linkedHashMap.get(str);
            if (uf == null) {
                uf = (UF) linkedHashMap.get(AbstractC2396Xa2.u(str, "TLS_", false) ? "SSL_".concat(str.substring(4)) : AbstractC2396Xa2.u(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str);
                if (uf == null) {
                    uf = new UF(str);
                }
                linkedHashMap.put(str, uf);
            }
        } catch (Throwable th) {
            throw th;
        }
        return uf;
    }

    public C4526hF2 z(Context context) {
        C4526hF2 c4526hF2 = C4526hF2.V;
        if (c4526hF2 == null) {
            synchronized (this) {
                c4526hF2 = C4526hF2.V;
                if (c4526hF2 == null) {
                    c4526hF2 = new C4526hF2(context.getApplicationContext(), 3);
                    C4526hF2.V = c4526hF2;
                }
            }
        }
        return c4526hF2;
    }
}
