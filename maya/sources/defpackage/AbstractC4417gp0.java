package defpackage;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

/* renamed from: gp0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4417gp0 {
    public static final List a = TK.m(new C1727Qp1("&amp;", "&"), new C1727Qp1("&lt;", "<"), new C1727Qp1("&gt;", ">"), new C1727Qp1("&quot;", "\""), new C1727Qp1("&#39;", "'"), new C1727Qp1("&apos;", "'"), new C1727Qp1("&nbsp;", " "), new C1727Qp1("&ndash;", "-"), new C1727Qp1("&mdash;", "-"), new C1727Qp1("&rsquo;", "'"), new C1727Qp1("&lsquo;", "'"), new C1727Qp1("&ldquo;", "\""), new C1727Qp1("&rdquo;", "\""), new C1727Qp1("&hellip;", "..."), new C1727Qp1("&#8211;", "-"), new C1727Qp1("&#8217;", "'"));
    public static final List b = TK.m("mailto:", "tel:", "javascript:", "whatsapp:", "sms:", "data:", "intent:");

    public static String a(String str) {
        List d0 = AbstractC1564Pa2.d0(str.replace('\n', ' ').replace('\r', ' ').replace('\t', ' ').replace((char) 160, ' '), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return SK.R(arrayList, " ", null, null, null, 62);
    }

    public static String b(String str) {
        if (!AbstractC1564Pa2.y(str, '&')) {
            return str;
        }
        for (C1727Qp1 c1727Qp1 : a) {
            str = AbstractC2396Xa2.s(str, (String) c1727Qp1.N, (String) c1727Qp1.O, false);
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x031a, code lost:
    
        if (r12.charAt(r6) == '=') goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x031c, code lost:
    
        r6 = r6 + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x031d, code lost:
    
        if (r6 >= r8) goto L533;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0327, code lost:
    
        if (defpackage.AbstractC5857mZ2.c(r12.charAt(r6)) == false) goto L532;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x032a, code lost:
    
        if (r6 >= r8) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0332, code lost:
    
        if (r12.charAt(r6) == '\"') goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x033a, code lost:
    
        if (r12.charAt(r6) != '\'') goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x033f, code lost:
    
        r5 = r12.charAt(r6);
        r6 = r6 + 1;
        r5 = defpackage.AbstractC1564Pa2.K(r12, r5, r6, false, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x034b, code lost:
    
        if (r5 >= 0) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x034d, code lost:
    
        r5 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x034e, code lost:
    
        r6 = r12.substring(r6, r5);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0355, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0356, code lost:
    
        if (r5 >= r8) goto L536;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0360, code lost:
    
        if (defpackage.AbstractC5857mZ2.c(r12.charAt(r5)) != false) goto L535;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0362, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0364, code lost:
    
        r6 = r12.substring(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x03b0, code lost:
    
        if (r1.equals("noscript") == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x03c6, code lost:
    
        r11 = r38;
        r9 = r39;
        r8 = r40;
        r7 = r43;
        r5 = r44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0704, code lost:
    
        r12 = r52;
        r0 = defpackage.AbstractC1564Pa2.I(r11, r12, "</".concat(r1), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0713, code lost:
    
        if (r0 >= 0) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0715, code lost:
    
        r13 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0720, code lost:
    
        if (r1.equals("script") == false) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0722, code lost:
    
        r1 = (java.lang.String) r10.get("type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x072a, code lost:
    
        if (r1 != null) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x072c, code lost:
    
        r1 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0735, code lost:
    
        if (defpackage.AbstractC1564Pa2.x(r1, "ld+json", true) == false) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0737, code lost:
    
        r1 = new java.util.ArrayList();
        r6 = 0;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x073d, code lost:
    
        r6 = defpackage.AbstractC1564Pa2.L(r13, "\"@type\"", r6, false, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0745, code lost:
    
        if (r6 < 0) goto L538;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0747, code lost:
    
        r6 = defpackage.AbstractC1564Pa2.K(r13, ':', r6 + 7, false, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x074f, code lost:
    
        if (r6 < 0) goto L540;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0751, code lost:
    
        r6 = defpackage.AbstractC1564Pa2.K(r13, '\"', r6 + 1, false, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0759, code lost:
    
        if (r6 < 0) goto L539;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x075b, code lost:
    
        r6 = r6 + 1;
        r17 = r3;
        r3 = defpackage.AbstractC1564Pa2.K(r13, '\"', r6, false, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0765, code lost:
    
        if (r3 < 0) goto L537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0767, code lost:
    
        r1.add(defpackage.AbstractC1564Pa2.s0(r13.substring(r6, r3)).toString());
        r6 = r3 + 1;
        r3 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x077d, code lost:
    
        r3 = new java.util.ArrayList();
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x078a, code lost:
    
        if (r1.hasNext() == false) goto L542;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x078c, code lost:
    
        r6 = r1.next();
        r10 = (java.lang.String) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0797, code lost:
    
        if (r10.length() <= 0) goto L541;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x079f, code lost:
    
        if (r10.length() >= 60) goto L547;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x07a1, code lost:
    
        r3.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x07a8, code lost:
    
        r1 = defpackage.SK.E(r3);
        r3 = r19;
        defpackage.YK.w(r1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x07b7, code lost:
    
        if (r0 >= 0) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x07ba, code lost:
    
        r0 = f(r0, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x07be, code lost:
    
        if (r0 >= 0) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x07c3, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x07c0, code lost:
    
        r0 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x077b, code lost:
    
        r17 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x07b2, code lost:
    
        r17 = r3;
        r3 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0718, code lost:
    
        r13 = r12.substring(r11, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x03e3, code lost:
    
        if (r1.equals("style") == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x05ba, code lost:
    
        if (r1.equals("h2") == false) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x05c3, code lost:
    
        if (r1.equals("h1") == false) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x06e5, code lost:
    
        if (r1.equals("script") == false) goto L368;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x06e7, code lost:
    
        r12 = r52;
        r17 = r3;
        r3 = r19;
        r13 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0701, code lost:
    
        if (r1.equals("template") == false) goto L368;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0212, code lost:
    
        if (r1.equals("a") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0220, code lost:
    
        if (r0.length() <= 0) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0228, code lost:
    
        if (r0.length() > 60) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0230, code lost:
    
        if (r6.size() >= 120) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0232, code lost:
    
        r6.add(r0.toLowerCase(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0219, code lost:
    
        if (r1.equals("button") == false) goto L96;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:188:0x0392. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:200:0x041f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x048d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0829  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v35, types: [QG1] */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0272Cp1 c(String str, String str2) {
        Object rk1;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet;
        StringBuilder sb;
        ArrayList arrayList2;
        ArrayList arrayList3;
        LinkedHashSet linkedHashSet2;
        String a2;
        int i;
        String str3;
        Object obj;
        ArrayList arrayList4;
        String str4;
        StringBuilder sb2;
        ArrayList arrayList5;
        ArrayList arrayList6;
        LinkedHashSet linkedHashSet3;
        LinkedHashSet linkedHashSet4;
        String str5;
        int i2;
        boolean z;
        String str6;
        Object rk12;
        LinkedHashSet linkedHashSet5;
        ArrayList arrayList7;
        String str7;
        int i3;
        String str8;
        Object obj2;
        Object obj3;
        String host;
        String str9 = str;
        try {
            rk1 = new URI(str2);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        URI uri = (URI) rk1;
        String str10 = "www.";
        String lowerCase = (uri == null || (host = uri.getHost()) == null) ? null : AbstractC1564Pa2.X("www.", host).toLowerCase(Locale.ROOT);
        String str11 = "";
        String str12 = lowerCase == null ? "" : lowerCase;
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList10 = new ArrayList();
        ?? obj4 = new Object();
        ?? obj5 = new Object();
        obj5.N = "";
        QG1 obj6 = new Object();
        LinkedHashSet linkedHashSet9 = linkedHashSet8;
        int length = str.length();
        String str13 = "";
        String str14 = str13;
        String str15 = str14;
        String str16 = str15;
        String str17 = str16;
        String str18 = str17;
        String str19 = str18;
        String str20 = str19;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        boolean z3 = false;
        boolean z4 = false;
        while (i4 < length) {
            int i11 = length;
            String str21 = str12;
            LinkedHashSet linkedHashSet10 = linkedHashSet6;
            LinkedHashSet linkedHashSet11 = linkedHashSet7;
            int K = AbstractC1564Pa2.K(str9, '<', i4, false, 4);
            if (K < 0) {
                d(obj4, obj6, obj5, sb3, b(str9.substring(i4)));
            } else {
                if (K > i4) {
                    d(obj4, obj6, obj5, sb3, b(str9.substring(i4, K)));
                }
                if (str9.startsWith("<!--", K)) {
                    int L = AbstractC1564Pa2.L(str9, "-->", K + 4, false, 4);
                    i4 = L < 0 ? i11 : L + 3;
                    length = i11;
                    linkedHashSet7 = linkedHashSet11;
                    linkedHashSet6 = linkedHashSet10;
                    str12 = str21;
                } else {
                    int f = f(K, str9);
                    if (f >= 0) {
                        String substring = str9.substring(K + 1, f);
                        int i12 = f + 1;
                        if (substring.length() != 0) {
                            int i13 = 0;
                            if (substring.charAt(0) != '!' && substring.charAt(0) != '?') {
                                if (substring.charAt(0) == '/') {
                                    sb2 = sb3;
                                    z = true;
                                } else {
                                    z = false;
                                    sb2 = sb3;
                                }
                                String x0 = AbstractC1564Pa2.x0(substring, '/');
                                int length2 = x0.length();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < length2) {
                                        if (Character.isLetterOrDigit(x0.charAt(i14))) {
                                            i14++;
                                            i13 = 0;
                                        } else {
                                            x0 = x0.substring(i13, i14);
                                        }
                                    }
                                }
                                Locale locale = Locale.ROOT;
                                String lowerCase2 = x0.toLowerCase(locale);
                                if (lowerCase2.length() != 0) {
                                    String str22 = str10;
                                    URI uri2 = uri;
                                    String str23 = "button";
                                    String str24 = substring;
                                    String str25 = "a";
                                    if (!z) {
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        int length3 = str24.length();
                                        str4 = str11;
                                        int i15 = 0;
                                        while (true) {
                                            if (i15 < length3) {
                                                int i16 = length3;
                                                str6 = str24;
                                                if (!AbstractC5857mZ2.c(str6.charAt(i15))) {
                                                    i15++;
                                                    str24 = str6;
                                                    length3 = i16;
                                                }
                                            } else {
                                                str6 = str24;
                                                i15 = -1;
                                            }
                                        }
                                        if (i15 < 0) {
                                            i15 = str6.length();
                                        }
                                        int i17 = i15;
                                        int length4 = str6.length();
                                        arrayList5 = arrayList9;
                                        int i18 = i17;
                                        arrayList6 = arrayList8;
                                        while (i18 < length4) {
                                            while (true) {
                                                if (i18 < length4) {
                                                    if (AbstractC5857mZ2.c(str6.charAt(i18))) {
                                                        arrayList7 = arrayList10;
                                                    } else {
                                                        arrayList7 = arrayList10;
                                                        if (str6.charAt(i18) != '/') {
                                                        }
                                                    }
                                                    i18++;
                                                    arrayList10 = arrayList7;
                                                } else {
                                                    arrayList7 = arrayList10;
                                                }
                                            }
                                            int i19 = i18;
                                            while (i19 < length4 && !AbstractC5857mZ2.c(str6.charAt(i19))) {
                                                str7 = str23;
                                                if (str6.charAt(i19) == '=') {
                                                    i3 = 1;
                                                    if (i19 == i18) {
                                                    }
                                                } else if (str6.charAt(i19) != '/') {
                                                    i19++;
                                                    str23 = str7;
                                                } else {
                                                    i3 = 1;
                                                    if (i19 == i18) {
                                                        i18 = i19 + 1;
                                                        arrayList10 = arrayList7;
                                                        str23 = str7;
                                                    } else {
                                                        String lowerCase3 = str6.substring(i18, i19).toLowerCase(Locale.ROOT);
                                                        while (i19 < length4 && AbstractC5857mZ2.c(str6.charAt(i19))) {
                                                            i19 += i3;
                                                        }
                                                        if (i19 < length4) {
                                                            str8 = str25;
                                                        } else {
                                                            str8 = str25;
                                                        }
                                                        int i20 = i19;
                                                        String str26 = str4;
                                                        if (!linkedHashMap.containsKey(lowerCase3)) {
                                                            linkedHashMap.put(lowerCase3, b(str26));
                                                        }
                                                        i18 = i20;
                                                        arrayList10 = arrayList7;
                                                        str23 = str7;
                                                        str25 = str8;
                                                    }
                                                }
                                            }
                                            str7 = str23;
                                            i3 = 1;
                                            if (i19 == i18) {
                                            }
                                        }
                                        String str27 = str23;
                                        arrayList4 = arrayList10;
                                        String str28 = str25;
                                        switch (lowerCase2.hashCode()) {
                                            case -1377687758:
                                                str3 = str;
                                                obj = obj6;
                                                linkedHashSet3 = linkedHashSet9;
                                                linkedHashSet7 = linkedHashSet11;
                                                linkedHashSet4 = linkedHashSet10;
                                                str5 = str21;
                                                i2 = i12;
                                                str10 = str22;
                                                uri = uri2;
                                                if (lowerCase2.equals(str27) && obj4.N == null) {
                                                    obj4.N = new StringBuilder();
                                                    obj5.N = str27;
                                                }
                                                linkedHashSet9 = linkedHashSet3;
                                                linkedHashSet6 = linkedHashSet4;
                                                str9 = str3;
                                                i4 = i2;
                                                obj6 = obj;
                                                length = i11;
                                                sb3 = sb2;
                                                arrayList8 = arrayList6;
                                                arrayList9 = arrayList5;
                                                arrayList10 = arrayList4;
                                                str12 = str5;
                                                str11 = str4;
                                                break;
                                            case -1321546630:
                                                linkedHashSet7 = linkedHashSet11;
                                                linkedHashSet4 = linkedHashSet10;
                                                str5 = str21;
                                                str10 = str22;
                                                uri = uri2;
                                                break;
                                            case -907685685:
                                                linkedHashSet7 = linkedHashSet11;
                                                linkedHashSet4 = linkedHashSet10;
                                                str5 = str21;
                                                str10 = str22;
                                                uri = uri2;
                                                break;
                                            case 97:
                                                uri = uri2;
                                                if (lowerCase2.equals(str28)) {
                                                    String str29 = (String) linkedHashMap.get("href");
                                                    if (str29 == null) {
                                                        str29 = str4;
                                                    }
                                                    String lowerCase4 = AbstractC1564Pa2.s0(str29).toString().toLowerCase(Locale.ROOT);
                                                    if (AbstractC2396Xa2.u(lowerCase4, "tel:", false)) {
                                                        z3 = true;
                                                    }
                                                    if (AbstractC2396Xa2.u(lowerCase4, "whatsapp:", false) || AbstractC1564Pa2.x(lowerCase4, "wa.me/", false) || AbstractC1564Pa2.x(lowerCase4, "api.whatsapp.com", false) || AbstractC1564Pa2.x(lowerCase4, "chat.whatsapp.com", false)) {
                                                        z4 = true;
                                                    }
                                                    if (obj4.N == null) {
                                                        obj4.N = new StringBuilder();
                                                        obj5.N = str28;
                                                    }
                                                    String str30 = (String) linkedHashMap.get("href");
                                                    if (str30 == null) {
                                                        str30 = str4;
                                                    }
                                                    String e = e(uri, str30);
                                                    if (e != null) {
                                                        try {
                                                            rk12 = new URI(e).getHost();
                                                        } catch (Throwable th2) {
                                                            rk12 = new RK1(th2);
                                                        }
                                                        if (rk12 instanceof RK1) {
                                                            rk12 = null;
                                                        }
                                                        String str31 = (String) rk12;
                                                        str10 = str22;
                                                        String lowerCase5 = str31 != null ? AbstractC1564Pa2.X(str10, str31).toLowerCase(Locale.ROOT) : null;
                                                        if (lowerCase5 == null) {
                                                            lowerCase5 = str4;
                                                        }
                                                        if (lowerCase5.length() > 0) {
                                                            str5 = str21;
                                                            if (lowerCase5.equals(str5)) {
                                                                i7++;
                                                                linkedHashSet10.add(e);
                                                                str9 = str;
                                                                linkedHashSet6 = linkedHashSet10;
                                                                length = i11;
                                                                linkedHashSet7 = linkedHashSet11;
                                                                sb3 = sb2;
                                                                i4 = i12;
                                                                obj6 = obj6;
                                                                arrayList8 = arrayList6;
                                                                arrayList9 = arrayList5;
                                                                arrayList10 = arrayList4;
                                                                str12 = str5;
                                                                str11 = str4;
                                                                break;
                                                            } else {
                                                                linkedHashSet5 = linkedHashSet10;
                                                            }
                                                        } else {
                                                            linkedHashSet5 = linkedHashSet10;
                                                            str5 = str21;
                                                        }
                                                        if (lowerCase5.length() > 0) {
                                                            i8++;
                                                            linkedHashSet7 = linkedHashSet11;
                                                            linkedHashSet7.add(e);
                                                        } else {
                                                            linkedHashSet7 = linkedHashSet11;
                                                        }
                                                    } else {
                                                        linkedHashSet7 = linkedHashSet11;
                                                        linkedHashSet5 = linkedHashSet10;
                                                        str5 = str21;
                                                        str10 = str22;
                                                    }
                                                    str9 = str;
                                                    linkedHashSet6 = linkedHashSet5;
                                                    length = i11;
                                                    sb3 = sb2;
                                                    i4 = i12;
                                                    obj6 = obj6;
                                                    arrayList8 = arrayList6;
                                                    arrayList9 = arrayList5;
                                                    arrayList10 = arrayList4;
                                                    str12 = str5;
                                                    str11 = str4;
                                                }
                                                str3 = str;
                                                obj = obj6;
                                                linkedHashSet3 = linkedHashSet9;
                                                linkedHashSet7 = linkedHashSet11;
                                                linkedHashSet4 = linkedHashSet10;
                                                str5 = str21;
                                                i2 = i12;
                                                str10 = str22;
                                                break;
                                            case 3273:
                                                uri = uri2;
                                                break;
                                            case 3274:
                                                uri = uri2;
                                                break;
                                            case 104387:
                                                uri = uri2;
                                                if (lowerCase2.equals("img")) {
                                                    i5++;
                                                    if (!linkedHashMap.containsKey("alt")) {
                                                        i6++;
                                                    }
                                                    str9 = str;
                                                    length = i11;
                                                    linkedHashSet7 = linkedHashSet11;
                                                    linkedHashSet6 = linkedHashSet10;
                                                    str12 = str21;
                                                    sb3 = sb2;
                                                    i4 = i12;
                                                    str10 = str22;
                                                    arrayList8 = arrayList6;
                                                    str11 = str4;
                                                    arrayList9 = arrayList5;
                                                    arrayList10 = arrayList4;
                                                    break;
                                                } else {
                                                    str3 = str;
                                                    obj = obj6;
                                                    linkedHashSet3 = linkedHashSet9;
                                                    linkedHashSet7 = linkedHashSet11;
                                                    linkedHashSet4 = linkedHashSet10;
                                                    str5 = str21;
                                                    i2 = i12;
                                                    str10 = str22;
                                                    break;
                                                }
                                            case 3029410:
                                                uri = uri2;
                                                if (lowerCase2.equals("body")) {
                                                    obj6.N = false;
                                                }
                                                str3 = str;
                                                obj = obj6;
                                                linkedHashSet3 = linkedHashSet9;
                                                linkedHashSet7 = linkedHashSet11;
                                                linkedHashSet4 = linkedHashSet10;
                                                str5 = str21;
                                                i2 = i12;
                                                str10 = str22;
                                                break;
                                            case 3148996:
                                                uri = uri2;
                                                if (lowerCase2.equals("form")) {
                                                    i10++;
                                                    str9 = str;
                                                    length = i11;
                                                    linkedHashSet7 = linkedHashSet11;
                                                    linkedHashSet6 = linkedHashSet10;
                                                    str12 = str21;
                                                    sb3 = sb2;
                                                    i4 = i12;
                                                    str10 = str22;
                                                    arrayList8 = arrayList6;
                                                    str11 = str4;
                                                    arrayList9 = arrayList5;
                                                    arrayList10 = arrayList4;
                                                    break;
                                                } else {
                                                    str3 = str;
                                                    obj = obj6;
                                                    linkedHashSet3 = linkedHashSet9;
                                                    linkedHashSet7 = linkedHashSet11;
                                                    linkedHashSet4 = linkedHashSet10;
                                                    str5 = str21;
                                                    i2 = i12;
                                                    str10 = str22;
                                                    break;
                                                }
                                            case 3198432:
                                                uri = uri2;
                                                if (lowerCase2.equals("head")) {
                                                    obj6.N = true;
                                                }
                                                str3 = str;
                                                obj = obj6;
                                                linkedHashSet3 = linkedHashSet9;
                                                linkedHashSet7 = linkedHashSet11;
                                                linkedHashSet4 = linkedHashSet10;
                                                str5 = str21;
                                                i2 = i12;
                                                str10 = str22;
                                                break;
                                            case 3213227:
                                                uri = uri2;
                                                if (lowerCase2.equals("html")) {
                                                    String str32 = (String) linkedHashMap.get("lang");
                                                    str17 = str32 == null ? str4 : str32;
                                                    str9 = str;
                                                    length = i11;
                                                    linkedHashSet7 = linkedHashSet11;
                                                    linkedHashSet6 = linkedHashSet10;
                                                    str12 = str21;
                                                    sb3 = sb2;
                                                    i4 = i12;
                                                    str10 = str22;
                                                    arrayList8 = arrayList6;
                                                    str11 = str4;
                                                    arrayList9 = arrayList5;
                                                    arrayList10 = arrayList4;
                                                    break;
                                                } else {
                                                    str3 = str;
                                                    obj = obj6;
                                                    linkedHashSet3 = linkedHashSet9;
                                                    linkedHashSet7 = linkedHashSet11;
                                                    linkedHashSet4 = linkedHashSet10;
                                                    str5 = str21;
                                                    i2 = i12;
                                                    str10 = str22;
                                                    break;
                                                }
                                            case 3321850:
                                                if (lowerCase2.equals("link")) {
                                                    String str33 = (String) linkedHashMap.get("rel");
                                                    if (str33 == null) {
                                                        str33 = str4;
                                                    }
                                                    String lowerCase6 = str33.toLowerCase(Locale.ROOT);
                                                    if (AbstractC1564Pa2.x(lowerCase6, "canonical", false) && str16.length() == 0) {
                                                        String str34 = (String) linkedHashMap.get("href");
                                                        uri = uri2;
                                                        if (str34 == null) {
                                                            str34 = str4;
                                                        }
                                                        String e2 = e(uri, str34);
                                                        str16 = e2 == null ? str4 : e2;
                                                    } else {
                                                        uri = uri2;
                                                    }
                                                    if (AbstractC1564Pa2.x(lowerCase6, "alternate", false) && linkedHashMap.containsKey("hreflang")) {
                                                        i9++;
                                                    }
                                                    str9 = str;
                                                    length = i11;
                                                    linkedHashSet7 = linkedHashSet11;
                                                    linkedHashSet6 = linkedHashSet10;
                                                    str12 = str21;
                                                    sb3 = sb2;
                                                    i4 = i12;
                                                    str10 = str22;
                                                    arrayList8 = arrayList6;
                                                    str11 = str4;
                                                    arrayList9 = arrayList5;
                                                    arrayList10 = arrayList4;
                                                    break;
                                                } else {
                                                    str3 = str;
                                                    obj = obj6;
                                                    linkedHashSet3 = linkedHashSet9;
                                                    linkedHashSet7 = linkedHashSet11;
                                                    linkedHashSet4 = linkedHashSet10;
                                                    str5 = str21;
                                                    i2 = i12;
                                                    str10 = str22;
                                                    uri = uri2;
                                                    break;
                                                }
                                                break;
                                            case 3347973:
                                                if (lowerCase2.equals("meta")) {
                                                    String str35 = (String) linkedHashMap.get("name");
                                                    if (str35 == null) {
                                                        str35 = (String) linkedHashMap.get("property");
                                                    }
                                                    if (str35 == null) {
                                                        str35 = str4;
                                                    }
                                                    String lowerCase7 = str35.toLowerCase(Locale.ROOT);
                                                    String str36 = (String) linkedHashMap.get("content");
                                                    if (str36 == null) {
                                                        str36 = str4;
                                                    }
                                                    String a3 = a(str36);
                                                    switch (lowerCase7.hashCode()) {
                                                        case -1724546052:
                                                            if (lowerCase7.equals("description") && str14.length() == 0) {
                                                                str14 = a3;
                                                                length = i11;
                                                                linkedHashSet7 = linkedHashSet11;
                                                                linkedHashSet6 = linkedHashSet10;
                                                                str12 = str21;
                                                                sb3 = sb2;
                                                                i4 = i12;
                                                                str10 = str22;
                                                                uri = uri2;
                                                                arrayList8 = arrayList6;
                                                                str11 = str4;
                                                                arrayList9 = arrayList5;
                                                                arrayList10 = arrayList4;
                                                                str9 = str;
                                                                break;
                                                            }
                                                            break;
                                                        case -1137178311:
                                                            if (lowerCase7.equals("og:image")) {
                                                                str20 = a3;
                                                                str9 = str;
                                                                length = i11;
                                                                linkedHashSet7 = linkedHashSet11;
                                                                linkedHashSet6 = linkedHashSet10;
                                                                str12 = str21;
                                                                sb3 = sb2;
                                                                i4 = i12;
                                                                str10 = str22;
                                                                uri = uri2;
                                                                arrayList8 = arrayList6;
                                                                str11 = str4;
                                                                arrayList9 = arrayList5;
                                                                arrayList10 = arrayList4;
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case -1127120330:
                                                            if (lowerCase7.equals("og:title")) {
                                                                str18 = a3;
                                                                length = i11;
                                                                linkedHashSet7 = linkedHashSet11;
                                                                linkedHashSet6 = linkedHashSet10;
                                                                str12 = str21;
                                                                sb3 = sb2;
                                                                i4 = i12;
                                                                str10 = str22;
                                                                uri = uri2;
                                                                arrayList8 = arrayList6;
                                                                str11 = str4;
                                                                arrayList9 = arrayList5;
                                                                arrayList10 = arrayList4;
                                                                str9 = str;
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case -925703351:
                                                            if (!lowerCase7.equals("robots")) {
                                                                break;
                                                            }
                                                            if (str15.length() != 0) {
                                                                str15 = a3;
                                                                length = i11;
                                                                linkedHashSet7 = linkedHashSet11;
                                                                linkedHashSet6 = linkedHashSet10;
                                                                str12 = str21;
                                                                sb3 = sb2;
                                                                i4 = i12;
                                                                str10 = str22;
                                                                uri = uri2;
                                                                arrayList8 = arrayList6;
                                                                str11 = str4;
                                                                arrayList9 = arrayList5;
                                                                arrayList10 = arrayList4;
                                                                str9 = str;
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case 1029113178:
                                                            if (lowerCase7.equals("og:description")) {
                                                                str19 = a3;
                                                                length = i11;
                                                                linkedHashSet7 = linkedHashSet11;
                                                                linkedHashSet6 = linkedHashSet10;
                                                                str12 = str21;
                                                                sb3 = sb2;
                                                                i4 = i12;
                                                                str10 = str22;
                                                                uri = uri2;
                                                                arrayList8 = arrayList6;
                                                                str11 = str4;
                                                                arrayList9 = arrayList5;
                                                                arrayList10 = arrayList4;
                                                                str9 = str;
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case 1196685478:
                                                            if (lowerCase7.equals("viewport")) {
                                                                str9 = str;
                                                                length = i11;
                                                                linkedHashSet7 = linkedHashSet11;
                                                                linkedHashSet6 = linkedHashSet10;
                                                                str12 = str21;
                                                                sb3 = sb2;
                                                                i4 = i12;
                                                                str10 = str22;
                                                                uri = uri2;
                                                                arrayList8 = arrayList6;
                                                                str11 = str4;
                                                                arrayList9 = arrayList5;
                                                                arrayList10 = arrayList4;
                                                                z2 = true;
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case 1474513134:
                                                            if (!lowerCase7.equals("googlebot")) {
                                                                break;
                                                            }
                                                            if (str15.length() != 0) {
                                                            }
                                                            break;
                                                        default:
                                                            str9 = str;
                                                            length = i11;
                                                            linkedHashSet7 = linkedHashSet11;
                                                            linkedHashSet6 = linkedHashSet10;
                                                            str12 = str21;
                                                            sb3 = sb2;
                                                            i4 = i12;
                                                            str10 = str22;
                                                            uri = uri2;
                                                            arrayList8 = arrayList6;
                                                            str11 = str4;
                                                            arrayList9 = arrayList5;
                                                            arrayList10 = arrayList4;
                                                            break;
                                                    }
                                                }
                                                str3 = str;
                                                obj = obj6;
                                                linkedHashSet3 = linkedHashSet9;
                                                linkedHashSet7 = linkedHashSet11;
                                                linkedHashSet4 = linkedHashSet10;
                                                str5 = str21;
                                                i2 = i12;
                                                str10 = str22;
                                                uri = uri2;
                                                break;
                                            case 109780401:
                                                break;
                                            case 110371416:
                                                if (lowerCase2.equals("title")) {
                                                    uri = uri2;
                                                    if (obj4.N == null || TX2.b(obj5.N, str28) || TX2.b(obj5.N, str27)) {
                                                        obj4.N = new StringBuilder();
                                                        obj5.N = lowerCase2;
                                                    }
                                                    str3 = str;
                                                    obj = obj6;
                                                    linkedHashSet3 = linkedHashSet9;
                                                    linkedHashSet7 = linkedHashSet11;
                                                    linkedHashSet4 = linkedHashSet10;
                                                    str5 = str21;
                                                    i2 = i12;
                                                    str10 = str22;
                                                    break;
                                                }
                                                str3 = str;
                                                obj = obj6;
                                                linkedHashSet3 = linkedHashSet9;
                                                linkedHashSet7 = linkedHashSet11;
                                                linkedHashSet4 = linkedHashSet10;
                                                str5 = str21;
                                                i2 = i12;
                                                str10 = str22;
                                                uri = uri2;
                                                break;
                                            case 1551550924:
                                                break;
                                            default:
                                                String str37 = str;
                                                obj = obj6;
                                                LinkedHashSet linkedHashSet12 = linkedHashSet9;
                                                linkedHashSet7 = linkedHashSet11;
                                                linkedHashSet4 = linkedHashSet10;
                                                str5 = str21;
                                                i4 = i12;
                                                str10 = str22;
                                                uri = uri2;
                                                linkedHashSet9 = linkedHashSet12;
                                                linkedHashSet6 = linkedHashSet4;
                                                str9 = str37;
                                                obj6 = obj;
                                                length = i11;
                                                sb3 = sb2;
                                                arrayList8 = arrayList6;
                                                arrayList9 = arrayList5;
                                                arrayList10 = arrayList4;
                                                str12 = str5;
                                                str11 = str4;
                                                break;
                                        }
                                    } else {
                                        if (lowerCase2.equals(obj5.N)) {
                                            String a4 = a(String.valueOf(obj4.N));
                                            obj2 = obj6;
                                            int hashCode = lowerCase2.hashCode();
                                            if (hashCode != -1377687758) {
                                                if (hashCode != 97) {
                                                    if (hashCode != 110371416) {
                                                        if (hashCode != 3273) {
                                                            if (hashCode == 3274 && lowerCase2.equals("h2") && a4.length() > 0 && arrayList9.size() < 40) {
                                                                arrayList9.add(a4);
                                                            }
                                                        } else if (lowerCase2.equals("h1") && a4.length() > 0 && arrayList8.size() < 40) {
                                                            arrayList8.add(a4);
                                                        }
                                                    } else if (lowerCase2.equals("title") && str13.length() == 0) {
                                                        str13 = a4;
                                                    }
                                                }
                                                obj4.N = null;
                                                obj5.N = str11;
                                                obj3 = "head";
                                            }
                                        } else {
                                            obj2 = obj6;
                                            obj3 = "head";
                                        }
                                        obj6 = obj2;
                                        if (lowerCase2.equals(obj3)) {
                                            obj6.N = false;
                                        }
                                        str9 = str;
                                        length = i11;
                                        linkedHashSet7 = linkedHashSet11;
                                        linkedHashSet6 = linkedHashSet10;
                                        str12 = str21;
                                        sb3 = sb2;
                                        i4 = i12;
                                        str10 = str22;
                                        uri = uri2;
                                    }
                                } else {
                                    str3 = str;
                                    obj = obj6;
                                    arrayList4 = arrayList10;
                                    str4 = str11;
                                    i2 = i12;
                                    arrayList5 = arrayList9;
                                    arrayList6 = arrayList8;
                                    linkedHashSet3 = linkedHashSet9;
                                    linkedHashSet7 = linkedHashSet11;
                                    linkedHashSet4 = linkedHashSet10;
                                    str5 = str21;
                                }
                                linkedHashSet9 = linkedHashSet3;
                                linkedHashSet6 = linkedHashSet4;
                                str9 = str3;
                                i4 = i2;
                                obj6 = obj;
                                length = i11;
                                sb3 = sb2;
                                arrayList8 = arrayList6;
                                arrayList9 = arrayList5;
                                arrayList10 = arrayList4;
                                str12 = str5;
                                str11 = str4;
                            }
                        }
                        str3 = str9;
                        obj = obj6;
                        arrayList4 = arrayList10;
                        str4 = str11;
                        sb2 = sb3;
                        arrayList5 = arrayList9;
                        arrayList6 = arrayList8;
                        linkedHashSet3 = linkedHashSet9;
                        linkedHashSet4 = linkedHashSet10;
                        str5 = str21;
                        i2 = i12;
                        linkedHashSet7 = linkedHashSet11;
                        linkedHashSet9 = linkedHashSet3;
                        linkedHashSet6 = linkedHashSet4;
                        str9 = str3;
                        i4 = i2;
                        obj6 = obj;
                        length = i11;
                        sb3 = sb2;
                        arrayList8 = arrayList6;
                        arrayList9 = arrayList5;
                        arrayList10 = arrayList4;
                        str12 = str5;
                        str11 = str4;
                    }
                }
            }
            arrayList = arrayList10;
            sb = sb3;
            arrayList2 = arrayList9;
            arrayList3 = arrayList8;
            linkedHashSet2 = linkedHashSet9;
            linkedHashSet7 = linkedHashSet11;
            linkedHashSet = linkedHashSet10;
            a2 = a(sb.toString());
            List l0 = SK.l0(AbstractC7835uU1.f(linkedHashSet, linkedHashSet7), 80);
            List q0 = SK.q0(linkedHashSet2);
            if (a2.length() != 0) {
                i = 0;
            } else {
                List<String> d0 = AbstractC1564Pa2.d0(a2, new char[]{' '}, 0, 6);
                if (d0.isEmpty()) {
                    i = 0;
                } else {
                    int i21 = 0;
                    for (String str38 : d0) {
                        int i22 = 0;
                        while (true) {
                            if (i22 >= str38.length()) {
                                break;
                            }
                            if (Character.isLetterOrDigit(str38.charAt(i22))) {
                                i21++;
                                if (i21 < 0) {
                                    TK.r();
                                    throw null;
                                }
                            } else {
                                i22++;
                            }
                        }
                    }
                    i = i21;
                }
            }
            return new C0272Cp1(str13, str14, str15, str16, str17, z2, str18, str19, str20, arrayList3, arrayList2, i5, i6, i7, i8, l0, q0, i9, i, AbstractC1564Pa2.p0(8000, a2), i10, arrayList, z3, z4);
        }
        arrayList = arrayList10;
        linkedHashSet = linkedHashSet6;
        sb = sb3;
        arrayList2 = arrayList9;
        arrayList3 = arrayList8;
        linkedHashSet2 = linkedHashSet9;
        a2 = a(sb.toString());
        List l02 = SK.l0(AbstractC7835uU1.f(linkedHashSet, linkedHashSet7), 80);
        List q02 = SK.q0(linkedHashSet2);
        if (a2.length() != 0) {
        }
        return new C0272Cp1(str13, str14, str15, str16, str17, z2, str18, str19, str20, arrayList3, arrayList2, i5, i6, i7, i8, l02, q02, i9, i, AbstractC1564Pa2.p0(8000, a2), i10, arrayList, z3, z4);
    }

    public static final void d(UG1 ug1, QG1 qg1, UG1 ug12, StringBuilder sb, String str) {
        if (AbstractC2396Xa2.p(str)) {
            return;
        }
        StringBuilder sb2 = (StringBuilder) ug1.N;
        if (sb2 != null) {
            sb2.append(str);
        }
        if (qg1.N || TX2.b(ug12.N, "title") || sb.length() >= 8000) {
            return;
        }
        sb.append(str);
        sb.append(' ');
    }

    public static String e(URI uri, String str) {
        Object rk1;
        String scheme;
        Object rk12;
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0 || AbstractC2396Xa2.u(obj, "#", false)) {
            return null;
        }
        String lowerCase = obj.toLowerCase(Locale.ROOT);
        List list = b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC2396Xa2.u(lowerCase, (String) it.next(), false)) {
                    return null;
                }
            }
        }
        try {
            rk1 = uri == null ? new URI(obj) : uri.resolve(AbstractC2396Xa2.s(obj, " ", "%20", false));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        URI uri2 = (URI) rk1;
        if (uri2 == null || (scheme = uri2.getScheme()) == null) {
            return null;
        }
        String lowerCase2 = scheme.toLowerCase(Locale.ROOT);
        if (!lowerCase2.equals("http") && !lowerCase2.equals("https")) {
            return null;
        }
        try {
            rk12 = new URI(uri2.getScheme(), uri2.getAuthority(), uri2.getPath(), uri2.getQuery(), null).toString();
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        return (String) (rk12 instanceof RK1 ? null : rk12);
    }

    public static int f(int i, String str) {
        char c = 0;
        for (int i2 = i + 1; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (c != 0) {
                if (charAt == c) {
                    c = 0;
                }
            } else if (charAt == '\"' || charAt == '\'') {
                c = charAt;
            } else if (charAt == '>') {
                return i2;
            }
        }
        return -1;
    }
}
