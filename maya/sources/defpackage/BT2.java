package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class BT2 {
    public static C4109fb a;
    public static InterfaceC2489Xy b;
    public static C3954ez c;

    public static boolean a(String str, Collection collection) {
        Object obj;
        Iterator it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (c(str, (String) obj)) {
                break;
            }
        }
        return ((String) obj) != null;
    }

    public static final JSONObject b(AbstractC5632lg abstractC5632lg, String str) {
        if (abstractC5632lg instanceof C4631hg) {
            return AbstractC8195vw.s("success", "message", str.concat(" khul gaya — screen pe hai."), true);
        }
        if (abstractC5632lg instanceof C5382kg) {
            JSONObject s = AbstractC8195vw.s("success", "message", str.concat(" khol diya (screen check nahi ho saka)."), true);
            if (AbstractC2396Xa2.p("unverified")) {
                return s;
            }
            s.put("_reason", "unverified");
            return s;
        }
        if (abstractC5632lg instanceof C5131jg) {
            List list = AbstractC0470En.a;
            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC3830eU.j(str, " khul NAHI paya — do baar koshish ki, screen pe nahi aaya. User ko sach batao; 'khol diya' mat bolna. Phone lock ho to unlock karne ko kaho.", AbstractC0470En.a(((C5131jg) abstractC5632lg).a)), false);
            if (AbstractC2396Xa2.p("blocked_by_os")) {
                return s2;
            }
            s2.put("_reason", "blocked_by_os");
            return s2;
        }
        if (!abstractC5632lg.equals(C4881ig.a)) {
            throw new RuntimeException();
        }
        JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' phone pe hai, par iska kholne wala icon/raasta nahi hai, isliye khola NAHI. User ko bolo wo app khud khol le."), false);
        if (AbstractC2396Xa2.p("blocked_by_os")) {
            return s3;
        }
        s3.put("_reason", "blocked_by_os");
        return s3;
    }

    public static boolean c(String str, String str2) {
        List h = h(str2);
        if (h.isEmpty()) {
            return false;
        }
        return AbstractC1564Pa2.x(str, " " + SK.R(h, " ", null, null, null, 62) + " ", false);
    }

    public static String d(String str) {
        return AbstractC1815Rl1.g(" ", SK.R(h(str), " ", null, null, null, 62), " ");
    }

    public static boolean e(String str, Collection collection) {
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return false;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            List h = h((String) it.next());
            if (!h.isEmpty()) {
                if (AbstractC2396Xa2.u(str, " " + SK.R(h, " ", null, null, null, 62) + " ", false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void f(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void g(String str) {
        throw new IllegalStateException(str);
    }

    public static List h(String str) {
        int type;
        if (str == null || str.length() == 0) {
            return H30.N;
        }
        StringBuilder sb = new StringBuilder(str.length() + 8);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (i > 0) {
                char charAt2 = str.charAt(i - 1);
                Character H = AbstractC1564Pa2.H(i + 1, str);
                boolean z = Character.isLowerCase(charAt2) && Character.isUpperCase(charAt);
                boolean z2 = Character.isUpperCase(charAt2) && Character.isUpperCase(charAt) && H != null && Character.isLowerCase(H.charValue());
                if (z || z2) {
                    sb.append(' ');
                }
            }
            sb.append(charAt);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        int length2 = lowerCase.length();
        for (int i2 = 0; i2 < length2; i2++) {
            char charAt3 = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(charAt3) || (type = Character.getType(charAt3)) == 6 || type == 8 || type == 7) {
                sb2.append(charAt3);
            } else if (sb2.length() > 0) {
                arrayList.add(sb2.toString());
                sb2.setLength(0);
            }
        }
        if (sb2.length() > 0) {
            arrayList.add(sb2.toString());
        }
        return arrayList;
    }
}
