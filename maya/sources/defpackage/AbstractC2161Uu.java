package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: Uu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2161Uu {
    public static final LinkedHashSet a = AbstractC7835uU1.f(AbstractC7835uU1.h("hello", "helo", "hallo", "halo", "haylo", "kaun", "koun", "kon", "kaunhai", "hai", "hain", "kya", "kiya", "phone", "fone", "call", "colle", "ringing"), AbstractC7835uU1.h("karo", "kar", "karna", "karke", "kardo", "karde", "karen", "kariye", "karta", "karti", "karte", "batao", "bata", "batana", "batado", "jana", "jaana", "jao", "aana", "aao", "khana", "khaana", "gana", "gaana", "bolo", "chalo", "dekho", "suno", "ruko", "baitho", "khelo", "pelo", "pehlo", "lao", "lena", "dena", "manao", "maano", "mano", "manna", "katora", "bandar", "bhandar", "select", "respect", "project", "subject", "recline", "shaant", "shant", "utna", "utni", "uthna", "utar", "uttar", "recipe", "except", "collect", "correct", "maya", "maaya", "mayaa", "hey", "heymaya", "माया"));
    public static final List b = TK.m("रिजेक्ट", "अस्वीकार", "मना", "छोड़", "मत उठा", "बाद में", "kato", "kaato", "kat do", "katdo", "cut kar", "cut do", "cut the", "reject", "riject", "decline", "cancel", "disconnect", "hang up", "hangup", "band kar", "ignore", "mat utha", "nahi uthana", "nahi utha", "mana kar", "baad me", "baad mein", "busy hoon", "do not pick", "don't pick", "dont pick", "no no", "rehne do", "rahne do", "jaane do", "jane do", "chhod do", "chod do", "abhi nahi", "abhi mat", "silent kar", "kaat de", "kat de", "रहने दो");
    public static final List c = TK.m("उठा", "रिसीव", "रिसिव", "स्वीकार", "ले लो", "हाँ", "हां", "अटेंड", "uthao", "utha", "utaho", "utalo", "uta lo", "utha lo", "receive", "resiv", "pick up", "pickup", "pick it up", "answer", "accept", "attend", "connect", "le lo", "lelo", "le le", "haan", "han ji", "haanji", "yes", "okay", "ok", "karo baat", "baat karo", "baat kara", "pick kar", "ha", "haa", "hn", "ji", "ji haan", "bilkul", "sure", "utha do", "uthado", "receive kar", "resiv kar");
    public static final Set d = AbstractC7835uU1.h("haan", "kato", "हाँ", "हां");
    public static final Set e = AbstractC7835uU1.h("kaat", "kat", "cut", "काट", "कट");
    public static final Set f = AbstractC7835uU1.h("kaato", "kato", "kaatiye", "katiye", "kaatdo", "katdo", "kaatde", "katde", "cutdo", "काटो", "काटिए", "काटिये");
    public static final Set g = AbstractC7835uU1.h("do", "de", "dena", "dedo", "den", "dijiye", "dijie", "kar", "karo", "kardo", "karde", "दो", "दे", "देना", "दें", "दीजिए", "दीजिये", "कर", "करो");
    public static final Set h = AbstractC7835uU1.h("call", "phone", "fone", "isko", "ise", "isse", "usko", "use", "ye", "yeh", "abhi", "yaar", "bhai", "boss", "maya", "to", "ko", "jaldi", "कॉल", "फोन", "फ़ोन", "इसे", "इसको", "ये", "अभी");
    public static final Set i = AbstractC7835uU1.h("mat", "dont", "don't", "मत");
    public static final Set j = AbstractC7835uU1.h("yaar", "yar", "bhai", "boss", "maya", "abhi", "jaldi", "please", "plz", "यार", "अभी");
    public static final Set k = AbstractC7835uU1.h("mat", "nahi", "nahin", "na", "no", "dont", "don't", "मत", "नहीं", "ना", "nope", "nai", "naa");
    public static final Set l = AbstractC7835uU1.h("yaar", "yar", "boss", "abhi", "maya", "arre", "are", "bhai", "ji", "ok", "उह", "अरे", "अभी");
    public static final List m = TK.m("uthao", "utha", "uthalo", "utalo", "utao", "othao", "receive", "resiv", "pickup", "pikap", "answer", "anser", "accept", "attend", "lelo", "haan", "connect", "swikar");
    public static final List n = TK.m("kaat", "kaato", "kato", "kaatdo", "katdo", "cut", "cutdo", "reject", "rijekt", "decline", "cancel", "kansal", "mana", "hatao", "ignore", "disconnect", "band", "chhodo", "chodo", "chhod");
    public static final Set o = AbstractC7835uU1.h("na", "naa", "ना", "न");

    public static EnumC6938qu a(String str) {
        boolean z;
        Set set;
        boolean z2;
        LinkedHashSet linkedHashSet;
        boolean z3;
        EnumC6938qu a2;
        boolean z4 = true;
        String obj = AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(AbstractC1815Rl1.l("[^\\p{L}\\p{M}\\p{Nd}' ]", str.toLowerCase(Locale.ROOT), " ")).replaceAll(" ")).toString();
        if (obj.length() == 0) {
            return null;
        }
        List d0 = AbstractC1564Pa2.d0(obj, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : d0) {
            if (!AbstractC2396Xa2.p((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        Set set2 = k;
        if (size >= 2 && o.contains(SK.S(arrayList)) && !set2.contains(arrayList.get(arrayList.size() - 2)) && (a2 = a(SK.R(SK.G(arrayList), " ", null, null, null, 62))) != null) {
            return a2;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (set2.contains((String) it.next())) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        int size2 = arrayList.size();
        int i2 = 0;
        while (true) {
            set = g;
            Set set3 = e;
            if (i2 < size2) {
                String str2 = (String) arrayList.get(i2);
                if (f.contains(str2) || (set3.contains(str2) && SK.D(set, SK.N(i2 + 1, arrayList)))) {
                    break;
                }
                i2++;
            } else {
                Iterator it2 = arrayList.iterator();
                i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (set3.contains((String) it2.next())) {
                        break;
                    }
                    i2++;
                }
                if (i2 >= 0) {
                    List subList = arrayList.subList(0, i2);
                    if (!(subList instanceof Collection) || !subList.isEmpty()) {
                        Iterator it3 = subList.iterator();
                        while (it3.hasNext()) {
                            if (!h.contains((String) it3.next())) {
                                break;
                            }
                        }
                    }
                    List subList2 = arrayList.subList(i2 + 1, arrayList.size());
                    if (!(subList2 instanceof Collection) || !subList2.isEmpty()) {
                        Iterator it4 = subList2.iterator();
                        while (it4.hasNext()) {
                            if (!j.contains((String) it4.next())) {
                            }
                        }
                    }
                }
                i2 = -1;
            }
        }
        EnumC6938qu enumC6938qu = EnumC6938qu.O;
        if (i2 >= 0) {
            Set set4 = i;
            if (!SK.D(set4, SK.N(i2 - 1, arrayList))) {
                int i3 = i2 + 1;
                Set set5 = set;
                if (SK.D(set5, SK.N(i3, arrayList))) {
                    i3 = i2 + 2;
                }
                if (SK.D(set5, SK.N(i3, arrayList))) {
                    i3++;
                }
                z4 = SK.D(set4, SK.N(i3, arrayList));
            }
            if (z4) {
                return null;
            }
            return enumC6938qu;
        }
        if (b(obj, arrayList, b)) {
            return enumC6938qu;
        }
        boolean b2 = b(obj, arrayList, c);
        EnumC6938qu enumC6938qu2 = EnumC6938qu.N;
        if (b2) {
            return z ? enumC6938qu : enumC6938qu2;
        }
        if (!arrayList.isEmpty()) {
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                if (set2.contains((String) it5.next())) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (z2) {
            if (!arrayList.isEmpty()) {
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    String str3 = (String) it6.next();
                    if (!(set2.contains(str3) || l.contains(str3))) {
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = true;
            if (z3) {
                return enumC6938qu;
            }
        }
        List x0 = SK.x0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it7 = x0.iterator();
        while (true) {
            boolean hasNext = it7.hasNext();
            linkedHashSet = a;
            if (!hasNext) {
                break;
            }
            Object next = it7.next();
            C1727Qp1 c1727Qp1 = (C1727Qp1) next;
            if ((linkedHashSet.contains((String) c1727Qp1.N) || linkedHashSet.contains((String) c1727Qp1.O)) ? false : true) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it8 = arrayList2.iterator();
        while (it8.hasNext()) {
            C1727Qp1 c1727Qp12 = (C1727Qp1) it8.next();
            arrayList3.add(((String) c1727Qp12.N) + ((String) c1727Qp12.O));
        }
        ArrayList d02 = SK.d0(arrayList3, arrayList);
        ArrayList arrayList4 = new ArrayList();
        Iterator it9 = d02.iterator();
        while (it9.hasNext()) {
            Object next2 = it9.next();
            String str4 = (String) next2;
            if (!linkedHashSet.contains(str4) && AbstractC8824yR2.j(str4).length() >= 4) {
                arrayList4.add(next2);
            }
        }
        Iterator it10 = arrayList4.iterator();
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (it10.hasNext()) {
            String str5 = (String) it10.next();
            float f4 = AbstractC8824yR2.j(str5).length() <= 5 ? 0.95f : 0.8f;
            Iterator it11 = m.iterator();
            while (it11.hasNext()) {
                float n2 = AbstractC8824yR2.n(AbstractC8824yR2.j(str5), AbstractC8824yR2.j((String) it11.next()));
                if (n2 >= f4) {
                    f3 = Math.max(f3, n2);
                }
            }
            Iterator it12 = n.iterator();
            while (it12.hasNext()) {
                float n3 = AbstractC8824yR2.n(AbstractC8824yR2.j(str5), AbstractC8824yR2.j((String) it12.next()));
                if (n3 >= f4) {
                    f2 = Math.max(f2, n3);
                }
            }
        }
        if (f2 <= 0.0f || f2 < f3) {
            if (f3 <= 0.0f) {
                return null;
            }
            if (!z) {
                return enumC6938qu2;
            }
        }
        return enumC6938qu;
    }

    public static final boolean b(String str, ArrayList arrayList, List list) {
        boolean x;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!d.contains(str2)) {
                if (!AbstractC1564Pa2.y(str2, ' ') && str2.length() < 4) {
                    for (int i2 = 0; i2 < str2.length(); i2++) {
                        if (str2.charAt(i2) <= 127) {
                        }
                    }
                    x = arrayList.contains(str2);
                }
                x = AbstractC1564Pa2.x(str, str2, false);
                break;
            }
            x = arrayList.contains(str2);
            if (x) {
                return true;
            }
        }
        return false;
    }

    public static C2057Tu c(String str) {
        EnumC6938qu enumC6938qu;
        C0606Fv a2 = AbstractC0814Hv.a(str);
        EnumC0710Gv enumC0710Gv = EnumC0710Gv.P;
        EnumC0710Gv enumC0710Gv2 = a2.a;
        if (enumC0710Gv2 == enumC0710Gv) {
            enumC6938qu = a(str);
        } else {
            String str2 = a2.b;
            List d0 = AbstractC1564Pa2.d0(str2, new char[]{' '}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : d0) {
                if (!AbstractC2396Xa2.p((String) obj)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (!AbstractC0814Hv.l.contains((String) it.next())) {
                        enumC6938qu = a(str2);
                        break;
                    }
                }
            }
            enumC6938qu = enumC0710Gv2 == EnumC0710Gv.N ? EnumC6938qu.N : null;
        }
        return new C2057Tu(enumC6938qu, enumC0710Gv2);
    }
}
