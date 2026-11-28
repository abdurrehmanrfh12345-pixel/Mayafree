package defpackage;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: eZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3853eZ2 {
    public static String a(int i) {
        return i == 0 ? "safed" : "kaali";
    }

    public static String b(KY1 ky1) {
        int i = ky1.a;
        String str = i < 200 ? "baseline ke baayein kone se" : i < 420 ? "baseline ke thoda baayein se" : i <= 580 ? "baseline ke beech se" : i <= 800 ? "baseline ke thoda daayein se" : "baseline ke daayein kone se";
        int i2 = ky1.b;
        String i3 = (i2 <= 300 || i2 >= 35700) ? "seedha upar" : i2 < 9000 ? AbstractC5894mj.i("daayein taraf ", i2 / 100, " degree") : i2 < 18000 ? "peeche ki taraf daayein" : i2 < 27000 ? "peeche ki taraf baayein" : AbstractC5894mj.i("baayein taraf ", (36000 - i2) / 100, " degree");
        int i4 = ky1.c;
        return AbstractC3830eU.l(str, ", ", i3, ", ", i4 < 300 ? "halke se" : i4 < 600 ? "medium taakat se" : i4 < 850 ? "achhi taakat se" : "poori taakat se");
    }

    public static final void c(String str, String str2, ArrayList arrayList) {
        arrayList.add(new C3358cb0(str, 3, str2));
    }

    public static final void d(String str, String str2, ArrayList arrayList) {
        arrayList.add(new C3358cb0(str, 1, str2));
    }

    public static final void e(String str, String str2, ArrayList arrayList) {
        arrayList.add(new C3358cb0(str, 2, str2));
    }

    public static String f(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        return (obj.length() == 0 || Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(obj).find()) ? "dost" : obj;
    }

    public static String j(String str) {
        Object rk1;
        try {
            rk1 = new URI(str).getHost();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str2 = (String) rk1;
        String lowerCase = str2 != null ? AbstractC1564Pa2.X("www.", str2).toLowerCase(Locale.ROOT) : null;
        return lowerCase == null ? "" : lowerCase;
    }

    public static String k(String str, MY1 my1) {
        ArrayList arrayList = new ArrayList();
        int i = my1.a;
        if (my1.f) {
            arrayList.add("FOUL: striker pocket me chala gaya");
            List list = my1.g;
            int i2 = 0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Number) it.next()).intValue() != 18 && (i2 = i2 + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
            if (i2 > 0) {
                arrayList.add(i2 + " " + a(i) + " goti wapas centre pe");
            }
        } else {
            List list2 = my1.c;
            if (!list2.isEmpty()) {
                arrayList.add(list2.size() + " " + a(i) + " goti pocket");
            }
        }
        List list3 = my1.d;
        if (!list3.isEmpty()) {
            arrayList.add(list3.size() + " " + a(1 - i) + " goti bhi pocket ki (wo saamne wale ke khate me)");
        }
        int C = AbstractC8195vw.C(my1.h);
        if (C == 1) {
            arrayList.add("QUEEN pocket! Ab agle shot me apni goti daal ke cover karni hai");
        } else if (C == 2) {
            arrayList.add("QUEEN COVER ho gayi");
        } else if (C == 3) {
            arrayList.add("queen pocket hui par pehle apni ek goti chahiye thi, isliye queen wapas centre pe");
        } else if (C == 4) {
            arrayList.add("queen cover nahi hui, wapas centre pe");
        } else if (C == 5) {
            arrayList.add("foul ki wajah se queen wapas centre pe");
        }
        if (my1.i) {
            arrayList.add("aakhri goti queen se pehle chali gayi thi, isliye ek goti wapas centre pe");
        }
        if (arrayList.isEmpty()) {
            arrayList.add("kuch pocket nahi hua");
        }
        return AbstractC2628Zg2.l(str, ": ", SK.R(arrayList, ", ", null, null, null, 62), ".");
    }

    public static String l(C6758qB c6758qB, int i, String str) {
        String s;
        String str2;
        String str3;
        String str4;
        int i2 = 1 - i;
        String f = str != null ? f(str) : null;
        StringBuilder sb = new StringBuilder();
        String a = a(i);
        int d = c6758qB.d(i);
        String str5 = "tum";
        String str6 = f == null ? "tum" : f;
        String a2 = a(i2);
        int d2 = c6758qB.d(i2);
        StringBuilder q = AbstractC5894mj.q("Score: Boss (", d, a, ") ", "/9, ");
        AbstractC3637di0.o(q, str6, " (", a2, ") ");
        q.append(d2);
        q.append("/9. ");
        sb.append(q.toString());
        String concat = f == null ? "tumhari" : f.concat(" ki");
        if (c6758qB.c[18]) {
            s = "Queen abhi board pe hai. ";
        } else {
            boolean z = c6758qB.e;
            int i3 = c6758qB.d;
            if (z) {
                if (i3 == i) {
                    concat = "Boss ki";
                }
                s = AbstractC1815Rl1.g("Queen ", concat, " ho chuki. ");
            } else {
                if (i3 == i) {
                    str5 = "Boss";
                } else if (f != null) {
                    str5 = f;
                }
                s = AbstractC2396Xa2.s(AbstractC1815Rl1.g("Queen pocket hai, ", str5, " ko cover karni hai. "), "tum ko", "tumhe", false);
            }
        }
        sb.append(s);
        int i4 = c6758qB.g;
        if (i4 == i) {
            str4 = "GAME KHATAM: Boss jeet gaye!";
        } else if (i4 == i2) {
            if (f == null) {
                str4 = "GAME KHATAM: tum jeet gayi.";
            } else {
                str2 = "GAME KHATAM: ";
                str3 = " jeet gaye.";
                str4 = AbstractC1815Rl1.g(str2, f, str3);
            }
        } else if (c6758qB.f == i) {
            str4 = "Ab Boss ki baari.";
        } else if (f == null) {
            str4 = "Ab tumhari baari.";
        } else {
            str2 = "Ab ";
            str3 = " ki baari.";
            str4 = AbstractC1815Rl1.g(str2, f, str3);
        }
        sb.append(str4);
        return sb.toString();
    }

    public static String m(C0310Cz c0310Cz, int i) {
        String i2;
        int i3;
        String concat;
        StringBuilder sb = new StringBuilder("SUGGESTION (simulator se check kiya, CHALA NAHI): ");
        sb.append(b(c0310Cz.b));
        sb.append(". ");
        int i4 = c0310Cz.e;
        if (i4 >= 0 && (i3 = c0310Cz.f) >= 0) {
            if (i4 == 18) {
                concat = "queen";
            } else {
                concat = a(i4 < 9 ? 0 : i4 < 18 ? 1 : 2).concat(" goti");
            }
            if (i == 1) {
                i3 = 3 - i3;
            }
            sb.append(AT0.i("Nishana: ", concat, ", ", i3 != 0 ? i3 != 1 ? i3 != 2 ? "upar daayein pocket" : "upar baayein pocket" : "neeche daayein pocket" : "neeche baayein pocket", " ki taraf. "));
        }
        MY1 my1 = c0310Cz.d;
        if (my1 != null) {
            if (my1.f) {
                i2 = "Isme foul ka khatra hai. ";
            } else {
                List list = my1.c;
                i2 = list.isEmpty() ^ true ? AbstractC5894mj.i("Simulator ke hisaab se ", list.size(), " goti jaani chahiye. ") : "Pocket pakka nahi, par board achha banta hai. ";
            }
            sb.append(i2);
        }
        sb.append("Board pe aim line dikh rahi hai. Boss khud maarein, ya bolein to tum maar do.");
        return sb.toString();
    }

    public static String n(int i, String str) {
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            return "Boss ka shot";
        }
        if (C == 1) {
            return "Tumhara shot";
        }
        if (C == 2) {
            return "Boss ki jagah tumhara shot";
        }
        if (C == 3) {
            return f(str).concat(" ka shot");
        }
        throw new RuntimeException();
    }

    public Object g(int i) {
        C2698Zy0 h = h().h(i);
        return ((ZE0) h.c).a().l(Integer.valueOf(i - h.a));
    }

    public abstract C3874ef h();

    public Object i(int i) {
        Object l;
        C2698Zy0 h = h().h(i);
        int i2 = i - h.a;
        InterfaceC0543Ff0 key = ((ZE0) h.c).getKey();
        return (key == null || (l = key.l(Integer.valueOf(i2))) == null) ? new NV(i) : l;
    }
}
