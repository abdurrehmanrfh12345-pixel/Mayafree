package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: q03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6717q03 {
    public static NL a() {
        return new NL(null);
    }

    public static String b(C8060vO0 c8060vO0, OO0 oo0) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (i2 < c8060vO0.a) {
            PM0 c = c8060vO0.c(i2);
            int[] iArr = c8060vO0.b[i2];
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            int length = copyOf.length;
            int i3 = i;
            int i4 = i3;
            while (i3 < length) {
                if (copyOf[i3] == 56) {
                    i4++;
                }
                i3++;
            }
            int length2 = copyOf.length;
            int i5 = i;
            int i6 = i5;
            while (i5 < length2) {
                if (copyOf[i5] == -1) {
                    i6++;
                }
                i5++;
            }
            int i7 = (4 - i4) - i6;
            String c2 = oo0.c(i2);
            if (c2.length() > 0) {
                c2 = ((Object) String.valueOf(c2.charAt(i)).toUpperCase(Locale.ROOT)) + c2.substring(1);
            }
            sb.append(c2 + " (" + c(c) + "): " + i4 + " ghar, " + i7 + " board pe, " + i6 + " yard me");
            ArrayList arrayList = new ArrayList();
            for (int i8 : copyOf) {
                if (51 <= i8 && i8 < 56) {
                    arrayList.add(Integer.valueOf(i8));
                }
            }
            int size = arrayList.size();
            if (size > 0) {
                AbstractC8232w42.m(", ", size, " ghar ke bilkul paas", sb);
            }
            sb.append(". ");
            i2++;
            i = 0;
        }
        if (c8060vO0.e()) {
            AbstractC1815Rl1.k("Game khatam: ", oo0.c(c8060vO0.e), " jeete. ", sb);
        } else {
            String b = oo0.b(c8060vO0.c);
            int i9 = c8060vO0.d;
            sb.append(AT0.i("Ab ", b, " baari", i9 > 0 ? AbstractC5894mj.i(" (", i9, " chhakke lagataar)") : "", ". "));
        }
        return sb.toString();
    }

    public static String c(PM0 pm0) {
        int ordinal = pm0.ordinal();
        if (ordinal == 0) {
            return "laal";
        }
        if (ordinal == 1) {
            return "hari";
        }
        if (ordinal == 2) {
            return "peeli";
        }
        if (ordinal == 3) {
            return "neeli";
        }
        throw new RuntimeException();
    }

    public static String d(List list, C8060vO0 c8060vO0, OO0 oo0, boolean z) {
        StringBuilder sb = new StringBuilder(AbstractC1815Rl1.g("[SYSTEM EVENT - Ludo", z ? " dost ke saath" : "", ", board ka haal] "));
        sb.append("Jab tak baat chal rahi thi: ");
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            sb.append(i2 + ") " + ((String) obj) + " ");
            i = i2;
        }
        sb.append("Ab: ");
        sb.append(b(c8060vO0, oo0));
        if (z) {
            sb.append("Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. ");
        }
        sb.append("Sab mat ginao: chaho to ek line me abhi ka haal, phir chup. Koi tool mat chalao. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.");
        return sb.toString();
    }

    public static String e(String str) {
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

    public static String f(C5807mN0 c5807mN0, C8060vO0 c8060vO0, OO0 oo0, int i, int i2) {
        boolean z;
        int i3;
        int i4 = c5807mN0.a;
        PM0 c = c8060vO0.c(i4);
        int a = oo0.a(i4);
        List list = c5807mN0.e;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Number) ((C1727Qp1) it.next()).N).intValue() == i) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (c5807mN0.i) {
            if (i4 == i) {
                return "Boss jeet gaye! Chaaron goti ghar. Dil se badhai do, thoda natak ke saath haar maano.";
            }
            String c2 = oo0.c(i4);
            if (c2.length() > 0) {
                c2 = ((Object) String.valueOf(c2.charAt(0)).toUpperCase(Locale.ROOT)) + c2.substring(1);
            }
            return AbstractC5894mj.j(c2, " jeet gaye, Boss haar gaye. Pyaar se chhedo, aur ek aur game ka poochho.");
        }
        if ((!list.isEmpty()) && i4 == i) {
            return AbstractC1815Rl1.g("Boss ne ", SK.R(c5807mN0.e, " aur ", null, null, new C80(14, oo0, c8060vO0), 30), " kaat di! Natakiya gussa ya badla lene ki dhamki, mazaak me.");
        }
        if (z && a != 1) {
            String b = oo0.b(i4);
            if (b.length() > 0) {
                b = ((Object) String.valueOf(b.charAt(0)).toUpperCase(Locale.ROOT)) + b.substring(1);
            }
            return AbstractC6454oy.g(AbstractC8232w42.h(b, " ", c(c), " goti ne Boss ki ", c(c8060vO0.c(i))), " goti kaat di, wo wapas yard me. ", a == 2 ? "Thoda ithla ke chhedo." : "Boss ka hausla badhao.");
        }
        if (c5807mN0.h && i4 == i) {
            return "Boss ke lagataar teen chhakke aaye, niyam se baari gayi. Unki kismat pe hanso, pyaar se.";
        }
        C5307kN0 c5307kN0 = c5807mN0.b;
        int i5 = c5807mN0.d;
        if (i5 == 56 && i4 == i) {
            return AbstractC8195vw.j("Boss ki ", i(c, c5307kN0.b), " ghar pahunch gayi (", c8060vO0.g(i4), " ghar). Tareef ya halki jalan.");
        }
        if (i5 == 56 && a == 2) {
            return AbstractC8195vw.j("Tumhari ", i(c, c5307kN0.b), " ghar pahunch gayi (", c8060vO0.g(i4), " ghar). Thoda show-off.");
        }
        if (i4 == i && (i3 = c5807mN0.c) >= 0 && i3 < 51 && i5 >= 51 && i5 < 56) {
            return AbstractC1815Rl1.g("Boss ki ", i(c, c5307kN0.b), " ghar wali line me pahunch gayi, ab kaati nahi ja sakti.");
        }
        if (i4 == i && c5307kN0.c && i2 >= 3) {
            return AbstractC5894mj.i("Boss ki ", i2, " baari se koi chaal nahi ban rahi (6 ka intezaar). Unki kismat pe pyaar se chhedo.");
        }
        return null;
    }

    public static C3988f62 g(String str) {
        Integer k;
        String s = AbstractC2396Xa2.s(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), ".", ":", false);
        C3577dT0 a = YV2.a(Pattern.compile("^(\\d{1,2})(?::(\\d{1,2}))?\\s*(am|pm)?$").matcher(s), 0, s);
        if (a != null && (k = AbstractC2292Wa2.k(10, (String) ((C3076bT0) a.a()).get(1))) != null) {
            int intValue = k.intValue();
            Integer k2 = AbstractC2292Wa2.k(10, (String) ((C3076bT0) a.a()).get(2));
            int intValue2 = k2 != null ? k2.intValue() : 0;
            String str2 = (String) ((C3076bT0) a.a()).get(3);
            if (TX2.b(str2, "pm") && intValue < 12) {
                intValue += 12;
            }
            int i = (TX2.b(str2, "am") && intValue == 12) ? 0 : intValue;
            if (i >= 0 && i < 24 && intValue2 >= 0 && intValue2 < 60) {
                return new C3988f62(i, intValue2);
            }
        }
        return null;
    }

    public static String h(C5807mN0 c5807mN0, C8060vO0 c8060vO0, OO0 oo0) {
        String str;
        String i;
        String str2;
        int i2 = c5807mN0.a;
        PM0 c = c8060vO0.c(i2);
        StringBuilder sb = new StringBuilder();
        int C = AbstractC8195vw.C(oo0.a(i2));
        if (C == 0) {
            str = "Boss ne";
        } else if (C == 1) {
            str = "tumne";
        } else {
            if (C != 2) {
                throw new RuntimeException();
            }
            NO0 no0 = (NO0) SK.N(i2, oo0.a);
            String str3 = no0 != null ? no0.b : null;
            if (str3 == null) {
                str3 = "";
            }
            str = e(str3).concat(" ne");
        }
        C5307kN0 c5307kN0 = c5807mN0.b;
        sb.append(str + " " + c5307kN0.a + " phenka");
        boolean z = c5807mN0.h;
        int i3 = c5807mN0.d;
        if (z) {
            sb.append(", teesra chhakka lagataar: niyam se baari khatam, koi chaal nahi");
        } else if (c5307kN0.c) {
            sb.append(", koi goti chal nahi sakti thi: baari aage");
        } else {
            int i4 = c5307kN0.b;
            int i5 = c5807mN0.c;
            if (i5 == -1) {
                i = i(c, i4);
                str2 = " bahar nikali";
            } else if (i3 == 56) {
                i = i(c, i4);
                str2 = " ghar pahunchi";
            } else if (i3 < 51 || i5 > 50) {
                sb.append(AbstractC8195vw.j(", ", i(c, i4), " ", i3 - i5, " khaane aage"));
            } else {
                i = i(c, i4);
                str2 = " ghar wali line me ghus gayi";
            }
            AbstractC1815Rl1.k(", ", i, str2, sb);
        }
        List<C1727Qp1> list = c5807mN0.e;
        for (C1727Qp1 c1727Qp1 : list) {
            int intValue = ((Number) c1727Qp1.N).intValue();
            sb.append(AT0.i("; ", oo0.b(intValue), " ", i(c8060vO0.c(intValue), ((Number) c1727Qp1.O).intValue()), " kaat di, wo wapas yard me"));
        }
        sb.append(". ");
        if (c5807mN0.i) {
            String c2 = oo0.c(i2);
            if (c2.length() > 0) {
                c2 = ((Object) String.valueOf(c2.charAt(0)).toUpperCase(Locale.ROOT)) + c2.substring(1);
            }
            sb.append(c2 + " jeet gaye, chaaron goti ghar! ");
        } else if (c5807mN0.g) {
            sb.append(list.isEmpty() ^ true ? "Kaatne ka inaam: ek aur dice. " : i3 == 56 ? "Ghar pahunchne ka inaam: ek aur dice. " : "Chhakka: ek aur dice. ");
        }
        return sb.toString();
    }

    public static String i(PM0 pm0, int i) {
        return AbstractC4244g8.k(c(pm0), i + 1, " goti ");
    }

    public static String j(C8060vO0 c8060vO0, int i) {
        return AbstractC2628Zg2.l(SK.R(new C8704xy0(0, 3, 1), "; ", null, null, new V6(c8060vO0, i, 5), 30), " (", c(c8060vO0.c(i)), ").");
    }
}
