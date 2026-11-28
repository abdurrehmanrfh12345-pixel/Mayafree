package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: t82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7498t82 {
    public static final C7314sP0 a;
    public static final C7314sP0 b;
    public static final C7314sP0 c;
    public static final Map d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static final Set h;
    public static final Set i;
    public static final Set j;

    static {
        C7314sP0 c7314sP0 = new C7314sP0();
        Iterator it = TK.m("knight", "knights", "night", "horse", "ghoda", "ghodaa", "ghode", "ghodey", "ghodey", "ghodo", "ghora", "ghore", "घोडा", "घोडे", "घोड", "घोडो").iterator();
        while (it.hasNext()) {
            c7314sP0.put((String) it.next(), 2);
        }
        Iterator it2 = TK.m("bishop", "bishops", "camel", "oont", "ont", "unt", "oonth", "oont", "uunt", "ऊंट", "उंट", "ऊट", "ऊँट").iterator();
        while (it2.hasNext()) {
            c7314sP0.put((String) it2.next(), 3);
        }
        Iterator it3 = TK.m("rook", "rooks", "elephant", "haathi", "hathi", "haathee", "hathy", "हाथी", "हाथि").iterator();
        while (it3.hasNext()) {
            c7314sP0.put((String) it3.next(), 4);
        }
        Iterator it4 = TK.m("queen", "wazir", "vazir", "wazeer", "vajir", "wajir", "rani", "raani", "mantri", "वजीर", "वज़ीर", "रानी", "मंत्री").iterator();
        while (it4.hasNext()) {
            c7314sP0.put((String) it4.next(), 5);
        }
        Iterator it5 = TK.m("king", "raja", "raaja", "badshah", "badshaah", "राजा", "बादशाह").iterator();
        while (it5.hasNext()) {
            c7314sP0.put((String) it5.next(), 6);
        }
        Iterator it6 = TK.m("pawn", "pawns", "pyada", "pyaada", "pyade", "pyaade", "piyada", "pyada", "sipahi", "soldier", "प्यादा", "प्यादे", "पियादा", "सिपाही").iterator();
        while (it6.hasNext()) {
            c7314sP0.put((String) it6.next(), 1);
        }
        a = c7314sP0.b();
        C7314sP0 c7314sP02 = new C7314sP0();
        c7314sP02.put("a", 0);
        c7314sP02.put("ay", 0);
        c7314sP02.put("ए", 0);
        c7314sP02.put("b", 1);
        c7314sP02.put("bee", 1);
        c7314sP02.put("be", 1);
        c7314sP02.put("bi", 1);
        c7314sP02.put("बी", 1);
        c7314sP02.put("c", 2);
        c7314sP02.put("see", 2);
        c7314sP02.put("sea", 2);
        c7314sP02.put("si", 2);
        c7314sP02.put("cee", 2);
        c7314sP02.put("सी", 2);
        c7314sP02.put("d", 3);
        c7314sP02.put("dee", 3);
        c7314sP02.put("di", 3);
        c7314sP02.put("डी", 3);
        c7314sP02.put("e", 4);
        c7314sP02.put("ee", 4);
        c7314sP02.put("ई", 4);
        c7314sP02.put("इ", 4);
        c7314sP02.put("f", 5);
        c7314sP02.put("ef", 5);
        c7314sP02.put("eff", 5);
        c7314sP02.put("एफ", 5);
        c7314sP02.put("g", 6);
        c7314sP02.put("gee", 6);
        c7314sP02.put("ji", 6);
        c7314sP02.put("जी", 6);
        c7314sP02.put("h", 7);
        c7314sP02.put("aitch", 7);
        c7314sP02.put("ech", 7);
        c7314sP02.put("etch", 7);
        c7314sP02.put("edge", 7);
        c7314sP02.put("एच", 7);
        b = c7314sP02.b();
        C7314sP0 c7314sP03 = new C7314sP0();
        Iterator it7 = TK.m("one", "won", "ek", "एक").iterator();
        while (it7.hasNext()) {
            c7314sP03.put((String) it7.next(), 0);
        }
        Iterator it8 = TK.m("two", "do", "दो").iterator();
        while (it8.hasNext()) {
            c7314sP03.put((String) it8.next(), 1);
        }
        Iterator it9 = TK.m("three", "tree", "teen", "तीन").iterator();
        while (it9.hasNext()) {
            c7314sP03.put((String) it9.next(), 2);
        }
        Iterator it10 = TK.m("four", "fore", "char", "chaar", "चार").iterator();
        while (it10.hasNext()) {
            c7314sP03.put((String) it10.next(), 3);
        }
        Iterator it11 = TK.m("five", "paanch", "panch", "पांच", "पाच").iterator();
        while (it11.hasNext()) {
            c7314sP03.put((String) it11.next(), 4);
        }
        Iterator it12 = TK.m("six", "chhe", "chhah", "chah", "che", "chhai", "छह", "छः", "छे", "छै").iterator();
        while (it12.hasNext()) {
            c7314sP03.put((String) it12.next(), 5);
        }
        Iterator it13 = TK.m("seven", "saat", "sat", "सात").iterator();
        while (it13.hasNext()) {
            c7314sP03.put((String) it13.next(), 6);
        }
        Iterator it14 = TK.m("eight", "aath", "aat", "ate", "आठ").iterator();
        while (it14.hasNext()) {
            c7314sP03.put((String) it14.next(), 7);
        }
        c = c7314sP03.b();
        d = CP0.f(new C1727Qp1("to", 1), new C1727Qp1("too", 1), new C1727Qp1("tu", 1), new C1727Qp1("for", 3));
        e = AbstractC7835uU1.h("x", "takes", "take", "capture", "captures", "kaat", "kaato", "kato", "kaatdo", "kaat", "kaatna", "kaate", "kat", "maar", "maaro", "maro", "maar", "khao", "kha", "khaa", "khaao", "khalo", "काट", "काटो", "काटे", "मार", "मारो", "खा", "खाओ", "mar", "maarde", "maardo", "marde", "mardo", "kaatde", "katde", "katdo", "uda", "udao", "udado", "udade", "kill", "cut", "मारदे", "मारदो", "काटदे", "काटदो", "उडा", "उडाओ", "उडादो", "उडादे");
        f = AbstractC7835uU1.h("castle", "castling", "castles", "kasal", "kaisal", "kila", "killa", "qila", "kilabandi", "killabandi", "qilabandi", "कैसल", "किला", "किलाबंदी", "किलेबंदी");
        g = AbstractC7835uU1.h("short", "small", "chhota", "chota", "chhoti", "choti", "छोटा", "छोटी");
        h = AbstractC7835uU1.h("long", "big", "lamba", "lambi", "bada", "badi", "bara", "लंबा", "लंबी", "लम्बा", "बड़ा", "बडा");
        i = AbstractC7835uU1.h("promote", "promotion", "promoted", "banao", "bana", "banado", "banaa", "banaye", "banaao", "ban", "become", "बना", "बनाओ", "बनादो", "प्रमोट");
        j = AbstractC7835uU1.h("se", "say", "sai", "with", "by", "से");
    }

    public static AbstractC6998r82 a(C4007fB1 c4007fB1, List list, ArrayList arrayList, int i2) {
        List E = SK.E(list);
        if (2 <= i2 && i2 < 6 && !E.isEmpty()) {
            Iterator it = E.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((((Number) it.next()).intValue() >> 12) & 7) != 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : E) {
                        if (((((Number) obj).intValue() >> 12) & 7) == i2) {
                            arrayList2.add(obj);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        E = arrayList2;
                    }
                }
            }
        }
        if (E.size() == 1) {
            return new C6749q82(((Number) E.get(0)).intValue(), C7363sb1.p(c4007fB1, ((Number) E.get(0)).intValue(), arrayList));
        }
        ArrayList arrayList3 = new ArrayList(UK.t(E, 10));
        Iterator it2 = E.iterator();
        while (it2.hasNext()) {
            arrayList3.add(C7363sb1.p(c4007fB1, ((Number) it2.next()).intValue(), arrayList));
        }
        return new C5999n82(arrayList3, E);
    }

    public static boolean b(C4007fB1 c4007fB1, int i2) {
        return c4007fB1.a[(i2 >> 6) & 63] != 0 || ((i2 >> 15) & 3) == 2;
    }

    public static boolean c(String str) {
        char charAt;
        char charAt2;
        return str.length() == 2 && 'a' <= (charAt = str.charAt(0)) && charAt < 'i' && '1' <= (charAt2 = str.charAt(1)) && charAt2 < '9';
    }

    public static int d(String str) {
        Object obj;
        int intValue;
        ArrayList j2 = j(e(str));
        Iterator it = j2.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2++;
            String str2 = (String) it.next();
            C7314sP0 c7314sP0 = a;
            Integer num = (Integer) c7314sP0.get(str2);
            if (num != null) {
                intValue = num.intValue();
            } else {
                Iterator it2 = ((C7564tP0) c7314sP0.entrySet()).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    String str3 = (String) ((Map.Entry) obj).getKey();
                    if (str3.length() >= 4 && AbstractC2396Xa2.u(str2, str3, false) && str2.length() - str3.length() <= 3) {
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) obj;
                Integer num2 = entry != null ? (Integer) entry.getValue() : null;
                intValue = num2 != null ? num2.intValue() : 0;
            }
            if (intValue != 0) {
                if (SK.D(j, SK.N(i2, j2))) {
                    return intValue;
                }
                if (!c7314sP0.containsKey(str2) && (AbstractC2396Xa2.m(str2, "se", false) || AbstractC2396Xa2.m(str2, "से", false))) {
                    return intValue;
                }
            }
        }
        return 0;
    }

    public static String e(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 8);
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (2406 <= charAt && charAt < 2416) {
                sb.append((char) (charAt - 2358));
            } else if (charAt != 2364) {
                if (charAt == 2305) {
                    sb.append((char) 2306);
                } else if (charAt == 2396) {
                    sb.append((char) 2337);
                } else if (charAt == 2395) {
                    sb.append((char) 2332);
                } else if (charAt == 2397) {
                    sb.append((char) 2338);
                } else {
                    sb.append(charAt);
                }
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Iterator it = TK.m("o-o-o", "0-0-0").iterator();
        while (it.hasNext()) {
            lowerCase = AbstractC2396Xa2.s(lowerCase, (String) it.next(), " castle long ", false);
        }
        Iterator it2 = TK.m("o-o", "0-0").iterator();
        while (it2.hasNext()) {
            lowerCase = AbstractC2396Xa2.s(lowerCase, (String) it2.next(), " castle short ", false);
        }
        return AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(lowerCase, "king side", " short ", false), "kingside", " short ", false), "queen side", " long ", false), "queenside", " long ", false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:373:0x05e2, code lost:
    
        if (r2 != false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x05e4, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x05ec, code lost:
    
        if (r5.isEmpty() != false) goto L354;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0198  */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC6998r82 f(C4007fB1 c4007fB1, String str, boolean z) {
        Object obj;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object obj2;
        int i2;
        Object obj3;
        ArrayList arrayList;
        boolean z6;
        Integer num;
        int intValue;
        Object next;
        Object obj4;
        C7248s82 c7248s82;
        ArrayList arrayList2;
        ArrayList i3 = i(str);
        boolean isEmpty = i3.isEmpty();
        C6499p82 c6499p82 = C6499p82.a;
        if (isEmpty) {
            return c6499p82;
        }
        if (z) {
            return new C6249o82(7, 0, 14);
        }
        ArrayList g2 = c4007fB1.g();
        if (g2.isEmpty()) {
            return new C6249o82(7, 0, 14);
        }
        Iterator it = i3.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C7248s82) obj).a == 10) {
                break;
            }
        }
        C7248s82 c7248s822 = (C7248s82) obj;
        if (c7248s822 != null) {
            String str2 = c7248s822.c;
            List E = SK.E(SK.d0(str2.charAt(0) == 'b' ? C7363sb1.q(c4007fB1, "B".concat(str2.substring(1)), g2) : H30.N, C7363sb1.q(c4007fB1, (!AbstractC1564Pa2.y("nrqk", str2.charAt(0)) || str2.length() < 3 || str2.charAt(0) == 'b') ? str2 : Character.toUpperCase(str2.charAt(0)) + str2.substring(1), g2)));
            return E.isEmpty() ^ true ? a(c4007fB1, E, g2, 0) : new C6249o82(5, 0, 14);
        }
        if (!i3.isEmpty()) {
            Iterator it2 = i3.iterator();
            while (it2.hasNext()) {
                if (((C7248s82) it2.next()).a == 6) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (!i3.isEmpty()) {
            Iterator it3 = i3.iterator();
            while (it3.hasNext()) {
                if (((C7248s82) it3.next()).a == 7) {
                    z3 = true;
                    break;
                }
            }
        }
        z3 = false;
        if (!i3.isEmpty()) {
            Iterator it4 = i3.iterator();
            while (it4.hasNext()) {
                if (((C7248s82) it4.next()).a == 8) {
                    z4 = true;
                    break;
                }
            }
        }
        z4 = false;
        if (z2) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = g2.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                if (((((Number) next2).intValue() >> 15) & 3) == 3) {
                    arrayList3.add(next2);
                }
            }
            if (!z3 || z4) {
                if (z4 && !z3) {
                    arrayList2 = new ArrayList();
                    Iterator it6 = arrayList3.iterator();
                    while (it6.hasNext()) {
                        Object next3 = it6.next();
                        if (((((Number) next3).intValue() >> 6) & 7) == 2) {
                            arrayList2.add(next3);
                        }
                    }
                }
                return !arrayList3.isEmpty() ? new C6249o82(6, 0, 14) : a(c4007fB1, arrayList3, g2, 0);
            }
            arrayList2 = new ArrayList();
            Iterator it7 = arrayList3.iterator();
            while (it7.hasNext()) {
                Object next4 = it7.next();
                if (((((Number) next4).intValue() >> 6) & 7) == 6) {
                    arrayList2.add(next4);
                }
            }
            arrayList3 = arrayList2;
            if (!arrayList3.isEmpty()) {
            }
        } else {
            ArrayList arrayList4 = new ArrayList();
            Iterator it8 = i3.iterator();
            while (it8.hasNext()) {
                Object next5 = it8.next();
                if (((C7248s82) next5).a == 1) {
                    arrayList4.add(next5);
                }
            }
            ArrayList arrayList5 = new ArrayList(UK.t(arrayList4, 10));
            Iterator it9 = arrayList4.iterator();
            while (it9.hasNext()) {
                arrayList5.add(Integer.valueOf(((C7248s82) it9.next()).b));
            }
            if (!i3.isEmpty()) {
                Iterator it10 = i3.iterator();
                while (it10.hasNext()) {
                    if (((C7248s82) it10.next()).a == 5) {
                        z5 = true;
                        break;
                    }
                }
            }
            z5 = false;
            Iterator it11 = i3.iterator();
            int i4 = 0;
            while (true) {
                if (!it11.hasNext()) {
                    i4 = -1;
                    break;
                }
                if (((C7248s82) it11.next()).a == 9) {
                    break;
                }
                i4++;
            }
            Iterator it12 = i3.iterator();
            while (true) {
                if (!it12.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it12.next();
                C7248s82 c7248s823 = (C7248s82) obj2;
                if (c7248s823.a == 9 && c7248s823.b != 0) {
                    break;
                }
            }
            C7248s82 c7248s824 = (C7248s82) obj2;
            int i5 = c7248s824 != null ? c7248s824.b : 0;
            C9196zw0 v0 = SK.v0(i3);
            ArrayList arrayList6 = new ArrayList();
            Iterator it13 = v0.iterator();
            while (true) {
                A10 a10 = (A10) it13;
                if (!a10.O.hasNext()) {
                    break;
                }
                Object next6 = a10.next();
                if (((C7248s82) ((C8946yw0) next6).b).a == 4) {
                    arrayList6.add(next6);
                }
            }
            if (i4 >= 0 && i5 == 0 && (!arrayList6.isEmpty())) {
                Iterator it14 = arrayList6.iterator();
                if (it14.hasNext()) {
                    next = it14.next();
                    if (it14.hasNext()) {
                        int abs = Math.abs(((C8946yw0) next).a - i4);
                        do {
                            Object next7 = it14.next();
                            int abs2 = Math.abs(((C8946yw0) next7).a - i4);
                            if (abs > abs2) {
                                abs = abs2;
                                next = next7;
                            }
                        } while (it14.hasNext());
                    }
                } else {
                    next = null;
                }
                C8946yw0 c8946yw0 = (C8946yw0) next;
                int i6 = ((C7248s82) c8946yw0.b).b;
                Iterator it15 = arrayList6.iterator();
                while (true) {
                    if (!it15.hasNext()) {
                        obj4 = null;
                        break;
                    }
                    obj4 = it15.next();
                    if (((C8946yw0) obj4).a != c8946yw0.a) {
                        break;
                    }
                }
                C8946yw0 c8946yw02 = (C8946yw0) obj4;
                i2 = (c8946yw02 == null || (c7248s82 = (C7248s82) c8946yw02.b) == null) ? 1 : c7248s82.b;
                i5 = i6;
            } else {
                i2 = arrayList6.isEmpty() ^ true ? ((C7248s82) ((C8946yw0) SK.K(arrayList6)).b).b : 0;
            }
            Iterator it16 = i3.iterator();
            while (true) {
                if (!it16.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it16.next();
                if (((C7248s82) obj3).a == 2) {
                    break;
                }
            }
            C7248s82 c7248s825 = (C7248s82) obj3;
            int i7 = c7248s825 != null ? c7248s825.b : -1;
            int size = arrayList5.size();
            int[] iArr = c4007fB1.a;
            if (size >= 2) {
                int intValue2 = ((Number) arrayList5.get(0)).intValue();
                int intValue3 = ((Number) AbstractC6454oy.d(arrayList5, 1)).intValue();
                ArrayList arrayList7 = new ArrayList();
                Iterator it17 = g2.iterator();
                while (it17.hasNext()) {
                    Object next8 = it17.next();
                    int intValue4 = ((Number) next8).intValue();
                    if ((intValue4 & 63) == intValue2 && ((intValue4 >> 6) & 63) == intValue3) {
                        arrayList7.add(next8);
                    }
                }
                if (!(!arrayList7.isEmpty())) {
                    int i8 = iArr[intValue2];
                    if (i8 == 0) {
                        return new C6249o82(1, 0, intValue2, intValue3);
                    }
                    if ((i8 >> 3) != c4007fB1.b) {
                        return new C6249o82(2, i8 & 7, intValue2, intValue3);
                    }
                    int[] iArr2 = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                    int k = c4007fB1.k(iArr2, false);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= k) {
                            z6 = false;
                            break;
                        }
                        int intValue5 = Integer.valueOf(iArr2[i9]).intValue();
                        if (Boolean.valueOf((intValue5 & 63) == intValue2 && ((intValue5 >> 6) & 63) == intValue3).booleanValue()) {
                            z6 = true;
                            break;
                        }
                        i9++;
                    }
                    return z6 ? new C6249o82(4, i8 & 7, intValue2, intValue3) : new C6249o82(3, i8 & 7, intValue2, intValue3);
                }
                Integer valueOf = Integer.valueOf(i5);
                if (2 > i5 || i5 >= 6) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    intValue = valueOf.intValue();
                } else {
                    Integer valueOf2 = Integer.valueOf(i2);
                    if (2 <= i2 && i2 < 6) {
                        if (!arrayList7.isEmpty()) {
                            Iterator it18 = arrayList7.iterator();
                            while (it18.hasNext()) {
                                if (((((Number) it18.next()).intValue() >> 12) & 7) != 0) {
                                }
                            }
                        }
                        num = valueOf2;
                        intValue = num == null ? num.intValue() : 0;
                    }
                    num = null;
                    if (num == null) {
                    }
                }
                return a(c4007fB1, arrayList7, g2, intValue);
            }
            if (arrayList5.size() == 1) {
                int intValue6 = ((Number) arrayList5.get(0)).intValue();
                ArrayList arrayList8 = new ArrayList();
                Iterator it19 = g2.iterator();
                while (it19.hasNext()) {
                    Object next9 = it19.next();
                    if (((((Number) next9).intValue() >> 6) & 63) == intValue6) {
                        arrayList8.add(next9);
                    }
                }
                if (z5) {
                    ArrayList arrayList9 = new ArrayList();
                    Iterator it20 = arrayList8.iterator();
                    while (it20.hasNext()) {
                        Object next10 = it20.next();
                        if (b(c4007fB1, ((Number) next10).intValue())) {
                            arrayList9.add(next10);
                        }
                    }
                    arrayList8 = arrayList9;
                }
                if (i7 >= 0) {
                    ArrayList arrayList10 = new ArrayList();
                    for (Object obj5 : arrayList8) {
                        if ((((Number) obj5).intValue() & 7) == i7) {
                            arrayList10.add(obj5);
                        }
                    }
                    ArrayList arrayList11 = new ArrayList();
                    Iterator it21 = arrayList10.iterator();
                    while (it21.hasNext()) {
                        Object next11 = it21.next();
                        if ((iArr[((Number) next11).intValue() & 63] & 7) == 1) {
                            arrayList11.add(next11);
                        }
                    }
                    if (i2 == 0 && (!arrayList11.isEmpty())) {
                        arrayList8 = arrayList11;
                    } else if (!arrayList10.isEmpty()) {
                        arrayList8 = arrayList10;
                    }
                }
                if (i2 != 0) {
                    ArrayList arrayList12 = new ArrayList();
                    for (Object obj6 : arrayList8) {
                        if ((iArr[((Number) obj6).intValue() & 63] & 7) == i2) {
                            arrayList12.add(obj6);
                        }
                    }
                    if (arrayList12.isEmpty() && i5 == 0 && 2 <= i2 && i2 < 6) {
                        ArrayList arrayList13 = new ArrayList();
                        for (Object obj7 : arrayList8) {
                            if (((((Number) obj7).intValue() >> 12) & 7) == i2) {
                                arrayList13.add(obj7);
                            }
                        }
                        if (!arrayList13.isEmpty()) {
                            return a(c4007fB1, arrayList13, g2, i2);
                        }
                    }
                    arrayList8 = arrayList12;
                }
                if (!arrayList8.isEmpty()) {
                    return a(c4007fB1, arrayList8, g2, i5);
                }
                if (i2 != 0) {
                    Z61 z61 = new Z61(intValue6, c4007fB1, i2);
                    int[] iArr3 = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                    boolean z7 = false;
                    int k2 = c4007fB1.k(iArr3, false);
                    int i10 = 0;
                    while (true) {
                        if (i10 >= k2) {
                            break;
                        }
                        if (((Boolean) z61.l(Integer.valueOf(iArr3[i10]))).booleanValue()) {
                            z7 = true;
                            break;
                        }
                        i10++;
                    }
                    if (z7) {
                        return new C6249o82(4, i2, -1, intValue6);
                    }
                }
                if (i2 != 0) {
                    return new C6249o82(3, i2, -1, intValue6);
                }
                int[] iArr4 = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                int k3 = c4007fB1.k(iArr4, false);
                for (int i11 = 0; i11 < k3; i11++) {
                    if (((iArr4[i11] >> 6) & 63) == intValue6) {
                        return new C6249o82(4, 0, -1, intValue6);
                    }
                }
                return new C6249o82(5, 0, -1, intValue6);
            }
            if (arrayList6.size() < 2 || i4 >= 0) {
                if (!z5) {
                    return c6499p82;
                }
                ArrayList arrayList14 = new ArrayList();
                Iterator it22 = g2.iterator();
                while (it22.hasNext()) {
                    Object next12 = it22.next();
                    if (b(c4007fB1, ((Number) next12).intValue())) {
                        arrayList14.add(next12);
                    }
                }
                if (i2 == 0) {
                    if (i7 >= 0) {
                        ArrayList arrayList15 = new ArrayList();
                        Iterator it23 = arrayList14.iterator();
                        while (it23.hasNext()) {
                            Object next13 = it23.next();
                            if ((((Number) next13).intValue() & 7) == i7) {
                                arrayList15.add(next13);
                            }
                        }
                        if (!arrayList15.isEmpty()) {
                            arrayList14 = arrayList15;
                        }
                    }
                    return arrayList14.isEmpty() ? new C6249o82(5, i2, 12) : a(c4007fB1, arrayList14, g2, i5);
                }
                ArrayList arrayList16 = new ArrayList();
                Iterator it24 = arrayList14.iterator();
                while (it24.hasNext()) {
                    Object next14 = it24.next();
                    if ((iArr[((Number) next14).intValue() & 63] & 7) == i2) {
                        arrayList16.add(next14);
                    }
                }
                ArrayList arrayList17 = new ArrayList();
                Iterator it25 = arrayList14.iterator();
                while (it25.hasNext()) {
                    Object next15 = it25.next();
                    if (k(c4007fB1, ((Number) next15).intValue()) == i2) {
                        arrayList17.add(next15);
                    }
                }
                if (d(str) != i2 ? !arrayList17.isEmpty() : arrayList16.isEmpty()) {
                    arrayList16 = arrayList17;
                }
                if (i7 >= 0) {
                    ArrayList arrayList18 = new ArrayList();
                    for (Object obj8 : arrayList16) {
                        if ((((Number) obj8).intValue() & 7) == i7) {
                            arrayList18.add(obj8);
                        }
                    }
                    if (!arrayList18.isEmpty()) {
                        arrayList16 = arrayList18;
                    }
                }
                return arrayList16.isEmpty() ? new C6249o82(5, i2, 12) : a(c4007fB1, arrayList16, g2, i5);
            }
            int i12 = ((C7248s82) ((C8946yw0) arrayList6.get(0)).b).b;
            int i13 = ((C7248s82) ((C8946yw0) arrayList6.get(1)).b).b;
            ArrayList g3 = g(g2, c4007fB1, i12, i13);
            ArrayList g4 = g(g2, c4007fB1, i13, i12);
            int d2 = d(str);
            if (d2 != i12) {
                arrayList = d2 == i13 ? g3 : SK.E(SK.d0(g4, g3));
                return arrayList.isEmpty() ? new C6249o82(5, i12, 12) : a(c4007fB1, arrayList, g2, i5);
            }
            boolean isEmpty2 = g3.isEmpty();
            arrayList = g3;
        }
    }

    public static final ArrayList g(ArrayList arrayList, C4007fB1 c4007fB1, int i2, int i3) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int intValue = ((Number) next).intValue();
            if (b(c4007fB1, intValue)) {
                if ((c4007fB1.a[intValue & 63] & 7) == i2 && k(c4007fB1, intValue) == i3) {
                    arrayList2.add(next);
                }
            }
        }
        return arrayList2;
    }

    public static int h(String str) {
        ArrayList i2 = i(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = i2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C7248s82) next).a == 1) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((C7248s82) it2.next()).b));
        }
        List E = SK.E(arrayList2);
        if (E.size() == 1) {
            return ((Number) E.get(0)).intValue();
        }
        return -1;
    }

    public static ArrayList i(String str) {
        char N;
        char charAt;
        ArrayList j2 = j(e(str));
        ArrayList arrayList = new ArrayList();
        Iterator it = j2.iterator();
        while (true) {
            if (!it.hasNext()) {
                ArrayList arrayList2 = new ArrayList();
                int i2 = 0;
                while (i2 < arrayList.size()) {
                    C7248s82 c7248s82 = (C7248s82) arrayList.get(i2);
                    int i3 = i2 + 1;
                    C7248s82 c7248s822 = (C7248s82) SK.N(i3, arrayList);
                    if (c7248s82.a == 2) {
                        if ((c7248s822 != null ? c7248s822.a : 0) == 3) {
                            arrayList2.add(new C7248s82(1, (c7248s822.b * 8) + c7248s82.b, 4, null));
                            i2 += 2;
                        }
                    }
                    arrayList2.add(c7248s82);
                    i2 = i3;
                }
                return arrayList2;
            }
            String str2 = (String) it.next();
            if (f.contains(str2)) {
                arrayList.add(new C7248s82(6, 0, 6, null));
            } else if (g.contains(str2)) {
                arrayList.add(new C7248s82(7, 0, 6, null));
            } else if (h.contains(str2)) {
                arrayList.add(new C7248s82(8, 0, 6, null));
            } else if (i.contains(str2)) {
                arrayList.add(new C7248s82(9, 0, 6, null));
            } else {
                int i4 = 5;
                if (e.contains(str2)) {
                    arrayList.add(new C7248s82(5, 0, 6, null));
                } else {
                    char c2 = 'a';
                    if (c(str2)) {
                        int i5 = -1;
                        if (str2.length() == 2) {
                            int lowerCase = Character.toLowerCase(str2.charAt(0)) - 'a';
                            int charAt2 = str2.charAt(1) - '1';
                            if (lowerCase >= 0 && lowerCase < 8 && charAt2 >= 0 && charAt2 < 8) {
                                i5 = (charAt2 * 8) + lowerCase;
                            }
                        }
                        arrayList.add(new C7248s82(1, i5, 4, null));
                    } else if (str2.length() == 4 && c(str2.substring(0, 2)) && c(str2.substring(2))) {
                        arrayList.add(new C7248s82(1, H03.b(str2.substring(0, 2)), 4, null));
                        arrayList.add(new C7248s82(1, H03.b(str2.substring(2)), 4, null));
                    } else if (str2.length() == 5 && c(str2.substring(0, 2)) && c(str2.substring(2, 4)) && AbstractC1564Pa2.y("nbrq", str2.charAt(4))) {
                        arrayList.add(new C7248s82(1, H03.b(str2.substring(0, 2)), 4, null));
                        arrayList.add(new C7248s82(1, H03.b(str2.substring(2, 4)), 4, null));
                        arrayList.add(new C7248s82(9, AbstractC1564Pa2.K(" pnbrqk", str2.charAt(4), 0, false, 6), 4, null));
                    } else {
                        if (str2.length() >= 3) {
                            List m = AbstractC1564Pa2.y("nbrqk", str2.charAt(0)) ? TK.m(0, 1) : Collections.singletonList(0);
                            if (!m.isEmpty()) {
                                Iterator it2 = m.iterator();
                                while (it2.hasNext()) {
                                    int intValue = ((Number) it2.next()).intValue();
                                    String s = AbstractC2396Xa2.s(str2.substring(intValue), "=", "", false);
                                    boolean y = AbstractC1564Pa2.y(s, 'x');
                                    String s2 = AbstractC2396Xa2.s(s, "x", "", false);
                                    boolean z = s2.length() >= 3 && AbstractC1564Pa2.y("nbrq", AbstractC1564Pa2.N(s2)) && Character.isDigit(s2.charAt(s2.length() - 2));
                                    if (z) {
                                        s2 = AbstractC1564Pa2.B(1, s2);
                                    }
                                    int length = s2.length();
                                    if (2 <= length && length < i4 && c(AbstractC1564Pa2.q0(2, s2))) {
                                        String B = AbstractC1564Pa2.B(2, s2);
                                        int i6 = 0;
                                        while (true) {
                                            if (i6 >= B.length()) {
                                                if (intValue == 1 || y || z || AbstractC1564Pa2.y(str2, '=')) {
                                                    arrayList.add(new C7248s82(10, 0, 2, str2));
                                                    break;
                                                }
                                            } else {
                                                char charAt3 = B.charAt(i6);
                                                if ((c2 <= charAt3 && charAt3 < 'i') || ('1' <= charAt3 && charAt3 < '9')) {
                                                    i6++;
                                                    c2 = 'a';
                                                }
                                            }
                                        }
                                    }
                                    i4 = 5;
                                    c2 = 'a';
                                }
                            }
                        }
                        C7314sP0 c7314sP0 = a;
                        if (c7314sP0.containsKey(str2)) {
                            arrayList.add(new C7248s82(4, ((Number) CP0.c(str2, c7314sP0)).intValue(), 4, null));
                        } else {
                            Set<String> keySet = c7314sP0.keySet();
                            if (!keySet.isEmpty()) {
                                for (String str3 : keySet) {
                                    if (str3.length() >= 4 && AbstractC2396Xa2.u(str2, str3, false) && str2.length() - str3.length() <= 3) {
                                        for (Map.Entry entry : c7314sP0.entrySet()) {
                                            String str4 = (String) entry.getKey();
                                            if (str4.length() >= 4 && AbstractC2396Xa2.u(str2, str4, false)) {
                                                arrayList.add(new C7248s82(4, ((Number) entry.getValue()).intValue(), 4, null));
                                            }
                                        }
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                }
                            }
                            if (str2.length() != 1 || '1' > (charAt = str2.charAt(0)) || charAt >= '9') {
                                C7314sP0 c7314sP02 = b;
                                if (c7314sP02.containsKey(str2)) {
                                    arrayList.add(new C7248s82(2, ((Number) CP0.c(str2, c7314sP02)).intValue(), 4, null));
                                } else {
                                    C7314sP0 c7314sP03 = c;
                                    if (c7314sP03.containsKey(str2)) {
                                        arrayList.add(new C7248s82(3, ((Number) CP0.c(str2, c7314sP03)).intValue(), 4, null));
                                    } else {
                                        Map map = d;
                                        if (map.containsKey(str2)) {
                                            C7248s82 c7248s823 = (C7248s82) SK.T(arrayList);
                                            if ((c7248s823 != null ? c7248s823.a : 0) == 2) {
                                                arrayList.add(new C7248s82(3, ((Number) CP0.c(str2, map)).intValue(), 4, null));
                                            }
                                        }
                                        if (str2.length() >= 2 && '1' <= (N = AbstractC1564Pa2.N(str2)) && N < '9' && c7314sP02.containsKey(AbstractC1564Pa2.B(1, str2))) {
                                            arrayList.add(new C7248s82(1, ((AbstractC1564Pa2.N(str2) - '1') * 8) + ((Number) CP0.c(AbstractC1564Pa2.B(1, str2), c7314sP02)).intValue(), 4, null));
                                        }
                                    }
                                }
                            } else {
                                arrayList.add(new C7248s82(3, str2.charAt(0) - '1', 4, null));
                            }
                        }
                    }
                }
            }
        }
    }

    public static ArrayList j(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            boolean z = 2304 <= charAt && charAt < 2432 && charAt != 2404 && charAt != 2405;
            if (Character.isLetterOrDigit(charAt) || charAt == '=' || z) {
                sb.append(charAt);
            } else if (sb.length() > 0) {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static int k(C4007fB1 c4007fB1, int i2) {
        if (((i2 >> 15) & 3) == 2) {
            return 1;
        }
        return c4007fB1.a[(i2 >> 6) & 63] & 7;
    }
}
