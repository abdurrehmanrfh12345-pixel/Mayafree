package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: fk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4145fk {
    public static final C6534pH1 a = new C6534pH1("[^\\p{L}\\p{Nd}]+");
    public static final List b = TK.m("password", "passcode", "passkey", "pattern lock", "aadhaar", "aadhar", "pan card", "pan number", "account number", "account no", "ifsc", "credit card", "debit card", "net banking", "bank", "salary", "income", "tankhwah", "loan", "udhaar", "udhar", "karz", "debt", "paisa", "paise", "rupee", "rupaye", "lakh", "crore", "address", "ghar ka pata", "lives at", "lives in", "rehta", "rehti", "location", "pin code", "pincode", "hospital", "doctor", "medicine", "dawai", "bimari", "disease", "diagnos", "therapy", "depress", "anxiety", "pregnan", "surgery", "girlfriend", "boyfriend", "affair", "breakup", "intimate", "license key", "licence key", "api key", "secret", "₹");
    public static final Set c = AbstractC7835uU1.h("otp", "pin", "cvv", "upi", "emi", "gf", "bf", "ex", "sex", "token", "rs");

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0131, code lost:
    
        if ((defpackage.AbstractC1564Pa2.x(r2, "http://", false) || defpackage.AbstractC1564Pa2.x(r2, "https://", false) || defpackage.AbstractC1564Pa2.x(r2, "www.", false) || ((r4 = defpackage.AbstractC1564Pa2.K(r2, '@', 0, false, 6)) > 0 && defpackage.AbstractC1564Pa2.y(r2.substring(r4), '.'))) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList a(ArrayList arrayList) {
        Integer num;
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C3644dk c3644dk = (C3644dk) it.next();
            if (arrayList2.size() >= 10) {
                break;
            }
            String replace = AbstractC1564Pa2.s0(c3644dk.a).toString().replace('\n', ' ');
            if (replace.length() != 0 && !TX2.b(c3644dk.b, "device")) {
                String lowerCase = replace.toLowerCase(Locale.ROOT);
                List list = b;
                boolean z = false;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC1564Pa2.x(lowerCase, (String) it2.next(), false)) {
                            break;
                        }
                    }
                }
                List h = a.h(0, lowerCase);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : h) {
                    if (((String) obj).length() > 0) {
                        arrayList3.add(obj);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        if (c.contains((String) it3.next())) {
                            break;
                        }
                    }
                }
                Iterator it4 = c(lowerCase).iterator();
                if (it4.hasNext()) {
                    Integer valueOf = Integer.valueOf(((String) it4.next()).length());
                    while (it4.hasNext()) {
                        Integer valueOf2 = Integer.valueOf(((String) it4.next()).length());
                        if (valueOf.compareTo(valueOf2) < 0) {
                            valueOf = valueOf2;
                        }
                    }
                    num = valueOf;
                } else {
                    num = null;
                }
                if ((num != null ? num.intValue() : 0) < 6) {
                }
                z = true;
                if (!z && hashSet.add(d(replace))) {
                    if (replace.length() > 160) {
                        replace = AbstractC5894mj.j(AbstractC1564Pa2.u0(AbstractC1564Pa2.p0(160, replace)).toString(), "…");
                    }
                    arrayList2.add(replace);
                }
            }
        }
        return arrayList2;
    }

    public static boolean b(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str2.length(); i++) {
            char charAt = str2.charAt(i);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        Iterator it = c(str).iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (str3.length() >= 6 && !AbstractC1564Pa2.x(sb2, str3, false)) {
                return true;
            }
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        String lowerCase2 = str2.toLowerCase(locale);
        Iterator it2 = AbstractC1564Pa2.d0(lowerCase, new char[]{' ', '\n', '\t', ',', ';', '(', ')', '\"'}, 0, 6).iterator();
        while (it2.hasNext()) {
            String t0 = AbstractC1564Pa2.t0((String) it2.next(), '.', '!', '?', ':');
            if (t0.length() != 0 && (AbstractC2396Xa2.u(t0, "http://", false) || AbstractC2396Xa2.u(t0, "https://", false) || AbstractC2396Xa2.u(t0, "www.", false) || (AbstractC1564Pa2.y(t0, '@') && AbstractC1564Pa2.y(AbstractC1564Pa2.h0(t0, '@', t0), '.') && !AbstractC2396Xa2.u(t0, "@", false)))) {
                if (!AbstractC1564Pa2.x(lowerCase2, t0, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ArrayList c(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            } else if ((charAt == ' ' || charAt == '-' || charAt == '.') && sb.length() > 0 && !z) {
                z = true;
            } else {
                if (sb.length() > 0) {
                    arrayList.add(sb.toString());
                }
                sb.setLength(0);
            }
            z = false;
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static String d(String str) {
        List d0 = AbstractC1564Pa2.d0(str.toLowerCase(Locale.ROOT), new char[]{' ', '\n', '\t'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return SK.R(arrayList, " ", null, null, null, 62);
    }
}
