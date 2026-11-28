package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: a62, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2735a62 {
    public static final Set a = AbstractC7835uU1.h("preference", "project");
    public static final Set b = AbstractC7835uU1.h("password", "otp", "pin", "card", "cvv", "upi", "account", "bank", "salary", "loan", "emi", "rent", "paisa", "paise", "rupees", "lakh", "crore", "address", "phone", "number", "email", "gmail", "flat", "house", "colony", "pincode", "aadhaar", "aadhar", "pan", "wife", "husband", "girlfriend", "boyfriend", "mummy", "papa", "mother", "father", "sister", "brother", "beti", "beta", "biwi", "gf", "bf", "doctor", "medicine", "tablet", "surgery", "hospital", "depression", "anxiety", "fight", "ladai", "problem");
    public static final List c = TK.m(new C1727Qp1(new Y52("fitness", "discipline and showing up every day"), TK.m("gym", "workout", "fitness", "running", "run", "yoga", "exercise", "cardio", "protein", "weights", "kasrat")), new C1727Qp1(new Y52("study", "focus and steady preparation"), TK.m("study", "exam", "padhai", "college", "upsc", "neet", "jee", "semester", "notes", "syllabus")), new C1727Qp1(new Y52("coding", "building things and solving hard problems"), TK.m("coding", "code", "programming", "developer", "app", "python", "kotlin", "android", "javascript", "project")), new C1727Qp1(new Y52("business", "patience and long-term thinking"), TK.m("business", "startup", "shop", "dukaan", "trading", "stocks", "market", "client", "freelance")), new C1727Qp1(new Y52("music", "expression and finding your own voice"), TK.m("music", "gaana", "song", "guitar", "singing", "sangeet")), new C1727Qp1(new Y52("cricket", "practice, teamwork and comebacks"), TK.m("cricket", "football", "sports", "match", "khel", "kabaddi")), new C1727Qp1(new Y52("travel", "curiosity and seeing the world"), TK.m("travel", "trip", "ghumna", "mountains", "trek", "bike ride")), new C1727Qp1(new Y52("food", "simple pleasures and taking care of yourself"), TK.m("cooking", "khana", "recipe", "chai", "coffee", "food")), new C1727Qp1(new Y52("photography", "noticing what others walk past"), TK.m("photo", "photography", "camera", "editing", "reels")));
    public static final Y52 d = new Y52("general", "quiet motivation for an ordinary working day");

    public static String a(Y52 y52) {
        return AbstractC6454oy.g(AbstractC8232w42.g("Write ONE short original motivational line in ", "Hinglish", ", about "), y52.b, ". Two lines maximum, under 90 characters total. Plain words, no hashtags, no emoji, no quotation marks, no author name. It must read like something a real person would put on their story, not like a greeting card.");
    }

    public static Y52 b(int i, List list) {
        List list2;
        Y52 y52;
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            X52 x52 = (X52) it.next();
            if (a.contains(x52.b)) {
                String str = x52.a;
                Set c2 = c(str);
                if (!(c2 instanceof Collection) || !c2.isEmpty()) {
                    Iterator it2 = c2.iterator();
                    while (it2.hasNext()) {
                        if (b.contains((String) it2.next())) {
                            break;
                        }
                    }
                }
                Set c3 = c(str);
                Iterator it3 = c.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        y52 = null;
                        break;
                    }
                    C1727Qp1 c1727Qp1 = (C1727Qp1) it3.next();
                    y52 = (Y52) c1727Qp1.N;
                    List<String> list3 = (List) c1727Qp1.O;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        for (String str2 : list3) {
                            if (AbstractC1564Pa2.y(str2, ' ') ? AbstractC1564Pa2.x(str.toLowerCase(Locale.ROOT), str2, false) : c3.contains(str2)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    if (z) {
                        break;
                    }
                }
                if (y52 != null) {
                    Integer num = (Integer) linkedHashMap.get(y52);
                    if (num == null) {
                        num = 0;
                    }
                    linkedHashMap.put(y52, Integer.valueOf(num.intValue() + 1));
                }
            }
        }
        boolean isEmpty = linkedHashMap.isEmpty();
        Y52 y522 = d;
        if (isEmpty) {
            list2 = Collections.singletonList(y522);
        } else {
            List l0 = SK.l0(SK.k0(linkedHashMap.entrySet(), new Z52(0)), 5);
            ArrayList arrayList = new ArrayList(UK.t(l0, 10));
            Iterator it4 = l0.iterator();
            while (it4.hasNext()) {
                arrayList.add((Y52) ((Map.Entry) it4.next()).getKey());
            }
            list2 = arrayList;
        }
        return list2.isEmpty() ? y522 : (Y52) list2.get(Math.floorMod(i, list2.size()));
    }

    public static Set c(String str) {
        List p = AbstractC8195vw.p("[^\\p{L}\\p{Nd}]+", 0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : p) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return SK.t0(arrayList);
    }
}
