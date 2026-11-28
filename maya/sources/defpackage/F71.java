package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class F71 {
    public static final C6534pH1 a;
    public static final C6534pH1 b;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        a = new C6534pH1("[\"']?action[\"']?\\s*:\\s*[\"']?(replace|duplicate|new)[\"']?", enumC6784qH1);
        b = new C6534pH1("[\"']?target_id[\"']?\\s*:\\s*[\"']?(\\d+)[\"']?", enumC6784qH1);
    }

    public static O71 a(O71 o71, O71 o712, long j) {
        int max = Math.max(o71.g, o712.g);
        String str = o712.h;
        if (!TX2.b(str, "explicit")) {
            str = o71.h;
        }
        return O71.a(o71, 0L, null, null, 0L, null, max, str, 0L, j, 0, null, 0L, 0L, null, 0L, null, false, 261439);
    }

    public static String b(String str, List list) {
        StringBuilder g = AbstractC8232w42.g("New fact: \"", str, "\"\n\nExisting facts:\n");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            O71 o71 = (O71) it.next();
            g.append(o71.a);
            g.append(": ");
            g.append(o71.b);
            g.append('\n');
        }
        g.append("\nDoes the new fact REPLACE any existing one (same subject, updated or contradicting value), DUPLICATE one (same meaning, nothing new), or is it NEW (unrelated, or extra detail worth keeping alongside)?\nRespond with only JSON:\n{\"action\": \"replace\"|\"duplicate\"|\"new\", \"target_id\": <id>|null}");
        return g.toString();
    }

    public static List c(O71 o71, List list, long j) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            O71 o712 = (O71) obj;
            if (o712.a != o71.a && TX2.b(o712.f, o71.f) && !o712.b()) {
                arrayList.add(obj);
            }
        }
        return SK.l0(SK.k0(arrayList, new RG0(1, j)), 30);
    }

    public static E71 d(String str, List list) {
        C3577dT0 b2;
        String str2;
        C3577dT0 b3;
        String str3;
        Long l;
        String obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        int length = obj.length();
        E71 e71 = E71.c;
        if (length == 0 || (b2 = C6534pH1.b(a, obj)) == null || (str2 = (String) ((C3076bT0) b2.a()).get(1)) == null) {
            return e71;
        }
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        if (lowerCase.equals("new") || (b3 = C6534pH1.b(b, obj)) == null || (str3 = (String) ((C3076bT0) b3.a()).get(1)) == null || (l = AbstractC2292Wa2.l(str3)) == null) {
            return e71;
        }
        long longValue = l.longValue();
        if (list.isEmpty()) {
            return e71;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((O71) it.next()).a == longValue) {
                return lowerCase.equals("replace") ? new E71(1, l) : lowerCase.equals("duplicate") ? new E71(2, l) : e71;
            }
        }
        return e71;
    }
}
