package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: j81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4997j81 {
    public static final List a = TK.m("identity", "relationship", "preference", "schedule", "device", "project", "other");
    public static final Set b = AbstractC7835uU1.h("identity", "relationship", "preference", "schedule", "device", "project");
    public static final List c = TK.m("relationship", "device", "schedule", "project", "identity", "preference");
    public static final Map d = CP0.f(new C1727Qp1("personal", "identity"), new C1727Qp1("identity", "identity"), new C1727Qp1("likes", "preference"), new C1727Qp1("dislikes", "preference"), new C1727Qp1("preference", "preference"), new C1727Qp1("preferences", "preference"), new C1727Qp1("promise", "project"), new C1727Qp1("plan", "schedule"), new C1727Qp1("plans", "schedule"), new C1727Qp1("work", "project"), new C1727Qp1("relationship", "relationship"), new C1727Qp1("family", "relationship"), new C1727Qp1("schedule", "schedule"), new C1727Qp1("routine", "schedule"), new C1727Qp1("device", "device"), new C1727Qp1("devices", "device"), new C1727Qp1("home", "device"), new C1727Qp1("project", "project"), new C1727Qp1("general", "other"));
    public static final Map e = CP0.f(new C1727Qp1("identity", AbstractC7835uU1.h("name", "naam", "age", "umar", "birthday", "bday", "born", "job", "college", "school", "city", "shehar", "village", "gaon", "address", "language", "bhasha", "email", "number", "student", "engineer")), new C1727Qp1("relationship", AbstractC7835uU1.h("wife", "husband", "biwi", "pati", "girlfriend", "boyfriend", "gf", "bf", "mom", "mummy", "maa", "dad", "papa", "pita", "brother", "bhai", "sister", "behen", "bahan", "friend", "dost", "yaar", "boss", "colleague", "uncle", "aunty", "chacha", "mama", "cousin", "family", "parivar", "neighbour", "neighbor", "padosi", "beta", "beti", "son", "daughter")), new C1727Qp1("preference", AbstractC7835uU1.h("likes", "like", "pasand", "dislikes", "dislike", "napasand", "nafrat", "favourite", "favorite", "pasandida", "hates", "hate", "loves", "love", "prefers", "prefer", "allergic", "veg", "vegetarian", "spicy")), new C1727Qp1("schedule", AbstractC7835uU1.h("shift", "gym", "office", "class", "daily", "roz", "rozana", "weekly", "hafte", "monday", "tuesday", "wednesday", "thursday", "friday", "saturday", "sunday", "morning", "subah", "evening", "shaam", "night", "raat", "routine", "timing", "schedule", "meeting", "wakes", "sleeps")), new C1727Qp1("device", AbstractC7835uU1.h("light", "batti", "lights", "fan", "ac", "tv", "esp32", "sensor", "switch", "plug", "bulb", "room", "kamra", "kitchen", "bedroom", "laptop", "pc", "phone", "wifi", "router", "device", "smart")), new C1727Qp1("project", AbstractC7835uU1.h("project", "app", "startup", "channel", "video", "youtube", "exam", "building", "banana", "bana", "kaam", "work", "client", "deadline", "launch", "website", "business", "shop", "dukaan", "study", "padhai")));
    public static final C6534pH1 f = new C6534pH1("[^\\p{L}\\p{M}\\p{N}]+");

    public static String a(String str, String str2) {
        if (str == null) {
            str = "";
        }
        String obj = AbstractC1564Pa2.s0(str.toLowerCase(Locale.ROOT)).toString();
        String str3 = (String) d.get(obj);
        if (str3 != null) {
            return str3;
        }
        ArrayList b2 = b(obj);
        Map map = e;
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            Set set = (Set) entry.getValue();
            if (!b2.isEmpty()) {
                Iterator it = b2.iterator();
                while (it.hasNext()) {
                    if (set.contains((String) it.next())) {
                        return str4;
                    }
                }
            }
        }
        if (str2 == null) {
            str2 = "";
        }
        ArrayList b3 = b(AbstractC1564Pa2.s0(str2.toLowerCase(Locale.ROOT)).toString());
        for (String str5 : c) {
            Set set2 = (Set) map.get(str5);
            if (set2 != null && !b3.isEmpty()) {
                Iterator it2 = b3.iterator();
                while (it2.hasNext()) {
                    if (set2.contains((String) it2.next())) {
                        return str5;
                    }
                }
            }
        }
        return "other";
    }

    public static ArrayList b(String str) {
        List h = f.h(0, str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : h) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
