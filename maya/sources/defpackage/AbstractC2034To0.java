package defpackage;

import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: To0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2034To0 {
    public static final List a = TK.m(".local", ".internal", ".home.arpa", ".lan", ".intranet");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [RK1] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    public static AbstractC1930So0 a(String str) {
        Object rk1;
        ?? rk12;
        try {
            rk1 = new URI(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        URI uri = (URI) rk1;
        if (uri == null) {
            return new C1410No0("URL padha nahi gaya");
        }
        String scheme = uri.getScheme();
        String lowerCase = scheme != null ? scheme.toLowerCase(Locale.ROOT) : null;
        if (!TX2.b(lowerCase, "http") && !TX2.b(lowerCase, "https")) {
            return new C1410No0("sirf http/https chalta hai");
        }
        String host = uri.getHost();
        if (host == null) {
            return new C1410No0("URL me host nahi hai");
        }
        AbstractC1930So0 b = b(host);
        if (!(b instanceof C1514Oo0)) {
            return b;
        }
        try {
            InetAddress[] allByName = InetAddress.getAllByName(host);
            rk12 = new ArrayList();
            for (InetAddress inetAddress : allByName) {
                String hostAddress = inetAddress.getHostAddress();
                if (hostAddress != null) {
                    rk12.add(hostAddress);
                }
            }
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        List<String> list = rk12 instanceof RK1 ? null : rk12;
        if (list == null) {
            return new C1826Ro0(host.concat(" ka address nahi mila (DNS)"));
        }
        if (list.isEmpty()) {
            return new C1826Ro0(host.concat(" ka koi address nahi mila"));
        }
        for (String str2 : list) {
            AbstractC1930So0 c = c(str2);
            if (c instanceof C1618Po0) {
                return new C1618Po0(host + " -> " + str2 + ": " + ((C1618Po0) c).a);
            }
        }
        return C1722Qo0.a;
    }

    public static AbstractC1930So0 b(String str) {
        String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '[', ']');
        String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.l0(t0, '%', t0).toLowerCase(Locale.ROOT), '.');
        if (v0.length() == 0) {
            return new C1410No0("host nahi mila");
        }
        if (v0.equals("localhost") || AbstractC2396Xa2.m(v0, ".localhost", false)) {
            return new C1618Po0("localhost = ye phone khud");
        }
        Iterator it = a.iterator();
        while (it.hasNext()) {
            if (AbstractC2396Xa2.m(v0, (String) it.next(), false)) {
                return new C1618Po0(v0.concat(" local network ka naam hai"));
            }
        }
        int[] d = d(v0);
        return d != null ? e(v0, d) : AbstractC1564Pa2.K(v0, ':', 0, false, 6) >= 0 ? f(v0) : AbstractC1564Pa2.K(v0, '.', 0, false, 6) < 0 ? new C1618Po0(AbstractC1815Rl1.g("\"", v0, "\" local naam hai, public website nahi")) : C1514Oo0.a;
    }

    public static AbstractC1930So0 c(String str) {
        String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '[', ']');
        String lowerCase = AbstractC1564Pa2.l0(t0, '%', t0).toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return new C1410No0("address khaali hai");
        }
        int[] d = d(lowerCase);
        return d != null ? e(lowerCase, d) : AbstractC1564Pa2.K(lowerCase, ':', 0, false, 6) >= 0 ? f(lowerCase) : new C1410No0(AbstractC1815Rl1.g("\"", str, "\" address jaisa nahi hai"));
    }

    public static int[] d(String str) {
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
                if (!Character.isDigit(charAt)) {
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

    public static AbstractC1930So0 e(String str, int[] iArr) {
        int i;
        int i2;
        int i3 = iArr[0];
        return i3 == 0 ? new C1618Po0(str.concat(" = 0.0.0.0/8 (ye phone khud)")) : i3 == 127 ? new C1618Po0(str.concat(" loopback hai (ye phone khud)")) : i3 == 10 ? new C1618Po0(str.concat(" private network (10.x) hai")) : (i3 != 172 || 16 > (i2 = iArr[1]) || i2 >= 32) ? (i3 == 192 && iArr[1] == 168) ? new C1618Po0(str.concat(" private network (192.168.x) hai")) : (i3 == 169 && iArr[1] == 254) ? new C1618Po0(str.concat(" link-local (169.254.x) hai")) : (i3 != 100 || 64 > (i = iArr[1]) || i >= 128) ? (i3 == 192 && iArr[1] == 0 && iArr[2] == 0) ? new C1618Po0(str.concat(" reserved (192.0.0.x) hai")) : i3 >= 224 ? new C1618Po0(str.concat(" multicast/reserved hai - website nahi")) : C1722Qo0.a : new C1618Po0(str.concat(" carrier NAT (100.64/10) hai")) : new C1618Po0(str.concat(" private network (172.16-31.x) hai"));
    }

    public static AbstractC1930So0 f(String str) {
        Object obj;
        Integer k;
        int[] d;
        int P = AbstractC1564Pa2.P(str, ':', 0, 6);
        if (P >= 0 && (d = d(str.substring(P + 1))) != null) {
            return e(str, d);
        }
        List<String> d0 = AbstractC1564Pa2.d0(str, new char[]{':'}, 0, 6);
        if (!d0.isEmpty()) {
            for (String str2 : d0) {
                if (str2.length() > 0) {
                    if (str2.length() <= 4) {
                        for (int i = 0; i < str2.length(); i++) {
                            char charAt = str2.charAt(i);
                            if (!(!(('0' <= charAt && charAt < ':') || ('a' <= charAt && charAt < 'g') || ('A' <= charAt && charAt < 'G')))) {
                            }
                        }
                    }
                    return new C1410No0(AbstractC1815Rl1.g("\"", str, "\" IPv6 address jaisa nahi hai"));
                }
            }
        }
        if (!d0.isEmpty()) {
            for (String str3 : d0) {
                if (str3.length() != 0) {
                    AbstractC5857mZ2.a(16);
                    if (Integer.parseInt(str3, 16) != 0) {
                        String str4 = (String) SK.S(d0);
                        List<String> G = SK.G(d0);
                        if (!G.isEmpty()) {
                            for (String str5 : G) {
                                if (str5.length() != 0) {
                                    AbstractC5857mZ2.a(16);
                                    if (Integer.parseInt(str5, 16) != 0) {
                                        break;
                                    }
                                }
                            }
                        }
                        if (str4.length() > 0) {
                            AbstractC5857mZ2.a(16);
                            if (Integer.parseInt(str4, 16) == 1) {
                                return new C1618Po0(str.concat(" loopback hai (ye phone khud)"));
                            }
                        }
                        Iterator it = d0.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            if (((String) obj).length() > 0) {
                                break;
                            }
                        }
                        String str6 = (String) obj;
                        C1722Qo0 c1722Qo0 = C1722Qo0.a;
                        if (str6 == null || (k = AbstractC2292Wa2.k(16, str6)) == null) {
                            return c1722Qo0;
                        }
                        int intValue = k.intValue();
                        int i2 = intValue >> 8;
                        return (i2 == 252 || i2 == 253) ? new C1618Po0(str.concat(" unique-local (fc00::/7) hai")) : (65152 > intValue || intValue >= 65216) ? i2 == 255 ? new C1618Po0(str.concat(" multicast hai - website nahi")) : c1722Qo0 : new C1618Po0(str.concat(" link-local (fe80::/10) hai"));
                    }
                }
            }
        }
        return new C1618Po0(str.concat(" unspecified address hai"));
    }
}
