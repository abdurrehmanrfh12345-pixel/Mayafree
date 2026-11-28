package defpackage;

import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: mi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5893mi2 {
    public static final Set a = AbstractC7835uU1.h("github.com", "objects.githubusercontent.com", "release-assets.githubusercontent.com", "github-releases.githubusercontent.com");

    public static C3889ei2 a(String str) {
        Object rk1;
        JSONArray optJSONArray;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("assets")) == null) {
            return null;
        }
        int length = optJSONArray.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null && TX2.b(optJSONObject.optString("name"), "Termux.apk")) {
                String optString = optJSONObject.optString("browser_download_url");
                String b = b(optString);
                if (!(b == null ? false : a.contains(b))) {
                    return null;
                }
                String optString2 = optJSONObject.optString("url");
                if (TX2.b(b(optString2), "api.github.com")) {
                    String concat = "/".concat(AbstractC1564Pa2.h0(AbstractC1564Pa2.X("https://", optString2), '/', ""));
                    if (AbstractC2396Xa2.u(concat, "/repos/HunterisLive-1/Turmux-setup/releases/assets/", false)) {
                        String X = AbstractC1564Pa2.X("/repos/HunterisLive-1/Turmux-setup/releases/assets/", concat);
                        if (X.length() > 0) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= X.length()) {
                                    z = true;
                                    break;
                                }
                                if (!Character.isDigit(X.charAt(i2))) {
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                }
                return new C3889ei2(optString, optJSONObject.optLong("size", 0L), z ? optString2 : null);
            }
        }
        return null;
    }

    public static String b(String str) {
        if (!AbstractC2396Xa2.u(str, "https://", false)) {
            return null;
        }
        String X = AbstractC1564Pa2.X("https://", str);
        String l0 = AbstractC1564Pa2.l0(X, '/', X);
        String l02 = AbstractC1564Pa2.l0(l0, '?', l0);
        String l03 = AbstractC1564Pa2.l0(l02, '#', l02);
        if (AbstractC1564Pa2.y(l03, '@') || AbstractC1564Pa2.y(l03, ':')) {
            return null;
        }
        return l03.toLowerCase(Locale.ROOT);
    }

    public static AbstractC5643li2 c(Integer num, int i, long j, long j2, String str) {
        if (num == null) {
            return new C4642hi2(7);
        }
        if (num.intValue() == 8) {
            return (str == null || str.length() == 0) ? new C4642hi2(3) : new C5393ki2(str);
        }
        if (num.intValue() == 16) {
            return new C4642hi2((i == 1006 || i == 1007) ? 4 : 3);
        }
        return new C4391gi2(BU2.f(j, 0L), j2);
    }

    public static String d(AbstractC5643li2 abstractC5643li2) {
        if (abstractC5643li2.equals(C4892ii2.b) ? true : abstractC5643li2.equals(C4892ii2.a)) {
            return "Termux ka download shuru kar rahi hoon (~114 MB, owner ke GitHub release se). Abhi kuch install nahi hua — 'ho gaya' mat bolna.";
        }
        if (abstractC5643li2 instanceof C4391gi2) {
            C4391gi2 c4391gi2 = (C4391gi2) abstractC5643li2;
            long j = 1048576;
            long j2 = c4391gi2.a / j;
            long j3 = c4391gi2.b;
            StringBuilder m = AbstractC8195vw.m("Termux download ho raha hai: ", j2, " MB", j3 > 0 ? AbstractC1815Rl1.f(j3 / j, " / ", " MB") : "");
            m.append(". Ho jaane pe Android ka installer khulega aur user ko sirf Install dabana hoga. Install hua ya nahi, wo main tabhi bataungi jab phone pe Termux sach me dikhe — abhi 'install ho gaya' MAT bolna. Thodi der baad yahi tool dobara chalao to bata dungi kahan tak pahuncha.");
            return m.toString();
        }
        if (abstractC5643li2 instanceof C5393ki2) {
            return "Termux.apk download ho gaya (Download folder me). User ko bolo Maya app me Terminal page (ya Settings → Advanced → Permissions → Termux commands) pe Install dabaye — phir Android ke installer me Install. Abhi install NAHI hua hai.";
        }
        if (abstractC5643li2 instanceof C5142ji2) {
            return "Android ka installer khul gaya hai — user ko bolo wahan Install dabaye. Installer pe kya hua wo mujhe Android nahi batata, isliye 'install ho gaya' tab tak MAT bolna jab tak ye tool khud na kahe.";
        }
        if (abstractC5643li2.equals(C4892ii2.c)) {
            return "Termux phone pe install ho gaya — maine phone se check kiya. Ab user ek baar Termux kholke use chalu hone de; phir koi bhi Termux command chalao, permission ka popup apne aap aayega.";
        }
        if (!(abstractC5643li2 instanceof C4642hi2)) {
            throw new RuntimeException();
        }
        switch (AbstractC8195vw.C(((C4642hi2) abstractC5643li2).a)) {
            case 0:
                return "Termux ka download nahi hua: internet nahi mila. Internet chalu karke dobara bolo.";
            case 1:
                return "GitHub pe owner ke release me Termux.apk nahi mila, isliye download nahi hua. User F-Droid se Termux le sakta hai (f-droid.org/packages/com.termux) — Play Store wala nahi.";
            case 2:
                return "Termux ka download fail ho gaya (GitHub ke dono raaste try kiye). Thodi der baad dobara koshish karun? User haan bole to yahi tool dobara chalao. Ya user browser me github.com/HunterisLive-1/Turmux-setup/releases/latest kholke Termux.apk khud download kar le.";
            case 3:
                return "Termux ka download nahi hua: phone me jagah kam hai (~130 MB chahiye). Pehle kuch jagah khali karo.";
            case 4:
                return "Phone ka Download Manager band hai, isliye download shuru hi nahi hua. Settings → Apps me 'Download Manager' ko enable karna padega, ya F-Droid se Termux lo.";
            case 5:
                return "Download ho gaya par installer nahi khula. User Files app me Download folder kholke Termux.apk pe khud tap kare.";
            case 6:
                return "Termux ka download rok diya gaya (shayad notification se). Dobara chahiye to user bole, main phir se shuru kar dungi.";
            default:
                throw new RuntimeException();
        }
    }
}
