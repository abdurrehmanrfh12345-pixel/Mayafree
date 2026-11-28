package defpackage;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class CR {
    public static final CR a = new Object();
    public static final Set b = AbstractC7835uU1.h("last", "latest", "abhi wala", "ye wala", "yeh wala", "naya wala", "this", "it");
    public static final Set c = AbstractC7835uU1.h("aaj", "today", "aaj ka", "aajka");
    public static final Set d = AbstractC7835uU1.h("kal", "tomorrow");
    public static final Set e = AbstractC7835uU1.h("st", "nd", "rd", "th", "wa", "va", "wan", "wala");
    public static final Set f = AbstractC7835uU1.h("wala", "wali", "wale", "vala", "vali", "ka", "ki", "ke", "post", "reel", "carousel", "story", "item", "content", "row", "the", "one", "no", "number", "wla");
    public static final Map g = CP0.f(new C1727Qp1("pehla", 1), new C1727Qp1("pehle", 1), new C1727Qp1("pahla", 1), new C1727Qp1("first", 1), new C1727Qp1("doosra", 2), new C1727Qp1("dusra", 2), new C1727Qp1("doosre", 2), new C1727Qp1("dusre", 2), new C1727Qp1("second", 2), new C1727Qp1("teesra", 3), new C1727Qp1("tisra", 3), new C1727Qp1("teesre", 3), new C1727Qp1("tisre", 3), new C1727Qp1("third", 3), new C1727Qp1("chautha", 4), new C1727Qp1("chauthe", 4), new C1727Qp1("fourth", 4), new C1727Qp1("paanchva", 5), new C1727Qp1("panchva", 5), new C1727Qp1("paanchwa", 5), new C1727Qp1("fifth", 5), new C1727Qp1("chhatha", 6), new C1727Qp1("chatha", 6), new C1727Qp1("sixth", 6), new C1727Qp1("saatva", 7), new C1727Qp1("satva", 7), new C1727Qp1("saatwa", 7), new C1727Qp1("seventh", 7));

    public static P03 a(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? new C8071vR(SK.l0(list, 6)) : new C8571xR((C7571tR) list.get(0)) : C8321wR.b;
    }

    public static int b(long j, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        return calendar.get(6) + (calendar.get(1) * 1000);
    }

    public static ArrayList c(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C7571tR) obj).o > 0) {
                arrayList.add(obj);
            }
        }
        List k0 = SK.k0(arrayList, AbstractC6467p03.a(EG.s0, BR.P));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((C7571tR) obj2).o <= 0) {
                arrayList2.add(obj2);
            }
        }
        return SK.d0(SK.k0(arrayList2, new C6108na(27)), k0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:247:0x0382, code lost:
    
        r8 = java.lang.Integer.valueOf(java.lang.Integer.parseInt(r8));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x043b  */
    /* JADX WARN: Type inference failed for: r11v10, types: [H30] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static P03 d(List list, String str, long j, TimeZone timeZone) {
        ?? r14;
        Integer num;
        Integer num2;
        int i;
        String str2;
        Iterator it;
        String str3;
        Object obj;
        int i2 = 0;
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        C8321wR c8321wR = C8321wR.b;
        if (length == 0 || list.isEmpty()) {
            return c8321wR;
        }
        ArrayList c2 = c(list);
        Long l = AbstractC2292Wa2.l(lowerCase);
        if (l != null) {
            long longValue = l.longValue();
            Iterator it2 = c2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (((C7571tR) obj).a == longValue) {
                    break;
                }
            }
            C7571tR c7571tR = (C7571tR) obj;
            if (c7571tR != null) {
                return new C8571xR(c7571tR);
            }
        }
        if (b.contains(lowerCase)) {
            Iterator it3 = list.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it3.next();
            if (it3.hasNext()) {
                long j2 = ((C7571tR) next).a;
                do {
                    Object next2 = it3.next();
                    long j3 = ((C7571tR) next2).a;
                    if (j2 < j3) {
                        next = next2;
                        j2 = j3;
                    }
                } while (it3.hasNext());
            }
            return new C8571xR((C7571tR) next);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it4 = c2.iterator();
        while (it4.hasNext()) {
            Object next3 = it4.next();
            if (((C7571tR) next3).b().equalsIgnoreCase(AbstractC1564Pa2.s0(str).toString())) {
                arrayList.add(next3);
            }
        }
        if (!arrayList.isEmpty()) {
            return a(arrayList);
        }
        List d0 = AbstractC1564Pa2.d0(lowerCase, new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = d0.iterator();
        while (true) {
            boolean hasNext = it5.hasNext();
            r14 = f;
            if (!hasNext) {
                break;
            }
            Object next4 = it5.next();
            String str4 = (String) next4;
            if (str4.length() > 0 && !r14.contains(str4)) {
                arrayList2.add(next4);
            }
        }
        String R = SK.R(arrayList2, " ", null, null, null, 62);
        ArrayList arrayList3 = new ArrayList();
        Iterator it6 = c2.iterator();
        while (it6.hasNext()) {
            Object next5 = it6.next();
            if (AbstractC1564Pa2.x(((C7571tR) next5).b(), lowerCase, true)) {
                arrayList3.add(next5);
            }
        }
        if (arrayList3.isEmpty()) {
            if (R.length() <= 0 || R.equals(lowerCase)) {
                arrayList3 = H30.N;
            } else {
                arrayList3 = new ArrayList();
                Iterator it7 = c2.iterator();
                while (it7.hasNext()) {
                    Object next6 = it7.next();
                    if (AbstractC1564Pa2.x(((C7571tR) next6).b(), R, true)) {
                        arrayList3.add(next6);
                    }
                }
            }
        }
        List d02 = AbstractC1564Pa2.d0(lowerCase, new char[]{' ', '-', '#'}, 0, 6);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : d02) {
            String str5 = (String) obj2;
            if (str5.length() > 0 && !r14.contains(str5)) {
                arrayList4.add(obj2);
            }
        }
        boolean isEmpty = arrayList4.isEmpty();
        ?? r11 = g;
        ?? r142 = e;
        ?? r7 = d;
        ?? r1 = c;
        if (!isEmpty) {
            if (!arrayList4.isEmpty()) {
                Iterator it8 = arrayList4.iterator();
                while (it8.hasNext()) {
                    String str6 = (String) it8.next();
                    if (!r11.containsKey(str6) && !r1.contains(str6) && !r7.contains(str6) && !TX2.b(str6, "day") && !TX2.b(str6, "din")) {
                        int length2 = str6.length();
                        while (true) {
                            if (i2 >= length2) {
                                str3 = str6;
                                break;
                            }
                            if (!Character.isDigit(str6.charAt(i2))) {
                                str3 = str6.substring(0, i2);
                                break;
                            }
                            i2++;
                            length2 = length2;
                        }
                        if (str3.length() > 0) {
                            it = it8;
                            if (str3.length() <= 2) {
                                String A = AbstractC1564Pa2.A(str3.length(), str6);
                                if (A.length() != 0 && !r142.contains(A)) {
                                }
                            }
                        }
                        i2 = 0;
                        break;
                    }
                    it = it8;
                    it8 = it;
                    i2 = 0;
                }
            }
            i2 = 1;
        }
        if ((!arrayList3.isEmpty()) && i2 == 0) {
            return a(arrayList3);
        }
        if (i2 != 0 || (arrayList3.isEmpty() && arrayList2.size() <= 3)) {
            Iterable iterable = (Iterable) r1;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it9 = iterable.iterator();
                while (it9.hasNext()) {
                    if (AbstractC1564Pa2.d0(lowerCase, new char[]{' '}, 0, 6).contains((String) it9.next())) {
                        num = 0;
                        break;
                    }
                }
            }
            Iterable iterable2 = (Iterable) r7;
            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                Iterator it10 = iterable2.iterator();
                while (it10.hasNext()) {
                    if (AbstractC1564Pa2.d0(lowerCase, new char[]{' '}, 0, 6).contains((String) it10.next())) {
                        num = 1;
                        break;
                    }
                }
            }
            num = null;
            if (num != null) {
                int intValue = num.intValue();
                ArrayList arrayList5 = new ArrayList();
                Iterator it11 = c2.iterator();
                while (it11.hasNext()) {
                    Object next7 = it11.next();
                    long j4 = ((C7571tR) next7).o;
                    if (j4 > 0) {
                        Calendar calendar = Calendar.getInstance(timeZone);
                        calendar.setTimeInMillis(j);
                        calendar.add(6, intValue);
                        if (b(j4, timeZone) == b(calendar.getTimeInMillis(), timeZone)) {
                            arrayList5.add(next7);
                        }
                    }
                }
                return a(arrayList5);
            }
            Iterator it12 = AbstractC1564Pa2.d0(lowerCase, new char[]{' ', '-', '#'}, 0, 6).iterator();
            while (true) {
                if (!it12.hasNext()) {
                    num2 = null;
                    break;
                }
                String str7 = (String) it12.next();
                Integer num3 = (Integer) r11.get(str7);
                if (num3 != null) {
                    num2 = Integer.valueOf(num3.intValue());
                    break;
                }
                int length3 = str7.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length3) {
                        str2 = str7;
                        break;
                    }
                    if (!Character.isDigit(str7.charAt(i3))) {
                        str2 = str7.substring(0, i3);
                        break;
                    }
                    i3++;
                }
                if (str2.length() > 0 && str2.length() <= 2) {
                    String A2 = AbstractC1564Pa2.A(str2.length(), str7);
                    if (A2.length() != 0 && !r142.contains(A2)) {
                    }
                }
            }
            if (num2 != null) {
                int intValue2 = num2.intValue();
                ArrayList arrayList6 = new ArrayList();
                Iterator it13 = c2.iterator();
                while (it13.hasNext()) {
                    Object next8 = it13.next();
                    if (((C7571tR) next8).o > 0) {
                        arrayList6.add(next8);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it14 = arrayList6.iterator();
                while (it14.hasNext()) {
                    Object next9 = it14.next();
                    Integer valueOf = Integer.valueOf(b(((C7571tR) next9).o, timeZone));
                    ?? r9 = linkedHashMap.get(valueOf);
                    if (r9 == null) {
                        r9 = new ArrayList();
                        linkedHashMap.put(valueOf, r9);
                    }
                    ((List) r9).add(next9);
                }
                List q0 = SK.q0(new TreeMap(linkedHashMap).values());
                if (AbstractC1564Pa2.x(lowerCase, "day", false) || AbstractC1564Pa2.x(lowerCase, "din", false)) {
                    i = 1;
                    if (1 <= intValue2 && intValue2 <= q0.size()) {
                        return a((List) q0.get(intValue2 - 1));
                    }
                } else {
                    i = 1;
                }
                if (i <= intValue2 && intValue2 <= c2.size()) {
                    return new C8571xR((C7571tR) c2.get(intValue2 - i));
                }
                if (((arrayList3.isEmpty() ? 1 : 0) ^ i) == 0) {
                    return a(arrayList3);
                }
                List k = AbstractC8824yR2.k(lowerCase, c2, 0.72f, BR.Q);
                if (k.isEmpty()) {
                    return c8321wR;
                }
                float floatValue = ((Number) ((C1727Qp1) SK.K(k)).O).floatValue();
                ArrayList arrayList7 = new ArrayList();
                for (Object obj3 : k) {
                    if (floatValue - ((Number) ((C1727Qp1) obj3).O).floatValue() < 0.05f) {
                        arrayList7.add(obj3);
                    }
                }
                ArrayList arrayList8 = new ArrayList(UK.t(arrayList7, 10));
                Iterator it15 = arrayList7.iterator();
                while (it15.hasNext()) {
                    arrayList8.add((C7571tR) ((C1727Qp1) it15.next()).N);
                }
                return a(arrayList8);
            }
        }
        i = 1;
        if (((arrayList3.isEmpty() ? 1 : 0) ^ i) == 0) {
        }
    }
}
