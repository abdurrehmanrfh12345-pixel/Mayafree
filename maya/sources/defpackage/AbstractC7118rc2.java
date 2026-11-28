package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: rc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7118rc2 {
    public static final Set a = AbstractC7835uU1.h('#', '*', '_', '`', '>', '-', ' ', '\t');
    public static final Set b = AbstractC7835uU1.h('*', '_', '`');
    public static final Set c = AbstractC7835uU1.h('-', 8211, 8212, '~');
    public static final Set d = AbstractC7835uU1.h("no", "n", "nahi", "nahin", "nope", "false");
    public static final List e = TK.m("", " (auto-reply)", " (auto reply)", ", auto-reply", " ai", " assistant", " ai assistant");
    public static final Set f = AbstractC7835uU1.h("(auto-reply)", "(auto reply)", "auto-reply", "maya (auto-reply)");
    public static final List g = TK.m("https://", "http://", "www.");
    public static final char[] h = {' ', '\n', '\t', '\r', ',', ';', '(', ')', '\"', '<', '>', '[', ']', '|'};
    public static final Set i = AbstractC7835uU1.h('.', '!', '?', ':', '\'', '*', '_', '`', '~');
    public static final Set j = AbstractC7835uU1.h("com", "in", "online", "cloud", "org", "net", "me", "io", "app", "ai", "dev", "link", "site", "store", "shop", "xyz", "info", "gg", "be", "ly", "tv", "uk", "co", "biz", "tech", "club", "website", "cc", "page", "live");

    public static String a(String str) {
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            char charAt = str.charAt(!z ? i2 : length);
            boolean z2 = b.contains(Character.valueOf(charAt)) || charAt == ' ' || charAt == '\t';
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i2, length + 1).toString();
    }

    public static String b(String str) {
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = lowerCase.charAt(i2);
            if ('a' > charAt || charAt >= '{') {
                return lowerCase.substring(0, i2);
            }
        }
        return lowerCase;
    }

    public static C0883Im0 c(String str) {
        Set set;
        CharSequence charSequence;
        String obj = AbstractC1564Pa2.s0(str).toString();
        int length = obj.length();
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            if (!a.contains(Character.valueOf(obj.charAt(i2)))) {
                break;
            }
            i2++;
        }
        C0883Im0 c0883Im0 = null;
        if (i2 < 0) {
            return null;
        }
        String substring = obj.substring(0, i2);
        StringBuilder sb = new StringBuilder();
        int length2 = substring.length();
        int i3 = 0;
        while (true) {
            set = b;
            if (i3 >= length2) {
                break;
            }
            char charAt = substring.charAt(i3);
            if (set.contains(Character.valueOf(charAt))) {
                sb.append(charAt);
            }
            i3++;
        }
        String sb2 = sb.toString();
        String substring2 = obj.substring(i2);
        int[] D = AbstractC8195vw.D(4);
        int length3 = D.length;
        int i4 = 0;
        while (i4 < length3) {
            int i5 = D[i4];
            if (AbstractC2396Xa2.u(substring2, AbstractC8232w42.c(i5), true)) {
                String substring3 = substring2.substring(AbstractC8232w42.c(i5).length());
                int length4 = substring3.length();
                int i6 = 0;
                while (true) {
                    if (i6 >= length4) {
                        charSequence = "";
                        break;
                    }
                    char charAt2 = substring3.charAt(i6);
                    if (!set.contains(Character.valueOf(charAt2)) && charAt2 != ' ' && charAt2 != '\t') {
                        charSequence = substring3.subSequence(i6, substring3.length());
                        break;
                    }
                    i6++;
                }
                String obj2 = charSequence.toString();
                if (obj2.length() != 0 && (obj2.charAt(0) == ':' || obj2.charAt(0) == 65306)) {
                    String x0 = AbstractC1564Pa2.x0(obj2.substring(1), ' ', '\t');
                    if (sb2.length() > 0 && AbstractC2396Xa2.u(x0, sb2, false)) {
                        x0 = x0.substring(sb2.length());
                    }
                    return new C0883Im0(i5, AbstractC1564Pa2.s0(x0).toString());
                }
            }
            i4++;
            c0883Im0 = null;
        }
        return c0883Im0;
    }

    public static boolean d(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (!AbstractC2396Xa2.u(obj, "```", false)) {
            return false;
        }
        String substring = obj.substring(3);
        for (int i2 = 0; i2 < substring.length(); i2++) {
            if (!Character.isLetterOrDigit(substring.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static String e(String str) {
        List d0 = AbstractC1564Pa2.d0(str.toLowerCase(Locale.ROOT), new char[]{' ', '\n', '\t', '\r'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return SK.R(arrayList, " ", null, null, null, 62);
    }

    public static String f(String str) {
        Iterator it = g.iterator();
        while (it.hasNext()) {
            str = AbstractC2396Xa2.s(str, (String) it.next(), "", true);
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0196 A[LOOP:0: B:2:0x0008->B:80:0x0196, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017e A[EDGE_INSN: B:81:0x017e->B:82:0x017e BREAK  A[LOOP:0: B:2:0x0008->B:80:0x0196], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00b5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String g(String str, String str2, String str3) {
        String str4;
        boolean z;
        int L;
        String obj = AbstractC1564Pa2.s0(str).toString();
        while (true) {
            String str5 = obj;
            for (String str6 : TK.m(AbstractC1564Pa2.s0(str2).toString(), "- Maya (auto-reply)")) {
                if (str6.length() >= 4 && (L = AbstractC1564Pa2.L(str5, str6, 0, true, 2)) >= 0) {
                    str5 = AbstractC1564Pa2.s0(str5.substring(0, L).concat(str5.substring(str6.length() + L))).toString();
                }
            }
            String obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.j0(str5, '\n', str5)).toString();
            if (obj2.length() != 0 && obj2.length() <= 48) {
                Character valueOf = Character.valueOf(obj2.charAt(0));
                Set set = c;
                boolean contains = set.contains(valueOf);
                int length = obj2.length() - 1;
                int i2 = 0;
                boolean z2 = false;
                while (i2 <= length) {
                    char charAt = obj2.charAt(!z2 ? i2 : length);
                    if (!set.contains(Character.valueOf(charAt))) {
                        if (!b.contains(Character.valueOf(charAt)) && charAt != ' ') {
                            z = false;
                            if (!z2) {
                                if (!z) {
                                    break;
                                }
                                length--;
                            } else if (z) {
                                i2++;
                            } else {
                                z2 = true;
                            }
                        }
                    }
                    z = true;
                    if (!z2) {
                    }
                }
                String obj3 = obj2.subSequence(i2, length + 1).toString();
                Locale locale = Locale.ROOT;
                String lowerCase = obj3.toLowerCase(locale);
                if (!f.contains(lowerCase)) {
                    if (contains) {
                        Set h2 = AbstractC7835uU1.h("maya", AbstractC1564Pa2.s0(str3).toString().toLowerCase(locale));
                        ArrayList arrayList = new ArrayList();
                        for (Object obj4 : h2) {
                            if (((String) obj4).length() > 0) {
                                arrayList.add(obj4);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                String str7 = (String) it.next();
                                List list = e;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (lowerCase.equals(str7 + ((String) it2.next()))) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                str4 = AbstractC1564Pa2.y(str5, '\n') ? AbstractC1564Pa2.s0(AbstractC1564Pa2.n0(str5, '\n', str5)).toString() : "";
                if (!TX2.b(str4, obj)) {
                    break;
                }
                obj = str4;
            }
            str4 = str5;
            if (!TX2.b(str4, obj)) {
            }
        }
        while (AbstractC1564Pa2.x(str4, "\n\n\n", false)) {
            str4 = AbstractC2396Xa2.s(str4, "\n\n\n", "\n\n", false);
        }
        return AbstractC1564Pa2.s0(str4).toString();
    }
}
