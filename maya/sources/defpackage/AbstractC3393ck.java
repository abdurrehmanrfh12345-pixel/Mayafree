package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: ck, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3393ck {
    public static final Set a = AbstractC7835uU1.h('\"', '\'', 8220, 8221);
    public static final List b = TK.m("otp", "one time password", "one-time password", "do not share", "kisi ko share", "cvv", "verification code", "security code", "login code", "passcode", "मत बताना", "ओटीपी");
    public static final List c = TK.m("code", "verify", "verification", "password", "pin", "bank", "upi", "debited", "credited", "transaction", "txn", "expires", "valid for");
    public static final List d = TK.m("(auto-reply)", "(auto reply)", "(autoreply)", "[auto-reply]", "auto-reply:", "automatic reply", "automated reply", "this is an automated message");
    public static final Set e = AbstractC7835uU1.h('-', 8211, 8212, '~', '*', '_');
    public static final List f = TK.m("maya", "auto-reply", "auto reply", "(auto");
    public static final Set g = AbstractC7835uU1.h("(auto-reply)", "(auto reply)", "auto-reply", "maya (auto-reply)");
    public static final List h = TK.m("as an ai", "as a language model", "i'm an ai", "i am an ai", "i cannot fulfill", "i can't assist", "i cannot assist", "i'm sorry, but i can", "i am unable to");

    public static boolean a(String str, String str2) {
        ArrayList i = i(str);
        if (i.isEmpty()) {
            return false;
        }
        Set t0 = SK.t0(i(str2));
        if (!i.isEmpty()) {
            Iterator it = i.iterator();
            while (it.hasNext()) {
                if (!t0.contains((String) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    public static String b(String str, int i, boolean z) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return null;
        }
        if (AbstractC2396Xa2.u(obj, "```", false)) {
            obj = AbstractC1564Pa2.s0(AbstractC1564Pa2.o0(AbstractC1564Pa2.h0(AbstractC1564Pa2.X("```", obj), '\n', ""), "```")).toString();
        }
        List S = AbstractC1564Pa2.S(obj);
        if (z && S.size() > 1) {
            String obj2 = AbstractC1564Pa2.s0((String) SK.K(S)).toString();
            if (AbstractC2396Xa2.m(obj2, ":", false) && obj2.length() <= 60) {
                obj = AbstractC1564Pa2.s0(SK.R(SK.F(S, 1), "\n", null, null, null, 62)).toString();
            }
        }
        String obj3 = AbstractC1564Pa2.s0(obj).toString();
        if (obj3.length() > 1) {
            Character valueOf = Character.valueOf(AbstractC1564Pa2.E(obj3));
            Set set = a;
            if (set.contains(valueOf) && set.contains(Character.valueOf(AbstractC1564Pa2.N(obj3)))) {
                obj3 = AbstractC1564Pa2.s0(obj3.substring(1, obj3.length() - 1)).toString();
            }
        }
        String obj4 = AbstractC1564Pa2.s0(Pattern.compile("\n{3,}").matcher(obj3).replaceAll("\n\n")).toString();
        if (obj4.length() == 0 || d(obj4)) {
            return null;
        }
        if (obj4.length() <= i) {
            return obj4;
        }
        String p0 = AbstractC1564Pa2.p0(i, obj4);
        int P = AbstractC1564Pa2.P(p0, ' ', 0, 6);
        if (P > i / 2) {
            p0 = p0.substring(0, P);
        }
        return AbstractC5894mj.j(AbstractC1564Pa2.u0(p0).toString(), "…");
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r8v8, types: [zy0, xy0] */
    public static boolean c(String str) {
        BC bc;
        int P;
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (AbstractC2396Xa2.m(obj, ")", false) && (P = AbstractC1564Pa2.P(obj, '(', 0, 6)) > 0 && AbstractC1564Pa2.x(obj.substring(P).toLowerCase(Locale.ROOT), "message", false)) {
            obj = AbstractC1564Pa2.s0(obj.substring(0, P)).toString();
        }
        int length = obj.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = obj.charAt(i2);
            if ('0' <= charAt && charAt < ':') {
                i++;
            } else if (charAt == '+') {
                if (i > 0) {
                    return false;
                }
            } else if (charAt != '-' && charAt != '(' && charAt != ')' && charAt != '.' && !Character.isSpaceChar(charAt) && !Character.isWhitespace(charAt)) {
                C7562tO2 c7562tO2 = BC.N;
                int type = Character.getType(charAt);
                c7562tO2.getClass();
                if (new C8704xy0(0, 16, 1).e(type)) {
                    bc = (BC) BC.Q.get(type);
                } else {
                    if (!new C8704xy0(18, 30, 1).e(type)) {
                        throw new IllegalArgumentException(AbstractC5894mj.i("Category #", type, " is not defined."));
                    }
                    bc = (BC) BC.Q.get(type - 1);
                }
                if (bc != BC.O) {
                    return false;
                }
            }
        }
        return 7 <= i && i < 16;
    }

    public static boolean d(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        List list = h;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC1564Pa2.x(lowerCase, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(String str, boolean z) {
        String g2 = g(str);
        if (g2.length() == 0) {
            return false;
        }
        List list = b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC1564Pa2.x(g2, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        if (!z) {
            return false;
        }
        int i = 0;
        while (i < g2.length()) {
            if (Character.isDigit(g2.charAt(i))) {
                int i2 = i;
                while (i2 < g2.length() && Character.isDigit(g2.charAt(i2))) {
                    i2++;
                }
                int i3 = i2 - i;
                boolean z2 = i == 0 || !Character.isLetterOrDigit(g2.charAt(i + (-1)));
                boolean z3 = i2 == g2.length() || !Character.isLetterOrDigit(g2.charAt(i2));
                if (4 <= i3 && i3 < 9 && z2 && z3) {
                    List list2 = c;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        return false;
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC1564Pa2.x(g2, (String) it2.next(), false)) {
                            return true;
                        }
                    }
                    return false;
                }
                i = i2;
            } else {
                i++;
            }
        }
        return false;
    }

    public static boolean f(String str, String str2) {
        if (AbstractC1564Pa2.x(str, " @ ", false) || AbstractC1564Pa2.x(str, ": ", false)) {
            return true;
        }
        String l0 = AbstractC1564Pa2.l0(str2, ':', "");
        return l0.length() > 0 && l0.length() <= 30 && !AbstractC1564Pa2.y(l0, '\n') && str2.length() > l0.length() + 1;
    }

    public static String g(String str) {
        return AbstractC1815Rl1.l("\\s+", AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), " ");
    }

    public static String h(String str) {
        CharSequence charSequence;
        String obj = AbstractC1564Pa2.s0(str).toString();
        while (true) {
            Locale locale = Locale.ROOT;
            boolean z = false;
            int L = AbstractC1564Pa2.L(obj.toLowerCase(locale), "- Maya (auto-reply)".toLowerCase(locale), 0, false, 6);
            String obj2 = L >= 0 ? AbstractC1564Pa2.s0(obj.substring(0, L).concat(obj.substring(L + 19))).toString() : obj;
            String obj3 = AbstractC1564Pa2.s0(AbstractC1564Pa2.j0(obj2, '\n', obj2)).toString();
            Character F = AbstractC1564Pa2.F(obj3);
            Set set = e;
            boolean z2 = F != null && set.contains(F);
            int length = obj3.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    charSequence = "";
                    break;
                }
                char charAt = obj3.charAt(i);
                if (!set.contains(Character.valueOf(charAt)) && charAt != ' ') {
                    charSequence = obj3.subSequence(i, obj3.length());
                    break;
                }
                i++;
            }
            String lowerCase = charSequence.toString().toLowerCase(Locale.ROOT);
            List<String> list = f;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (String str2 : list) {
                    if (AbstractC2396Xa2.u(lowerCase, str2, false) && (lowerCase.length() == str2.length() || !Character.isLetter(lowerCase.charAt(str2.length())))) {
                        z = true;
                        break;
                    }
                }
            }
            if (obj3.length() <= 48 && ((z2 && z) || g.contains(lowerCase))) {
                obj2 = AbstractC1564Pa2.y(obj2, '\n') ? AbstractC1564Pa2.s0(AbstractC1564Pa2.n0(obj2, '\n', obj2)).toString() : "";
            }
            if (TX2.b(obj2, obj)) {
                return AbstractC1564Pa2.s0(Pattern.compile("\n{3,}").matcher(obj2).replaceAll("\n\n")).toString();
            }
            obj = obj2;
        }
    }

    public static ArrayList i(String str) {
        List p = AbstractC8195vw.p("[^\\p{L}\\p{Nd}]+", 0, g(str));
        ArrayList arrayList = new ArrayList();
        for (Object obj : p) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
