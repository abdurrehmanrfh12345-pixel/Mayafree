package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class B30 {
    public static final List a = TK.m("emotion recognition", "predicted emotion", "detected emotion", "expression");
    public static final List b = Collections.singletonList("tone");

    public static Integer a(String str, int i, String str2) {
        if (!str.startsWith(str2, i)) {
            return null;
        }
        int length = str2.length() + i;
        while (length < str.length() && str.charAt(length) == ' ') {
            length++;
        }
        if (length >= str.length() || str.charAt(length) != ':') {
            return null;
        }
        return Integer.valueOf(length + 1);
    }

    public static String b(String str) {
        String obj;
        int i;
        Integer num;
        Integer num2;
        Integer a2;
        int K;
        if (AbstractC1564Pa2.x(str, "<br", true)) {
            str = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(str, "<br />", " ", true), "<br/>", " ", true), "<br>", " ", true);
        }
        if (AbstractC1564Pa2.x(str, "<ctrl", false)) {
            StringBuilder sb = new StringBuilder(str.length());
            int i2 = 0;
            while (i2 < str.length()) {
                if (str.startsWith("<ctrl", i2) && (K = AbstractC1564Pa2.K(str, '>', i2, false, 4)) > 0) {
                    Iterable v = BU2.v(i2 + 5, K);
                    if (!(v instanceof Collection) || !((Collection) v).isEmpty()) {
                        C8954yy0 it = v.iterator();
                        while (it.P) {
                            if (!Character.isDigit(str.charAt(it.a()))) {
                            }
                        }
                    }
                    sb.append(' ');
                    i2 = K + 1;
                }
                i2 = AbstractC5894mj.c(str, i2, sb, i2, 1);
            }
            str = sb.toString();
        }
        while (true) {
            obj = AbstractC1564Pa2.w0(AbstractC1564Pa2.x0(AbstractC1564Pa2.w0(str).toString(), '_', '*')).toString();
            String lowerCase = obj.toLowerCase(Locale.ROOT);
            if (AbstractC2396Xa2.u(lowerCase, "[emotion_model]", false)) {
                int c = c(obj, 15, false);
                if (c < 0) {
                    return "";
                }
                str = obj.substring(c);
            } else {
                boolean f0 = AbstractC1564Pa2.f0(obj, '[');
                if (f0) {
                    i = 1;
                    while (i < obj.length() && obj.charAt(i) == ' ') {
                        i++;
                    }
                } else {
                    i = 0;
                }
                if (lowerCase.startsWith("predicting response", i)) {
                    num2 = Integer.valueOf(c(obj, i + 19, true));
                } else {
                    Iterator it2 = a.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            num = null;
                            break;
                        }
                        Integer a3 = a(lowerCase, i, (String) it2.next());
                        num = a3 != null ? Integer.valueOf(c(obj, a3.intValue(), false)) : null;
                        if (num != null) {
                            break;
                        }
                    }
                    if (num == null) {
                        Iterator it3 = b.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                num = null;
                                break;
                            }
                            Integer a4 = a(lowerCase, i, (String) it3.next());
                            num = a4 != null ? Integer.valueOf(c(obj, a4.intValue(), true)) : null;
                            if (num != null) {
                                break;
                            }
                        }
                        if (num == null) {
                            num2 = (!f0 || (a2 = a(lowerCase, i, "emotion")) == null) ? null : Integer.valueOf(c(obj, a2.intValue(), false));
                        }
                    }
                    num2 = num;
                }
                if (num2 == null) {
                    break;
                }
                int intValue = num2.intValue();
                if (intValue < 0) {
                    return "";
                }
                if (f0) {
                    while (intValue < obj.length() && obj.charAt(intValue) == ' ') {
                        intValue++;
                    }
                    if (intValue < obj.length()) {
                        if (obj.charAt(intValue) != ']') {
                            break;
                        }
                        intValue++;
                    } else {
                        return "";
                    }
                }
                str = obj.substring(intValue);
            }
        }
        return AbstractC1564Pa2.w0(AbstractC1564Pa2.x0(obj, '_', '*', '.', ',')).toString();
    }

    public static int c(String str, int i, boolean z) {
        char charAt;
        char charAt2;
        while (i < str.length() && str.charAt(i) == ' ') {
            i++;
        }
        int i2 = (i >= str.length() || 'A' > (charAt2 = str.charAt(i)) || charAt2 >= '[') ? i : i + 1;
        while (i2 < str.length() && (('a' <= (charAt = str.charAt(i2)) && charAt < '{') || (z && (str.charAt(i2) == ' ' || str.charAt(i2) == '-')))) {
            i2++;
        }
        if (i2 >= str.length()) {
            return -1;
        }
        return (i2 != i || str.charAt(i2) == '.' || str.charAt(i2) == ',') ? (str.charAt(i2) == '.' || str.charAt(i2) == ',') ? i2 + 1 : i2 : i2;
    }
}
