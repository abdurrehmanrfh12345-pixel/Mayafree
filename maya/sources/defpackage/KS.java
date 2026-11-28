package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class KS {
    public static final List a = TK.m("book", "call", "contact", "enquire", "enquiry", "inquiry", "quote", "whatsapp", "buy", "order", "get started", "start", "appointment", "consultation", "sign up", "register", "demo", "free", "download", "subscribe", "apply", "join", "sampark", "abhi", "message", "chat", "reserve", "schedule");
    public static final List b = TK.m("review", "reviews", "testimonial", "testimonials", "rating", "rated", "years", "experience", "certified", "certificate", "clients", "customers", "guarantee", "guaranteed", "warranty", "award", "trusted", "iso", "since");
    public static final List c = TK.m("welcome", "home", "homepage", "about", "about us", "hello", "untitled");

    public static boolean a(String str, String str2) {
        int i = 0;
        while (true) {
            int L = AbstractC1564Pa2.L(str, str2, i, false, 4);
            if (L < 0) {
                return false;
            }
            boolean z = L == 0 || !Character.isLetterOrDigit(str.charAt(L + (-1)));
            int length = str2.length() + L;
            boolean z2 = length >= str.length() || !Character.isLetterOrDigit(str.charAt(length));
            if (z && z2) {
                return true;
            }
            i = L + 1;
        }
    }
}
