package defpackage;

import java.nio.charset.StandardCharsets;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class V91 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("EEE, d MMM yyyy HH:mm:ss Z", Locale.ENGLISH);

    public static List a(String str) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{',', ';', ' ', '\n'}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0((String) it.next()).toString(), '<', '>'));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (d((String) next2)) {
                arrayList3.add(next2);
            }
        }
        return SK.E(arrayList3);
    }

    public static String b(String str, String str2, List list, List list2, String str3, String str4, String str5) {
        String format = ZonedDateTime.now().format(a);
        C5040jJ0 c5040jJ0 = new C5040jJ0();
        String obj = AbstractC1564Pa2.s0(str).toString();
        String c = c(str2);
        if (c.length() != 0) {
            obj = AbstractC2628Zg2.l(c, " <", obj, ">");
        }
        c5040jJ0.add("From: " + obj);
        c5040jJ0.add("To: ".concat(SK.R(list, ", ", null, null, null, 62)));
        if (!list2.isEmpty()) {
            c5040jJ0.add("Cc: ".concat(SK.R(list2, ", ", null, null, null, 62)));
        }
        c5040jJ0.add("Subject: " + c(str3));
        c5040jJ0.add("Date: ".concat(format));
        c5040jJ0.add("Message-ID: <" + str5 + ">");
        c5040jJ0.add("MIME-Version: 1.0");
        c5040jJ0.add("Content-Type: text/plain; charset=UTF-8");
        c5040jJ0.add("Content-Transfer-Encoding: base64");
        return AbstractC2628Zg2.l(SK.R(AbstractC4716i03.e(c5040jJ0), "\r\n", null, null, null, 62), "\r\n\r\n", SK.R(AbstractC1564Pa2.w(76, Base64.getEncoder().encodeToString(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(str4, "\r\n", "\n", false), "\r", "\n", false), "\n", "\r\n", false).getBytes(StandardCharsets.UTF_8))), "\r\n", null, null, null, 62), "\r\n");
    }

    public static String c(String str) {
        String obj = AbstractC1564Pa2.s0(AbstractC2396Xa2.s(AbstractC2396Xa2.s(str, "\r", " ", false), "\n", " ", false)).toString();
        if (obj.length() == 0) {
            return "";
        }
        for (int i = 0; i < obj.length(); i++) {
            char charAt = obj.charAt(i);
            if (' ' > charAt || charAt >= 127) {
                return AbstractC1815Rl1.g("=?UTF-8?B?", Base64.getEncoder().encodeToString(obj.getBytes(StandardCharsets.UTF_8)), "?=");
            }
        }
        return obj;
    }

    public static boolean d(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        int length = obj.length();
        if (3 > length || length >= 255) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < obj.length(); i2++) {
            if (obj.charAt(i2) == '@') {
                i++;
            }
        }
        if (i != 1) {
            return false;
        }
        List e0 = AbstractC1564Pa2.e0(obj, new String[]{"@"});
        String str2 = (String) e0.get(0);
        String str3 = (String) e0.get(1);
        if (str2.length() == 0 || str3.length() == 0) {
            return false;
        }
        for (int i3 = 0; i3 < obj.length(); i3++) {
            char charAt = obj.charAt(i3);
            if (AbstractC5857mZ2.c(charAt) || charAt == '<' || charAt == '>' || charAt == ',') {
                return false;
            }
        }
        return (!AbstractC1564Pa2.y(str3, '.') || AbstractC1564Pa2.f0(str3, '.') || AbstractC1564Pa2.C(str3, '.')) ? false : true;
    }
}
