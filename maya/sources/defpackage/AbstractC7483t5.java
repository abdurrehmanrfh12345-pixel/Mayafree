package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: t5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7483t5 {
    public static final C6534pH1 a;
    public static final C6534pH1 b;
    public static final C6534pH1 c;
    public static final C6534pH1 d;
    public static final List e;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        a = new C6534pH1("^\\s*<{3,}\\s*SEARCH\\s*$", enumC6784qH1);
        b = new C6534pH1("^\\s*={3,}\\s*$");
        c = new C6534pH1("^\\s*>{3,}\\s*REPLACE\\s*$", enumC6784qH1);
        d = new C6534pH1("^\\s*```.*$");
        e = TK.m("file:", "filename:", "path:", "edit:", "in file", "update", "file ");
    }

    public static String a(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0 || obj.length() > 200) {
            return null;
        }
        String obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.X("#", AbstractC1564Pa2.X("#", AbstractC1564Pa2.X("#", obj)))).toString();
        Iterator it = e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (AbstractC2396Xa2.u(obj2, str2, true)) {
                obj2 = AbstractC1564Pa2.s0(obj2.substring(str2.length())).toString();
                break;
            }
        }
        String t0 = AbstractC1564Pa2.t0(obj2, '`', '*', '\"', '\'', ':', ' ');
        if (t0.length() == 0 || AbstractC1564Pa2.y(t0, ' ') || AbstractC2396Xa2.u(t0, "/", false) || AbstractC1564Pa2.x(t0, "..", false)) {
            return null;
        }
        if ((AbstractC1564Pa2.y(t0, '/') || AbstractC1564Pa2.y(t0, '.')) && !AbstractC2396Xa2.m(t0, "/", false)) {
            return t0;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        r5 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList b(String str) {
        boolean z;
        String str2;
        C6534pH1 c6534pH1;
        C6534pH1 c6534pH12;
        boolean z2;
        boolean z3;
        List e0 = AbstractC1564Pa2.e0(AbstractC2396Xa2.s(str, "\r\n", "\n", false), new String[]{"\n"});
        ArrayList arrayList = new ArrayList();
        String str3 = null;
        int i = 0;
        while (i < e0.size()) {
            CharSequence charSequence = (CharSequence) e0.get(i);
            C6534pH1 c6534pH13 = a;
            if (c6534pH13.e(charSequence)) {
                int i2 = i - 1;
                int i3 = 0;
                while (true) {
                    z = true;
                    if (i2 < 0 || i - i2 > 4) {
                        break;
                    }
                    String str4 = (String) e0.get(i2);
                    if (!AbstractC2396Xa2.p(str4)) {
                        if (!d.e(str4)) {
                            str2 = a(str4);
                            break;
                        }
                        i3++;
                        if (i3 > 1) {
                            break;
                        }
                    }
                    i2--;
                }
                if (str2 == null) {
                    str2 = str3;
                }
                i++;
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int size = e0.size();
                    c6534pH1 = c;
                    c6534pH12 = b;
                    if (i >= size || c6534pH12.e((CharSequence) e0.get(i)) || c6534pH1.e((CharSequence) e0.get(i))) {
                        break;
                    }
                    sb.append((String) e0.get(i));
                    sb.append('\n');
                    i++;
                }
                if (i >= e0.size() || !c6534pH12.e((CharSequence) e0.get(i))) {
                    z2 = false;
                } else {
                    i++;
                    z2 = true;
                }
                StringBuilder sb2 = new StringBuilder();
                while (i < e0.size()) {
                    if (!c6534pH1.e((CharSequence) e0.get(i))) {
                        if (c6534pH13.e((CharSequence) e0.get(i))) {
                            break;
                        }
                        sb2.append((String) e0.get(i));
                        sb2.append('\n');
                        i++;
                    } else {
                        i++;
                        z3 = true;
                        break;
                    }
                }
                z3 = false;
                if (str2 != null && z2 && z3) {
                    String c2 = c(sb.toString());
                    String c3 = c(sb2.toString());
                    if (!AbstractC2396Xa2.o(AbstractC1564Pa2.s0(c2).toString(), "(new file)") && c2.length() != 0) {
                        z = false;
                    }
                    if (!z || AbstractC2396Xa2.o(AbstractC1564Pa2.s0(c2).toString(), "(new file)")) {
                        if (z) {
                            c2 = "";
                        }
                        arrayList.add(new C7233s5(str2, c2, c3));
                        str3 = str2;
                    }
                }
            } else {
                String a2 = a((String) e0.get(i));
                if (a2 != null) {
                    str3 = a2;
                }
                i++;
            }
        }
        return arrayList;
    }

    public static String c(String str) {
        List e0 = AbstractC1564Pa2.e0(str, new String[]{"\n"});
        while ((!e0.isEmpty()) && AbstractC2396Xa2.p((CharSequence) SK.K(e0))) {
            e0 = SK.F(e0, 1);
        }
        while ((!e0.isEmpty()) && AbstractC2396Xa2.p((CharSequence) SK.S(e0))) {
            e0 = SK.G(e0);
        }
        boolean z = !e0.isEmpty();
        C6534pH1 c6534pH1 = d;
        if (z && c6534pH1.e((CharSequence) SK.K(e0))) {
            e0 = SK.F(e0, 1);
        }
        if ((!e0.isEmpty()) && c6534pH1.e((CharSequence) SK.S(e0))) {
            e0 = SK.G(e0);
        }
        while ((!e0.isEmpty()) && AbstractC2396Xa2.p((CharSequence) SK.K(e0))) {
            e0 = SK.F(e0, 1);
        }
        List list = e0;
        while ((!list.isEmpty()) && AbstractC2396Xa2.p((CharSequence) SK.S(list))) {
            list = SK.G(list);
        }
        return SK.R(list, "\n", null, null, null, 62);
    }
}
