package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class RZ2 {
    public static JSONObject a() {
        JSONObject s = AbstractC8195vw.s("success", "message", "Is phone se abhi koi Maya Home box juda nahi hai, isliye light, fan ya plug main on/off nahi kar sakti. Ye kharabi nahi hai, box add karna baaki hai. Box jodne ka tareeka: app ka side menu kholo, 'Maya Home' pe jao, box ki power on karo aur Scan wala button dabao (phone aur box ek hi WiFi pe hon), ya Bluetooth se add karne wala button dabao (WiFi nahi chahiye). User ne TV ya AC kaha ho to sach batao: unhe remote (IR) ki tarah main nahi chala sakti, box ke plug se sirf unki power on/off hoti hai. User ko yahi seedha batao, aur box judne tak ye dobara mat chalao.", false);
        if (!AbstractC2396Xa2.p("needs_permission")) {
            s.put("_reason", "needs_permission");
        }
        return s;
    }

    public static String b(String str, String str2) {
        return GD1.a(str) ? d(str, str2) : "";
    }

    public static String c(String str, EnumC2336Wl2 enumC2336Wl2, int i, int i2, int i3, int i4, String str2) {
        String concat;
        String str3 = "";
        if (i <= 0 && i2 <= 0 && i3 <= 0 && i4 <= 0) {
            return "";
        }
        int i5 = enumC2336Wl2 == null ? -1 : AbstractC7548tL0.a[enumC2336Wl2.ordinal()];
        if (i5 == -1) {
            concat = str.concat(" ke paas kaun sa plan hai, ye abhi server se confirm nahi hua. Poochhein to andaaza mat lagao: bolo ki abhi confirm nahi ho paa raha, thodi der me dobara pooch lein.");
        } else if (i5 == 1) {
            concat = str.concat(" ke paas pura Maya + Pro Max dono hai.");
        } else if (i5 == 2) {
            concat = str.concat(" ke paas pura Maya hai, Pro Max nahi.");
        } else {
            if (i5 != 3) {
                throw new RuntimeException();
            }
            concat = str.concat(" abhi free version pe hain.");
        }
        String i6 = i > 0 ? AbstractC5894mj.i("- Pura Maya: **₹", i, "**, ek baar ka — dobara nahi dena padta.") : "- Pura Maya ek baar ka hai, dobara nahi dena padta. Iska daam abhi tumhe nahi pata — website pe dekhne ko bolo.";
        ArrayList arrayList = new ArrayList(3);
        if (i2 > 0) {
            arrayList.add("**₹" + i2 + "/mahina**");
        }
        if (i3 > 0) {
            if (i2 > 0 && i3 < i2 * 3) {
                str3 = " (thoda sasta)";
            }
            arrayList.add("₹" + i3 + " ke 3 mahine" + str3);
        }
        if (i4 > 0) {
            arrayList.add("₹" + i4 + " ek hi baar dekar hamesha ke liye (koi renewal nahi)");
        }
        String R = SK.R(arrayList, ", ya ", null, null, null, 62);
        return GD1.c("localPricing", new C1727Qp1("callName", str), new C1727Qp1("have", concat), new C1727Qp1("licence", i6), new C1727Qp1("proMax", R.length() == 0 ? "- Maya Pro Max ek add-on hai, pura Maya ke upar lagta hai. Iska daam abhi tumhe nahi pata — website pe dekhne ko bolo." : AbstractC1815Rl1.g("- Maya Pro Max ek add-on hai, pura Maya ke upar lagta hai: ", R, ".")), new C1727Qp1("buyUrl", str2));
    }

    public static String d(String str, String str2) {
        return GD1.c(str, new C1727Qp1("callName", str2));
    }

    public static byte[] e(byte[] bArr) {
        int i = 12;
        if (bArr.length < 12) {
            return bArr;
        }
        Charset charset = GC.b;
        String str = new String(bArr, 0, 4, charset);
        String str2 = new String(bArr, 8, 4, charset);
        if (str.equals("RIFF") && str2.equals("WAVE")) {
            while (true) {
                int i2 = i + 8;
                if (i2 > bArr.length) {
                    break;
                }
                String str3 = new String(bArr, i, 4, GC.b);
                int i3 = ((bArr[i + 7] & 255) << 24) | (bArr[i + 4] & 255) | ((bArr[i + 5] & 255) << 8) | ((bArr[i + 6] & 255) << 16);
                if (i3 < 0 || i2 > bArr.length) {
                    break;
                }
                if (str3.equals("data")) {
                    return AbstractC6140ni.m(bArr, i2, Math.min(i3 + i2, bArr.length));
                }
                i = (i3 & 1) + i2 + i3;
            }
        }
        return bArr;
    }
}
