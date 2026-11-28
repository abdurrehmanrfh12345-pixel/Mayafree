package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: pj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6644pj {
    public static final List a = TK.m("laugh", "giggl", "chuckl", "snort", "sigh", "gasp", "sniff", "cough", "exhal", "inhal", "gulp", "swallow", "yawn", "sneez", "hiccup", "wheez", "kiss", "smooch", "hesitat", "applause", "clap", "pause");
    public static final Set b = AbstractC7835uU1.h("clear", "clears", "short", "long", "start", "starts", "starting", "woo");
    public static final List c = TK.m("moan", "groan", "pant", "orgasm", "arous", "lust", "climax", "breathless");
    public static final List d = TK.m("kiss", "smooch", "flirt", "seduc", "sultry", "sensual", "romantic");

    public static String a(String str) {
        int i;
        int i2 = 0;
        if (!AbstractC1564Pa2.x(str, "...", false)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        while (i2 < str.length()) {
            if (str.charAt(i2) == '.' && (i = i2 + 2) < str.length() && str.charAt(i2 + 1) == '.' && str.charAt(i) == '.') {
                sb.append((char) 8230);
                while (i2 < str.length() && str.charAt(i2) == '.') {
                    i2++;
                }
            } else {
                i2 = AbstractC5894mj.c(str, i2, sb, i2, 1);
            }
        }
        return sb.toString();
    }

    public static ArrayList b(String str) {
        int i;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < str.length()) {
            if (str.charAt(i2) == '[') {
                int i3 = i2 + 1;
                int i4 = -1;
                if (i3 < str.length() && d(str.charAt(i3))) {
                    int i5 = i2 + 2;
                    while (true) {
                        if (i5 >= str.length() || (i = i5 - i2) >= 48) {
                            break;
                        }
                        char charAt = str.charAt(i5);
                        if (charAt == ']') {
                            if (i + 1 >= 4) {
                                i4 = i5;
                            }
                        } else {
                            if (!c(charAt)) {
                                break;
                            }
                            i5++;
                        }
                    }
                }
                if (i4 > 0) {
                    arrayList.add(new C8704xy0(i2, i4, 1));
                    i2 = i4 + 1;
                }
            }
            i2++;
        }
        return arrayList;
    }

    public static boolean c(char c2) {
        return d(c2) || c2 == ' ' || c2 == ',' || c2 == '-' || c2 == '\'' || c2 == '_';
    }

    public static boolean d(char c2) {
        return ('a' <= c2 && c2 < '{') || ('A' <= c2 && c2 < '[');
    }

    public static String e(InterfaceC0543Ff0 interfaceC0543Ff0, String str) {
        ArrayList b2 = b(str);
        if (b2.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        Iterator it = b2.iterator();
        int i = 0;
        while (it.hasNext()) {
            C9204zy0 c9204zy0 = (C9204zy0) it.next();
            sb.append((CharSequence) str, i, c9204zy0.N);
            i = c9204zy0.O + 1;
            String substring = str.substring(c9204zy0.N, i);
            if (((Boolean) interfaceC0543Ff0.l(substring)).booleanValue()) {
                substring = " ";
            }
            sb.append(substring);
        }
        sb.append((CharSequence) str, i, str.length());
        return sb.toString();
    }

    public static String f(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == ' ' || charAt == '\t') {
                if (!z) {
                    sb.append(' ');
                }
                z = true;
            } else {
                sb.append(charAt);
                z = false;
            }
        }
        return sb.toString();
    }

    public static ArrayList g(String str) {
        ArrayList b2 = b(str);
        ArrayList arrayList = new ArrayList(UK.t(b2, 10));
        Iterator it = b2.iterator();
        while (it.hasNext()) {
            C9204zy0 c9204zy0 = (C9204zy0) it.next();
            arrayList.add(str.substring(c9204zy0.N, c9204zy0.O + 1));
        }
        return arrayList;
    }

    public static ArrayList h(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (d(charAt) || charAt == '\'') {
                sb.append(Character.toLowerCase(charAt));
            } else if (sb.length() > 0) {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }
}
