package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: re0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7124re0 {
    public static final List a;
    public static final List b;
    public static final List c;
    public static final List d;
    public static final List e;
    public static final List f;
    public static final List g;
    public static final List h;
    public static final List i;
    public static final List j;
    public static final List k;
    public static final List l;
    public static final List m;
    public static final Set n;

    static {
        EnumC6875qe0 enumC6875qe0 = EnumC6875qe0.OTP;
        C1727Qp1 c1727Qp1 = new C1727Qp1(enumC6875qe0, TK.m("otp", "one time password", "one-time password", "verification code", "verify code", "security code sent", "sms code", "ओटीपी", "one time code", "one-time code", "authentication code", "2fa code", "सत्यापन कोड"));
        C1727Qp1 c1727Qp12 = new C1727Qp1(EnumC6875qe0.AADHAAR, TK.m("aadhaar", "aadhar", "adhaar", "adhar", "uidai", "आधार"));
        C1727Qp1 c1727Qp13 = new C1727Qp1(EnumC6875qe0.PAN, TK.m("pan card", "pan number", "pan no", "permanent account number", "पैन कार्ड", "पैन नंबर"));
        EnumC6875qe0 enumC6875qe02 = EnumC6875qe0.CARD;
        C1727Qp1 c1727Qp14 = new C1727Qp1(enumC6875qe02, TK.m("card number", "card no", "credit card", "debit card", "cardnumber", "cc number", "cc-number", "cc-num", "कार्ड नंबर"));
        EnumC6875qe0 enumC6875qe03 = EnumC6875qe0.CVV;
        a = TK.m(c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, new C1727Qp1(enumC6875qe03, TK.m("cvv", "cvc", "cvv2", "card security code", "cc-csc")), new C1727Qp1(EnumC6875qe0.BANK, TK.m("bank account", "bank account number", "ifsc", "beneficiary account", "बैंक खाता", "bank khata")), new C1727Qp1(EnumC6875qe0.SECRET_PIN, TK.m("upi pin", "mpin", "m-pin", "atm pin", "card pin", "transaction pin", "upi-pin", "यूपीआई पिन")));
        b = TK.m("pin code", "pincode", "pin-code", "postal", "zip", "zipcode", "postcode", "पिन कोड", "पिनकोड");
        c = TK.m("ration", "voter", "membership", "loyalty", "library", "student", "employee", "id card", "health card", "aadhaar card", "aadhar card", "pan card", "holder", "cardholder", "name on card");
        d = TK.m(new C1727Qp1("one-time-code", enumC6875qe0), new C1727Qp1("cc-number", enumC6875qe02), new C1727Qp1("cc-csc", enumC6875qe03), new C1727Qp1("cc-exp", EnumC6875qe0.CARD_EXPIRY));
        e = TK.m("valid thru", "valid through", "exp month", "exp year", "expiry month", "expiry year", "card expiry", "mm yy", "mmyy", "cc exp");
        f = TK.m("expiry", "expiration", "exp date", "expiry date");
        g = TK.m("phone", "mobile", "mob", "contact", "whatsapp", "cell", "telephone", "tel", "मोबाइल", "फ़ोन", "फोन");
        h = TK.m("email", "e-mail", "mail", "username", "user");
        i = TK.m("submit", "submit form", "submit application", "pay", "pay now", "make payment", "proceed to pay", "proceed to payment", "place order", "place your order", "buy now", "book now", "confirm order", "confirm booking", "confirm payment", "complete purchase", "complete order", "checkout and pay", "donate", "send money", "transfer", "सबमिट", "भुगतान करें", "ऑर्डर करें");
        j = TK.m("send", "send message", "post", "publish", "register", "sign up", "signup", "create account", "apply now", "subscribe", "delete", "delete account", "भेजें", "जमा करें", "रजिस्टर करें", "bhejo", "bhej do", "jama karo");
        k = TK.m("search", "find", "go", "next", "previous", "prev", "back", "continue", "proceed", "login", "log in", "sign in", "signin", "otp", "get otp", "send otp", "resend", "resend otp", "verify", "verify otp", "get code", "send code", "add to cart", "add to bag", "add to basket", "add to wishlist", "wishlist", "apply coupon", "apply promo", "apply code", "check", "filter", "sort", "ok", "okay", "cancel", "close", "show", "view", "more", "load more", "skip", "खोजें", "खोज", "अगला", "आगे", "khojo", "aage", "agla");
        l = TK.m("place order", "place your order", "buy now", "book now", "confirm order", "confirm booking", "complete order", "ऑर्डर करें");
        m = TK.m("cash on delivery", "pay on delivery", "cash on delivery cod", "cod");
        n = AbstractC7835uU1.h("com.android.chrome", "com.chrome.beta", "com.chrome.dev", "com.sec.android.app.sbrowser", "com.microsoft.emmx", "org.mozilla.firefox", "com.opera.browser", "com.opera.mini.native", "com.brave.browser", "com.mi.globalbrowser", "com.heytap.browser", "com.UCMobile.intl", "com.duckduckgo.mobile.android", "com.vivo.browser", "com.android.browser");
    }

    public static boolean a(String str) {
        if (str == null || AbstractC2396Xa2.p(str) || AbstractC1564Pa2.s0(str).toString().length() > 40) {
            return false;
        }
        return BT2.e(BT2.d(str), i);
    }

    public static EnumC6875qe0 b(C6625pe0 c6625pe0) {
        EnumC6875qe0 enumC6875qe0;
        Object obj;
        String str = c6625pe0.e;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Iterator it = d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC1564Pa2.x(lowerCase, (CharSequence) ((C1727Qp1) obj).N, false)) {
                    break;
                }
            }
            C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
            if (c1727Qp1 != null) {
                return (EnumC6875qe0) c1727Qp1.O;
            }
        }
        String str2 = c6625pe0.d;
        String str3 = c6625pe0.a;
        String str4 = c6625pe0.b;
        String str5 = c6625pe0.f;
        String str6 = c6625pe0.c;
        List m2 = TK.m(str3, str4, str5, str6, str2);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : m2) {
            String str7 = (String) obj2;
            if (true ^ (str7 == null || AbstractC2396Xa2.p(str7))) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(BT2.d((String) it2.next()));
        }
        List m3 = TK.m(str3, str5, str6);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : m3) {
            String str8 = (String) obj3;
            if (!(str8 == null || AbstractC2396Xa2.p(str8))) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(UK.t(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(BT2.d((String) it3.next()));
        }
        Iterator it4 = a.iterator();
        while (true) {
            boolean hasNext = it4.hasNext();
            EnumC6875qe0 enumC6875qe02 = EnumC6875qe0.OTP;
            if (!hasNext) {
                boolean d2 = d(arrayList2, e);
                EnumC6875qe0 enumC6875qe03 = EnumC6875qe0.CARD_EXPIRY;
                if (d2) {
                    return enumC6875qe03;
                }
                if (c6625pe0.i && d(arrayList2, f)) {
                    return enumC6875qe03;
                }
                if (c6625pe0.h) {
                    return enumC6875qe02;
                }
                return null;
            }
            C1727Qp1 c1727Qp12 = (C1727Qp1) it4.next();
            enumC6875qe0 = (EnumC6875qe0) c1727Qp12.N;
            List list = (List) c1727Qp12.O;
            if (d(arrayList2, list)) {
                if (enumC6875qe0 == enumC6875qe02 && !d(arrayList4, list)) {
                    if (c6625pe0.g) {
                        continue;
                    } else if (d(arrayList4, SK.d0(h, g))) {
                        continue;
                    }
                }
                if (enumC6875qe0 != EnumC6875qe0.SECRET_PIN || !d(arrayList2, b)) {
                    if (enumC6875qe0 != EnumC6875qe0.CARD || !d(arrayList2, c)) {
                        break;
                    }
                }
            }
        }
        return enumC6875qe0;
    }

    public static EnumC6875qe0 c(String str, String str2, String str3, String str4) {
        return b(new C6625pe0(str, str2, str3, str4, null, null, 480));
    }

    public static final boolean d(ArrayList arrayList, List list) {
        Object obj;
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (BT2.c(str, (String) obj)) {
                    break;
                }
            }
            if (((String) obj) != null) {
                return true;
            }
        }
        return false;
    }
}
