package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;

/* renamed from: zi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9142zi2 {
    public static final C9142zi2 a = new Object();
    public static final C8892yi2 b = new C8892yi2(1, null);
    public static final C5640li c = new C5640li(3, (Integer) null, (Integer) null, 14);
    public static final C5640li d = new C5640li(4, (Integer) null, (Integer) null, 14);
    public static final Set e = AbstractC7835uU1.h("sudo", "time", "exec", "command", "env", "nice", "ionice", "stdbuf", "setsid", "unbuffer", "{");
    public static final Set f = AbstractC7835uU1.h("uvicorn", "gunicorn", "hypercorn", "daphne");
    public static final Set g = AbstractC7835uU1.h("notebook", "lab", "server");
    public static final Set h = AbstractC7835uU1.h("s", "serve", "server");
    public static final Set i = AbstractC7835uU1.h("dev", "start", "preview");
    public static final Set j = AbstractC7835uU1.h("http", "tcp", "tls", "start");
    public static final Set k = AbstractC7835uU1.h("run", "file-server", "reverse-proxy");
    public static final Set l = AbstractC7835uU1.h("npm", "pnpm", "yarn", "bun");
    public static final Set m = AbstractC7835uU1.h("npx", "bunx", "pnpx");
    public static final Set n = AbstractC7835uU1.h("start", "dev", "serve", "server", "watch", "preview", "develop", "storybook");
    public static final List o = TK.m("dev:", "start:", "serve:", "watch:");
    public static final Set p = AbstractC7835uU1.h("--port", "-p", "--server.port", "--listen", "-l", "-P");
    public static final Set q = AbstractC7835uU1.h("--port", "--server.port");
    public static final Set r = AbstractC7835uU1.h("--bind", "-b", "--host", "-H", "--hostname", "--ip", "--address");
    public static final Set s = AbstractC7835uU1.h("--bind", "-b", "--directory", "-d", "--protocol", "-p");

    public static String b(String str) {
        C8142vi2 c8142vi2;
        String obj = AbstractC1564Pa2.u0(str).toString();
        return (AbstractC2396Xa2.m(obj, "&", false) && (c8142vi2 = (C8142vi2) SK.T(i(obj))) != null && c8142vi2.b) ? AbstractC1564Pa2.u0(AbstractC1564Pa2.B(1, obj)).toString() : str;
    }

    public static C1727Qp1 c(String str) {
        int L = AbstractC1564Pa2.L(str, "://", 0, false, 6);
        if (L > 0) {
            str = str.substring(L + 3);
        }
        String l0 = AbstractC1564Pa2.l0(str, '/', str);
        int P = AbstractC1564Pa2.P(l0, ':', 0, 6);
        if (P < 0 || P == l0.length() - 1) {
            return null;
        }
        String substring = l0.substring(P + 1);
        if (substring.length() > 5) {
            return null;
        }
        for (int i2 = 0; i2 < substring.length(); i2++) {
            if (!Character.isDigit(substring.charAt(i2))) {
                return null;
            }
        }
        int parseInt = Integer.parseInt(substring);
        if (!p(parseInt)) {
            return null;
        }
        String substring2 = l0.substring(0, P);
        if (substring2.length() == 0 || substring2.equals("localhost") || substring2.equals("*") || substring2.equals("[::]") || substring2.equals("[::1]") || d(substring2) || L > 0) {
            return new C1727Qp1(substring2, Integer.valueOf(parseInt));
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (java.lang.Integer.parseInt(r1) > 255) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(String str) {
        List<String> d0 = AbstractC1564Pa2.d0(str, new char[]{'.'}, 0, 6);
        if (d0.size() == 4) {
            if (d0.isEmpty()) {
                return true;
            }
            loop0: for (String str2 : d0) {
                if (str2.length() > 0 && str2.length() <= 3) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= str2.length()) {
                            break;
                        }
                        if (!Character.isDigit(str2.charAt(i2))) {
                            break loop0;
                        }
                        i2++;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static C8642xi2 f(List list, C8392wi2 c8392wi2, C5640li c5640li) {
        int i2;
        Integer num;
        Integer num2;
        Set set = c5640li != null ? p : q;
        String str = c5640li != null ? (String) c5640li.d : null;
        Integer num3 = null;
        Integer num4 = null;
        while (true) {
            if (i2 >= list.size()) {
                break;
            }
            String str2 = (String) list.get(i2);
            int i3 = i2 + 1;
            String str3 = (String) SK.N(i3, list);
            String str4 = str3 != null ? str3 : "";
            int K = AbstractC1564Pa2.K(str2, '=', 0, false, 6);
            boolean z = AbstractC2396Xa2.u(str2, "--", false) && K > 0;
            String substring = z ? str2.substring(0, K) : str2;
            String substring2 = z ? str2.substring(K + 1) : null;
            if (set.contains(substring)) {
                if (substring2 != null) {
                    str4 = substring2;
                }
                C1727Qp1 c2 = c(str4);
                Integer valueOf = c2 != null ? Integer.valueOf(((Number) c2.O).intValue()) : AbstractC2292Wa2.k(10, str4);
                if (valueOf != null && p(valueOf.intValue()) && num3 == null) {
                    if (c2 != null && str == null) {
                        str = (String) c2.N;
                    }
                    num3 = valueOf;
                }
                i2 = substring2 != null ? i2 + 1 : 1;
                i2 = i3;
            } else {
                if (c5640li == null || !r.contains(substring)) {
                    if (c5640li != null && str2.length() > 2 && AbstractC2396Xa2.u(str2, "-p", false)) {
                        String A = AbstractC1564Pa2.A(2, str2);
                        for (int i4 = 0; i4 < A.length(); i4++) {
                            if (Character.isDigit(A.charAt(i4))) {
                            }
                        }
                        Integer k2 = AbstractC2292Wa2.k(10, AbstractC1564Pa2.A(2, str2));
                        if (k2 != null && p(k2.intValue()) && num3 == null) {
                            num3 = k2;
                        }
                    }
                    C1727Qp1 c3 = c(str2);
                    if (c3 != null && num4 == null) {
                        num4 = (Integer) c3.O;
                        if (str == null) {
                            str = (String) c3.N;
                        }
                    }
                } else {
                    if (substring2 != null) {
                        str4 = substring2;
                    }
                    C1727Qp1 c4 = c(str4);
                    if (c4 != null) {
                        if (str == null) {
                            str = (String) c4.N;
                        }
                        if (num4 == null) {
                            num4 = (Integer) c4.O;
                        }
                    } else if (str == null && str4.length() > 0 && !AbstractC2396Xa2.u(str4, "-", false)) {
                        str = str4;
                    }
                    if (substring2 != null) {
                    }
                    i2 = i3;
                }
            }
        }
        if (c5640li != null && (num2 = (Integer) c5640li.c) != null) {
            num3 = num2;
        } else if (num3 == null) {
            num3 = num4 == null ? c8392wi2.b : num4;
        }
        String str5 = "127.0.0.1";
        if (num3 != null) {
            int intValue = num3.intValue();
            if (str == null) {
                str = "";
            }
            if (d(str) && !str.equals("0.0.0.0")) {
                str5 = str;
            }
            return new C8642xi2(str5, intValue, false);
        }
        if (c5640li == null || (num = (Integer) c5640li.b) == null) {
            return null;
        }
        int intValue2 = num.intValue();
        if (str == null) {
            str = "";
        }
        if (d(str) && !str.equals("0.0.0.0")) {
            str5 = str;
        }
        return new C8642xi2(str5, intValue2, true);
    }

    public static final boolean h(List list, String... strArr) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC6140ni.f(strArr, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, UG1] */
    public static ArrayList i(String str) {
        QG1 qg1;
        StringBuilder sb;
        UG1 ug1;
        char c2;
        int i2;
        char c3;
        QG1 qg12;
        String str2 = str;
        char c4 = '\"';
        char c5 = '\'';
        if (AbstractC1564Pa2.x(str2, "<<", false)) {
            StringBuilder sb2 = new StringBuilder();
            int i3 = 6;
            loop0: while (true) {
                String str3 = null;
                for (String str4 : AbstractC1564Pa2.d0(str2, new char[]{'\n'}, 0, 6)) {
                    if (str3 != null) {
                        if (TX2.b(AbstractC1564Pa2.s0(str4).toString(), str3)) {
                            break;
                        }
                    } else {
                        sb2.append(str4);
                        sb2.append('\n');
                        int L = AbstractC1564Pa2.L(str4, "<<", 0, false, i3);
                        if (L >= 0 && !str4.startsWith("<<<", L)) {
                            String x0 = AbstractC1564Pa2.x0(str4.substring(L + 2), '-', ' ', '\t');
                            int length = x0.length();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= length) {
                                    break;
                                }
                                char charAt = x0.charAt(i4);
                                if (!Character.isLetterOrDigit(charAt) && charAt != '_' && charAt != '\'' && charAt != '\"') {
                                    x0 = x0.substring(0, i4);
                                    break;
                                }
                                i4++;
                            }
                            String s2 = AbstractC2396Xa2.s(AbstractC2396Xa2.s(x0, "'", "", false), "\"", "", false);
                            if (s2.length() > 0) {
                                str3 = s2;
                            }
                        }
                        i3 = 6;
                    }
                }
            }
            str2 = sb2.toString();
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        obj.N = new ArrayList();
        ?? obj2 = new Object();
        obj2.N = new ArrayList();
        StringBuilder sb3 = new StringBuilder();
        char c6 = 0;
        int i5 = 0;
        int i6 = 0;
        QG1 qg13 = new Object();
        UG1 ug12 = obj2;
        while (i5 < str2.length()) {
            char charAt2 = str2.charAt(i5);
            int i7 = i5 + 1;
            char charAt3 = i7 < str2.length() ? str2.charAt(i7) : (char) 0;
            char charAt4 = i5 > 0 ? str2.charAt(i5 - 1) : (char) 0;
            if (c6 == c5) {
                if (charAt2 != c5) {
                    sb3.append(charAt2);
                    c2 = c6;
                    qg12 = qg13;
                    i2 = i5;
                    qg1 = qg12;
                    sb = sb3;
                    ug1 = ug12;
                }
                qg1 = qg13;
                sb = sb3;
                ug1 = ug12;
                c6 = 0;
                i5++;
                ug12 = ug1;
                qg13 = qg1;
                sb3 = sb;
                c4 = '\"';
                c5 = '\'';
            } else {
                if (c6 == c4) {
                    if (charAt2 != c4) {
                        if (charAt2 != '\\' || i7 >= str2.length()) {
                            sb3.append(charAt2);
                            c2 = c6;
                            qg12 = qg13;
                            i2 = i5;
                            qg1 = qg12;
                            sb = sb3;
                            ug1 = ug12;
                        } else {
                            sb3.append(charAt3);
                        }
                    }
                    qg1 = qg13;
                    sb = sb3;
                    ug1 = ug12;
                    c6 = 0;
                    i5++;
                    ug12 = ug1;
                    qg13 = qg1;
                    sb3 = sb;
                    c4 = '\"';
                    c5 = '\'';
                } else if (charAt2 != '\\' || i7 >= str2.length()) {
                    if (charAt2 == '\'' || charAt2 == c4) {
                        int i8 = i5;
                        qg1 = qg13;
                        sb = sb3;
                        ug1 = ug12;
                        qg1.N = true;
                        i5 = i8;
                        c6 = charAt2;
                    } else if (charAt2 == '$' && charAt3 == '(') {
                        i6++;
                        sb3.append(charAt2);
                        sb3.append(charAt3);
                        qg13.N = true;
                    } else if (i6 > 0) {
                        if (charAt2 == '(') {
                            i6++;
                        } else if (charAt2 == ')') {
                            i6--;
                        }
                        sb3.append(charAt2);
                        qg1 = qg13;
                        sb = sb3;
                        ug1 = ug12;
                    } else {
                        if (charAt2 == '&' && charAt3 == '&') {
                            c2 = c6;
                            qg1 = qg13;
                            sb = sb3;
                            j(obj, arrayList, ug12, qg13, sb3, false);
                            i5 = i7;
                            ug1 = ug12;
                        } else {
                            c2 = c6;
                            StringBuilder sb4 = sb3;
                            QG1 qg14 = qg13;
                            if (charAt2 == '|' && charAt3 == '|') {
                                j(obj, arrayList, ug12, qg14, sb4, false);
                                i5 = i7;
                                ug1 = ug12;
                                c6 = c2;
                                sb = sb4;
                                qg1 = qg14;
                            } else {
                                sb3 = sb4;
                                QG1 qg15 = qg14;
                                if (charAt2 == '|') {
                                    k(ug12, obj, qg15, sb3);
                                    qg12 = qg15;
                                    if (charAt3 == '&') {
                                        i5 = i7;
                                        qg1 = qg15;
                                        sb = sb3;
                                        ug1 = ug12;
                                    }
                                } else if (charAt2 == ';' || charAt2 == '\n') {
                                    i2 = i5;
                                    qg1 = qg15;
                                    sb = sb3;
                                    ug1 = ug12;
                                    j(obj, arrayList, ug1, qg1, sb, false);
                                } else if (charAt2 == '&' && (charAt3 == '>' || charAt4 == '>' || charAt4 == '<')) {
                                    sb3.append(charAt2);
                                    qg15.N = true;
                                    qg12 = qg15;
                                } else if (charAt2 == '&') {
                                    i2 = i5;
                                    qg1 = qg15;
                                    sb = sb3;
                                    j(obj, arrayList, ug12, qg15, sb3, true);
                                    ug1 = ug12;
                                } else {
                                    i2 = i5;
                                    qg1 = qg15;
                                    sb = sb3;
                                    ug1 = ug12;
                                    if (charAt2 == '(' || charAt2 == ')') {
                                        c3 = '\t';
                                        l(qg1, ug1, sb);
                                    } else {
                                        c3 = '\t';
                                        if (charAt2 == ' ' || charAt2 == '\t' || charAt2 == '\r') {
                                            l(qg1, ug1, sb);
                                        } else {
                                            sb.append(charAt2);
                                            qg1.N = true;
                                        }
                                    }
                                }
                                i2 = i5;
                                qg1 = qg12;
                                sb = sb3;
                                ug1 = ug12;
                            }
                        }
                        c6 = c2;
                    }
                    i5++;
                    ug12 = ug1;
                    qg13 = qg1;
                    sb3 = sb;
                    c4 = '\"';
                    c5 = '\'';
                } else if (charAt3 != '\n') {
                    sb3.append(charAt3);
                    qg13.N = true;
                }
                i5 = i7;
                qg1 = qg13;
                sb = sb3;
                ug1 = ug12;
                i5++;
                ug12 = ug1;
                qg13 = qg1;
                sb3 = sb;
                c4 = '\"';
                c5 = '\'';
            }
            i5 = i2;
            c6 = c2;
            i5++;
            ug12 = ug1;
            qg13 = qg1;
            sb3 = sb;
            c4 = '\"';
            c5 = '\'';
        }
        j(obj, arrayList, ug12, qg13, sb3, false);
        return arrayList;
    }

    public static final void j(UG1 ug1, ArrayList arrayList, UG1 ug12, QG1 qg1, StringBuilder sb, boolean z) {
        k(ug12, ug1, qg1, sb);
        if (!((Collection) ug1.N).isEmpty()) {
            arrayList.add(new C8142vi2((List) ug1.N, z));
        }
        ug1.N = new ArrayList();
    }

    public static final void k(UG1 ug1, UG1 ug12, QG1 qg1, StringBuilder sb) {
        l(qg1, ug1, sb);
        if (!((Collection) ug1.N).isEmpty()) {
            ((ArrayList) ug12.N).add(ug1.N);
        }
        ug1.N = new ArrayList();
    }

    public static final void l(QG1 qg1, UG1 ug1, StringBuilder sb) {
        if (qg1.N) {
            ((ArrayList) ug1.N).add(sb.toString());
        }
        sb.setLength(0);
        qg1.N = false;
    }

    public static C5640li m(Integer num) {
        return new C5640li(2, num, (Integer) null, 12);
    }

    public static /* synthetic */ C5640li n(C9142zi2 c9142zi2) {
        c9142zi2.getClass();
        return m(null);
    }

    public static boolean o(String str, char c2) {
        return str.length() >= 2 && str.charAt(0) == '-' && str.charAt(1) != '-' && !Character.isDigit(str.charAt(1)) && AbstractC1564Pa2.K(str, c2, 0, false, 6) > 0;
    }

    public static boolean p(int i2) {
        return 1 <= i2 && i2 < 65536;
    }

    public static boolean q(List list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (TX2.b(str, "--watch") || TX2.b(str, "--watchAll") || AbstractC2396Xa2.u(str, "--watch=", false)) {
                return true;
            }
        }
        return false;
    }

    public final C8892yi2 a(String str) {
        Iterator it;
        H30 h30;
        C8392wi2 c8392wi2;
        Iterator it2;
        C1727Qp1 c1727Qp1;
        C5640li g2;
        String str2;
        Iterator it3 = i(str).iterator();
        C8892yi2 c8892yi2 = null;
        C8892yi2 c8892yi22 = null;
        C8892yi2 c8892yi23 = null;
        while (it3.hasNext()) {
            C8142vi2 c8142vi2 = (C8142vi2) it3.next();
            H30 h302 = H30.N;
            C8392wi2 c8392wi22 = new C8392wi2();
            C8392wi2 c8392wi23 = new C8392wi2();
            C8392wi2 c8392wi24 = new C8392wi2();
            Iterator it4 = c8142vi2.a.iterator();
            List list = h302;
            C5640li c5640li = null;
            List list2 = null;
            List list3 = null;
            while (it4.hasNext()) {
                List list4 = (List) it4.next();
                boolean z = false;
                Integer num = null;
                while (!list4.isEmpty()) {
                    it = it3;
                    String str3 = (String) list4.get(0);
                    h30 = h302;
                    it2 = it4;
                    int K = AbstractC1564Pa2.K(str3, '=', 0, false, 6);
                    if (!TX2.b(str3, "nohup")) {
                        if (!e.contains(str3)) {
                            if (K <= 0 || Character.isDigit(str3.charAt(0))) {
                                c8392wi2 = c8392wi24;
                            } else {
                                String substring = str3.substring(0, K);
                                c8392wi2 = c8392wi24;
                                int i2 = 0;
                                while (i2 < substring.length()) {
                                    char charAt = substring.charAt(i2);
                                    if (Character.isLetterOrDigit(charAt)) {
                                        str2 = substring;
                                    } else {
                                        str2 = substring;
                                        if (charAt == '_') {
                                        }
                                    }
                                    i2++;
                                    substring = str2;
                                }
                                if (str3.substring(0, K).equals("PORT")) {
                                    Integer k2 = AbstractC2292Wa2.k(10, str3.substring(K + 1));
                                    if (k2 == null || !p(k2.intValue())) {
                                        k2 = null;
                                    }
                                    num = k2;
                                }
                                list4 = SK.F(list4, 1);
                                it3 = it;
                                h302 = h30;
                                it4 = it2;
                                c8392wi24 = c8392wi2;
                            }
                            c1727Qp1 = new C1727Qp1(list4, new C8392wi2(z, num));
                            break;
                        }
                        list4 = SK.F(list4, 1);
                        for (boolean z2 = true; (list4.isEmpty() ^ z2) && AbstractC2396Xa2.u((String) list4.get(0), "-", false); z2 = true) {
                            list4 = SK.F(list4, (TX2.b(list4.get(0), "-n") || TX2.b(list4.get(0), "-u") || TX2.b(list4.get(0), "-c")) ? 2 : 1);
                        }
                    } else {
                        list4 = SK.F(list4, 1);
                        z = true;
                    }
                    it3 = it;
                    h302 = h30;
                    it4 = it2;
                }
                it = it3;
                h30 = h302;
                c8392wi2 = c8392wi24;
                it2 = it4;
                c1727Qp1 = new C1727Qp1(list4, new C8392wi2(z, num));
                List list5 = (List) c1727Qp1.N;
                C8392wi2 c8392wi25 = (C8392wi2) c1727Qp1.O;
                if (list5.isEmpty()) {
                    it3 = it;
                    h302 = h30;
                    it4 = it2;
                    c8392wi24 = c8392wi2;
                } else {
                    if (list3 == null) {
                        list3 = list5;
                        c8392wi24 = c8392wi25;
                    } else {
                        c8392wi24 = c8392wi2;
                    }
                    if (c8392wi25.a && list2 == null) {
                        list2 = list5;
                        c8392wi23 = c8392wi25;
                    }
                    if (c5640li == null && (g2 = g(0, list5)) != null) {
                        list = list5;
                        c8392wi22 = c8392wi25;
                        c5640li = g2;
                    }
                    it3 = it;
                    h302 = h30;
                    it4 = it2;
                }
            }
            Iterator it5 = it3;
            H30 h303 = h302;
            C8392wi2 c8392wi26 = c8392wi24;
            if (c5640li != null) {
                if (c8892yi2 == null) {
                    c8892yi2 = new C8892yi2(c5640li.a, f(list, c8392wi22, c5640li));
                }
            } else if (list2 != null) {
                if (c8892yi22 == null) {
                    c8892yi22 = new C8892yi2(5, f(list2, c8392wi23, null));
                }
            } else if (c8142vi2.b && c8892yi23 == null) {
                if (list3 == null) {
                    list3 = h303;
                }
                c8892yi23 = new C8892yi2(6, f(list3, c8392wi26, null));
            }
            it3 = it5;
        }
        return c8892yi2 == null ? c8892yi22 == null ? c8892yi23 == null ? b : c8892yi23 : c8892yi22 : c8892yi2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0085, code lost:
    
        if (r1.equals("run") != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008d, code lost:
    
        if (r1.equals("run-script") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a8, code lost:
    
        if (defpackage.C9142zi2.n.contains(r1) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00aa, code lost:
    
        r10 = defpackage.C9142zi2.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
    
        if ((r10 instanceof java.util.Collection) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b4, code lost:
    
        if (r10.isEmpty() == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ce, code lost:
    
        if (r11 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d2, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b7, code lost:
    
        r10 = r10.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bf, code lost:
    
        if (r10.hasNext() == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00cb, code lost:
    
        if (defpackage.AbstractC2396Xa2.u(r1, (java.lang.String) r10.next(), false) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d7, code lost:
    
        return m(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x008f, code lost:
    
        r10 = (java.lang.String) defpackage.SK.N(1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0095, code lost:
    
        if (r10 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0097, code lost:
    
        r1 = r10.toLowerCase(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x009e, code lost:
    
        if (r1 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00a0, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x009d, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5640li e(int i2, String str, List list) {
        String str2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC2396Xa2.u((String) obj, "-", false)) {
                arrayList.add(obj);
            }
        }
        boolean z = str.equals("bun") && (list.contains("--watch") || list.contains("--hot"));
        String str3 = (String) SK.M(arrayList);
        C5640li c5640li = c;
        if (str3 == null) {
            if (z) {
                return c5640li;
            }
            return null;
        }
        if ((r7 = (r1 = str3.toLowerCase((r6 = Locale.ROOT))).hashCode()) != 120) {
            str2 = (String) SK.N(1, arrayList);
            if (str2 != null) {
                return null;
            }
            int indexOf = list.indexOf(str2);
            return g(i2 + 1, indexOf < 0 ? H30.N : SK.F(list, indexOf));
        }
        str2 = (String) SK.N(1, arrayList);
        if (str2 != null) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x03ac, code lost:
    
        if (q(r7) != false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x045e, code lost:
    
        if (r2 != false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x047e, code lost:
    
        if (h(r7, "-f", "--follow") != false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x049a, code lost:
    
        if (h(r7, "-d", "-t", "-c", "-g") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x04b4, code lost:
    
        if (h(r7, "-d", "-t", "-c", "-g") == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x04cc, code lost:
    
        if (h(r7, r23, "--monitor") != false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0548, code lost:
    
        if (defpackage.TX2.b(r8, "inf") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x05a1, code lost:
    
        if (r1 != false) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x05b2, code lost:
    
        if (defpackage.TX2.b(r8, "false") != false) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x08cd, code lost:
    
        if (defpackage.TX2.b(r8, "watch") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x092d, code lost:
    
        if (r3.equals("notebook") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:590:?, code lost:
    
        return m(8888);
     */
    /* JADX WARN: Code restructure failed: missing block: B:592:0x0937, code lost:
    
        if (r3.equals("hypercorn") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:594:?, code lost:
    
        return m(8000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x0941, code lost:
    
        if (r3.equals("jupyterlab") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x094b, code lost:
    
        if (r3.equals("http.server") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:599:0x0963, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:601:0x096a, code lost:
    
        if (r4 >= r1.size()) goto L694;
     */
    /* JADX WARN: Code restructure failed: missing block: B:602:0x096c, code lost:
    
        r5 = (java.lang.String) r1.get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:603:0x0978, code lost:
    
        if (defpackage.C9142zi2.s.contains(r5) == false) goto L693;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x0981, code lost:
    
        if (r5.length() <= 0) goto L568;
     */
    /* JADX WARN: Code restructure failed: missing block: B:608:0x0988, code lost:
    
        if (r5.length() > 5) goto L568;
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x098a, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:611:0x098f, code lost:
    
        if (r6 >= r5.length()) goto L695;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x0999, code lost:
    
        if (java.lang.Character.isDigit(r5.charAt(r6)) != false) goto L564;
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x099c, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:617:0x099f, code lost:
    
        r1 = java.lang.Integer.parseInt(r5);
        r4 = java.lang.Integer.valueOf(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:618:0x09ab, code lost:
    
        if (p(r1) == false) goto L569;
     */
    /* JADX WARN: Code restructure failed: missing block: B:619:0x09b1, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x09b2, code lost:
    
        r3 = new defpackage.C5640li(2, (java.lang.Integer) 8000, r4, 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:621:0x09ae, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:625:0x097a, code lost:
    
        r4 = r4 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:629:0x0955, code lost:
    
        if (r3.equals("waitress") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:631:?, code lost:
    
        return m(8080);
     */
    /* JADX WARN: Code restructure failed: missing block: B:633:0x095f, code lost:
    
        if (r3.equals("SimpleHTTPServer") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:641:0x09d8, code lost:
    
        if (r3.equals("uvicorn") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:649:0x09fa, code lost:
    
        if (r3.equals("aiohttp.web") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:661:0x0a35, code lost:
    
        if (r3.equals("gunicorn") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:663:0x0a3c, code lost:
    
        if (r3.equals("jupyter") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:665:0x0a4f, code lost:
    
        if (r3.equals("daphne") == false) goto L57;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:586:0x0922. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5640li g(int i2, List list) {
        String str;
        boolean m2;
        Integer k2;
        C5640li c5640li;
        boolean u;
        String str2;
        boolean u2;
        boolean u3;
        Integer num;
        Object obj;
        boolean x;
        boolean x2;
        String str3;
        if (list.isEmpty() || i2 > 3) {
            return null;
        }
        String str4 = (String) list.get(0);
        String lowerCase = AbstractC1564Pa2.j0(str4, '/', str4).toLowerCase(Locale.ROOT);
        List<String> F = SK.F(list, 1);
        if (!F.isEmpty()) {
            for (String str5 : F) {
                if (TX2.b(str5, "--help") || TX2.b(str5, "--version")) {
                    return null;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : F) {
            if (!AbstractC2396Xa2.u((String) obj2, "-", false)) {
                arrayList.add(obj2);
            }
        }
        String str6 = (String) SK.M(arrayList);
        String lowerCase2 = str6 != null ? str6.toLowerCase(Locale.ROOT) : null;
        if (lowerCase2 == null) {
            lowerCase2 = "";
        }
        if (lowerCase.equals("timeout")) {
            return null;
        }
        boolean equals = lowerCase.equals("python");
        C9142zi2 c9142zi2 = a;
        String str7 = "-";
        if (!equals && !lowerCase.equals("py")) {
            int i3 = 0;
            if (AbstractC2396Xa2.u(lowerCase, "python", false)) {
                String A = AbstractC1564Pa2.A(6, lowerCase);
                str2 = "-m";
                while (i3 < A.length()) {
                    char charAt = A.charAt(i3);
                    if (Character.isDigit(charAt)) {
                        str3 = A;
                    } else {
                        str3 = A;
                        if (charAt == '.') {
                        }
                    }
                    i3++;
                    A = str3;
                }
                str = str2;
            } else {
                str2 = "-m";
            }
            if (!lowerCase.equals("flask")) {
                if (f.contains(lowerCase)) {
                    return m(8000);
                }
                if (lowerCase.equals("waitress-serve")) {
                    return m(8080);
                }
                if (lowerCase.equals("streamlit")) {
                    if (lowerCase2.equals("run")) {
                        return m(8501);
                    }
                } else if (!lowerCase.equals("jupyter")) {
                    if (lowerCase.equals("jupyter-lab") || lowerCase.equals("jupyter-notebook")) {
                        return m(8888);
                    }
                    if (lowerCase.equals("mkdocs")) {
                        if (lowerCase2.equals("serve")) {
                            return m(8000);
                        }
                    } else if (lowerCase.equals("php")) {
                        if (h(F, "-S")) {
                            return m(null);
                        }
                    } else if (lowerCase.equals("ruby")) {
                        if (F.contains("httpd")) {
                            return m(8080);
                        }
                    } else if (lowerCase.equals("rails")) {
                        if (lowerCase2.equals("s") || lowerCase2.equals("server")) {
                            return m(3000);
                        }
                    } else if (lowerCase.equals("jekyll")) {
                        if (h.contains(lowerCase2)) {
                            return m(4000);
                        }
                    } else if (!lowerCase.equals("hugo")) {
                        if (l.contains(lowerCase)) {
                            return e(i2, lowerCase, F);
                        }
                        if (m.contains(lowerCase)) {
                            String str8 = (String) SK.M(arrayList);
                            if (str8 != null) {
                                int indexOf = F.indexOf(str8);
                                return c9142zi2.g(i2 + 1, indexOf < 0 ? H30.N : SK.F(F, indexOf));
                            }
                        } else {
                            boolean equals2 = lowerCase.equals("node");
                            C5640li c5640li2 = c;
                            if (equals2 || lowerCase.equals("deno") || lowerCase.equals("tsx") || lowerCase.equals("ts-node")) {
                                if (!q(F)) {
                                    if (TX2.b(lowerCase, "tsx")) {
                                    }
                                }
                                return c5640li2;
                            }
                            if (lowerCase.equals("vite")) {
                                int hashCode = lowerCase2.hashCode();
                                if (hashCode != -318184504) {
                                    if (hashCode == -79080739) {
                                    }
                                } else if (lowerCase2.equals("preview")) {
                                    return m(4173);
                                }
                                return m(5173);
                            }
                            if (lowerCase.equals("next")) {
                                if (lowerCase2.equals("dev") || lowerCase2.equals("start")) {
                                    return m(3000);
                                }
                            } else if (lowerCase.equals("nuxt") || lowerCase.equals("nuxi")) {
                                if (i.contains(lowerCase2)) {
                                    return m(3000);
                                }
                            } else if (lowerCase.equals("astro")) {
                                if (lowerCase2.equals("dev") || lowerCase2.equals("preview")) {
                                    return m(4321);
                                }
                            } else if (lowerCase.equals("ng")) {
                                if (lowerCase2.equals("serve")) {
                                    return m(4200);
                                }
                            } else if (lowerCase.equals("expo")) {
                                if (lowerCase2.equals("start")) {
                                    return m(8081);
                                }
                            } else if (lowerCase.equals("react-scripts")) {
                                if (lowerCase2.equals("start")) {
                                    return m(3000);
                                }
                            } else if (!lowerCase.equals("vue-cli-service")) {
                                if (lowerCase.equals("webpack-dev-server")) {
                                    return m(8080);
                                }
                                if (lowerCase.equals("webpack")) {
                                    if (lowerCase2.equals("serve")) {
                                        return m(8080);
                                    }
                                } else if (!lowerCase.equals("gatsby")) {
                                    if (lowerCase.equals("http-server") || lowerCase.equals("live-server")) {
                                        return m(8080);
                                    }
                                    if (lowerCase.equals("serve") || lowerCase.equals("json-server")) {
                                        return m(3000);
                                    }
                                    if (lowerCase.equals("nodemon") || lowerCase.equals("pm2-runtime") || lowerCase.equals("browser-sync")) {
                                        return n(this);
                                    }
                                    if (!lowerCase.equals("tail")) {
                                        if (!lowerCase.equals("watch")) {
                                            if (!lowerCase.equals("journalctl")) {
                                                if (!lowerCase.equals("logcat")) {
                                                    if (lowerCase.equals("adb")) {
                                                        if (lowerCase2.equals("logcat")) {
                                                        }
                                                    } else if (!TX2.b(lowerCase, "inotifywait")) {
                                                        if (!TX2.b(lowerCase, "fswatch") && !TX2.b(lowerCase, "entr")) {
                                                            if (TX2.b(lowerCase, "ping") || TX2.b(lowerCase, "ping6")) {
                                                                if (!F.isEmpty()) {
                                                                    for (String str9 : F) {
                                                                        u2 = AbstractC2396Xa2.u(str9, "-c", false);
                                                                        if (!u2) {
                                                                            u3 = AbstractC2396Xa2.u(str9, "-w", false);
                                                                            if (u3) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else if (TX2.b(lowerCase, "top")) {
                                                                if (!F.isEmpty()) {
                                                                    Iterator it = F.iterator();
                                                                    while (it.hasNext()) {
                                                                        if (o((String) it.next(), 'n')) {
                                                                        }
                                                                    }
                                                                }
                                                            } else if (!TX2.b(lowerCase, "htop") && !TX2.b(lowerCase, "btop")) {
                                                                boolean b2 = TX2.b(lowerCase, "sleep");
                                                                C5640li c5640li3 = d;
                                                                if (b2) {
                                                                    if (!TX2.b(lowerCase2, "infinity")) {
                                                                    }
                                                                    return c5640li3;
                                                                }
                                                                if (TX2.b(lowerCase, "while")) {
                                                                    boolean z = false;
                                                                    String str10 = (String) SK.N(0, F);
                                                                    if (str10 == null) {
                                                                        str10 = "";
                                                                    }
                                                                    String str11 = (String) SK.N(1, F);
                                                                    String str12 = str11 != null ? str11 : "";
                                                                    if (str10.equals("true") || str10.equals(":") || str10.equals("1") || str10.equals("sleep") || (str10.equals("[") && (str12.equals("1") || str12.equals("true")))) {
                                                                        z = true;
                                                                    }
                                                                } else if (!TX2.b(lowerCase, "until")) {
                                                                    if (TX2.b(lowerCase, "ngrok")) {
                                                                        if (j.contains(lowerCase2)) {
                                                                            return m(null);
                                                                        }
                                                                    } else if (TX2.b(lowerCase, "cloudflared")) {
                                                                        if (TX2.b(lowerCase2, "tunnel")) {
                                                                            return n(this);
                                                                        }
                                                                    } else if (!TX2.b(lowerCase, "sshd")) {
                                                                        if (TX2.b(lowerCase, "nc") || TX2.b(lowerCase, "ncat") || TX2.b(lowerCase, "netcat")) {
                                                                            if (!h(F, "--listen")) {
                                                                                if (!F.isEmpty()) {
                                                                                    Iterator it2 = F.iterator();
                                                                                    while (it2.hasNext()) {
                                                                                        if (o((String) it2.next(), 'l')) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            ListIterator listIterator = F.listIterator(F.size());
                                                                            loop8: while (true) {
                                                                                num = null;
                                                                                if (!listIterator.hasPrevious()) {
                                                                                    obj = null;
                                                                                    break;
                                                                                }
                                                                                obj = listIterator.previous();
                                                                                String str13 = (String) obj;
                                                                                if (str13.length() > 0 && str13.length() <= 5) {
                                                                                    for (int i4 = 0; i4 < str13.length(); i4++) {
                                                                                        if (!Character.isDigit(str13.charAt(i4))) {
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    break loop8;
                                                                                }
                                                                            }
                                                                            String str14 = (String) obj;
                                                                            if (str14 != null) {
                                                                                int parseInt = Integer.parseInt(str14);
                                                                                Integer valueOf = Integer.valueOf(parseInt);
                                                                                if (p(parseInt)) {
                                                                                    num = valueOf;
                                                                                }
                                                                            }
                                                                            c5640li = new C5640li(2, (Integer) null, num, 10);
                                                                            return c5640li;
                                                                        }
                                                                        if (!TX2.b(lowerCase, "socat")) {
                                                                            if (TX2.b(lowerCase, "busybox")) {
                                                                                return g(i2 + 1, F);
                                                                            }
                                                                            if (TX2.b(lowerCase, "httpd")) {
                                                                                if (h(F, "-f")) {
                                                                                    return n(this);
                                                                                }
                                                                            } else if (TX2.b(lowerCase, "caddy")) {
                                                                                if (k.contains(lowerCase2)) {
                                                                                    return n(this);
                                                                                }
                                                                            } else if (TX2.b(lowerCase, "nginx")) {
                                                                                if (!F.isEmpty()) {
                                                                                    Iterator it3 = F.iterator();
                                                                                    while (it3.hasNext()) {
                                                                                        x2 = AbstractC1564Pa2.x((String) it3.next(), "daemon off", false);
                                                                                        if (x2) {
                                                                                            return n(this);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else if (TX2.b(lowerCase, "redis-server")) {
                                                                                x = AbstractC1564Pa2.x(SK.R(F, " ", null, null, null, 62), "daemonize yes", false);
                                                                                if (!x) {
                                                                                    return m(6379);
                                                                                }
                                                                            } else if (!TX2.b(lowerCase, "mongod")) {
                                                                                if (TX2.b(lowerCase, "mysqld") || TX2.b(lowerCase, "mariadbd") || TX2.b(lowerCase, "mysqld_safe")) {
                                                                                    return m(3306);
                                                                                }
                                                                                if (TX2.b(lowerCase, "postgres")) {
                                                                                    return m(5432);
                                                                                }
                                                                                if (!TX2.b(lowerCase, "ollama")) {
                                                                                    if (TX2.b(lowerCase, "code-server")) {
                                                                                        return m(8080);
                                                                                    }
                                                                                    if (TX2.b(lowerCase, "ttyd")) {
                                                                                        return m(7681);
                                                                                    }
                                                                                    if (TX2.b(lowerCase, "hermes")) {
                                                                                        if (TX2.b(lowerCase2, "gateway")) {
                                                                                            return n(this);
                                                                                        }
                                                                                    } else if (!TX2.b(lowerCase, "openclaw")) {
                                                                                        if (TX2.b(lowerCase, "mitmproxy") || TX2.b(lowerCase, "mitmweb") || TX2.b(lowerCase, "mitmdump")) {
                                                                                            return m(8080);
                                                                                        }
                                                                                        if (!TX2.b(lowerCase, "cargo")) {
                                                                                        }
                                                                                    } else if (TX2.b(lowerCase2, "gateway")) {
                                                                                        return m(18789);
                                                                                    }
                                                                                } else if (TX2.b(lowerCase2, "serve")) {
                                                                                    return m(11434);
                                                                                }
                                                                            } else if (!h(F, "--fork")) {
                                                                                return m(27017);
                                                                            }
                                                                        } else if (!F.isEmpty()) {
                                                                            Iterator it4 = F.iterator();
                                                                            while (it4.hasNext()) {
                                                                                if (AbstractC1564Pa2.x((String) it4.next(), "LISTEN", true)) {
                                                                                    return n(this);
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (h(F, "-D")) {
                                                                        return m(8022);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return c5640li2;
                                    }
                                    boolean z2 = false;
                                    if (!F.isEmpty()) {
                                        for (String str15 : F) {
                                            if (TX2.b(str15, "--follow") || AbstractC2396Xa2.u(str15, "--follow=", false) || (str15.length() >= 2 && str15.charAt(0) == '-' && str15.charAt(1) != '-' && (AbstractC1564Pa2.y(str15, 'f') || AbstractC1564Pa2.y(str15, 'F')))) {
                                                z2 = true;
                                                break;
                                            }
                                        }
                                    }
                                } else if (lowerCase2.equals("develop")) {
                                    return m(8000);
                                }
                            } else if (lowerCase2.equals("serve")) {
                                return m(8080);
                            }
                        }
                    } else if (lowerCase2.equals("server") || lowerCase2.equals("serve")) {
                        return m(1313);
                    }
                } else if (g.contains(lowerCase2)) {
                    return m(8888);
                }
            } else if (arrayList.contains("run")) {
                return m(5000);
            }
            return null;
        }
        str = "-m";
        int indexOf2 = F.indexOf(str);
        if (indexOf2 >= 0) {
            String str16 = (String) SK.N(indexOf2 + 1, F);
            if (str16 == null) {
                str16 = "";
            }
            List F2 = SK.F(F, indexOf2 + 2);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : F2) {
                String str17 = str7;
                u = AbstractC2396Xa2.u((String) obj3, str17, false);
                if (!u) {
                    arrayList2.add(obj3);
                }
                str7 = str17;
            }
            switch (str16.hashCode()) {
                case -1339030612:
                    break;
                case -1252093171:
                    break;
                case -1166177711:
                    break;
                case -1072484135:
                    if (str16.equals("mkdocs") && arrayList2.contains("serve")) {
                        return m(8000);
                    }
                    break;
                case -681186854:
                    if (str16.equals("pyftpdlib")) {
                        return m(2121);
                    }
                    break;
                case -562857163:
                    break;
                case -315612393:
                    if (str16.equals("streamlit") && arrayList2.contains("run")) {
                        return m(8501);
                    }
                    break;
                case -57982576:
                    break;
                case 97513459:
                    if (str16.equals("flask") && arrayList2.contains("run")) {
                        return m(5000);
                    }
                    break;
                case 193991997:
                    break;
                case 246229704:
                    break;
                case 454468457:
                    break;
                case 683415392:
                    break;
                case 751032340:
                    break;
                case 1581556187:
                    break;
            }
        } else {
            int indexOf3 = F.indexOf("runserver");
            if (indexOf3 >= 0 && !F.isEmpty()) {
                Iterator it5 = F.iterator();
                while (it5.hasNext()) {
                    m2 = AbstractC2396Xa2.m((String) it5.next(), "manage.py", false);
                    if (m2) {
                        String str18 = (String) SK.N(indexOf3 + 1, F);
                        String str19 = str18 == null ? "" : str18;
                        C1727Qp1 c2 = c(str19);
                        if (c2 != null) {
                            k2 = Integer.valueOf(((Number) c2.O).intValue());
                        } else {
                            k2 = AbstractC2292Wa2.k(10, str19);
                            if (k2 == null || !p(k2.intValue())) {
                                k2 = null;
                            }
                        }
                        c5640li = new C5640li(2, (Integer) 8000, k2, c2 != null ? (String) c2.N : null);
                        return c5640li;
                    }
                }
            }
        }
        return null;
    }
}
