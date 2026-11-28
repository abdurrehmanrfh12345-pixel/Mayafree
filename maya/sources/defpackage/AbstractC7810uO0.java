package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: uO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7810uO0 {
    public static final List a = TK.m(new C1727Qp1(0, TK.m("pehli", "pehla", "pahli", "pahla", "pehle", "first", "1st", "pratham")), new C1727Qp1(1, TK.m("doosri", "dusri", "doosra", "dusra", "second", "2nd", "dooji")), new C1727Qp1(2, TK.m("teesri", "tisri", "teesra", "tisra", "third", "3rd")), new C1727Qp1(3, TK.m("chauthi", "chouthi", "chautha", "chotha", "fourth", "4th", "aakhri", "last")));
    public static final List b = TK.m(new C1727Qp1(0, TK.m("ek", "one")), new C1727Qp1(1, TK.m("do", "two", "doo")), new C1727Qp1(2, TK.m("teen", "three", "tin")), new C1727Qp1(3, TK.m("char", "chaar", "four")));
    public static final Set c = AbstractC7835uU1.h("goti", "gotti", "goli", "token", "number", "no", "piece", "gitti");
    public static final List d = TK.m("nikalo", "nikaal", "nikal", "bahar", "baahar", "nayi", "naya", "open", "kholo", "out");
    public static final List e = TK.m("kaat", "kato", "kaato", "maar", "maaro", "maro", "capture", "cut", "kill", "uda");
    public static final List f = TK.m("aage", "aagey", "sabse aage", "front", "furthest", "aage wali", "aage waali");
    public static final List g = TK.m("peeche", "piche", "peechhe", "back", "last wali", "peeche wali");

    /* JADX WARN: Type inference failed for: r7v7, types: [zy0, xy0] */
    public static AbstractC6217o03 a(String str, C8060vO0 c8060vO0, int i, int i2, List list) {
        Integer valueOf;
        int intValue;
        C5807mN0 c5807mN0;
        List list2;
        String g2 = AbstractC1815Rl1.g(" ", AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(AbstractC1815Rl1.l("[^a-z0-9\\u0900-\\u097f ]", str.toLowerCase(Locale.ROOT), " ")).replaceAll(" ")).toString(), " ");
        List d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(g2).toString(), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = a.iterator();
        loop1: while (true) {
            if (it.hasNext()) {
                C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
                int intValue2 = ((Number) c1727Qp1.N).intValue();
                List list3 = (List) c1727Qp1.O;
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (list3.contains((String) it2.next())) {
                            valueOf = Integer.valueOf(intValue2);
                            break loop1;
                        }
                    }
                }
            } else {
                Iterator it3 = arrayList.iterator();
                int i3 = 0;
                loop15: while (true) {
                    if (it3.hasNext()) {
                        int i4 = i3 + 1;
                        String str2 = (String) it3.next();
                        Set set = c;
                        if (SK.D(set, SK.N(i3 - 1, arrayList)) || SK.D(set, SK.N(i4, arrayList))) {
                            Integer k = AbstractC2292Wa2.k(10, str2);
                            if (k != null) {
                                if (new C8704xy0(1, 4, 1).e(k.intValue())) {
                                    valueOf = Integer.valueOf(k.intValue() - 1);
                                    break;
                                }
                            } else {
                                for (C1727Qp1 c1727Qp12 : b) {
                                    int intValue3 = ((Number) c1727Qp12.N).intValue();
                                    if (((List) c1727Qp12.O).contains(str2)) {
                                        valueOf = Integer.valueOf(intValue3);
                                        break loop15;
                                    }
                                }
                            }
                        }
                        i3 = i4;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            Integer k2 = AbstractC2292Wa2.k(10, (String) it4.next());
                            if (k2 != null) {
                                arrayList2.add(k2);
                            }
                        }
                        valueOf = (arrayList2.size() != 1 || 1 > (intValue = ((Number) arrayList2.get(0)).intValue()) || intValue >= 5) ? null : Integer.valueOf(((Number) arrayList2.get(0)).intValue() - 1);
                    }
                }
            }
        }
        if (valueOf != null) {
            int intValue4 = valueOf.intValue();
            return list.contains(Integer.valueOf(intValue4)) ? new C7560tO0(intValue4) : new C7060rO0(intValue4);
        }
        List<String> list4 = e;
        boolean z = list4 instanceof Collection;
        C7310sO0 c7310sO0 = C7310sO0.a;
        if (!z || !list4.isEmpty()) {
            for (String str3 : list4) {
                if (!arrayList.isEmpty()) {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        if (AbstractC2396Xa2.u((String) it5.next(), str3, false)) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : list) {
                                C1727Qp1 a2 = c8060vO0.a(new C5307kN0(i2, ((Number) obj2).intValue(), false));
                                if (a2 != null && (c5807mN0 = (C5807mN0) a2.O) != null && (list2 = c5807mN0.e) != null && (!list2.isEmpty())) {
                                    arrayList3.add(obj2);
                                }
                            }
                            return arrayList3.size() == 1 ? new C7560tO0(((Number) arrayList3.get(0)).intValue()) : arrayList3.size() > 1 ? new C6811qO0(arrayList3) : list.size() == 1 ? new C7560tO0(((Number) list.get(0)).intValue()) : c7310sO0;
                        }
                    }
                }
            }
        }
        List<String> list5 = d;
        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
            for (String str4 : list5) {
                if (!arrayList.isEmpty()) {
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        String str5 = (String) it6.next();
                        if (TX2.b(str5, str4) || AbstractC2396Xa2.u(str5, str4, false)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj3 : list) {
                                if (c8060vO0.j(i, ((Number) obj3).intValue()) == -1) {
                                    arrayList4.add(obj3);
                                }
                            }
                            return arrayList4.isEmpty() ^ true ? new C7560tO0(((Number) SK.K(arrayList4)).intValue()) : list.size() == 1 ? new C7560tO0(((Number) list.get(0)).intValue()) : c7310sO0;
                        }
                    }
                }
            }
        }
        List list6 = f;
        if (!(list6 instanceof Collection) || !list6.isEmpty()) {
            Iterator it7 = list6.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    break;
                }
                if (AbstractC1564Pa2.x(g2, " " + ((String) it7.next()) + " ", false)) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj4 : list) {
                        if (c8060vO0.j(i, ((Number) obj4).intValue()) >= 0) {
                            arrayList5.add(obj4);
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        Iterator it8 = arrayList5.iterator();
                        if (!it8.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        Object next = it8.next();
                        if (it8.hasNext()) {
                            int j = c8060vO0.j(i, ((Number) next).intValue());
                            do {
                                Object next2 = it8.next();
                                int j2 = c8060vO0.j(i, ((Number) next2).intValue());
                                if (j < j2) {
                                    next = next2;
                                    j = j2;
                                }
                            } while (it8.hasNext());
                        }
                        return new C7560tO0(((Number) next).intValue());
                    }
                }
            }
        }
        List list7 = g;
        if (!(list7 instanceof Collection) || !list7.isEmpty()) {
            Iterator it9 = list7.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    break;
                }
                if (AbstractC1564Pa2.x(g2, " " + ((String) it9.next()) + " ", false)) {
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj5 : list) {
                        if (c8060vO0.j(i, ((Number) obj5).intValue()) >= 0) {
                            arrayList6.add(obj5);
                        }
                    }
                    if (!arrayList6.isEmpty()) {
                        Iterator it10 = arrayList6.iterator();
                        if (!it10.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        Object next3 = it10.next();
                        if (it10.hasNext()) {
                            int j3 = c8060vO0.j(i, ((Number) next3).intValue());
                            do {
                                Object next4 = it10.next();
                                int j4 = c8060vO0.j(i, ((Number) next4).intValue());
                                if (j3 > j4) {
                                    next3 = next4;
                                    j3 = j4;
                                }
                            } while (it10.hasNext());
                        }
                        return new C7560tO0(((Number) next3).intValue());
                    }
                }
            }
        }
        int size = list.size();
        return size != 0 ? size != 1 ? new C6811qO0(list) : new C7560tO0(((Number) list.get(0)).intValue()) : c7310sO0;
    }
}
