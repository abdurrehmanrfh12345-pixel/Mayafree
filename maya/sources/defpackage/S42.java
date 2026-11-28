package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class S42 {
    public static final List a = TK.m("laal", "hari", "peeli", "neeli");

    public static String a(int i) {
        Object j;
        if (i >= 0) {
            List list = a;
            if (i <= TK.l(list)) {
                j = list.get(i);
                return (String) j;
            }
        }
        j = AbstractC4244g8.j("goti ", i + 1);
        return (String) j;
    }

    public static String b(ArrayList arrayList, C3857ea2 c3857ea2, List list) {
        StringBuilder sb = new StringBuilder("[SAANP SEEDHI]");
        sb.append(" Jab tum baat kar rahe the, " + arrayList.size() + " chaalein hui: ");
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            sb.append(i2 + ") ");
            sb.append((String) next);
            sb.append(". ");
            i = i2;
        }
        boolean z = c3857ea2.i;
        sb.append(z ? c(c3857ea2.a, list) : g(c3857ea2, list));
        sb.append(' ');
        sb.append(l(c3857ea2.j, list));
        sb.append(' ');
        sb.append(z ? "Jeet ya haar pe dil se ek-do line bolo, aur poochho ek game aur?" : "Ek-do line me game ka haal bolo, sabse mazedaar baat pe; har chaal dohrana nahi. Koi number khud mat banana.");
        return sb.toString();
    }

    public static String c(int i, List list) {
        String m;
        String str;
        C5824mR1 c5824mR1 = (C5824mR1) SK.N(i, list);
        int i2 = c5824mR1 != null ? c5824mR1.a : 0;
        int i3 = i2 == 0 ? -1 : R42.a[AbstractC8195vw.C(i2)];
        if (i3 == -1) {
            return "GAME KHATAM.";
        }
        if (i3 == 1) {
            return "GAME KHATAM: Boss 100 pe pahunche aur JEET gaye!";
        }
        if (i3 == 2) {
            m = m(i, list);
            str = " 100 pe pahunchi, TUM jeet gayi.";
        } else {
            if (i3 != 3) {
                throw new RuntimeException();
            }
            m = m(i, list);
            str = " 100 pe pahunche aur jeet gaye.";
        }
        return AbstractC1815Rl1.g("GAME KHATAM: ", m, str);
    }

    public static String d(C3857ea2 c3857ea2, A42 a42, List list, boolean z) {
        ArrayList b = YZ2.b(c3857ea2, a42);
        StringBuilder sb = new StringBuilder("[SAANP SEEDHI] ");
        sb.append(k(c3857ea2, list, z));
        sb.append(". ");
        String e = e(b, c3857ea2, list);
        if (e.length() <= 0) {
            e = null;
        }
        if (e != null) {
            sb.append(e);
            sb.append(' ');
        }
        boolean z2 = c3857ea2.i;
        if (z2) {
            sb.append(c(c3857ea2.a, list));
            sb.append(' ');
        } else {
            sb.append(g(c3857ea2, list));
            sb.append(' ');
        }
        sb.append(l(c3857ea2.j, list));
        sb.append(' ');
        sb.append(z2 ? "Jeet ya haar pe dil se ek-do line bolo, aur poochho ek game aur?" : "Ek chhoti mazedaar line bolo jaise dost game me bolte hain (saanp pe mazaak, seedhi pe khushi, 100 ke paas wali tension); har chaal pe lambi commentary nahi. Koi number ya ghar khud mat banana.");
        return sb.toString();
    }

    public static String e(ArrayList arrayList, C3857ea2 c3857ea2, List list) {
        String m = m(c3857ea2.a, list);
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.contains(EnumC1255Mb1.O)) {
            arrayList2.add("bahut bada saanp tha");
        }
        if (arrayList.contains(EnumC1255Mb1.Q)) {
            arrayList2.add("bahut lambi seedhi thi");
        }
        if (arrayList.contains(EnumC1255Mb1.U)) {
            arrayList2.add(m + " ab 100 ke bilkul paas (" + (100 - c3857ea2.e) + " ghar baaki)");
        }
        if (arrayList.contains(EnumC1255Mb1.V)) {
            arrayList2.add(m + " ab sabse aage");
        }
        if (arrayList.contains(EnumC1255Mb1.W)) {
            arrayList2.add(m + " ab sabse aage nahi rahe");
        }
        return arrayList2.isEmpty() ? "" : AbstractC1815Rl1.g("Khaas: ", SK.R(arrayList2, "; ", null, null, null, 62), ".");
    }

    public static String f(C3857ea2 c3857ea2) {
        String h;
        String str;
        String str2;
        int i = c3857ea2.c;
        int i2 = c3857ea2.g;
        if (i2 == 3) {
            h = h(i);
            str = "lagatar teesra 6: niyam se ye chaal bekaar, goti ";
            str2 = " pe hi rahi aur baari khatam";
        } else {
            if (i2 != 2) {
                int i3 = c3857ea2.d;
                int i4 = c3857ea2.e;
                int i5 = c3857ea2.f;
                if (i5 == 2) {
                    return i(i) + " " + i3 + " pe aaye, SEEDHI mili, chadh ke " + i4 + " pe pahunche (+" + (i4 - i3) + ")";
                }
                if (i5 != 3) {
                    return IB0.g(i4, i(i), " ", " pe");
                }
                return i(i) + " " + i3 + " pe aaye, SAANP ne kaat liya, " + i4 + " pe gire (-" + (i3 - i4) + ")";
            }
            h = h(i);
            str = "par 100 se aage nikal jaata, isliye goti ";
            str2 = " pe hi ruki (theek 100 chahiye)";
        }
        return AbstractC1815Rl1.g(str, h, str2);
    }

    public static String g(C3857ea2 c3857ea2, List list) {
        String m;
        String str;
        String str2 = "";
        if (c3857ea2.i) {
            return "";
        }
        int i = c3857ea2.j.c;
        C5824mR1 c5824mR1 = (C5824mR1) SK.N(i, list);
        int i2 = c5824mR1 != null ? c5824mR1.a : 0;
        int i3 = i2 == 0 ? -1 : R42.a[AbstractC8195vw.C(i2)];
        if (i3 != -1) {
            if (i3 != 1) {
                if (i3 == 2) {
                    m = m(i, list);
                    str = " ki baari: app khud phenkega, tum mat bolna ki kya aayega.";
                } else {
                    if (i3 != 3) {
                        throw new RuntimeException();
                    }
                    m = m(i, list);
                    str = " ki baari (apne phone pe phenkenge).";
                }
                str2 = AbstractC1815Rl1.g("Ab ", m, str);
            } else {
                str2 = "Ab Boss ki baari (dice wo phenkenge, ya bolein to tum unki jagah).";
            }
        }
        return c3857ea2.h ? AbstractC3830eU.k("6 aaya, isliye phir se ", m(i, list), " ki baari. ", str2) : str2;
    }

    public static String h(int i) {
        return i == 0 ? "(abhi board pe nahi)" : AbstractC4244g8.j("ghar ", i);
    }

    public static String i(int i) {
        return i == 0 ? "board pe utre," : AbstractC8195vw.f(i, " se");
    }

    public static String j(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return "dost";
        }
        List d0 = AbstractC1564Pa2.d0(obj.toLowerCase(Locale.ROOT), new char[]{' ', '-', '_', '.', ','}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : d0) {
            if (((String) obj2).length() > 0) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            return obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (TX2.b(str2, "maya") || TX2.b(str2, "maaya")) {
                return "dost";
            }
        }
        return obj;
    }

    public static String k(C3857ea2 c3857ea2, List list, boolean z) {
        String str = z ? " (tumne Boss ki jagah phenka)" : "";
        String str2 = c3857ea2.i ? ", 100 pe pahunch ke JEET" : "";
        return m(c3857ea2.a, list) + str + " ne " + c3857ea2.b + " phenka: " + f(c3857ea2) + str2;
    }

    public static String l(A42 a42, List list) {
        Integer num;
        String R = SK.R(BU2.v(0, a42.a), ", ", null, null, new C6916qo1(21, list, a42), 30);
        List list2 = a42.b;
        Integer num2 = (Integer) SK.U(list2);
        if (num2 != null) {
            int intValue = num2.intValue();
            C9204zy0 k = TK.k(list2);
            ArrayList arrayList = new ArrayList();
            C8954yy0 it = k.iterator();
            while (it.P) {
                Object next = it.next();
                if (((Number) list2.get(((Number) next).intValue())).intValue() == intValue) {
                    arrayList.add(next);
                }
            }
            num = (Integer) SK.i0(arrayList);
        } else {
            num = null;
        }
        return AbstractC3830eU.k("Jagah: ", R, ".", (num == null || ((Number) list2.get(num.intValue())).intValue() <= 0) ? "" : AbstractC1815Rl1.g(" Sabse aage: ", m(num.intValue(), list), "."));
    }

    public static String m(int i, List list) {
        C5824mR1 c5824mR1 = (C5824mR1) SK.N(i, list);
        if (c5824mR1 == null) {
            return AbstractC4244g8.j("goti ", i + 1);
        }
        int C = AbstractC8195vw.C(c5824mR1.a);
        if (C == 0) {
            return "Boss";
        }
        if (C == 1) {
            return AbstractC1815Rl1.g("tumhari ", a(i), " goti");
        }
        if (C == 2) {
            return j(c5824mR1.b);
        }
        throw new RuntimeException();
    }
}
