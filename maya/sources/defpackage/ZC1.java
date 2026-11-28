package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ZC1 {
    public static final List a;
    public static final Set b;
    public static final Set c;
    public static final Set d;

    static {
        List m = TK.m(new C1727Qp1("name", "Name"), new C1727Qp1("phone", "Phone"), new C1727Qp1("email", "Email"), new C1727Qp1("dob", "Birthday"), new C1727Qp1("gender", "Gender"), new C1727Qp1("city", "City"), new C1727Qp1("address", "Address"), new C1727Qp1("education", "Education"), new C1727Qp1("current_company", "Current company"), new C1727Qp1("current_role", "Current role"), new C1727Qp1("total_experience", "Total experience"), new C1727Qp1("work_history", "Work history"), new C1727Qp1("skills", "Skills"), new C1727Qp1("certifications", "Certifications"), new C1727Qp1("projects", "Projects"), new C1727Qp1("current_salary", "Current salary"), new C1727Qp1("expected_salary", "Expected salary"), new C1727Qp1("notice_period", "Notice period"), new C1727Qp1("languages", "Languages"), new C1727Qp1("family", "Family"), new C1727Qp1("preferences", "Preferences"), new C1727Qp1("linkedin", "LinkedIn"), new C1727Qp1("website", "Website"), new C1727Qp1("aadhaar", "Aadhaar"), new C1727Qp1("pan", "PAN"), new C1727Qp1("bank_account", "Bank account"), new C1727Qp1("passport", "Passport"));
        a = m;
        ArrayList arrayList = new ArrayList(UK.t(m, 10));
        Iterator it = m.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((C1727Qp1) it.next()).N);
        }
        b = SK.t0(arrayList);
        c = AbstractC7835uU1.h("aadhaar", "pan", "bank_account", "passport");
        d = AbstractC7835uU1.h("phone", "address", "current_salary", "expected_salary");
    }

    public static String a(String str) {
        Object obj;
        String str2;
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((C1727Qp1) obj).N, str)) {
                break;
            }
        }
        C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
        return (c1727Qp1 == null || (str2 = (String) c1727Qp1.O) == null) ? str : str2;
    }

    public static Set b(UC1 uc1) {
        String str;
        VC1 vc1 = (VC1) uc1.a.get("name");
        if (vc1 == null || (str = vc1.b) == null) {
            return M30.N;
        }
        C6534pH1 c6534pH1 = C0773Hk2.a;
        ArrayList h = C0773Hk2.h(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = h.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((String) next).length() >= 3) {
                arrayList.add(next);
            }
        }
        return SK.t0(arrayList);
    }

    public static String c(UC1 uc1, int i) {
        Map map = uc1.a;
        if (map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (C1727Qp1 c1727Qp1 : a) {
            String str = (String) c1727Qp1.N;
            String str2 = (String) c1727Qp1.O;
            VC1 vc1 = (VC1) map.get(str);
            if (vc1 != null) {
                boolean contains = c.contains(str);
                String str3 = vc1.b;
                if (contains) {
                    StringBuilder sb2 = new StringBuilder();
                    int length = str3.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        char charAt = str3.charAt(i2);
                        if (Character.isLetterOrDigit(charAt)) {
                            sb2.append(charAt);
                        }
                    }
                    String q0 = AbstractC1564Pa2.q0(4, sb2.toString());
                    str3 = q0.length() == 0 ? "saved" : "saved, ends ".concat(q0);
                }
                String j = AbstractC3830eU.j(str2, ": ", str3);
                if (j.length() + sb.length() + 1 > i) {
                    break;
                }
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(j);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00da, code lost:
    
        if (r7.equalsIgnoreCase(r11.toString()) != false) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PT2 d(UC1 uc1, String str, String str2, String str3, String str4, long j, boolean z) {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        if (!b.contains(str)) {
            return new XC1("unknown field");
        }
        String p0 = AbstractC1564Pa2.p0(600, AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(str2).replaceAll(" ")).toString(), ',', ';', '.', '-', ':')).toString());
        if (p0.length() == 0) {
            return new XC1("empty value");
        }
        Set set = c;
        if (set.contains(str) && !z) {
            return new XC1("sensitive number: kept only when the user asks for it");
        }
        if (!set.contains(str) && !d.contains(str) && S71.a(p0)) {
            return new XC1("looks like a secret");
        }
        Map map = uc1.a;
        VC1 vc1 = (VC1) map.get(str);
        if (vc1 != null) {
            String str5 = vc1.b;
            if (!AbstractC2396Xa2.o(str5, p0)) {
                StringBuilder sb = new StringBuilder();
                int length = str5.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str5.charAt(i);
                    if (Character.isLetterOrDigit(charAt)) {
                        sb.append(charAt);
                    }
                }
                String sb2 = sb.toString();
                StringBuilder sb3 = new StringBuilder();
                int length2 = p0.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    char charAt2 = p0.charAt(i2);
                    if (Character.isLetterOrDigit(charAt2)) {
                        sb3.append(charAt2);
                    }
                }
            }
            VC1 a2 = VC1.a(vc1, Math.max(vc1.e, j), null, 47);
            if (map.isEmpty()) {
                linkedHashMap2 = Collections.singletonMap(str, a2);
            } else {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(map);
                linkedHashMap3.put(str, a2);
                linkedHashMap2 = linkedHashMap3;
            }
            return new YC1(new UC1(linkedHashMap2), !a2.equals(vc1));
        }
        if (vc1 != null && TX2.b(vc1.c, "said")) {
            if (str3.equals("document") && vc1.e > j) {
                return new YC1(uc1, false);
            }
        }
        VC1 vc12 = new VC1(str, p0, str3, str4, j, vc1 == null ? H30.N : SK.l0(SK.d0(vc1.f, Collections.singletonList(new WC1(vc1.b, vc1.c, vc1.e))), 5));
        if (map.isEmpty()) {
            linkedHashMap = Collections.singletonMap(str, vc12);
        } else {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(map);
            linkedHashMap4.put(str, vc12);
            linkedHashMap = linkedHashMap4;
        }
        return new YC1(new UC1(linkedHashMap), true);
    }
}
