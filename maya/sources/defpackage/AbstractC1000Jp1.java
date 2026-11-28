package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: Jp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1000Jp1 {
    public static final Set a = AbstractC7835uU1.h("application/json", "application/xml", "application/xhtml+xml", "application/javascript", "application/x-javascript", "application/ld+json");
    public static final Set b = AbstractC7835uU1.h("application/octet-stream", "application/zip", "application/x-zip-compressed", "application/x-rar-compressed", "application/x-7z-compressed", "application/gzip", "application/x-tar", "application/vnd.android.package-archive", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "application/epub+zip");
    public static final List c = TK.m(".local", ".internal", ".home.arpa", ".lan", ".intranet");

    public static IQ2 a(String str) {
        String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '[', ']');
        String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.l0(t0, '%', t0).toLowerCase(Locale.ROOT), '.');
        if (v0.length() == 0) {
            return new C0792Hp1("URL me host nahi hai.");
        }
        if (v0.equals("localhost") || AbstractC2396Xa2.m(v0, ".localhost", false)) {
            return new C0688Gp1("localhost ka matlab ye phone khud hai");
        }
        Iterator it = c.iterator();
        while (it.hasNext()) {
            if (AbstractC2396Xa2.m(v0, (String) it.next(), false)) {
                return new C0688Gp1(v0.concat(" local network ka naam hai"));
            }
        }
        int[] b2 = b(v0);
        return b2 != null ? c(v0, b2) : AbstractC1564Pa2.K(v0, ':', 0, false, 6) >= 0 ? d(v0) : AbstractC1564Pa2.K(v0, '.', 0, false, 6) < 0 ? new C0688Gp1(AbstractC1815Rl1.g("\"", v0, "\" local naam hai, website nahi")) : C0896Ip1.b;
    }

    public static int[] b(String str) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{'.'}, 0, 6);
        if (d0.size() != 4) {
            return null;
        }
        int[] iArr = new int[4];
        for (int i = 0; i < 4; i++) {
            String str2 = (String) d0.get(i);
            if (str2.length() == 0 || str2.length() > 3) {
                return null;
            }
            int length = str2.length();
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                char charAt = str2.charAt(i3);
                if (TX2.c(charAt, 48) < 0 || TX2.c(charAt, 57) > 0) {
                    return null;
                }
                i2 = (i2 * 10) + (charAt - '0');
            }
            if (i2 > 255) {
                return null;
            }
            iArr[i] = i2;
        }
        return iArr;
    }

    public static IQ2 c(String str, int[] iArr) {
        int i;
        int i2;
        int i3 = iArr[0];
        return i3 == 0 ? new C0688Gp1(str.concat(" ka matlab ye phone khud hai")) : i3 == 127 ? new C0688Gp1(str.concat(" loopback hai (ye phone khud)")) : i3 == 10 ? new C0688Gp1(str.concat(" private network (10.x) hai")) : (i3 != 172 || 16 > (i2 = iArr[1]) || i2 >= 32) ? (i3 == 192 && iArr[1] == 168) ? new C0688Gp1(str.concat(" private network (192.168.x) hai")) : (i3 == 169 && iArr[1] == 254) ? new C0688Gp1(str.concat(" link-local (169.254.x) hai")) : (i3 != 100 || 64 > (i = iArr[1]) || i >= 128) ? (i3 == 192 && iArr[1] == 0 && iArr[2] == 0) ? new C0688Gp1(str.concat(" reserved address hai")) : i3 >= 224 ? new C0688Gp1(str.concat(" multicast/reserved hai, website nahi")) : C0896Ip1.b : new C0688Gp1(str.concat(" carrier NAT (100.64/10) hai")) : new C0688Gp1(str.concat(" private network (172.16-31.x) hai"));
    }

    public static IQ2 d(String str) {
        Object obj;
        int parseInt;
        int[] b2;
        int P = AbstractC1564Pa2.P(str, ':', 0, 6);
        if (P >= 0 && (b2 = b(str.substring(P + 1))) != null) {
            return c(str, b2);
        }
        List<String> d0 = AbstractC1564Pa2.d0(str, new char[]{':'}, 0, 6);
        for (String str2 : d0) {
            if (str2.length() != 0) {
                if (str2.length() > 4) {
                    return new C0792Hp1(AbstractC1815Rl1.g("\"", str, "\" IPv6 address jaisa nahi hai"));
                }
                int length = str2.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str2.charAt(i);
                    if (('0' > charAt || charAt >= ':') && ('a' > charAt || charAt >= 'g')) {
                        return new C0792Hp1(AbstractC1815Rl1.g("\"", str, "\" IPv6 address jaisa nahi hai"));
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        for (String str3 : d0) {
            if (str3.length() == 0) {
                parseInt = 0;
            } else {
                AbstractC5857mZ2.a(16);
                parseInt = Integer.parseInt(str3, 16);
            }
            arrayList.add(Integer.valueOf(parseInt));
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() != 0) {
                    List G = SK.G(arrayList);
                    if (!G.isEmpty()) {
                        Iterator it2 = G.iterator();
                        while (it2.hasNext()) {
                            if (((Number) it2.next()).intValue() != 0) {
                                break;
                            }
                        }
                    }
                    if (((Number) SK.S(arrayList)).intValue() == 1) {
                        return new C0688Gp1(str.concat(" loopback hai (ye phone khud)"));
                    }
                    Iterator it3 = arrayList.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it3.next();
                        if (((Number) obj).intValue() != 0) {
                            break;
                        }
                    }
                    Integer num = (Integer) obj;
                    C0896Ip1 c0896Ip1 = C0896Ip1.b;
                    if (num == null) {
                        return c0896Ip1;
                    }
                    int intValue = num.intValue();
                    int i2 = intValue >> 8;
                    return (i2 == 252 || i2 == 253) ? new C0688Gp1(str.concat(" unique-local (fc00::/7) hai")) : (65152 > intValue || intValue >= 65216) ? i2 == 255 ? new C0688Gp1(str.concat(" multicast hai, website nahi")) : c0896Ip1 : new C0688Gp1(str.concat(" link-local (fe80::/10) hai"));
                }
            }
        }
        return new C0688Gp1(str.concat(" unspecified address hai"));
    }

    public static GQ2 e(long j, String str) {
        String str2;
        String str3;
        String g;
        if (str == null) {
            str = "";
        }
        String lowerCase = AbstractC1564Pa2.s0(AbstractC1564Pa2.l0(str, ';', str)).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() <= 0 || AbstractC2396Xa2.u(lowerCase, "text/", false) || a.contains(lowerCase) || AbstractC2396Xa2.m(lowerCase, "+xml", false) || AbstractC2396Xa2.m(lowerCase, "+json", false)) {
            return j > 3145728 ? new C0584Fp1(AbstractC1815Rl1.f((j + 1048575) / 1048576, "Ye page bahut bada hai (~", " MB) — Maya itna bada page padh nahi sakti, phone ki memory bhar jaayegi. Kisi chhote page ka link do."), "too_big") : C0480Ep1.c;
        }
        if (lowerCase.equals("application/pdf")) {
            g = "Ye link PDF hai, web page nahi — Maya PDF se text nahi nikaal sakti. Usi cheez ka normal page ka link do.";
        } else {
            if (AbstractC2396Xa2.u(lowerCase, "image/", false)) {
                str2 = "Ye link ek image hai (";
                str3 = "), page nahi — isme padhne wala text nahi hai.";
            } else if (AbstractC2396Xa2.u(lowerCase, "video/", false) || AbstractC2396Xa2.u(lowerCase, "audio/", false)) {
                str2 = "Ye link video/audio file hai (";
                str3 = "), web page nahi — isme text nahi hai.";
            } else if (b.contains(lowerCase)) {
                str2 = "Ye link download karne wali file hai (";
                str3 = "), web page nahi — Maya ise padh nahi sakti.";
            } else {
                str2 = "Is link ka type '";
                str3 = "' hai — Maya sirf web page ya text padh sakti hai.";
            }
            g = AbstractC1815Rl1.g(str2, lowerCase, str3);
        }
        return new C0584Fp1(g, "not_a_page");
    }
}
